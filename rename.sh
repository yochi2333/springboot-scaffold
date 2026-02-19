#!/bin/bash
# ============================================================
# Quick Boot Cloud 一键改名脚本
#
# 用法: bash rename.sh <项目名> <模块前缀> <包名>
# 示例: bash rename.sh my-project mp com.mycompany
#
# 执行后会将项目重命名为:
#   项目目录:   my-project/
#   模块名:     mp-common, mp-system, mp-auth ...
#   Java 包名:  com.mycompany.*
#   启动类:     MyProjectSystemApplication 等
#   数据库名:   mycompany_db
# ============================================================

set -e

# ==================== 参数校验 ====================
PROJECT_NAME=$1
MODULE_PREFIX=$2
BASE_PACKAGE=$3

if [ -z "$PROJECT_NAME" ] || [ -z "$MODULE_PREFIX" ] || [ -z "$BASE_PACKAGE" ]; then
    echo "用法: bash rename.sh <项目名> <模块前缀> <包名>"
    echo ""
    echo "参数说明:"
    echo "  项目名      顶层目录名和 Maven 项目名 (如 my-project)"
    echo "  模块前缀    子模块名前缀 (如 mp，则模块为 mp-common, mp-system 等)"
    echo "  包名        Java 基础包名 (如 com.mycompany)"
    echo ""
    echo "示例:"
    echo "  bash rename.sh my-project mp com.mycompany"
    echo "  bash rename.sh hello-cloud hc io.github.hello"
    exit 1
fi

# 校验包名格式
if ! echo "$BASE_PACKAGE" | grep -qE '^[a-z][a-z0-9]*(\.[a-z][a-z0-9]*)+$'; then
    echo "错误: 包名格式不正确，应为小写字母+数字，至少两段 (如 com.example)"
    exit 1
fi

# 校验模块前缀
if ! echo "$MODULE_PREFIX" | grep -qE '^[a-z][a-z0-9]*$'; then
    echo "错误: 模块前缀应为小写字母+数字，不含特殊字符 (如 mp)"
    exit 1
fi

# ==================== 派生变量 ====================
PACKAGE_PATH=$(echo "$BASE_PACKAGE" | tr '.' '/')
PACKAGE_LAST=$(echo "$BASE_PACKAGE" | awk -F. '{print $NF}')

# 类名前缀: my-project → MyProject
CLASS_PREFIX=""
IFS='-' read -ra PARTS <<< "$PROJECT_NAME"
for part in "${PARTS[@]}"; do
    first=$(echo "${part:0:1}" | tr '[:lower:]' '[:upper:]')
    CLASS_PREFIX+="${first}${part:1}"
done

DB_NAME="${PACKAGE_LAST}_db"
VERSION_PROP="${MODULE_PREFIX}.version"

echo "======================================"
echo "  Quick Boot Cloud 一键改名"
echo "======================================"
echo ""
echo "  项目名:       $PROJECT_NAME"
echo "  模块前缀:     ${MODULE_PREFIX}-*"
echo "  Java 包名:    $BASE_PACKAGE"
echo "  类名前缀:     ${CLASS_PREFIX}*"
echo "  数据库名:     $DB_NAME"
echo "  版本属性:     \${${VERSION_PROP}}"
echo ""
echo "  模块示例:     ${MODULE_PREFIX}-common, ${MODULE_PREFIX}-system, ${MODULE_PREFIX}-auth"
echo "  启动类示例:   ${CLASS_PREFIX}SystemApplication"
echo ""
read -p "确认开始重命名? (y/n): " confirm
if [ "$confirm" != "y" ] && [ "$confirm" != "Y" ]; then
    echo "已取消"
    exit 0
fi

echo ""

# ==================== Step 1: 文本替换 ====================
echo "[1/5] 替换文件内容..."

find . -type f \( -name "*.java" -o -name "*.xml" -o -name "*.yml" -o -name "*.yaml" \
    -o -name "*.imports" -o -name "*.md" -o -name "*.sql" \) \
    ! -path "*/target/*" ! -path "*/.idea/*" ! -name "rename.sh" \
    -exec sed -i \
    -e "s/com\.quickboot/${BASE_PACKAGE//./\\.}/g" \
    -e "s|com/quickboot|${PACKAGE_PATH}|g" \
    -e "s/QuickBoot/${CLASS_PREFIX}/g" \
    -e "s/qbc-common-core/${MODULE_PREFIX}-common-core/g" \
    -e "s/qbc-common-redis/${MODULE_PREFIX}-common-redis/g" \
    -e "s/qbc-common-mybatis/${MODULE_PREFIX}-common-mybatis/g" \
    -e "s/qbc-common-swagger/${MODULE_PREFIX}-common-swagger/g" \
    -e "s/qbc-common-security/${MODULE_PREFIX}-common-security/g" \
    -e "s/qbc-common-log/${MODULE_PREFIX}-common-log/g" \
    -e "s/qbc-common/${MODULE_PREFIX}-common/g" \
    -e "s/qbc-api-system/${MODULE_PREFIX}-api-system/g" \
    -e "s/qbc-api/${MODULE_PREFIX}-api/g" \
    -e "s/qbc-gateway/${MODULE_PREFIX}-gateway/g" \
    -e "s/qbc-auth/${MODULE_PREFIX}-auth/g" \
    -e "s/qbc-system/${MODULE_PREFIX}-system/g" \
    -e "s/qbc-gen/${MODULE_PREFIX}-gen/g" \
    -e "s/qbc-monitor/${MODULE_PREFIX}-monitor/g" \
    -e "s/qbc-file/${MODULE_PREFIX}-file/g" \
    -e "s/qbc-modules/${MODULE_PREFIX}-modules/g" \
    -e "s/quick-boot-cloud/${PROJECT_NAME}/g" \
    -e "s/Quick Boot Cloud/${CLASS_PREFIX}/g" \
    -e "s/qbc\.version/${VERSION_PROP}/g" \
    -e "s/quickboot_db/${DB_NAME}/g" \
    -e "s/quickboot/${PACKAGE_LAST}/g" \
    {} \;

