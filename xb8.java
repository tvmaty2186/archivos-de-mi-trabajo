package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xb8 {
    public final /* synthetic */ int a;
    public final tda b;
    public final hl7 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4556i;

    public xb8(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new tda(0L);
                this.g = C.TIME_UNSET;
                this.f4555h = C.TIME_UNSET;
                this.f4556i = C.TIME_UNSET;
                this.c = new hl7();
                break;
            default:
                this.b = new tda(0L);
                this.g = C.TIME_UNSET;
                this.f4555h = C.TIME_UNSET;
                this.f4556i = C.TIME_UNSET;
                this.c = new hl7();
                break;
        }
    }

    public static int b(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static long c(hl7 hl7Var) {
        int i2 = hl7Var.b;
        if (hl7Var.a() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        hl7Var.c(bArr, 0, 9);
        hl7Var.A(i2);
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

    public final void a(ei3 ei3Var) {
        int i2 = this.a;
        hl7 hl7Var = this.c;
        switch (i2) {
            case 0:
                byte[] bArr = iya.f;
                hl7Var.getClass();
                hl7Var.y(bArr, bArr.length);
                this.d = true;
                ei3Var.resetPeekPosition();
                break;
            default:
                byte[] bArr2 = iya.f;
                hl7Var.getClass();
                hl7Var.y(bArr2, bArr2.length);
                this.d = true;
                ei3Var.resetPeekPosition();
                break;
        }
    }
}
