package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.re8;
import defpackage.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/HallBannerIndicatorView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "pointCount", "", "setPointCount", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HallBannerIndicatorView extends View {
    public int a;
    public final float b;
    public final int c;
    public final int d;
    public int e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2365i;
    public final float j;
    public final Paint k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallBannerIndicatorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.c = -7829368;
        this.d = -1;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.k = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.k);
        this.c = typedArrayObtainStyledAttributes.getColor(0, -7829368);
        this.d = typedArrayObtainStyledAttributes.getColor(2, -1);
        this.f = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f2365i = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        canvas.getClass();
        Context context = getContext();
        context.getClass();
        boolean zP = u8b.p(context);
        float f9 = this.b;
        float f10 = 1.0f;
        int i2 = 0;
        Paint paint = this.k;
        float f11 = this.f;
        float f12 = this.j;
        float f13 = this.f2365i;
        int i3 = this.d;
        float f14 = this.g;
        int i4 = this.c;
        if (!zP) {
            int i5 = i4;
            int i6 = this.a;
            if (i6 > 1) {
                float f15 = 0.0f;
                while (i2 < i6) {
                    int i7 = this.e;
                    if (i2 == i7) {
                        paint.setColor(i3);
                        float f16 = this.f2364h;
                        float f17 = f12 - f13;
                        float f18 = f17 * f16;
                        float f19 = f14 - ((f14 - f11) * f16);
                        float f20 = (f17 / 2.0f) * f16;
                        f = f12 - f18;
                        f3 = f19;
                        f2 = f20;
                    } else {
                        if (!(i2 == 0 && i7 == this.a - 1) && (i2 == i7 || i2 != i7 + 1)) {
                            int i8 = i5;
                            paint.setColor(i8);
                            float f21 = (f12 - f13) / 2.0f;
                            f = f21 + f13;
                            i5 = i8;
                            f2 = f21;
                            f3 = f11;
                        } else {
                            paint.setColor(this.f2364h > 0.0f ? i3 : i5);
                            float f22 = this.f2364h;
                            float f23 = 1.0f - f22;
                            float f24 = (f14 - f11) * f23;
                            float f25 = f12 - f13;
                            float f26 = f23 * f25;
                            float f27 = f25 / 2.0f;
                            float f28 = f27 - (f27 * f22);
                            f3 = f14 - f24;
                            f4 = f22 > 0.0f ? f12 - f26 : f28 + f13;
                            f2 = f28;
                        }
                        float f29 = this.f;
                        canvas.drawRoundRect(f15, f2, f15 + f3, f4, f29, f29, paint);
                        f15 = f3 + f9 + f15;
                        i2++;
                        i6 = i6;
                    }
                    f4 = f;
                    float f210 = this.f;
                    canvas.drawRoundRect(f15, f2, f15 + f3, f4, f210, f210, paint);
                    f15 = f3 + f9 + f15;
                    i2++;
                    i6 = i6;
                }
                return;
            }
            return;
        }
        if (this.a > 1) {
            float width = getWidth() - getPaddingEnd();
            int i9 = this.a;
            while (i2 < i9) {
                int i10 = this.e;
                if (i2 == i10) {
                    paint.setColor(i3);
                    float f30 = this.f2364h;
                    float f31 = f12 - f13;
                    float f32 = f31 * f30;
                    float f33 = f14 - ((f14 - f11) * f30);
                    f5 = width - f33;
                    float f34 = (f31 / 2.0f) * f30;
                    f6 = f12 - f32;
                    f7 = f34;
                    f8 = f33;
                } else {
                    if (!(i2 == 0 && i10 == this.a - 1) && (i2 == i10 || i2 != i10 + 1)) {
                        paint.setColor(i4);
                        f5 = width - f11;
                        float f35 = (f12 - f13) / 2.0f;
                        f6 = f35 + f13;
                        f14 = f14;
                        f7 = f35;
                        f8 = f11;
                    } else {
                        paint.setColor(this.f2364h > 0.0f ? i3 : i4);
                        float f36 = this.f2364h;
                        float f37 = f10 - f36;
                        float f38 = (f14 - f11) * f37;
                        float f39 = f12 - f13;
                        float f40 = f37 * f39;
                        float f41 = f14 - f38;
                        f5 = width - f41;
                        float f42 = f39 / 2.0f;
                        float f43 = f42 - (f42 * f36);
                        f6 = f36 > 0.0f ? f12 - f40 : f43 + f13;
                        f8 = f41;
                        f7 = f43;
                    }
                    float f44 = this.f;
                    int i11 = i4;
                    float f45 = width;
                    canvas.drawRoundRect(f5, f7, f45, f6, f44, f44, paint);
                    i2++;
                    i3 = i3;
                    width = f45 - (f8 + f9);
                    f14 = f14;
                    i9 = i9;
                    i4 = i11;
                    f13 = f13;
                    f10 = f10;
                }
                float f46 = this.f;
                int i12 = i4;
                float f47 = width;
                canvas.drawRoundRect(f5, f7, f47, f6, f46, f46, paint);
                i2++;
                i3 = i3;
                width = f47 - (f8 + f9);
                f14 = f14;
                i9 = i9;
                i4 = i12;
                f13 = f13;
                f10 = f10;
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
            size = (int) (((i4 - 1) * this.b) + ((i4 - 1) * this.f) + this.g);
            size2 = (int) this.j;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setPointCount(int pointCount) {
        if (this.a != pointCount) {
            this.a = pointCount;
            requestLayout();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HallBannerIndicatorView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HallBannerIndicatorView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
