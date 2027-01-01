package io.bidmachine.util;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import defpackage.fra;
import defpackage.kfb;
import defpackage.m55;
import defpackage.zz0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class e {
    public static void a(int i2, View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        Insets insets = windowInsets.getInsets(i2);
        insets.getClass();
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static final boolean b(int i2, View view, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup) {
        Boolean bool;
        viewGroup.getClass();
        view.getClass();
        try {
            h(view);
            if (layoutParams != null) {
                viewGroup.addView(view, i2, layoutParams);
            } else {
                viewGroup.addView(view, i2);
            }
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.b(bool, Boolean.TRUE);
    }

    public static /* synthetic */ boolean c(int i2, View view, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup) {
        if ((i2 & 4) != 0) {
            layoutParams = null;
        }
        return b(-1, view, layoutParams, viewGroup);
    }

    public static final Object d(final View view, SuspendLambda suspendLambda) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        zz0Var.v();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            final d dVar = new d(view, zz0Var);
            zz0Var.y(new Function1<Throwable, Unit>() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.a;
                }

                public final void invoke(@Nullable Throwable th) {
                    view.removeOnLayoutChangeListener(dVar);
                }
            });
            view.addOnLayoutChangeListener(dVar);
            if (!view.isLaidOut() && !view.isLayoutRequested()) {
                view.requestLayout();
            }
        } else {
            zz0Var.resumeWith(Result.m806constructorimpl(view));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(suspendLambda);
        }
        return objS;
    }

    public static final View e(View view) {
        view.getClass();
        if (view.getId() == 16908290) {
            return view;
        }
        ViewParent parent = view.getParent();
        View view2 = null;
        while (parent instanceof View) {
            view2 = (View) parent;
            view2.getClass();
            if (view2.getId() == 16908290) {
                return view2;
            }
            parent = view2.getParent();
        }
        return view2;
    }

    public static final Rect f(View view) {
        view.getClass();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Rect(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    public static final void g(View view) {
        if (view == null) {
            return;
        }
        fra.a(new kfb(0, view));
    }

    public static final Unit h(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeView(view);
        return Unit.a;
    }

    public static final void i(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        onPreDrawListener.getClass();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
    }

    public static final void j(View view) {
        if (view == null) {
            return;
        }
        fra.a(new kfb(2, view));
    }
}
