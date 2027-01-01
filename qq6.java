package defpackage;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qq6 extends yq6 {
    public final /* synthetic */ Map.Entry a;

    public qq6(Map.Entry entry) {
        this.a = entry;
    }

    @Override // defpackage.wq6
    public final int getCount() {
        return ((Collection) this.a.getValue()).size();
    }

    @Override // defpackage.wq6
    public final Object getElement() {
        return this.a.getKey();
    }
}
