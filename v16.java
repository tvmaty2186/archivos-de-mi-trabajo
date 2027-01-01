package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v16 {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public gr9 f4333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w06 f4334i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public final ao7 a = new ao7();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        dz5.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = tya.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                m26 m26Var = (m26) entry.getValue();
                float f = this.e / fC;
                int i2 = (int) (m26Var.a * f);
                int i3 = (int) (m26Var.b * f);
                m26 m26Var2 = new m26(i2, i3, m26Var.c, m26Var.d, m26Var.e);
                Bitmap bitmap = m26Var.f;
                if (bitmap != null) {
                    m26Var2.f = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
                }
                map.put(str, m26Var2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final w76 d(String str) {
        int size = this.g.size();
        for (int i2 = 0; i2 < size; i2++) {
            w76 w76Var = (w76) this.g.get(i2);
            String str2 = w76Var.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return w76Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sb.append(((co5) obj).a("\t"));
        }
        return sb.toString();
    }
}
