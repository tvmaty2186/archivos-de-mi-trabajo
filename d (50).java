package androidx.datastore.preferences.protobuf;

import defpackage.zg0;
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends OutputStream {
    public final int a;
    public final ArrayList b;
    public int c;
    public byte[] d;
    public int e;

    public d(int i2) {
        if (i2 < 0) {
            zg0.p("Buffer size < 0");
            throw null;
        }
        this.a = i2;
        this.b = new ArrayList();
        this.d = new byte[i2];
    }

    public final void a(int i2) {
        this.b.add(new ByteString.LiteralByteString(this.d));
        int length = this.c + this.d.length;
        this.c = length;
        this.d = new byte[Math.max(this.a, Math.max(i2, length >>> 1))];
        this.e = 0;
    }

    public final String toString() {
        int i2;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i2 = this.c + this.e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i2));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        try {
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i4 = this.e;
            if (i3 <= length - i4) {
                System.arraycopy(bArr, i2, bArr2, i4, i3);
                this.e += i3;
            } else {
                int length2 = bArr2.length - i4;
                System.arraycopy(bArr, i2, bArr2, i4, length2);
                int i5 = i3 - length2;
                a(i5);
                System.arraycopy(bArr, i2 + length2, this.d, 0, i5);
                this.e = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i2) {
        try {
            if (this.e == this.d.length) {
                a(1);
            }
            byte[] bArr = this.d;
            int i3 = this.e;
            this.e = i3 + 1;
            bArr[i3] = (byte) i2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
