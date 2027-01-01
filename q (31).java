package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import android.view.View;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q extends FrameLayout {
    public static final yg4 k;
    public final gr3 a;
    public final gr3 b;
    public Function1 c;
    public Function0 d;
    public final View e;
    public final View f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p f1848i;
    public uq1 j;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, q.class, "handleTap", "handleTap()V", 0);
        }

        public final void a() {
            q qVar = (q) this.receiver;
            yg4 yg4Var = q.k;
            if (qVar.f1848i instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l) {
                Function0 function0 = qVar.d;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            Function1 function1 = qVar.c;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(!qVar.f1847h));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.PlaybackControlView$onAttachedToWindow$1", f = "PlaybackControl.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                q qVar = q.this;
                gr3 gr3Var = qVar.a;
                l0 l0Var = new l0(qVar, 0);
                this.a = 1;
                if (gr3Var.collect(l0Var, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.PlaybackControlView$onAttachedToWindow$2", f = "PlaybackControl.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                q qVar = q.this;
                gr3 gr3Var = qVar.b;
                l0 l0Var = new l0(qVar, 1);
                this.a = 1;
                if (gr3Var.collect(l0Var, this) == coroutine_suspended) {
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
        k = b46.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, gr3 gr3Var, gr3 gr3Var2, Integer num, Integer num2, String str, String str2) {
        super(context);
        context.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        this.a = gr3Var;
        this.b = gr3Var2;
        this.g = getResources().getInteger(R.integer.moloco_playback_control_fade_duration_ms);
        this.f1848i = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 81));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.moloco_playback_control_padding);
        getResources().getDimensionPixelSize(R.dimen.moloco_playback_control_horizontal_padding);
        int iIntValue = num.intValue();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.moloco_default_button_size);
        Context context2 = getContext();
        context2.getClass();
        this.e = c0.b(context2, iIntValue, -1, dimensionPixelSize2, dimensionPixelSize2, str, null, new b(this));
        int iIntValue2 = num2.intValue();
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.moloco_default_button_size);
        Context context3 = getContext();
        context3.getClass();
        this.f = c0.b(context3, iIntValue2, -1, dimensionPixelSize3, dimensionPixelSize3, str, null, new b(this));
        this.f.setAlpha(0.0f);
        addView(this.e, a(true, this, dimensionPixelSize));
        addView(this.f, a(true, this, dimensionPixelSize));
        if (str2 != null) {
            setContentDescription(str2);
            setTag(str2);
        }
    }

    public static final FrameLayout.LayoutParams a(boolean z, q qVar, int i2) {
        if (!z) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
            layoutParams.setMargins(i2, i2, i2, i2);
            return layoutParams;
        }
        int dimensionPixelSize = qVar.getResources().getDimensionPixelSize(R.dimen.moloco_default_button_size);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 81);
        layoutParams2.setMargins(i2, i2, i2, i2);
        return layoutParams2;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnShouldPlay() {
        return this.c;
    }

    @Nullable
    public final Function0<Unit> getOnShouldReplay() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), k));
        this.j = uq1VarB;
        ki1.C(uq1VarB, null, null, new c(null), 3);
        ki1.C(uq1VarB, null, null, new d(null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.j;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.j = null;
    }

    public final void setOnShouldPlay(@Nullable Function1<? super Boolean, Unit> function1) {
        this.c = function1;
    }

    public final void setOnShouldReplay(@Nullable Function0<Unit> function0) {
        this.d = function0;
    }
}
