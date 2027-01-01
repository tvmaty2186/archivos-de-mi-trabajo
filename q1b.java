package defpackage;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q1b {
    public final m1b a;
    public final m1b b;
    public final boolean c;
    public final boolean d;

    public q1b(m1b m1bVar, m1b m1bVar2, boolean z, boolean z2) {
        this.a = m1bVar;
        this.b = m1bVar2;
        this.c = z;
        this.d = z2;
    }

    public static q1b b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean zStartsWith = str.startsWith("[");
            boolean zStartsWith2 = str.startsWith("(");
            if (zStartsWith || zStartsWith2) {
                str = str.substring(1);
            } else {
                zStartsWith = true;
            }
            boolean zEndsWith = str.endsWith("]");
            boolean zEndsWith2 = str.endsWith(")");
            if (zEndsWith || zEndsWith2) {
                str = str.substring(0, str.length() - 1);
            } else {
                zEndsWith = true;
            }
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length >= 2) {
                return new q1b(m1b.b(strArrSplit[0]), m1b.b(strArrSplit[1]), zStartsWith, zEndsWith);
            }
            m1b m1bVarB = m1b.b(str);
            if (m1bVarB != null) {
                return new q1b(m1bVarB, m1bVarB, zStartsWith, zEndsWith);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean a(m1b m1bVar) {
        boolean z = this.d;
        boolean z2 = this.c;
        m1b m1bVar2 = this.b;
        m1b m1bVar3 = this.a;
        if (m1bVar3 != null && m1bVar2 != null && (((z2 && m1bVar.compareTo(m1bVar3) >= 0) || (!z2 && m1bVar.compareTo(m1bVar3) > 0)) && ((z && m1bVar.compareTo(m1bVar2) <= 0) || (!z && m1bVar.compareTo(m1bVar2) < 0)))) {
            return true;
        }
        if (m1bVar3 != null && m1bVar2 == null && ((z2 && m1bVar.compareTo(m1bVar3) >= 0) || (!z2 && m1bVar.compareTo(m1bVar3) > 0))) {
            return true;
        }
        if (m1bVar3 != null || m1bVar2 == null || ((!z || m1bVar.compareTo(m1bVar2) > 0) && (z || m1bVar.compareTo(m1bVar2) >= 0))) {
            return m1bVar3 == null && m1bVar2 == null;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q1b.class == obj.getClass()) {
            q1b q1bVar = (q1b) obj;
            if (this.c == q1bVar.c && this.d == q1bVar.d && Objects.equals(this.a, q1bVar.a) && Objects.equals(this.b, q1bVar.b)) {
                return true;
            }
        }
        return false;
    }
}
