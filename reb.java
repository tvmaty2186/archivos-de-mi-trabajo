package defpackage;

import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class reb {
    public jx6 a;
    public String b;
    public float[] c;
    public boolean d;
    public long e;
    public float f;

    public reb() {
        this.c = new float[3];
        this.d = false;
        this.f = Float.NaN;
    }

    public final float a(float f, long j, m94 m94Var, View view) {
        float[] fArr = this.c;
        this.a.t(f, fArr);
        boolean z = true;
        float f2 = fArr[1];
        if (f2 == 0.0f) {
            this.d = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f)) {
            float fA = m94Var.a(view, this.b);
            this.f = fA;
            if (Float.isNaN(fA)) {
                this.f = 0.0f;
            }
        }
        float f3 = (float) (((((j - this.e) * 1.0E-9d) * ((double) f2)) + ((double) this.f)) % 1.0d);
        this.f = f3;
        String str = this.b;
        HashMap map = m94Var.a;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f3;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f3});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f3});
            map.put(view, map3);
        }
        this.e = j;
        float f4 = fArr[0];
        float fSin = (((float) Math.sin(this.f * 6.2831855f)) * f4) + fArr[2];
        if (f4 == 0.0f && f2 == 0.0f) {
            z = false;
        }
        this.d = z;
        return fSin;
    }

    public abstract boolean b(float f, long j, m94 m94Var, View view);

    public void c(int i2) {
        System.err.getClass();
    }

    public final String toString() {
        String str = this.b;
        new DecimalFormat("##.##");
        return str;
    }
}
