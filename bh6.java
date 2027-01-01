package defpackage;

import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream$InvalidStreamException;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bh6 extends OutputStream {
    public final vg6 a;
    public u62 b;
    public int c;

    public bh6(vg6 vg6Var, int i2) {
        if (i2 <= 0) {
            j2b.h("Check failed.");
            throw null;
        }
        this.a = vg6Var;
        this.c = 0;
        this.b = u62.Z(vg6Var.get(i2), vg6Var, u62.f);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u62.p(this.b);
        this.b = null;
        this.c = -1;
        d();
    }

    public final void d() throws Throwable {
        try {
            super.close();
        } catch (IOException e) {
            c94.y(e);
            throw null;
        }
    }

    public final zg6 h() {
        if (!u62.U(this.b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        u62 u62Var = this.b;
        if (u62Var != null) {
            return new zg6(u62Var, this.c);
        }
        j2b.h("Required value was null.");
        return null;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i2 < 0 || i3 < 0 || i2 + i3 > bArr.length) {
            StringBuilder sbM = jl5.m(bArr.length, i2, "length=", "; regionStart=", "; regionLength=");
            sbM.append(i3);
            throw new ArrayIndexOutOfBoundsException(sbM.toString());
        }
        if (!u62.U(this.b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        int i4 = this.c + i3;
        if (!u62.U(this.b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        u62 u62Var = this.b;
        if (u62Var == null) {
            j2b.h("Required value was null.");
            return;
        }
        if (i4 > ((ug6) u62Var.r()).getSize()) {
            vg6 vg6Var = this.a;
            Object obj = vg6Var.get(i4);
            obj.getClass();
            ug6 ug6Var = (ug6) obj;
            u62 u62Var2 = this.b;
            if (u62Var2 == null) {
                j2b.h("Required value was null.");
                return;
            }
            ((ug6) u62Var2.r()).k(ug6Var, this.c);
            u62 u62Var3 = this.b;
            u62Var3.getClass();
            u62Var3.close();
            this.b = u62.Z(ug6Var, vg6Var, u62.f);
        }
        u62 u62Var4 = this.b;
        if (u62Var4 == null) {
            j2b.h("Required value was null.");
        } else {
            ((ug6) u62Var4.r()).i(this.c, i2, i3, bArr);
            this.c += i3;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        write(new byte[]{(byte) i2});
    }
}
