#!/usr/bin/env bash
# 采集设备信息到 dumps/<时间戳>/ ;只读操作,不修改设备
set -u
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
ADB="${ADB:-$ROOT/tools/platform-tools/adb}"
command -v "$ADB" >/dev/null 2>&1 || ADB=adb
OUT="$ROOT/dumps/$(date +%Y%m%d-%H%M%S)"
mkdir -p "$OUT"
"$ADB" devices -l | tee "$OUT/devices.txt"
run() { name="$1"; shift; "$ADB" shell "$@" > "$OUT/$name.txt" 2>&1; }
run getprop getprop
run uname uname -a
run cpuinfo cat /proc/cpuinfo
run meminfo cat /proc/meminfo
run partitions cat /proc/partitions
run packages pm list packages -f
run features pm list features
run display dumpsys display
run wm 'wm size; wm density'
echo "已输出到 $OUT"
echo "注意:getprop 可能含序列号等标识,分享前先脱敏"
