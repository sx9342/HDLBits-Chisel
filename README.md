# HDLBits-Chisel

使用 **Scala + Chisel** 完成 [HDLBits](https://hdlbits.01xz.net/) 硬件设计练习。

本项目将 HDLBits 中的 Verilog 练习逐步转换为 Chisel 实现，通过编写 Scala 代码生成 SystemVerilog，加深对数字逻辑设计、硬件描述语言以及 Chisel 编程模型的理解。

## 1. 项目介绍

HDLBits 是一个面向数字逻辑设计初学者的在线练习平台，提供了大量从基础逻辑门到复杂时序电路的 Verilog 练习。

本项目使用 Chisel 重新实现这些练习，主要学习内容包括：

- Chisel 基础语法与硬件类型系统
- 组合逻辑与时序逻辑设计
- 位运算、向量操作与信号拼接
- 模块定义与模块组合
- SystemVerilog 代码生成
- Scala 在硬件描述中的应用

项目中的每道练习尽量保持与 HDLBits 原题一致的模块接口，方便将生成的 SystemVerilog 提交到 HDLBits 进行编译和仿真验证。

## 2. 开发环境

| 组件 | 版本 |
|---|---|
| Java | 17 |
| Scala | 2.13.18 |
| Chisel | 7.17.0 |
| sbt | 2.1.4 |
| HDL 输出格式 | SystemVerilog |

## 3. 项目结构

```text
HDLBits-Chisel/
├── build.sbt
├── project/
│   └── build.properties
│
├── src/
│   └── main/
│       └── scala/
│           ├── Main.scala
│           │
│           ├── HDLBits/
│           │   ├── HDLBitsTop.scala
│           │   │
│           │   ├── GettingStarted/
│           │   │   ├── GettingStarted.scala
│           │   │   └── Zero.scala
│           │   │
│           │   ├── Basics/
│           │   │   └── Wire.scala
│           │   │
│           │   └── Vectors/
│           │       └── ...
│           │
│           └── circuits/
│               └── ...
│
└── generated/
    └── ...
```

目录说明：

| 路径 | 说明 |
|---|---|
| `Main.scala` | 项目入口，负责发现练习模块并生成 SystemVerilog |
| `HDLBitsTop.scala` | 练习模块使用的基础 Trait |
| `HDLBits/GettingStarted/` | HDLBits 入门练习 |
| `HDLBits/Basics/` | 基础逻辑练习 |
| `HDLBits/Vectors/` | 向量与位操作练习 |
| `circuits/` | 其他电路练习 |
| `generated/` | 生成的 SystemVerilog 文件 |

## 4. 快速开始

### 4.1 克隆项目

```bash
git clone <repository-url>
cd HDLBits-Chisel
```

### 4.2 编译项目

```bash
sbt compile
```

### 4.3 生成 SystemVerilog

生成指定练习：

```bash
sbt "runMain Main Zero"
```

其中 `Zero` 是练习模块的类名。

生成所有已发现的练习模块：

```bash
sbt run
```

清理生成目录：

```bash
sbt "runMain Main clean"
```

生成的 SystemVerilog 文件位于：

```text
generated/<module-name>/
```

具体输出文件以 Chisel 生成结果为准。

## 5. 如何添加一道练习

以 HDLBits 的 `Vector0` 为例。

### 5.1 创建 Scala 文件

在对应练习目录下创建：

```text
src/main/scala/HDLBits/Vectors/Vector0.scala
```

### 5.2 编写 Chisel 模块

```scala
package HDLBits.Vectors

import HDLBits.HDLBitsTop
import chisel3._

class Vector0 extends RawModule with HDLBitsTop {

  override def desiredName: String = "top_module"

  val in = IO(Input(UInt(3.W)))

  val out = IO(Output(UInt(3.W)))

  out := in
}
```

### 5.3 生成 SystemVerilog

```bash
sbt "runMain Main Vector0"
```

生成后检查输出目录中的 SystemVerilog 文件。

### 5.4 提交 HDLBits 验证

将生成的 SystemVerilog 内容复制到对应 HDLBits 题目的提交区域，检查编译和仿真结果。

注意：HDLBits 对模块名和端口名称有明确要求，因此需要保证：

- 顶层模块名称为 `top_module`。
- 输入输出端口名称与题目一致。
- 端口位宽与题目一致。
- 电路行为与题目要求一致。

## 6. 常用 Chisel 语法

项目中会经常用到以下操作。

### 基础类型

| Chisel | 说明 |
|---|---|
| `Bool()` | 1-bit 布尔类型 |
| `UInt(8.W)` | 8-bit 无符号整数 |
| `SInt(8.W)` | 8-bit 有符号整数 |
| `Input(...)` | 输入方向 |
| `Output(...)` | 输出方向 |
| `IO(...)` | 定义模块端口 |
| `Wire(...)` | 定义组合连线 |

### 位运算

| Chisel | 说明 |
|---|---|
| `a & b` | 按位与 |
| `a \| b` | 按位或 |
| `a ^ b` | 按位异或 |
| `~a` | 按位取反 |
| `a.andR` | 归约与 |
| `a.orR` | 归约或 |
| `a.xorR` | 归约异或 |

### 向量操作

| Chisel | 说明 |
|---|---|
| `Cat(a, b)` | 拼接信号 |
| `Fill(4, a)` | 将信号重复 4 次 |
| `a(3)` | 选取第 3 位 |
| `a(7, 4)` | 选取第 7 到第 4 位 |

## 7. 学习目标

通过 HDLBits 练习逐步掌握：

1. Chisel 的基本语法和硬件类型。
2. 组合逻辑的描述与实现。
3. 时序逻辑、寄存器和状态机。
4. 模块化设计与层次化电路组合。
5. SystemVerilog 生成及仿真验证。
6. 使用 Scala 编写可复用的硬件描述代码。

后续将继续扩展练习范围，并尝试将 Chisel 应用于更完整的数字电路和处理器设计。

## 8. 参考资料

- [HDLBits](https://hdlbits.01xz.net/)
- [Chisel Documentation](https://www.chisel-lang.org/docs/)
- [Chisel GitHub](https://github.com/chipsalliance/chisel)
- [Scala Documentation](https://docs.scala-lang.org/)