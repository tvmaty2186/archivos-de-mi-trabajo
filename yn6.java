package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import com.facebook.react.bridge.ReactIgnorableMountingException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.ViewManager;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yn6 {
    public final ao6 a;
    public final oz6 b;
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final ConcurrentLinkedQueue d = new ConcurrentLinkedQueue();
    public final ConcurrentLinkedQueue e = new ConcurrentLinkedQueue();
    public boolean f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4648i;

    public yn6(ao6 ao6Var, oz6 oz6Var) {
        this.a = ao6Var;
        this.b = oz6Var;
    }

    public final void a(gw2 gw2Var) {
        gw2Var.getClass();
        if (d12.c.disableEarlyViewCommandExecution()) {
            this.d.add(gw2Var);
        } else {
            this.c.add(gw2Var);
        }
    }

    public final void b() throws IOException {
        g3a g3aVarA;
        rj8 rj8Var = d12.c;
        oz6 oz6Var = this.b;
        FabricUIManager fabricUIManager = (FabricUIManager) oz6Var.b;
        this.g = 0L;
        this.f4647h = SystemClock.uptimeMillis();
        List listC = kl4.c(this.c);
        List<MountItem> listC2 = kl4.c(this.d);
        if (listC2 == null && listC == null) {
            return;
        }
        Iterator it = fabricUIManager.mListeners.iterator();
        while (it.hasNext()) {
            ((UIManagerListener) it.next()).willMountItems(fabricUIManager);
        }
        nd4 nd4Var = new nd4(this, 25);
        if (listC != null) {
            Trace.beginSection(rv.r0("MountItemDispatcher::mountViews viewCommandMountItems"));
            Iterator it2 = listC.iterator();
            while (it2.hasNext()) {
                nd4Var.invoke((gw2) it2.next());
            }
            Trace.endSection();
        }
        List<MountItem> listC3 = kl4.c(this.e);
        if (listC3 != null) {
            Trace.beginSection(rv.r0("MountItemDispatcher::mountViews preMountItems"));
            for (MountItem mountItem : listC3) {
                if (rj8Var.enableFabricLogs()) {
                    kl4.i(mountItem, "dispatchMountItems: Executing preMountItem");
                }
                d(mountItem);
            }
            Trace.endSection();
        }
        int i2 = -1;
        if (listC2 != null) {
            Trace.beginSection(rv.r0("MountItemDispatcher::mountViews mountItems to execute"));
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (MountItem mountItem2 : listC2) {
                if (rj8Var.enableFabricLogs()) {
                    kl4.i(mountItem2, "dispatchMountItems: Executing mountItem");
                }
                gw2 gw2Var = mountItem2 instanceof gw2 ? (gw2) mountItem2 : null;
                if (gw2Var != null) {
                    nd4Var.invoke(gw2Var);
                } else {
                    try {
                        d(mountItem2);
                    } catch (Throwable th) {
                        xi3.g("MountItemDispatcher", "dispatchMountItems: caught exception, displaying mount state", th);
                        for (MountItem mountItem3 : listC2) {
                            if (mountItem3 == mountItem2) {
                                xi3.f("MountItemDispatcher", "dispatchMountItems: mountItem: next mountItem triggered exception!");
                            }
                            kl4.i(mountItem3, "dispatchMountItems: mountItem");
                        }
                        if (mountItem2.getSurfaceId() != i2 && (g3aVarA = this.a.a(mountItem2.getSurfaceId())) != null) {
                            xi3.h("g3a", "Views created for surface {%d}:", Integer.valueOf(g3aVarA.o));
                            for (f3a f3aVar : g3aVarA.d.values()) {
                                ViewManager viewManager = f3aVar.d;
                                String name = viewManager != null ? viewManager.getName() : null;
                                View view = f3aVar.a;
                                View view2 = view != null ? (View) view.getParent() : null;
                                rj8 rj8Var2 = rj8Var;
                                xi3.h("g3a", "<%s id=%d parentTag=%s isRoot=%b />", name, Integer.valueOf(f3aVar.b), view2 != null ? Integer.valueOf(view2.getId()) : null, Boolean.valueOf(f3aVar.c));
                                rj8Var = rj8Var2;
                            }
                        }
                        rj8 rj8Var3 = rj8Var;
                        if (!ReactIgnorableMountingException.INSTANCE.isIgnorable(th)) {
                            throw th;
                        }
                        ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", th);
                        rj8Var = rj8Var3;
                        i2 = -1;
                    }
                }
            }
            this.g = (SystemClock.uptimeMillis() - jUptimeMillis) + this.g;
            Trace.endSection();
        }
        Iterator it3 = fabricUIManager.mListeners.iterator();
        while (it3.hasNext()) {
            ((UIManagerListener) it3.next()).didMountItems(fabricUIManager);
        }
        if (listC2 == null || listC2.isEmpty()) {
            return;
        }
        for (MountItem mountItem4 : listC2) {
            if (mountItem4 != null && mountItem4.getSurfaceId() != -1 && !fabricUIManager.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem4.getSurfaceId()))) {
                fabricUIManager.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem4.getSurfaceId()));
            }
        }
        if (fabricUIManager.mMountNotificationScheduled || fabricUIManager.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
            return;
        }
        fabricUIManager.mMountNotificationScheduled = true;
        UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new qo2(oz6Var, 23));
    }

    public final void c(long j) {
        MountItem mountItem;
        this.f4648i = j;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.e;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long j2 = this.f4648i + 8333333;
        Trace.beginSection(rv.r0("MountItemDispatcher::premountViews"));
        this.f = true;
        while (System.nanoTime() <= j2 && (mountItem = (MountItem) concurrentLinkedQueue.poll()) != null) {
            try {
                if (d12.c.enableFabricLogs()) {
                    kl4.i(mountItem, "dispatchPreMountItems");
                }
                d(mountItem);
            } catch (Throwable th) {
                this.f = false;
                throw th;
            }
        }
        this.f = false;
        Trace.endSection();
    }

    public final void d(MountItem mountItem) {
        g3a g3aVarA = this.a.a(mountItem.getSurfaceId());
        boolean z = false;
        if (g3aVarA != null && !g3aVarA.a) {
            z = !g3aVarA.b;
        }
        if (!z) {
            mountItem.execute(this.a);
            return;
        }
        if (d12.c.enableFabricLogs()) {
            xi3.h("MountItemDispatcher", "executeOrEnqueue: Item execution delayed, surface %s is not ready yet", Integer.valueOf(mountItem.getSurfaceId()));
        }
        this.a.b(mountItem.getSurfaceId(), "MountItemDispatcher::executeOrEnqueue").e.add(mountItem);
    }

    public final void e() {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            b();
            this.f = false;
            FabricUIManager fabricUIManager = (FabricUIManager) this.b.b;
            Iterator it = fabricUIManager.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didDispatchMountItems(fabricUIManager);
            }
        } catch (Throwable th) {
            this.f = false;
            throw th;
        }
    }
}
