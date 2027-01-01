package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r32;
import defpackage.ws1;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/view/WatchTaskCircleProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "progress", "", "setProgress", "(F)V", "getProgress", "()F", AppLovinMediationProvider.MAX, "setMax", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WatchTaskCircleProgressBar extends View {
    public float a;
    public int b;
    public final int c;
    public final Paint d;
    public final RectF e;
    public SweepGradient f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2404h;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.view.WatchTaskCircleProgressBar$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.view.WatchTaskCircleProgressBar$1", f = "WatchTaskCircleProgressBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WatchTaskCircleProgressBar.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            WatchTaskCircleProgressBar.this.f2404h = r32.f();
            if (WatchTaskCircleProgressBar.this.getWidth() > 0 && WatchTaskCircleProgressBar.this.getHeight() > 0) {
                WatchTaskCircleProgressBar watchTaskCircleProgressBar = WatchTaskCircleProgressBar.this;
                watchTaskCircleProgressBar.a(watchTaskCircleProgressBar.getWidth(), WatchTaskCircleProgressBar.this.getHeight());
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTaskCircleProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = 100;
        int iA = z69.a(2.0f);
        this.c = iA;
        Paint paint = new Paint();
        this.d = paint;
        this.e = new RectF();
        this.f2404h = 1;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new AnonymousClass1(null));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(iA);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int i2, int i3) {
        int i4 = this.f2404h;
        Paint paint = this.d;
        if (i4 == 0) {
            paint.setColor(Color.parseColor("#ffc786"));
            return;
        }
        if (this.f == null) {
            float f = i2 / 2.0f;
            float f2 = i3 / 2.0f;
            this.f = new SweepGradient(f, f2, new int[]{Color.parseColor("#FFFFFF"), Color.parseColor("#FF9808"), Color.parseColor("#F26118"), Color.parseColor("#FFFFFF")}, (float[]) null);
            Matrix matrix = new Matrix();
            matrix.setRotate(-5.0f, f, f2);
            SweepGradient sweepGradient = this.f;
            if (sweepGradient != null) {
                sweepGradient.setLocalMatrix(matrix);
            }
            paint.setShader(this.f);
        }
    }

    /* JADX INFO: renamed from: getProgress, reason: from getter */
    public final float getA() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        canvas.save();
        canvas.rotate(-90.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawArc(this.e, 0.0f, this.g, false, this.d);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
        float f = this.c / 2.0f;
        float f2 = iMin - f;
        this.e.set(f, f, f2, f2);
        this.g = (360.0f * this.a) / this.b;
        a(getMeasuredWidth(), getMeasuredHeight());
    }

    public final void setMax(int max) {
        this.b = max;
    }

    public final void setProgress(float progress) {
        this.a = progress;
        this.g = (360.0f * progress) / this.b;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatchTaskCircleProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
