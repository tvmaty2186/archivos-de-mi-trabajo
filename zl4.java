package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zl4 extends OutputStream {
    public final MessageDigest a;
    public boolean b;
    public byte[] c;

    public zl4(MessageDigest messageDigest) {
        this.a = messageDigest;
        messageDigest.reset();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c = this.a.digest();
        super.close();
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        if (this.b) {
            ho3.h("Stream has been already closed");
        } else {
            this.a.update((byte) i2);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        if (!this.b) {
            this.a.update(bArr, i2, i3);
        } else {
            ho3.h("Stream has been already closed");
        }
    }
}
