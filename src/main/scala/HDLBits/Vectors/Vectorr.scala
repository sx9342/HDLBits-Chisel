package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util.Cat

class Vectorr extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val in = IO(Input(UInt(8.W)))
  val out = IO(Output(UInt(8.W)))

  out := Cat(
    in(0),
    in(1),
    in(2),
    in(3),
    in(4),
    in(5),
    in(6),
    in(7)
  )
}