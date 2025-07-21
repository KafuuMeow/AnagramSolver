# 字谜解算器 (AnagramSolver)

![Kotlin](https://img.shields.io/badge/Kotlin-1.9.10-7F52FF?logo=kotlin) ![Compose](https://img.shields.io/badge/Compose_Desktop-1.6.0-4285F4?logo=jetpackcompose) ![Gradle](https://img.shields.io/badge/Gradle-8.5-02303A?logo=gradle) ![License](https://img.shields.io/badge/License-MIT-green.svg) ![Minecraft](https://img.shields.io/badge/Minecraft-CTE_Pack-62B47A?logo=minecraft)

## 🎮 项目背景

**字谜解算器** 是专门为 **Minecraft CTE 整合包** 中的字谜游戏而开发的辅助工具。在 CTE 整合包的游戏过程中，玩家经常需要解决各种字谜谜题来获取资源。

本工具基于 Kotlin 和 Compose Desktop 开发，旨在帮助 Minecraft CTE 玩家快速解决游戏中遇到的英文字谜难题，提升游戏体验。

> **注意**: 此工具专门针对 Minecraft CTE 整合包的字谜系统设计，不具有广泛的通用性。如果您不是 CTE 整合包的玩家，可能无法充分利用此工具的功能。

## 🎯 适用场景

- 🎮 **Minecraft CTE 整合包玩家**: 解决游戏中的字谜谜题
- 🧩 **字谜爱好者**: 快速找出字母组合的所有可能单词
- 📚 **英语学习者**: 通过字谜游戏学习英文单词和释义

## 🚀 核心特性

- **智能字谜解算**：输入任意乱序字母，快速找出所有可能的英文单词
- **双语释义系统**：集成本地词典和在线翻译API，提供准确的中文释义
- **本地优先策略**：优先使用本地词典，网络不可用时仍可正常工作
- **现代化UI界面**：基于 Material Design 设计，支持深色主题
- **快捷操作**：支持回车键快速搜索，提升用户体验
- **实时加载指示**：搜索和翻译过程中提供清晰的加载状态反馈
- **数据来源标识**：清楚标识释义来源（本地词典 📚 或在线翻译 🌐）

## 📸 功能展示

| 搜索界面                               | 词典结果                              |
| -------------------------------------- | ------------------------------------- |
| ![搜索界面](images/search_interface.png) | ![结果展示](images/results_display.png) |

## 🛠 技术架构

| 层级                 | 技术组件                          |
| -------------------- | --------------------------------- |
| **UI层**       | Compose Desktop + Material Design |
| **业务逻辑层** | Kotlin Coroutines + 字谜解算算法  |
| **数据层**     | 本地JSON词典 + MyMemory翻译API    |
| **序列化**     | Kotlinx Serialization             |
| **构建工具**   | Gradle + Kotlin DSL               |

## 📂 项目结构

```
AnagramSolver/
├── .idea/                    # IntelliJ IDEA 配置文件
├── .run/                     # 运行配置
├── gradle/                   # Gradle Wrapper
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   ├── Main.kt              # 主程序入口和UI组件
│   │   │   └── TranslationService.kt # 翻译服务核心逻辑
│   │   └── resources/
│   │       ├── definitions.json     # 本地英文词典 (247,491词)
│   │       └── word_groups.json     # 字母组合索引 (28,700组)
│   └── test/                 # 测试代码
├── build.gradle.kts          # 项目构建配置
├── gradle.properties         # Gradle 属性配置
├── gradlew                   # Gradle Wrapper (Unix)
├── gradlew.bat              # Gradle Wrapper (Windows)
└── settings.gradle.kts      # Gradle 设置
```

## 🛠️ 开发准备

### 环境要求

- **JDK**: ≥17 (推荐使用 JDK 17 或更高版本)
- **Kotlin**: 1.9.10+
- **Gradle**: 8.5+
- **操作系统**: Windows 10+, macOS 10.14+, Linux (Ubuntu 18.04+)

### 快速开始

```bash
# 克隆项目
git clone https://github.com/your-username/AnagramSolver.git
cd AnagramSolver

# 运行开发版本
./gradlew run

# Windows 用户使用
gradlew.bat run
```

### 构建打包

本项目使用 `createDistributable` 任务进行构建，生成可分发的应用程序包：

```bash
# 构建可分发应用程序包
./gradlew createDistributable

# Windows 用户使用
gradlew.bat createDistributable
```

构建完成后，可执行文件将位于：

- **Windows**: `build/compose/binaries/main/app/AnagramSolver/`
- **macOS**: `build/compose/binaries/main/app/AnagramSolver.app/`
- **Linux**: `build/compose/binaries/main/app/AnagramSolver/`

### 🎮 为 Minecraft CTE 玩家的特别说明

1. **快速构建**: 使用 `./gradlew createDistributable` 一键生成游戏辅助工具
2. **便携使用**: 构建后的应用程序可以直接复制到任何位置使用
3. **游戏兼容**: 应用程序设计为轻量级，不会影响 Minecraft 游戏性能

## 🎯 使用指南

### 🎮 Minecraft CTE 整合包使用场景

在 Minecraft CTE 整合包中，您可能会遇到以下字谜情况：

1. **任务字谜**: 某些任务需要解决字谜来获取奖励
2. **机械谜题**: Create 模组中的复杂机械可能包含字谜元素
3. **探索解谜**: 地牢或建筑中的字谜门锁
4. **资源获取**: 通过解决字谜获取稀有材料或配方

### 基本操作

1. **启动应用程序**：运行构建好的可执行文件或使用 `./gradlew run`
2. **输入游戏中的字母**：将 Minecraft 中遇到的乱序字母输入到输入框（如：`cat`, `hello`, `world`）
3. **开始搜索**：点击搜索按钮或按回车键
4. **查看结果**：应用程序会显示所有可能的单词及其中文释义
5. **回到游戏**：将找到的正确单词输入到 Minecraft 中完成谜题

### 高级功能

- **快捷键**：在输入框中按 `Enter` 键快速搜索，适合游戏中快速切换
- **数据来源识别**：
  - 📚 **本地**：来自内置词典的释义（离线可用，适合游戏时使用）
  - 🌐 **在线**：来自网络翻译API的释义
- **实时反馈**：搜索和翻译过程中显示加载状态

### 🎮 游戏使用技巧

- **Alt+Tab 快速切换**: 在 Minecraft 和字谜解算器之间快速切换
- **保持窗口置顶**: 建议将应用窗口设置为置顶，方便游戏时查看
- **批量解谜**: 如果遇到多个字谜，可以依次输入解决

## 🔧 核心算法

### 字谜解算原理

1. **字母排序**：将输入的字母按字典序排序作为索引键
2. **快速查找**：使用预构建的字母组合索引快速定位可能的单词
3. **结果返回**：返回所有匹配的英文单词列表

### 翻译服务策略

1. **本地优先**：首先查询本地词典（247,491个单词）
2. **在线补充**：本地未找到时调用 MyMemory 翻译API
3. **错误处理**：网络异常时提供友好的错误提示

## 📊 数据统计

- **本地词典**: 247,491 个英文单词及释义
- **字母组合**: 28,700 个预索引的字母组合
- **支持语言**: 英文输入 → 中文释义
- **响应时间**: 本地查询 < 10ms，在线翻译 < 3s

## 🤝 贡献指南

欢迎通过 GitHub 提交 PR 或 Issue：

1. **Fork** 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交你的修改 (`git commit -m 'feat: 添加了某个特性'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 创建 **Pull Request**

### 开发规范

- 遵循 Kotlin 编码规范
- 使用有意义的提交信息
- 添加必要的注释和文档
- 确保代码通过所有测试

## 🐛 问题反馈

如果您遇到任何问题或有改进建议，请：

1. 查看 [Issues](https://github.com/your-username/AnagramSolver/issues) 是否已有相关问题
2. 创建新的 Issue 并详细描述问题
3. 提供复现步骤和环境信息

## 📜 开源协议

本项目采用 [MIT License](LICENSE) 开源协议。

## 🙏 致谢

- **Minecraft CTE 整合包** 社区提供的游戏灵感和字谜挑战
- **Kotlin** 和 **Compose Desktop** 团队提供的优秀框架
- **MyMemory** 提供的免费翻译API服务
- 所有为本项目贡献代码和建议的开发者
- CTE 整合包玩家社区的反馈和建议

---

**字谜解算器** 🧩 让 Minecraft CTE 解谜变得更简单 ✨
