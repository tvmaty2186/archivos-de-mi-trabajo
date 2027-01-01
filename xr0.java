package defpackage;

import android.net.Uri;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xr0 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final pz2 e;
    public final vr0 f;
    public final long g;

    public xr0(pz2 pz2Var, vr0 vr0Var, long j) {
        this.e = pz2Var;
        this.f = vr0Var;
        this.g = j;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[EDGE_INSN: B:15:0x0039->B:40:0x0088 BREAK  A[LOOP:0: B:34:0x0077->B:38:0x0084]] */
    public final void a() {
        File fileI;
        boolean z;
        pz2 pz2Var = this.e;
        Uri uri = pz2Var.d;
        this.b = !uri.getScheme().equals("content") ? (fileI = pz2Var.i()) == null || !fileI.exists() : jx6.u(uri) <= 0;
        vr0 vr0Var = this.f;
        int size = vr0Var.g.size();
        if (size > 0 && !vr0Var.f4408i && vr0Var.c() != null) {
            if (!vr0Var.c().equals(pz2Var.i()) || vr0Var.c().length() > vr0Var.d()) {
                z = false;
                break;
            }
            long j = this.g;
            if (j > 0 && vr0Var.d() != j) {
                z = false;
                break;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = true;
                    break;
                } else {
                    if (vr0Var.b(i2).b <= 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.c = z;
        fd7.c().g.getClass();
        this.d = true;
        this.a = (this.c && this.b) ? false : true;
    }

    public final ResumeFailedCause b() {
        if (!this.c) {
            return ResumeFailedCause.INFO_DIRTY;
        }
        if (!this.b) {
            return ResumeFailedCause.FILE_NOT_EXIST;
        }
        if (!this.d) {
            return ResumeFailedCause.OUTPUT_STREAM_NOT_SUPPORT;
        }
        throw new IllegalStateException("No cause find with dirty: " + this.a);
    }

    public final String toString() {
        return "fileExist[" + this.b + "] infoRight[" + this.c + "] outputStreamSupport[" + this.d + "] " + super.toString();
    }
}
