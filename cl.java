package defpackage;

import androidx.compose.ui.semantics.c;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cl {
    public final ta9 a;
    public final LinkedHashSet b;

    public cl(c cVar, Map map) {
        cVar.getClass();
        map.getClass();
        this.a = cVar.e;
        this.b = new LinkedHashSet();
        List listE = cVar.e(false);
        int size = listE.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar2 = (c) listE.get(i2);
            if (map.containsKey(Integer.valueOf(cVar2.f))) {
                this.b.add(Integer.valueOf(cVar2.f));
            }
        }
    }
}
