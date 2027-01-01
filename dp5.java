package defpackage;

import androidx.compose.ui.layout.a;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dp5 {
    public final e a;
    public boolean c;
    public boolean d;
    public boolean e;
    public e f;
    public boolean b = true;
    public final HashMap g = new HashMap();

    public dp5(e eVar) {
        this.a = eVar;
    }

    public static final void b(dp5 dp5Var, lj ljVar, int i2, f fVar) {
        HashMap map;
        float f = i2;
        long jC = lu0.c(f, f);
        while (true) {
            jC = fVar.l0(jC);
            fVar = fVar.f;
            fVar.getClass();
            e eVar = dp5Var.a;
            map = dp5Var.g;
            if (fVar.equals(eVar.B)) {
                break;
            } else if (((Map) fVar.P().e).containsKey(ljVar)) {
                float fO = fVar.O(ljVar);
                jC = lu0.c(fO, fO);
            }
        }
        int iC = ljVar instanceof qk4 ? m96.c(vc7.c(jC)) : m96.c(vc7.b(jC));
        if (map.containsKey(ljVar)) {
            int iIntValue = ((Number) b.e(ljVar, map)).intValue();
            qk4 qk4Var = a.a;
            ljVar.getClass();
            iC = ((Number) ljVar.a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iC))).intValue();
        }
        map.put(ljVar, Integer.valueOf(iC));
    }

    public final boolean a() {
        return this.c || this.d || this.e;
    }

    public final void c() {
        dp5 dp5Var;
        dp5 dp5Var2;
        boolean zA = a();
        e eVar = this.a;
        if (!zA) {
            e eVarJ = eVar.j();
            if (eVarJ == null) {
                return;
            }
            eVar = eVarJ.s.f;
            if (eVar == null || !eVar.s.a()) {
                e eVar2 = this.f;
                if (eVar2 == null || eVar2.s.a()) {
                    return;
                }
                e eVarJ2 = eVar2.j();
                if (eVarJ2 != null && (dp5Var2 = eVarJ2.s) != null) {
                    dp5Var2.c();
                }
                e eVarJ3 = eVar2.j();
                eVar = (eVarJ3 == null || (dp5Var = eVarJ3.s) == null) ? null : dp5Var.f;
            }
        }
        this.f = eVar;
    }
}
