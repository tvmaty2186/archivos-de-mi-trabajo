package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g3a {
    public static final /* synthetic */ int p = 0;
    public qba c;
    public nh5 f;
    public final mab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RootViewManager f2825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public gz6 f2826i;
    public gr9 m;
    public final int o;
    public volatile boolean a = false;
    public volatile boolean b = false;
    public ConcurrentHashMap d = new ConcurrentHashMap();
    public final ArrayDeque e = new ArrayDeque();
    public final HashSet j = new HashSet();
    public final HashSet k = new HashSet();
    public final HashSet l = new HashSet();
    public final gr9 n = new gr9();

    public g3a(int i2, nh5 nh5Var, mab mabVar, RootViewManager rootViewManager, gz6 gz6Var, qba qbaVar) {
        this.o = i2;
        this.f = nh5Var;
        this.g = mabVar;
        this.f2825h = rootViewManager;
        this.f2826i = gz6Var;
        this.c = qbaVar;
    }

    public static void f(ViewGroup viewGroup) {
        int id = viewGroup.getId();
        StringBuilder sbM = js1.m(id, "  <ViewGroup tag=", " class=");
        sbM.append(viewGroup.getClass().toString());
        sbM.append(">");
        xi3.f("g3a", sbM.toString());
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            StringBuilder sbM2 = js1.m(i2, "     <View idx=", " tag=");
            sbM2.append(viewGroup.getChildAt(i2).getId());
            sbM2.append(" class=");
            sbM2.append(viewGroup.getChildAt(i2).getClass().toString());
            sbM2.append(">");
            xi3.f("g3a", sbM2.toString());
        }
        xi3.f("g3a", "  </ViewGroup tag=" + id + ">");
        xi3.f("g3a", "Displaying Ancestors:");
        for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            StringBuilder sbM3 = js1.m(viewGroup2 == null ? -1 : viewGroup2.getId(), "<ViewParent tag=", " class=");
            sbM3.append(parent.getClass().toString());
            sbM3.append(">");
            xi3.f("g3a", sbM3.toString());
        }
    }

    public static void g(f3a f3aVar) {
        pv9 pv9Var = f3aVar.f;
        if (pv9Var != null) {
            pv9Var.destroyState();
            f3aVar.f = null;
        }
        EventEmitterWrapper eventEmitterWrapper = f3aVar.g;
        if (eventEmitterWrapper != null) {
            eventEmitterWrapper.destroy();
            f3aVar.g = null;
        }
        ViewManager viewManager = f3aVar.d;
        if (f3aVar.c || viewManager == null) {
            return;
        }
        viewManager.onDropViewInstance(f3aVar.a);
    }

    public final void a(qba qbaVar, View view) {
        this.c = qbaVar;
        if (this.a) {
            return;
        }
        this.d.put(Integer.valueOf(this.o), new f3a(this.o, view, this.f2825h, true));
        qba qbaVar2 = this.c;
        yzb.f(qbaVar2);
        gk8 gk8Var = new gk8(this, qbaVar2, view);
        if (UiThreadUtil.isOnUiThread()) {
            gk8Var.run();
        } else {
            UiThreadUtil.runOnUiThread(gk8Var);
        }
    }

    public final void b(String str, int i2, ReadableMap readableMap, pv9 pv9Var, EventEmitterWrapper eventEmitterWrapper, boolean z) {
        Trace.beginSection(rv.r0("SurfaceMountingManager::createViewUnsafe(" + str + ")"));
        try {
            bl8 bl8Var = new bl8(readableMap);
            f3a f3aVar = new f3a(i2);
            f3aVar.e = bl8Var;
            f3aVar.f = pv9Var;
            f3aVar.g = eventEmitterWrapper;
            this.d.put(Integer.valueOf(i2), f3aVar);
            if (z) {
                ViewManager viewManagerA = this.g.a(str);
                f3aVar.a = viewManagerA.createView(i2, this.c, bl8Var, pv9Var, this.f);
                f3aVar.d = viewManagerA;
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void c(int i2) {
        UiThreadUtil.assertOnUiThread();
        if (this.a) {
            return;
        }
        if (d12.c.overrideBySynchronousMountPropsAtMountingAndroid() && this.n.b(i2)) {
            gr9 gr9Var = this.n;
            int iJ = abc.j(gr9Var.d, i2, gr9Var.b);
            if (iJ >= 0) {
                Object[] objArr = gr9Var.c;
                Object obj = objArr[iJ];
                Object obj2 = yk7.e;
                if (obj != obj2) {
                    objArr[iJ] = obj2;
                    gr9Var.a = true;
                }
            }
        }
        f3a f3aVarD = d(i2);
        if (f3aVarD == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(ij6.k(i2, "Unable to find viewState for tag: ", " for deleteView")));
        } else if (this.k.contains(Integer.valueOf(i2))) {
            this.l.add(Integer.valueOf(i2));
        } else {
            this.d.remove(Integer.valueOf(i2));
            g(f3aVarD);
        }
    }

    public final f3a d(int i2) {
        ConcurrentHashMap concurrentHashMap = this.d;
        if (concurrentHashMap == null) {
            return null;
        }
        return (f3a) concurrentHashMap.get(Integer.valueOf(i2));
    }

    public final f3a e(int i2) {
        f3a f3aVar = (f3a) this.d.get(Integer.valueOf(i2));
        if (f3aVar != null) {
            return f3aVar;
        }
        StringBuilder sbM = js1.m(i2, "Unable to find viewState for tag ", ". Surface stopped: ");
        sbM.append(this.a);
        throw new RetryableMountingLayerException(sbM.toString());
    }

    public final void h(int i2, int i3) {
        if (this.a) {
            return;
        }
        f3a f3aVarE = e(i2);
        if (f3aVarE.d == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewState manager for tag ", i2));
        }
        View view = f3aVarE.a;
        if (view == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewState view for tag ", i2));
        }
        view.sendAccessibilityEvent(i3);
    }

    public final void i(int i2, ReadableMap readableMap, Boolean bool) {
        if (this.a) {
            return;
        }
        f3a f3aVarE = e(i2);
        if (d12.c.overrideBySynchronousMountPropsAtMountingAndroid() && !bool.booleanValue() && this.n.b(i2)) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.merge(readableMap);
            Map map = (Map) this.n.c(i2);
            yzb.f(map);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (writableNativeMap.hasKey(str)) {
                    Object value = entry.getValue();
                    if (str.equals("transform")) {
                        WritableNativeArray writableNativeArray = new WritableNativeArray();
                        ArrayList arrayList = (ArrayList) value;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            if (obj instanceof HashMap) {
                                WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                                for (Map.Entry entry2 : ((HashMap) obj).entrySet()) {
                                    if (entry2.getValue() instanceof String) {
                                        writableNativeMap2.putString((String) entry2.getKey(), (String) entry2.getValue());
                                    } else if (entry2.getValue() instanceof Number) {
                                        writableNativeMap2.putDouble((String) entry2.getKey(), ((Number) entry2.getValue()).doubleValue());
                                    }
                                }
                                writableNativeArray.pushMap(writableNativeMap2);
                            }
                        }
                        writableNativeMap.putArray(str, writableNativeArray);
                    } else if (str.equals("opacity")) {
                        writableNativeMap.putDouble(str, ((Number) value).doubleValue());
                    }
                }
            }
            f3aVarE.e = new bl8(writableNativeMap);
        } else {
            f3aVarE.e = new bl8(readableMap);
        }
        View view = f3aVarE.a;
        if (view == null) {
            j2b.h(ij6.k(i2, "Unable to find view for tag [", "]"));
            return;
        }
        ViewManager viewManager = f3aVarE.d;
        yzb.f(viewManager);
        viewManager.updateProperties(view, f3aVarE.e);
    }
}
