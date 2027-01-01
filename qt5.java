package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qt5 extends zia {
    public final /* synthetic */ ut5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt5(ut5 ut5Var, ut5 ut5Var2) {
        super(ut5Var);
        this.b = ut5Var2;
    }

    @Override // defpackage.yia
    public final Object a(Object obj) {
        return ((Map.Entry) obj).getValue();
    }

    @Override // defpackage.zia, java.util.ListIterator
    public final void set(Object obj) {
        ut5 ut5Var = this.b;
        xz8.t(ut5Var.c != null);
        ut5Var.c.b = obj;
    }
}
