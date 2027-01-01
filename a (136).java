package io.bidmachine.util.gradient;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import defpackage.fb4;
import defpackage.gb4;
import defpackage.hm9;
import defpackage.opb;
import defpackage.tg9;
import defpackage.y02;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a extends Drawable {
    public static final GradientDrawable$Orientation n = GradientDrawable$Orientation.TOP_BOTTOM;
    public fb4 a;
    public final Path b;
    public final RectF c;
    public final Paint d;
    public Rect e;
    public Paint f;
    public ColorFilter g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BlendModeColorFilter f3274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3275i;
    public Paint j;
    public boolean k;
    public boolean l;
    public tg9 m;

    public a(fb4 fb4Var) {
        this.b = new Path();
        this.c = new RectF();
        this.d = new Paint(1);
        this.f3275i = 255;
        this.l = true;
        this.a = fb4Var;
        f();
    }

    public static void d(a aVar, int i2, int i3) {
        fb4 fb4Var = aVar.a;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        fb4Var.f2752h = i2;
        fb4Var.e = colorStateListValueOf;
        fb4Var.a();
        Paint paint = aVar.f;
        if (paint == null) {
            paint = new Paint(1);
            aVar.f = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        paint.setStrokeWidth(i2);
        paint.setColor(i3);
        paint.setPathEffect(null);
        aVar.k = true;
        aVar.invalidateSelf();
    }

    public final void a() {
        fb4 fb4Var = this.a;
        if (this.l) {
            b();
            Path path = this.b;
            path.reset();
            float[] fArr = fb4Var.j;
            if (fArr != null) {
                path.addRoundRect(this.c, fArr, Path.Direction.CW);
            }
            this.l = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0075. Please report as an issue. */
    public final boolean b() {
        int[] iArr;
        double dMin;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        boolean z = this.k;
        RectF rectF = this.c;
        if (z) {
            this.k = false;
            Paint paint = this.f;
            Rect bounds = getBounds();
            bounds.getClass();
            float strokeWidth = paint != null ? paint.getStrokeWidth() * 0.5f : 0.0f;
            fb4 fb4Var = this.a;
            rectF.set(bounds.left + strokeWidth, bounds.top + strokeWidth, bounds.right - strokeWidth, bounds.bottom - strokeWidth);
            ColorStateList[] colorStateListArr = fb4Var.f;
            float f16 = fb4Var.t;
            float f17 = fb4Var.s;
            if (colorStateListArr != null) {
                GradientDrawable$GradientState$getColors$1 gradientDrawable$GradientState$getColors$1 = new Function1<ColorStateList, Integer>() { // from class: io.bidmachine.util.gradient.GradientDrawable$GradientState$getColors$1
                    @Override // kotlin.jvm.functions.Function1
                    @Nullable
                    public final Integer invoke(@Nullable ColorStateList colorStateList) {
                        if (colorStateList != null) {
                            return Integer.valueOf(colorStateList.getDefaultColor());
                        }
                        return null;
                    }
                };
                gradientDrawable$GradientState$getColors$1.getClass();
                iArr = new int[colorStateListArr.length];
                int length = colorStateListArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Integer num = (Integer) gradientDrawable$GradientState$getColors$1.invoke((Object) colorStateListArr[i2]);
                    if (num != null) {
                        iArr[i2] = num.intValue();
                    }
                }
            } else {
                iArr = null;
            }
            if (iArr != null && iArr.length > 1) {
                int i3 = fb4Var.b;
                int i4 = 18;
                if (i3 == 0) {
                    switch (gb4.$EnumSwitchMapping$0[fb4Var.c.ordinal()]) {
                        case 1:
                            f = rectF.left;
                            f2 = rectF.top;
                            f3 = rectF.bottom;
                            f11 = f3 * 1.0f;
                            f12 = f;
                            f13 = f12;
                            f14 = f2;
                            f15 = f11;
                            break;
                        case 2:
                            f4 = rectF.right;
                            f5 = rectF.top;
                            f6 = rectF.left * 1.0f;
                            f7 = rectF.bottom;
                            f11 = f7 * 1.0f;
                            f12 = f4;
                            f14 = f5;
                            f13 = f6;
                            f15 = f11;
                            break;
                        case 3:
                            f8 = rectF.right;
                            f9 = rectF.top;
                            f10 = rectF.left;
                            f12 = f8;
                            f14 = f9;
                            f15 = f14;
                            f13 = f10 * 1.0f;
                            break;
                        case 4:
                            f4 = rectF.right;
                            f5 = rectF.bottom;
                            f6 = rectF.left * 1.0f;
                            f7 = rectF.top;
                            f11 = f7 * 1.0f;
                            f12 = f4;
                            f14 = f5;
                            f13 = f6;
                            f15 = f11;
                            break;
                        case 5:
                            f = rectF.left;
                            f2 = rectF.bottom;
                            f3 = rectF.top;
                            f11 = f3 * 1.0f;
                            f12 = f;
                            f13 = f12;
                            f14 = f2;
                            f15 = f11;
                            break;
                        case 6:
                            f4 = rectF.left;
                            f5 = rectF.bottom;
                            f6 = rectF.right * 1.0f;
                            f7 = rectF.top;
                            f11 = f7 * 1.0f;
                            f12 = f4;
                            f14 = f5;
                            f13 = f6;
                            f15 = f11;
                            break;
                        case 7:
                            f8 = rectF.left;
                            f9 = rectF.top;
                            f10 = rectF.right;
                            f12 = f8;
                            f14 = f9;
                            f15 = f14;
                            f13 = f10 * 1.0f;
                            break;
                        default:
                            f4 = rectF.left;
                            f5 = rectF.top;
                            f6 = rectF.right * 1.0f;
                            f7 = rectF.bottom;
                            f11 = f7 * 1.0f;
                            f12 = f4;
                            f14 = f5;
                            f13 = f6;
                            f15 = f11;
                            break;
                    }
                    this.m = new opb(new LinearGradient(f12, f14, f13, f15, iArr, fb4Var.g, Shader.TileMode.CLAMP), i4);
                } else {
                    int[] iArr2 = iArr;
                    if (i3 == 1) {
                        float f18 = rectF.left;
                        float fA = y02.a(rectF.right, f18, f17, f18);
                        float f19 = rectF.top;
                        float fA2 = y02.a(rectF.bottom, f19, f16, f19);
                        float f20 = fb4Var.u;
                        int i5 = fb4Var.v;
                        if (i5 == 1) {
                            int i6 = fb4Var.l;
                            float fWidth = i6 >= 0 ? i6 : rectF.width();
                            int i7 = fb4Var.m;
                            dMin = Math.min(fWidth, i7 >= 0 ? i7 : rectF.height());
                        } else {
                            if (i5 == 2) {
                                dMin = Math.min(rectF.width(), rectF.height());
                            }
                            if (f20 <= 0.0f) {
                                f20 = 0.001f;
                            }
                            this.m = new opb(new RadialGradient(fA, fA2, f20, iArr2, (float[]) null, Shader.TileMode.CLAMP), i4);
                        }
                        f20 *= (float) dMin;
                        if (f20 <= 0.0f) {
                            f20 = 0.001f;
                        }
                        this.m = new opb(new RadialGradient(fA, fA2, f20, iArr2, (float[]) null, Shader.TileMode.CLAMP), i4);
                    } else if (i3 == 2) {
                        float f21 = rectF.left;
                        float fA3 = y02.a(rectF.right, f21, f17, f21);
                        float f22 = rectF.top;
                        this.m = new opb(new SweepGradient(fA3, y02.a(rectF.bottom, f22, f16, f22), iArr2, (float[]) null), i4);
                    } else if (i3 == 3 && iArr2.length >= 4) {
                        this.m = new hm9(rectF, iArr2);
                    }
                }
                if (fb4Var.d == null) {
                    this.d.setColor(-16777216);
                }
            }
        }
        return !rectF.isEmpty();
    }

    public final void c(float f) {
        fb4 fb4Var = this.a;
        fb4Var.getClass();
        if (f < 0.0f) {
            f = 0.0f;
        }
        fb4Var.f2753i = f;
        fb4Var.j = null;
        fb4Var.a();
        this.l = true;
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        float f;
        RectF rectF;
        Canvas canvas2;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        canvas.getClass();
        if (b()) {
            tg9 tg9Var = this.m;
            Shader shaderC = tg9Var != null ? tg9Var.c(canvas.isHardwareAccelerated()) : null;
            Paint paint6 = this.d;
            paint6.setShader(shaderC);
            int alpha = paint6.getAlpha();
            Paint paint7 = this.f;
            int alpha2 = paint7 != null ? paint7.getAlpha() : 0;
            int i2 = this.f3275i;
            int i3 = (((i2 >> 7) + i2) * alpha) >> 8;
            int i4 = ((i2 + (i2 >> 7)) * alpha2) >> 8;
            Paint paint8 = this.f;
            float strokeWidth = paint8 != null ? paint8.getStrokeWidth() : 0.0f;
            boolean z2 = i4 > 0 && strokeWidth > 0.0f;
            boolean z3 = i3 > 0;
            fb4 fb4Var = this.a;
            ColorFilter colorFilter = this.g;
            if (colorFilter == null) {
                colorFilter = this.f3274h;
            }
            if (z2 && z3) {
                fb4Var.getClass();
                if (i4 >= 255 || (this.f3275i >= 255 && colorFilter == null)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            RectF rectF2 = this.c;
            if (z) {
                Paint paint9 = this.j;
                if (paint9 == null) {
                    paint9 = new Paint();
                    this.j = paint9;
                }
                Paint paint10 = paint9;
                paint10.setDither(fb4Var.r);
                paint10.setAlpha(this.f3275i);
                paint10.setColorFilter(colorFilter);
                f = 0.0f;
                rectF = rectF2;
                canvas.saveLayer(rectF2.left - strokeWidth, rectF2.top - strokeWidth, rectF2.right + strokeWidth, rectF2.bottom + strokeWidth, paint10);
                canvas2 = canvas;
                paint6.setColorFilter(null);
                Paint paint11 = this.f;
                if (paint11 != null) {
                    paint11.setColorFilter(null);
                }
            } else {
                f = 0.0f;
                rectF = rectF2;
                canvas2 = canvas;
                paint6.setAlpha(i3);
                paint6.setDither(fb4Var.r);
                paint6.setColorFilter(colorFilter);
                if (colorFilter != null && fb4Var.d == null) {
                    paint6.setColor(this.f3275i << 24);
                }
                if (z2 && (paint = this.f) != null) {
                    paint.setAlpha(i4);
                    paint.setDither(fb4Var.r);
                    paint.setColorFilter(colorFilter);
                }
            }
            fb4Var.getClass();
            if (fb4Var.j != null) {
                a();
                Path path = this.b;
                canvas2.drawPath(path, paint6);
                if (z2 && (paint5 = this.f) != null) {
                    canvas2.drawPath(path, paint5);
                }
            } else {
                float f2 = fb4Var.f2753i;
                if (f2 > f) {
                    float fMin = (float) Math.min(f2, Math.min(rectF.width(), rectF.height()) * 0.5d);
                    canvas2.drawRoundRect(rectF, fMin, fMin, paint6);
                    if (z2 && (paint3 = this.f) != null) {
                        canvas2.drawRoundRect(rectF, fMin, fMin, paint3);
                    }
                } else {
                    if (paint6.getColor() != 0 || colorFilter != null || paint6.getShader() != null) {
                        canvas2.drawRect(rectF, paint6);
                    }
                    if (z2 && (paint2 = this.f) != null) {
                        canvas2.drawRect(rectF, paint2);
                    }
                }
            }
            if (z) {
                canvas2.restore();
                return;
            }
            paint6.setAlpha(alpha);
            if (!z2 || (paint4 = this.f) == null) {
                return;
            }
            paint4.setAlpha(alpha2);
        }
    }

    public final BlendModeColorFilter e(BlendModeColorFilter blendModeColorFilter, ColorStateList colorStateList, BlendMode blendMode) {
        if (colorStateList == null || blendMode == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return blendModeColorFilter;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        return (blendModeColorFilter != null && blendModeColorFilter.getColor() == colorForState && blendModeColorFilter.getMode() == blendMode) ? blendModeColorFilter : new BlendModeColorFilter(colorForState, blendMode);
    }

    public final void f() {
        fb4 fb4Var = this.a;
        ColorStateList colorStateList = fb4Var.d;
        Paint paint = this.d;
        if (colorStateList != null) {
            paint.setColor(colorStateList.getColorForState(getState(), 0));
        } else if (fb4Var.f == null) {
            paint.setColor(0);
        } else {
            paint.setColor(-16777216);
        }
        this.e = fb4Var.k;
        int i2 = fb4Var.f2752h;
        if (i2 >= 0) {
            Paint paint2 = this.f;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.f = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(i2);
            }
            ColorStateList colorStateList2 = fb4Var.e;
            if (colorStateList2 != null) {
                paint2.setColor(colorStateList2.getColorForState(getState(), 0));
            }
        }
        this.f3274h = e(this.f3274h, fb4Var.y, fb4Var.z);
        this.k = true;
        fb4Var.a();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f3275i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return this.a.a | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        fb4 fb4Var = this.a;
        fb4Var.a = getChangingConfigurations();
        return fb4Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f3275i != 255) {
            return -3;
        }
        fb4 fb4Var = this.a;
        if (!fb4Var.w) {
            return -3;
        }
        Paint paint = this.f;
        if (fb4Var.f2752h < 0 || paint == null || ((paint.getColor() >> 24) & 255) == 255) {
            return (this.a.f != null || ((this.d.getColor() >> 24) & 255) == 255) ? -1 : -3;
        }
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        float f;
        outline.getClass();
        fb4 fb4Var = this.a;
        Paint paint = this.f;
        Rect bounds = getBounds();
        bounds.getClass();
        float f2 = 0.0f;
        if (fb4Var.x) {
            int i2 = this.a.f2752h;
            Paint paint2 = this.d;
            if (i2 <= 0 || paint == null || paint.getAlpha() == paint2.getAlpha()) {
                int alpha = paint2.getAlpha();
                int i3 = this.f3275i;
                f = (((i3 + (i3 >> 7)) * alpha) >> 8) / 255.0f;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        outline.setAlpha(f);
        float[] fArr = fb4Var.j;
        if (fArr == null) {
            float f3 = fb4Var.f2753i;
            outline.setRoundRect(bounds, f3 > 0.0f ? (float) Math.min(f3, Math.min(bounds.width(), bounds.height()) * 0.5d) : 0.0f);
            return;
        }
        a();
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(this.b);
            return;
        }
        for (float f4 : fArr) {
            f2 += f4;
        }
        outline.setRoundRect(bounds, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.getClass();
        Rect rect2 = this.e;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        fb4 fb4Var = this.a;
        return super.isStateful() || ((colorStateList = fb4Var.d) != null && colorStateList.isStateful()) || (((colorStateList2 = fb4Var.e) != null && colorStateList2.isStateful()) || ((colorStateList3 = fb4Var.y) != null && colorStateList3.isStateful()));
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (super.mutate() == this) {
            this.a = new fb4(this.a);
            f();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.l = true;
        this.k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        super.onLevelChange(i2);
        this.k = true;
        this.l = true;
        invalidateSelf();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        BlendMode blendMode;
        ColorStateList colorStateList;
        int colorForState;
        iArr.getClass();
        fb4 fb4Var = this.a;
        ColorStateList colorStateList2 = fb4Var.d;
        if (colorStateList2 != null) {
            int colorForState2 = colorStateList2.getColorForState(iArr, 0);
            Paint paint = this.d;
            if (paint.getColor() != colorForState2) {
                paint.setColor(colorForState2);
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        Paint paint2 = this.f;
        if (paint2 != null && (colorStateList = fb4Var.e) != null && paint2.getColor() != (colorForState = colorStateList.getColorForState(iArr, 0))) {
            paint2.setColor(colorForState);
            z = true;
        }
        ColorStateList colorStateList3 = fb4Var.y;
        if (colorStateList3 != null && (blendMode = fb4Var.z) != null) {
            this.f3274h = e(this.f3274h, colorStateList3, blendMode);
            z = true;
        }
        if (!z) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.f3275i != i2) {
            this.f3275i = i2;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.g != colorFilter) {
            this.g = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        fb4 fb4Var = this.a;
        if (fb4Var.r != z) {
            fb4Var.r = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        fb4 fb4Var = this.a;
        fb4Var.z = blendMode;
        this.f3274h = e(this.f3274h, fb4Var.y, blendMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        fb4 fb4Var = this.a;
        fb4Var.y = colorStateList;
        this.f3274h = e(this.f3274h, colorStateList, fb4Var.z);
        invalidateSelf();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(GradientDrawable$Orientation gradientDrawable$Orientation, int[] iArr) {
        this(new fb4(gradientDrawable$Orientation, iArr));
        gradientDrawable$Orientation.getClass();
    }

    public a() {
        this(new fb4(n, null));
    }
}
