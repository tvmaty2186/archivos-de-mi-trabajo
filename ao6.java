package defpackage;

import android.view.View;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.uimanager.RootViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ao6 {
    public final mab a;
    public final gz6 b;
    public final ConcurrentHashMap c;
    public final CopyOnWriteArrayList d;
    public g3a e;
    public g3a f;
    public final nh5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RootViewManager f287h;

    public ao6(mab mabVar, gz6 gz6Var) {
        mabVar.getClass();
        this.a = mabVar;
        this.b = gz6Var;
        this.c = new ConcurrentHashMap();
        this.d = new CopyOnWriteArrayList();
        this.g = new nh5();
        this.f287h = new RootViewManager();
    }

    public final g3a a(int i2) {
        g3a g3aVar = this.f;
        if (g3aVar != null && g3aVar.o == i2) {
            return g3aVar;
        }
        g3a g3aVar2 = this.e;
        if (g3aVar2 != null && g3aVar2.o == i2) {
            return g3aVar2;
        }
        g3a g3aVar3 = (g3a) this.c.get(Integer.valueOf(i2));
        this.f = g3aVar3;
        return g3aVar3;
    }

    public final g3a b(int i2, String str) {
        g3a g3aVarA = a(i2);
        if (g3aVarA != null) {
            return g3aVarA;
        }
        throw new RetryableMountingLayerException(jl5.f(i2, "Unable to find SurfaceMountingManager for surfaceId: [", "]. Context: ", str));
    }

    public final g3a c(int i2) {
        boolean zContainsKey;
        boolean zContainsKey2;
        g3a g3aVar = this.e;
        if (g3aVar != null) {
            gr9 gr9Var = g3aVar.m;
            if (gr9Var == null || !gr9Var.b(i2)) {
                ConcurrentHashMap concurrentHashMap = g3aVar.d;
                zContainsKey2 = concurrentHashMap == null ? false : concurrentHashMap.containsKey(Integer.valueOf(i2));
            } else {
                zContainsKey2 = true;
            }
            if (zContainsKey2) {
                return this.e;
            }
        }
        Iterator it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            g3a g3aVar2 = (g3a) ((Map.Entry) it.next()).getValue();
            if (g3aVar2 != this.e) {
                gr9 gr9Var2 = g3aVar2.m;
                if (gr9Var2 == null || !gr9Var2.b(i2)) {
                    ConcurrentHashMap concurrentHashMap2 = g3aVar2.d;
                    zContainsKey = concurrentHashMap2 == null ? false : concurrentHashMap2.containsKey(Integer.valueOf(i2));
                } else {
                    zContainsKey = true;
                }
                if (zContainsKey) {
                    if (this.e == null) {
                        this.e = g3aVar2;
                    }
                    return g3aVar2;
                }
            }
        }
        return null;
    }

    public final g3a d(int i2) {
        g3a g3aVarC = c(i2);
        if (g3aVarC != null) {
            return g3aVarC;
        }
        throw new RetryableMountingLayerException(ij6.k(i2, "Unable to find SurfaceMountingManager for tag: [", "]"));
    }

    public final void e(int i2, qba qbaVar, View view) {
        g3a g3aVar = new g3a(i2, this.g, this.a, this.f287h, this.b, qbaVar);
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = this.c;
        concurrentHashMap.putIfAbsent(numValueOf, g3aVar);
        if (concurrentHashMap.get(Integer.valueOf(i2)) != g3aVar) {
            ReactSoftExceptionLogger.logSoftException("ao6", new IllegalStateException(ij6.k(i2, "Called startSurface more than once for the SurfaceId [", "]")));
        }
        this.e = (g3a) concurrentHashMap.get(Integer.valueOf(i2));
        if (view != null) {
            g3aVar.a(qbaVar, view);
        }
    }

    public final void f(int i2) {
        g3a g3aVar = (g3a) this.c.get(Integer.valueOf(i2));
        if (g3aVar == null) {
            ReactSoftExceptionLogger.logSoftException("ao6", new IllegalStateException(ij6.k(i2, "Cannot call stopSurface on non-existent surface: [", "]")));
            return;
        }
        while (true) {
            int size = this.d.size();
            CopyOnWriteArrayList copyOnWriteArrayList = this.d;
            if (size < 15) {
                copyOnWriteArrayList.add(Integer.valueOf(i2));
                xi3.f("g3a", "Stopping surface [" + g3aVar.o + "]");
                if (!g3aVar.a) {
                    g3aVar.a = true;
                    for (f3a f3aVar : g3aVar.d.values()) {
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
                    }
                    rz9 rz9Var = new rz9(g3aVar, 3);
                    if (UiThreadUtil.isOnUiThread()) {
                        rz9Var.run();
                    } else {
                        UiThreadUtil.runOnUiThread(rz9Var);
                    }
                }
                if (this.e == g3aVar) {
                    this.e = null;
                }
                if (this.f == g3aVar) {
                    this.f = null;
                    return;
                }
                return;
            }
            Integer num = (Integer) copyOnWriteArrayList.get(0);
            if (num == null) {
                j2b.h("Required value was null.");
                return;
            } else {
                this.c.remove(num);
                this.d.remove(num);
                xi3.a(num, "ao6", "Removing stale SurfaceMountingManager: [%d]");
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(int i2, ReadableMap readableMap) {
        ReadableArray array;
        UiThreadUtil.assertOnUiThread();
        if (readableMap == null) {
            return;
        }
        gr9 gr9Var = d(i2).n;
        if (d12.c.overrideBySynchronousMountPropsAtMountingAndroid()) {
            HashMap map = new HashMap();
            if (readableMap.hasKey("transform") && readableMap.getType("transform") == ReadableType.Array && (array = readableMap.getArray("transform")) != null) {
                ArrayList arrayList = new ArrayList(array.size());
                for (int i3 = 0; i3 < array.size(); i3++) {
                    ReadableMap map2 = array.getMap(i3);
                    if (map2 != null) {
                        arrayList.add(map2.toHashMap());
                    }
                }
                map.put("transform", arrayList);
            }
            if (readableMap.hasKey("opacity") && readableMap.getType("opacity") == ReadableType.Number) {
                map.put("opacity", Double.valueOf(readableMap.getDouble("opacity")));
            }
            if (!gr9Var.b(i2)) {
                gr9Var.d(i2, map);
                return;
            }
            Map map3 = (Map) gr9Var.c(i2);
            yzb.f(map3);
            Map map4 = map3;
            map4.putAll(map);
            gr9Var.d(i2, map4);
        }
    }
}
