package com.newleaf.app.android.victor.cmsrn.bridge.eventbus;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsEventBusModuleSpec;
import defpackage.dv9;
import defpackage.fw6;
import defpackage.xh8;
import defpackage.yh8;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0004*\u0001\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/eventbus/NativeEventBusModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsEventBusModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "name", "Lcom/facebook/react/bridge/ReadableMap;", "data", "", "emit", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "initialize", "()V", "invalidate", "fw6", "eventReceiver", "Lfw6;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeEventBusModule extends NativeCmsEventBusModuleSpec {

    @NotNull
    private final fw6 eventReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeEventBusModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.eventReceiver = new fw6();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsEventBusModuleSpec
    public void emit(@Nullable String name, @Nullable ReadableMap data) {
        Iterator it = xh8.a.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        CopyOnWriteArrayList copyOnWriteArrayList = yh8.a;
        fw6 fw6Var = this.eventReceiver;
        fw6Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = yh8.a;
        if (copyOnWriteArrayList2.contains(fw6Var)) {
            return;
        }
        copyOnWriteArrayList2.add(fw6Var);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        CopyOnWriteArrayList copyOnWriteArrayList = yh8.a;
        fw6 fw6Var = this.eventReceiver;
        fw6Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = yh8.a;
        if (copyOnWriteArrayList2.contains(fw6Var)) {
            copyOnWriteArrayList2.remove(fw6Var);
        }
    }
}
