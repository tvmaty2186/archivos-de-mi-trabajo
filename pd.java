package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pd {
    public final int a;
    public final int b;
    public final Uri[] c;
    public final ud6[] d;
    public final int[] e;
    public final long[] f;
    public final String[] g;

    static {
        js1.p(0, 1, 2, 3, 4);
        js1.p(5, 6, 7, 8, 9);
        jya.J(10);
    }

    public pd(int i2, int i3, int[] iArr, ud6[] ud6VarArr, long[] jArr, String[] strArr) {
        Uri uri;
        int i4 = 0;
        bxb.h(iArr.length == ud6VarArr.length);
        this.a = i2;
        this.b = i3;
        this.e = iArr;
        this.d = ud6VarArr;
        this.f = jArr;
        this.c = new Uri[ud6VarArr.length];
        while (true) {
            Uri[] uriArr = this.c;
            if (i4 >= uriArr.length) {
                this.g = strArr;
                return;
            }
            ud6 ud6Var = ud6VarArr[i4];
            if (ud6Var == null) {
                uri = null;
            } else {
                nd6 nd6Var = ud6Var.b;
                nd6Var.getClass();
                uri = nd6Var.a;
            }
            uriArr[i4] = uri;
            i4++;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.e;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pd.class != obj.getClass()) {
            return false;
        }
        pd pdVar = (pd) obj;
        return this.a == pdVar.a && this.b == pdVar.b && Arrays.equals(this.d, pdVar.d) && Arrays.equals(this.e, pdVar.e) && Arrays.equals(this.f, pdVar.f) && Arrays.equals(this.g, pdVar.g);
    }

    public final int hashCode() {
        return (((Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.a * 31) + this.b) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.g)) * 31;
    }
}
