package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.RetryException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wr0 implements p35, q35 {
    public static final Pattern a = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    @Override // defpackage.p35
    public final ky2 a(jy2 jy2Var) throws IOException {
        ky2 ky2VarD = jy2Var.d();
        vr0 vr0Var = jy2Var.c;
        if (jy2Var.d.c()) {
            throw InterruptException.SIGNAL;
        }
        ArrayList arrayList = vr0Var.g;
        ArrayList arrayList2 = vr0Var.g;
        if (arrayList.size() == 1 && !vr0Var.f4408i) {
            String strH = ky2VarD.h("Content-Range");
            long j = -1;
            if (!jx6.z(strH)) {
                Matcher matcher = a.matcher(strH);
                long j2 = matcher.find() ? Long.parseLong(matcher.group(1)) : -1L;
                if (j2 > 0) {
                    j = 1 + j2;
                }
            }
            if (j < 0) {
                String strH2 = ky2VarD.h(HttpHeaders.CONTENT_LENGTH);
                if (!jx6.z(strH2)) {
                    j = Long.parseLong(strH2);
                }
            }
            long jD = vr0Var.d();
            if (j > 0 && j != jD) {
                co0 co0VarB = vr0Var.b(0);
                boolean z = co0VarB.c.get() + co0VarB.a != 0;
                co0 co0Var = new co0(0L, j);
                arrayList2.clear();
                arrayList2.add(co0Var);
                if (z) {
                    throw new RetryException("Discard breakpoint because of on this special case, we have to download from beginning");
                }
                ((ny0) fd7.c().b.a).g(jy2Var.b, vr0Var, ResumeFailedCause.CONTENT_LENGTH_CHANGED);
            }
        }
        try {
            if (jy2Var.n.e(vr0Var)) {
                return ky2VarD;
            }
            throw new IOException("Update store failed!");
        } catch (Exception e) {
            throw new IOException("Update store failed!", e);
        }
    }

    @Override // defpackage.q35
    public final long b(jy2 jy2Var) throws IOException {
        long j = jy2Var.f3444i;
        int i2 = jy2Var.a;
        boolean z = j != -1;
        gq6 gq6VarB = jy2Var.d.b();
        long j2 = 0;
        while (true) {
            try {
                if (jy2Var.f3443h == jy2Var.f.size()) {
                    jy2Var.f3443h--;
                }
                long jE = jy2Var.e();
                if (jE == -1) {
                    break;
                }
                j2 += jE;
            } catch (Throwable th) {
                jy2Var.a();
                if (!jy2Var.d.d) {
                    gq6VarB.b(i2);
                }
                throw th;
            }
        }
        jy2Var.a();
        if (!jy2Var.d.d) {
            gq6VarB.b(i2);
        }
        if (z) {
            co0 co0VarB = gq6VarB.f2884i.b(i2);
            long j3 = co0VarB.c.get();
            long j4 = co0VarB.b;
            if (j3 != j4) {
                StringBuilder sb = new StringBuilder("The current offset on block-info isn't update correct, ");
                sb.append(co0VarB.c.get());
                sb.append(" != ");
                sb.append(j4);
                ho3.h(jl5.j(sb, " on ", i2));
                return 0L;
            }
            if (j2 != j) {
                StringBuilder sbR = ij6.r(j2, "Fetch-length isn't equal to the response content-length, ", "!= ");
                sbR.append(j);
                throw new IOException(sbR.toString());
            }
        }
        return j2;
    }
}
