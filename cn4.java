package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cn4 extends FilterInputStream {
    public final /* synthetic */ int a = 1;
    public final Object b;

    /* JADX WARN: Illegal instructions before constructor call */
    public cn4(HttpURLConnection httpURLConnection) {
        InputStream errorStream;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        super(errorStream);
        this.b = httpURLConnection;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.a) {
            case 0:
                super.close();
                ((HttpURLConnection) this.b).disconnect();
                break;
            default:
                ((iz5) this.b).close();
                super.close();
                break;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        switch (this.a) {
            case 1:
                int i4 = super.read(bArr, i2, i3);
                if (i4 > 0) {
                    ((iz5) this.b).write(bArr, i2, i4);
                }
                return i4;
            default:
                return super.read(bArr, i2, i3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn4(FilterInputStream filterInputStream, Logger logger, int i2) {
        super(filterInputStream);
        Level level = Level.CONFIG;
        this.b = new iz5(logger, i2);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        switch (this.a) {
            case 1:
                int i2 = super.read();
                ((iz5) this.b).write(i2);
                return i2;
            default:
                return super.read();
        }
    }
}
