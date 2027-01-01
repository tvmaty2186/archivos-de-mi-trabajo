package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.ResumeFailedException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hy0 implements p35 {
    public final /* synthetic */ int a;

    public /* synthetic */ hy0(int i2) {
        this.a = i2;
    }

    @Override // defpackage.p35
    public final ky2 a(jy2 jy2Var) throws IOException {
        switch (this.a) {
            case 0:
                fd7.c().f.c(jy2Var.b);
                fd7.c().f.b();
                return jy2Var.c().execute();
            default:
                vr0 vr0Var = jy2Var.c;
                hy2 hy2Var = jy2Var.d;
                my2 my2VarC = jy2Var.c();
                pz2 pz2Var = jy2Var.b;
                pz2Var.getClass();
                my2VarC.g("User-Agent", "OkDownload/2.5.2");
                int i2 = jy2Var.a;
                co0 co0VarB = vr0Var.b(i2);
                if (co0VarB == null) {
                    ho3.h(dv9.h("No block-info found on ", i2));
                    return null;
                }
                long j = co0VarB.a;
                AtomicLong atomicLong = co0VarB.c;
                StringBuilder sbN = js1.n("bytes=" + (atomicLong.get() + j) + "-");
                sbN.append((j + co0VarB.b) - 1);
                my2VarC.g("Range", sbN.toString());
                atomicLong.get();
                atomicLong.get();
                String str = vr0Var.c;
                if (!jx6.z(str)) {
                    my2VarC.g("If-Match", str);
                }
                if (hy2Var.c()) {
                    throw InterruptException.SIGNAL;
                }
                ((ny0) fd7.c().b.a).a(pz2Var, i2, my2VarC.d());
                ky2 ky2VarD = jy2Var.d();
                if (hy2Var.c()) {
                    throw InterruptException.SIGNAL;
                }
                Map mapE = ky2VarD.e();
                if (mapE == null) {
                    mapE = new HashMap();
                }
                ((ny0) fd7.c().b.a).i(i2, ky2VarD.f(), pz2Var, mapE);
                fd7.c().f.getClass();
                co0 co0VarB2 = vr0Var.b(i2);
                int iF = ky2VarD.f();
                String strH = ky2VarD.h("Etag");
                mz2 mz2Var = fd7.c().f;
                AtomicLong atomicLong2 = co0VarB2.c;
                boolean z = atomicLong2.get() != 0;
                mz2Var.getClass();
                ResumeFailedCause resumeFailedCauseA = mz2.a(iF, z, vr0Var, strH);
                if (resumeFailedCauseA != null) {
                    throw new ResumeFailedException(resumeFailedCauseA);
                }
                mz2 mz2Var2 = fd7.c().f;
                boolean z2 = atomicLong2.get() != 0;
                mz2Var2.getClass();
                if ((iF != 206 && iF != 200) || (iF == 200 && z2)) {
                    throw new ServerCanceledException(iF, atomicLong2.get());
                }
                String strH2 = ky2VarD.h(HttpHeaders.CONTENT_LENGTH);
                long j2 = -1;
                if (strH2 == null || strH2.length() == 0) {
                    String strH3 = ky2VarD.h("Content-Range");
                    if (strH3 != null && strH3.length() != 0) {
                        try {
                            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(strH3);
                            if (matcher.find()) {
                                j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                            }
                        } catch (Exception e) {
                            e.toString();
                        }
                    }
                } else {
                    try {
                        j2 = Long.parseLong(strH2);
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
                jy2Var.f3444i = j2;
                return ky2VarD;
        }
    }
}
