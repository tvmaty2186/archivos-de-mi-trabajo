package androidx.compose.runtime.snapshots;

import defpackage.dl5;
import defpackage.ip9;
import defpackage.j0a;
import defpackage.jj4;
import defpackage.jv9;
import defpackage.lv9;
import defpackage.n39;
import defpackage.rn9;
import defpackage.te6;
import defpackage.wo9;
import defpackage.xz8;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements jv9, List, RandomAccess, dl5 {
    public ip9 a;

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        boolean z;
        wo9 wo9VarK;
        do {
            Object obj2 = te6.d;
            synchronized (obj2) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarC = aVar.c(obj);
            z = false;
            if (aVarC.equals(aVar)) {
                return false;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj2) {
                    int i3 = ip9Var4.d;
                    if (i3 == i2) {
                        ip9Var4.c = aVarC;
                        ip9Var4.e++;
                        ip9Var4.d = i3 + 1;
                        z = true;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        boolean z;
        wo9 wo9VarK;
        do {
            Object obj = te6.d;
            synchronized (obj) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarE = aVar.e(collection);
            z = false;
            if (Intrinsics.b(aVarE, aVar)) {
                return false;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj) {
                    int i3 = ip9Var4.d;
                    if (i3 == i2) {
                        ip9Var4.c = aVarE;
                        ip9Var4.e++;
                        ip9Var4.d = i3 + 1;
                        z = true;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return true;
    }

    public final ip9 b() {
        ip9 ip9Var = this.a;
        ip9Var.getClass();
        return (ip9) c.t(ip9Var, this);
    }

    public final int c() {
        ip9 ip9Var = this.a;
        ip9Var.getClass();
        return ((ip9) c.i(ip9Var)).e;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        wo9 wo9VarK;
        ip9 ip9Var = this.a;
        ip9Var.getClass();
        synchronized (c.c) {
            wo9VarK = c.k();
            ip9 ip9Var2 = (ip9) c.w(ip9Var, this, wo9VarK);
            synchronized (te6.d) {
                ip9Var2.c = rn9.b;
                ip9Var2.d++;
                ip9Var2.e++;
            }
        }
        c.n(wo9VarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return b().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return b().c.containsAll(collection);
    }

    public final boolean e(Function1 function1) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        Object objInvoke;
        wo9 wo9VarK;
        boolean z;
        do {
            Object obj = te6.d;
            synchronized (obj) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarI = aVar.i();
            objInvoke = function1.invoke(bVarI);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarI = bVarI.i();
            if (Intrinsics.b(aVarI, aVar)) {
                break;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj) {
                    int i3 = ip9Var4.d;
                    if (i3 == i2) {
                        ip9Var4.c = aVarI;
                        ip9Var4.d = i3 + 1;
                        z = true;
                        ip9Var4.e++;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return b().c.get(i2);
    }

    @Override // defpackage.jv9
    public final lv9 getFirstStateRecord() {
        return this.a;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return b().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return b().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return b().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new jj4(this, 0);
    }

    @Override // defpackage.jv9
    public final void prependStateRecord(lv9 lv9Var) {
        lv9Var.b = this.a;
        this.a = (ip9) lv9Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        boolean z;
        wo9 wo9VarK;
        do {
            Object obj2 = te6.d;
            synchronized (obj2) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            int iIndexOf = aVar.indexOf(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarM = iIndexOf != -1 ? aVar.m(iIndexOf) : aVar;
            z = false;
            if (aVarM.equals(aVar)) {
                return false;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj2) {
                    int i3 = ip9Var4.d;
                    if (i3 == i2) {
                        ip9Var4.c = aVarM;
                        ip9Var4.e++;
                        ip9Var4.d = i3 + 1;
                        z = true;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        boolean z;
        wo9 wo9VarK;
        do {
            Object obj = te6.d;
            synchronized (obj) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarJ = aVar.j(collection);
            z = false;
            if (Intrinsics.b(aVarJ, aVar)) {
                return false;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj) {
                    int i3 = ip9Var4.d;
                    if (i3 == i2) {
                        ip9Var4.c = aVarJ;
                        ip9Var4.e++;
                        ip9Var4.d = i3 + 1;
                        z = true;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(final Collection collection) {
        return e(new Function1<List<Object>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull List<Object> list) {
                return Boolean.valueOf(list.retainAll(collection));
            }
        });
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        wo9 wo9VarK;
        boolean z;
        Object obj2 = get(i2);
        do {
            Object obj3 = te6.d;
            synchronized (obj3) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i3 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarN = aVar.n(i2, obj);
            if (aVarN.equals(aVar)) {
                break;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj3) {
                    int i4 = ip9Var4.d;
                    if (i4 == i3) {
                        ip9Var4.c = aVarN;
                        ip9Var4.d = i4 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return b().c.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (i2 >= 0 && i2 <= i3 && i3 <= size()) {
            return new j0a(this, i2, i3);
        }
        n39.J("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return xz8.Q(this);
    }

    public final String toString() {
        ip9 ip9Var = this.a;
        ip9Var.getClass();
        return "SnapshotStateList(value=" + ((ip9) c.i(ip9Var)).c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return xz8.R(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new jj4(this, i2);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0052 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.te6.d
            monitor-enter(r0)
            ip9 r1 = r7.a     // Catch: java.lang.Throwable -> L58
            r1.getClass()     // Catch: java.lang.Throwable -> L58
            lv9 r1 = androidx.compose.runtime.snapshots.c.i(r1)     // Catch: java.lang.Throwable -> L58
            ip9 r1 = (defpackage.ip9) r1     // Catch: java.lang.Throwable -> L58
            int r2 = r1.d     // Catch: java.lang.Throwable -> L58
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a r1 = r1.c     // Catch: java.lang.Throwable -> L58
            kotlin.Unit r3 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L58
            monitor-exit(r0)
            r1.getClass()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a r3 = r1.b(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L51
        L23:
            ip9 r1 = r7.a
            r1.getClass()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.c.c
            monitor-enter(r4)
            wo9 r5 = androidx.compose.runtime.snapshots.c.k()     // Catch: java.lang.Throwable -> L52
            lv9 r1 = androidx.compose.runtime.snapshots.c.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L52
            ip9 r1 = (defpackage.ip9) r1     // Catch: java.lang.Throwable -> L52
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L52
            int r6 = r1.d     // Catch: java.lang.Throwable -> L47
            if (r6 != r2) goto L49
            r1.c = r3     // Catch: java.lang.Throwable -> L47
            int r2 = r1.e     // Catch: java.lang.Throwable -> L47
            r3 = 1
            int r2 = r2 + r3
            r1.e = r2     // Catch: java.lang.Throwable -> L47
            int r6 = r6 + 1
            r1.d = r6     // Catch: java.lang.Throwable -> L47
            goto L4a
        L47:
            r7 = move-exception
            goto L54
        L49:
            r3 = 0
        L4a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.c.n(r5, r7)
            if (r3 == 0) goto L0
        L51:
            return
        L52:
            r7 = move-exception
            goto L56
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r7     // Catch: java.lang.Throwable -> L52
        L56:
            monitor-exit(r4)
            throw r7
        L58:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.d.add(int, java.lang.Object):void");
    }

    @Override // java.util.List
    public final boolean addAll(final int i2, final Collection collection) {
        return e(new Function1<List<Object>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull List<Object> list) {
                return Boolean.valueOf(list.addAll(i2, collection));
            }
        });
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVar;
        wo9 wo9VarK;
        boolean z;
        Object obj = get(i2);
        do {
            Object obj2 = te6.d;
            synchronized (obj2) {
                ip9 ip9Var = this.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i3 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarM = aVar.m(i2);
            if (aVarM.equals(aVar)) {
                break;
            }
            ip9 ip9Var3 = this.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, this, wo9VarK);
                synchronized (obj2) {
                    int i4 = ip9Var4.d;
                    if (i4 == i3) {
                        ip9Var4.c = aVarM;
                        z = true;
                        ip9Var4.e++;
                        ip9Var4.d = i4 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, this);
        } while (!z);
        return obj;
    }
}
