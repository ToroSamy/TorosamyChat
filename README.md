# TorosamyChat

频道化聊天格式插件：自定义频道与消息模板、@提醒、静默/拉黑/禁言、字体颜色开关，以及物品与背包展示。

## 功能特性

- 频道由 `Channels/*.yml` 定义，可配置启用状态、优先级、进入权限与接收范围（`All` / `World` / `Channel`），文件名即频道名。
- `/chat select <频道>` 切换频道（需拥有该频道权限）；当前频道无权限时，发言会自动回落到有权限的频道。
- 频道消息由多个 `module` 片段拼接，每段可设置权限、悬停文本与点击建议命令；默认模板演示了 Vault 前缀、DeluxeTags、公会、Multiverse 世界别名等占位符。
- 玩家 `@玩家名` 可提醒对方，`[at]` 可提醒全体；被提醒者会收到标题与音效，可用 `/chat mention toggle` 屏蔽（拥有强制提醒权限的发送者不受屏蔽影响）。
- `/chat silence toggle` 开启静默后，自己的消息只对自己与控制台可见，同时也收不到他人消息。
- `/chat ignore <玩家>` 双向拉黑，双方互相收不到消息；私聊同样受静默与拉黑限制。
- `/chat mute <玩家>` 切换禁言，被禁言者发言会被拦截并提示。
- `/msg`、`/tell` 私聊，双方消息都带悬停提示与点击补全回复。
- 字体开关：粗体、斜体、下划线、删除线；`/chat color <颜色>` 选择颜色，`/chat gradient toggle` 使用渐变，`/chat tic toggle` 开启口癖（消息后缀 + 附近音效）。
- 聊天输入 `[item]`、`[inv]`、`[ender]` 可生成可点击的展示界面，超时后自动失效。
- 玩家设置按玩家名保存到 `Toggle/<玩家名>.yml`。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（使用 paper-api 编译） |
| 前置插件 | TorosamyCore、PlaceholderAPI（均为必需；频道模板与点击命令中的 `%变量%` 由 PlaceholderAPI 解析） |

## 安装

1. 将 TorosamyCore 与 PlaceholderAPI 放入 `plugins/` 并启动一次服务端。
2. 将 `TorosamyChat.jar` 放入 `plugins/`。
3. 启动服务端，插件会在 `plugins/TorosamyChat/` 生成 `config.yml`、`lang.yml`，以及首次运行时的 `Channels/player.yml`、`Channels/admin.yml`。
4. 按需修改频道模板与配置，执行 `/chat reload` 生效。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/chat select <频道>` | 切换聊天频道 | `torosamychat.select` |
| `/chat mention toggle` | 开关 @提醒屏蔽 | `torosamychat.toggle.mention` |
| `/chat silence toggle` | 开关静默模式 | `torosamychat.toggle.silence` |
| `/chat ignore <玩家>` | 拉黑/取消拉黑玩家 | `torosamychat.ignore` |
| `/chat color <颜色>` | 设置聊天颜色 | `torosamychat.color.select` |
| `/chat gradient toggle` | 开关渐变色字体 | `torosamychat.gradient.tic` |
| `/chat tic toggle` | 开关口癖（后缀与音效） | `torosamychat.toggle.tic` |
| `/chat bold toggle` | 开关粗体 | `torosamychat.toggle.bold` |
| `/chat italic toggle` | 开关斜体 | `torosamychat.toggle.italic` |
| `/chat underline toggle` | 开关下划线 | `torosamychat.toggle.underline` |
| `/chat strikethrough toggle` | 开关删除线 | `torosamychat.toggle.strikethrough` |
| `/msg <玩家> <消息>`、`/tell <玩家> <消息>` | 私聊指定玩家 | `torosamychat.tell` |
| `/chat open <uuid>` | 打开展示界面（聊天中的点击链接调用） | `torosamychat.open` |
| `/chat reload [toggle]` | 重载配置与频道；带 `toggle` 时同时重载玩家设置 | `torosamychat.admin.reload` |
| `/chat channel` | 查看每个频道的在线玩家 | `torosamychat.admin.channel` |
| `/chat mute <玩家>` | 切换玩家禁言状态 | `torosamychat.admin.mute` |
| `/chat save` | 立即保存玩家设置 | `torosamychat.admin.save` |
| `/chat clear` | 清除所有展示界面缓存 | `torosamychat.admin.clear` |

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamychat.select` | 切换频道 | `op` |
| `torosamychat.tell` | 使用 `/msg`、`/tell` | `op` |
| `torosamychat.ignore` | 拉黑玩家 | `op` |
| `torosamychat.open` | 打开展示界面 | `op` |
| `torosamychat.color.select` | 选择聊天颜色 | `op` |
| `torosamychat.color.use` | 允许在聊天中使用颜色代码（`use-color-permission`） | `op` |
| `torosamychat.gradient.tic` | 开启渐变色字体 | `op` |
| `torosamychat.toggle.mention` | 开关 @提醒屏蔽 | `op` |
| `torosamychat.toggle.silence` | 开关静默模式 | `op` |
| `torosamychat.toggle.tic` | 开关口癖 | `op` |
| `torosamychat.toggle.bold` / `italic` / `underline` / `strikethrough` | 开关对应字体样式 | `op` |
| `torosamychat.mention.player` | 使用 `@玩家名` 提醒 | `op` |
| `torosamychat.mention.everyone` | 使用 `[at]` 提醒全体 | `op` |
| `torosamychat.mention.force` | 强制提醒（忽略对方屏蔽） | `op` |
| `torosamychat.display.item` / `inventory` / `enderchest` | 使用 `[item]`、`[inv]`、`[ender]` 展示 | `op` |
| `torosamychat.channels.player` / `torosamychat.channels.admin` | 进入对应频道（出现在默认频道配置中） | `op` |
| `torosamychat.admin.reload` / `channel` / `mute` / `save` / `clear` | 管理员指令 | `op` |

