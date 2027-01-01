package androidx.fragment.app;

import defpackage.j2b;
import defpackage.q04;
import defpackage.w14;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements q04 {
    public final /* synthetic */ w a;

    public v(w wVar) {
        this.a = wVar;
    }

    @Override // defpackage.q04
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        w wVar = this.a;
        ArrayList arrayList3 = wVar.n;
        a aVar = (a) yz0.e(1, wVar.d);
        wVar.f238h = aVar;
        ArrayList arrayList4 = aVar.a;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList4.get(i2);
            i2++;
            Fragment fragment = ((w14) obj).b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        boolean zS = wVar.S(-1, arrayList, arrayList2, 0);
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                linkedHashSet.addAll(w.F((a) obj2));
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                if (obj3 != null) {
                    j2b.c();
                    return false;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return zS;
    }
}
