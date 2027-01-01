package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gu5 extends iu5 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // defpackage.iu5
    public final void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) zva.c.l(j, obj);
        if (list instanceof iq5) {
            objUnmodifiableList = ((iq5) list).getUnmodifiableView();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof m68) && (list instanceof f45)) {
                n2 n2Var = (n2) ((f45) list);
                if (n2Var.a) {
                    n2Var.a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zva.r(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.iu5
    public final List b(long j, Object obj) {
        List listMutableCopyWithCapacity;
        List list = (List) zva.c.l(j, obj);
        if (list.isEmpty()) {
            if (list instanceof iq5) {
                listMutableCopyWithCapacity = new hq5(10);
            } else {
                listMutableCopyWithCapacity = ((list instanceof m68) && (list instanceof f45)) ? ((f45) list).mutableCopyWithCapacity(10) : new ArrayList(10);
            }
            zva.r(obj, j, listMutableCopyWithCapacity);
            return listMutableCopyWithCapacity;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + 10);
            arrayList.addAll(list);
            zva.r(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof eva) {
            eva evaVar = (eva) list;
            hq5 hq5Var = new hq5(evaVar.a.size() + 10);
            hq5Var.addAll(evaVar);
            zva.r(obj, j, hq5Var);
            return hq5Var;
        }
        if (!(list instanceof m68) || !(list instanceof f45)) {
            return list;
        }
        f45 f45Var = (f45) list;
        if (((n2) f45Var).a) {
            return list;
        }
        f45 f45VarMutableCopyWithCapacity = f45Var.mutableCopyWithCapacity(list.size() + 10);
        zva.r(obj, j, f45VarMutableCopyWithCapacity);
        return f45VarMutableCopyWithCapacity;
    }
}
