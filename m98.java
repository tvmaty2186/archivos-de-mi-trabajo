package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class m98 extends FilterOutputStream {
    public long a;
    public final /* synthetic */ n98 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m98(n98 n98Var, OutputStream outputStream) {
        super(outputStream);
        this.b = n98Var;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        super.write(bArr, i2, i3);
        long j = this.a + ((long) i3);
        this.a = j;
        n98 n98Var = this.b;
        long jContentLength = n98Var.contentLength();
        n98Var.d.a(j, jContentLength, j == jContentLength);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i2) throws IOException {
        super.write(i2);
        long j = this.a + 1;
        this.a = j;
        n98 n98Var = this.b;
        long jContentLength = n98Var.contentLength();
        n98Var.d.a(j, jContentLength, j == jContentLength);
    }
}
