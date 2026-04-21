# Direction HUD

`Direction HUD` 是一个基于 NeoForge `26.1.2` 的客户端方向 HUD Mod。

当前版本已经将原先依赖贴图资源的方向条改为纯代码绘制，支持在屏幕顶部显示八方向方位、上下边线、中间半透明条、三角指示，以及可选的坐标显示。

## 项目特性

- 支持 `N / NE / E / SE / S / SW / W / NW` 八方向文本显示
- 北方 `N` 可单独高亮为红色
- 支持上下白线、黑色包边、中间半透明背景的 HUD 样式
- 三角指示与方向文字同步显示
- HUD 左右边缘支持线性渐隐
- 渐隐会同时作用于背景、边线、黑色包边、三角和方向文字
- 坐标显示独立配置，可单独开关
- 坐标支持字号、离 HUD 条距离、横向间距、小数位数调节
- 支持沉浸模式：仅在玩家背包中带有指南针时显示 HUD
- 提供中英文配置界面文本

## 运行环境

- Minecraft: `26.1.2`
- NeoForge: `26.1.2.22-beta`
- Java: `25`

## 开发与调试

本项目使用 Gradle 构建。

### 常用命令

```powershell
./gradlew build
```

用于完整编译、测试并构建 jar。

```powershell
./gradlew runClient
```

用于启动客户端开发环境进行 HUD 效果验证。

```powershell
./gradlew test
```

用于仅运行测试。

## 当前 HUD 配置项

客户端配置位于运行目录下的 `run/config/directionhud-client.toml`。

### HUD 设置

- `enabled`
  是否启用方向 HUD
- `immersiveCompass`
  是否仅在玩家携带指南针时显示
- `colorNorth`
  是否将北方 `N` 高亮为红色
- `invertCompass`
  是否反转方向滚动方向
- `xOffset`
  HUD 水平偏移
- `yOffset`
  HUD 垂直偏移
- `barHeight`
  中间半透明条高度
- `lineThickness`
  上下边线厚度
- `lineLength`
  HUD 总长度
- `edgeFadeEnabled`
  是否启用左右边缘渐隐
- `edgeFadeOpacity`
  HUD 最左与最右边缘保留的不透明度百分比

### 坐标显示设置

- `enabled`
  是否启用坐标显示
- `fontSize`
  坐标字号
- `offsetY`
  坐标离 HUD 条距离
- `spacing`
  三个坐标值之间的横向间距
- `decimals`
  坐标显示的小数位数

## 主要源码结构

### Mod 入口

- [DirectionHud.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/DirectionHud.java)
  主 Mod 入口，负责注册客户端配置
- [DirectionHudClient.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/DirectionHudClient.java)
  客户端入口，负责注册 HUD GUI Layer 和配置界面

### HUD 渲染

- [DirectionHudOverlay.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/hud/DirectionHudOverlay.java)
  HUD 主渲染逻辑，包括背景、边线、渐隐、方向文字、三角和坐标显示
- [CompassLayout.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/hud/CompassLayout.java)
  方向文本的排布与旋转换算
- [CompassChromeLayout.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/hud/CompassChromeLayout.java)
  HUD 外框、边线、三角几何布局
- [HudFadeProfile.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/hud/HudFadeProfile.java)
  HUD 左右边缘渐隐透明度计算
- [CoordinateDisplay.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/hud/CoordinateDisplay.java)
  坐标显示格式化与排布辅助

### 配置与语言

- [Config.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/java/com/hjsmc/directionhud/Config.java)
  全部客户端配置项定义
- [en_us.json](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/resources/assets/directionhud/lang/en_us.json)
  英文语言文件
- [zh_cn.json](/D:/mc/moddev/directionhud-neo-26.1.2/src/main/resources/assets/directionhud/lang/zh_cn.json)
  中文语言文件

## 测试

当前项目包含以下 HUD 相关测试：

- [CompassLayoutTest.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/test/java/com/hjsmc/directionhud/hud/CompassLayoutTest.java)
- [CompassChromeLayoutTest.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/test/java/com/hjsmc/directionhud/hud/CompassChromeLayoutTest.java)
- [CoordinateDisplayTest.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/test/java/com/hjsmc/directionhud/hud/CoordinateDisplayTest.java)
- [HudFadeProfileTest.java](/D:/mc/moddev/directionhud-neo-26.1.2/src/test/java/com/hjsmc/directionhud/hud/HudFadeProfileTest.java)

## 说明

这是一个以客户端 HUD 表现为核心的 Mod 项目，当前重点是方向 HUD 的视觉表现、配置可调性以及 NeoForge 环境下的稳定运行。
