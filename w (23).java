package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.b46;
import defpackage.gr3;
import defpackage.ij6;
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
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w extends View {
    public static final yg4 n;
    public final gr3 a;
    public final gr3 b;
    public final Paint c;
    public final float d;
    public final long e;
    public final DecelerateInterpolator f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f1854i;
    public uq1 j;
    public boolean k;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p l;
    public Boolean m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBarView$onAttachedToWindow$1", f = "VastProgressBar.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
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
            return w.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                w wVar = w.this;
                gr3 gr3Var = wVar.a;
                s0 s0Var = new s0(wVar, 0);
                this.a = 1;
                if (gr3Var.collect(s0Var, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBarView$onAttachedToWindow$2", f = "VastProgressBar.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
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
            return w.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                w wVar = w.this;
                gr3 gr3Var = wVar.b;
                s0 s0Var = new s0(wVar, 1);
                this.a = 1;
                if (gr3Var.collect(s0Var, this) == coroutine_suspended) {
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
        n = b46.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, gr3 gr3Var, gr3 gr3Var2, int i2, int i3, int i4) {
        super(context);
        context.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        this.a = gr3Var;
        this.b = gr3Var2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i2);
        this.c = paint;
        this.d = getResources().getDimension(R.dimen.moloco_vast_progress_bar_corner_radius);
        this.e = getResources().getInteger(R.integer.moloco_animated_visibility_fade_duration_ms);
        this.f = new DecelerateInterpolator();
        setId(R.id.moloco_vast_progress_bar_id);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.moloco_vast_progress_bar_height), i3);
        layoutParams.setMargins(i4, i4, i4, i4);
        setLayoutParams(layoutParams);
        setVisibility(8);
        setAlpha(0.0f);
        this.l = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public static final void a(w wVar) {
        boolean z;
        final w wVar2;
        if (wVar.k) {
            z = true;
        } else {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = wVar.l;
            if (!(pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) || ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) pVar).a <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if (Boolean.valueOf(z).equals(wVar.m)) {
            wVar2 = wVar;
        } else {
            wVar.m = Boolean.valueOf(z);
            wVar2 = wVar;
            com.facebook.appevents.m.h(wVar2, z, wVar.e, wVar.f, null);
        }
        float fMax = Math.max(com.facebook.appevents.i.p(wVar2.l), wVar2.f1853h);
        ValueAnimator valueAnimator = wVar2.f1854i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wVar2.g = fMax;
        wVar2.f1853h = fMax;
        wVar2.invalidate();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar2 = wVar2.l;
        if (wVar2.k && (pVar2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n)) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fMax, 1.0f);
            valueAnimatorOfFloat.setDuration(com.facebook.appevents.i.n(pVar2));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.p0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    yg4 yg4Var = w.n;
                    float fFloatValue = ((Float) ij6.g(valueAnimator2)).floatValue();
                    w wVar3 = this.a;
                    wVar3.g = fFloatValue;
                    wVar3.f1853h = fFloatValue;
                    wVar3.invalidate();
                }
            });
            valueAnimatorOfFloat.start();
            wVar2.f1854i = valueAnimatorOfFloat;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), n));
        this.j = uq1VarB;
        ki1.C(uq1VarB, null, null, new c(null), 3);
        ki1.C(uq1VarB, null, null, new d(null), 3);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f1854i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f1854i = null;
        uq1 uq1Var = this.j;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.j = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = this.g * getWidth();
        float height = getHeight();
        float f = this.d;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, f, f, this.c);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        this.f1853h = bVar.a();
        this.g = bVar.a();
        invalidate();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.a(this.f1853h);
        return bVar;
    }

    public final void setBarColor(int i2) {
        this.c.setColor(i2);
        invalidate();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends View.BaseSavedState {
        public float a;

        @NotNull
        public static final r0 b = new r0();

        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new q0();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Parcel parcel) {
            super(parcel);
            parcel.getClass();
            this.a = parcel.readFloat();
        }

        public final float a() {
            return this.a;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int i2) {
            parcel.getClass();
            super.writeToParcel(parcel, i2);
            parcel.writeFloat(this.a);
        }

        public final void a(float f) {
            this.a = f;
        }

        public b(@Nullable Parcelable parcelable) {
            super(parcelable);
        }
    }
}
