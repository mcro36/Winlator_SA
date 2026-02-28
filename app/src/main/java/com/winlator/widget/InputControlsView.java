package com.winlator.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.winlator.xserver.XServer;

public class InputControlsView extends View {
    public InputControlsView(Context context) {
        super(context);
        setVisibility(View.GONE);
        setLayoutParams(new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    public void setEditMode(boolean editMode) {}
    public void setOverlayOpacity(float overlayOpacity) {}
    public void setShowTouchscreenControls(boolean showTouchscreenControls) {}
    public void setTouchpadView(TouchpadView touchpadView) {}
    public void setXServer(XServer xServer) {}
    @Override
    protected void onDraw(Canvas canvas) {}
    @Override
    public boolean onGenericMotionEvent(MotionEvent event) { return false; }
    @Override
    public boolean onTouchEvent(MotionEvent event) { return false; }
    public boolean onKeyEvent(KeyEvent event) { return false; }
}
