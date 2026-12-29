# StackHero
一个小游戏，英雄难过棍子关

## 编译与离线测试

在仓库根目录运行下列命令，使用 JDK 21 即可，无需额外依赖。源码统一采用 UTF-8。旧版的 `MFrame.java` 和 `HeroPanel.java` 使用 GBK，沿用旧工作区时请将编辑器的文件编码改为 UTF-8。

```sh
javac -encoding UTF-8 -d out src/chinen/young/main/MFrame.java src/chinen/young/panel/HeroPanel.java src/chinen/young/rect/CreateRect.java tests/chinen/young/rect/CreateRectTest.java
java -ea "-Djava.awt.headless=true" -cp out chinen.young.rect.CreateRectTest
```

编译结果写入 `out/`。测试只调用平台坐标生成器，不加载图片、不打开窗口，也无需运行仓库中原有的可执行文件。`-ea` 开启断言，省略该参数时测试会主动退出并提示原因。

## 修复与验证范围

平台原先独立抽取两个端点，有 1/200 的概率抽到同一个坐标，绘制宽度随之变成零。现在从 100 至 299 的整数坐标中抽取两个不同端点，依旧按从左到右的顺序返回。测试穷举 39,800 种有序抽取结果，检查每个平台宽度为正，并确认 19,900 种有效端点组合各出现两次。

窗口创建已交给 Swing 事件派发线程，开始提示改为 `Start Game`。无头测试不覆盖实际绘制和鼠标交互，原有动画线程、计分逻辑与图片资源保持原样。
