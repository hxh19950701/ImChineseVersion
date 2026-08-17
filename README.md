# I'm Chinese Version

一个 Xposed 模块，用于强制将 MIUI 版本识别为中国大陆版。

## 功能

强制修改 `miui.os.Build.IS_INTERNATIONAL_BUILD` 为 `false`，使 MIUI 应用（如天气应用）将国际版 ROM 识别为中国大陆版。

## 要求

- LSPosed / Xposed Framework
- Android 8.0+

## 安装

1. 安装并激活 Xposed 模块
2. 在 Xposed 管理器中启用此模块
3. 重启设备

## 效果

经测试，MIUI 天气应用可以成功转变为国内版在国际版 MIUI 14 上运行。

## 编译

```bash
./gradlew assembleDebug
```

APK 输出位置: `app/build/outputs/apk/debug/app-debug.apk`
