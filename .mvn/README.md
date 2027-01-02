保留此目录，方便 Maven 从子模块启动时向上定位项目根目录。
根 POM 中的 Spotless 通过 `${maven.multiModuleProjectDirectory}` 读取
[`dev-support`](../dev-support/README.md) 下的格式化配置和文件头模板。
