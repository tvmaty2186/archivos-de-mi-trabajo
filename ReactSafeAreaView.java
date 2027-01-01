package com.facebook.react.views.safeareaview;

import android.view.ViewGroup;
import defpackage.d7b;
import defpackage.da8;
import defpackage.pv9;
import defpackage.qba;
import defpackage.r6b;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/views/safeareaview/ReactSafeAreaView;", "Landroid/view/ViewGroup;", "Lqba;", "a", "Lqba;", "getReactContext", "()Lqba;", "reactContext", "Lpv9;", "b", "Lpv9;", "getStateWrapper$ReactAndroid_release", "()Lpv9;", "setStateWrapper$ReactAndroid_release", "(Lpv9;)V", "stateWrapper", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactSafeAreaView extends ViewGroup {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final qba reactContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public pv9 stateWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactSafeAreaView(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.reactContext = qbaVar;
    }

    @NotNull
    public final qba getReactContext() {
        return this.reactContext;
    }

    @Nullable
    /* JADX INFO: renamed from: getStateWrapper$ReactAndroid_release, reason: from getter */
    public final pv9 getStateWrapper() {
        return this.stateWrapper;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        da8 da8Var = new da8(this, 6);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(this, da8Var);
        requestApplyInsets();
    }

    public final void setStateWrapper$ReactAndroid_release(@Nullable pv9 pv9Var) {
        this.stateWrapper = pv9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
