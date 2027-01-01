package defpackage;

import com.google.android.gms.ads.RequestConfiguration;
import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jo7 implements no7, mo7 {
    public final String[] a = {RequestConfiguration.MAX_AD_CONTENT_RATING_T};
    public final boolean b = true;
    public final no7 c;
    public volatile no7 d;
    public final mo7 e;
    public volatile mo7 f;

    public jo7(no7 no7Var, mo7 mo7Var) {
        this.c = no7Var;
        this.e = mo7Var;
    }

    @Override // defpackage.mo7
    public final int a(MutablePeriod mutablePeriod, String str, int i2) {
        String str2;
        int i3;
        int iA = this.e.a(mutablePeriod, str, i2);
        if (iA < 0) {
            return iA;
        }
        int length = 0;
        if (iA > i2) {
            String[] strArr = this.a;
            int length2 = strArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    str2 = str;
                    i3 = -1;
                } else {
                    String str3 = strArr[i4];
                    if (str3 == null || str3.length() == 0) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (!str2.regionMatches(true, iA, str3, 0, str3.length())) {
                            i4++;
                            str = str2;
                        }
                    }
                    length = str3 != null ? str3.length() : 0;
                    iA += length;
                    int i5 = length;
                    length = 1;
                    i3 = i5;
                }
            }
        } else {
            str2 = str;
            i3 = -1;
        }
        int iA2 = this.f.a(mutablePeriod, str2, iA);
        if (iA2 < 0) {
            return iA2;
        }
        if (length == 0 || iA2 != iA || i3 <= 0) {
            return (iA2 <= iA || length != 0) ? iA2 : ~iA;
        }
        return ~iA;
    }

    @Override // defpackage.no7
    public final int b(j2 j2Var) {
        no7 no7Var = this.c;
        no7 no7Var2 = this.d;
        int iB = no7Var2.b(j2Var) + no7Var.b(j2Var);
        return (!this.b || no7Var2.c(j2Var, 1) <= 0) ? iB : 1 + iB;
    }

    @Override // defpackage.no7
    public final int c(j2 j2Var, int i2) {
        int iC = this.c.c(j2Var, i2);
        return iC < i2 ? this.d.c(j2Var, i2) + iC : iC;
    }

    @Override // defpackage.no7
    public final void d(StringBuffer stringBuffer, j2 j2Var) {
        no7 no7Var = this.c;
        no7 no7Var2 = this.d;
        no7Var.d(stringBuffer, j2Var);
        if (this.b && no7Var2.c(j2Var, 1) > 0) {
            stringBuffer.append(RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        }
        no7Var2.d(stringBuffer, j2Var);
    }
}
