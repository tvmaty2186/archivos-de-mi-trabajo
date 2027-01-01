package defpackage;

import android.animation.TypeEvaluator;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ux implements TypeEvaluator {
    public static final ux b = new ux(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ux(int i2) {
        this.a = i2;
    }

    public static Integer a(float f, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f2 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f3 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fA = y02.a(f3, f2, f, f2);
        float fA2 = y02.a(fPow4, fPow, f, fPow);
        float fA3 = y02.a(fPow5, fPow2, f, fPow2);
        float fA4 = y02.a(fPow6, fPow3, f, fPow3);
        float fPow7 = ((float) Math.pow(fA2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fA3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fA4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return a(f, (Integer) obj, (Integer) obj2);
            case 1:
                return null;
            case 2:
                hi1 hi1Var = (hi1) obj;
                hi1 hi1Var2 = (hi1) obj2;
                float f2 = hi1Var.a;
                float fA = y02.a(hi1Var2.a, f2, f, f2);
                float f3 = hi1Var.b;
                float fA2 = y02.a(hi1Var2.b, f3, f, f3);
                hi1 hi1Var3 = new hi1();
                hi1Var3.a = fA;
                hi1Var3.b = fA2;
                return hi1Var3;
            case 3:
                zm7 zm7Var = (zm7) obj;
                zm7 zm7Var2 = (zm7) obj2;
                float f4 = 1.0f - f;
                int i2 = zm7Var2.e;
                float f5 = zm7Var2.d;
                float f6 = zm7Var2.c;
                float fA3 = zm7Var2.b;
                float fA4 = zm7Var2.a;
                if (i2 == 3) {
                    float f7 = 0.0f * f * f * f4;
                    fA4 = (fA4 * f * f * f) + (f6 * 3.0f * f * f4 * f4) + (zm7Var.a * f4 * f4 * f4) + f7;
                    fA3 = (fA3 * f * f * f) + (f5 * 3.0f * f * f4 * f4) + (zm7Var.b * f4 * f4 * f4) + f7;
                } else if (i2 == 2) {
                    float f8 = f4 * f4;
                    float f9 = 2.0f * f * f4;
                    float f10 = f * f;
                    fA4 = (fA4 * f10) + (f6 * f9) + (zm7Var.a * f8);
                    fA3 = (f10 * fA3) + (f9 * f5) + (f8 * zm7Var.b);
                } else if (i2 == 1) {
                    float f11 = zm7Var.a;
                    fA4 = y02.a(fA4, f11, f, f11);
                    float f12 = zm7Var.b;
                    fA3 = y02.a(fA3, f12, f, f12);
                }
                zm7 zm7Var3 = new zm7();
                zm7Var3.a = fA4;
                zm7Var3.b = fA3;
                zm7Var3.e = 0;
                return zm7Var3;
            case 4:
                BigDecimal bigDecimal = (BigDecimal) obj;
                BigDecimal bigDecimal2 = (BigDecimal) obj2;
                if (bigDecimal == null || bigDecimal2 == null) {
                    return null;
                }
                try {
                    return bigDecimal2.subtract(bigDecimal).multiply(new BigDecimal(f)).add(bigDecimal).setScale(bigDecimal.scale() > bigDecimal2.scale() ? bigDecimal.scale() : bigDecimal2.scale(), RoundingMode.HALF_UP);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            default:
                ma9 ma9Var = (ma9) obj;
                ma9 ma9Var2 = (ma9) obj2;
                float f13 = ma9Var.a;
                float fA5 = y02.a(ma9Var2.a, f13, f, f13);
                float f14 = ma9Var.b;
                float fA6 = y02.a(ma9Var2.b, f14, f, f14);
                ma9 ma9Var3 = new ma9();
                ma9Var3.a = fA5;
                ma9Var3.b = fA6;
                return ma9Var3;
        }
    }
}
