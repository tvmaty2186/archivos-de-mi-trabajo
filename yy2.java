package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.LinkedHashSet;
import java.util.Map;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yy2 implements my2, ky2 {
    public final /* synthetic */ int a;
    public final jd7 b;
    public final mu8 c;
    public ou8 d;
    public fx8 e;

    public yy2(jd7 jd7Var, String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                jd7Var.getClass();
                str.getClass();
                mu8 mu8Var = new mu8();
                mu8Var.h(str);
                this.b = jd7Var;
                this.c = mu8Var;
                break;
            default:
                mu8 mu8Var2 = new mu8();
                mu8Var2.h(str);
                this.b = jd7Var;
                this.c = mu8Var2;
                break;
        }
    }

    @Override // defpackage.ky2
    public final String a() {
        switch (this.a) {
            case 0:
                fx8 fx8Var = this.e;
                fx8 fx8Var2 = fx8Var.j;
                if (fx8Var2 != null && fx8Var.s() && n39.r(fx8Var2.d)) {
                    return this.e.a.a.f4393i;
                }
                return null;
            default:
                fx8 fx8Var3 = this.e;
                fx8Var3.getClass();
                fx8 fx8Var4 = fx8Var3.j;
                if (fx8Var4 == null) {
                    return null;
                }
                fx8 fx8Var5 = this.e;
                fx8Var5.getClass();
                if (!fx8Var5.s() || !n39.r(fx8Var4.d)) {
                    return null;
                }
                fx8 fx8Var6 = this.e;
                fx8Var6.getClass();
                return fx8Var6.a.a.f4393i;
        }
    }

    @Override // defpackage.my2
    public final boolean b() {
        switch (this.a) {
            case 0:
                this.c.f(null, "HEAD");
                break;
            default:
                this.c.f(null, "HEAD");
                break;
        }
        return true;
    }

    @Override // defpackage.my2
    public final Map d() {
        int i2 = this.a;
        mu8 mu8Var = this.c;
        switch (i2) {
            case 0:
                ou8 ou8Var = this.d;
                return ou8Var != null ? ou8Var.c.j() : mu8Var.b().c.j();
            default:
                ou8 ou8Var2 = this.d;
                return ou8Var2 != null ? ou8Var2.c.j() : mu8Var.b().c.j();
        }
    }

    @Override // defpackage.ky2
    public final Map e() {
        switch (this.a) {
            case 0:
                fx8 fx8Var = this.e;
                if (fx8Var == null) {
                    return null;
                }
                return fx8Var.f.j();
            default:
                fx8 fx8Var2 = this.e;
                if (fx8Var2 == null) {
                    return null;
                }
                return fx8Var2.f.j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    @Override // defpackage.my2
    public final ky2 execute() throws ProtocolException {
        m10 m10Var;
        int i2 = this.a;
        jd7 jd7Var = this.b;
        mu8 mu8Var = this.c;
        switch (i2) {
            case 0:
                ou8 ou8VarB = mu8Var.b();
                this.d = ou8VarB;
                this.e = jd7Var.a(ou8VarB).execute();
                return this;
            default:
                ou8 ou8VarB2 = mu8Var.b();
                vm4 vm4Var = ou8VarB2.a;
                String str = vm4Var.f4393i;
                if (jx6.L(str) != null) {
                    m10Var = null;
                } else {
                    String strH = jx6.h(str);
                    if (strH.length() == 0) {
                        m10Var = null;
                    } else {
                        m10Var = new m10(strH);
                    }
                }
                if (m10Var == null) {
                    throw new ProtocolException(jl5.h("download url rejected: ", jx6.L(vm4Var.f4393i)));
                }
                while (true) {
                    this.d = ou8VarB2;
                    jd7Var.getClass();
                    fx8 fx8VarExecute = new RealCall(jd7Var, ou8VarB2, false).execute();
                    if (!n39.r(fx8VarExecute.d)) {
                        this.e = fx8VarExecute;
                        return this;
                    }
                    String strC = fx8VarExecute.f.c(HttpHeaders.LOCATION);
                    if (strC == null) {
                        strC = null;
                    }
                    if (strC == null) {
                        this.e = fx8VarExecute;
                        return this;
                    }
                    vm4 vm4VarK = fx8VarExecute.a.a.k(strC);
                    if (vm4VarK == null) {
                        fx8VarExecute.close();
                        l57.v("redirect url invalid");
                        return null;
                    }
                    String str2 = vm4VarK.f4393i;
                    String strL = jx6.L(str2);
                    if (strL == null) {
                        if (m10Var.b >= 5) {
                            strL = "redirect_limit_exceeded";
                        } else {
                            String strH2 = jx6.h(str2);
                            if (strH2.length() == 0) {
                                strL = "redirect_url_invalid";
                            } else if (((LinkedHashSet) m10Var.c).add(strH2)) {
                                m10Var.b++;
                                strL = null;
                            } else {
                                strL = "redirect_loop_detected";
                            }
                        }
                    }
                    if (strL != null) {
                        fx8VarExecute.close();
                        throw new ProtocolException("redirect rejected: ".concat(strL));
                    }
                    fx8VarExecute.close();
                    mu8 mu8VarB = ou8VarB2.b();
                    mu8VarB.a = vm4VarK;
                    ou8VarB2 = mu8VarB.b();
                }
                break;
        }
    }

    @Override // defpackage.ky2
    public final int f() throws IOException {
        switch (this.a) {
            case 0:
                fx8 fx8Var = this.e;
                if (fx8Var != null) {
                    return fx8Var.d;
                }
                ho3.h("Please invoke execute first!");
                return 0;
            default:
                fx8 fx8Var2 = this.e;
                if (fx8Var2 != null) {
                    fx8Var2.getClass();
                    return fx8Var2.d;
                }
                ho3.h("Please invoke execute first!");
                return 0;
        }
    }

    @Override // defpackage.my2
    public final void g(String str, String str2) {
        int i2 = this.a;
        mu8 mu8Var = this.c;
        switch (i2) {
            case 0:
                mu8Var.a(str, str2);
                break;
            default:
                str.getClass();
                str2.getClass();
                mu8Var.a(str, str2);
                break;
        }
    }

    @Override // defpackage.ky2
    public final String h(String str) {
        String strC;
        String strC2;
        switch (this.a) {
            case 0:
                fx8 fx8Var = this.e;
                if (fx8Var == null || (strC = fx8Var.f.c(str)) == null) {
                    return null;
                }
                return strC;
            default:
                fx8 fx8Var2 = this.e;
                if (fx8Var2 == null || (strC2 = fx8Var2.f.c(str)) == null) {
                    return null;
                }
                return strC2;
        }
    }

    @Override // defpackage.ky2
    public final InputStream j() throws IOException {
        switch (this.a) {
            case 0:
                fx8 fx8Var = this.e;
                if (fx8Var == null) {
                    ho3.h("Please invoke execute first!");
                    return null;
                }
                kx8 kx8Var = fx8Var.g;
                if (kx8Var != null) {
                    return kx8Var.byteStream();
                }
                ho3.h("no body found on response!");
                return null;
            default:
                fx8 fx8Var2 = this.e;
                if (fx8Var2 == null) {
                    ho3.h("Please invoke execute first!");
                    return null;
                }
                fx8Var2.getClass();
                kx8 kx8Var2 = fx8Var2.g;
                if (kx8Var2 != null) {
                    return kx8Var2.byteStream();
                }
                ho3.h("no body found on response!");
                return null;
        }
    }

    @Override // defpackage.my2
    public final void release() {
        switch (this.a) {
            case 0:
                this.d = null;
                fx8 fx8Var = this.e;
                if (fx8Var != null) {
                    fx8Var.close();
                }
                this.e = null;
                break;
            default:
                this.d = null;
                fx8 fx8Var2 = this.e;
                if (fx8Var2 != null) {
                    fx8Var2.getClass();
                    fx8Var2.close();
                }
                this.e = null;
                break;
        }
    }
}
