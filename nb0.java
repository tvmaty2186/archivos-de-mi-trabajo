package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.style.BackgroundRepeatKeyword;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nb0 extends Drawable {
    public final Context a;
    public qq0 b;
    public gz6 c;
    public boolean d;
    public Path e;
    public RectF f;
    public RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f3713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f3714i;
    public List j;
    public List k;
    public final Paint l;

    public nb0(Context context, qq0 qq0Var, gz6 gz6Var) {
        context.getClass();
        this.a = context;
        this.b = qq0Var;
        this.c = gz6Var;
        this.d = true;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.l = paint;
    }

    public static float a(vq5 vq5Var, float f) {
        return vq5Var.b == LengthPercentageType.PERCENT ? vq5Var.a(f) : jr0.U(vq5Var.a(f));
    }

    /* JADX WARN: Code duplicated, block: B:199:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:205:0x0406  */
    /* JADX WARN: Code duplicated, block: B:212:0x0435  */
    /* JADX WARN: Code duplicated, block: B:213:0x0437  */
    /* JADX WARN: Code duplicated, block: B:217:0x0447  */
    /* JADX WARN: Code duplicated, block: B:218:0x046e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0478  */
    /* JADX WARN: Code duplicated, block: B:224:0x047c A[LOOP:2: B:223:0x047a->B:224:0x047c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2;
        RectF rectF;
        int size;
        float f;
        RectF rectF2;
        List list;
        float fA;
        float fA2;
        Pair pair;
        BackgroundRepeatKeyword backgroundRepeatKeyword;
        float f2;
        int iCeil;
        float f3;
        BackgroundRepeatKeyword backgroundRepeatKeyword2;
        float fRint;
        int i3;
        float f4;
        int i4;
        float f5;
        float f6;
        int i5;
        float f7;
        int i6;
        float fRint2;
        Canvas canvas2 = canvas;
        canvas2.getClass();
        List list2 = this.f3713h;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        float f8 = 0.0f;
        if (this.d) {
            this.d = false;
            gz6 gz6Var = this.c;
            Context context = this.a;
            RectF rectFQ = gz6Var != null ? gz6Var.Q(getLayoutDirection(), context) : null;
            RectF rectF3 = new RectF(rectFQ != null ? jr0.U(rectFQ.left) : 0.0f, rectFQ != null ? jr0.U(rectFQ.top) : 0.0f, rectFQ != null ? jr0.U(rectFQ.right) : 0.0f, rectFQ != null ? jr0.U(rectFQ.bottom) : 0.0f);
            this.f = new RectF(getBounds().left + rectF3.left, getBounds().top + rectF3.top, getBounds().right - rectF3.right, getBounds().bottom - rectF3.bottom);
            this.g = new RectF(getBounds());
            qq0 qq0Var = this.b;
            fm1 fm1VarC = qq0Var != null ? qq0Var.c(getLayoutDirection(), context, jr0.S(getBounds().width()), jr0.S(getBounds().height())) : null;
            qq0 qq0Var2 = this.b;
            if (qq0Var2 == null || !qq0Var2.b()) {
                i2 = 1;
                RectF rectF4 = this.g;
                if (rectF4 != null) {
                    Path path = new Path();
                    this.e = path;
                    path.addRect(rectF4, Path.Direction.CW);
                }
            } else {
                RectF rectF5 = this.g;
                if (rectF5 == null) {
                    i2 = 1;
                } else {
                    Path path2 = new Path();
                    this.e = path2;
                    i2 = 1;
                    path2.addRoundRect(rectF5, new float[]{fm1VarC != null ? jr0.U(fm1VarC.a.a) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.a.b) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.b.a) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.b.b) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.d.a) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.d.b) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.c.a) : 0.0f, fm1VarC != null ? jr0.U(fm1VarC.c.b) : 0.0f}, Path.Direction.CW);
                }
            }
        } else {
            i2 = 1;
        }
        RectF rectF6 = this.g;
        if (rectF6 == null || (rectF = this.f) == null || tv.o(rectF.width(), 0.0f) || rectF.width() < 0.0f || tv.o(rectF.height(), 0.0f) || rectF.height() < 0.0f || tv.o(rectF6.width(), 0.0f) || rectF6.width() < 0.0f || tv.o(rectF6.height(), 0.0f) || rectF6.height() < 0.0f) {
            return;
        }
        canvas2.save();
        Path path3 = this.e;
        if (path3 != null) {
            canvas2.clipPath(path3);
        }
        List list3 = this.f3713h;
        if (list3 != null && (size = list3.size() - 1) >= 0) {
            while (true) {
                int i7 = size - 1;
                ob0 ob0Var = (ob0) list3.get(size);
                List list4 = this.f3714i;
                sb0 sb0Var = list4 != null ? (sb0) CollectionsKt.R(size % list4.size(), list4) : null;
                List list5 = this.k;
                qb0 qb0Var = list5 != null ? (qb0) CollectionsKt.R(size % list5.size(), list5) : null;
                List list6 = this.j;
                pb0 pb0Var = list6 != null ? (pb0) CollectionsKt.R(size % list6.size(), list6) : null;
                float fWidth = rectF.width();
                float fHeight = rectF.height();
                float fWidth2 = rectF.width();
                float fHeight2 = rectF.height();
                if (sb0Var != null) {
                    j8c j8cVar = sb0Var.a;
                    vq5 vq5Var = (vq5) j8cVar.a;
                    vq5 vq5Var2 = (vq5) j8cVar.b;
                    if (vq5Var != null && vq5Var2 != null) {
                        fWidth2 = a(vq5Var, fWidth);
                        fHeight2 = a(vq5Var2, fHeight);
                    }
                }
                BackgroundRepeatKeyword backgroundRepeatKeyword3 = qb0Var != null ? qb0Var.a : null;
                BackgroundRepeatKeyword backgroundRepeatKeyword4 = BackgroundRepeatKeyword.Round;
                if (backgroundRepeatKeyword3 != backgroundRepeatKeyword4 || fWidth2 <= f8 || tv.o(fWidth % fWidth2, f8)) {
                    f = f8;
                } else {
                    f = f8;
                    float fRint3 = (float) Math.rint(fWidth / fWidth2);
                    if (fRint3 > f) {
                        fWidth2 = fWidth / fRint3;
                    }
                }
                if ((qb0Var != null ? qb0Var.b : null) == backgroundRepeatKeyword4 && fHeight2 > f) {
                    float f9 = f;
                    if (!tv.o(fHeight % fHeight2, f9)) {
                        float fRint4 = (float) Math.rint(fHeight / fHeight2);
                        if (fRint4 > f9) {
                            fHeight2 = fHeight / fRint4;
                        }
                    }
                }
                Pair pair2 = new Pair(Float.valueOf(fWidth2), Float.valueOf(fHeight2));
                float fFloatValue = ((Number) pair2.component1()).floatValue();
                float fFloatValue2 = ((Number) pair2.component2()).floatValue();
                float f10 = 0.0f;
                if (fFloatValue <= 0.0f || fFloatValue2 <= 0.0f) {
                    rectF2 = rectF;
                    list = list3;
                } else {
                    Shader shaderI = ob0Var.a.i(fFloatValue, fFloatValue2);
                    Paint paint = this.l;
                    paint.setShader(shaderI);
                    Float fValueOf = Float.valueOf(0.0f);
                    RectF rectF7 = this.f;
                    if (rectF7 == null) {
                        pair = new Pair(fValueOf, fValueOf);
                    } else {
                        float fWidth3 = rectF7.width() - fFloatValue;
                        float fHeight3 = rectF7.height() - fFloatValue2;
                        if ((pb0Var != null ? pb0Var.b : null) != null) {
                            fA = a(pb0Var.b, fWidth3);
                        } else {
                            fA = (pb0Var != null ? pb0Var.c : null) != null ? fWidth3 - a(pb0Var.c, fWidth3) : 0.0f;
                        }
                        float f11 = fA + rectF7.left;
                        if ((pb0Var != null ? pb0Var.a : null) != null) {
                            fA2 = a(pb0Var.a, fHeight3);
                        } else {
                            fA2 = (pb0Var != null ? pb0Var.d : null) != null ? fHeight3 - a(pb0Var.d, fHeight3) : 0.0f;
                        }
                        pair = new Pair(Float.valueOf(f11), Float.valueOf(fA2 + rectF7.top));
                    }
                    float fFloatValue3 = ((Number) pair.component1()).floatValue();
                    float fFloatValue4 = ((Number) pair.component2()).floatValue();
                    if (qb0Var == null || (backgroundRepeatKeyword = qb0Var.a) == null) {
                        backgroundRepeatKeyword = BackgroundRepeatKeyword.Repeat;
                    }
                    BackgroundRepeatKeyword backgroundRepeatKeyword5 = BackgroundRepeatKeyword.Space;
                    if (backgroundRepeatKeyword == backgroundRepeatKeyword5) {
                        float fWidth4 = rectF6.width() - (fFloatValue * 2.0f);
                        rectF2 = rectF;
                        list = list3;
                        float fRint5 = (float) Math.rint(fFloatValue);
                        if (fRint5 > 0.0f && (fWidth4 > 0.0f || tv.o(fWidth4, 0.0f))) {
                            int iFloor = (int) Math.floor(((float) Math.rint(fWidth4)) / fRint5);
                            iCeil = iFloor + 2;
                            f3 = (fWidth4 - (iFloor * fFloatValue)) / (iFloor + 1);
                            fFloatValue3 = rectF6.left;
                            f2 = fFloatValue;
                        }
                        if (qb0Var != null || (backgroundRepeatKeyword2 = qb0Var.b) == null) {
                            backgroundRepeatKeyword2 = BackgroundRepeatKeyword.Repeat;
                        }
                        if (backgroundRepeatKeyword2 == backgroundRepeatKeyword5) {
                            float fHeight4 = rectF6.height() - (2.0f * fFloatValue2);
                            fRint2 = (float) Math.rint(fFloatValue2);
                            if (fRint2 <= 0.0f && (fHeight4 > 0.0f || tv.o(fHeight4, 0.0f))) {
                                int iFloor2 = (int) Math.floor(((float) Math.rint(fHeight4)) / fRint2);
                                f5 = (fHeight4 - (iFloor2 * fFloatValue2)) / (iFloor2 + 1);
                                f4 = rectF6.top;
                                i4 = iFloor2 + 2;
                            }
                            f10 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < iCeil) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f12 = f2;
                                    Paint paint2 = paint;
                                    float f13 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f12, f13, paint2);
                                    canvas.restore();
                                    i6++;
                                    f2 = f12;
                                    i5 = i5;
                                    f7 = f13 + f5 + f7;
                                    paint = paint2;
                                    canvas2 = canvas;
                                    fFloatValue2 = f13;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        } else {
                            if (backgroundRepeatKeyword2 != backgroundRepeatKeyword4 || backgroundRepeatKeyword2 == BackgroundRepeatKeyword.Repeat) {
                                fRint = (float) Math.rint(fFloatValue2);
                                f10 = 0.0f;
                                if (fRint > 0.0f) {
                                    int iCeil2 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                                    int iCeil3 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil2;
                                    fFloatValue4 -= iCeil2 * fFloatValue2;
                                    i3 = iCeil3;
                                } else {
                                    i3 = i2;
                                }
                                f4 = fFloatValue4;
                                i4 = i3;
                                f5 = 0.0f;
                            }
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < iCeil) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f14 = f2;
                                    Paint paint3 = paint;
                                    float f15 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f14, f15, paint3);
                                    canvas.restore();
                                    i6++;
                                    f2 = f14;
                                    i5 = i5;
                                    f7 = f15 + f5 + f7;
                                    paint = paint3;
                                    canvas2 = canvas;
                                    fFloatValue2 = f15;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        }
                        f4 = fFloatValue4;
                        i4 = i2;
                        f5 = 0.0f;
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < iCeil) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f16 = f2;
                                Paint paint4 = paint;
                                float f17 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f16, f17, paint4);
                                canvas.restore();
                                i6++;
                                f2 = f16;
                                i5 = i5;
                                f7 = f17 + f5 + f7;
                                paint = paint4;
                                canvas2 = canvas;
                                fFloatValue2 = f17;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    } else {
                        rectF2 = rectF;
                        list = list3;
                        if (backgroundRepeatKeyword == backgroundRepeatKeyword4 || backgroundRepeatKeyword == BackgroundRepeatKeyword.Repeat) {
                            float fRint6 = (float) Math.rint(fFloatValue);
                            if (fRint6 > 0.0f) {
                                int iCeil4 = (int) Math.ceil(((float) Math.rint(fFloatValue3)) / fRint6);
                                f2 = fFloatValue;
                                float f18 = fFloatValue3 - (iCeil4 * f2);
                                iCeil = ((int) Math.ceil(((float) Math.rint(rectF6.width() - fFloatValue3)) / fRint6)) + iCeil4;
                                fFloatValue3 = f18;
                            }
                        }
                        f3 = 0.0f;
                        if (qb0Var != null) {
                            backgroundRepeatKeyword2 = BackgroundRepeatKeyword.Repeat;
                        } else {
                            backgroundRepeatKeyword2 = BackgroundRepeatKeyword.Repeat;
                        }
                        if (backgroundRepeatKeyword2 == backgroundRepeatKeyword5) {
                            float fHeight5 = rectF6.height() - (2.0f * fFloatValue2);
                            fRint2 = (float) Math.rint(fFloatValue2);
                            if (fRint2 <= 0.0f) {
                            }
                            f10 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < iCeil) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f19 = f2;
                                    Paint paint5 = paint;
                                    float f110 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f19, f110, paint5);
                                    canvas.restore();
                                    i6++;
                                    f2 = f19;
                                    i5 = i5;
                                    f7 = f110 + f5 + f7;
                                    paint = paint5;
                                    canvas2 = canvas;
                                    fFloatValue2 = f110;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        } else {
                            if (backgroundRepeatKeyword2 != backgroundRepeatKeyword4) {
                            }
                            fRint = (float) Math.rint(fFloatValue2);
                            f10 = 0.0f;
                            if (fRint > 0.0f) {
                                int iCeil5 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                                int iCeil6 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil5;
                                fFloatValue4 -= iCeil5 * fFloatValue2;
                                i3 = iCeil6;
                            } else {
                                i3 = i2;
                            }
                            f4 = fFloatValue4;
                            i4 = i3;
                            f5 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < iCeil) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f111 = f2;
                                    Paint paint6 = paint;
                                    float f112 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f111, f112, paint6);
                                    canvas.restore();
                                    i6++;
                                    f2 = f111;
                                    i5 = i5;
                                    f7 = f112 + f5 + f7;
                                    paint = paint6;
                                    canvas2 = canvas;
                                    fFloatValue2 = f112;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        }
                        f4 = fFloatValue4;
                        i4 = i2;
                        f5 = 0.0f;
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < iCeil) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f113 = f2;
                                Paint paint7 = paint;
                                float f114 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f113, f114, paint7);
                                canvas.restore();
                                i6++;
                                f2 = f113;
                                i5 = i5;
                                f7 = f114 + f5 + f7;
                                paint = paint7;
                                canvas2 = canvas;
                                fFloatValue2 = f114;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    }
                    f2 = fFloatValue;
                    iCeil = i2;
                    f3 = 0.0f;
                    if (qb0Var != null) {
                        backgroundRepeatKeyword2 = BackgroundRepeatKeyword.Repeat;
                    } else {
                        backgroundRepeatKeyword2 = BackgroundRepeatKeyword.Repeat;
                    }
                    if (backgroundRepeatKeyword2 == backgroundRepeatKeyword5) {
                        float fHeight6 = rectF6.height() - (2.0f * fFloatValue2);
                        fRint2 = (float) Math.rint(fFloatValue2);
                        if (fRint2 <= 0.0f) {
                        }
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < iCeil) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f115 = f2;
                                Paint paint8 = paint;
                                float f116 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f115, f116, paint8);
                                canvas.restore();
                                i6++;
                                f2 = f115;
                                i5 = i5;
                                f7 = f116 + f5 + f7;
                                paint = paint8;
                                canvas2 = canvas;
                                fFloatValue2 = f116;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    } else {
                        if (backgroundRepeatKeyword2 != backgroundRepeatKeyword4) {
                        }
                        fRint = (float) Math.rint(fFloatValue2);
                        f10 = 0.0f;
                        if (fRint > 0.0f) {
                            int iCeil7 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                            int iCeil8 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil7;
                            fFloatValue4 -= iCeil7 * fFloatValue2;
                            i3 = iCeil8;
                        } else {
                            i3 = i2;
                        }
                        f4 = fFloatValue4;
                        i4 = i3;
                        f5 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < iCeil) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f117 = f2;
                                Paint paint9 = paint;
                                float f118 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f117, f118, paint9);
                                canvas.restore();
                                i6++;
                                f2 = f117;
                                i5 = i5;
                                f7 = f118 + f5 + f7;
                                paint = paint9;
                                canvas2 = canvas;
                                fFloatValue2 = f118;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    }
                    f4 = fFloatValue4;
                    i4 = i2;
                    f5 = 0.0f;
                    f10 = 0.0f;
                    f6 = fFloatValue3;
                    i5 = 0;
                    while (i5 < iCeil) {
                        f7 = f4;
                        i6 = 0;
                        while (i6 < i4) {
                            canvas2.save();
                            canvas2.translate(f6, f7);
                            float f119 = f2;
                            Paint paint10 = paint;
                            float f1110 = fFloatValue2;
                            canvas2.drawRect(0.0f, 0.0f, f119, f1110, paint10);
                            canvas.restore();
                            i6++;
                            f2 = f119;
                            i5 = i5;
                            f7 = f1110 + f5 + f7;
                            paint = paint10;
                            canvas2 = canvas;
                            fFloatValue2 = f1110;
                        }
                        f6 += f2 + f3;
                        i5++;
                        canvas2 = canvas;
                        paint = paint;
                        fFloatValue2 = fFloatValue2;
                    }
                }
                if (i7 < 0) {
                    break;
                }
                canvas2 = canvas;
                size = i7;
                rectF = rectF2;
                f8 = f10;
                list3 = list;
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.l.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.d = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.d = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.l.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
