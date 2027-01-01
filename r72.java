package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r72 {
    public final byte[] a;
    public final ArrayDeque b;
    public int c;
    public int d;
    public long e;
    public final Object f;
    public Object g;

    public r72(int i2) {
        switch (i2) {
            case 1:
                this.a = new byte[8];
                this.b = new ArrayDeque();
                this.f = new oza(1);
                break;
            default:
                this.a = new byte[8];
                this.b = new ArrayDeque();
                this.f = new oza(0);
                break;
        }
    }

    public long a(di3 di3Var, int i2) {
        byte[] bArr = this.a;
        di3Var.readFully(bArr, 0, i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j = (j << 8) | ((long) (bArr[i3] & 255));
        }
        return j;
    }

    public long b(ei3 ei3Var, int i2) {
        byte[] bArr = this.a;
        ei3Var.readFully(bArr, 0, i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j = (j << 8) | ((long) (bArr[i3] & 255));
        }
        return j;
    }
}
