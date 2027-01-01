package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yr0 {
    public boolean a;
    public boolean b;
    public ResumeFailedCause c;
    public long d;
    public final pz2 e;
    public final vr0 f;

    public yr0(pz2 pz2Var, vr0 vr0Var) {
        this.e = pz2Var;
        this.f = vr0Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e2  */
    public final void a() {
        long j;
        long j2;
        String strH;
        String strH2;
        boolean z;
        byte[] bArrDigest;
        long j3;
        mz2 mz2Var = fd7.c().f;
        pz2 pz2Var = this.e;
        vr0 vr0Var = this.f;
        an1 an1Var = new an1();
        fd7.c().f.c(pz2Var);
        fd7.c().f.b();
        my2 my2VarA = fd7.c().d.a(pz2Var.c);
        try {
            if (!jx6.z(vr0Var.c)) {
                my2VarA.g("If-Match", vr0Var.c);
            }
            my2VarA.g("Range", "bytes=0-0");
            ny0 ny0Var = (ny0) fd7.c().b.a;
            ny0Var.e(pz2Var, my2VarA.d());
            ky2 ky2VarExecute = my2VarA.execute();
            pz2Var.v = ky2VarExecute.a();
            an1Var.e = ky2VarExecute.f();
            an1Var.a = ky2VarExecute.f() == 206 ? true : "bytes".equals(ky2VarExecute.h("Accept-Ranges"));
            String strH3 = ky2VarExecute.h("Content-Range");
            if (strH3 == null) {
                j2 = -1;
                j = -1;
            } else {
                j = -1;
                String[] strArrSplit = strH3.split("/");
                if (strArrSplit.length >= 2) {
                    try {
                        j2 = Long.parseLong(strArrSplit[1]);
                    } catch (NumberFormatException unused) {
                        j2 = -1;
                    }
                } else {
                    j2 = -1;
                }
            }
            if (j2 == j) {
                String strH4 = ky2VarExecute.h("Transfer-Encoding");
                if (strH4 != null) {
                    strH4.equals("chunked");
                }
                j2 = j;
            }
            an1Var.b = j2;
            an1Var.c = ky2VarExecute.h("Etag");
            an1Var.d = an1.a(ky2VarExecute);
            Map mapE = ky2VarExecute.e();
            if (mapE == null) {
                mapE = new HashMap();
            }
            ny0Var.l(pz2Var, an1Var.e, mapE);
            if (an1Var.b == j && ((strH = ky2VarExecute.h("Content-Range")) == null || strH.length() <= 0)) {
                String strH5 = ky2VarExecute.h("Transfer-Encoding");
                if ((strH5 != null && strH5.equals("chunked")) || (strH2 = ky2VarExecute.h(HttpHeaders.CONTENT_LENGTH)) == null || strH2.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            my2VarA.release();
            if (z) {
                my2 my2VarA2 = fd7.c().d.a(pz2Var.c);
                ny0 ny0Var2 = (ny0) fd7.c().b.a;
                try {
                    my2VarA2.b();
                    ny0Var2.e(pz2Var, my2VarA2.d());
                    ky2 ky2VarExecute2 = my2VarA2.execute();
                    ny0Var2.l(pz2Var, ky2VarExecute2.f(), ky2VarExecute2.e());
                    String strH6 = ky2VarExecute2.h(HttpHeaders.CONTENT_LENGTH);
                    if (strH6 == null) {
                        j3 = j;
                    } else {
                        try {
                            j3 = Long.parseLong(strH6);
                        } catch (NumberFormatException unused2) {
                            j3 = j;
                        }
                    }
                    an1Var.b = j3;
                    my2VarA2.release();
                } catch (Throwable th) {
                    my2VarA2.release();
                    throw th;
                }
            }
            boolean z2 = an1Var.a;
            long j4 = an1Var.b;
            boolean z3 = j4 == j;
            String str = an1Var.c;
            String str2 = an1Var.d;
            int i2 = an1Var.e;
            pz2 pz2Var2 = this.e;
            vr0 vr0Var2 = this.f;
            mz2Var.getClass();
            if (jx6.z(pz2Var2.r.a)) {
                if (jx6.z(str2)) {
                    String str3 = pz2Var2.c;
                    Matcher matcher = mz2.c.matcher(str3);
                    String string = null;
                    String strGroup = null;
                    while (matcher.find()) {
                        strGroup = matcher.group(1);
                    }
                    if (jx6.z(strGroup)) {
                        try {
                            bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(str3.getBytes(C.UTF8_NAME));
                        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused3) {
                            bArrDigest = null;
                        }
                        if (bArrDigest != null) {
                            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                            for (byte b : bArrDigest) {
                                int i3 = b & 255;
                                if (i3 < 16) {
                                    sb.append('0');
                                }
                                sb.append(Integer.toHexString(i3));
                            }
                            string = sb.toString();
                        }
                        str2 = string;
                    } else {
                        str2 = strGroup;
                    }
                    if (str2 == null) {
                        ho3.h("Can't find valid filename.");
                        return;
                    }
                }
                if (jx6.z(pz2Var2.r.a)) {
                    synchronized (pz2Var2) {
                        try {
                            if (jx6.z(pz2Var2.r.a)) {
                                pz2Var2.r.a = str2;
                                vr0Var2.f.a = str2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            vr0 vr0Var3 = this.f;
            vr0Var3.f4408i = z3;
            vr0Var3.c = str;
            if (fd7.c().a.h(this.e)) {
                throw FileBusyAfterRunException.SIGNAL;
            }
            ResumeFailedCause resumeFailedCauseA = mz2.a(i2, this.f.e() != 0, this.f, str);
            boolean z4 = resumeFailedCauseA == null;
            this.b = z4;
            this.c = resumeFailedCauseA;
            this.d = j4;
            this.a = z2;
            if (i2 == 416 && j4 >= 0 && z4) {
                return;
            }
            boolean z5 = this.f.e() != 0;
            if ((i2 != 206 && i2 != 200) || (i2 == 200 && z5)) {
                throw new ServerCanceledException(i2, this.f.e());
            }
        } catch (Throwable th3) {
            my2VarA.release();
            throw th3;
        }
    }

    public final String toString() {
        return "acceptRange[" + this.a + "] resumable[" + this.b + "] failedCause[" + this.c + "] instanceLength[" + this.d + "] " + super.toString();
    }
}
