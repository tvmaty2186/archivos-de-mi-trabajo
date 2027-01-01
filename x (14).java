package androidx.fragment.app;

import defpackage.ebb;
import defpackage.t04;
import defpackage.xab;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends xab {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t04 f240h = new t04();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public x(boolean z) {
        this.e = z;
    }

    @Override // defpackage.xab
    public final void d() {
        if (w.J(3)) {
            toString();
        }
        this.f = true;
    }

    public final void e(Fragment fragment) {
        if (this.g) {
            return;
        }
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.containsKey(str)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (w.J(2)) {
            fragment.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (this.b.equals(xVar.b) && this.c.equals(xVar.c) && this.d.equals(xVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str, boolean z) {
        HashMap map = this.c;
        x xVar = (x) map.get(str);
        if (xVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(xVar.c.keySet());
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    xVar.f((String) obj, true);
                }
            }
            xVar.d();
            map.remove(str);
        }
        HashMap map2 = this.d;
        ebb ebbVar = (ebb) map2.get(str);
        if (ebbVar != null) {
            ebbVar.a();
            map2.remove(str);
        }
    }

    public final void g(Fragment fragment) {
        if (this.g || this.b.remove(fragment.mWho) == null || !w.J(2)) {
            return;
        }
        fragment.toString();
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
