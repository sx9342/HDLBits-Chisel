package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._
import chisel3.util.Cat

class VectorGates extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val a = IO(Input(UInt(3.W)))
  val b = IO(Input(UInt(3.W)))

  val out_or_bitwise = IO(Output(UInt(3.W)))
  val out_or_logical = IO(Output(Bool()))
  val out_not = IO(Output(UInt(6.W)))

  // Bitwise OR
  out_or_bitwise := a | b

  // Logical OR
  out_or_logical := a.orR || b.orR

  // Bitwise NOT
  out_not := ~Cat(b, a)
}