echo "    完成"

# ==================== Step 2: 重命名 Java 包目录 ====================
echo "[2/5] 重命名 Java 包目录 (com/quickboot → ${PACKAGE_PATH})..."

find . -type d -path "*/com/quickboot" ! -path "*/target/*" | sort -r | while read dir; do
    java_root="${dir%com/quickboot}"
    mkdir -p "${java_root}${PACKAGE_PATH}"
    if [ "$(ls -A "$dir" 2>/dev/null)" ]; then
        mv "$dir"/* "${java_root}${PACKAGE_PATH}/"
    fi
    rm -rf "$dir"
    # 清理可能为空的父目录
    parent="$dir"
    while true; do
        parent=$(dirname "$parent")
        [ "$parent" = "${java_root%/}" ] && break
        rmdir "$parent" 2>/dev/null || break
    done
done

echo "    完成"

# ==================== Step 3: 重命名启动类文件 ====================
echo "[3/5] 重命名启动类文件..."

find . -name "QuickBoot*Application.java" ! -path "*/target/*" | while read f; do
    dir=$(dirname "$f")
    old_name=$(basename "$f")
    new_name=$(echo "$old_name" | sed "s/QuickBoot/${CLASS_PREFIX}/")
    if [ "$old_name" != "$new_name" ]; then
        mv "$f" "$dir/$new_name"
        echo "    $old_name → $new_name"
    fi
done

echo "    完成"

# ==================== Step 4: 重命名模块目录 ====================
echo "[4/5] 重命名模块目录 (qbc-* → ${MODULE_PREFIX}-*)..."

# common 子模块
for sub in common-core common-redis common-mybatis common-swagger common-security common-log; do
    [ -d "qbc-common/qbc-${sub}" ] && mv "qbc-common/qbc-${sub}" "qbc-common/${MODULE_PREFIX}-${sub}"
done
# api 子模块
[ -d "qbc-api/qbc-api-system" ] && mv "qbc-api/qbc-api-system" "qbc-api/${MODULE_PREFIX}-api-system"
# modules 子模块
for sub in system gen monitor file; do
    [ -d "qbc-modules/qbc-${sub}" ] && mv "qbc-modules/qbc-${sub}" "qbc-modules/${MODULE_PREFIX}-${sub}"
done
# 父模块
[ -d "qbc-common" ]  && mv "qbc-common"  "${MODULE_PREFIX}-common"
[ -d "qbc-api" ]     && mv "qbc-api"     "${MODULE_PREFIX}-api"
[ -d "qbc-modules" ] && mv "qbc-modules" "${MODULE_PREFIX}-modules"
[ -d "qbc-gateway" ] && mv "qbc-gateway" "${MODULE_PREFIX}-gateway"
[ -d "qbc-auth" ]    && mv "qbc-auth"    "${MODULE_PREFIX}-auth"

echo "    完成"

# ==================== Step 5: 重命名项目根目录 ====================
echo "[5/5] 重命名项目根目录..."

cd ..
if mv "quick-boot-cloud" "$PROJECT_NAME" 2>/dev/null; then
    echo "    quick-boot-cloud → $PROJECT_NAME"
    FINAL_DIR="$PROJECT_NAME"
else
    echo "    自动重命名失败 (目录被占用)，请手动重命名为: $PROJECT_NAME"
    FINAL_DIR="quick-boot-cloud"
fi

echo ""
echo "======================================"
echo "  重命名完成!"
echo "======================================"
echo ""
echo "后续步骤:"
if [ "$FINAL_DIR" != "$PROJECT_NAME" ]; then
    echo "  1. 手动将 quick-boot-cloud 重命名为 $PROJECT_NAME"
    echo "  2. cd $PROJECT_NAME"
    echo "  3. mvn clean compile"
else
    echo "  cd $PROJECT_NAME && mvn clean compile"
fi
echo ""
