package defpackage;

import android.os.Looper;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fs5 extends qr5 {
    public final boolean b = true;
    public hk3 c = new hk3();
    public Lifecycle$State d;
    public final WeakReference e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2795i;
    public final f0 j;

    public fs5(ds5 ds5Var) {
        Lifecycle$State lifecycle$State = Lifecycle$State.INITIALIZED;
        this.d = lifecycle$State;
        this.f2795i = new ArrayList();
        this.e = new WeakReference(ds5Var);
        this.j = abc.d(lifecycle$State);
    }

    @Override // defpackage.qr5
    public final void a(LifecycleObserver lifecycleObserver) {
        LifecycleEventObserver qw3Var;
        ds5 ds5Var;
        lifecycleObserver.getClass();
        e("addObserver");
        Lifecycle$State lifecycle$State = this.d;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.DESTROYED;
        if (lifecycle$State != lifecycle$State2) {
            lifecycle$State2 = Lifecycle$State.INITIALIZED;
        }
        lifecycle$State2.getClass();
        es5 es5Var = new es5();
        HashMap map = hs5.a;
        boolean z = lifecycleObserver instanceof LifecycleEventObserver;
        boolean z2 = lifecycleObserver instanceof e92;
        if (z && z2) {
            qw3Var = new g92((e92) lifecycleObserver, (LifecycleEventObserver) lifecycleObserver);
        } else if (z2) {
            qw3Var = new g92((e92) lifecycleObserver, (LifecycleEventObserver) null);
        } else if (z) {
            qw3Var = (LifecycleEventObserver) lifecycleObserver;
        } else {
            Class<?> cls = lifecycleObserver.getClass();
            int i2 = 2;
            if (hs5.b(cls) == 2) {
                Object obj = hs5.b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    hs5.a((Constructor) list.get(0), lifecycleObserver);
                    throw null;
                }
                int size = list.size();
                o64[] o64VarArr = new o64[size];
                if (size > 0) {
                    hs5.a((Constructor) list.get(0), lifecycleObserver);
                    throw null;
                }
                qw3Var = new wc(o64VarArr, i2);
            } else {
                qw3Var = new qw3(lifecycleObserver);
            }
        }
        es5Var.b = qw3Var;
        es5Var.a = lifecycle$State2;
        if (((es5) this.c.putIfAbsent(lifecycleObserver, es5Var)) == null && (ds5Var = (ds5) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            Lifecycle$State lifecycle$StateD = d(lifecycleObserver);
            this.f++;
            while (es5Var.a.compareTo(lifecycle$StateD) < 0 && this.c.e.containsKey(lifecycleObserver)) {
                Lifecycle$State lifecycle$State3 = es5Var.a;
                ArrayList arrayList = this.f2795i;
                arrayList.add(lifecycle$State3);
                nr5 nr5Var = Lifecycle$Event.Companion;
                Lifecycle$State lifecycle$State4 = es5Var.a;
                nr5Var.getClass();
                Lifecycle$Event lifecycle$EventB = nr5.b(lifecycle$State4);
                if (lifecycle$EventB == null) {
                    x7c.j(es5Var.a, "no event up from ");
                    return;
                } else {
                    es5Var.a(ds5Var, lifecycle$EventB);
                    arrayList.remove(arrayList.size() - 1);
                    lifecycle$StateD = d(lifecycleObserver);
                }
            }
            if (!z3) {
                i();
            }
            this.f--;
        }
    }

    @Override // defpackage.qr5
    public final Lifecycle$State b() {
        return this.d;
    }

    @Override // defpackage.qr5
    public final void c(LifecycleObserver lifecycleObserver) {
        lifecycleObserver.getClass();
        e("removeObserver");
        this.c.c(lifecycleObserver);
    }

    public final Lifecycle$State d(LifecycleObserver lifecycleObserver) {
        es5 es5Var;
        HashMap map = this.c.e;
        z39 z39Var = map.containsKey(lifecycleObserver) ? ((z39) map.get(lifecycleObserver)).d : null;
        Lifecycle$State lifecycle$State = (z39Var == null || (es5Var = (es5) z39Var.b) == null) ? null : es5Var.a;
        ArrayList arrayList = this.f2795i;
        Lifecycle$State lifecycle$State2 = arrayList.isEmpty() ? null : (Lifecycle$State) yz0.e(1, arrayList);
        Lifecycle$State lifecycle$State3 = this.d;
        lifecycle$State3.getClass();
        if (lifecycle$State == null || lifecycle$State.compareTo(lifecycle$State3) >= 0) {
            lifecycle$State = lifecycle$State3;
        }
        return (lifecycle$State2 == null || lifecycle$State2.compareTo(lifecycle$State) >= 0) ? lifecycle$State : lifecycle$State2;
    }

    public final void e(String str) {
        if (this.b) {
            tx.z().j.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            zg0.u(yz0.h("Method ", str, " must be called on the main thread"));
        }
    }

    public final void f(Lifecycle$Event lifecycle$Event) {
        lifecycle$Event.getClass();
        e("handleLifecycleEvent");
        g(lifecycle$Event.getTargetState());
    }

    public final void g(Lifecycle$State lifecycle$State) {
        if (this.d == lifecycle$State) {
            return;
        }
        ds5 ds5Var = (ds5) this.e.get();
        Lifecycle$State lifecycle$State2 = this.d;
        lifecycle$State2.getClass();
        lifecycle$State.getClass();
        if (lifecycle$State2 == Lifecycle$State.INITIALIZED && lifecycle$State == Lifecycle$State.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + Lifecycle$State.CREATED + "' to be moved to '" + lifecycle$State + "' in component " + ds5Var).toString());
        }
        Lifecycle$State lifecycle$State3 = Lifecycle$State.DESTROYED;
        if (lifecycle$State2 == lifecycle$State3 && lifecycle$State2 != lifecycle$State) {
            throw new IllegalStateException(("State is '" + lifecycle$State3 + "' and cannot be moved to `" + lifecycle$State + "` in component " + ds5Var).toString());
        }
        this.d = lifecycle$State;
        if (this.g || this.f != 0) {
            this.f2794h = true;
            return;
        }
        this.g = true;
        i();
        this.g = false;
        if (this.d == lifecycle$State3) {
            this.c = new hk3();
        }
    }

    public final void h(Lifecycle$State lifecycle$State) {
        lifecycle$State.getClass();
        e("setCurrentState");
        g(lifecycle$State);
    }

    public final void i() {
        ds5 ds5Var = (ds5) this.e.get();
        if (ds5Var == null) {
            j2b.h("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (this.c.size() != 0) {
            z39 z39Var = this.c.a;
            z39Var.getClass();
            Lifecycle$State lifecycle$State = ((es5) z39Var.b).a;
            z39 z39Var2 = this.c.b;
            z39Var2.getClass();
            Lifecycle$State lifecycle$State2 = ((es5) z39Var2.b).a;
            if (lifecycle$State == lifecycle$State2 && this.d == lifecycle$State2) {
                break;
            }
            this.f2794h = false;
            Lifecycle$State lifecycle$State3 = this.d;
            z39 z39Var3 = this.c.a;
            z39Var3.getClass();
            int iCompareTo = lifecycle$State3.compareTo(((es5) z39Var3.b).a);
            ArrayList arrayList = this.f2795i;
            if (iCompareTo < 0) {
                hk3 hk3Var = this.c;
                y39 y39Var = new y39(hk3Var.b, hk3Var.a, 1);
                hk3Var.c.put(y39Var, Boolean.FALSE);
                while (y39Var.hasNext() && !this.f2794h) {
                    Map.Entry entry = (Map.Entry) y39Var.next();
                    entry.getClass();
                    LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
                    es5 es5Var = (es5) entry.getValue();
                    while (es5Var.a.compareTo(this.d) > 0 && !this.f2794h && this.c.e.containsKey(lifecycleObserver)) {
                        nr5 nr5Var = Lifecycle$Event.Companion;
                        Lifecycle$State lifecycle$State4 = es5Var.a;
                        nr5Var.getClass();
                        Lifecycle$Event lifecycle$EventA = nr5.a(lifecycle$State4);
                        if (lifecycle$EventA == null) {
                            x7c.j(es5Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(lifecycle$EventA.getTargetState());
                            es5Var.a(ds5Var, lifecycle$EventA);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            z39 z39Var4 = this.c.b;
            if (!this.f2794h && z39Var4 != null && this.d.compareTo(((es5) z39Var4.b).a) > 0) {
                hk3 hk3Var2 = this.c;
                hk3Var2.getClass();
                a49 a49Var = new a49(hk3Var2);
                hk3Var2.c.put(a49Var, Boolean.FALSE);
                while (a49Var.hasNext() && !this.f2794h) {
                    Map.Entry entry2 = (Map.Entry) a49Var.next();
                    LifecycleObserver lifecycleObserver2 = (LifecycleObserver) entry2.getKey();
                    es5 es5Var2 = (es5) entry2.getValue();
                    while (es5Var2.a.compareTo(this.d) < 0 && !this.f2794h && this.c.e.containsKey(lifecycleObserver2)) {
                        arrayList.add(es5Var2.a);
                        nr5 nr5Var2 = Lifecycle$Event.Companion;
                        Lifecycle$State lifecycle$State5 = es5Var2.a;
                        nr5Var2.getClass();
                        Lifecycle$Event lifecycle$EventB = nr5.b(lifecycle$State5);
                        if (lifecycle$EventB == null) {
                            x7c.j(es5Var2.a, "no event up from ");
                            return;
                        } else {
                            es5Var2.a(ds5Var, lifecycle$EventB);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
        this.f2794h = false;
        this.j.j(this.d);
    }
}
