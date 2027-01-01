package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hu5 extends iu5 {
    @Override // defpackage.iu5
    public final void a(long j, Object obj) {
        ((n2) ((f45) zva.c.l(j, obj))).a = false;
    }

    @Override // defpackage.iu5
    public final List b(long j, Object obj) {
        f45 f45Var = (f45) zva.c.l(j, obj);
        if (((n2) f45Var).a) {
            return f45Var;
        }
        int size = f45Var.size();
        f45 f45VarMutableCopyWithCapacity = f45Var.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        zva.r(obj, j, f45VarMutableCopyWithCapacity);
        return f45VarMutableCopyWithCapacity;
    }
}
