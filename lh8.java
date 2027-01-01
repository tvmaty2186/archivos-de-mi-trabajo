package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lh8 implements xr1 {
    public h9c a;

    @Override // defpackage.wr1
    public final List i(vm4 vm4Var) {
        vm4Var.getClass();
        h9c h9cVar = this.a;
        if (h9cVar == null) {
            return EmptyList.INSTANCE;
        }
        List<vr1> listI = h9cVar.i(vm4Var);
        ArrayList arrayList = new ArrayList();
        for (vr1 vr1Var : listI) {
            try {
                ArrayList arrayList2 = new ArrayList(20);
                String str = vr1Var.a;
                String str2 = vr1Var.b;
                str.getClass();
                str2.getClass();
                abc.p(str);
                abc.s(str2, str);
                arrayList2.add(str);
                arrayList2.add(StringsKt.x0(str2).toString());
                arrayList.add(vr1Var);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // defpackage.wr1
    public final void n(vm4 vm4Var, List list) {
        h9c h9cVar = this.a;
        if (h9cVar != null) {
            h9cVar.n(vm4Var, list);
        }
    }
}
