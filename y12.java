package defpackage;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y12 extends md0 {
    public f22 e;
    public byte[] f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4605h;

    @Override // defpackage.c22
    public final long b(f22 f22Var) throws DataSourceException, ParserException {
        e();
        this.e = f22Var;
        Uri uri = f22Var.a;
        long j = f22Var.f;
        String scheme = uri.getScheme();
        jna.c("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i2 = iya.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uri, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f = URLDecoder.decode(str, w51.a.name()).getBytes(w51.c);
        }
        long j2 = f22Var.e;
        byte[] bArr = this.f;
        if (j2 > bArr.length) {
            this.f = null;
            throw new DataSourceException(2008);
        }
        int i3 = (int) j2;
        this.g = i3;
        int length = bArr.length - i3;
        this.f4605h = length;
        if (j != -1) {
            this.f4605h = (int) Math.min(length, j);
        }
        f(f22Var);
        return j != -1 ? j : this.f4605h;
    }

    @Override // defpackage.c22
    public final void close() {
        if (this.f != null) {
            this.f = null;
            d();
        }
        this.e = null;
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        f22 f22Var = this.e;
        if (f22Var != null) {
            return f22Var.a;
        }
        return null;
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f4605h;
        if (i4 == 0) {
            return -1;
        }
        int iMin = Math.min(i3, i4);
        byte[] bArr2 = this.f;
        int i5 = iya.a;
        System.arraycopy(bArr2, this.g, bArr, i2, iMin);
        this.g += iMin;
        this.f4605h -= iMin;
        c(iMin);
        return iMin;
    }
}
