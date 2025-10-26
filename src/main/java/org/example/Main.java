package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  private static final Logger logger = LogManager.getLogger(Main.class);

  public static void main(String[] args) {
    Main app = new Main(); // 建立物件
    app.runLogic();        // 執行主要邏輯
  }

  public void runLogic() {
    logger.trace("這是 Trace 等級的日誌"); // 級別太低，可能被忽略
    logger.debug("這是 Debug 等級的日誌"); // 級別太低，可能被忽略
    logger.info("應用程式啟動完成，執行中..."); // 會被 Root Logger 記錄 (level="info")

    try {
      int result = 10 / 0;
    } catch (ArithmeticException e) {
      // 使用 error() 記錄例外，Log4j 會自動處理堆疊追蹤
      logger.error("發生數學錯誤", e);
    }
  }
}