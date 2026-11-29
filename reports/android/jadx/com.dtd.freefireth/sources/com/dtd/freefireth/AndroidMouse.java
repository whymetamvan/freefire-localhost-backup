package com.dtd.freefireth;

import android.os.Build;
import android.view.MotionEvent;
import j.d.d.e;

/* loaded from: classes.dex */
public class AndroidMouse {
    public static final int PRIMARY_BUTTON = 0;
    public static final int SECONDARY_BUTTON = 1;
    public static final int TERTIARY_BUTTON = 2;
    private static MouseStatus_RealTime _InputStatus;
    private static MouseStatus_UnityFrame _OutputStatus;
    private static e gson = new e();

    private static class ButtonStatus {
        public boolean JustPressed;
        public boolean JustReleased;
        public boolean Pressing;

        private ButtonStatus() {
        }
    }

    private static class MotionEventJSON {
        public String action;
        public boolean left;
        public boolean mid;
        public boolean right;
        public float scroll_h;
        public float scroll_v;
        public String source;
        public float x;
        public float y;

        private MotionEventJSON() {
        }
    }

    private static class MouseStatus_RealTime {
        public boolean[] Buttons;
        public float CapturedPointer_DeltaX;
        public float CapturedPointer_DeltaY;
        public boolean Dirty;
        public float GenericMotionEvent_X;
        public float GenericMotionEvent_Y;
        public float ScrollH;
        public float ScrollV;

        private MouseStatus_RealTime() {
            this.Dirty = false;
            this.CapturedPointer_DeltaX = 0.0f;
            this.CapturedPointer_DeltaY = 0.0f;
            this.GenericMotionEvent_X = 0.0f;
            this.GenericMotionEvent_Y = 0.0f;
            this.ScrollH = 0.0f;
            this.ScrollV = 0.0f;
            this.Buttons = new boolean[]{false, false, false};
        }
    }

    private static class MouseStatus_UnityFrame {
        public ButtonStatus[] Buttons;
        public float DeltaScrollH;
        public float DeltaScrollV;
        public float DeltaX;
        public float DeltaY;
        public boolean HasPointerCapture;
        public float ScrollH;
        public float ScrollV;
        public float X;
        public float Y;

        private MouseStatus_UnityFrame() {
            this.Buttons = new ButtonStatus[]{new ButtonStatus(), new ButtonStatus(), new ButtonStatus()};
        }
    }

    static {
        _InputStatus = new MouseStatus_RealTime();
        _OutputStatus = new MouseStatus_UnityFrame();
    }

    private static boolean _hasPointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return false;
        }
        return fFMainActivity.hasPointerCapture();
    }

    public static float getDeltaScrollHorizontal() {
        return _OutputStatus.DeltaScrollH;
    }

    public static float getDeltaScrollVertical() {
        return _OutputStatus.DeltaScrollV;
    }

    public static float getMouseDeltaX() {
        return _OutputStatus.DeltaX;
    }

    public static float getMouseDeltaY() {
        return _OutputStatus.DeltaY;
    }

    public static float getMouseX() {
        return _OutputStatus.X;
    }

    public static float getMouseY() {
        return _OutputStatus.Y;
    }

    public static float getScrollHorizontal() {
        return _OutputStatus.ScrollH;
    }

    public static float getScrollVertical() {
        return _OutputStatus.ScrollV;
    }

    public static boolean hasPointerCapture() {
        return _OutputStatus.HasPointerCapture;
    }

    public static boolean isPressingButton(int i2) {
        return _OutputStatus.Buttons[i2].Pressing;
    }

    public static boolean justPressedButton(int i2) {
        return _OutputStatus.Buttons[i2].JustPressed;
    }

    public static boolean justReleasedButton(int i2) {
        return _OutputStatus.Buttons[i2].JustReleased;
    }

    public static void onCapturedPointer(MotionEvent motionEvent) {
        synchronized (_InputStatus) {
            MouseStatus_RealTime mouseStatus_RealTime = _InputStatus;
            mouseStatus_RealTime.Dirty = true;
            mouseStatus_RealTime.CapturedPointer_DeltaX += motionEvent.getX();
            _InputStatus.CapturedPointer_DeltaY += motionEvent.getY();
            updateInputMouseStatus(motionEvent);
        }
    }

    public static void onGenericMotionEvent(MotionEvent motionEvent) {
        synchronized (_InputStatus) {
            MouseStatus_RealTime mouseStatus_RealTime = _InputStatus;
            mouseStatus_RealTime.Dirty = true;
            mouseStatus_RealTime.GenericMotionEvent_X = motionEvent.getX();
            _InputStatus.GenericMotionEvent_Y = motionEvent.getY();
            updateInputMouseStatus(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[Catch: all -> 0x00d9, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x000e, B:9:0x001c, B:10:0x0025, B:11:0x002b, B:18:0x0064, B:20:0x006b, B:21:0x0080, B:23:0x0087, B:25:0x0094, B:29:0x009b, B:31:0x00a5, B:35:0x00ab, B:40:0x00d3, B:41:0x00d7, B:36:0x00b8, B:37:0x00bd, B:39:0x00c4, B:12:0x002e, B:15:0x0036, B:16:0x004b, B:17:0x0060), top: B:48:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8 A[Catch: all -> 0x00d9, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x000e, B:9:0x001c, B:10:0x0025, B:11:0x002b, B:18:0x0064, B:20:0x006b, B:21:0x0080, B:23:0x0087, B:25:0x0094, B:29:0x009b, B:31:0x00a5, B:35:0x00ab, B:40:0x00d3, B:41:0x00d7, B:36:0x00b8, B:37:0x00bd, B:39:0x00c4, B:12:0x002e, B:15:0x0036, B:16:0x004b, B:17:0x0060), top: B:48:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onUnityFrame() {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dtd.freefireth.AndroidMouse.onUnityFrame():void");
    }

    public static void registerCapturedPointerListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.registerCapturedPointerListener();
    }

    public static void registerGenericMotionEventListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.registerGenericMotionEventListener();
    }

    public static void releasePointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.releasePointerCapture();
    }

    public static void requestPointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.requestPointerCapture();
    }

    private static void sendMotionEventToUnity(String str, MotionEvent motionEvent) {
    }

    public static void unregisterCapturedPointerListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.unregisterCapturedPointerListener();
    }

    public static void unregisterGenericMotionEventListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.registerGenericMotionEventListener();
    }

    private static void updateInputMouseStatus(MotionEvent motionEvent) {
        _InputStatus.ScrollH = motionEvent.getAxisValue(10);
        _InputStatus.ScrollV = motionEvent.getAxisValue(9);
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        int i2 = 0;
        while (true) {
            boolean[] zArr = _InputStatus.Buttons;
            if (i2 >= zArr.length) {
                return;
            }
            zArr[i2] = zArr[i2] | motionEvent.isButtonPressed(1 << i2);
            i2++;
        }
    }
}
