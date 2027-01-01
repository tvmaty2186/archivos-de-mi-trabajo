package com.th3rdwave.safeareacontext;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ci2;
import defpackage.e53;
import defpackage.e94;
import defpackage.jr0;
import defpackage.o39;
import defpackage.p39;
import defpackage.pv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Lpv9;", "getStateWrapper", "()Lpv9;", "stateWrapper", "", "setStateWrapper", "(Lpv9;)V", "Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;", "mode", "setMode", "(Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;)V", "Lo39;", "edges", "setEdges", "(Lo39;)V", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SafeAreaView extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    public SafeAreaViewMode v;
    public e53 w;
    public o39 x;
    public View y;
    public pv9 z;

    @Nullable
    /* JADX INFO: renamed from: getStateWrapper, reason: from getter */
    public final pv9 getZ() {
        return this.z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        e53 e53VarG;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent == 0) {
                view = this;
                break;
            } else {
                if (parent instanceof SafeAreaProvider) {
                    view = (View) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.y = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        View view2 = this.y;
        if (view2 == null || (e53VarG = ci2.g(view2)) == null || Intrinsics.b(this.w, e53VarG)) {
            return;
        }
        this.w = e53VarG;
        r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.y;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.y = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e53 e53VarG;
        View view = this.y;
        boolean z = false;
        if (view != null && (e53VarG = ci2.g(view)) != null && !Intrinsics.b(this.w, e53VarG)) {
            this.w = e53VarG;
            r();
            z = true;
        }
        return !z;
    }

    public final void r() {
        e53 e53Var = this.w;
        if (e53Var != null) {
            o39 o39Var = this.x;
            if (o39Var == null) {
                SafeAreaViewEdgeModes safeAreaViewEdgeModes = SafeAreaViewEdgeModes.ADDITIVE;
                o39Var = new o39(safeAreaViewEdgeModes, safeAreaViewEdgeModes, safeAreaViewEdgeModes, safeAreaViewEdgeModes);
            }
            pv9 z = getZ();
            if (z != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap(TJAdUnitConstants.String.INSETS, e94.s(e53Var));
                z.updateState(writableMapCreateMap);
            } else {
                p39 p39Var = new p39(e53Var, this.v, o39Var);
                UIManagerModule uIManagerModule = (UIManagerModule) jr0.w(this).getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.setViewLocalData(getId(), p39Var);
                }
            }
        }
    }

    public final void setEdges(@NotNull o39 edges) {
        edges.getClass();
        this.x = edges;
        r();
    }

    public final void setMode(@NotNull SafeAreaViewMode mode) {
        mode.getClass();
        this.v = mode;
        r();
    }

    public final void setStateWrapper(@Nullable pv9 stateWrapper) {
        this.z = stateWrapper;
    }
}
