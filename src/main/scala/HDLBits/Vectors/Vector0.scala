package circuits

import HDLBits.HDLBitsTop
import chisel3._

class Vector0 extends RawModule with HDLBitsTop{
  override def desiredName: String = "top_module"
  val vec = IO(Input(UInt(3.W)))
  val outv = IO(Output(UInt(3.W)))
  val o0 = IO(Output(Bool()))
  val o1 = IO(Output(Bool()))
  val o2 = IO(Output(Bool()))

  outv := vec
  o0 := vec(0)
  o1 := vec(1)
  o2 := vec(2)

}