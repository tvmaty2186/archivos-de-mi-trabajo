package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class dka implements cka {
    public final Set a;
    public final y90 b;
    public final eka c;

    public dka(Set set, y90 y90Var, eka ekaVar) {
        this.a = set;
        this.b = y90Var;
        this.c = ekaVar;
    }

    public final kc1 a(String str, y83 y83Var, aja ajaVar) {
        Set set = this.a;
        if (set.contains(y83Var)) {
            return new kc1(this.b, str, y83Var, ajaVar, this.c);
        }
        m53.j("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{y83Var, set});
        return null;
    }
}
