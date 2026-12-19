package com.example.plugin;
import com.opengraphica.plugins.capacitorstylus.StylusPlugin;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

import android.view.MotionEvent;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
    }

    @Override
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        StylusPlugin.observeMotionEvent(event);
        return super.dispatchGenericMotionEvent(event);
    }

}
