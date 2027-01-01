package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.re8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/HallNewBannerIndicatorView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "pointCount", "", "setPointCount", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HallNewBannerIndicatorView extends View {
    public int a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final Paint g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f2366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearGradient f2367i;
    public final Matrix j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallNewBannerIndicatorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        int color = Color.parseColor("#80FFFFFF");
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.g = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(color);
        this.f2366h = paint2;
        this.j = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.k);
        typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#80FFFFFF"));
        typedArrayObtainStyledAttributes.getColor(2, -1);
        this.c = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.d = dimension;
        this.b = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.f = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.f2367i = new LinearGradient(0.0f, 0.0f, dimension, 0.0f, new int[]{Color.parseColor("#FF13A0"), Color.parseColor("#FF213D"), Color.parseColor("#FF7A1A")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        canvas.getClass();
        int i2 = this.a;
        if (i2 > 1) {
            int i3 = 0;
            float f5 = 0.0f;
            while (i3 < i2) {
                float f6 = this.d;
                float f7 = this.e;
                float f8 = this.f;
                float f9 = this.c;
                if (i3 == 0) {
                    float f10 = f6 - ((f6 - f9) * 0.0f);
                    float f11 = ((f8 - f7) / 2.0f) * 0.0f;
                    f2 = f8 - ((f8 - f7) * 0.0f);
                    f3 = f11;
                    f4 = f10;
                    z = true;
                } else {
                    if (!(i3 == 0 && this.a - 1 == 0) && (i3 == 0 || i3 != 1)) {
                        f = (f8 - f7) / 2.0f;
                    } else {
                        f9 = f6 - ((f6 - f9) * 1.0f);
                        f = ((f8 - f7) / 2.0f) - (((f8 - f7) / 2.0f) * 0.0f);
                    }
                    f2 = f + f7;
                    f3 = f;
                    f4 = f9;
                    z = false;
                }
                Matrix matrix = this.j;
                matrix.setTranslate(f5, 0.0f);
                LinearGradient linearGradient = this.f2367i;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = this.g;
                paint.setShader(linearGradient);
                float f12 = f5 + f4;
                Paint paint2 = !z ? this.f2366h : paint;
                float f13 = this.c;
                Canvas canvas2 = canvas;
                canvas2.drawRoundRect(f5, f3, f12, f2, f13, f13, paint2);
                f5 += f4 + this.b;
                i3++;
                canvas = canvas2;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode != 1073741824 && mode2 != 1073741824) {
            int i4 = this.a;
            size = (int) (((i4 - 1) * this.b) + ((i4 - 1) * this.c) + this.d);
            size2 = (int) this.f;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setPointCount(int pointCount) {
        if (this.a != pointCount) {
            this.a = pointCount;
            requestLayout();
        }
    }
}
