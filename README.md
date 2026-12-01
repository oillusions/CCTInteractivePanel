

# 交互面板方块
#### cct_ipanel:interactive_panel_block

---

|  类型   |                            格式以及类型                             |
|:-------:|:-------------------------------------------------------------------:|
| `Color` |       AARRGGBB四通道八位深度格式整数, 例如`0xFF000000`[纯黑]        |
|  `Key`  | `"<namespace>:<path>"`格式字符串, 例如`"minecraft:apple"`[苹果物品] |

## 外设接口:
```lua
    LabelElement addLabel(String content, int x, int y, Color color, boolean isShadow)
    RectElement addRect(int x, int y, int width, int height, Color color)
    TextureElement addTexture(Key key, int x, int y, double u, double v, int width, int height, int texWidth, int texHeight)
    TooltipElement addTooltip(String content, int x, int y)
    
    void enableImmediate()
    void disableImmediate()
    boolean isImmediate()
```
|       接口名       |                                                        作用                                                        |      返回值      |
|:------------------:|:------------------------------------------------------------------------------------------------------------------:|:----------------:|
|     `addLabel`     |                                                 创建标签[文本]元素                                                 |  `LabelElement`  |
|     `addRect`      |                                                 创建矩形[填充]元素                                                 |  `RectElement`   |
|  `createTexture`   | 创建纹理[图片]元素, key必须为资源包可寻址或纹理管理器注册的纹理[图片]资源, 例如`"minecraft:textures/gui/book.png"` | `TextureElement` |
|  `createTooltip`   |                                                   创建提示框元素                                                   | `TooltipElement` |
| `enableImmediate`  |                                                    启用???模式                                                     |      `void`      |
| `disableImmediate` |                                                    关闭???模式                                                     |      `void`      |
|   `isImmediate`    |                                                查询是否启用???模式                                                 |    `boolean`     |
|      `flush`       |                                                        刷新                                                        |      `void`      |


### ???
交互面板默认模式，`flush`方法被禁用, 元素除主动调用`close`方法外持续存在与面板中

### ???
调用`enableImmediate`后启用, 在添加新元素时比对已存在的元素队列中同ID元素状态,
假设状态相同则返回已有元素, 否则替换为新元素

## Element:
```lua
    String getID()
    boolean isRemove()
    void close()
```
|   接口名   |        作用        |  返回值   |
|:----------:|:------------------:|:---------:|
|  `getID`   |     获取元素ID     | `String`  |
| `isRemove` | 获取元素是否已销毁 | `boolean` |
|  `close`   |      销毁元素      |  `void`   |

## LabelElement:
```lua
    String getContent()
    int getX()
    int getY()
    Color getColor()
    boolean isShadow()
    LabelElement setContent(String Content)
    LabelElement setX(int X)
    LabelElement setY(int Y)
    LabelElement setPos(int X, int Y)
    LabelElement setColor(Color Color)
    LabelElement setShadow(boolean State)
```

## TooltipElement:
```lua
    String getContent();
    int getX();
    int getY();
    void setContent(String content)
    TooltipElement setX(int X);
    TooltipElement setY(int Y);
    TooltipElement setPos(int X, int Y)
```

## RectElement:
```lua
    int getX()
    int getY()
    int getWidth()
    int getHeight()
    Color getColor()
    RectElement setX(int X)
    RectElement setY(int Y)
    RectElement setPos(int X, int Y)
    RectElement setWidth(int Width)
    RectElement setHeight(int Height)
    RectElement setSize(int Width, int Height)
    RectElement setColor(Color Color)
```

## TextureElement:
```lua
    Key getKey()
    int getX()
    int getY()
    double getSrcX()
    double getSrcY()
    int getWidth()
    int getHeight()
    int getSrcWidth()
    int getSrcHeight()
    int getTexWidth()
    int getTexHeight()
    TextureElement setKey(Key key)
    TextureElement setX(int x)
    TextureElement setY(int y)
    TextureElement setPos(int x, int y)
    TextureElement setSrcX(double x)
    TextureElement setSrcY(double y)
    TextureElement setSrcPos(double x, double y)
    TextureElement setWidth(int width)
    TextureElement setHeight(int height)
    TextureElement setSize(int Width, int Height)
    TextureElement setSrcWidth(int SrcWidth)
    TextureElement setSrcHeight(int SrcHeight)
    TextureElement setSrcSize(int SrcWidth, int SrcHeight)
    TextureElement setTexWidth(int TexWidth)
    TextureElement setTexHeight(int TexHeight)
    TextureElement setTexSize(int TexWidth, int TexHeight)
```