package defpackage;

import androidx.work.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l02 {
    public final LinkedHashMap a;

    public l02(int i2) {
        switch (i2) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public a a() {
        a aVar = new a(this.a);
        mq5.k0(aVar);
        return aVar;
    }

    public void b(String str, Object obj) {
        Object[] objArr;
        str.getClass();
        if (obj == null) {
            obj = null;
        } else {
            c81 c81VarA = wq8.a(obj.getClass());
            if (!(c81VarA.equals(wq8.a(Boolean.TYPE)) ? true : c81VarA.equals(wq8.a(Byte.TYPE)) ? true : c81VarA.equals(wq8.a(Integer.TYPE)) ? true : c81VarA.equals(wq8.a(Long.TYPE)) ? true : c81VarA.equals(wq8.a(Float.TYPE)) ? true : c81VarA.equals(wq8.a(Double.TYPE)) ? true : c81VarA.equals(wq8.a(String.class)) ? true : c81VarA.equals(wq8.a(Boolean[].class)) ? true : c81VarA.equals(wq8.a(Byte[].class)) ? true : c81VarA.equals(wq8.a(Integer[].class)) ? true : c81VarA.equals(wq8.a(Long[].class)) ? true : c81VarA.equals(wq8.a(Float[].class)) ? true : c81VarA.equals(wq8.a(Double[].class)) ? true : c81VarA.equals(wq8.a(String[].class)))) {
                int i2 = 0;
                if (c81VarA.equals(wq8.a(boolean[].class))) {
                    boolean[] zArr = (boolean[]) obj;
                    String str2 = m22.a;
                    int length = zArr.length;
                    objArr = new Boolean[length];
                    while (i2 < length) {
                        objArr[i2] = Boolean.valueOf(zArr[i2]);
                        i2++;
                    }
                } else if (c81VarA.equals(wq8.a(byte[].class))) {
                    byte[] bArr = (byte[]) obj;
                    String str3 = m22.a;
                    int length2 = bArr.length;
                    objArr = new Byte[length2];
                    while (i2 < length2) {
                        objArr[i2] = Byte.valueOf(bArr[i2]);
                        i2++;
                    }
                } else if (c81VarA.equals(wq8.a(int[].class))) {
                    int[] iArr = (int[]) obj;
                    String str4 = m22.a;
                    int length3 = iArr.length;
                    objArr = new Integer[length3];
                    while (i2 < length3) {
                        objArr[i2] = Integer.valueOf(iArr[i2]);
                        i2++;
                    }
                } else if (c81VarA.equals(wq8.a(long[].class))) {
                    long[] jArr = (long[]) obj;
                    String str5 = m22.a;
                    int length4 = jArr.length;
                    objArr = new Long[length4];
                    while (i2 < length4) {
                        objArr[i2] = Long.valueOf(jArr[i2]);
                        i2++;
                    }
                } else if (c81VarA.equals(wq8.a(float[].class))) {
                    float[] fArr = (float[]) obj;
                    String str6 = m22.a;
                    int length5 = fArr.length;
                    objArr = new Float[length5];
                    while (i2 < length5) {
                        objArr[i2] = Float.valueOf(fArr[i2]);
                        i2++;
                    }
                } else {
                    if (!c81VarA.equals(wq8.a(double[].class))) {
                        gha.n("Key ", str, " has invalid type ", c81VarA);
                        return;
                    }
                    double[] dArr = (double[]) obj;
                    String str7 = m22.a;
                    int length6 = dArr.length;
                    objArr = new Double[length6];
                    while (i2 < length6) {
                        objArr[i2] = Double.valueOf(dArr[i2]);
                        i2++;
                    }
                }
                obj = objArr;
            }
        }
        this.a.put(str, obj);
    }

    public void c(HashMap map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            b((String) entry.getKey(), entry.getValue());
        }
    }
}
