package defpackage;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ow8 {
    public static final jd7 a;

    static {
        id7 id7Var = new id7();
        ax0 ax0Var = new ax0(4);
        ArrayList arrayList = id7Var.c;
        arrayList.add(ax0Var);
        arrayList.add(new ax0(1));
        a = new jd7(id7Var);
    }

    public static Object a(ou8 ou8Var, uw8 uw8Var, Function1 function1) {
        uw8Var.getClass();
        fx8 fx8VarExecute = c(ou8Var, uw8Var).execute();
        try {
            Object objInvoke = function1.invoke(fx8VarExecute);
            l8c.b(fx8VarExecute, null);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(fx8VarExecute, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object b(ou8 ou8Var, uw8 uw8Var, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            int i3 = 0;
            uw8Var = new uw8(i3, i3, i3, 31);
        }
        return a(ou8Var, uw8Var, function1);
    }

    public static RealCall c(ou8 ou8Var, uw8 uw8Var) {
        uw8Var.getClass();
        mu8 mu8VarB = ou8Var.b();
        mu8VarB.g(uw8.class, uw8Var);
        ou8 ou8VarB = mu8VarB.b();
        jd7 jd7Var = a;
        jd7Var.getClass();
        RealCall realCall = new RealCall(jd7Var, ou8VarB, false);
        Integer num = uw8Var.e;
        if (num != null) {
            realCall.timeout().timeout(num.intValue(), TimeUnit.SECONDS);
        }
        return realCall;
    }
}
