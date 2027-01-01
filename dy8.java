package defpackage;

import android.os.SystemClock;
import com.newleaf.app.android.victor.net.HttpException;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class dy8 implements r35 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fy8 b;

    public /* synthetic */ dy8(fy8 fy8Var, int i2) {
        this.a = i2;
        this.b = fy8Var;
    }

    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) throws TimeOutException {
        fx8 fx8VarProceed;
        int i2 = this.a;
        fy8 fy8Var = this.b;
        switch (i2) {
            case 0:
                ou8 ou8VarRequest = n35Var.request();
                vm4 vm4Var = ou8VarRequest.a;
                String str = vm4Var.f4393i;
                if ("/api/ms/user/authorizeNewProduct".equals(vm4Var.b())) {
                    return n35Var.proceed(ou8VarRequest);
                }
                boolean zContains = str.contains("resumeSubscriptionPause");
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (zContains) {
                    n35 n35VarWithWriteTimeout = n35Var.withConnectTimeout(15, timeUnit).withReadTimeout(15, timeUnit).withWriteTimeout(15, timeUnit);
                    n35VarWithWriteTimeout.call().timeout().timeout(15L, timeUnit);
                    return n35VarWithWriteTimeout.proceed(ou8VarRequest);
                }
                if (str.contains("createOrder")) {
                    return n35Var.withConnectTimeout(15, timeUnit).withReadTimeout(15, timeUnit).withWriteTimeout(15, timeUnit).proceed(ou8VarRequest);
                }
                int i3 = 0;
                fx8 fx8VarProceed2 = null;
                if (str.contains("checkOrder")) {
                    n35 n35VarWithWriteTimeout2 = n35Var.withConnectTimeout(15, timeUnit).withReadTimeout(15, timeUnit).withWriteTimeout(15, timeUnit);
                    Exception e = null;
                    while (true) {
                        if (i3 >= 3) {
                            fx8VarProceed = null;
                            break;
                        }
                        try {
                            fx8VarProceed = n35VarWithWriteTimeout2.proceed(fy8.b(fy8Var, ou8VarRequest, i3));
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            i3++;
                            try {
                                Thread.sleep(3000L);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    if (fx8VarProceed != null) {
                        return fx8VarProceed;
                    }
                    if (e != null) {
                        fy8.a(fy8Var, ou8VarRequest, e);
                    }
                    throw new TimeOutException();
                }
                Exception e4 = null;
                while (true) {
                    fy8 fy8Var2 = fy8.j;
                    if (i3 > 1) {
                        break;
                    }
                    try {
                        fx8VarProceed2 = ("/dt/api/event/log".equals(vm4Var.b()) || "/v2/dt/api/event/log".equals(vm4Var.b())) ? n35Var.proceed(ou8VarRequest) : n35Var.proceed(fy8.b(fy8Var, ou8VarRequest, i3));
                        break;
                    } catch (Exception e5) {
                        e4 = e5;
                        i3++;
                        fy8 fy8Var3 = fy8.j;
                        if (i3 <= 1) {
                            SystemClock.sleep(1000L);
                        }
                    }
                }
                if (fx8VarProceed2 == null) {
                    if (e4 != null) {
                        fy8.a(fy8Var, ou8VarRequest, e4);
                        String str2 = ji1.v() ? "-1" : "-2";
                        c cVar = lt8.a;
                        String string = e4.toString();
                        cVar.getClass();
                        c.s(cVar, str2, string, str, "", "", 0, 0, "", "", null, 512);
                    }
                    throw new TimeOutException();
                }
                return fx8VarProceed2;
            default:
                ou8 ou8VarRequest2 = n35Var.request();
                fx8 fx8VarProceed3 = n35Var.proceed(ou8VarRequest2);
                String str3 = ou8VarRequest2.a.f4393i;
                if (fx8VarProceed3.s()) {
                    fy8Var.f2813h.execute(new fr7(20, this, ou8VarRequest2.a.d));
                } else if (fx8VarProceed3.m() == 403 || fx8VarProceed3.m() >= 500) {
                    fy8.a(fy8Var, ou8VarRequest2, new HttpException(fx8VarProceed3));
                }
                if (fx8VarProceed3.m() != 200) {
                    c cVar2 = lt8.a;
                    String str4 = fx8VarProceed3.m() + "";
                    String strU = fx8VarProceed3.U();
                    cVar2.getClass();
                    c.s(cVar2, str4, strU, str3, "", "", 0, 0, "", "", null, 512);
                }
                return fx8VarProceed3;
        }
    }
}
