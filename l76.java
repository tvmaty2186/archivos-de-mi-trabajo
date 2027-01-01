package defpackage;

import com.google.common.collect.x1;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l76 extends m76 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Map d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l76(Map map, int i2) {
        super(0);
        this.c = i2;
        this.d = map;
    }

    @Override // defpackage.m76
    public final Map b() {
        int i2 = this.c;
        Map map = this.d;
        switch (i2) {
            case 0:
                return (e2) map;
            case 1:
                return (n76) map;
            default:
                return (pq6) map;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.c;
        Map map = this.d;
        switch (i2) {
            case 0:
                return ((e2) map).d.b();
            case 1:
                return ((n76) map).a();
            default:
                Set setKeySet = ((pq6) map).d.keySet();
                return new x1(setKeySet.iterator(), new kw3(this, 18));
        }
    }

    @Override // defpackage.m76, defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.c) {
            case 2:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                pq6 pq6Var = (pq6) this.d;
                pq6Var.d.keySet().remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }
}
