package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ou8 {
    public final vm4 a;
    public final String b;
    public final zh4 c;
    public final tu8 d;
    public final Map e;
    public lx0 f;

    public ou8(vm4 vm4Var, String str, zh4 zh4Var, tu8 tu8Var, Map map) {
        vm4Var.getClass();
        str.getClass();
        map.getClass();
        this.a = vm4Var;
        this.b = str;
        this.c = zh4Var;
        this.d = tu8Var;
        this.e = map;
    }

    public final lx0 a() {
        lx0 lx0Var = this.f;
        if (lx0Var != null) {
            return lx0Var;
        }
        lx0 lx0Var2 = lx0.n;
        lx0 lx0VarH = xz8.H(this.c);
        this.f = lx0VarH;
        return lx0VarH;
    }

    public final mu8 b() {
        mu8 mu8Var = new mu8();
        mu8Var.e = new LinkedHashMap();
        mu8Var.a = this.a;
        mu8Var.b = this.b;
        mu8Var.d = this.d;
        Map map = this.e;
        mu8Var.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        mu8Var.c = this.c.i();
        return mu8Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        zh4 zh4Var = this.c;
        if (zh4Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = zh4Var.iterator();
            int i2 = 0;
            while (true) {
                f1 f1Var = (f1) it;
                if (!f1Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = f1Var.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                Pair pair = (Pair) next;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i2 = i3;
            }
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
