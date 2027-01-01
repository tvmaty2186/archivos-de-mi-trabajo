package defpackage;

import com.google.protobuf.Internal;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ug5 extends InputStream {
    public final /* synthetic */ int a;
    public Iterator b;
    public ByteBuffer c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4292i;
    public long j;

    public ug5(Iterable iterable) {
        this.a = 1;
        this.b = iterable.iterator();
        this.d = 0;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.d++;
        }
        this.e = -1;
        if (d()) {
            return;
        }
        this.c = Internal.EMPTY_BYTE_BUFFER;
        this.e = 0;
        this.f = 0;
        this.j = 0L;
    }

    public final boolean d() {
        switch (this.a) {
            case 0:
                this.e++;
                Iterator it = this.b;
                if (!it.hasNext()) {
                    return false;
                }
                ByteBuffer byteBuffer = (ByteBuffer) it.next();
                this.c = byteBuffer;
                this.f = byteBuffer.position();
                if (this.c.hasArray()) {
                    this.g = true;
                    this.f4291h = this.c.array();
                    this.f4292i = this.c.arrayOffset();
                    return true;
                }
                this.g = false;
                this.j = zva.c.k(zva.g, this.c);
                this.f4291h = null;
                return true;
            case 1:
                this.e++;
                Iterator it2 = this.b;
                if (!it2.hasNext()) {
                    return false;
                }
                ByteBuffer byteBuffer2 = (ByteBuffer) it2.next();
                this.c = byteBuffer2;
                this.f = byteBuffer2.position();
                if (this.c.hasArray()) {
                    this.g = true;
                    this.f4291h = this.c.array();
                    this.f4292i = this.c.arrayOffset();
                    return true;
                }
                this.g = false;
                this.j = awa.b(this.c);
                this.f4291h = null;
                return true;
            default:
                this.e++;
                Iterator it3 = this.b;
                if (!it3.hasNext()) {
                    return false;
                }
                ByteBuffer byteBuffer3 = (ByteBuffer) it3.next();
                this.c = byteBuffer3;
                this.f = byteBuffer3.position();
                if (this.c.hasArray()) {
                    this.g = true;
                    this.f4291h = this.c.array();
                    this.f4292i = this.c.arrayOffset();
                    return true;
                }
                this.g = false;
                this.j = bwa.c.k(bwa.g, this.c);
                this.f4291h = null;
                return true;
        }
    }

    public final void h(int i2) {
        switch (this.a) {
            case 0:
                int i3 = this.f + i2;
                this.f = i3;
                if (i3 == this.c.limit()) {
                    d();
                }
                break;
            case 1:
                int i4 = this.f + i2;
                this.f = i4;
                if (i4 == this.c.limit()) {
                    d();
                }
                break;
            default:
                int i5 = this.f + i2;
                this.f = i5;
                if (i5 == this.c.limit()) {
                    d();
                }
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                if (this.e == this.d) {
                    return -1;
                }
                int iLimit = this.c.limit();
                int i4 = this.f;
                int i5 = iLimit - i4;
                if (i3 > i5) {
                    i3 = i5;
                }
                if (this.g) {
                    System.arraycopy(this.f4291h, i4 + this.f4292i, bArr, i2, i3);
                    h(i3);
                } else {
                    int iPosition = this.c.position();
                    this.c.position(this.f);
                    this.c.get(bArr, i2, i3);
                    this.c.position(iPosition);
                    h(i3);
                }
                return i3;
            case 1:
                if (this.e == this.d) {
                    return -1;
                }
                int iLimit2 = this.c.limit();
                int i6 = this.f;
                int i7 = iLimit2 - i6;
                if (i3 > i7) {
                    i3 = i7;
                }
                if (this.g) {
                    System.arraycopy(this.f4291h, i6 + this.f4292i, bArr, i2, i3);
                    h(i3);
                } else {
                    int iPosition2 = this.c.position();
                    this.c.position(this.f);
                    this.c.get(bArr, i2, i3);
                    this.c.position(iPosition2);
                    h(i3);
                }
                return i3;
            default:
                if (this.e == this.d) {
                    return -1;
                }
                int iLimit3 = this.c.limit();
                int i8 = this.f;
                int i9 = iLimit3 - i8;
                if (i3 > i9) {
                    i3 = i9;
                }
                if (this.g) {
                    System.arraycopy(this.f4291h, i8 + this.f4292i, bArr, i2, i3);
                    h(i3);
                } else {
                    int iPosition3 = this.c.position();
                    this.c.position(this.f);
                    this.c.get(bArr, i2, i3);
                    this.c.position(iPosition3);
                    h(i3);
                }
                return i3;
        }
    }

    public /* synthetic */ ug5(int i2) {
        this.a = i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        int iE;
        int iF;
        int iE2;
        switch (this.a) {
            case 0:
                if (this.e == this.d) {
                    return -1;
                }
                if (this.g) {
                    iE = this.f4291h[this.f + this.f4292i] & 255;
                    h(1);
                } else {
                    iE = zva.c.e(((long) this.f) + this.j) & 255;
                    h(1);
                }
                return iE;
            case 1:
                if (this.e == this.d) {
                    return -1;
                }
                if (this.g) {
                    iF = this.f4291h[this.f + this.f4292i] & 255;
                    h(1);
                } else {
                    iF = awa.c.f(((long) this.f) + this.j) & 255;
                    h(1);
                }
                return iF;
            default:
                if (this.e == this.d) {
                    return -1;
                }
                if (this.g) {
                    iE2 = this.f4291h[this.f + this.f4292i] & 255;
                    h(1);
                } else {
                    iE2 = bwa.c.e(((long) this.f) + this.j) & 255;
                    h(1);
                }
                return iE2;
        }
    }
}
