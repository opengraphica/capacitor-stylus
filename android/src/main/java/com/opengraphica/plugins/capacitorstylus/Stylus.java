package com.opengraphica.plugins.capacitorstylus;

import com.getcapacitor.Logger;
import android.view.MotionEvent;

public class Stylus {

    public interface ButtonListener {
        void onButtonDown(float x, float y);
        void onButtonUp(float x, float y);
    }

    private boolean lastPressed;
    private ButtonListener listener;

    public void setButtonListener(ButtonListener listener) {
        this.listener = listener;
    }

    public void onMotionEvent(MotionEvent event) {
        int index = event.getActionIndex();

        if (event.getToolType(index) != MotionEvent.TOOL_TYPE_STYLUS) {
            return;
        }

        boolean pressed = (event.getButtonState() & MotionEvent.BUTTON_STYLUS_PRIMARY) != 0;

        if (pressed == lastPressed) {
            return;
        }
        lastPressed = pressed;

        if (listener != null) {
            float x = event.getX(index);
            float y = event.getY(index);
            if (pressed) {
                listener.onButtonDown(x, y);
            } else {
                listener.onButtonUp(x, y);
            }
        }
    }
}
