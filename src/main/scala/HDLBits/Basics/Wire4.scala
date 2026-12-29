package HDLBits.Basics

import HDLBits.HDLBitsTop
import chisel3._

class Wire4 extends RawModule with HDLBitsTop{
  override def desiredName: String = "top_module"
  val a = IO(Input(Bool()))
  val b = IO(Input(Bool()))
  val c = IO(Input(Bool()))
  val w = IO(Output(Bool()))
  val x = IO(Output(Bool()))
  val y = IO(Output(Bool()))
  val z = IO(Output(Bool()))

  w := a
  x := b
  y := b
  z := c
}
