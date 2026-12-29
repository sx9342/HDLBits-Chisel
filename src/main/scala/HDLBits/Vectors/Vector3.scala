package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util.Cat

class Vector3 extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val a = IO(Input(UInt(5.W)))
  val b = IO(Input(UInt(5.W)))
  val c = IO(Input(UInt(5.W)))
  val d = IO(Input(UInt(5.W)))
  val e = IO(Input(UInt(5.W)))
  val f = IO(Input(UInt(5.W)))

  val w = IO(Output(UInt(8.W)))
  val x = IO(Output(UInt(8.W)))
  val y = IO(Output(UInt(8.W)))
  val z = IO(Output(UInt(8.W)))

  val temp = Cat(a, b, c, d, e, f, "b11".U)
  w := temp(31, 24)
  x := temp(23, 16)
  y := temp(15, 8)
  z := temp(7, 0)
}