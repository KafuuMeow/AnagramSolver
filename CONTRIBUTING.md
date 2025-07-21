# 贡献指南

感谢您对字谜解算器项目的关注！我们欢迎各种形式的贡献。

## 🤝 如何贡献

### 报告问题

如果您发现了bug或有功能建议：

1. 查看 [Issues](https://github.com/your-username/AnagramSolver/issues) 确认问题是否已存在
2. 如果是新问题，请创建一个新的 Issue
3. 详细描述问题，包括：
   - 操作系统和版本
   - Java/Kotlin 版本
   - 复现步骤
   - 期望行为 vs 实际行为
   - 相关截图（如果适用）

### 提交代码

1. **Fork** 项目到您的 GitHub 账户
2. **Clone** 您的 fork 到本地：
   ```bash
   git clone https://github.com/your-username/AnagramSolver.git
   ```
3. 创建新的特性分支：
   ```bash
   git checkout -b feature/your-feature-name
   ```
4. 进行您的修改
5. 确保代码符合项目规范
6. 提交您的修改：
   ```bash
   git commit -m "feat: 添加了某个特性"
   ```
7. 推送到您的分支：
   ```bash
   git push origin feature/your-feature-name
   ```
8. 创建 **Pull Request**

## 📝 代码规范

### Kotlin 编码规范

- 遵循 [Kotlin 官方编码规范](https://kotlinlang.org/docs/coding-conventions.html)
- 使用有意义的变量和函数名
- 添加适当的注释，特别是对复杂逻辑的解释
- 保持函数简洁，单一职责

### 提交信息规范

使用 [Conventional Commits](https://www.conventionalcommits.org/) 格式：

- `feat:` 新功能
- `fix:` 修复bug
- `docs:` 文档更新
- `style:` 代码格式调整
- `refactor:` 代码重构
- `test:` 测试相关
- `chore:` 构建过程或辅助工具的变动

示例：
```
feat: 添加键盘快捷键支持
fix: 修复翻译API超时问题
docs: 更新安装指南
```

## 🧪 测试

在提交 PR 之前，请确保：

1. 代码能够正常编译：`./gradlew build`
2. 应用程序能够正常运行：`./gradlew run`
3. 新功能有相应的测试用例
4. 所有测试通过：`./gradlew test`

## 📋 开发环境设置

1. 安装 JDK 17+
2. 安装 IntelliJ IDEA（推荐）或其他 Kotlin IDE
3. Clone 项目并导入到 IDE
4. 运行 `./gradlew run` 确保环境正常

## 🎯 贡献方向

我们特别欢迎以下方面的贡献：

- **性能优化**：提升字谜解算速度
- **UI/UX改进**：更好的用户界面和体验
- **多语言支持**：支持更多语言的翻译
- **新功能**：字谜生成器、难度分级等
- **文档完善**：用户指南、API文档等
- **测试覆盖**：单元测试、集成测试
- **跨平台优化**：改进不同操作系统的兼容性

## 📞 联系我们

如果您有任何问题或建议，可以通过以下方式联系：

- 创建 [GitHub Issue](https://github.com/your-username/AnagramSolver/issues)
- 发送邮件到：your-email@example.com

## 🙏 致谢

感谢所有为项目做出贡献的开发者！您的每一个贡献都让这个项目变得更好。

---

再次感谢您的贡献！🎉