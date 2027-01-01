package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jm5 {
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final j72 b = j72.v("t", "s", "e", "o", "i", "h", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO, "ti");
    public static final j72 c = j72.v("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        Interpolator interpolatorB;
        pointF.x = fl6.b(pointF.x, -1.0f, 1.0f);
        pointF.y = fl6.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = fl6.b(pointF2.x, -1.0f, 1.0f);
        float fB = fl6.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        Matrix matrix = tya.a;
        AsyncUpdates asyncUpdates = um5.a;
        try {
            interpolatorB = zl7.b(pointF.x, pointF.y, pointF2.x, fB);
        } catch (IllegalArgumentException e) {
            interpolatorB = "The Path cannot loop back on itself.".equals(e.getMessage()) ? zl7.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        AsyncUpdates asyncUpdates2 = um5.a;
        return interpolatorB;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    public static hm5 b(a aVar, v16 v16Var, float f, nza nzaVar, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        hm5 hm5Var;
        j72 j72Var;
        LinearInterpolator linearInterpolator;
        j72 j72Var2;
        PointF pointF;
        float f2;
        j72 j72Var3 = b;
        LinearInterpolator linearInterpolator2 = a;
        if (!z || !z2) {
            j72 j72Var4 = j72Var3;
            if (!z) {
                return new hm5(nzaVar.k(aVar, f));
            }
            aVar.h();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z3 = false;
            Object objK = null;
            float fS = 0.0f;
            Object objK2 = null;
            while (aVar.p()) {
                j72Var4 = j72Var4;
                switch (aVar.g0(j72Var4)) {
                    case 0:
                        fS = (float) aVar.s();
                        continue;
                    case 1:
                        objK = nzaVar.k(aVar, f);
                        break;
                    case 2:
                        objK2 = nzaVar.k(aVar, f);
                        break;
                    case 3:
                        pointFB4 = uk5.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = uk5.b(aVar, 1.0f);
                        break;
                    case 5:
                        z3 = aVar.U() == 1;
                        break;
                    case 6:
                        pointFB2 = uk5.b(aVar, f);
                        break;
                    case 7:
                        pointFB3 = uk5.b(aVar, f);
                        break;
                    default:
                        aVar.m0();
                        break;
                }
            }
            aVar.m();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objK2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objK2;
                }
                hm5 hm5Var2 = new hm5(v16Var, objK, obj, interpolatorA, fS, (Float) null);
                hm5Var2.o = pointFB2;
                hm5Var2.p = pointFB3;
                return hm5Var2;
            }
            obj = objK;
            interpolatorA = linearInterpolator2;
            hm5 hm5Var3 = new hm5(v16Var, objK, obj, interpolatorA, fS, (Float) null);
            hm5Var3.o = pointFB2;
            hm5Var3.p = pointFB3;
            return hm5Var3;
        }
        aVar.h();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objK3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fS2 = 0.0f;
        Object objK4 = null;
        while (aVar.p()) {
            int iG0 = aVar.g0(j72Var3);
            j72 j72Var5 = c;
            switch (iG0) {
                case 0:
                    j72Var = j72Var3;
                    linearInterpolator = linearInterpolator2;
                    fS2 = (float) aVar.s();
                    break;
                case 1:
                    objK3 = nzaVar.k(aVar, f);
                    continue;
                case 2:
                    objK4 = nzaVar.k(aVar, f);
                    continue;
                case 3:
                    j72 j72Var6 = j72Var3;
                    PointF pointF6 = pointFB5;
                    LinearInterpolator linearInterpolator3 = linearInterpolator2;
                    boolean z5 = z4;
                    Object obj3 = objK3;
                    if (aVar.Z() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.h();
                        float fS3 = 0.0f;
                        float fS4 = 0.0f;
                        float fS5 = 0.0f;
                        float fS6 = 0.0f;
                        while (aVar.p()) {
                            int iG1 = aVar.g0(j72Var5);
                            if (iG1 == 0) {
                                JsonReader$Token jsonReader$TokenZ = aVar.Z();
                                JsonReader$Token jsonReader$Token = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenZ == jsonReader$Token) {
                                    fS5 = (float) aVar.s();
                                    fS3 = fS5;
                                } else {
                                    aVar.d();
                                    fS3 = (float) aVar.s();
                                    fS5 = aVar.Z() == jsonReader$Token ? (float) aVar.s() : fS3;
                                    aVar.k();
                                }
                            } else if (iG1 != 1) {
                                aVar.m0();
                            } else {
                                JsonReader$Token jsonReader$TokenZ2 = aVar.Z();
                                JsonReader$Token jsonReader$Token2 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenZ2 == jsonReader$Token2) {
                                    fS6 = (float) aVar.s();
                                    fS4 = fS6;
                                } else {
                                    aVar.d();
                                    fS4 = (float) aVar.s();
                                    fS6 = aVar.Z() == jsonReader$Token2 ? (float) aVar.s() : fS4;
                                    aVar.k();
                                }
                            }
                        }
                        pointF3 = new PointF(fS3, fS4);
                        pointF4 = new PointF(fS5, fS6);
                        aVar.m();
                    } else {
                        pointFB7 = uk5.b(aVar, f);
                    }
                    z4 = z5;
                    objK3 = obj3;
                    linearInterpolator2 = linearInterpolator3;
                    j72Var3 = j72Var6;
                    pointFB5 = pointF6;
                    continue;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    boolean z6 = z4;
                    if (aVar.Z() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.h();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float fS7 = 0.0f;
                        float fS8 = 0.0f;
                        while (aVar.p()) {
                            objK3 = objK3;
                            int iG2 = aVar.g0(j72Var5);
                            if (iG2 != 0) {
                                j72Var2 = j72Var3;
                                if (iG2 != 1) {
                                    aVar.m0();
                                    objK3 = objK3;
                                    j72Var3 = j72Var2;
                                } else {
                                    JsonReader$Token jsonReader$TokenZ3 = aVar.Z();
                                    JsonReader$Token jsonReader$Token3 = JsonReader$Token.NUMBER;
                                    if (jsonReader$TokenZ3 == jsonReader$Token3) {
                                        pointF = pointFB5;
                                        fS8 = (float) aVar.s();
                                        pointFB6 = pointFB6;
                                        f4 = fS8;
                                    } else {
                                        pointF = pointFB5;
                                        PointF pointF7 = pointFB6;
                                        aVar.d();
                                        float fS9 = (float) aVar.s();
                                        if (aVar.Z() == jsonReader$Token3) {
                                            f4 = fS9;
                                            fS8 = (float) aVar.s();
                                        } else {
                                            f4 = fS9;
                                            fS8 = f4;
                                        }
                                        aVar.k();
                                        pointFB6 = pointF7;
                                    }
                                }
                            } else {
                                j72Var2 = j72Var3;
                                pointF = pointFB5;
                                PointF pointF8 = pointFB6;
                                JsonReader$Token jsonReader$TokenZ4 = aVar.Z();
                                JsonReader$Token jsonReader$Token4 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenZ4 == jsonReader$Token4) {
                                    fS7 = (float) aVar.s();
                                    pointFB6 = pointF8;
                                    f3 = fS7;
                                } else {
                                    aVar.d();
                                    pointFB6 = pointF8;
                                    float fS10 = (float) aVar.s();
                                    if (aVar.Z() == jsonReader$Token4) {
                                        f2 = fS10;
                                        fS7 = (float) aVar.s();
                                    } else {
                                        f2 = fS10;
                                        fS7 = f2;
                                    }
                                    aVar.k();
                                    f3 = f2;
                                }
                            }
                            j72Var3 = j72Var2;
                            pointFB5 = pointF;
                        }
                        j72Var = j72Var3;
                        PointF pointF9 = new PointF(f3, f4);
                        pointF2 = new PointF(fS7, fS8);
                        aVar.m();
                        z4 = z6;
                        pointF5 = pointF9;
                    } else {
                        pointFB8 = uk5.b(aVar, f);
                        z4 = z6;
                        linearInterpolator2 = linearInterpolator;
                    }
                    break;
                case 5:
                    if (aVar.U() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFB5 = uk5.b(aVar, f);
                    continue;
                case 7:
                    pointFB6 = uk5.b(aVar, f);
                    continue;
                default:
                    aVar.m0();
                    continue;
            }
            linearInterpolator2 = linearInterpolator;
            j72Var3 = j72Var;
        }
        PointF pointF10 = pointFB5;
        Interpolator interpolatorA4 = linearInterpolator2;
        boolean z7 = z4;
        Object obj4 = objK3;
        aVar.m();
        if (z7) {
            obj2 = obj4;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF4 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF4, pointF2);
                    obj2 = objK4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    hm5Var = new hm5(v16Var, obj4, obj2, interpolatorA4, fS2, (Float) null);
                } else {
                    hm5Var = new hm5(v16Var, obj4, obj2, interpolatorA2, interpolatorA3, fS2);
                }
                hm5Var.o = pointF10;
                hm5Var.p = pointFB6;
                return hm5Var;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objK4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            hm5Var = new hm5(v16Var, obj4, obj2, interpolatorA4, fS2, (Float) null);
        } else {
            hm5Var = new hm5(v16Var, obj4, obj2, interpolatorA4, fS2, (Float) null);
        }
        hm5Var.o = pointF10;
        hm5Var.p = pointFB6;
        return hm5Var;
    }
}
