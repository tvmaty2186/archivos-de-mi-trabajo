package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ox2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NativeDevSettingsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DevSettings";

    public NativeDevSettingsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @ox2
    public abstract void addListener(String str);

    @ReactMethod
    @ox2
    public abstract void addMenuItem(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "DevSettings";
    }

    @ReactMethod
    @ox2
    public abstract void reload();

    @ReactMethod
    @ox2
    public abstract void removeListeners(double d);

    @ReactMethod
    @ox2
    public abstract void setHotLoadingEnabled(boolean z);

    @ReactMethod
    @ox2
    public abstract void setIsShakeToShowDevMenuEnabled(boolean z);

    @ReactMethod
    @ox2
    public abstract void setProfilingEnabled(boolean z);

    @ReactMethod
    @ox2
    public abstract void toggleElementInspector();

    @ReactMethod
    @ox2
    public void onFastRefresh() {
    }

    @ReactMethod
    @ox2
    public void openDebugger() {
    }

    @ReactMethod
    @ox2
    public void reloadWithReason(String str) {
    }
}
