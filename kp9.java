package defpackage;

import androidx.compose.runtime.snapshots.c;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kp9 implements jv9, Map, fl5 {
    public jp9 a;
    public final zo9 b;
    public final zo9 c;
    public final zo9 d;

    public kp9() {
        dp7 dp7Var = dp7.f;
        jp9 jp9Var = new jp9(dp7Var);
        if (c.b.Y() != null) {
            jp9 jp9Var2 = new jp9(dp7Var);
            jp9Var2.a = 1;
            jp9Var.b = jp9Var2;
        }
        this.a = jp9Var;
        this.b = new zo9(this, 0);
        this.c = new zo9(this, 1);
        this.d = new zo9(this, 2);
    }

    public final jp9 a() {
        jp9 jp9Var = this.a;
        jp9Var.getClass();
        return (jp9) c.t(jp9Var, this);
    }

    @Override // java.util.Map
    public final void clear() {
        wo9 wo9VarK;
        jp9 jp9Var = this.a;
        jp9Var.getClass();
        jp9 jp9Var2 = (jp9) c.i(jp9Var);
        dp7 dp7Var = dp7.f;
        if (dp7Var != jp9Var2.c) {
            jp9 jp9Var3 = this.a;
            jp9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                jp9 jp9Var4 = (jp9) c.w(jp9Var3, this, wo9VarK);
                synchronized (hw6.d) {
                    jp9Var4.c = dp7Var;
                    jp9Var4.d++;
                }
            }
            c.n(wo9VarK, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.b;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // defpackage.jv9
    public final lv9 getFirstStateRecord() {
        return this.a;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return a().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.c;
    }

    @Override // defpackage.jv9
    public final void prependStateRecord(lv9 lv9Var) {
        this.a = (jp9) lv9Var;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        dp7 dp7Var;
        int i2;
        Object objPut;
        wo9 wo9VarK;
        boolean z;
        do {
            Object obj3 = hw6.d;
            synchronized (obj3) {
                jp9 jp9Var = this.a;
                jp9Var.getClass();
                jp9 jp9Var2 = (jp9) c.i(jp9Var);
                dp7Var = jp9Var2.c;
                i2 = jp9Var2.d;
                Unit unit = Unit.a;
            }
            dp7Var.getClass();
            fp7 fp7VarJ = dp7Var.j();
            objPut = fp7VarJ.put(obj, obj2);
            dp7 dp7VarJ = fp7VarJ.j();
            if (Intrinsics.b(dp7VarJ, dp7Var)) {
                break;
            }
            jp9 jp9Var3 = this.a;
            jp9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                jp9 jp9Var4 = (jp9) c.w(jp9Var3, this, wo9VarK);
                synchronized (obj3) {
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
            c.n(wo9VarK, this);
        } while (!z);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0053 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.hw6.d
            monitor-enter(r0)
            jp9 r1 = r7.a     // Catch: java.lang.Throwable -> L5a
            r1.getClass()     // Catch: java.lang.Throwable -> L5a
            lv9 r1 = androidx.compose.runtime.snapshots.c.i(r1)     // Catch: java.lang.Throwable -> L5a
            jp9 r1 = (defpackage.jp9) r1     // Catch: java.lang.Throwable -> L5a
            dp7 r2 = r1.c     // Catch: java.lang.Throwable -> L5a
            int r1 = r1.d     // Catch: java.lang.Throwable -> L5a
            kotlin.Unit r3 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            r2.getClass()
            fp7 r3 = r2.j()
            r3.putAll(r8)
            dp7 r3 = r3.j()
            boolean r2 = kotlin.jvm.internal.Intrinsics.b(r3, r2)
            if (r2 != 0) goto L59
            jp9 r2 = r7.a
            r2.getClass()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.c.c
            monitor-enter(r4)
            wo9 r5 = androidx.compose.runtime.snapshots.c.k()     // Catch: java.lang.Throwable -> L53
            lv9 r2 = androidx.compose.runtime.snapshots.c.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L53
            jp9 r2 = (defpackage.jp9) r2     // Catch: java.lang.Throwable -> L53
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L53
            int r6 = r2.d     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L4a
            r2.c = r3     // Catch: java.lang.Throwable -> L48
            int r6 = r6 + 1
            r2.d = r6     // Catch: java.lang.Throwable -> L48
            r1 = 1
            goto L4b
        L48:
            r7 = move-exception
            goto L55
        L4a:
            r1 = 0
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.c.n(r5, r7)
            if (r1 == 0) goto L0
            goto L59
        L53:
            r7 = move-exception
            goto L57
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            throw r7     // Catch: java.lang.Throwable -> L53
        L57:
            monitor-exit(r4)
            throw r7
        L59:
            return
        L5a:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp9.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        dp7 dp7Var;
        int i2;
        V vRemove;
        wo9 wo9VarK;
        boolean z;
        do {
            Object obj2 = hw6.d;
            synchronized (obj2) {
                jp9 jp9Var = this.a;
                jp9Var.getClass();
                jp9 jp9Var2 = (jp9) c.i(jp9Var);
                dp7Var = jp9Var2.c;
                i2 = jp9Var2.d;
                Unit unit = Unit.a;
            }
            dp7Var.getClass();
            fp7 fp7VarJ = dp7Var.j();
            vRemove = fp7VarJ.remove(obj);
            dp7 dp7VarJ = fp7VarJ.j();
            if (Intrinsics.b(dp7VarJ, dp7Var)) {
                break;
            }
            jp9 jp9Var3 = this.a;
            jp9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                jp9 jp9Var4 = (jp9) c.w(jp9Var3, this, wo9VarK);
                synchronized (obj2) {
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
            c.n(wo9VarK, this);
        } while (!z);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return a().c.size();
    }

    public final String toString() {
        jp9 jp9Var = this.a;
        jp9Var.getClass();
        return "SnapshotStateMap(value=" + ((jp9) c.i(jp9Var)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.d;
    }
}
