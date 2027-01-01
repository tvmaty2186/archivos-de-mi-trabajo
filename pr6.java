package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pr6 extends t56 implements el5 {
    public final l1 c;
    public Object d;

    public pr6(l1 l1Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.c = l1Var;
        this.d = obj2;
    }

    @Override // defpackage.t56, java.util.Map.Entry
    public final Object getValue() {
        return this.d;
    }

    @Override // defpackage.t56, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.d;
        this.d = obj;
        gp7 gp7Var = (gp7) this.c.b;
        fp7 fp7Var = gp7Var.d;
        Object obj3 = this.a;
        if (!fp7Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = gp7Var.c;
        if (!z) {
            fp7Var.put(obj3, obj);
        } else {
            if (!z) {
                gha.e();
                return null;
            }
            qka qkaVar = gp7Var.a[gp7Var.b];
            Object obj4 = qkaVar.a[qkaVar.c];
            fp7Var.put(obj3, obj);
            gp7Var.c(obj4 != null ? obj4.hashCode() : 0, fp7Var.c, obj4, 0);
        }
        gp7Var.g = fp7Var.e;
        return obj2;
    }
}
