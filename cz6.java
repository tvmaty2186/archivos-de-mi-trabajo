package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cz6 extends FilterInputStream {
    public long a;
    public final /* synthetic */ rha b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz6(rha rhaVar, InputStream inputStream) {
        super(inputStream);
        this.b = rhaVar;
        this.a = 0L;
    }

    public final void d() throws IOException {
        String headerField = ((HttpURLConnection) this.b.d).getHeaderField(HttpHeaders.CONTENT_LENGTH);
        long j = headerField == null ? -1L : Long.parseLong(headerField);
        if (j == -1) {
            return;
        }
        long j2 = this.a;
        if (j2 == 0 || j2 >= j) {
            return;
        }
        StringBuilder sb = new StringBuilder("Connection closed prematurely: bytesRead = ");
        sb.append(this.a);
        ho3.h(k5c.i(j, ", Content-Length = ", sb));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i2 = ((FilterInputStream) this).in.read();
        if (i2 == -1) {
            d();
            return i2;
        }
        this.a++;
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.a += jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = ((FilterInputStream) this).in.read(bArr, i2, i3);
        if (i4 == -1) {
            d();
            return i4;
        }
        this.a += (long) i4;
        return i4;
    }
}
