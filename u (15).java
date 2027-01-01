package androidx.fragment.app;

import defpackage.fb0;
import defpackage.hd1;
import defpackage.hr9;
import defpackage.lw3;
import defpackage.vd7;
import defpackage.w14;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends vd7 {
    public final /* synthetic */ w d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar) {
        super(false);
        this.d = wVar;
    }

    @Override // defpackage.vd7
    public final void a() {
        boolean zJ = w.J(3);
        w wVar = this.d;
        if (zJ) {
            Objects.toString(wVar);
        }
        a aVar = wVar.f238h;
        if (aVar != null) {
            aVar.s = false;
            lw3 lw3Var = new lw3(wVar, 4);
            if (aVar.q == null) {
                aVar.q = new ArrayList();
            }
            aVar.q.add(lw3Var);
            wVar.f238h.f(false);
            wVar.z(true);
            wVar.E();
        }
        wVar.f238h = null;
    }

    @Override // defpackage.vd7
    public final void b() {
        boolean zJ = w.J(3);
        w wVar = this.d;
        if (zJ) {
            Objects.toString(wVar);
        }
        u uVar = wVar.f239i;
        ArrayList arrayList = wVar.n;
        wVar.z(true);
        if (wVar.f238h == null) {
            if (uVar.a) {
                wVar.Q();
                return;
            } else {
                wVar.g.d();
                return;
            }
        }
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(w.F(wVar.f238h));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                yz0.o(obj);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = wVar.f238h.a;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            Fragment fragment = ((w14) obj2).b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        for (h hVar : wVar.f(new ArrayList(Collections.singletonList(wVar.f238h)), 0, 1)) {
            ArrayList arrayList3 = hVar.c;
            hVar.l(arrayList3);
            hVar.c(arrayList3);
        }
        ArrayList arrayList4 = wVar.f238h.a;
        int size3 = arrayList4.size();
        while (i2 < size3) {
            Object obj3 = arrayList4.get(i2);
            i2++;
            Fragment fragment2 = ((w14) obj3).b;
            if (fragment2 != null && fragment2.mContainer == null) {
                wVar.g(fragment2).i();
            }
        }
        wVar.f238h = null;
        wVar.i0();
        if (w.J(3)) {
            boolean z = uVar.a;
            wVar.toString();
        }
    }

    @Override // defpackage.vd7
    public final void c(fb0 fb0Var) {
        boolean zJ = w.J(2);
        w wVar = this.d;
        if (zJ) {
            Objects.toString(wVar);
        }
        if (wVar.f238h != null) {
            for (h hVar : wVar.f(new ArrayList(Collections.singletonList(wVar.f238h)), 0, 1)) {
                hVar.getClass();
                fb0Var.getClass();
                ArrayList arrayList = hVar.c;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    hd1.s(((d0) obj).k, arrayList2);
                }
                List listQ0 = CollectionsKt.q0(CollectionsKt.t0(arrayList2));
                int size2 = listQ0.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((hr9) listQ0.get(i3)).e(fb0Var, hVar.a);
                }
            }
            Iterator it = wVar.n.iterator();
            if (it.hasNext()) {
                yz0.o(it.next());
                throw null;
            }
        }
    }

    @Override // defpackage.vd7
    public final void d(fb0 fb0Var) {
        boolean zJ = w.J(3);
        w wVar = this.d;
        if (zJ) {
            Objects.toString(wVar);
        }
        wVar.w();
        wVar.x(new v(wVar), false);
    }
}
