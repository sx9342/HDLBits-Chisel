import chisel3._

class ChiselModule extends RawModule {
  override def desiredName: String = "top_module"

  val io = IO(new Bundle {
    // 输入输出端口
  })

  // 电路逻辑
}