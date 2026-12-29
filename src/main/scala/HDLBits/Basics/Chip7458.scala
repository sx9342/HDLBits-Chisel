package HDLBits.Basics

import HDLBits.HDLBitsTop
import chisel3.RawModule
import chisel3._
class Chip7458 extends RawModule with HDLBitsTop {
  override def desiredName: String = "top_module"

  // input
  val p1a = IO(Input(Bool()))
  val p2a = IO(Input(Bool()))
  val p2b = IO(Input(Bool()))
  val p2c = IO(Input(Bool()))
  val p2d = IO(Input(Bool()))
  val p1c = IO(Input(Bool()))
  val p1b = IO(Input(Bool()))
  val p1f = IO(Input(Bool()))
  val p1e = IO(Input(Bool()))
  val p1d = IO(Input(Bool()))

  // output
  val p2y = IO(Output(Bool()))
  val p1y = IO(Output(Bool()))

  val p1 = Wire(Bool())
  p1 := p1a & p1c & p1b
  val p2 = Wire(Bool())
  p2 := p1f & p1e & p1d

  val p3 = Wire(Bool())
  p3 := p2a & p2b
  val p4 = Wire(Bool())
  p4 := p2c & p2d

  p1y := p1 | p2
  p2y := p3 | p4
}
