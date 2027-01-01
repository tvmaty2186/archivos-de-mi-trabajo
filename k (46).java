package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.b46;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final yg4 f1842h;
    public final gr3 a;
    public Function0 b;
    public Function0 c;
    public uq1 d;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s e;
    public final long f;
    public final DecelerateInterpolator g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearVastIconView$onAttachedToWindow$1", f = "Linear.kt", i = {}, l = {528}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                k kVar = k.this;
                gr3 gr3Var = kVar.a;
                com.moloco.sdk.internal.publisher.a0 a0Var = new com.moloco.sdk.internal.publisher.a0(kVar, 8);
                this.a = 1;
                if (gr3Var.collect(a0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    static {
        pa2 pa2Var = ow2.a;
        f1842h = b46.a.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, gr3 gr3Var, int i2, int i3) {
        super(context);
        context.getClass();
        gr3Var.getClass();
        this.a = gr3Var;
        this.f = getResources().getInteger(R.integer.moloco_animated_visibility_fade_duration_ms);
        this.g = new DecelerateInterpolator();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, i2);
        layoutParams.setMargins(i3, i3, i3, i3);
        setLayoutParams(layoutParams);
        setVisibility(8);
        setAlpha(0.0f);
    }

    @Nullable
    public final Function0<Unit> getOnClick() {
        return this.c;
    }

    @Nullable
    public final Function0<Unit> getOnDisplayed() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(c.a(), f1842h));
        this.d = uq1VarB;
        ki1.C(uq1VarB, null, null, new b(null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.d;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.d = null;
    }

    public final void setOnClick(@Nullable Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setOnDisplayed(@Nullable Function0<Unit> function0) {
        this.b = function0;
    }
}
