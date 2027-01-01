package defpackage;

import android.os.Handler;
import android.os.Trace;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bj3 implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f357h = UiThreadUtil.getUiThreadHandler();
    public final ReactApplicationContext a;
    public final EventEmitterImpl b;
    public final CopyOnWriteArrayList c;
    public final CopyOnWriteArrayList d;
    public final dc3 e;
    public boolean f;
    public final aj3 g;

    public bj3(ReactApplicationContext reactApplicationContext, FabricEventEmitter fabricEventEmitter) {
        this.a = reactApplicationContext;
        EventEmitterImpl eventEmitterImpl = new EventEmitterImpl(reactApplicationContext);
        this.b = eventEmitterImpl;
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.e = new dc3(this, 1);
        this.g = new aj3(this, 1);
        reactApplicationContext.addLifecycleEventListener(this);
        eventEmitterImpl.registerFabricEventEmitter(fabricEventEmitter);
    }

    public final void a() {
        UiThreadUtil.assertOnUiThread();
        if (!d12.c.useOptimizedEventBatchingOnAndroid()) {
            this.e.c = true;
        } else {
            this.f = false;
            f357h.removeCallbacks(this.g);
        }
    }

    public final void b() {
        if (d12.c.useOptimizedEventBatchingOnAndroid()) {
            if (this.f) {
                return;
            }
            this.f = true;
            f357h.postAtFrontOfQueue(this.g);
            return;
        }
        dc3 dc3Var = this.e;
        if (dc3Var.b) {
            return;
        }
        if (!((bj3) dc3Var.d).a.isOnUiQueueThread()) {
            ((bj3) dc3Var.d).a.runOnUiQueueThread(new qo2(dc3Var, 22));
            return;
        }
        if (dc3Var.b) {
            return;
        }
        dc3Var.b = true;
        fh8 fh8Var = fh8.f;
        if (fh8Var != null) {
            fh8Var.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((bj3) dc3Var.d).e);
        } else {
            j2b.h("ReactChoreographer needs to be initialized.");
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void c() {
        this.b.registerFabricEventEmitter(null);
        UiThreadUtil.runOnUiThread(new aj3(this, 0));
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void d(wb3 wb3Var) {
        Iterator it = this.c.iterator();
        it.getClass();
        while (it.hasNext()) {
            wv6 wv6Var = (wv6) it.next();
            wv6Var.getClass();
            if (UiThreadUtil.isOnUiThread()) {
                wv6Var.k(wb3Var);
            } else {
                UiThreadUtil.runOnUiThread(new oi5(18, wv6Var, wb3Var));
            }
        }
        if (wb3Var.d()) {
            Trace.beginSection(rv.r0("FabricEventDispatcher.dispatchSynchronous('" + wb3Var.i() + "')"));
            try {
                UIManager uIManagerZ = jr0.z(this.a, 2, true);
                if (uIManagerZ instanceof d4a) {
                    ((d4a) uIManagerZ).receiveEvent(wb3Var.b, wb3Var.c, wb3Var.i(), wb3Var.a(), wb3Var.h(), wb3Var.g(), true);
                } else {
                    ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            wb3Var.c(this.b);
        }
        wb3Var.a = false;
        wb3Var.j();
        b();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void f(wv6 wv6Var) {
        this.c.add(wv6Var);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        a();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        a();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        b();
        if (d12.c.useOptimizedEventBatchingOnAndroid()) {
            return;
        }
        this.e.c = false;
    }
}
