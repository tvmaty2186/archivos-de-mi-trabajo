package defpackage;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class c49 implements Iterable {
    public z39 a;
    public z39 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public z39 b(Object obj) {
        z39 z39Var = this.a;
        while (z39Var != null && !z39Var.a.equals(obj)) {
            z39Var = z39Var.c;
        }
        return z39Var;
    }

    public Object c(Object obj) {
        z39 z39VarB = b(obj);
        if (z39VarB == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((b49) it.next()).a(z39VarB);
            }
        }
        z39 z39Var = z39VarB.d;
        z39 z39Var2 = z39VarB.c;
        if (z39Var != null) {
            z39Var.c = z39Var2;
        } else {
            this.a = z39Var2;
        }
        z39 z39Var3 = z39VarB.c;
        if (z39Var3 != null) {
            z39Var3.d = z39Var;
        } else {
            this.b = z39Var;
        }
        z39VarB.c = null;
        z39VarB.d = null;
        return z39VarB.b;
    }

    public final boolean equals(Object obj) {
        y39 y39Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c49)) {
            return false;
        }
        c49 c49Var = (c49) obj;
        if (size() != c49Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c49Var.iterator();
        while (true) {
            y39Var = (y39) it;
            if (!y39Var.hasNext()) {
                break;
            }
            y39 y39Var2 = (y39) it2;
            if (!y39Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) y39Var.next();
            Object next = y39Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (y39Var.hasNext() || ((y39) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            y39 y39Var = (y39) it;
            if (!y39Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) y39Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        y39 y39Var = new y39(this.a, this.b, 0);
        this.c.put(y39Var, Boolean.FALSE);
        return y39Var;
    }

    public Object putIfAbsent(@NonNull Object obj, @NonNull Object obj2) {
        z39 z39VarB = b(obj);
        if (z39VarB != null) {
            return z39VarB.b;
        }
        z39 z39Var = new z39(obj, obj2);
        this.d++;
        z39 z39Var2 = this.b;
        if (z39Var2 == null) {
            this.a = z39Var;
            this.b = z39Var;
            return null;
        }
        z39Var2.c = z39Var;
        z39Var.d = z39Var2;
        this.b = z39Var;
        return null;
    }

    public int size() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            y39 y39Var = (y39) it;
            if (!y39Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) y39Var.next()).toString());
            if (y39Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
