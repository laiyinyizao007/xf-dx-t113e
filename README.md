# XF-DX-T113E 研究项目

科大讯飞智能办公本 MAX(型号 XF-DX-T113E,13.3" E-Ink)的系统与第三方 App 研究。

## 目标
1. 摸清硬件/系统底细(SoC、Android 版本、分区、Bootloader 状态)
2. 通过 ADB 安装第三方 App,记录兼容性与墨水屏适配情况
3. 评估可改动系统的空间(仅记录,不做破坏性操作)

## 目录
| 路径 | 用途 |
|---|---|
| `docs/device-notes.md` | 设备信息(区分已验证/待验证) |
| `docs/adb-install-guide.md` | ADB 安装流程与排障 |
| `docs/app-compat.md` | App 兼容性记录表 |
| `scripts/probe.sh` | 连接后一键采集设备信息到 `dumps/` |
| `apks/` `tools/` `dumps/` | APK、platform-tools、采集结果(不入库) |

## 快速开始
1. 下载 platform-tools 解压到 `tools/`
2. 设备开启 USB 调试,连接电脑
3. `bash scripts/probe.sh`
