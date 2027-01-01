package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.google.android.flexbox.FlexItem;
import kotlin.Unit;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oq0 extends Drawable {
    public static final /* synthetic */ KProperty[] z;
    public final Context a;
    public final rq9 b;
    public qq0 c;
    public gz6 d;
    public final mq0 e;
    public Integer[] f;
    public nd1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public fm1 f3829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3830i;
    public final float j;
    public Path k;
    public final Paint l;
    public boolean m;
    public Path n;
    public Path o;
    public Path p;
    public Path q;
    public Path r;
    public PointF s;
    public PointF t;
    public PointF u;
    public PointF v;
    public RectF w;
    public RectF x;
    public RectF y;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(oq0.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0);
        wq8.a.getClass();
        z = new KProperty[]{mutablePropertyReference1Impl};
    }

    public oq0(Context context, rq9 rq9Var, qq0 qq0Var, gz6 gz6Var, BorderStyle borderStyle) {
        context.getClass();
        this.a = context;
        this.b = rq9Var;
        this.c = qq0Var;
        this.d = gz6Var;
        this.e = new mq0(borderStyle, this);
        this.g = new nd1(-16777216, -16777216, -16777216, -16777216);
        this.f3830i = 255;
        this.j = 0.8f;
        this.l = new Paint(1);
        this.m = true;
    }

    public static void d(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double dAbs = Math.abs(d3 - d) / 2.0d;
        double dAbs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = dAbs2 * dAbs2;
        double d16 = dAbs * dAbs;
        double dA = ij6.a(d16, d13, d13, d15);
        double d17 = 2.0d * dAbs * dAbs * d14 * d13;
        double d18 = (-(d16 * ((d14 * d14) - d15))) / dA;
        double d19 = dA * 2.0d;
        double dSqrt = ((-d17) / d19) - Math.sqrt(Math.pow(d17 / d19, 2.0d) + d18);
        double d20 = (d13 * dSqrt) + d14;
        double d21 = dSqrt + d9;
        double d22 = d20 + d10;
        if (Double.isNaN(d21) || Double.isNaN(d22)) {
            return;
        }
        pointF.x = (float) d21;
        pointF.y = (float) d22;
    }

    public static float e(float f, float f2) {
        float f3 = f - f2;
        if (f3 < 0.0f) {
            return 0.0f;
        }
        return f3;
    }

    public static DashPathEffect f(BorderStyle borderStyle, float f) {
        int i2 = lq0.$EnumSwitchMapping$0[borderStyle.ordinal()];
        if (i2 == 1) {
            return null;
        }
        if (i2 == 2) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
        }
        if (i2 == 3) {
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        l2c.g();
        return null;
    }

    public static int g(int i2, int i3) {
        if (i3 == 255) {
            return i2;
        }
        if (i3 == 0) {
            return i2 & FlexItem.MAX_SIZE;
        }
        return (i2 & FlexItem.MAX_SIZE) | ((((i2 >>> 24) * ((i3 + (i3 >> 7)) >> 7)) >> 8) << 24);
    }

    public final RectF a() {
        gz6 gz6Var = this.d;
        if (gz6Var == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        RectF rectFQ = gz6Var.Q(getLayoutDirection(), this.a);
        return new RectF(Float.isNaN(rectFQ.left) ? 0.0f : jr0.U(rectFQ.left), Float.isNaN(rectFQ.top) ? 0.0f : jr0.U(rectFQ.top), Float.isNaN(rectFQ.right) ? 0.0f : jr0.U(rectFQ.right), Float.isNaN(rectFQ.bottom) ? 0.0f : jr0.U(rectFQ.bottom));
    }

    public final void b(Canvas canvas, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (i2 == 0) {
            return;
        }
        if (this.k == null) {
            this.k = new Path();
        }
        int iG = g(i2, this.f3830i);
        Paint paint = this.l;
        paint.setColor(iG);
        Path path = this.k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.k;
        if (path2 != null) {
            path2.moveTo(f, f2);
        }
        Path path3 = this.k;
        if (path3 != null) {
            path3.lineTo(f3, f4);
        }
        Path path4 = this.k;
        if (path4 != null) {
            path4.lineTo(f5, f6);
        }
        Path path5 = this.k;
        if (path5 != null) {
            path5.lineTo(f7, f8);
        }
        Path path6 = this.k;
        if (path6 != null) {
            path6.lineTo(f, f2);
        }
        Path path7 = this.k;
        if (path7 != null) {
            canvas.drawPath(path7, paint);
        }
    }

    public final BorderStyle c() {
        KProperty kProperty = z[0];
        mq0 mq0Var = this.e;
        mq0Var.getClass();
        kProperty.getClass();
        return (BorderStyle) mq0Var.b;
    }

    /* JADX WARN: Code duplicated, block: B:324:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:519:0x09c2  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        nd1 nd1Var;
        int i2;
        int i3;
        int i4;
        char c;
        float f;
        float f2;
        Paint paint;
        float f3;
        float f4;
        float f5;
        Path path;
        float f6;
        Path path2;
        float f7;
        PointF pointF;
        PointF pointF2;
        float f8;
        Canvas canvas2;
        Integer num;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        DashPathEffect dashPathEffectF;
        canvas.getClass();
        BorderStyle borderStyleC = c();
        rq9 rq9Var = this.b;
        fm1 fm1VarC = null;
        Paint paint2 = this.l;
        if (borderStyleC != null) {
            if (c() != null) {
                float f9 = rq9Var != null ? ((float[]) rq9Var.c)[8] : Float.NaN;
                if (Float.isNaN(f9)) {
                    f9 = 0.0f;
                }
                dashPathEffectF = f(borderStyleC, f9);
            } else {
                dashPathEffectF = null;
            }
            paint2.setPathEffect(dashPathEffectF);
        }
        Integer[] numArr = this.f;
        Context context = this.a;
        if (numArr != null) {
            int layoutDirection = getLayoutDirection();
            context.getClass();
            if (layoutDirection == 0) {
                Integer num2 = numArr[LogicalEdge.START.ordinal()];
                int iIntValue4 = (num2 == null && (num2 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num2 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num2 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
                Integer num3 = numArr[LogicalEdge.BLOCK_START.ordinal()];
                int iIntValue5 = (num3 == null && (num3 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num3 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num3 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num3 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
                Integer num4 = numArr[LogicalEdge.END.ordinal()];
                int iIntValue6 = (num4 == null && (num4 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num4 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num4 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num4.intValue();
                Integer num5 = numArr[LogicalEdge.BLOCK_END.ordinal()];
                if (num5 == null && (num5 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num5 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num5 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                    Integer num6 = numArr[LogicalEdge.ALL.ordinal()];
                    iIntValue = num6 != null ? num6.intValue() : -16777216;
                } else {
                    iIntValue = num5.intValue();
                }
                nd1Var = new nd1(iIntValue4, iIntValue5, iIntValue6, iIntValue);
            } else {
                if (layoutDirection != 1) {
                    zg0.p("Expected resolved layout direction");
                    return;
                }
                if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
                    Integer num7 = numArr[LogicalEdge.END.ordinal()];
                    int iIntValue7 = (num7 == null && (num7 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num7 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num7 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
                    Integer num8 = numArr[LogicalEdge.BLOCK_START.ordinal()];
                    int iIntValue8 = (num8 == null && (num8 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num8 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num8 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num8 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num8.intValue();
                    Integer num9 = numArr[LogicalEdge.START.ordinal()];
                    int iIntValue9 = (num9 == null && (num9 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num9 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num9 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num9.intValue();
                    Integer num10 = numArr[LogicalEdge.BLOCK_END.ordinal()];
                    if (num10 == null && (num10 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num10 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num10 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                        Integer num11 = numArr[LogicalEdge.ALL.ordinal()];
                        iIntValue3 = num11 != null ? num11.intValue() : -16777216;
                    } else {
                        iIntValue3 = num10.intValue();
                    }
                    nd1Var = new nd1(iIntValue7, iIntValue8, iIntValue9, iIntValue3);
                } else {
                    Integer num12 = numArr[LogicalEdge.END.ordinal()];
                    int iIntValue10 = (num12 == null && (num12 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num12 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num12 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num12.intValue();
                    Integer num13 = numArr[LogicalEdge.BLOCK_START.ordinal()];
                    int iIntValue11 = (num13 == null && (num13 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num13 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num13 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num13 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num13.intValue();
                    Integer num14 = numArr[LogicalEdge.START.ordinal()];
                    int iIntValue12 = (num14 == null && (num14 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num14 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num14 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num14.intValue();
                    Integer num15 = numArr[LogicalEdge.BLOCK_END.ordinal()];
                    if (num15 == null && (num15 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num15 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num15 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                        Integer num16 = numArr[LogicalEdge.ALL.ordinal()];
                        iIntValue2 = num16 != null ? num16.intValue() : -16777216;
                    } else {
                        iIntValue2 = num15.intValue();
                    }
                    nd1Var = new nd1(iIntValue10, iIntValue11, iIntValue12, iIntValue2);
                }
            }
        } else {
            nd1Var = this.g;
        }
        this.g = nd1Var;
        qq0 qq0Var = this.c;
        if (qq0Var == null || !qq0Var.b()) {
            RectF rectFA = a();
            int iC = m96.c(rectFA.left);
            int iC2 = m96.c(rectFA.top);
            int iC3 = m96.c(rectFA.right);
            int iC4 = m96.c(rectFA.bottom);
            if (iC > 0 || iC3 > 0 || iC2 > 0 || iC4 > 0) {
                Rect bounds = getBounds();
                bounds.getClass();
                int i5 = bounds.left;
                int i6 = bounds.top;
                nd1 nd1Var2 = this.g;
                int i7 = nd1Var2.a;
                int i8 = nd1Var2.b;
                int i9 = nd1Var2.c;
                int i10 = nd1Var2.d;
                if (Color.alpha(i7) < 255 || Color.alpha(i8) < 255 || Color.alpha(i9) < 255 || Color.alpha(i10) < 255) {
                    i2 = 0;
                } else {
                    i2 = (iC4 > 0 ? i10 : -1) & (iC > 0 ? i7 : -1) & (iC2 > 0 ? i8 : -1) & (iC3 > 0 ? i9 : -1);
                    if (iC <= 0) {
                        i7 = 0;
                    }
                    if (iC2 <= 0) {
                        i8 = 0;
                    }
                    int i11 = i7 | i8;
                    if (iC3 <= 0) {
                        i9 = 0;
                    }
                    int i12 = i11 | i9;
                    if (iC4 <= 0) {
                        i10 = 0;
                    }
                    if (i2 != (i12 | i10)) {
                        i2 = 0;
                    }
                }
                if (i2 == 0) {
                    paint2.setAntiAlias(false);
                    int iWidth = bounds.width();
                    int iHeight = bounds.height();
                    if (iC > 0) {
                        float f10 = i5;
                        float f11 = i5 + iC;
                        int i13 = i6 + iHeight;
                        i4 = i6;
                        i3 = i5;
                        b(canvas, this.g.a, f10, i6, f11, i6 + iC2, f11, i13 - iC4, f10, i13);
                    } else {
                        i3 = i5;
                        i4 = i6;
                    }
                    if (iC2 > 0) {
                        float f12 = i4;
                        float f13 = i4 + iC2;
                        int i14 = i3 + iWidth;
                        b(canvas, this.g.b, i3, f12, i3 + iC, f13, i14 - iC3, f13, i14, f12);
                    }
                    if (iC3 > 0) {
                        int i15 = i3 + iWidth;
                        float f14 = i15;
                        int i16 = i4 + iHeight;
                        float f15 = i15 - iC3;
                        b(canvas, this.g.c, f14, i4, f14, i16, f15, i16 - iC4, f15, i4 + iC2);
                    }
                    if (iC4 > 0) {
                        int i17 = i4 + iHeight;
                        float f16 = i17;
                        int i18 = i3 + iWidth;
                        float f17 = i17 - iC4;
                        b(canvas, this.g.d, i3, f16, i18, f16, i18 - iC3, f17, i3 + iC, f17);
                    }
                    paint2.setAntiAlias(true);
                    return;
                }
                if (Color.alpha(i2) != 0) {
                    int i19 = bounds.right;
                    int i20 = bounds.bottom;
                    paint2.setColor(g(i2, this.f3830i));
                    paint2.setStyle(Paint.Style.STROKE);
                    Path path3 = new Path();
                    this.n = path3;
                    if (iC > 0) {
                        path3.reset();
                        int iC5 = m96.c(rectFA.left);
                        h(iC5);
                        paint2.setStrokeWidth(iC5);
                        Path path4 = this.n;
                        if (path4 != null) {
                            path4.moveTo((iC5 / 2) + i5, i6);
                        }
                        Path path5 = this.n;
                        if (path5 != null) {
                            path5.lineTo((iC5 / 2) + i5, i20);
                        }
                        Path path6 = this.n;
                        if (path6 != null) {
                            canvas.drawPath(path6, paint2);
                        }
                    }
                    if (iC2 > 0) {
                        Path path7 = this.n;
                        if (path7 != null) {
                            path7.reset();
                        }
                        int iC6 = m96.c(rectFA.top);
                        h(iC6);
                        paint2.setStrokeWidth(iC6);
                        Path path8 = this.n;
                        if (path8 != null) {
                            path8.moveTo(i5, (iC6 / 2) + i6);
                        }
                        Path path9 = this.n;
                        if (path9 != null) {
                            path9.lineTo(i19, (iC6 / 2) + i6);
                        }
                        Path path10 = this.n;
                        if (path10 != null) {
                            canvas.drawPath(path10, paint2);
                        }
                    }
                    if (iC3 > 0) {
                        Path path11 = this.n;
                        if (path11 != null) {
                            path11.reset();
                        }
                        int iC7 = m96.c(rectFA.right);
                        h(iC7);
                        paint2.setStrokeWidth(iC7);
                        Path path12 = this.n;
                        if (path12 != null) {
                            path12.moveTo(i19 - (iC7 / 2), i6);
                        }
                        Path path13 = this.n;
                        if (path13 != null) {
                            path13.lineTo(i19 - (iC7 / 2), i20);
                        }
                        Path path14 = this.n;
                        if (path14 != null) {
                            canvas.drawPath(path14, paint2);
                        }
                    }
                    if (iC4 > 0) {
                        Path path15 = this.n;
                        if (path15 != null) {
                            path15.reset();
                        }
                        int iC8 = m96.c(rectFA.bottom);
                        h(iC8);
                        paint2.setStrokeWidth(iC8);
                        Path path16 = this.n;
                        if (path16 != null) {
                            path16.moveTo(i5, i20 - (iC8 / 2));
                        }
                        Path path17 = this.n;
                        if (path17 != null) {
                            path17.lineTo(i19, i20 - (iC8 / 2));
                        }
                        Path path18 = this.n;
                        if (path18 != null) {
                            canvas.drawPath(path18, paint2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.m) {
            this.m = false;
            Path path19 = this.r;
            if (path19 == null) {
                path19 = new Path();
            }
            this.r = path19;
            Path path20 = this.q;
            if (path20 == null) {
                path20 = new Path();
            }
            this.q = path20;
            this.o = new Path();
            RectF rectF = this.w;
            if (rectF == null) {
                rectF = new RectF();
            }
            this.w = rectF;
            RectF rectF2 = this.x;
            if (rectF2 == null) {
                rectF2 = new RectF();
            }
            this.x = rectF2;
            RectF rectF3 = this.y;
            if (rectF3 == null) {
                rectF3 = new RectF();
            }
            this.y = rectF3;
            Path path21 = this.r;
            if (path21 != null) {
                path21.reset();
                Unit unit = Unit.a;
            }
            Path path22 = this.q;
            if (path22 != null) {
                path22.reset();
                Unit unit2 = Unit.a;
            }
            RectF rectF4 = this.w;
            if (rectF4 != null) {
                rectF4.set(getBounds());
                Unit unit3 = Unit.a;
            }
            RectF rectF5 = this.x;
            if (rectF5 != null) {
                rectF5.set(getBounds());
                Unit unit4 = Unit.a;
            }
            RectF rectF6 = this.y;
            if (rectF6 != null) {
                rectF6.set(getBounds());
                Unit unit5 = Unit.a;
            }
            RectF rectFA2 = a();
            if (Color.alpha(this.g.a) == 0 && Color.alpha(this.g.b) == 0 && Color.alpha(this.g.c) == 0 && Color.alpha(this.g.d) == 0) {
                c = 2;
            } else {
                RectF rectF7 = this.w;
                if (rectF7 != null) {
                    c = 2;
                    rectF7.top += rectFA2.top;
                    Unit unit6 = Unit.a;
                } else {
                    c = 2;
                }
                if (rectF7 != null) {
                    rectF7.bottom -= rectFA2.bottom;
                    Unit unit7 = Unit.a;
                }
                if (rectF7 != null) {
                    rectF7.left += rectFA2.left;
                    Unit unit8 = Unit.a;
                }
                if (rectF7 != null) {
                    rectF7.right -= rectFA2.right;
                    Unit unit9 = Unit.a;
                }
            }
            RectF rectF8 = this.y;
            if (rectF8 != null) {
                rectF8.top = (rectFA2.top * 0.5f) + rectF8.top;
                Unit unit10 = Unit.a;
            }
            if (rectF8 != null) {
                rectF8.bottom -= rectFA2.bottom * 0.5f;
                Unit unit11 = Unit.a;
            }
            if (rectF8 != null) {
                rectF8.left = (rectFA2.left * 0.5f) + rectF8.left;
                Unit unit12 = Unit.a;
            }
            if (rectF8 != null) {
                rectF8.right -= rectFA2.right * 0.5f;
                Unit unit13 = Unit.a;
            }
            qq0 qq0Var2 = this.c;
            if (qq0Var2 != null) {
                int layoutDirection2 = getLayoutDirection();
                RectF rectF9 = this.x;
                float fS = rectF9 != null ? jr0.S(rectF9.width()) : 0.0f;
                RectF rectF10 = this.x;
                fm1VarC = qq0Var2.c(layoutDirection2, context, fS, rectF10 != null ? jr0.S(rectF10.height()) : 0.0f);
            }
            this.f3829h = fm1VarC;
            fs1 fs1VarA = fm1VarC != null ? fm1VarC.a.a() : new fs1(0.0f, 0.0f);
            float f18 = fs1VarA.b;
            float f19 = fs1VarA.a;
            fm1 fm1Var = this.f3829h;
            fs1 fs1VarA2 = fm1Var != null ? fm1Var.b.a() : new fs1(0.0f, 0.0f);
            float f20 = fs1VarA2.b;
            float f21 = fs1VarA2.a;
            f = 0.5f;
            fm1 fm1Var2 = this.f3829h;
            fs1 fs1VarA3 = fm1Var2 != null ? fm1Var2.c.a() : new fs1(0.0f, 0.0f);
            float f22 = fs1VarA3.b;
            float f23 = fs1VarA3.a;
            fm1 fm1Var3 = this.f3829h;
            fs1 fs1VarA4 = fm1Var3 != null ? fm1Var3.d.a() : new fs1(0.0f, 0.0f);
            f2 = 0.0f;
            float f24 = fs1VarA4.b;
            paint = paint2;
            float f25 = fs1VarA4.a;
            float fE = e(f19, rectFA2.left);
            float fE2 = e(f18, rectFA2.top);
            float fE3 = e(f21, rectFA2.right);
            float fE4 = e(f20, rectFA2.top);
            float fE5 = e(f25, rectFA2.right);
            float fE6 = e(f24, rectFA2.bottom);
            float fE7 = e(f23, rectFA2.left);
            float fE8 = e(f22, rectFA2.bottom);
            RectF rectF11 = this.w;
            if (rectF11 != null) {
                Path path23 = this.r;
                f3 = f21;
                f4 = f19;
                if (path23 != null) {
                    float[] fArr = new float[8];
                    fArr[0] = fE;
                    fArr[1] = fE2;
                    fArr[c] = fE3;
                    fArr[3] = fE4;
                    fArr[4] = fE5;
                    fArr[5] = fE6;
                    fArr[6] = fE7;
                    fArr[7] = fE8;
                    path23.addRoundRect(rectF11, fArr, Path.Direction.CW);
                    Unit unit14 = Unit.a;
                }
            } else {
                f3 = f21;
                f4 = f19;
            }
            RectF rectF12 = this.x;
            if (rectF12 != null && (path2 = this.q) != null) {
                float f26 = fs1VarA.a;
                float f27 = fs1VarA.b;
                float f28 = fs1VarA2.a;
                float f29 = fs1VarA2.b;
                float f30 = fs1VarA4.a;
                float f31 = fs1VarA4.b;
                float f32 = fs1VarA3.a;
                float f33 = fs1VarA3.b;
                float[] fArr2 = new float[8];
                fArr2[0] = f26;
                fArr2[1] = f27;
                fArr2[c] = f28;
                fArr2[3] = f29;
                fArr2[4] = f30;
                fArr2[5] = f31;
                fArr2[6] = f32;
                fArr2[7] = f33;
                path2.addRoundRect(rectF12, fArr2, Path.Direction.CW);
                Unit unit15 = Unit.a;
            }
            if (rq9Var != null) {
                float[] fArr3 = (float[]) rq9Var.c;
                int i21 = rq9Var.b;
                if (i21 == 0) {
                    f6 = 0.0f;
                } else {
                    int[] iArr = rq9.d;
                    int i22 = iArr[8] & i21;
                    if (i22 != 0) {
                        f6 = fArr3[8];
                    } else if (!rq9Var.a) {
                        f6 = 0.0f;
                    } else if ((i21 & iArr[6]) != 0) {
                        f6 = fArr3[6];
                    } else if (i22 != 0) {
                        f6 = fArr3[8];
                    } else {
                        f6 = 0.0f;
                    }
                }
                f5 = f6 / 2.0f;
            } else {
                f5 = 0.0f;
            }
            Path path24 = this.o;
            if (path24 != null) {
                RectF rectF13 = new RectF(getBounds());
                float f34 = f4 + f5;
                float f35 = f18 + f5;
                float f36 = f3 + f5;
                float f37 = f20 + f5;
                float f38 = f25 + f5;
                float f39 = f24 + f5;
                float f40 = f23 + f5;
                float f41 = f5 + f22;
                float[] fArr4 = new float[8];
                fArr4[0] = f34;
                fArr4[1] = f35;
                fArr4[c] = f36;
                fArr4[3] = f37;
                fArr4[4] = f38;
                fArr4[5] = f39;
                fArr4[6] = f40;
                fArr4[7] = f41;
                path24.addRoundRect(rectF13, fArr4, Path.Direction.CW);
                Unit unit16 = Unit.a;
            }
            fm1 fm1Var4 = this.f3829h;
            if (fm1Var4 == null || !fm1Var4.b()) {
                Path path25 = this.p;
                if (path25 == null) {
                    path25 = new Path();
                }
                this.p = path25;
                path25.reset();
                Unit unit17 = Unit.a;
                RectF rectF14 = this.y;
                if (rectF14 != null && (path = this.p) != null) {
                    float f42 = rectFA2.left * 0.5f;
                    float f43 = f4 - f42;
                    float f44 = rectFA2.top * 0.5f;
                    float f45 = rectFA2.right * 0.5f;
                    float f46 = rectFA2.bottom * 0.5f;
                    float f47 = f23 - f42;
                    float[] fArr5 = new float[8];
                    fArr5[0] = f43;
                    fArr5[1] = f18 - f44;
                    fArr5[c] = f3 - f45;
                    fArr5[3] = f20 - f44;
                    fArr5[4] = f25 - f45;
                    fArr5[5] = f24 - f46;
                    fArr5[6] = f47;
                    fArr5[7] = f22 - f46;
                    path.addRoundRect(rectF14, fArr5, Path.Direction.CW);
                }
            }
            RectF rectF15 = this.w;
            RectF rectF16 = this.x;
            if (rectF15 != null && rectF16 != null) {
                PointF pointF3 = this.u;
                if (pointF3 == null) {
                    pointF3 = new PointF();
                }
                this.u = pointF3;
                float f48 = rectF15.left;
                pointF3.x = f48;
                Unit unit18 = Unit.a;
                float f49 = rectF15.top;
                pointF3.y = f49;
                double d = f48;
                double d2 = f49;
                d(d, d2, (2.0f * fE) + f48, (2.0f * fE2) + f49, rectF16.left, rectF16.top, d, d2, pointF3);
                PointF pointF4 = this.s;
                if (pointF4 == null) {
                    pointF4 = new PointF();
                }
                this.s = pointF4;
                float f50 = rectF15.left;
                pointF4.x = f50;
                float f51 = rectF15.bottom;
                pointF4.y = f51;
                double d3 = f50;
                double d4 = f51;
                d(d3, f51 - (2.0f * fE8), (2.0f * fE7) + f50, d4, rectF16.left, rectF16.bottom, d3, d4, pointF4);
                PointF pointF5 = this.v;
                if (pointF5 == null) {
                    pointF5 = new PointF();
                }
                this.v = pointF5;
                float f52 = rectF15.right;
                pointF5.x = f52;
                float f53 = rectF15.top;
                pointF5.y = f53;
                double d5 = f53;
                double d6 = f52;
                d(f52 - (2.0f * fE3), d5, d6, (2.0f * fE4) + f53, rectF16.right, rectF16.top, d6, d5, pointF5);
                PointF pointF6 = this.t;
                if (pointF6 == null) {
                    pointF6 = new PointF();
                }
                this.t = pointF6;
                float f54 = rectF15.right;
                pointF6.x = f54;
                float f55 = rectF15.bottom;
                pointF6.y = f55;
                double d7 = f54;
                double d8 = f55;
                d(f54 - (2.0f * fE5), f55 - (2.0f * fE6), d7, d8, rectF16.right, rectF16.bottom, d7, d8, pointF6);
            }
        } else {
            f = 0.5f;
            f2 = 0.0f;
            paint = paint2;
        }
        canvas.save();
        Path path26 = this.q;
        if (path26 == null) {
            j2b.h("Required value was null.");
            return;
        }
        canvas.clipPath(path26);
        RectF rectFA3 = a();
        if (rectFA3.top > f2 || rectFA3.bottom > f2 || rectFA3.left > f2 || rectFA3.right > f2) {
            float f56 = rq9Var != null ? ((float[]) rq9Var.c)[8] : Float.NaN;
            float f57 = !Float.isNaN(f56) ? f56 : f2;
            LogicalEdge logicalEdge = LogicalEdge.ALL;
            logicalEdge.getClass();
            Integer[] numArr2 = this.f;
            int iIntValue13 = (numArr2 == null || (num = numArr2[logicalEdge.ordinal()]) == null) ? -16777216 : num.intValue();
            if (rectFA3.top == f57 && rectFA3.bottom == f57 && rectFA3.left == f57 && rectFA3.right == f57) {
                nd1 nd1Var3 = this.g;
                if (nd1Var3.a == iIntValue13 && nd1Var3.b == iIntValue13 && nd1Var3.c == iIntValue13 && nd1Var3.d == iIntValue13) {
                    if (f57 > f2) {
                        Paint paint3 = paint;
                        paint3.setColor(g(iIntValue13, this.f3830i));
                        paint3.setStyle(Paint.Style.STROKE);
                        paint3.setStrokeWidth(f57);
                        fm1 fm1Var5 = this.f3829h;
                        if (fm1Var5 == null || !fm1Var5.b()) {
                            Path path27 = this.p;
                            if (path27 == null) {
                                j2b.h("Required value was null.");
                                return;
                            }
                            canvas.drawPath(path27, paint3);
                        } else {
                            RectF rectF17 = this.y;
                            if (rectF17 != null) {
                                fm1 fm1Var6 = this.f3829h;
                                float f58 = (fm1Var6 != null ? fm1Var6.a.a().a : f2) - (rectFA3.left * f);
                                fm1 fm1Var7 = this.f3829h;
                                canvas.drawRoundRect(rectF17, f58, (fm1Var7 != null ? fm1Var7.a.a().b : f2) - (rectFA3.top * f), paint3);
                            }
                        }
                    }
                    canvas2 = canvas;
                }
            }
            paint.setStyle(Paint.Style.FILL);
            int i23 = Build.VERSION.SDK_INT;
            Path path28 = this.r;
            if (i23 >= 26) {
                if (path28 == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                canvas.clipOutPath(path28);
            } else {
                if (path28 == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                canvas.clipPath(path28, Region.Op.DIFFERENCE);
            }
            RectF rectF18 = this.x;
            if (rectF18 == null) {
                j2b.h("Required value was null.");
                return;
            }
            float f59 = rectF18.left;
            float f60 = rectF18.right;
            float f61 = rectF18.top;
            float f62 = rectF18.bottom;
            PointF pointF7 = this.u;
            if (pointF7 == null) {
                j2b.h("Required value was null.");
                return;
            }
            PointF pointF8 = this.v;
            if (pointF8 == null) {
                j2b.h("Required value was null.");
                return;
            }
            PointF pointF9 = this.s;
            if (pointF9 == null) {
                j2b.h("Required value was null.");
                return;
            }
            PointF pointF10 = this.t;
            if (pointF10 == null) {
                j2b.h("Required value was null.");
                return;
            }
            float f63 = rectFA3.left;
            float f64 = this.j;
            if (f63 > f2) {
                float f65 = f62 + f64;
                pointF = pointF8;
                pointF2 = pointF10;
                f7 = f64;
                b(canvas, this.g.a, f59, f61 - f64, pointF7.x, pointF7.y - f64, pointF9.x, pointF9.y + f64, f59, f65);
            } else {
                f7 = f64;
                pointF = pointF8;
                pointF2 = pointF10;
            }
            if (rectFA3.top > f2) {
                b(canvas, this.g.b, f59 - f7, f61, pointF7.x - f7, pointF7.y, pointF.x + f7, pointF.y, f60 + f7, f61);
            }
            if (rectFA3.right > f2) {
                f8 = f60;
                b(canvas, this.g.c, f8, f61 - f7, pointF.x, pointF.y - f7, pointF2.x, pointF2.y + f7, f60, f62 + f7);
            } else {
                f8 = f60;
            }
            if (rectFA3.bottom > f2) {
                canvas2 = canvas;
                b(canvas2, this.g.d, f59 - f7, f62, pointF9.x - f7, pointF9.y, pointF2.x + f7, pointF2.y, f8 + f7, f62);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int iAlpha = Color.alpha(g(this.g.a, this.f3830i));
        int[] iArr = {Color.alpha(g(this.g.b, this.f3830i)), Color.alpha(g(this.g.c, this.f3830i)), Color.alpha(g(this.g.d, this.f3830i))};
        for (int i2 = 0; i2 < 3; i2++) {
            iAlpha = Math.max(iAlpha, iArr[i2]);
        }
        if (iAlpha == 0) {
            return -2;
        }
        int iAlpha2 = Color.alpha(g(this.g.a, this.f3830i));
        int[] iArr2 = {Color.alpha(g(this.g.b, this.f3830i)), Color.alpha(g(this.g.c, this.f3830i)), Color.alpha(g(this.g.d, this.f3830i))};
        for (int i3 = 0; i3 < 3; i3++) {
            iAlpha2 = Math.min(iAlpha2, iArr2[i3]);
        }
        return iAlpha2 == 255 ? -1 : -3;
    }

    public final void h(int i2) {
        BorderStyle borderStyleC = c();
        if (borderStyleC != null) {
            this.l.setPathEffect(c() != null ? f(borderStyleC, i2) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.m = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f3830i = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
