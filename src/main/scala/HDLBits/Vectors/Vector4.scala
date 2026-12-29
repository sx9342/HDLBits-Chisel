package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util._

class Vector4 extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val in = IO(Input(UInt(8.W)))
  val out = IO(Output(UInt(32.W)))

  out := Cat(Fill(24, in(7)), in)
}