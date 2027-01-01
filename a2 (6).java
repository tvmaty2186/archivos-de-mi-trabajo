package com.google.common.collect;

import defpackage.k48;
import defpackage.q44;
import defpackage.te6;
import defpackage.wq6;
import defpackage.xf9;
import defpackage.xq6;
import defpackage.xz8;
import defpackage.yf9;
import defpackage.zf9;
import defpackage.zq6;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a2 {
    public static boolean a(xq6 xq6Var, Collection collection) {
        collection.getClass();
        if (!(collection instanceof xq6)) {
            if (collection.isEmpty()) {
                return false;
            }
            return te6.L(xq6Var, collection.iterator());
        }
        xq6 xq6Var2 = (xq6) collection;
        if (xq6Var2 instanceof AbstractMapBasedMultiset) {
            AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) xq6Var2;
            if (abstractMapBasedMultiset.isEmpty()) {
                return false;
            }
            abstractMapBasedMultiset.addTo(xq6Var);
            return true;
        }
        if (xq6Var2.isEmpty()) {
            return false;
        }
        for (wq6 wq6Var : xq6Var2.entrySet()) {
            xq6Var.add(wq6Var.getElement(), wq6Var.getCount());
        }
        return true;
    }

    public static int b(List list, q44 q44Var, Comparable comparable, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        comparable.getClass();
        return c(list, q44Var, comparable, c2.natural(), sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
    }

    public static int c(List list, q44 q44Var, Object obj, c2 c2Var, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        AbstractList abstractListC = f1.c(list, q44Var);
        c2Var.getClass();
        sortedLists$KeyPresentBehavior.getClass();
        sortedLists$KeyAbsentBehavior.getClass();
        if (!(abstractListC instanceof RandomAccess)) {
            abstractListC = new ArrayList(abstractListC);
        }
        int size = abstractListC.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = c2Var.compare(obj, abstractListC.get(i3));
            if (iCompare < 0) {
                size = i3 - 1;
            } else {
                if (iCompare <= 0) {
                    return i2 + sortedLists$KeyPresentBehavior.resultIndex(c2Var, obj, abstractListC.subList(i2, size + 1), i3 - i2);
                }
                i2 = i3 + 1;
            }
        }
        return sortedLists$KeyAbsentBehavior.resultIndex(i2);
    }

    public static boolean d(xq6 xq6Var, Object obj) {
        if (obj == xq6Var) {
            return true;
        }
        if (!(obj instanceof xq6)) {
            return false;
        }
        xq6 xq6Var2 = (xq6) obj;
        if (xq6Var.size() != xq6Var2.size() || xq6Var.entrySet().size() != xq6Var2.entrySet().size()) {
            return false;
        }
        for (wq6 wq6Var : xq6Var2.entrySet()) {
            if (xq6Var.count(wq6Var.getElement()) != wq6Var.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static yf9 f(Set set, k48 k48Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof yf9)) {
                return new zf9(set2, k48Var);
            }
            yf9 yf9Var = (yf9) set2;
            return new zf9((SortedSet) yf9Var.a, com.google.common.base.e.b(yf9Var.b, k48Var));
        }
        if (!(set instanceof yf9)) {
            set.getClass();
            return new yf9(set, k48Var);
        }
        yf9 yf9Var2 = (yf9) set;
        return new yf9(yf9Var2.a, com.google.common.base.e.b(yf9Var2.b, k48Var));
    }

    public static int g(Set set) {
        Iterator it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static xf9 h(Set set, ImmutableSet immutableSet) {
        xz8.o(set, "set1");
        xz8.o(immutableSet, "set2");
        return new xf9(set, immutableSet, 1);
    }

    public static zq6 i(xq6 xq6Var) {
        return new zq6(xq6Var, xq6Var.entrySet().iterator());
    }

    public static boolean j(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof xq6) {
            collection = ((xq6) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? k(set, collection.iterator()) : te6.y0(collection, set.iterator());
    }

    public static boolean k(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static NavigableSet l(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof Sets$UnmodifiableNavigableSet)) ? navigableSet : new Sets$UnmodifiableNavigableSet(navigableSet);
    }
}
