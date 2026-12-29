package HDLBits.Basics

import HDLBits.HDLBitsTop
import chisel3.RawModule
import chisel3._
class NotGate extends RawModule with HDLBitsTop {
  override def desiredName: String = "top_module"
  val in = IO(Input(Bool()))
  val out = IO(Output(Bool()))

  out := ~in

}
