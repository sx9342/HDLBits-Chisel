
scalaVersion := "2.13.18"

val chiselVersion = "7.17.0"

lazy val root = rootProject
  .settings(
    name := "HDLBits-Chisel",

    libraryDependencies ++= Seq(
      "org.chipsalliance" %% "chisel" % chiselVersion,
      "io.github.classgraph" % "classgraph" % "4.8.179"
    ),

    addCompilerPlugin(
      "org.chipsalliance" % "chisel-plugin" %
        chiselVersion cross CrossVersion.full
    )
  )
