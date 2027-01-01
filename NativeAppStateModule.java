package com.newleaf.app.android.victor.cmsrn.bridge.appstate;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppStateModuleSpec;
import defpackage.aw6;
import defpackage.bw6;
import defpackage.cw6;
import defpackage.ds5;
import defpackage.js1;
import defpackage.kr1;
import defpackage.px8;
import defpackage.qr5;
import defpackage.zv6;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/appstate/NativeAppStateModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsAppStateModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "state", "", "emitForegroundEvent", "(Ljava/lang/String;)V", "emitBackgroundEvent", "Lcom/facebook/react/bridge/WritableMap;", "createEventPayload", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "Landroidx/lifecycle/Lifecycle$State;", "Lcom/newleaf/app/android/victor/cmsrn/bridge/appstate/NativeAppStateController$AppState;", "toAppState", "(Landroidx/lifecycle/Lifecycle$State;)Lcom/newleaf/app/android/victor/cmsrn/bridge/appstate/NativeAppStateController$AppState;", "getName", "()Ljava/lang/String;", "getCurrentState", "invalidate", "()V", "Lqr5;", "processLifecycle", "Lqr5;", "Lzv6;", "appStateController", "Lzv6;", "Landroidx/lifecycle/LifecycleEventObserver;", "lifecycleObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "Companion", "bw6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeAppStateModule extends NativeCmsAppStateModuleSpec {

    @NotNull
    public static final bw6 Companion = new bw6();

    @NotNull
    private static final String KEY_STATE = "state";

    @NotNull
    private final zv6 appStateController;

    @NotNull
    private final LifecycleEventObserver lifecycleObserver;

    @NotNull
    private final qr5 processLifecycle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppStateModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        ProcessLifecycleOwner.Companion.getClass();
        qr5 lifecycle = ProcessLifecycleOwner.newInstance.getLifecycle();
        this.processLifecycle = lifecycle;
        this.appStateController = new zv6(toAppState(lifecycle.b()), new NativeAppStateModule$appStateController$1(this), new NativeAppStateModule$appStateController$2(this));
        this.lifecycleObserver = new kr1(this, 2);
        UiThreadUtil.runOnUiThread(new aw6(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(NativeAppStateModule nativeAppStateModule) {
        nativeAppStateModule.processLifecycle.a(nativeAppStateModule.lifecycleObserver);
    }

    private final WritableMap createEventPayload(String state) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("state", state);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitBackgroundEvent(String state) {
        try {
            px8 px8Var = Result.Companion;
            emitOnBackground(createEventPayload(state));
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitForegroundEvent(String state) {
        try {
            px8 px8Var = Result.Companion;
            emitOnForeground(createEventPayload(state));
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidate$lambda$0(NativeAppStateModule nativeAppStateModule) {
        nativeAppStateModule.processLifecycle.c(nativeAppStateModule.lifecycleObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lifecycleObserver$lambda$0(NativeAppStateModule nativeAppStateModule, ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i2 = cw6.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        if (i2 == 1) {
            zv6 zv6Var = nativeAppStateModule.appStateController;
            zv6Var.getClass();
            zv6Var.a(NativeAppStateController$AppState.FOREGROUND);
        } else {
            if (i2 != 2) {
                return;
            }
            zv6 zv6Var2 = nativeAppStateModule.appStateController;
            zv6Var2.getClass();
            zv6Var2.a(NativeAppStateController$AppState.BACKGROUND);
        }
    }

    private final NativeAppStateController$AppState toAppState(Lifecycle$State lifecycle$State) {
        return lifecycle$State.isAtLeast(Lifecycle$State.STARTED) ? NativeAppStateController$AppState.FOREGROUND : NativeAppStateController$AppState.BACKGROUND;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppStateModuleSpec
    @NotNull
    public String getCurrentState() {
        return this.appStateController.c.getValue();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppStateModuleSpec, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return NativeCmsAppStateModuleSpec.NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        UiThreadUtil.runOnUiThread(new aw6(this, 0));
        super.invalidate();
    }
}
