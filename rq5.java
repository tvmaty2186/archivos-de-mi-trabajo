package defpackage;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rq5 implements l59 {
    public final void a(q59 q59Var) {
        if (!(q59Var instanceof fbb)) {
            l57.q(q59Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
            return;
        }
        ebb viewModelStore = ((fbb) q59Var).getViewModelStore();
        n59 savedStateRegistry = q59Var.getSavedStateRegistry();
        viewModelStore.getClass();
        LinkedHashMap linkedHashMap = viewModelStore.a;
        for (String str : new HashSet(linkedHashMap.keySet())) {
            str.getClass();
            xab xabVar = (xab) linkedHashMap.get(str);
            if (xabVar != null) {
                r34.k(xabVar, savedStateRegistry, q59Var.getLifecycle());
            }
        }
        if (new HashSet(linkedHashMap.keySet()).isEmpty()) {
            return;
        }
        savedStateRegistry.d();
    }
}
