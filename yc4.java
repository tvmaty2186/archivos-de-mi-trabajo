package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yc4 {
    public static final byte[] f = {0, 0, 1};
    public static final byte[] g = {0, 0, 1};
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public int d;
    public byte[] e;

    public final void a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    int i4 = i3 - i2;
                    byte[] bArr2 = this.e;
                    int length = bArr2.length;
                    int i5 = this.c + i4;
                    if (length < i5) {
                        this.e = Arrays.copyOf(bArr2, i5 * 2);
                    }
                    System.arraycopy(bArr, i2, this.e, this.c, i4);
                    this.c += i4;
                    break;
                }
                break;
            default:
                if (this.b) {
                    int i6 = i3 - i2;
                    byte[] bArr3 = this.e;
                    int length2 = bArr3.length;
                    int i7 = this.c + i6;
                    if (length2 < i7) {
                        this.e = Arrays.copyOf(bArr3, i7 * 2);
                    }
                    System.arraycopy(bArr, i2, this.e, this.c, i6);
                    this.c += i6;
                    break;
                }
                break;
        }
    }
}
