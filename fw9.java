package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fw9 implements b22 {
    public final b22 a;
    public long b;
    public Uri c;
    public Map d;

    public fw9(b22 b22Var) {
        b22Var.getClass();
        this.a = b22Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // defpackage.b22
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.b22
    public final void d(m62 m62Var) {
        m62Var.getClass();
        this.a.d(m62Var);
    }

    @Override // defpackage.b22
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) {
        b22 b22Var = this.a;
        this.c = e22Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return b22Var.j(e22Var);
        } finally {
            Uri uri = b22Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = b22Var.getResponseHeaders();
        }
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.a.read(bArr, i2, i3);
        if (i4 != -1) {
            this.b += (long) i4;
        }
        return i4;
    }
}
