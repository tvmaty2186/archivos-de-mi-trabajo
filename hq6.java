package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hq6 implements c48 {
    public final LinkedList a;

    public hq6(ArrayList arrayList) {
        this.a = new LinkedList(arrayList);
    }

    @Override // defpackage.c48
    public final u62 a(Bitmap bitmap, pz pzVar) {
        LinkedList linkedList = this.a;
        bitmap.getClass();
        pzVar.getClass();
        u62 u62VarA = null;
        try {
            Iterator it = linkedList.iterator();
            u62 u62VarClone = null;
            while (it.hasNext()) {
                u62VarA = ((c48) it.next()).a(u62VarClone != null ? (Bitmap) u62VarClone.r() : bitmap, pzVar);
                u62.p(u62VarClone);
                u62VarClone = u62VarA.clone();
            }
            if (u62VarA != null) {
                u62 u62VarClone2 = u62VarA.clone();
                u62VarA.close();
                return u62VarClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + linkedList.size()).toString());
        } catch (Throwable th) {
            u62.p(null);
            throw th;
        }
    }

    @Override // defpackage.c48
    public final px0 b() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(dd1.o(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((c48) it.next()).b());
        }
        return new tp6(arrayList);
    }

    @Override // defpackage.c48
    public final String getName() {
        return yz0.h("MultiPostProcessor (", CollectionsKt.U(this.a, ",", null, null, null, 62), ")");
    }
}
