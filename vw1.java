package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vw1 {
    public byte[] a;
    public byte[] b;
    public int c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f4426i;
    public final Object j;

    public vw1(int i2) {
        j8c j8cVar;
        pz pzVar;
        switch (i2) {
            case 1:
                MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
                this.f4426i = cryptoInfo;
                if (iya.a >= 24) {
                    j8cVar = new j8c();
                    j8cVar.a = cryptoInfo;
                    j8cVar.b = new MediaCodec.CryptoInfo.Pattern(0, 0);
                } else {
                    j8cVar = null;
                }
                this.j = j8cVar;
                break;
            default:
                MediaCodec.CryptoInfo cryptoInfo2 = new MediaCodec.CryptoInfo();
                this.f4426i = cryptoInfo2;
                if (jya.a >= 24) {
                    pzVar = new pz();
                    pzVar.a = cryptoInfo2;
                    pzVar.b = new MediaCodec.CryptoInfo.Pattern(0, 0);
                } else {
                    pzVar = null;
                }
                this.j = pzVar;
                break;
        }
    }
}
