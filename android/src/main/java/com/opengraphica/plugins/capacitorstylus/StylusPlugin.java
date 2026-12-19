package com.opengraphica.plugins.capacitorstylus;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import android.view.MotionEvent;

@CapacitorPlugin(name = "Stylus")
public class StylusPlugin extends Plugin {

    private static volatile StylusPlugin activePlugin;
    private Stylus implementation = new Stylus();

    @Override
    public void load() {
        activePlugin = this;

        implementation.setButtonListener(new Stylus.ButtonListener() {
            @Override
            public void onButtonDown(float x, float y) {
                emitButtonDown(x, y);
            }
            @Override
            public void onButtonUp(float x, float y) {
                emitButtonUp(x, y);
            }
        });
    }

    public static void observeMotionEvent(MotionEvent event) {
        StylusPlugin plugin = activePlugin;
        if (plugin != null) {
            plugin.implementation.onMotionEvent(event);
        }
    }

    public void emitButtonDown(float x, float y) {
        JSObject data = new JSObject();
        data.put("x", x);
        data.put("y", y);
        notifyListeners("buttonDown", data);
    }

    public void emitButtonUp(float x, float y) {
        JSObject data = new JSObject();
        data.put("x", x);
        data.put("y", y);
        notifyListeners("buttonDown", data);
    }
}
