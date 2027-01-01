package defpackage;

import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class io7 implements no7, mo7 {
    public static final io7 b = new io7("");
    public final String a;

    public io7(String str) {
        this.a = str;
    }

    @Override // defpackage.mo7
    public final int a(MutablePeriod mutablePeriod, String str, int i2) {
        String str2 = this.a;
        return str.regionMatches(true, i2, str2, 0, str2.length()) ? str2.length() + i2 : ~i2;
    }

    @Override // defpackage.no7
    public final int b(j2 j2Var) {
        return this.a.length();
    }

    @Override // defpackage.no7
    public final int c(j2 j2Var, int i2) {
        return 0;
    }

    @Override // defpackage.no7
    public final void d(StringBuffer stringBuffer, j2 j2Var) {
        stringBuffer.append(this.a);
    }
}
