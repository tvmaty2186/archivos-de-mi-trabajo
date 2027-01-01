package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class qu8 extends tu8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ cg6 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qu8(cg6 cg6Var, Object obj, int i2) {
        this.c = i2;
        this.d = cg6Var;
        this.e = obj;
    }

    @Override // defpackage.tu8
    public final long contentLength() {
        int i2 = this.c;
        Object obj = this.e;
        switch (i2) {
            case 0:
                return ((File) obj).length();
            case 1:
                return ((ByteString) obj).size();
            default:
                try {
                    return ((InputStream) obj).available();
                } catch (IOException unused) {
                    return 0L;
                }
        }
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        switch (this.c) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.d;
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) {
        int i2 = this.c;
        Object obj = this.e;
        kt0Var.getClass();
        switch (i2) {
            case 0:
                z00 z00VarS = sa2.S((File) obj);
                try {
                    kt0Var.j(z00VarS);
                    z00VarS.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(z00VarS, th);
                        throw th2;
                    }
                }
            case 1:
                kt0Var.J((ByteString) obj);
                return;
            default:
                z00 z00VarT = null;
                try {
                    z00VarT = sa2.T((InputStream) obj);
                    kt0Var.j(z00VarT);
                    try {
                        z00VarT.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th3) {
                    if (z00VarT != null) {
                        try {
                            z00VarT.close();
                            break;
                        } catch (RuntimeException e2) {
                            throw e2;
                        } catch (Exception unused2) {
                        }
                    }
                    throw th3;
                }
        }
    }
}
