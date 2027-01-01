package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ho7 {
    public volatile String[] a;

    public abstract int a(int i2);

    public abstract String[] b();

    public final boolean c(int i2, int i3, String str) {
        int i4;
        String str2;
        if (this.a != null) {
            String[] strArr = this.a;
            int length = strArr.length;
            int i5 = 0;
            while (i5 < length) {
                String str3 = strArr[i5];
                int length2 = str3.length();
                if (i2 < length2) {
                    i4 = i3;
                    str2 = str;
                    if (str2.regionMatches(true, i4, str3, 0, length2)) {
                        return true;
                    }
                } else {
                    i4 = i3;
                    str2 = str;
                }
                if (i2 == length2 && str2.regionMatches(false, i4, str3, 0, length2)) {
                    return true;
                }
                i5++;
                str = str2;
                i3 = i4;
            }
        }
        return false;
    }

    public abstract int d(int i2, String str);

    public abstract void e(StringBuffer stringBuffer, int i2);

    public abstract int f(int i2, String str);
}
