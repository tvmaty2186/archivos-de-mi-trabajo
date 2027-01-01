package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mv0 extends OutputStream {
    public final /* synthetic */ int a;
    public long b;

    public /* synthetic */ mv0(int i2) {
        this.a = i2;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        int i4;
        switch (this.a) {
            case 0:
                this.b += (long) i3;
                break;
            default:
                if (i2 >= 0 && i2 <= bArr.length && i3 >= 0 && (i4 = i2 + i3) <= bArr.length && i4 >= 0) {
                    this.b += (long) i3;
                } else {
                    kd4.l();
                }
                break;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.a) {
            case 1:
                this.b += (long) bArr.length;
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i2) {
        switch (this.a) {
            case 0:
                this.b++;
                break;
            default:
                this.b++;
                break;
        }
    }
}
