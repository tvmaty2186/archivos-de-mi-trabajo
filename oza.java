package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oza {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public static final long[] e = {128, 64, 32, 16, 8, 4, 2, 1};
    public final byte[] a;
    public int b;
    public int c;

    public oza(int i2) {
        switch (i2) {
            case 1:
                this.a = new byte[8];
                break;
            default:
                this.a = new byte[8];
                break;
        }
    }

    public static long a(byte[] bArr, int i2, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j = (j << 8) | (((long) bArr[i3]) & 255);
        }
        return j;
    }

    public static long b(byte[] bArr, int i2, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~e[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j = (j << 8) | (((long) bArr[i3]) & 255);
        }
        return j;
    }

    public long c(di3 di3Var, boolean z, boolean z2, int i2) {
        int i3;
        int i4 = this.b;
        byte[] bArr = this.a;
        if (i4 == 0) {
            if (!di3Var.readFully(bArr, 0, 1, z)) {
                return -1L;
            }
            int i5 = bArr[0] & 255;
            int i6 = 0;
            while (true) {
                if (i6 >= 8) {
                    i3 = -1;
                    break;
                }
                if ((d[i6] & ((long) i5)) != 0) {
                    i3 = i6 + 1;
                    break;
                }
                i6++;
            }
            this.c = i3;
            if (i3 == -1) {
                j2b.h("No valid varint length mask found");
                return 0L;
            }
            this.b = 1;
        }
        int i7 = this.c;
        if (i7 > i2) {
            this.b = 0;
            return -2L;
        }
        if (i7 != 1) {
            di3Var.readFully(bArr, 1, i7 - 1);
        }
        this.b = 0;
        return a(bArr, this.c, z2);
    }

    public long d(ei3 ei3Var, boolean z, boolean z2, int i2) {
        int i3;
        int i4 = this.b;
        byte[] bArr = this.a;
        if (i4 == 0) {
            if (!ei3Var.readFully(bArr, 0, 1, z)) {
                return -1L;
            }
            int i5 = bArr[0] & 255;
            int i6 = 0;
            while (true) {
                if (i6 >= 8) {
                    i3 = -1;
                    break;
                }
                if ((e[i6] & ((long) i5)) != 0) {
                    i3 = i6 + 1;
                    break;
                }
                i6++;
            }
            this.c = i3;
            if (i3 == -1) {
                j2b.h("No valid varint length mask found");
                return 0L;
            }
            this.b = 1;
        }
        int i7 = this.c;
        if (i7 > i2) {
            this.b = 0;
            return -2L;
        }
        if (i7 != 1) {
            ei3Var.readFully(bArr, 1, i7 - 1);
        }
        this.b = 0;
        return b(bArr, this.c, z2);
    }

    public oza(byte[] bArr, int i2, int i3) {
        this.a = bArr;
        this.b = i2;
        this.c = i3;
    }
}
