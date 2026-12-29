package HDLBits.Basics

import HDLBits.HDLBitsTop
import chisel3.RawModule
import chisel3._
class XNORGate extends RawModule with HDLBitsTop {
  override def desiredName: String = "top_module"


  val a = IO(Input(Bool()))
  val b = IO(Input(Bool()))
  val out = IO(Output(Bool()))

  out := ~(a ^ b)
}
