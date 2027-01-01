package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.an;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/view/AnimatablePillProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "circle", "", "setStatisticsShape", "(Z)V", "", "progress", "setProgress", "(F)V", TtmlNode.ATTR_TTS_COLOR, "setShapeColor", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnimatablePillProgressView extends View {
    public static final /* synthetic */ int r = 0;
    public final Paint a;
    public final Paint b;
    public final Path c;
    public final Path d;
    public final Path e;
    public final PathMeasure f;
    public final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f2332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f2333i;
    public Boolean j;
    public final Path k;
    public final Matrix l;
    public final Matrix m;
    public final float[] n;
    public final Paint o;
    public float p;
    public int q;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.view.AnimatablePillProgressView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.view.AnimatablePillProgressView$1", f = "AnimatablePillProgressView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnimatablePillProgressView.this.new AnonymousClass1(continuation);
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
            AnimatablePillProgressView.this.q = r32.f();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatablePillProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#33000000"));
        this.a = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(z69.a(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.b = paint2;
        this.c = new Path();
        this.d = new Path();
        this.e = new Path();
        this.f = new PathMeasure();
        this.g = new RectF();
        this.k = new Path();
        this.l = new Matrix();
        this.m = new Matrix();
        this.n = new float[2];
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setColor(654311423);
        this.o = paint3;
        this.q = 1;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new AnonymousClass1(null));
    }

    public final void a(int i2, long j) {
        ValueAnimator valueAnimator = this.f2333i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i3 = getLayoutParams().height;
        if (i3 == i2) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i2);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new an(this, 0));
        valueAnimatorOfInt.start();
        this.f2333i = valueAnimatorOfInt;
    }

    public final void b(int i2, long j) {
        ValueAnimator valueAnimator = this.f2332h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i3 = getLayoutParams().width;
        if (i3 == i2) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i2);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new an(this, 1));
        valueAnimatorOfInt.start();
        this.f2332h = valueAnimatorOfInt;
    }

    public final void c(Path path, float f, float f2, float f3, float f4) {
        float f5 = (f4 - f2) / 2.0f;
        path.moveTo(f3, f4);
        path.lineTo(f + f5, f4);
        RectF rectF = this.g;
        rectF.set(f, f2, (f5 * 2.0f) + f, f4);
        path.arcTo(rectF, 90.0f, 180.0f, false);
        path.lineTo(f3, f2);
    }

    public final void d(float f, float f2) {
        SweepGradient sweepGradient;
        Boolean bool = this.j;
        Paint paint = this.b;
        if (bool == null) {
            if (this.q == 0) {
                paint.setColor(Color.parseColor("#ffc786"));
                return;
            }
            if (f == f2) {
                float f3 = f / 2.0f;
                float f4 = f2 / 2.0f;
                sweepGradient = new SweepGradient(f3, f4, new int[]{Color.parseColor("#FFFFFF"), Color.parseColor("#FF9808"), Color.parseColor("#F26118"), Color.parseColor("#FFFFFF")}, (float[]) null);
                Matrix matrix = new Matrix();
                matrix.setRotate(-90.0f, f3, f4);
                sweepGradient.setLocalMatrix(matrix);
            } else {
                sweepGradient = new SweepGradient(f / 2.0f, f2 / 2.0f, new int[]{Color.parseColor("#FF9808"), Color.parseColor("#F26118"), Color.parseColor("#FFFFFF")}, (float[]) null);
            }
            paint.setShader(sweepGradient);
            return;
        }
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        boolean zB = Intrinsics.b(bool, Boolean.TRUE);
        float f5 = f2 / (zB ? 48.0f : 32.0f);
        paint.setStrokeWidth((zB ? 2.0f : 1.5f) * f5);
        this.o.setStrokeWidth(paint.getStrokeWidth());
        if (r32.z().booleanValue()) {
            paint.setShader(null);
            paint.setColor(-23040);
            return;
        }
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{-1, -23040}, (float[]) null, Shader.TileMode.CLAMP);
        Matrix matrix2 = this.l;
        if (zB) {
            matrix2.setScale(23.0489f, 33.0931f);
            matrix2.postRotate(3.7314f);
            matrix2.postScale(f / 48.0f, f2 / 48.0f);
        } else {
            matrix2.setScale(21.2132f, 21.9203f);
            matrix2.postRotate(45.0f);
            matrix2.postScale(f5, f5);
        }
        radialGradient.setLocalMatrix(matrix2);
        paint.setShader(radialGradient);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f2332h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f2333i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Shader shader;
        AnimatablePillProgressView animatablePillProgressView = this;
        canvas.getClass();
        super.onDraw(canvas);
        float width = animatablePillProgressView.getWidth();
        float height = animatablePillProgressView.getHeight();
        Path path3 = animatablePillProgressView.c;
        path3.reset();
        Path path4 = animatablePillProgressView.d;
        path4.reset();
        Boolean bool = animatablePillProgressView.j;
        Paint paint = animatablePillProgressView.o;
        Path path5 = animatablePillProgressView.k;
        Paint paint2 = animatablePillProgressView.b;
        RectF rectF = animatablePillProgressView.g;
        if (bool != null) {
            path5.reset();
            if (width <= 0.0f || height <= 0.0f) {
                path = path3;
                path2 = path5;
            } else if (Intrinsics.b(animatablePillProgressView.j, Boolean.TRUE)) {
                rectF.set(0.0f, 0.0f, width, height);
                path3.addOval(rectF, Path.Direction.CW);
                rectF.set(width / 48.0f, height / 48.0f, (width * 47.0f) / 48.0f, (height * 47.0f) / 48.0f);
                path4.addArc(rectF, -90.0f, 360.0f);
                path5.set(path4);
                path = path3;
                path2 = path5;
            } else {
                animatablePillProgressView.c(path3, 0.0f, 0.0f, width, height);
                path = path3;
                path.close();
                float strokeWidth = paint.getStrokeWidth() / 2.0f;
                animatablePillProgressView = this;
                path2 = path5;
                animatablePillProgressView.c(path2, strokeWidth, strokeWidth, width, height - strokeWidth);
                path4.set(path2);
            }
        } else {
            path = path3;
            path2 = path5;
            float strokeWidth2 = paint2.getStrokeWidth() / 2.0f;
            float f = width - strokeWidth2;
            float f2 = height - strokeWidth2;
            float f3 = (f2 - strokeWidth2) / 2.0f;
            if (width <= height) {
                rectF.set(strokeWidth2, strokeWidth2, f, f2);
                path4.addArc(rectF, -90.0f, 360.0f);
                path.set(path4);
                path.close();
            } else {
                path4.moveTo(f, f2);
                path4.lineTo(strokeWidth2 + f3, f2);
                rectF.set(strokeWidth2, strokeWidth2, (f3 * 2.0f) + strokeWidth2, f2);
                path4.arcTo(rectF, 90.0f, 180.0f, false);
                path4.lineTo(f, strokeWidth2);
                path.set(path4);
                path.lineTo(f, f2);
                path.close();
            }
        }
        canvas.drawPath(path, animatablePillProgressView.a);
        if (animatablePillProgressView.j != null) {
            canvas.drawPath(path2, paint);
        }
        PathMeasure pathMeasure = animatablePillProgressView.f;
        pathMeasure.setPath(path4, false);
        float length = pathMeasure.getLength() * animatablePillProgressView.p;
        Path path6 = animatablePillProgressView.e;
        path6.reset();
        pathMeasure.getSegment(0.0f, length, path6, true);
        if (animatablePillProgressView.j != null && length > 0.0f && (shader = paint2.getShader()) != null) {
            float length2 = pathMeasure.getLength();
            if (length > length2) {
                length = length2;
            }
            float[] fArr = animatablePillProgressView.n;
            if (pathMeasure.getPosTan(length, fArr, null)) {
                Matrix matrix = animatablePillProgressView.l;
                Matrix matrix2 = animatablePillProgressView.m;
                matrix2.set(matrix);
                matrix2.postTranslate(fArr[0], fArr[1]);
                shader.setLocalMatrix(matrix2);
            }
        }
        canvas.drawPath(path6, paint2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d(i2, i3);
    }

    public final void setProgress(float progress) {
        this.p = progress / 100.0f;
        invalidate();
    }

    public final void setShapeColor(int color) {
        this.a.setColor(color);
        invalidate();
    }

    public final void setStatisticsShape(boolean circle) {
        this.j = Boolean.valueOf(circle);
        this.a.setColor(circle ? Integer.MIN_VALUE : 1291845632);
        d(getWidth(), getHeight());
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatablePillProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatablePillProgressView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AnimatablePillProgressView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
