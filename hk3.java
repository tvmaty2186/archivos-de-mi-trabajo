package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hk3 extends c49 {
    public final HashMap e = new HashMap();

    @Override // defpackage.c49
    public final z39 b(Object obj) {
        return (z39) this.e.get(obj);
    }

    @Override // defpackage.c49
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.e.remove(obj);
        return objC;
    }

    @Override // defpackage.c49
    public final Object putIfAbsent(Object obj, Object obj2) {
        z39 z39VarB = b(obj);
        if (z39VarB != null) {
            return z39VarB.b;
        }
        z39 z39Var = new z39(obj, obj2);
        this.d++;
        z39 z39Var2 = this.b;
        if (z39Var2 == null) {
            this.a = z39Var;
            this.b = z39Var;
        } else {
            z39Var2.c = z39Var;
            z39Var.d = z39Var2;
            this.b = z39Var;
        }
        this.e.put(obj, z39Var);
        return null;
    }
}
