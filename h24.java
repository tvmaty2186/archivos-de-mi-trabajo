package defpackage;

import androidx.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h24 extends pja {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ j24 e;

    public h24(j24 j24Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.e = j24Var;
        this.a = obj;
        this.b = arrayList;
        this.c = obj2;
        this.d = arrayList2;
    }

    @Override // defpackage.pja, defpackage.mja
    public final void e(Transition transition) {
        j24 j24Var = this.e;
        Object obj = this.a;
        if (obj != null) {
            j24Var.z(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            j24Var.z(obj2, this.d, null);
        }
    }

    @Override // defpackage.pja, defpackage.mja
    public final void f(Transition transition) {
        transition.A(this);
    }
}
