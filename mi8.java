package defpackage;

import android.app.Application;
import com.facebook.react.b;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mi8 implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ le1 b;
    public final /* synthetic */ ReactHostImpl c;
    public final /* synthetic */ String d;

    public /* synthetic */ mi8(le1 le1Var, ReactHostImpl reactHostImpl, String str) {
        this.a = 1;
        this.b = le1Var;
        this.c = reactHostImpl;
        this.d = str;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        switch (this.a) {
            case 0:
                ReactHostImpl reactHostImpl = this.c;
                le1 le1Var = this.b;
                String str = this.d;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                reactHostImpl.n.e("getOrCreateDestroyTask()", "Starting React Native destruction");
                ReactInstance reactInstance = (ReactInstance) le1Var.invoke(b8aVar, "1: Starting destroy");
                reactHostImpl.l(reactInstance);
                if (reactHostImpl.v) {
                    FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
                    if (frameTimingsObserver != null) {
                        frameTimingsObserver.stop();
                    }
                    reactHostImpl.u = null;
                    ReactHostInspectorTarget reactHostInspectorTarget = reactHostImpl.t;
                    if (reactHostInspectorTarget != null) {
                        reactHostInspectorTarget.close();
                    }
                    reactHostImpl.t = null;
                }
                es0 es0Var = (es0) reactHostImpl.k.b();
                if (es0Var == null) {
                    reactHostImpl.i(null, "getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str));
                }
                reactHostImpl.n.e("getOrCreateDestroyTask()", "Move ReactHost to onHostDestroy()");
                reactHostImpl.o.u(es0Var);
                b8a b8aVar2 = b8a.g;
                return ds8.j(reactInstance);
            case 1:
                le1 le1Var2 = this.b;
                ReactHostImpl reactHostImpl2 = this.c;
                String str2 = this.d;
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                le1Var2.invoke(b8aVar, "3: Destroying ReactContext");
                Iterator it = reactHostImpl2.s.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                es0 es0Var2 = (es0) reactHostImpl2.k.b();
                if (es0Var2 == null) {
                    reactHostImpl2.i(null, "getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str2));
                }
                reactHostImpl2.n.e("getOrCreateDestroyTask()", "Destroying MemoryPressureRouter");
                b bVar = reactHostImpl2.g;
                Application application = reactHostImpl2.a;
                bVar.getClass();
                application.getClass();
                application.getApplicationContext().unregisterComponentCallbacks(bVar);
                if (es0Var2 != null) {
                    reactHostImpl2.n.e("getOrCreateDestroyTask()", "Resetting ReactContext ref");
                    reactHostImpl2.k.d();
                    reactHostImpl2.n.e("getOrCreateDestroyTask()", "Destroying ReactContext");
                }
                reactHostImpl2.j(null);
                lw8 lw8Var = lw8.a;
                synchronized (lw8.class) {
                    lw8.b.clear();
                }
                return b8aVar;
            default:
                ReactHostImpl reactHostImpl3 = this.c;
                le1 le1Var3 = this.b;
                String str3 = this.d;
                AtomicInteger atomicInteger3 = ReactHostImpl.z;
                a0b a0bVar = reactHostImpl3.n;
                a0bVar.e("getOrCreateReloadTask()", "Starting React Native reload");
                ReactInstance reactInstance2 = (ReactInstance) le1Var3.invoke(b8aVar, "1: Starting reload");
                reactHostImpl3.l(reactInstance2);
                es0 es0Var3 = (es0) reactHostImpl3.k.b();
                if (es0Var3 == null) {
                    reactHostImpl3.i(null, "getOrCreateReloadTask()", "ReactContext is null. Reload reason: ".concat(str3));
                }
                if (es0Var3 != null && ((LifecycleState) reactHostImpl3.o.c) == LifecycleState.RESUMED) {
                    a0bVar.e("getOrCreateReloadTask()", "Calling ReactContext.onHostPause()");
                    es0Var3.onHostPause();
                }
                b8a b8aVar3 = b8a.g;
                return ds8.j(reactInstance2);
        }
    }

    public /* synthetic */ mi8(ReactHostImpl reactHostImpl, le1 le1Var, String str, int i2) {
        this.a = i2;
        this.c = reactHostImpl;
        this.b = le1Var;
        this.d = str;
    }
}
