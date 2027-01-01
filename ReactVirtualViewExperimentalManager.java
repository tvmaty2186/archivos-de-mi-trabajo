package com.facebook.react.views.virtual.viewexperimental;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactClippingViewManager;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.VirtualViewRenderState;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.d12;
import defpackage.dk8;
import defpackage.gib;
import defpackage.gm8;
import defpackage.hib;
import defpackage.iab;
import defpackage.jr0;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR0\u0010!\u001a\u001e\u0012\f\u0012\n  *\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n  *\u0004\u0018\u00010\u00000\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimentalManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;", "<init>", "()V", "Liab;", "getDelegate", "()Liab;", "", "getName", "()Ljava/lang/String;", "Lqba;", "reactContext", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "value", "", "setInitialHidden", "(Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;Z)V", "", "setRenderState", "(Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;I)V", "nativeId", "setNativeId", "(Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;Ljava/lang/String;)V", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;)V", "prepareToRecycleView", "(Lqba;Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;)Lcom/facebook/react/views/virtual/viewexperimental/ReactVirtualViewExperimental;", "Lhib;", "kotlin.jvm.PlatformType", "_delegate", "Lhib;", "Companion", "gm8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactVirtualViewExperimentalManager.REACT_CLASS)
public final class ReactVirtualViewExperimentalManager extends ReactClippingViewManager<ReactVirtualViewExperimental> implements oab {

    @NotNull
    public static final gm8 Companion = new gm8();

    @NotNull
    public static final String REACT_CLASS = "VirtualViewExperimental";

    @NotNull
    private final hib _delegate = new hib(this);

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull qba reactContext, @NotNull ReactVirtualViewExperimental view) {
        reactContext.getClass();
        view.getClass();
        EventDispatcher eventDispatcherS = jr0.s(reactContext, view.getId());
        if (eventDispatcherS == null) {
            return;
        }
        view.setModeChangeEmitter$ReactAndroid_release(new gib(view.getId(), jr0.x(reactContext), eventDispatcherS, 0));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactVirtualViewExperimental createViewInstance(@NotNull qba reactContext) {
        reactContext.getClass();
        return new ReactVirtualViewExperimental(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public ReactVirtualViewExperimental prepareToRecycleView(@NotNull qba reactContext, @NotNull ReactVirtualViewExperimental view) {
        reactContext.getClass();
        view.getClass();
        view.l();
        return (ReactVirtualViewExperimental) super.prepareToRecycleView(reactContext, view);
    }

    @dk8(name = "initialHidden")
    public void setInitialHidden(@NotNull ReactVirtualViewExperimental view, boolean value) {
        view.getClass();
        if (view.getMode() == null) {
            view.setMode$ReactAndroid_release(value ? VirtualViewMode.Hidden : VirtualViewMode.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(@NotNull ReactVirtualViewExperimental view, @Nullable String nativeId) {
        view.getClass();
        super.setNativeId(view, nativeId);
    }

    public /* bridge */ void setRemoveClippedSubviews(View view, boolean z) {
        setRemoveClippedSubviews((ReactViewGroup) view, z);
    }

    @dk8(name = "renderState")
    public void setRenderState(@NotNull ReactVirtualViewExperimental view, int value) {
        VirtualViewRenderState virtualViewRenderState;
        view.getClass();
        if (d12.c.enableVirtualViewRenderState()) {
            if (value != 1) {
                virtualViewRenderState = value != 2 ? VirtualViewRenderState.Unknown : VirtualViewRenderState.None;
            } else {
                virtualViewRenderState = VirtualViewRenderState.Rendered;
            }
            view.setRenderState$ReactAndroid_release(virtualViewRenderState);
        }
    }

    public /* bridge */ void setInitialHidden(View view, boolean z) {
        setInitialHidden((ReactVirtualViewExperimental) view, z);
    }

    public /* bridge */ void setRenderState(View view, int i2) {
        setRenderState((ReactVirtualViewExperimental) view, i2);
    }
}
