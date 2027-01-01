package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.jg8;
import defpackage.ji1;
import defpackage.lz;
import defpackage.re8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/HallWatchHistoryProgress;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "progress", "", "setProgress", "(F)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HallWatchHistoryProgress extends View {
    public final RectF a;
    public int b;
    public final Path c;
    public final RectF d;
    public final Path e;
    public final RectF f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2370i;
    public int j;
    public float k;
    public boolean l;
    public boolean m;
    public final Paint n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallWatchHistoryProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new RectF();
        this.c = new Path();
        this.d = new RectF();
        this.e = new Path();
        this.f = new RectF();
        this.f2369h = new float[8];
        this.l = true;
        this.m = ji1.x();
        Paint paint = new Paint(1);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.FILL);
        this.n = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.l);
        this.b = typedArrayObtainStyledAttributes.getColor(0, -7829368);
        this.g = typedArrayObtainStyledAttributes.getColor(1, -65536);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(int i2) {
        float[] fArr = this.f2369h;
        lz.o(fArr);
        float f = i2 / 2.0f;
        if (this.m) {
            fArr[0] = f;
            fArr[1] = f;
            fArr[6] = f;
            fArr[7] = f;
            return;
        }
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f;
        fArr[5] = f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float f = this.k;
        RectF rectF = this.a;
        Paint paint = this.n;
        RectF rectF2 = this.d;
        if (f <= 0.0f || this.j < getHeight() || getWidth() <= 0 || getHeight() <= 0) {
            paint.setColor(this.f2370i >= 1.0f ? this.g : this.b);
            canvas.drawRect(rectF, paint);
            if (this.f2370i >= 1.0f) {
                return;
            }
            paint.setColor(this.g);
            if (this.m) {
                rectF2.set(getWidth() - ((getWidth() - getHeight()) * this.f2370i), 0.0f, getWidth(), getHeight());
            } else {
                rectF2.set(0.0f, 0.0f, (getWidth() - getHeight()) * this.f2370i, getHeight());
            }
            Path path = this.c;
            path.reset();
            path.addRoundRect(rectF2, this.f2369h, Path.Direction.CCW);
            canvas.drawPath(path, paint);
            return;
        }
        boolean z = this.l;
        Path path2 = this.e;
        if (z) {
            this.l = false;
            path2.reset();
            float height = getHeight() - this.j;
            float width = getWidth();
            float height2 = getHeight();
            RectF rectF3 = this.f;
            rectF3.set(0.0f, height, width, height2);
            float f2 = this.k;
            path2.addRoundRect(rectF3, f2, f2, Path.Direction.CCW);
        }
        int iSave = canvas.save();
        canvas.clipPath(path2);
        paint.setColor(this.b);
        canvas.drawRect(rectF, paint);
        if (this.f2370i > 0.0f) {
            float width2 = getWidth() * this.f2370i;
            if (this.m) {
                rectF2.set(getWidth() - width2, 0.0f, getWidth(), getHeight());
            } else {
                rectF2.set(0.0f, 0.0f, width2, getHeight());
            }
            paint.setColor(this.g);
            canvas.drawRect(rectF2, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        boolean z = i2 == 1;
        if (this.m == z) {
            return;
        }
        this.m = z;
        a(getHeight());
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.a.set(0.0f, 0.0f, i2, i3);
        a(i3);
        this.l = true;
    }

    public final void setProgress(float progress) {
        float fC = jg8.c(progress, 0.0f, 1.0f);
        if (this.f2370i == fC) {
            return;
        }
        this.f2370i = fC;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HallWatchHistoryProgress(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HallWatchHistoryProgress(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
