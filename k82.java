package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k82 implements ik4 {
    public final /* synthetic */ m82 a;

    public k82(m82 m82Var) {
        this.a = m82Var;
    }

    @Override // defpackage.ik4
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // defpackage.ik4
    public final boolean e(Uri uri, m10 m10Var, boolean z) {
        l82 l82Var;
        m82 m82Var = this.a;
        HashMap map = m82Var.d;
        if (m82Var.l == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ek4 ek4Var = m82Var.j;
            int i2 = jya.a;
            List list = ek4Var.e;
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                l82 l82Var2 = (l82) map.get(((dk4) list.get(i4)).a);
                if (l82Var2 != null && jElapsedRealtime < l82Var2.f3544h) {
                    i3++;
                }
            }
            cw5 cw5Var = new cw5(1, 0, m82Var.j.e.size(), i3);
            m82Var.c.getClass();
            dw5 dw5VarD = mf9.d(cw5Var, m10Var);
            if (dw5VarD != null && dw5VarD.a == 2 && (l82Var = (l82) map.get(uri)) != null) {
                l82.a(l82Var, dw5VarD.b);
            }
        }
        return false;
    }
}