以上权限均未在 `plugin.yml` 中声明，默认仅 OP 拥有；颜色、提醒、展示等权限节点可在 `config.yml` 中改名，改名后以配置为准。

## 配置文件

插件运行时生成的文件：

- `plugins/TorosamyChat/config.yml`：默认频道、颜色、提醒、展示与口癖设置
- `plugins/TorosamyChat/lang.yml`：全部提示文本
- `plugins/TorosamyChat/Channels/*.yml`：频道定义，首次运行写入 `player.yml`、`admin.yml`
- `plugins/TorosamyChat/Toggle/<玩家名>.yml`：每个玩家的聊天设置

`config.yml` 示例：

```yaml
chat-format:
  default-channel: 'player'
  default-color: "&f"
  use-color-permission: "torosamychat.color.use"
mention:
  force-mention-permission: 'torosamychat.mention.force'
  player:
    permission: 'torosamychat.mention.player'
    target: '@'
    format: '&b[%target%]'
  everyone:
    permission: 'torosamychat.mention.everyone'
    target: '[at]'
    format: '&b[所有人]'
display:
  item:
    enabled: true
    permission: 'torosamychat.display.item'
    key: "[item]"
    format: "&6[ %item% &6]"
    auto-cancel-second: 90
speech-tic-suffix: "喵"
speech-tic-sound: "ENTITY_CAT_AMBIENT"
speech-tic-sound-volume: 1
speech-tic-sound-pitch: 1
speech-tic-distance: 16
```

频道文件结构：

```yaml
setting:
  enabled: true
  priority: 0
  permission: 'torosamychat.channels.player'
  who-can-receive: All
module:
  player:
    text: '&f%player_name%: '
    permission: 'anyone'
    command: '/chat ignore %player_name%'
    hover:
      - '&e&l点击屏蔽该玩家消息'
  msg:
    text: '%message%'
    permission: 'anyone'
```

- `setting.priority` 数值越小优先级越高，用于自动选择频道时比较；玩家没有当前频道权限时会回落到其它有权限的频道。
- `setting.who-can-receive`：`All` 全服、`World` 仅 `setting.enabled-world` 列表中的世界、`Channel` 仅同频道玩家。
- `module` 中 `text` 含 `%message%` 的模块负责输出消息内容，`command` 为点击后补全的命令，`hover` 为悬停文本；`permission` 设为 `anyone` 表示不校验权限。
- `display.*.auto-cancel-second` 控制展示界面的过期时间；`speech-tic-distance` 为口癖音效的传播距离，`0` 或更小表示全服播放。

## 常见问题

**Q：新加的频道没有生效？**
需要 `setting.enabled: true`，且玩家拥有 `setting.permission` 指定的权限；频道名就是文件名（去掉 `.yml`），`config.yml` 的 `default-channel` 要与之对应，修改后执行 `/chat reload`。

**Q：@玩家没有反应？**
确认发送者拥有 `torosamychat.mention.player`，`mention.player.target` 前缀正确（默认 `@`）；若对方开启了提醒屏蔽，只有拥有 `force-mention-permission` 的玩家才能强制提醒。

**Q：`[item]` 只显示为普通文字？**
需要 `display.item.enabled: true`，并且玩家拥有 `torosamychat.display.item`（背包、末影箱同理）。

**Q：点击展示提示“已过期或不存在”？**
展示界面会在 `auto-cancel-second` 秒后失效，重新发送一次关键词即可。

**Q：频道模板里的 `%vault_prefix%` 等显示为空？**
这些是 PlaceholderAPI 变量，需要安装 PlaceholderAPI 与对应扩展后才会被解析；频道点击命令（`command` 字段）同样会经过 PlaceholderAPI 处理。

**Q：`/chat gradient toggle` 开了却没有渐变？**
渐变颜色来自玩家配置中的 `gradient-colors` 颜色列表，默认是空的，需要先在 `Toggle/<玩家名>.yml` 中填入颜色列表再开启开关。

**Q：玩家设置什么时候写入文件？**
插件关闭时保存，或管理员执行 `/chat save` 立即保存；文件位于 `Toggle/<玩家名>.yml`。
