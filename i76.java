package defpackage;

import com.google.common.collect.a1;
import com.google.common.collect.j2;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i76 extends s1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ Object c;

    public i76(a1 a1Var, Map.Entry entry) {
        this.b = entry;
        this.c = a1Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        int i2 = this.a;
        Map.Entry entry = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return entry.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        int i2 = this.a;
        Object obj = this.c;
        Map.Entry entry = this.b;
        switch (i2) {
            case 0:
                entry.getKey();
                return ((t57) ((gz6) obj).b).apply(entry.getValue());
            default:
                return ((Map) entry.getValue()).get(((j2) ((a1) obj).e).d);
        }
    }

    @Override // defpackage.s1, java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.a) {
            case 1:
                Map map = (Map) this.b.getValue();
                Object obj2 = ((j2) ((a1) this.c).e).d;
                obj.getClass();
                return map.put(obj2, obj);
            default:
                return super.setValue(obj);
        }
    }

    public i76(Map.Entry entry, gz6 gz6Var) {
        this.b = entry;
        this.c = gz6Var;
    }
}
