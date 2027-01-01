package com.newleaf.app.android.victor.cmsrn.spec;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ox2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NativeCmsSharedDataModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "CmsSharedDataModule";

    public NativeCmsSharedDataModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public final void emitOnChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onChanged", readableMap);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract WritableMap getBoolean(ReadableMap readableMap);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract WritableMap getNumber(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract WritableMap getObject(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract WritableMap getString(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void remove(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void setBoolean(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void setNumber(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void setObject(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void setString(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @ox2
    public abstract WritableMap subscribe(ReadableMap readableMap);

    @ReactMethod
    @ox2
    public abstract void unsubscribe(ReadableMap readableMap);
}
