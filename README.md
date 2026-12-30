# 健身房会员管理系统（Java Swing + MySQL）

## 一、工程结构

```
GymSystem
├── src/com/gym
│   ├── entity    Admin、Member、Card、Record、CardType、Coach、Booking
│   ├── dao       DBUtil、AdminDAO、MemberDAO、CardDAO、RecordDAO、
│   │             CardTypeCatalog、CoachDAO
│   └── view      MsgUtil、LoginFrame、MainFrame、MemberPanel、
│                 MemberAddDialog、MemberEditDialog、CardPanel、RecordPanel、CoachPanel
├── lib           MySQL 驱动 mysql-connector-j-8.0.33.jar
├── sql           数据库初始化脚本 gym_db.sql
├── out           编译输出目录
└── GymSystem.iml IDEA 工程配置
```

## 二、运行环境

- JDK：OpenJDK 27
- IDE：IntelliJ IDEA 2026.2.3
- 数据库：MySQL 8.0（私有实例，端口 3307；驱动已放入 lib）

### 数据库连接信息

| 项目 | 值 |
| --- | --- |
| 主机 | 127.0.0.1 |
| 端口 | 3307 |
| 库名 | gym_db |
| 账号 | root |
| 密码 | 123456 |
| 数据目录 | `db-data`（随工程保存，重启不丢数据） |

> 说明：本机系统服务 MySQL80 无法启动，故在工程内 `db-data` 目录下初始化了一个私有 MySQL 实例，监听 3307。所有会员、会员卡、收费记录、教练、预约数据都写入该实例，关闭程序或重启后数据仍然保留。

## 三、在 IDEA 中打开与运行

1. IDEA → Open → 选择 `D:\Java\GymSystem` 目录，信任工程。
2. `File → Project Structure → Project`，SDK 选本机 openjdk-27。
3. 驱动 jar 已通过 `.iml` 作为模块库引入，无需手动添加。
4. 运行入口：`src/com/gym/view/LoginFrame.java`，右键 Run `main`。
5. 默认登录账号：`admin`，密码：`123456`。

## 四、卡种与售价（与参考站点一致）

| 卡种 | 期限 | 售价 | 原价 |
| --- | --- | --- | --- |
| 年卡 | 365 天 | ¥599 | ¥899 |
| 季卡 | 90 天 | ¥279 | ¥339 |
| 双月卡 | 60 天 | ¥189 | ¥199 |
| 月卡 | 30 天 | ¥99 | ¥138 |
| 15天卡 | 15 天 | ¥69 | ¥99 |
| 周卡 | 7 天 | ¥49 | ¥69 |
| 1天卡 | 1 次 | ¥15.8 | ¥20 |
| 新人单次体验卡（限新客） | 1 次 | ¥9.9 | ¥158 |

## 五、功能说明（成员 B：前端页面与交互）

- 登录页：品牌横幅、账号密码校验、错误提示。
- 首页：品牌与地址栏、操作员信息、左侧菜单切换。
- 会员管理页：关键字 / 卡种查询、分页、新增、修改、删除、手机号查重。
- 办卡页：选择会员与卡种后自动带出售价、期限与原价，并按期限推算到期日期；办卡后自动生成收费记录。
- 收费记录页：按会员姓名、日期区间分页查询。
- 私教预约页：私教墙（李/王/陈/刘教练）、选择日期与时段、立即预约、我的预约列表。
- 交互：表单校验、弹窗提示、确认框、表格选中联动、分页按钮。

## 六、数据库说明

- 初始化脚本：`sql/gym_db.sql`（6 张表：admin、member、card、record、coach、booking），已在 3307 实例执行过一次。
- 连接配置集中在 `src/com/gym/dao/DBUtil.java`（地址、端口、账号、密码）。
- DAO 层（Admin/Member/Card/Record/Coach）全部使用 JDBC 读写 MySQL，新增、修改、删除、办卡、预约、级联清理都会实时落库；连接失败时方法返回空数据，界面不会崩溃。
- 双击工程根目录 `启动系统.bat`：脚本会自动拉起 3307 MySQL 实例（若未运行），再启动登录窗口。
- 若本机重启后直接在 IDEA 运行，需先保证 3307 实例已启动（运行 `启动系统.bat` 或手动启动 mysqld）。
