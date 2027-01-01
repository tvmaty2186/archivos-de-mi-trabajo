package androidx.datastore.preferences.protobuf;

import defpackage.kd4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends InputStream {
    public t a;
    public ByteString.LeafByteString b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final /* synthetic */ RopeByteString g;

    public u(RopeByteString ropeByteString) {
        this.g = ropeByteString;
        t tVar = new t(ropeByteString);
        this.a = tVar;
        ByteString.LeafByteString next = tVar.next();
        this.b = next;
        this.c = next.size();
        this.d = 0;
        this.e = 0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.g.size() - (this.e + this.d);
    }

    public final void d() {
        if (this.b != null) {
            int i2 = this.d;
            int i3 = this.c;
            if (i2 == i3) {
                this.e += i3;
                this.d = 0;
                if (!this.a.hasNext()) {
                    this.b = null;
                    this.c = 0;
                } else {
                    ByteString.LeafByteString next = this.a.next();
                    this.b = next;
                    this.c = next.size();
                }
            }
        }
    }

    public final int h(int i2, int i3, byte[] bArr) {
        int i4 = i3;
        while (i4 > 0) {
            d();
            if (this.b == null) {
                break;
            }
            int iMin = Math.min(this.c - this.d, i4);
            if (bArr != null) {
                this.b.copyTo(bArr, this.d, i2, iMin);
                i2 += iMin;
            }
            this.d += iMin;
            i4 -= iMin;
        }
        return i3 - i4;
    }

    @Override // java.io.InputStream
    public final void mark(int i2) {
        this.f = this.e + this.d;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i2 < 0 || i3 < 0 || i3 > bArr.length - i2) {
            kd4.l();
            return 0;
        }
        int iH = h(i2, i3, bArr);
        if (iH == 0) {
            if (i3 > 0) {
                return -1;
            }
            if (this.g.size() - (this.e + this.d) == 0) {
                return -1;
            }
        }
        return iH;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        t tVar = new t(this.g);
        this.a = tVar;
        ByteString.LeafByteString next = tVar.next();
        this.b = next;
        this.c = next.size();
        this.d = 0;
        this.e = 0;
        h(0, this.f, null);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        if (j < 0) {
            kd4.l();
            return 0L;
        }
        if (j > 2147483647L) {
            j = 2147483647L;
        }
        return h(0, (int) j, null);
    }

    @Override // java.io.InputStream
    public final int read() {
        d();
        ByteString.LeafByteString leafByteString = this.b;
        if (leafByteString == null) {
            return -1;
        }
        int i2 = this.d;
        this.d = i2 + 1;
        return leafByteString.byteAt(i2) & 255;
    }
}
