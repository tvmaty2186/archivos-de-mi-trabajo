package defpackage;

import android.os.Trace;
import com.facebook.react.b;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ki8 implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ ki8(ReactHostImpl reactHostImpl, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, ri8] */
    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        int i2 = this.a;
        int i3 = 2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        vi8 vi8Var = null;
        final ReactHostImpl reactHostImpl = this.b;
        switch (i2) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                return reactHostImpl.e("ReactHostImpl.invalidate()", null);
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                if (!b8aVar.f()) {
                    return b8aVar;
                }
                Exception excC = b8aVar.c();
                if (excC == null) {
                    j2b.h("Required value was null.");
                    return null;
                }
                DefaultReactHostDelegate defaultReactHostDelegate = reactHostImpl.b;
                defaultReactHostDelegate.getClass();
                defaultReactHostDelegate.d.invoke(excC);
                return reactHostImpl.e("Reload failed", excC);
            case 2:
                AtomicInteger atomicInteger3 = ReactHostImpl.z;
                Object objD = b8aVar.d();
                if (objD != null) {
                    JSBundleLoader jSBundleLoader = (JSBundleLoader) objD;
                    as0 as0Var = reactHostImpl.k;
                    jh2 jh2Var = reactHostImpl.f;
                    a0b a0bVar = reactHostImpl.n;
                    es0 es0Var = (es0) as0Var.c(new li8(reactHostImpl, c2 == true ? 1 : 0));
                    es0Var.setJSExceptionHandler(jh2Var);
                    a0bVar.e("getOrCreateReactInstanceTask()", "Creating ReactInstance");
                    DefaultReactHostDelegate defaultReactHostDelegate2 = reactHostImpl.b;
                    ComponentFactory componentFactory = reactHostImpl.c;
                    jh2 jh2Var2 = reactHostImpl.f;
                    li8 li8Var = new li8(reactHostImpl, i3);
                    if (reactHostImpl.t == null && InspectorFlags.getFuseboxEnabled()) {
                        ReactHostInspectorTarget reactHostInspectorTarget = new ReactHostInspectorTarget(reactHostImpl);
                        reactHostInspectorTarget.registerTracingStateListener(new hf6(5, reactHostImpl, reactHostInspectorTarget));
                        reactHostImpl.t = reactHostInspectorTarget;
                    }
                    ReactInstance reactInstance = new ReactInstance(es0Var, defaultReactHostDelegate2, componentFactory, jh2Var2, li8Var, reactHostImpl.t);
                    reactHostImpl.j = reactInstance;
                    final WeakReference weakReference = new WeakReference(reactInstance);
                    ?? r1 = new MemoryPressureListener() { // from class: ri8
                        @Override // com.facebook.react.bridge.MemoryPressureListener
                        public final void handleMemoryPressure(int i4) {
                            reactHostImpl.d.execute(new s20(weakReference, i4, 19));
                        }
                    };
                    reactHostImpl.p = r1;
                    b bVar = reactHostImpl.g;
                    bVar.getClass();
                    CopyOnWriteArrayList copyOnWriteArrayList = bVar.a;
                    if (!copyOnWriteArrayList.contains(r1)) {
                        copyOnWriteArrayList.add(r1);
                    }
                    reactInstance.e.getNativeModulesQueueThread().runOnQueue(new yz7(reactInstance, 6));
                    a0bVar.e("getOrCreateReactInstanceTask()", "Loading JS Bundle");
                    Trace.beginSection(rv.r0("ReactInstance.loadJSBundle"));
                    jSBundleLoader.loadScript(new fo4(reactInstance));
                    Trace.endSection();
                    a0bVar.e("getOrCreateReactInstanceTask()", "DevSupportManager.onNewReactContextCreated()");
                    jh2Var.getClass();
                    es0Var.runOnJSQueueThread(new i98(c == true ? 1 : 0));
                    vi8Var = new vi8(reactInstance, es0Var, reactHostImpl.x != null);
                } else {
                    j2b.h("Required value was null.");
                }
                return vi8Var;
            default:
                pcc pccVar = jr0.f3418h;
                AtomicInteger atomicInteger4 = ReactHostImpl.z;
                if (!b8aVar.f()) {
                    return b8aVar.b(new pi8(c3 == true ? 1 : 0), pccVar);
                }
                Exception excC2 = b8aVar.c();
                if (excC2 == null) {
                    j2b.h("Required value was null.");
                    return null;
                }
                DefaultReactHostDelegate defaultReactHostDelegate3 = reactHostImpl.b;
                defaultReactHostDelegate3.getClass();
                defaultReactHostDelegate3.d.invoke(excC2);
                return reactHostImpl.e("getOrCreateStartTask() failure: " + excC2.getMessage(), excC2).b(new w7a(excC2, i3), pccVar);
        }
    }
}
