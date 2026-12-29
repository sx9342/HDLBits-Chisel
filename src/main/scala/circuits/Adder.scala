package circuits

import chisel3._

class Adder extends RawModule {
  val io = IO(
    new Bundle {
      val a = Input(UInt(32.W))
      val b = Input(UInt(32.W))
      val out = Output(UInt(32.W))
    }
  )

  io.out := io.a + io.b
}
