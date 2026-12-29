package HDLBits.Basics

import HDLBits.HDLBitsTop
import chisel3.RawModule
import chisel3._
class WireDecl extends RawModule with HDLBitsTop {
  override def desiredName: String = "top_module"


  val a = IO(Input(Bool()))
  val b = IO(Input(Bool()))
  val c = IO(Input(Bool()))
  val d = IO(Input(Bool()))
  val out = IO(Output(Bool()))
  val out_n = IO(Output(Bool()))

  out := a & b | c & d
  out_n := ~out

}
