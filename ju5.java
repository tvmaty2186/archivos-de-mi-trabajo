package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ju5 {
    public static g45 a(long j, Object obj) {
        o2 o2Var = (o2) ((g45) bwa.c.l(j, obj));
        if (o2Var.isModifiable()) {
            return o2Var;
        }
        int size = o2Var.size();
        g45 g45VarMutableCopyWithCapacity = o2Var.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        bwa.p(obj, j, g45VarMutableCopyWithCapacity);
        return g45VarMutableCopyWithCapacity;
    }
}
