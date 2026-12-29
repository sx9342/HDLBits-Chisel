package circuits

import chisel3._

class AndGate extends RawModule {
  val io = IO(new Bundle {
    val a = Input(Bool())
    val b = Input(Bool())
    val out = Output(Bool())
  })

  io.out := io.a && io.b
}