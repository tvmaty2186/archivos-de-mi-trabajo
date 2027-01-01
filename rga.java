package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rga {
    public final boolean a;
    public final String b;
    public final bha c;
    public final int d;
    public final byte[] e;

    public rga(boolean z, String str, int i2, byte[] bArr, int i3, int i4, byte[] bArr2) {
        byte b = 0;
        int i5 = 1;
        jna.d((i2 == 0) ^ (bArr2 == null));
        this.a = z;
        this.b = str;
        this.d = i2;
        this.e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals(C.CENC_TYPE_cbc1)) {
                        b = -1;
                    }
                    break;
                case 3046671:
                    b = !str.equals(C.CENC_TYPE_cbcs) ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b = !str.equals(C.CENC_TYPE_cenc) ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b = !str.equals(C.CENC_TYPE_cens) ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                    i5 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    hw6.u0();
                    break;
            }
        }
        this.c = new bha(i5, bArr, i3, i4);
    }
}
