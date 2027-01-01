package defpackage;

import com.newleaf.app.android.victor.config.ModuleConfig;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gy0 implements ey0 {
    public final jd7 a;

    public gy0(jd7 jd7Var) {
        this.a = jd7Var;
    }

    @Override // defpackage.ey0
    public final fy0 a(ou8 ou8Var) {
        ou8Var.getClass();
        boolean zEquals = ModuleConfig.STATIC.equals(ou8Var.c.c(ModuleConfig.REQUEST_TYPE));
        jd7 jd7Var = this.a;
        if (zEquals || !fy8.j.b) {
            return new RealCall(jd7Var, ou8Var, false);
        }
        vm4 vm4VarB = b(ou8Var);
        mu8 mu8VarB = ou8Var.b();
        mu8VarB.a = vm4VarB;
        return new RealCall(jd7Var, mu8VarB.b(), false);
    }

    public abstract vm4 b(ou8 ou8Var);
}
