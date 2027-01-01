package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ox2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NativeAccessibilityInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AccessibilityInfo";

    public NativeAccessibilityInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @ox2
    public abstract void announceForAccessibility(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AccessibilityInfo";
    }

    @ReactMethod
    @ox2
    public abstract void isReduceMotionEnabled(Callback callback);

    @ReactMethod
    @ox2
    public abstract void isTouchExplorationEnabled(Callback callback);

    @ReactMethod
    @ox2
    public abstract void setAccessibilityFocus(double d);

    @ReactMethod
    @ox2
    public void isAccessibilityServiceEnabled(Callback callback) {
    }

    @ReactMethod
    @ox2
    public void isGrayscaleEnabled(Callback callback) {
    }

    @ReactMethod
    @ox2
    public void isHighTextContrastEnabled(Callback callback) {
    }

    @ReactMethod
    @ox2
    public void isInvertColorsEnabled(Callback callback) {
    }

    @ReactMethod
    @ox2
    public void getRecommendedTimeoutMillis(double d, Callback callback) {
    }
}
