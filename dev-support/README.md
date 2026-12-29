# DailyMart 代码格式

在项目根目录使用 JDK 17 执行 `mvn install`。Maven 在 `process-sources` 阶段格式化 Java 源码和测试代码，再在 `verify` 阶段检查格式。执行 `mvn compile`、`mvn test` 或 `mvn package` 也会经过 `process-sources`，因此可能改写工作区里的 Java 文件。

单独调用 Spotless 时排除独立的 BOM 模块 `dailymart-dependencies`，它没有 Java 源码，也没有继承根 POM 的插件配置。

```sh
# 格式化 Java 源码和测试代码，会修改文件
mvn -pl '!dailymart-dependencies' spotless:apply

# 只检查格式
mvn -pl '!dailymart-dependencies' spotless:check
```

只处理单个模块时，可执行 `mvn -pl :dailymart-customer-domain spotless:apply`。

格式规则见 [Eclipse Formatter 配置](dailymart_spotless_formatter.xml)。已有多行 `/* ... */` 文件头时，Spotless 在原注释首行添加 `DailyMart`，保留原文。没有文件头时使用[文件头模板](license-header)。
