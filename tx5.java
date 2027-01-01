package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tx5 {
    public static final tx5 b = new tx5(new vx5(sx5.a(new Locale[0])));
    public final vx5 a;

    public tx5(vx5 vx5Var) {
        this.a = vx5Var;
    }

    public static tx5 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            localeArr[i2] = rx5.a(strArrSplit[i2]);
        }
        return new tx5(new vx5(sx5.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tx5) {
            return this.a.equals(((tx5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
