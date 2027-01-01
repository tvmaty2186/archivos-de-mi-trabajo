package androidx.fragment.app;

import android.os.Bundle;
import defpackage.kd4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public x d;

    public final void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            kd4.n(fragment, "Fragment already added: ");
            return;
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public final Fragment b(String str) {
        y yVar = (y) this.b.get(str);
        if (yVar != null) {
            return yVar.c;
        }
        return null;
    }

    public final Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (y yVar : this.b.values()) {
            if (yVar != null && (fragmentFindFragmentByWho = yVar.c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (y yVar : this.b.values()) {
            if (yVar != null) {
                arrayList.add(yVar);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (y yVar : this.b.values()) {
            if (yVar != null) {
                arrayList.add(yVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public final void g(y yVar) {
        Fragment fragment = yVar.c;
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, yVar);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            boolean z = fragment.mRetainInstance;
            x xVar = this.d;
            if (z) {
                xVar.e(fragment);
            } else {
                xVar.g(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (w.J(2)) {
            fragment.toString();
        }
    }

    public final void h(y yVar) {
        Fragment fragment = yVar.c;
        if (fragment.mRetainInstance) {
            this.d.g(fragment);
        }
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.get(str) == yVar && ((y) map.put(fragment.mWho, null)) != null && w.J(2)) {
            fragment.toString();
        }
    }

    public final Bundle i(Bundle bundle, String str) {
        HashMap map = this.c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }
}
