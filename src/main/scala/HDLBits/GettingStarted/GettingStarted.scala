package HDLBits.GettingStarted

import HDLBits.HDLBitsTop
import chisel3._

class GettingStarted extends RawModule with HDLBitsTop{
  override def desiredName: String = "top_module"
  val one = IO(Output(Bool()))
  one := true.B;
}
