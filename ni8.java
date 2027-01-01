package defpackage;

import com.facebook.react.b;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ni8 implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ le1 b;
    public final /* synthetic */ ReactHostImpl c;

    public /* synthetic */ ni8(le1 le1Var, ReactHostImpl reactHostImpl, int i2) {
        this.a = i2;
        this.b = le1Var;
        this.c = reactHostImpl;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        switch (this.a) {
            case 0:
                le1 le1Var = this.b;
                ReactHostImpl reactHostImpl = this.c;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                ReactInstance reactInstance = (ReactInstance) le1Var.invoke(b8aVar, "2: Stopping surfaces");
                if (reactInstance == null) {
                    reactHostImpl.i(null, "getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null");
                } else {
                    reactHostImpl.k("getOrCreateDestroyTask()", reactInstance);
                    synchronized (reactHostImpl.f936h) {
                        reactHostImpl.f936h.clear();
                        Unit unit = Unit.a;
                    }
                }
                return b8aVar;
            case 1:
                le1 le1Var2 = this.b;
                ReactHostImpl reactHostImpl2 = this.c;
                a0b a0bVar = reactHostImpl2.n;
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                ReactInstance reactInstance2 = (ReactInstance) le1Var2.invoke(b8aVar, "4: Destroying ReactInstance");
                if (reactInstance2 == null) {
                    reactHostImpl2.i(null, "getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null");
                } else {
                    a0bVar.e("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                    reactHostImpl2.j = null;
                    a0bVar.e("getOrCreateDestroyTask()", "Destroying ReactInstance");
                    reactInstance2.c();
                }
                a0bVar.e("getOrCreateDestroyTask()", "Resetting start/destroy task ref");
                reactHostImpl2.w = null;
                reactHostImpl2.y = null;
                return b8aVar;
            case 2:
                le1 le1Var3 = this.b;
                ReactHostImpl reactHostImpl3 = this.c;
                AtomicInteger atomicInteger3 = ReactHostImpl.z;
                ReactInstance reactInstance3 = (ReactInstance) le1Var3.invoke(b8aVar, "2: Surface shutdown");
                if (reactInstance3 == null) {
                    reactHostImpl3.i(null, "getOrCreateReloadTask()", "Skipping surface shutdown: ReactInstance null");
                } else {
                    reactHostImpl3.k("getOrCreateReloadTask()", reactInstance3);
                }
                return b8aVar;
            case 3:
                le1 le1Var4 = this.b;
                ReactHostImpl reactHostImpl4 = this.c;
                AtomicInteger atomicInteger4 = ReactHostImpl.z;
                le1Var4.invoke(b8aVar, "3: Destroying ReactContext");
                CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl4.s;
                as0 as0Var = reactHostImpl4.k;
                a0b a0bVar2 = reactHostImpl4.n;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                ri8 ri8Var = reactHostImpl4.p;
                if (ri8Var != null) {
                    a0bVar2.e("getOrCreateReloadTask()", "Removing memory pressure listener");
                    b bVar = reactHostImpl4.g;
                    bVar.getClass();
                    bVar.a.remove(ri8Var);
                }
                if (((es0) as0Var.b()) != null) {
                    a0bVar2.e("getOrCreateReloadTask()", "Resetting ReactContext ref");
                    as0Var.d();
                    a0bVar2.e("getOrCreateReloadTask()", "Destroying ReactContext");
                }
                return b8aVar;
            case 4:
                le1 le1Var5 = this.b;
                ReactHostImpl reactHostImpl5 = this.c;
                a0b a0bVar3 = reactHostImpl5.n;
                AtomicInteger atomicInteger5 = ReactHostImpl.z;
                ReactInstance reactInstance4 = (ReactInstance) le1Var5.invoke(b8aVar, "4: Destroying ReactInstance");
                if (reactInstance4 == null) {
                    reactHostImpl5.i(null, "getOrCreateReloadTask()", "Skipping ReactInstance.destroy(): ReactInstance null");
                } else {
                    a0bVar3.e("getOrCreateReloadTask()", "Resetting ReactInstance ptr");
                    reactHostImpl5.j = null;
                    a0bVar3.e("getOrCreateReloadTask()", "Destroying ReactInstance");
                    reactInstance4.c();
                }
                a0bVar3.e("getOrCreateReloadTask()", "Resetting start task ref");
                reactHostImpl5.w = null;
                a0bVar3.e("getOrCreateReactInstanceTask()", null);
                return (b8a) reactHostImpl5.f937i.c(new li8(reactHostImpl5, 0));
            default:
                le1 le1Var6 = this.b;
                ReactHostImpl reactHostImpl6 = this.c;
                AtomicInteger atomicInteger6 = ReactHostImpl.z;
                ReactInstance reactInstance5 = (ReactInstance) le1Var6.invoke(b8aVar, "5: Restarting surfaces");
                if (reactInstance5 == null) {
                    reactHostImpl6.i(null, "getOrCreateReloadTask()", "Skipping surface restart: ReactInstance null");
                } else {
                    reactHostImpl6.n.e("getOrCreateReloadTask()", "Restarting previously running React Native Surfaces");
                    synchronized (reactHostImpl6.f936h) {
                        try {
                            Iterator it2 = reactHostImpl6.f936h.iterator();
                            while (it2.hasNext()) {
                                reactInstance5.g((cl8) it2.next());
                            }
                            Unit unit2 = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return b8aVar;
        }
    }
}
