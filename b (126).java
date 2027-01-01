package androidx.compose.ui.graphics.colorspace;

import defpackage.c94;
import defpackage.d94;
import defpackage.ho3;
import defpackage.iia;
import defpackage.jg8;
import defpackage.l2c;
import defpackage.mq5;
import defpackage.wq8;
import defpackage.xd1;
import defpackage.xrb;
import defpackage.zg0;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends xd1 {
    public static final Function1 p = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$Companion$DoubleIdentity$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).doubleValue());
        }

        @NotNull
        public final Double invoke(double d) {
            return Double.valueOf(d);
        }
    };
    public final xrb d;
    public final float e;
    public final float f;
    public final iia g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f134i;
    public final float[] j;
    public final Function1 k;
    public final Function1 l;
    public final Function1 m;
    public final Function1 n;
    public final boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:42:0x0208  */
    /* JADX WARN: Code duplicated, block: B:45:0x020d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0211  */
    /* JADX WARN: Code duplicated, block: B:53:0x022f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0238  */
    /* JADX WARN: Code duplicated, block: B:63:0x024c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0255  */
    /* JADX WARN: Code duplicated, block: B:70:0x0265  */
    /* JADX WARN: Code duplicated, block: B:79:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0268 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, float[] fArr, xrb xrbVar, float[] fArr2, Function1 function1, Function1 function2, float f, float f2, iia iiaVar, int i2) {
        int i3;
        float f3;
        float f4;
        boolean z;
        float[] fArr3;
        b bVar;
        double d;
        int i4;
        super(str, 12884901888L, i2);
        fArr.getClass();
        function1.getClass();
        function2.getClass();
        this.d = xrbVar;
        this.e = f;
        this.f = f2;
        this.g = iiaVar;
        this.k = function1;
        this.l = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d2) {
                double dDoubleValue = ((Number) this.this$0.k.invoke(Double.valueOf(d2))).doubleValue();
                b bVar2 = this.this$0;
                return Double.valueOf(jg8.b(dDoubleValue, bVar2.e, bVar2.f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        };
        this.m = function2;
        this.n = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d2) {
                b bVar2 = this.this$0;
                return (Double) bVar2.m.invoke(Double.valueOf(jg8.b(d2, bVar2.e, bVar2.f)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            zg0.p("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            l2c.j("Invalid range: min=", f, ", max=", f2, "; min must be strictly < max");
            throw null;
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr4[0] = f5 / f7;
            fArr4[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr4[2] = f8 / f10;
            fArr4[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr4[4] = f11 / f13;
            fArr4[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.f133h = fArr4;
        if (fArr2 == null) {
            float f14 = fArr4[0];
            float f15 = fArr4[1];
            float f16 = fArr4[2];
            float f17 = fArr4[3];
            float f18 = fArr4[4];
            float f19 = fArr4[5];
            f3 = 1.0f;
            float f20 = xrbVar.a;
            i3 = 0;
            float f21 = xrbVar.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = (f16 / f17) - f27;
            float f29 = (f20 / f21) - f27;
            float f30 = (f24 / f17) - f23;
            float f31 = (f18 / f19) - f27;
            float f32 = (((f26 - f23) * f28) - (f29 * f30)) / ((((f25 / f19) - f23) * f28) - (f30 * f31));
            float f33 = (f29 - (f31 * f32)) / f28;
            float f34 = (1.0f - f33) - f32;
            float f35 = f34 / f15;
            float f36 = f33 / f17;
            float f37 = f32 / f19;
            this.f134i = new float[]{f14 * f35, f34, (f22 - f15) * f35, f16 * f36, f33, (f24 - f17) * f36, f18 * f37, f32, (f25 - f19) * f37};
        } else {
            i3 = 0;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                ho3.f(fArr2.length, "Transform must have 9 entries! Has ");
                throw null;
            }
            this.f134i = fArr2;
        }
        this.j = mq5.L(this.f134i);
        float f38 = d94.f(fArr4);
        float[] fArr5 = a.a;
        if (f38 / d94.f(a.b) > 0.9f) {
            float[] fArr6 = a.a;
            float f39 = fArr4[i3];
            float f40 = fArr6[i3];
            float f41 = fArr4[1];
            float f42 = fArr6[1];
            float f43 = fArr4[2] - fArr6[2];
            float f44 = fArr4[3] - fArr6[3];
            float f45 = fArr4[4];
            float f46 = fArr6[4];
            float f47 = fArr4[5];
            float f48 = fArr6[5];
            f4 = 0.0f;
            float[] fArr7 = new float[6];
            fArr7[i3] = f39 - f40;
            fArr7[1] = f41 - f42;
            fArr7[2] = f43;
            fArr7[3] = f44;
            fArr7[4] = f45 - f46;
            fArr7[5] = f47 - f48;
            if (d94.m(fArr7[i3], fArr7[1], f40 - f46, f42 - f48) < 0.0f || d94.m(fArr6[i3] - fArr6[2], fArr6[1] - fArr6[3], fArr7[i3], fArr7[1]) < 0.0f || d94.m(fArr7[2], fArr7[3], fArr6[2] - fArr6[i3], fArr6[3] - fArr6[1]) < 0.0f || d94.m(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < 0.0f || d94.m(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < 0.0f || d94.m(fArr6[4] - fArr6[i3], fArr6[5] - fArr6[1], fArr7[4], fArr7[5]) < 0.0f) {
            }
            if (i2 != 0) {
                fArr3 = a.a;
                if (fArr4 == fArr3) {
                    i4 = i3;
                    while (true) {
                        if (i4 < 6) {
                            if (Float.compare(fArr4[i4], fArr3[i4]) != 0 || Math.abs(fArr4[i4] - fArr3[i4]) <= 0.001f) {
                                i4++;
                            }
                        } else if (mq5.p(xrbVar, c94.g)) {
                            float[] fArr8 = a.a;
                            bVar = a.c;
                            d = 0.0d;
                            while (true) {
                                if (d <= 1.0d) {
                                    z = 1;
                                } else if (d94.h(d, function1, bVar.k)) {
                                    d += 0.00392156862745098d;
                                }
                            }
                        }
                    }
                } else if (mq5.p(xrbVar, c94.g) && f == f4 && f2 == f3) {
                    float[] fArr9 = a.a;
                    bVar = a.c;
                    d = 0.0d;
                    while (true) {
                        if (d <= 1.0d) {
                            z = 1;
                        } else if (d94.h(d, function1, bVar.k) && d94.h(d, function2, bVar.m)) {
                            d += 0.00392156862745098d;
                        }
                    }
                }
                z = i3;
            } else {
                z = 1;
            }
            this.o = z;
        }
        f4 = 0.0f;
        int i5 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i2 != 0) {
            fArr3 = a.a;
            if (fArr4 == fArr3) {
                i4 = i3;
                while (true) {
                    if (i4 < 6) {
                        if (Float.compare(fArr4[i4], fArr3[i4]) != 0) {
                        }
                        i4++;
                    } else if (mq5.p(xrbVar, c94.g)) {
                        float[] fArr10 = a.a;
                        bVar = a.c;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = 1;
                            } else if (d94.h(d, function1, bVar.k)) {
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                }
            } else if (mq5.p(xrbVar, c94.g)) {
                float[] fArr11 = a.a;
                bVar = a.c;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z = 1;
                    } else if (d94.h(d, function1, bVar.k)) {
                        d += 0.00392156862745098d;
                    }
                }
            }
            z = i3;
        } else {
            z = 1;
        }
        this.o = z;
    }

    @Override // defpackage.xd1
    public final float[] a(float[] fArr) {
        fArr.getClass();
        mq5.P(this.j, fArr);
        Double dValueOf = Double.valueOf(fArr[0]);
        Function1 function1 = this.l;
        fArr[0] = (float) ((Number) function1.invoke(dValueOf)).doubleValue();
        fArr[1] = (float) ((Number) function1.invoke(Double.valueOf(fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) function1.invoke(Double.valueOf(fArr[2]))).doubleValue();
        return fArr;
    }

    @Override // defpackage.xd1
    public final float b(int i2) {
        return this.f;
    }

    @Override // defpackage.xd1
    public final float c(int i2) {
        return this.e;
    }

    @Override // defpackage.xd1
    public final boolean d() {
        return this.o;
    }

    @Override // defpackage.xd1
    public final float[] e(float[] fArr) {
        Double dValueOf = Double.valueOf(fArr[0]);
        Function1 function1 = this.n;
        fArr[0] = (float) ((Number) function1.invoke(dValueOf)).doubleValue();
        fArr[1] = (float) ((Number) function1.invoke(Double.valueOf(fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) function1.invoke(Double.valueOf(fArr[2]))).doubleValue();
        mq5.P(this.f134i, fArr);
        return fArr;
    }

    @Override // defpackage.xd1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wq8.a(b.class).equals(wq8.a(obj.getClass())) || !super.equals(obj)) {
            return false;
        }
        b bVar = (b) obj;
        if (Float.compare(bVar.e, this.e) != 0 || Float.compare(bVar.f, this.f) != 0 || !Intrinsics.b(this.d, bVar.d) || !Arrays.equals(this.f133h, bVar.f133h)) {
            return false;
        }
        iia iiaVar = bVar.g;
        iia iiaVar2 = this.g;
        if (iiaVar2 != null) {
            return iiaVar2.equals(iiaVar);
        }
        if (iiaVar == null) {
            return true;
        }
        if (Intrinsics.b(this.k, bVar.k)) {
            return Intrinsics.b(this.m, bVar.m);
        }
        return false;
    }

    @Override // defpackage.xd1
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f133h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        iia iiaVar = this.g;
        int iHashCode2 = iFloatToIntBits2 + (iiaVar != null ? iiaVar.hashCode() : 0);
        if (iiaVar != null) {
            return iHashCode2;
        }
        return this.m.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public b(String str, float[] fArr, xrb xrbVar, final iia iiaVar, int i2) {
        this(str, fArr, xrbVar, null, new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$1
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d) {
                iia iiaVar2 = iiaVar;
                double d2 = iiaVar2.b;
                double d3 = iiaVar2.c;
                double d4 = iiaVar2.d;
                return Double.valueOf(d >= iiaVar2.e * d4 ? (Math.pow(d, 1.0d / iiaVar2.a) - d3) / d2 : d / d4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        }, new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$3
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d) {
                iia iiaVar2 = iiaVar;
                double d2 = iiaVar2.b;
                return Double.valueOf(d >= iiaVar2.e ? Math.pow((d2 * d) + iiaVar2.c, iiaVar2.a) : iiaVar2.d * d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        }, 0.0f, 1.0f, iiaVar, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(String str, float[] fArr, xrb xrbVar, final double d, float f, float f2, int i2) {
        Function1<Double, Double> function1 = p;
        this(str, fArr, xrbVar, null, d == 1.0d ? function1 : new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d2) {
                if (d2 < 0.0d) {
                    d2 = 0.0d;
                }
                return Double.valueOf(Math.pow(d2, 1.0d / d));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        }, d != 1.0d ? new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final Double invoke(double d2) {
                if (d2 < 0.0d) {
                    d2 = 0.0d;
                }
                return Double.valueOf(Math.pow(d2, d));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }
        } : function1, f, f2, new iia(d, 1.0d, 0.0d, 0.0d, 0.0d), i2);
    }
}
