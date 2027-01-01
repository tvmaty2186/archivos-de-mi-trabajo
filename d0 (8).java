package androidx.fragment.app;

import android.view.ViewGroup;
import defpackage.hr9;
import defpackage.js1;
import defpackage.kr9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public SpecialEffectsController$Operation$State a;
    public SpecialEffectsController$Operation$LifecycleImpact b;
    public final Fragment c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f235i;
    public final ArrayList j;
    public final ArrayList k;
    public final y l;

    public d0(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, y yVar) {
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        Fragment fragment = yVar.c;
        fragment.getClass();
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        fragment.getClass();
        this.a = specialEffectsController$Operation$State;
        this.b = specialEffectsController$Operation$LifecycleImpact;
        this.c = fragment;
        this.d = new ArrayList();
        this.f235i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.l = yVar;
    }

    public final void a(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f234h = false;
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        Iterator it = CollectionsKt.q0(this.k).iterator();
        while (it.hasNext()) {
            ((hr9) it.next()).a(viewGroup);
        }
    }

    public final void b() {
        this.f234h = false;
        if (!this.f) {
            if (w.J(2)) {
                toString();
            }
            this.f = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
        }
        this.c.mTransitioning = false;
        this.l.i();
    }

    public final void c(hr9 hr9Var) {
        hr9Var.getClass();
        ArrayList arrayList = this.j;
        if (arrayList.remove(hr9Var) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        int i2 = kr9.$EnumSwitchMapping$0[specialEffectsController$Operation$LifecycleImpact.ordinal()];
        Fragment fragment = this.c;
        if (i2 == 1) {
            if (this.a == SpecialEffectsController$Operation$State.REMOVED) {
                if (w.J(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.b);
                }
                this.a = SpecialEffectsController$Operation$State.VISIBLE;
                this.b = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                this.f235i = true;
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (w.J(2)) {
                Objects.toString(fragment);
                Objects.toString(this.a);
                Objects.toString(this.b);
            }
            this.a = SpecialEffectsController$Operation$State.REMOVED;
            this.b = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
            this.f235i = true;
            return;
        }
        if (i2 == 3 && this.a != SpecialEffectsController$Operation$State.REMOVED) {
            if (w.J(2)) {
                Objects.toString(fragment);
                Objects.toString(this.a);
                Objects.toString(specialEffectsController$Operation$State);
            }
            this.a = specialEffectsController$Operation$State;
        }
    }

    public final String toString() {
        StringBuilder sbO = js1.o("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbO.append(this.a);
        sbO.append(" lifecycleImpact = ");
        sbO.append(this.b);
        sbO.append(" fragment = ");
        sbO.append(this.c);
        sbO.append('}');
        return sbO.toString();
    }
}
