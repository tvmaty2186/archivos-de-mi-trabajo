package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import defpackage.goa;
import defpackage.ji1;
import defpackage.lg;
import defpackage.qe8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/CodeBoxView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "error", "", "setError", "(Z)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodeBoxView extends View {
    public static final /* synthetic */ int y = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2345i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;
    public final int n;
    public final int o;
    public final int p;
    public boolean q;
    public ValueAnimator r;
    public final float s;
    public String t;
    public boolean u;
    public final Paint v;
    public final RectF w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:19:0x0126  */
    /* JADX WARN: Code duplicated, block: B:22:0x012c  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.graphics.RectF] */
    /* JADX WARN: Type inference failed for: r15v8, types: [android.content.res.TypedArray] */
    public CodeBoxView(@NotNull Context context, @Nullable AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        context.getClass();
        this.a = 4;
        int iE = goa.e(48.0f);
        this.b = iE;
        int iE2 = goa.e(48.0f);
        this.c = iE2;
        int iE3 = goa.e(12.0f);
        this.d = iE3;
        int iE4 = goa.e(4.0f);
        this.e = iE4;
        float fApplyDimension = TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics());
        this.f = fApplyDimension;
        this.g = -1;
        int iE5 = goa.e(1.5f);
        this.f2345i = iE5;
        this.j = -7829368;
        this.k = -1;
        this.l = -65536;
        this.n = -1;
        int iE6 = goa.e(2.0f);
        this.o = iE6;
        int iE7 = goa.e(20.0f);
        this.p = iE7;
        this.t = "";
        this.v = new Paint(1);
        TypedArray rectF = new RectF();
        this.w = rectF;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.p, 0, 0);
                try {
                    this.f2344h = typedArrayObtainStyledAttributes.getInt(0, this.f2344h);
                    this.a = typedArrayObtainStyledAttributes.getInt(9, 4);
                    this.b = (int) typedArrayObtainStyledAttributes.getDimension(8, iE);
                    this.c = (int) typedArrayObtainStyledAttributes.getDimension(5, iE2);
                    this.d = (int) typedArrayObtainStyledAttributes.getDimension(7, iE3);
                    this.e = (int) typedArrayObtainStyledAttributes.getDimension(6, iE4);
                    this.f = typedArrayObtainStyledAttributes.getDimension(11, fApplyDimension);
                    this.g = typedArrayObtainStyledAttributes.getColor(10, -1);
                    int dimension = (int) typedArrayObtainStyledAttributes.getDimension(4, iE5);
                    this.f2345i = dimension;
                    this.j = typedArrayObtainStyledAttributes.getColor(2, -7829368);
                    this.k = typedArrayObtainStyledAttributes.getColor(3, -1);
                    this.l = typedArrayObtainStyledAttributes.getColor(1, -65536);
                    this.m = typedArrayObtainStyledAttributes.getBoolean(15, true);
                    this.n = typedArrayObtainStyledAttributes.getColor(12, -1);
                    this.o = (int) typedArrayObtainStyledAttributes.getDimension(14, iE6);
                    this.p = (int) typedArrayObtainStyledAttributes.getDimension(13, iE7);
                    this.s = dimension / 2.0f;
                    rectF = typedArrayObtainStyledAttributes;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    rectF = typedArrayObtainStyledAttributes;
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (this.m) {
                        a();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (rectF != 0) {
                    rectF.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            rectF = 0;
            if (rectF != 0) {
                rectF.recycle();
            }
            throw th;
        }
        rectF.recycle();
        if (this.m) {
            a();
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new lg(this, 3));
        valueAnimatorOfFloat.start();
        this.r = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.r;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.r = null;
        this.q = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width;
        int i2;
        canvas.getClass();
        int i3 = 0;
        while (i3 < this.a) {
            boolean zX = ji1.x();
            int i4 = this.d;
            int i5 = this.b;
            if (zX) {
                width = getWidth() - ((i4 + i5) * i3);
                f = width - i5;
            } else {
                f = (i4 + i5) * i3;
                width = i5 + f;
            }
            float f2 = this.c;
            RectF rectF = this.w;
            rectF.set(f, 0.0f, width, f2);
            float f3 = this.s;
            rectF.inset(f3, f3);
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.v;
            paint.setStyle(style);
            paint.setColor(this.f2344h);
            float f4 = this.e;
            canvas.drawRoundRect(rectF, f4, f4, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f2345i);
            if (this.u) {
                i2 = this.l;
            } else {
                i2 = (!this.x && i3 == this.t.length()) ? this.k : this.j;
            }
            paint.setColor(i2);
            canvas.drawRoundRect(rectF, f4, f4, paint);
            if (i3 < this.t.length()) {
                paint.setStyle(style);
                paint.setColor(this.g);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(this.f);
                canvas.drawText(this.t, i3, i3 + 1, rectF.centerX(), rectF.centerY() - ((paint.ascent() + paint.descent()) / 2.0f), paint);
                paint = paint;
            }
            int i6 = i3;
            if (this.m && this.q && !this.u && i6 == this.t.length()) {
                paint.setColor(this.n);
                paint.setStrokeWidth(this.o);
                float fCenterX = rectF.centerX();
                float fCenterY = rectF.centerY();
                float f5 = this.p / 2;
                canvas.drawLine(fCenterX, fCenterY - f5, rectF.centerX(), rectF.centerY() + f5, paint);
            }
            i3 = i6 + 1;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4 = this.b;
        int i5 = this.a;
        setMeasuredDimension(((i5 - 1) * this.d) + (i4 * i5), this.c);
    }

    public final void setError(boolean error) {
        this.u = error;
        if (error) {
            ValueAnimator valueAnimator = this.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.r = null;
            this.q = false;
        } else if (this.m) {
            a();
        }
        invalidate();
    }
}
