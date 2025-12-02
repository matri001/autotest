package cloud.utils.helper;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

public class StepHelper {
    private int step = 1;
    public int start() {
        step = 1;
        return step;
    }
    public int next() {
        return ++step;
    }

    public static void step(String message) {
        //Log.info("[STEP] " + message);
        Allure.step(message);
    }

    public static void attachText(String name, String text) {
        Allure.addAttachment(name, new ByteArrayInputStream(text.getBytes()));
    }
}
