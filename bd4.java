package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bd4 {
    public static final byte[] g = {0, 0, 1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f334h = {0, 0, 1};
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public bd4() {
        this.a = 2;
        this.c = -1;
        this.d = -1;
        this.e = -1;
    }

    public void a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    int i4 = i3 - i2;
                    byte[] bArr2 = (byte[]) this.f;
                    int length = bArr2.length;
                    int i5 = this.d + i4;
                    if (length < i5) {
                        this.f = Arrays.copyOf(bArr2, i5 * 2);
                    }
                    System.arraycopy(bArr, i2, (byte[]) this.f, this.d, i4);
                    this.d += i4;
                    break;
                }
                break;
            default:
                if (this.b) {
                    int i6 = i3 - i2;
                    byte[] bArr3 = (byte[]) this.f;
                    int length2 = bArr3.length;
                    int i7 = this.d + i6;
                    if (length2 < i7) {
                        this.f = Arrays.copyOf(bArr3, i7 * 2);
                    }
                    System.arraycopy(bArr, i2, (byte[]) this.f, this.d, i6);
                    this.d += i6;
                    break;
                }
                break;
        }
    }
}
