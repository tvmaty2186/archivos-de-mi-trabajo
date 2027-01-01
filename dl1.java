package defpackage;

import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class dl1 extends eg0 {
    public final boolean c;

    public dl1(m10 m10Var, boolean z) {
        super(m10Var);
        this.c = z;
    }

    @Override // defpackage.eg0
    public final void p(byte b) {
        if (this.c) {
            pna pnaVar = qna.b;
            w(String.valueOf(b & 255));
        } else {
            pna pnaVar2 = qna.b;
            u(String.valueOf(b & 255));
        }
    }

    @Override // defpackage.eg0
    public final void s(int i2) {
        if (this.c) {
            apa apaVar = dpa.b;
            w(Long.toString(((long) i2) & 4294967295L, 10));
        } else {
            apa apaVar2 = dpa.b;
            u(Long.toString(((long) i2) & 4294967295L, 10));
        }
    }

    @Override // defpackage.eg0
    public final void t(long j) {
        boolean z = this.c;
        int i2 = 63;
        String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        if (z) {
            ipa ipaVar = jpa.b;
            if (j != 0) {
                if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i2--;
                        cArr[i2] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i2, 64 - i2);
                }
            }
            w(str);
            return;
        }
        ipa ipaVar2 = jpa.b;
        if (j != 0) {
            if (j > 0) {
                str = Long.toString(j, 10);
            } else {
                char[] cArr2 = new char[64];
                long j3 = (j >>> 1) / 5;
                cArr2[63] = Character.forDigit((int) (j - (j3 * 10)), 10);
                while (j3 > 0) {
                    i2--;
                    cArr2[i2] = Character.forDigit((int) (j3 % 10), 10);
                    j3 /= 10;
                }
                str = new String(cArr2, i2, 64 - i2);
            }
        }
        u(str);
    }

    @Override // defpackage.eg0
    public final void v(short s) {
        if (this.c) {
            rpa rpaVar = spa.b;
            w(String.valueOf(s & 65535));
        } else {
            rpa rpaVar2 = spa.b;
            u(String.valueOf(s & 65535));
        }
    }
}
