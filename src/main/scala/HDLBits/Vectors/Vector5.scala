package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util._

class Vector5 extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val a = IO(Input(Bool()))
  val b = IO(Input(Bool()))
  val c = IO(Input(Bool()))
  val d = IO(Input(Bool()))
  val e = IO(Input(Bool()))

  val out = IO(Output(UInt(25.W)))

  val upper = Cat(
    Fill(5, a),
    Fill(5, b),
    Fill(5, c),
    Fill(5, d),
    Fill(5, e)
  )

  val lower = Fill(5, Cat(a, b, c, d, e))

  out := ~(upper ^ lower)
}