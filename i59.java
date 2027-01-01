package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i59 {
    public static final fi4 a = new fi4(27);
    public static final xj6 b = new xj6(28);
    public static final fi4 c = new fi4(28);

    public static final e59 a(cr6 cr6Var) {
        Pair[] pairArr;
        LinkedHashMap linkedHashMap = cr6Var.a;
        q59 q59Var = (q59) linkedHashMap.get(a);
        Bundle bundle = null;
        if (q59Var == null) {
            zg0.p("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        fbb fbbVar = (fbb) linkedHashMap.get(b);
        if (fbbVar == null) {
            zg0.p("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(c);
        String str = (String) linkedHashMap.get(dbb.a);
        if (str == null) {
            zg0.p("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        m59 m59VarB = q59Var.getSavedStateRegistry().b();
        j59 j59Var = m59VarB instanceof j59 ? (j59) m59VarB : null;
        if (j59Var == null) {
            j2b.h("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = c(fbbVar).b;
        e59 e59Var = (e59) linkedHashMap2.get(str);
        if (e59Var != null) {
            return e59Var;
        }
        j59Var.b();
        Bundle bundle3 = j59Var.c;
        if (bundle3 != null && jna.n(bundle3, str)) {
            Bundle bundleC = jna.C(bundle3, str);
            if (bundleC == null) {
                Map mapD = b.d();
                if (mapD.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapD.size());
                    for (Map.Entry entry : mapD.entrySet()) {
                        arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                bundleC = r32.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            }
            bundle3.remove(str);
            if (jna.H(bundle3)) {
                j59Var.c = null;
            }
            bundle = bundleC;
        }
        e59 e59VarF = ofa.f(bundle, bundle2);
        linkedHashMap2.put(str, e59VarF);
        return e59VarF;
    }

    public static final void b(q59 q59Var) {
        Lifecycle$State lifecycle$StateB = q59Var.getLifecycle().b();
        if (lifecycle$StateB != Lifecycle$State.INITIALIZED && lifecycle$StateB != Lifecycle$State.CREATED) {
            zg0.p("Failed requirement.");
        } else if (q59Var.getSavedStateRegistry().b() == null) {
            j59 j59Var = new j59(q59Var.getSavedStateRegistry(), (fbb) q59Var);
            q59Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", j59Var);
            q59Var.getLifecycle().a(new zo8(j59Var, 2));
        }
    }

    public static final k59 c(fbb fbbVar) {
        h59 h59Var = new h59();
        cw1 defaultViewModelCreationExtras = fbbVar instanceof fh4 ? ((fh4) fbbVar).getDefaultViewModelCreationExtras() : bw1.b;
        defaultViewModelCreationExtras.getClass();
        ebb viewModelStore = fbbVar.getViewModelStore();
        viewModelStore.getClass();
        return (k59) new pq(viewModelStore, h59Var, defaultViewModelCreationExtras).f(wq8.a(k59.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
