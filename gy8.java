package defpackage;

import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.RetryException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gy8 implements p35, q35 {
    @Override // defpackage.p35
    public final ky2 a(jy2 jy2Var) throws IOException {
        hy2 hy2Var = jy2Var.d;
        while (true) {
            try {
                if (hy2Var.c()) {
                    throw InterruptException.SIGNAL;
                }
                return jy2Var.d();
            } catch (IOException e) {
                if (!(e instanceof RetryException)) {
                    hy2Var.a(e);
                    hy2Var.b().t.add(Integer.valueOf(jy2Var.a));
                    throw e;
                }
                jy2Var.g = 1;
                jy2Var.f();
            }
        }
    }

    @Override // defpackage.q35
    public final long b(jy2 jy2Var) throws IOException {
        try {
            return jy2Var.e();
        } catch (IOException e) {
            jy2Var.d.a(e);
            throw e;
        }
    }
}
