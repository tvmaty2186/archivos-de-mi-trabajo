package defpackage;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m1b implements Comparable {
    public final int a;
    public final int b;
    public final int c;

    public m1b(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    public static m1b b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 0) {
                return null;
            }
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i2 < strArrSplit.length) {
                if (i2 == 0) {
                    i3 = Integer.parseInt(strArrSplit[0]);
                } else if (i2 != 1) {
                    i5 = i2 != 2 ? (i5 * 100) + Integer.parseInt(strArrSplit[i2]) : Integer.parseInt(strArrSplit[2]);
                } else {
                    i4 = Integer.parseInt(strArrSplit[1]);
                }
                i2++;
            }
            return new m1b(i3, i4, i5);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(m1b m1bVar) {
        int iCompare = Integer.compare(this.a, m1bVar.a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.b, m1bVar.b);
        return iCompare2 != 0 ? iCompare2 : Integer.compare(this.c, m1bVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1b.class == obj.getClass()) {
            m1b m1bVar = (m1b) obj;
            if (this.a == m1bVar.a && this.b == m1bVar.b && this.c == m1bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        return this.a + "." + this.b + "." + this.c;
    }
}
