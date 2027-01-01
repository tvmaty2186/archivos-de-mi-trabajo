package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d1 extends hw6 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2582h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ lk5 f2583i;
    public final /* synthetic */ String j;
    public final Object k;

    public d1(lk5 lk5Var, String str) {
        this.f2583i = lk5Var;
        this.j = str;
        this.k = lk5Var.b.b;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final oc2 a() {
        switch (this.f2582h) {
            case 0:
                return this.f2583i.b.b;
            default:
                return (oc2) this.k;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public void f(byte b) {
        switch (this.f2582h) {
            case 1:
                pna pnaVar = qna.b;
                w0(String.valueOf(b & 255));
                break;
            default:
                super.f(b);
                break;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public void k(short s) {
        switch (this.f2582h) {
            case 1:
                rpa rpaVar = spa.b;
                w0(String.valueOf(s & 65535));
                break;
            default:
                super.k(s);
                break;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public void q(int i2) {
        switch (this.f2582h) {
            case 1:
                apa apaVar = dpa.b;
                w0(Long.toString(((long) i2) & 4294967295L, 10));
                break;
            default:
                super.q(i2);
                break;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public void t(String str) {
        switch (this.f2582h) {
            case 0:
                str.getClass();
                this.f2583i.N(this.j, new zj5(str, false, (SerialDescriptor) this.k));
                break;
            default:
                super.t(str);
                break;
        }
    }

    public void w0(String str) {
        str.getClass();
        this.f2583i.N(this.j, new zj5(str, false, null));
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public void x(long j) {
        String str;
        switch (this.f2582h) {
            case 1:
                ipa ipaVar = jpa.b;
                if (j == 0) {
                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                } else if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    int i2 = 63;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i2--;
                        cArr[i2] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i2, 64 - i2);
                }
                w0(str);
                break;
            default:
                super.x(j);
                break;
        }
    }

    public d1(lk5 lk5Var, String str, SerialDescriptor serialDescriptor) {
        this.f2583i = lk5Var;
        this.j = str;
        this.k = serialDescriptor;
    }
}
