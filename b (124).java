package androidx.compose.ui.node;

import defpackage.j2b;
import defpackage.se7;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final Lazy a = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<Map<e, Integer>>() { // from class: androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Map<e, Integer> invoke() {
            return new LinkedHashMap();
        }
    });
    public final TreeSet b = new TreeSet(new se7(12));

    public final void a(e eVar) {
        eVar.getClass();
        if (eVar.q()) {
            this.b.add(eVar);
        } else {
            j2b.h("Check failed.");
        }
    }

    public final boolean b(e eVar) {
        eVar.getClass();
        if (eVar.q()) {
            return this.b.remove(eVar);
        }
        j2b.h("Check failed.");
        return false;
    }

    public final String toString() {
        String string = this.b.toString();
        string.getClass();
        return string;
    }
}
