package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wb8 {
    public final /* synthetic */ int a;
    public final sda b;
    public final gl7 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4479i;

    public wb8(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new sda(0L);
                this.g = C.TIME_UNSET;
                this.f4478h = C.TIME_UNSET;
                this.f4479i = C.TIME_UNSET;
                this.c = new gl7();
                break;
            default:
                this.b = new sda(0L);
                this.g = C.TIME_UNSET;
                this.f4478h = C.TIME_UNSET;
                this.f4479i = C.TIME_UNSET;
                this.c = new gl7();
                break;
        }
    }

    public static int b(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static long c(gl7 gl7Var) {
        int i2 = gl7Var.b;
        if (gl7Var.a() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        gl7Var.e(bArr, 0, 9);
        gl7Var.F(i2);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final void a(di3 di3Var) {
        int i2 = this.a;
        gl7 gl7Var = this.c;
        switch (i2) {
            case 0:
                byte[] bArr = jya.c;
                gl7Var.getClass();
                gl7Var.D(bArr, bArr.length);
                this.d = true;
                di3Var.resetPeekPosition();
                break;
            default:
                byte[] bArr2 = jya.c;
                gl7Var.getClass();
                gl7Var.D(bArr2, bArr2.length);
                this.d = true;
                di3Var.resetPeekPosition();
                break;
        }
    }
}
