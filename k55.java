package defpackage;

import android.graphics.Rect;
import com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimental;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k55 implements Collection, cl5 {
    public final boolean a;
    public j55 b;
    public final LinkedHashMap c = new LinkedHashMap();

    public k55(boolean z) {
        this.a = z;
    }

    public static j55 c(j55 j55Var) {
        t(j55Var);
        u(j55Var);
        int iE = e(j55Var);
        if (iE > 1) {
            if (e(j55Var.e) < 0) {
                j55 j55Var2 = j55Var.e;
                if (j55Var2 == null) {
                    zg0.p("[IntervalTree] node.left must not be null when performing left rotation around it");
                    return null;
                }
                j55Var.e = r(j55Var2);
            }
            return s(j55Var);
        }
        if (iE >= -1) {
            return j55Var;
        }
        if (e(j55Var.f) > 0) {
            j55 j55Var3 = j55Var.f;
            if (j55Var3 == null) {
                zg0.p("[IntervalTree] node.right must not be null when performing right rotation around it");
                return null;
            }
            j55Var.f = s(j55Var3);
        }
        return r(j55Var);
    }

    public static int e(j55 j55Var) {
        if (j55Var == null) {
            return 0;
        }
        j55 j55Var2 = j55Var.e;
        int i2 = j55Var2 != null ? j55Var2.d : 0;
        j55 j55Var3 = j55Var.f;
        return i2 - (j55Var3 != null ? j55Var3.d : 0);
    }

    public static int f(g55 g55Var, g55 g55Var2) {
        int i2 = g55Var.a;
        int i3 = g55Var2.a;
        if (i2 != i3) {
            return Intrinsics.c(i2, i3);
        }
        int i4 = g55Var.b;
        int i5 = g55Var2.b;
        return i4 != i5 ? Intrinsics.c(i4, i5) : g55Var.c.compareTo(g55Var2.c);
    }

    public static j55 i(j55 j55Var, j55 j55Var2) {
        if (j55Var == null) {
            return null;
        }
        if (f(j55Var2.a, j55Var.a) < 0) {
            j55Var.e = i(j55Var.e, j55Var2);
        } else if (f(j55Var2.a, j55Var.a) > 0) {
            j55Var.f = i(j55Var.f, j55Var2);
        } else {
            j55 j55Var3 = j55Var.e;
            j55 j55Var4 = j55Var.f;
            if (j55Var3 == null) {
                j55Var = j55Var4;
            } else if (j55Var4 == null) {
                j55Var = j55Var3;
            } else {
                j55 j55VarJ = j55Var4.e;
                if (j55VarJ != null) {
                    j55 j55Var5 = j55VarJ.e;
                    if (j55Var5 != null) {
                        j55VarJ = j(j55Var5);
                    }
                    j55Var4 = j55VarJ;
                }
                ReactVirtualViewExperimental reactVirtualViewExperimental = j55Var4.b;
                reactVirtualViewExperimental.getClass();
                j55Var.b = reactVirtualViewExperimental;
                j55Var.a = j55Var4.a;
                j55Var.f = i(j55Var.f, j55Var4);
            }
        }
        if (j55Var == null) {
            return null;
        }
        return c(j55Var);
    }

    public static j55 j(j55 j55Var) {
        j55 j55Var2 = j55Var.e;
        return j55Var2 != null ? j(j55Var2) : j55Var;
    }

    public static void m(j55 j55Var, ArrayList arrayList) {
        if (j55Var == null) {
            return;
        }
        m(j55Var.e, arrayList);
        arrayList.add(j55Var.b);
        m(j55Var.f, arrayList);
    }

    public static j55 n(j55 j55Var, j55 j55Var2) {
        if (j55Var == null) {
            return j55Var2;
        }
        if (f(j55Var2.a, j55Var.a) < 0) {
            j55Var.e = n(j55Var.e, j55Var2);
        } else {
            j55Var.f = n(j55Var.f, j55Var2);
        }
        return c(j55Var);
    }

    public static void p(j55 j55Var, g55 g55Var, HashSet hashSet) {
        int i2 = g55Var.a;
        if (j55Var != null) {
            int i3 = j55Var.c;
            int i4 = g55Var.b;
            if (i3 <= i2) {
                return;
            }
            p(j55Var.e, g55Var, hashSet);
            g55 g55Var2 = j55Var.a;
            if (g55Var2.a < i4 && i2 < g55Var2.b) {
                hashSet.add(j55Var.b.getVirtualViewID());
            }
            if (j55Var.a.a < i4) {
                p(j55Var.f, g55Var, hashSet);
            }
        }
    }

    public static j55 r(j55 j55Var) {
        j55 j55Var2 = j55Var.f;
        if (j55Var2 == null) {
            zg0.p("[IntervalTree] AVL node's right must not be null when rotating left.");
            return null;
        }
        j55 j55Var3 = j55Var2.e;
        j55Var2.e = j55Var;
        j55Var.f = j55Var3;
        t(j55Var);
        u(j55Var);
        t(j55Var2);
        u(j55Var2);
        return j55Var2;
    }

    public static j55 s(j55 j55Var) {
        j55 j55Var2 = j55Var.e;
        if (j55Var2 == null) {
            zg0.p("[IntervalTree] AVL node's left must not be null when rotating right.");
            return null;
        }
        j55 j55Var3 = j55Var2.f;
        j55Var2.f = j55Var;
        j55Var.e = j55Var3;
        t(j55Var);
        u(j55Var);
        t(j55Var2);
        u(j55Var2);
        return j55Var2;
    }

    public static void t(j55 j55Var) {
        j55 j55Var2 = j55Var.e;
        int i2 = j55Var2 != null ? j55Var2.d : 0;
        j55 j55Var3 = j55Var.f;
        j55Var.d = Math.max(i2, j55Var3 != null ? j55Var3.d : 0) + 1;
    }

    public static void u(j55 j55Var) {
        int i2 = j55Var.a.b;
        j55 j55Var2 = j55Var.e;
        int i3 = j55Var2 != null ? j55Var2.c : Integer.MIN_VALUE;
        j55 j55Var3 = j55Var.f;
        j55Var.c = Math.max(i2, Math.max(i3, j55Var3 != null ? j55Var3.c : Integer.MIN_VALUE));
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add((ReactVirtualViewExperimental) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final boolean add(ReactVirtualViewExperimental reactVirtualViewExperimental) {
        boolean z;
        reactVirtualViewExperimental.getClass();
        String virtualViewID = reactVirtualViewExperimental.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.c;
        j55 j55Var = (j55) linkedHashMap.get(virtualViewID);
        if (j55Var != null) {
            this.b = i(this.b, j55Var);
            z = false;
        } else {
            z = true;
        }
        g55 g55VarQ = q(reactVirtualViewExperimental.getContainerRelativeRect(), virtualViewID);
        int i2 = g55VarQ.b;
        j55 j55Var2 = new j55();
        j55Var2.a = g55VarQ;
        j55Var2.b = reactVirtualViewExperimental;
        j55Var2.c = i2;
        j55Var2.d = 1;
        j55Var2.e = null;
        j55Var2.f = null;
        this.b = n(this.b, j55Var2);
        linkedHashMap.put(virtualViewID, j55Var2);
        return z;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.b = null;
        this.c.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof ReactVirtualViewExperimental) {
            return this.c.containsKey(((ReactVirtualViewExperimental) obj).getVirtualViewID());
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains((ReactVirtualViewExperimental) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.c.size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        m(this.b, arrayList);
        return arrayList.iterator();
    }

    public final ReactVirtualViewExperimental l(String str) {
        str.getClass();
        j55 j55Var = (j55) this.c.get(str);
        if (j55Var != null) {
            return j55Var.b;
        }
        return null;
    }

    public final HashSet o(Rect rect) {
        rect.getClass();
        g55 g55VarQ = q(rect, "");
        HashSet hashSet = new HashSet();
        p(this.b, g55VarQ, hashSet);
        return hashSet;
    }

    public final g55 q(Rect rect, String str) {
        if (this.a) {
            int i2 = rect.left;
            int i3 = rect.right;
            if (str == null) {
                str = "";
            }
            return new g55(i2, i3, str);
        }
        int i4 = rect.top;
        int i5 = rect.bottom;
        if (str == null) {
            str = "";
        }
        return new g55(i4, i5, str);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof ReactVirtualViewExperimental)) {
            return false;
        }
        ReactVirtualViewExperimental reactVirtualViewExperimental = (ReactVirtualViewExperimental) obj;
        String virtualViewID = reactVirtualViewExperimental.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.c;
        j55 j55Var = (j55) linkedHashMap.get(virtualViewID);
        if (j55Var == null) {
            return false;
        }
        this.b = i(this.b, j55Var);
        linkedHashMap.remove(reactVirtualViewExperimental.getVirtualViewID());
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (remove((ReactVirtualViewExperimental) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        throw new Error("IntervalTree does not support retainAll yet");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return xz8.R(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return xz8.Q(this);
    }
}
