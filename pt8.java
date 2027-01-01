package defpackage;

import android.os.SystemClock;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.SBUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pt8 implements r35 {
    public final /* synthetic */ int a;

    public /* synthetic */ pt8() {
        this.a = 2;
    }

    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) throws TimeOutException {
        switch (this.a) {
            case 0:
                n35Var.getClass();
                ou8 ou8VarRequest = n35Var.request();
                mu8 mu8VarB = ou8VarRequest.b();
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String strD = ji1.d();
                String str = (String) String.class.cast(ou8VarRequest.e.get(String.class));
                mu8VarB.a("X-API-Key", "rs-android-xzQJ6OF6AN3kZUfp");
                mu8VarB.a("X-Timestamp", strValueOf);
                mu8VarB.a("X-Nonce", strD);
                mu8VarB.a("Platform", "Android");
                String strB = ou8VarRequest.a.b();
                StringBuffer stringBuffer = new StringBuffer("api_key=rs-android-xzQJ6OF6AN3kZUfp&timestamp=");
                stringBuffer.append(strValueOf);
                stringBuffer.append("&nonce=");
                stringBuffer.append(strD);
                stringBuffer.append("&path=");
                stringBuffer.append(strB);
                stringBuffer.append("&body=");
                stringBuffer.append(str);
                String strSha256Encrypt = SBUtil.sha256Encrypt(stringBuffer.toString(), SBUtil.reportSignKey);
                strSha256Encrypt.getClass();
                mu8VarB.a("X-Signature", strSha256Encrypt);
                return n35Var.proceed(mu8VarB.b());
            case 1:
                n35Var.getClass();
                ou8 ou8VarRequest2 = n35Var.request();
                String str2 = ou8VarRequest2.a.f4393i;
                fx8 fx8VarProceed = null;
                int i2 = 0;
                Exception e = null;
                while (i2 <= 1) {
                    try {
                        fx8VarProceed = n35Var.proceed(ou8VarRequest2);
                        break;
                    } catch (Exception e2) {
                        e = e2;
                        i2++;
                        SystemClock.sleep(1500L);
                    }
                }
                if (fx8VarProceed != null) {
                    return fx8VarProceed;
                }
                if (e != null) {
                    String str3 = ji1.v() ? "-1" : "-2";
                    c cVar = lt8.a;
                    String string = e.toString();
                    cVar.getClass();
                    c.s(cVar, str3, string, str2, "", "", 0, 0, "", "", null, 512);
                }
                throw new TimeOutException();
            default:
                n35Var.getClass();
                ou8 ou8VarRequest3 = n35Var.request();
                fx8 fx8VarProceed2 = n35Var.proceed(ou8VarRequest3);
                String str4 = ou8VarRequest3.a.f4393i;
                if (fx8VarProceed2.s()) {
                    ou8VarRequest3.a.getClass();
                }
                int i3 = fx8VarProceed2.d;
                if (i3 != 200) {
                    c cVar2 = lt8.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    String string2 = sb.toString();
                    String str5 = fx8VarProceed2.c;
                    cVar2.getClass();
                    c.s(cVar2, string2, str5, str4, "", "", 0, 0, "", "", null, 512);
                }
                return fx8VarProceed2;
        }
    }

    public /* synthetic */ pt8(st8 st8Var, int i2) {
        this.a = i2;
    }
}
