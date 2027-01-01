package androidx.compose.animation.core;

import defpackage.iq3;
import defpackage.xj1;
import defpackage.ys9;
import defpackage.zg0;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements iq3 {
    public final float a;
    public final ys9 b;

    public b(float f, float f2) {
        this.a = f2;
        ys9 ys9Var = new ys9();
        ys9Var.a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        ys9Var.b = dSqrt;
        ys9Var.c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            zg0.p("Spring stiffness constant must be positive.");
            throw null;
        }
        ys9Var.b = Math.sqrt(f);
        ys9Var.c = false;
        this.b = ys9Var;
    }

    @Override // defpackage.iq3
    public final float b(long j, float f, float f2, float f3) {
        ys9 ys9Var = this.b;
        ys9Var.a = f2;
        return Float.intBitsToFloat((int) (ys9Var.a(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // defpackage.iq3
    public final long d(float f, float f2, float f3) {
        final double d;
        long j;
        double d2 = this.b.b;
        float f4 = this.a;
        float f5 = (f - f2) / f4;
        double d3 = (float) (d2 * d2);
        double d4 = f3 / f4;
        double d5 = f5;
        double dSqrt = Math.sqrt(d3) * 2.0d;
        double d6 = -dSqrt;
        double d7 = (dSqrt * dSqrt) - (4.0d * d3);
        xj1 xj1Var = d7 < 0.0d ? new xj1(0.0d, Math.sqrt(Math.abs(d7))) : new xj1(Math.sqrt(d7), 0.0d);
        xj1Var.a = (xj1Var.a + d6) / 2.0d;
        xj1Var.b /= 2.0d;
        xj1 xj1Var2 = d7 < 0.0d ? new xj1(0.0d, Math.sqrt(Math.abs(d7))) : new xj1(Math.sqrt(d7), 0.0d);
        double d8 = xj1Var2.a * (-1.0d);
        double d9 = xj1Var2.b * (-1.0d);
        xj1Var2.a = (d8 + d6) / 2.0d;
        xj1Var2.b = d9 / 2.0d;
        Pair pair = new Pair(xj1Var, xj1Var2);
        if (d5 == 0.0d && d4 == 0.0d) {
            j = 0;
        } else {
            if (d5 < 0.0d) {
                d4 = -d4;
            }
            final double dAbs = Math.abs(d5);
            final double d10 = ((xj1) pair.getFirst()).a;
            double d11 = d10 * dAbs;
            final double d12 = d4 - d11;
            double dLog = Math.log(Math.abs(1.0d / dAbs)) / d10;
            double dLog2 = Math.log(Math.abs(1.0d / d12));
            int i2 = 0;
            double dLog3 = dLog2;
            for (int i3 = 0; i3 < 6; i3++) {
                dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d10));
            }
            double d13 = dLog3 / d10;
            if (Double.isInfinite(dLog) || Double.isNaN(dLog)) {
                dLog = d13;
            } else if (!Double.isInfinite(d13) && !Double.isNaN(d13)) {
                dLog = Math.max(dLog, d13);
            }
            double d14 = (-(d11 + d12)) / (d10 * d12);
            if (Double.isNaN(d14) || d14 <= 0.0d) {
                d = -1.0d;
            } else {
                if (d14 > 0.0d) {
                    double d15 = d10 * d14;
                    if ((-((Math.exp(d15) * d14 * d12) + (Math.exp(d15) * dAbs))) < 1.0d) {
                        if (d12 < 0.0d && dAbs > 0.0d) {
                            dLog = 0.0d;
                        }
                        d = -1.0d;
                    }
                }
                dLog = (-(2.0d / d10)) - (dAbs / d12);
                d = 1.0d;
            }
            Function1<Double, Double> function1 = new Function1<Double, Double>() { // from class: androidx.compose.animation.core.SpringEstimationKt$estimateCriticallyDamped$fn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Double invoke(double d16) {
                    return Double.valueOf((Math.exp(d10 * d16) * ((d12 * d16) + dAbs)) + d);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).doubleValue());
                }
            };
            Function1<Double, Double> function2 = new Function1<Double, Double>() { // from class: androidx.compose.animation.core.SpringEstimationKt$estimateCriticallyDamped$fnPrime$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Double invoke(double d16) {
                    double d17 = d12;
                    double d18 = d10;
                    return Double.valueOf(Math.exp(d18 * d16) * ((dAbs * d18) + (((d18 * d16) + 1.0d) * d17)));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).doubleValue());
                }
            };
            double d16 = Double.MAX_VALUE;
            while (d16 > 0.001d && i2 < 100) {
                i2++;
                double dDoubleValue = dLog - (((Number) function1.invoke(Double.valueOf(dLog))).doubleValue() / ((Number) function2.invoke(Double.valueOf(dLog))).doubleValue());
                double dAbs2 = Math.abs(dLog - dDoubleValue);
                dLog = dDoubleValue;
                d16 = dAbs2;
            }
            j = (long) (dLog * 1000.0d);
        }
        return j * 1000000;
    }

    @Override // defpackage.iq3
    public final float e(float f, float f2, float f3) {
        return 0.0f;
    }

    @Override // defpackage.iq3
    public final float f(long j, float f, float f2, float f3) {
        ys9 ys9Var = this.b;
        ys9Var.a = f2;
        return Float.intBitsToFloat((int) (ys9Var.a(f, f3, j / 1000000) >> 32));
    }
}
