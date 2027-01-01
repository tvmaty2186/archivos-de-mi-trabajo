package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gw9 implements c22 {
    public final c22 a;
    public long b;
    public Uri c;
    public Map d;

    public gw9(c22 c22Var) {
        c22Var.getClass();
        this.a = c22Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // defpackage.c22
    public final long b(f22 f22Var) {
        this.c = f22Var.a;
        this.d = Collections.EMPTY_MAP;
        c22 c22Var = this.a;
        long jB = c22Var.b(f22Var);
        Uri uri = c22Var.getUri();
        uri.getClass();
        this.c = uri;
        this.d = c22Var.getResponseHeaders();
        return jB;
    }

    @Override // defpackage.c22
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.c22
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.c22
    public final void i(n62 n62Var) {
        n62Var.getClass();
        this.a.i(n62Var);
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.a.read(bArr, i2, i3);
        if (i4 != -1) {
            this.b += (long) i4;
        }
        return i4;
    }
}
