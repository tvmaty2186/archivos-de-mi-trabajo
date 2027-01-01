package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class cq1 {
    public static final Logger c = Logger.getLogger(cq1.class.getName());
    public static final cq1 d = new cq1(null, new gb6((Object) null));
    public final gb6 a;
    public final int b;

    public cq1(cq1 cq1Var, gb6 gb6Var) {
        this.a = gb6Var;
        int i2 = cq1Var == null ? 0 : cq1Var.b + 1;
        this.b = i2;
        if (i2 == 1000) {
            c.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }
}
