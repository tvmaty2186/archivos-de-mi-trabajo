package com.facebook.react.views.safeareaview;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.bl8;
import defpackage.hk8;
import defpackage.iab;
import defpackage.mp5;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.qba;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/facebook/react/views/safeareaview/ReactSafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/safeareaview/ReactSafeAreaView;", "", "<init>", "()V", "Liab;", "getDelegate", "()Liab;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/safeareaview/ReactSafeAreaView;", "", "getName", "()Ljava/lang/String;", "Lmp5;", "createShadowNodeInstance", "()Lmp5;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lbl8;", "props", "Lpv9;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/safeareaview/ReactSafeAreaView;Lbl8;Lpv9;)Ljava/lang/Object;", "delegate", "Liab;", "Companion", "hk8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactSafeAreaViewManager.REACT_CLASS)
public final class ReactSafeAreaViewManager extends ViewGroupManager<ReactSafeAreaView> implements oab {

    @NotNull
    public static final hk8 Companion = new hk8();

    @NotNull
    public static final String REACT_CLASS = "RCTSafeAreaView";

    @NotNull
    private final iab delegate;

    public ReactSafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new nl(this, 7);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public mp5 createShadowNodeInstance() {
        return new mp5();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactSafeAreaView createViewInstance(@NotNull qba context) {
        context.getClass();
        return new ReactSafeAreaView(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<? extends mp5> getShadowNodeClass() {
        return mp5.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactSafeAreaView view, @NotNull bl8 props, @NotNull pv9 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper$ReactAndroid_release(stateWrapper);
        return null;
    }
}
