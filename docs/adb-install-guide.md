# ADB 安装流程

1. 下载 Android SDK Platform-Tools 解压到 `tools/`(纯英文路径),`adb version` 验证
2. 设置 > 关于本机,连点"版本号"开启开发者模式,打开"USB 调试"
3. 用数据线连接,USB 模式选"传输文件";`adb devices` 并在设备上允许授权
4. `adb install app.apk`;覆盖安装用 `-r`,降级用 `-d`

## 排障
| 现象 | 处理 |
|---|---|
| 找不到开发者选项 | 试"系统版本"/"设备信息"多处连点;记录实际入口到 device-notes |
| `adb devices` 为空 | 换数据线/口;装 OEM 或通用 USB 驱动;设备端切传输模式 |
| `unauthorized` | 设备端重新授权;`adb kill-server` 后重试 |
| `INSTALL_FAILED_*` / 解析包错误 | 多为 Android 9 兼容(minSdk)或签名冲突,换旧版 APK 或先卸载 |
| 应用被后台杀 | 记录;后续研究电池白名单设置 |

## 备选
- 无线调试:`adb connect <ip>:5555`(需设备支持)
- 用 Pi 做常驻 adb 主机(见个人偏好:adb 放 Pi)
