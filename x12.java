package defpackage;

import android.net.Uri;
import android.util.Base64;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.datasource.DataSourceException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x12 extends ld0 {
    public e22 e;
    public byte[] f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4533h;

    @Override // defpackage.b22
    public final void close() {
        if (this.f != null) {
            this.f = null;
            c();
        }
        this.e = null;
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        e22 e22Var = this.e;
        if (e22Var != null) {
            return e22Var.a;
        }
        return null;
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) throws DataSourceException, ParserException {
        e();
        this.e = e22Var;
        Uri uri = e22Var.a;
        long j = e22Var.f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        bxb.g("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i2 = jya.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j2 = e22Var.e;
        byte[] bArr = this.f;
        if (j2 > bArr.length) {
            this.f = null;
            throw new DataSourceException(2008);
        }
        int i3 = (int) j2;
        this.g = i3;
        int length = bArr.length - i3;
        this.f4533h = length;
        if (j != -1) {
            this.f4533h = (int) Math.min(length, j);
        }
        f(e22Var);
        return j != -1 ? j : this.f4533h;
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f4533h;
        if (i4 == 0) {
            return -1;
        }
        int iMin = Math.min(i3, i4);
        byte[] bArr2 = this.f;
        int i5 = jya.a;
        System.arraycopy(bArr2, this.g, bArr, i2, iMin);
        this.g += iMin;
        this.f4533h -= iMin;
        b(iMin);
        return iMin;
    }
}
