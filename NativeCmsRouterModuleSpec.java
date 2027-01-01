package com.newleaf.app.android.victor.cmsrn.spec;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ox2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NativeCmsRouterModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "CmsRouterModule";

    public NativeCmsRouterModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @ox2
    public abstract void finishPage();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract double openRoute(String str);

    @ReactMethod
    @ox2
    public abstract void openSystemBrowser(String str);

    @ReactMethod
    @ox2
    public abstract void openSystemPage(String str);
}
