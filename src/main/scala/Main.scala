import chisel3.RawModule
import circt.stage.ChiselStage
import io.github.classgraph.ClassGraph

import scala.jdk.CollectionConverters._
import java.io.File
import java.lang.reflect.Modifier

import HDLBits.HDLBitsTop

object Main extends App {

  // 1. 递归删除目录
  def deleteRecursively(file: File): Unit = {
    if (file.isDirectory) {
      Option(file.listFiles()).foreach(_.foreach(deleteRecursively))
    }

    if (!file.delete()) {
      println(s"Failed to delete: ${file.getPath}")
    }
  }

  // 2. 清理 generated 目录
  def clean(): Unit = {
    val dir = new File("generated")

    if (dir.exists()) {
      deleteRecursively(dir)
      println("Cleaned generated directory.")
    } else {
      println("Generated directory does not exist.")
    }
  }

  // 3. 自动扫描顶层电路
  def discoverModules(): Seq[Class[_]] = {

    val scanResult = new ClassGraph()
      .acceptPackages("HDLBits", "circuits")
      .enableClassInfo()
      .scan()

    try {
      scanResult
        .getClassesImplementing(classOf[HDLBitsTop].getName)
        .asScala
        .map(_.loadClass())
        .filter { clazz =>
          val isRawModule =
            classOf[RawModule].isAssignableFrom(clazz)

          val isConcreteClass =
            !clazz.isInterface &&
              !Modifier.isAbstract(clazz.getModifiers)

          isRawModule && isConcreteClass
        }
        .toSeq
        .sortBy(_.getSimpleName)

    } finally {
      scanResult.close()
    }
  }

  // 4. 生成单个电路
  def generate(clazz: Class[_]): Unit = {

    val name = clazz.getSimpleName.toLowerCase

    println(s"Generating circuit: $name")

    ChiselStage.emitSystemVerilogFile(
      clazz
        .getDeclaredConstructor()
        .newInstance()
        .asInstanceOf[RawModule],
      args = Array("--target-dir", s"generated/$name")
    )

    println(s"Generated circuit: $name")
  }

  // 5. 主程序入口
  args.headOption match {

    case Some("clean") =>
      clean()

    case selected =>

      val modules = discoverModules()

      val targets = selected match {
        case Some(name) =>
          modules.filter(
            _.getSimpleName.equalsIgnoreCase(name)
          )

        case None =>
          modules
      }

      if (targets.isEmpty) {
        println(
          s"Unknown circuit: ${selected.getOrElse("none")}"
        )

        println(
          s"Available circuits: ${
            modules.map(_.getSimpleName).mkString(", ")
          }"
        )
      } else {
        targets.foreach(generate)
      }
  }
}