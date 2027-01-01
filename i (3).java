package kotlin.text;

import defpackage.apa;
import defpackage.dpa;
import defpackage.ipa;
import defpackage.jpa;
import defpackage.qna;
import defpackage.spa;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class i {
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final byte a(String str) {
        qna qnaVar;
        str.getClass();
        dpa dpaVarC = c(str);
        if (dpaVarC != null) {
            int i2 = dpaVarC.a;
            if (Integer.compare(Integer.MIN_VALUE ^ i2, -2147483393) > 0) {
                qnaVar = null;
            } else {
                qnaVar = new qna((byte) i2);
            }
        } else {
            qnaVar = null;
        }
        if (qnaVar != null) {
            return qnaVar.a;
        }
        StringsKt__StringNumberConversionsKt.j(str);
        throw null;
    }

    public static final int b(String str) {
        str.getClass();
        dpa dpaVarC = c(str);
        if (dpaVarC != null) {
            return dpaVarC.a;
        }
        StringsKt__StringNumberConversionsKt.j(str);
        throw null;
    }

    public static final dpa c(String str) {
        int i2;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.c(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        apa apaVar = dpa.b;
        int i4 = 119304647;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), 10);
            if (iDigit < 0) {
                return null;
            }
            int i5 = i3 ^ Integer.MIN_VALUE;
            if (Integer.compare(i5, i4 ^ Integer.MIN_VALUE) > 0) {
                if (i4 != 119304647 || Integer.compare(i5, -1717986919) > 0) {
                    return null;
                }
                i4 = 429496729;
            }
            int i6 = i3 * 10;
            int i7 = iDigit + i6;
            if (Integer.compare(i7 ^ Integer.MIN_VALUE, i6 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = i7;
        }
        return new dpa(i3);
    }

    public static final long d(String str) {
        str.getClass();
        jpa jpaVarE = e(str);
        if (jpaVarE != null) {
            return jpaVarE.a;
        }
        StringsKt__StringNumberConversionsKt.j(str);
        throw null;
    }

    public static final jpa e(String str) {
        str.getClass();
        str.getClass();
        int i2 = 10;
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.c(cCharAt, 48) < 0) {
            i3 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        ipa ipaVar = jpa.b;
        long j = 0;
        long j2 = 512409557603043100L;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), i2);
            if (iDigit < 0) {
                return null;
            }
            long j3 = j ^ Long.MIN_VALUE;
            int i4 = length;
            if (Long.compare(j3, j2 ^ Long.MIN_VALUE) > 0) {
                if (j2 != 512409557603043100L || Long.compare(j3, -7378697629483820647L) > 0) {
                    return null;
                }
                j2 = 1844674407370955161L;
            }
            long j4 = j * 10;
            apa apaVar = dpa.b;
            long j5 = (((long) iDigit) & 4294967295L) + j4;
            if (Long.compare(j5 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i3++;
            j = j5;
            length = i4;
            i2 = 10;
        }
        return new jpa(j);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final short f(String str) {
        spa spaVar;
        str.getClass();
        dpa dpaVarC = c(str);
        if (dpaVarC != null) {
            int i2 = dpaVarC.a;
            if (Integer.compare(Integer.MIN_VALUE ^ i2, -2147418113) > 0) {
                spaVar = null;
            } else {
                spaVar = new spa((short) i2);
            }
        } else {
            spaVar = null;
        }
        if (spaVar != null) {
            return spaVar.a;
        }
        StringsKt__StringNumberConversionsKt.j(str);
        throw null;
    }
}
