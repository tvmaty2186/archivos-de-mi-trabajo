package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.d;
import androidx.compose.runtime.e;
import androidx.compose.runtime.internal.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fl1 extends yl1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final ParcelableSnapshotMutableState f = e.f(yo7.g, s57.d);
    public final /* synthetic */ d g;

    public fl1(d dVar, int i2, boolean z, boolean z2, bs8 bs8Var) {
        this.g = dVar;
        this.a = i2;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.yl1
    public final void a(am1 am1Var, a aVar) {
        this.g.b.a(am1Var, aVar);
    }

    @Override // defpackage.yl1
    public final void b() {
        this.g.z--;
    }

    @Override // defpackage.yl1
    public final boolean c() {
        return this.g.b.c();
    }

    @Override // defpackage.yl1
    public final boolean d() {
        return this.b;
    }

    @Override // defpackage.yl1
    public final boolean e() {
        return this.c;
    }

    @Override // defpackage.yl1
    public final yo7 f() {
        return (yo7) this.f.getValue();
    }

    @Override // defpackage.yl1
    public final int g() {
        return this.a;
    }

    @Override // defpackage.yl1
    public final CoroutineContext h() {
        return this.g.b.h();
    }

    @Override // defpackage.yl1
    public final void i(am1 am1Var) {
        d dVar = this.g;
        dVar.b.i(dVar.g);
        dVar.b.i(am1Var);
    }

    @Override // defpackage.yl1
    public final void j(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.yl1
    public final void k(d dVar) {
        this.e.add(dVar);
    }

    @Override // defpackage.yl1
    public final void l(am1 am1Var) {
        this.g.b.l(am1Var);
    }

    @Override // defpackage.yl1
    public final void m() {
        this.g.z++;
    }

    @Override // defpackage.yl1
    public final void n(d dVar) {
        HashSet hashSet = this.d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(dVar.c);
            }
        }
        xla.a(this.e).remove(dVar);
    }

    @Override // defpackage.yl1
    public final void o(am1 am1Var) {
        this.g.b.o(am1Var);
    }

    public final void p() {
        LinkedHashSet<d> linkedHashSet = this.e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet != null) {
            for (d dVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(dVar.c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
