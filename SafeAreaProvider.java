package com.th3rdwave.safeareacontext;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.ReactViewGroup;
import defpackage.ap8;
import defpackage.ci2;
import defpackage.e53;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002J5\u0010\t\u001a\u00020\u00062&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaProvider;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Lkotlin/Function3;", "Le53;", "Lap8;", "", "Lcom/th3rdwave/safeareacontext/OnInsetsChangeHandler;", "handler", "setOnInsetsChangeHandler", "(Lu44;)V", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SafeAreaProvider extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    public u44 v;
    public e53 w;
    public ap8 x;

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        r();
        return true;
    }

    public final void r() {
        e53 e53VarG;
        u44 u44Var = this.v;
        if (u44Var == null || (e53VarG = ci2.g(this)) == null) {
            return;
        }
        View rootView = getRootView();
        rootView.getClass();
        ap8 ap8VarF = ci2.f((ViewGroup) rootView, this);
        if (ap8VarF == null) {
            return;
        }
        if (Intrinsics.b(this.w, e53VarG) && Intrinsics.b(this.x, ap8VarF)) {
            return;
        }
        u44Var.invoke(this, e53VarG, ap8VarF);
        this.w = e53VarG;
        this.x = ap8VarF;
    }

    public final void setOnInsetsChangeHandler(@Nullable u44 handler) {
        this.v = handler;
        r();
    }
}
