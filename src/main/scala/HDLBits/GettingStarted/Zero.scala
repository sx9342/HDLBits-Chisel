package HDLBits.GettingStarted

import HDLBits.HDLBitsTop
import chisel3._

class Zero extends RawModule with HDLBitsTop {
  override def desiredName: String = "top_module"

  val zero = IO(Output(Bool()))

  zero := 0.B

  // 电路逻辑
}