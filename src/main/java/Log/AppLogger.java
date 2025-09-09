package Log;

import ExceptionHandler.GlobalExceptionHandler;

import java.io.IOException;
import java.util.logging.*;

public class AppLogger {
    private static final Logger logger = Logger.getLogger(AppLogger.class.getName());

    static {
        try {
            // Файловий логгер
            FileHandler fileHandler = new FileHandler("application.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

            // Обробник критичних помилок
            logger.addHandler(new Handler() {
                @Override
                public void publish(LogRecord record) {
                    if (record.getLevel().intValue() >= Level.SEVERE.intValue()) {
                        Throwable thrown = record.getThrown();
                        if (thrown != null) {
                            GlobalExceptionHandler.handle(thrown);
                        } else {
                            GlobalExceptionHandler.handle(new Exception(record.getMessage()));
                        }
                    }
                }

                @Override public void flush() {}
                @Override public void close() throws SecurityException {}
            });

            logger.setLevel(Level.ALL);
        } catch (IOException e) {
            GlobalExceptionHandler.handle(e); // Якщо помилка під час логування
        }
    }

    public static Logger getLogger() {
        return logger;
    }
}
