

# 交互面板方块
#### cct_ipanel:interactive_panel_block

---

|        类型        |                            格式以及类型                             |
|:------------------:|:-------------------------------------------------------------------:|
|      `Color`       |       AARRGGBB四通道八位深度格式整数, 例如`0xFF000000`[纯黑]        |
| `Key` | `"<namespace>:<path>"`格式字符串, 例如`"minecraft:apple"`[苹果物品] |

## 外设接口:
```lua
    LabelElement addLabel(String content, int x, int y, Color color, boolean isShadow)
    RectElement addRect(int x, int y, int width, int height, Color color)
    TextureElement addTexture(Key key, int x, int y, double u, double v, int width, int height, int texWidth, int texHeight)
    TooltipElement addTooltip(String content, int x, int y)
    
    void enableImmediate()
    void disableImmediate()
    boolean isImmediate()
    void flush()
```

|       接口名       |                                                作用                                                |      返回值      |
|:------------------:|:--------------------------------------------------------------------------------------------------:|:----------------:|
|     `addLabel`     |                                         创建标签[文本]元素                                         |  `LabelElement`  |
|     `addRect`      |                                         创建矩形[填充]元素                                         |  `RectElement`   |
|    `addTexture`    | 创建纹理[图片]元素, key必须为资源包可寻址的图片资源, <br/> 例如`"minecraft:textures/gui/book.png"` | `TextureElement` |
|    `addTooltip`    |                                           创建提示框元素                                           | `TooltipElement` |
| `enableImmediate`  |                                            启用立即模式                                            |      `void`      |
| `disableImmediate` |                                            关闭立即模式                                            |      `void`      |
|   `isImmediate`    |                                        查询是否启用立即模式                                        |    `boolean`     |
|      `flush`       |                                                刷新                                                |      `void`      |


### 保留模式
交互面板默认模式，`flush`方法被禁用, 元素除主动调用`close`方法外持续存在与面板中

### 立即模式
交互面板主动启用模式, 调用`flush`方法时清空元素计数器, 在添加新元素时比对已存在的元素队列中同ID元素状态,
假设状态相同则返回已有元素, 否则替换为新元素

## LabelElement:
```lua
    String getContent()
    void setContent(String newContent)
    int getX()
    void setX(int newX)
    int getY()
    void setY(int newY)
    int getColor()
    void setColor(Color newColor)
    boolean isShadow()
    void setShadow(boolean newState)
    void close()
```

## RectElement:
```lua
    int getX()
    void setX(int newX)
    int getY()
    void setY(int new Y)
    int getWidth()
    void setWidth(int newWidth)
    int getHeight()
    void setHeight(int newHeight)
    int getColor()
    void setColor(int newColor)
    void close()
```

## TextureElement:
```lua
    String getKey()
    void setKey(int String newKey)
    int getX()
    void setX(int newX)
    int getY()
    void setY(int newY)
    double getU()
    void setU(double newU)
    double getV()
    void setV(double newV)
    int getWidth()
    void setWidth(int newWidth)
    int getHeight()
    void setHeight(int newHeight)
    int getTexWidth()
    void setTexWidth(int newTexWidth)
    int getTexHeight()
    void setTexHeight(int newTexHeight)
    void close()
```

## TooltipElement:
```lua
    String getContent();
    void setContent(String content);
    int getX();
    void setX(int newX);
    int getY();
    void setY(int newY);
    void close();
```