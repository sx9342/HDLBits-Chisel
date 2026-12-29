package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util.Cat

class Vector2 extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val in = IO(Input(UInt(32.W)))
  val out = IO(Output(UInt(32.W)))

  out := Cat(
    in(7, 0),
    in(15, 8),
    in(23, 16),
    in(31, 24)
  )
}