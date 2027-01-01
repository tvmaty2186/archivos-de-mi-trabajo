package defpackage;

import androidx.compose.runtime.snapshots.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zo9 implements Set, gl5 {
    public final kp9 a;
    public final /* synthetic */ int b;

    public zo9(kp9 kp9Var, int i2) {
        this.b = i2;
        this.a = kp9Var;
    }

    private final boolean b(Collection collection) {
        dp7 dp7Var;
        int i2;
        boolean z;
        wo9 wo9VarK;
        Collection<Map.Entry> collection2 = collection;
        int iB = t76.b(dd1.o(collection2, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Map.Entry entry : collection2) {
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        kp9 kp9Var = this.a;
        boolean z2 = false;
        do {
            synchronized (hw6.d) {
                jp9 jp9Var = kp9Var.a;
                jp9Var.getClass();
                jp9 jp9Var2 = (jp9) c.i(jp9Var);
                dp7Var = jp9Var2.c;
                i2 = jp9Var2.d;
                Unit unit = Unit.a;
            }
            dp7Var.getClass();
            fp7 fp7VarJ = dp7Var.j();
            Iterator it = kp9Var.b.iterator();
            while (true) {
                z = true;
                if (!((iv9) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((iv9) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !Intrinsics.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    fp7VarJ.remove(entry2.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.a;
            dp7 dp7VarJ = fp7VarJ.j();
            if (Intrinsics.b(dp7VarJ, dp7Var)) {
                break;
            }
            jp9 jp9Var3 = kp9Var.a;
            jp9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                jp9 jp9Var4 = (jp9) c.w(jp9Var3, kp9Var, wo9VarK);
                synchronized (hw6.d) {
                    int i3 = jp9Var4.d;
                    if (i3 == i2) {
                        jp9Var4.c = dp7VarJ;
                        jp9Var4.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, kp9Var);
        } while (!z);
        return z2;
    }

    private final boolean c(Collection collection) {
        dp7 dp7Var;
        int i2;
        boolean z;
        wo9 wo9VarK;
        Set setT0 = CollectionsKt.t0(collection);
        kp9 kp9Var = this.a;
        boolean z2 = false;
        do {
            synchronized (hw6.d) {
                jp9 jp9Var = kp9Var.a;
                jp9Var.getClass();
                jp9 jp9Var2 = (jp9) c.i(jp9Var);
                dp7Var = jp9Var2.c;
                i2 = jp9Var2.d;
                Unit unit = Unit.a;
            }
            dp7Var.getClass();
            fp7 fp7VarJ = dp7Var.j();
            Iterator it = kp9Var.b.iterator();
            while (true) {
                z = true;
                if (!((iv9) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((iv9) it).next();
                if (!setT0.contains(entry.getKey())) {
                    fp7VarJ.remove(entry.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.a;
            dp7 dp7VarJ = fp7VarJ.j();
            if (Intrinsics.b(dp7VarJ, dp7Var)) {
                break;
            }
            jp9 jp9Var3 = kp9Var.a;
            jp9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                jp9 jp9Var4 = (jp9) c.w(jp9Var3, kp9Var, wo9VarK);
                synchronized (hw6.d) {
                    int i3 = jp9Var4.d;
                    if (i3 == i2) {
                        jp9Var4.c = dp7VarJ;
                        jp9Var4.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, kp9Var);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                hw6.t0();
                throw null;
            case 1:
                hw6.t0();
                throw null;
            default:
                hw6.t0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                hw6.t0();
                throw null;
            case 1:
                hw6.t0();
                throw null;
            default:
                hw6.t0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.b;
        kp9 kp9Var = this.a;
        switch (i2) {
            case 0:
                if (!xla.i(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.b(kp9Var.get(entry.getKey()), entry.getValue());
            case 1:
                return kp9Var.containsKey(obj);
            default:
                return kp9Var.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i2 = this.b;
        kp9 kp9Var = this.a;
        switch (i2) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (!kp9Var.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (!kp9Var.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.b;
        kp9 kp9Var = this.a;
        switch (i2) {
            case 0:
                return new iv9(kp9Var, ((sv4) kp9Var.a().c.entrySet()).iterator(), 0);
            case 1:
                return new iv9(kp9Var, ((sv4) kp9Var.a().c.entrySet()).iterator(), 1);
            default:
                return new iv9(kp9Var, ((sv4) kp9Var.a().c.entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object next;
        int i2 = this.b;
        kp9 kp9Var = this.a;
        switch (i2) {
            case 0:
                return xla.i(obj) && kp9Var.remove(((Map.Entry) obj).getKey()) != null;
            case 1:
                return kp9Var.remove(obj) != null;
            default:
                Iterator it = kp9Var.b.iterator();
                do {
                    if (!((iv9) it).hasNext()) {
                        next = null;
                        break;
                    }
                    next = ((iv9) it).next();
                } while (!Intrinsics.b(((Map.Entry) next).getValue(), obj));
                Map.Entry entry = (Map.Entry) next;
                if (entry == null) {
                    return false;
                }
                kp9Var.remove(entry.getKey());
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        dp7 dp7Var;
        int i2;
        wo9 wo9VarK;
        boolean z;
        switch (this.b) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.a.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.a.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setT0 = CollectionsKt.t0(collection);
                kp9 kp9Var = this.a;
                boolean z4 = false;
                do {
                    synchronized (hw6.d) {
                        jp9 jp9Var = kp9Var.a;
                        jp9Var.getClass();
                        jp9 jp9Var2 = (jp9) c.i(jp9Var);
                        dp7Var = jp9Var2.c;
                        i2 = jp9Var2.d;
                        Unit unit = Unit.a;
                    }
                    dp7Var.getClass();
                    fp7 fp7VarJ = dp7Var.j();
                    Iterator it3 = kp9Var.b.iterator();
                    while (((iv9) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((iv9) it3).next();
                        if (setT0.contains(entry.getValue())) {
                            fp7VarJ.remove(entry.getKey());
                            z4 = true;
                        }
                    }
                    Unit unit2 = Unit.a;
                    dp7 dp7VarJ = fp7VarJ.j();
                    if (Intrinsics.b(dp7VarJ, dp7Var)) {
                        break;
                    }
                    jp9 jp9Var3 = kp9Var.a;
                    jp9Var3.getClass();
                    synchronized (c.c) {
                        wo9VarK = c.k();
                        jp9 jp9Var4 = (jp9) c.w(jp9Var3, kp9Var, wo9VarK);
                        synchronized (hw6.d) {
                            int i3 = jp9Var4.d;
                            if (i3 == i2) {
                                jp9Var4.c = dp7VarJ;
                                jp9Var4.d = i3 + 1;
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                    }
                    c.n(wo9VarK, kp9Var);
                } while (!z);
                return z4;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        dp7 dp7Var;
        int i2;
        boolean z;
        wo9 wo9VarK;
        switch (this.b) {
            case 0:
                return b(collection);
            case 1:
                return c(collection);
            default:
                Set setT0 = CollectionsKt.t0(collection);
                kp9 kp9Var = this.a;
                boolean z2 = false;
                do {
                    synchronized (hw6.d) {
                        jp9 jp9Var = kp9Var.a;
                        jp9Var.getClass();
                        jp9 jp9Var2 = (jp9) c.i(jp9Var);
                        dp7Var = jp9Var2.c;
                        i2 = jp9Var2.d;
                        Unit unit = Unit.a;
                    }
                    dp7Var.getClass();
                    fp7 fp7VarJ = dp7Var.j();
                    Iterator it = kp9Var.b.iterator();
                    while (true) {
                        z = true;
                        if (!((iv9) it).hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) ((iv9) it).next();
                        if (!setT0.contains(entry.getValue())) {
                            fp7VarJ.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                    Unit unit2 = Unit.a;
                    dp7 dp7VarJ = fp7VarJ.j();
                    if (Intrinsics.b(dp7VarJ, dp7Var)) {
                        break;
                    }
                    jp9 jp9Var3 = kp9Var.a;
                    jp9Var3.getClass();
                    synchronized (c.c) {
                        wo9VarK = c.k();
                        jp9 jp9Var4 = (jp9) c.w(jp9Var3, kp9Var, wo9VarK);
                        synchronized (hw6.d) {
                            int i3 = jp9Var4.d;
                            if (i3 == i2) {
                                jp9Var4.c = dp7VarJ;
                                jp9Var4.d = i3 + 1;
                            } else {
                                z = false;
                            }
                            break;
                        }
                    }
                    c.n(wo9VarK, kp9Var);
                } while (!z);
                return z2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return xz8.Q(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return xz8.R(this, objArr);
    }
}
