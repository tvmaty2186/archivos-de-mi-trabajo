package defpackage;

import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class br6 extends dy3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map.Entry b;

    public /* synthetic */ br6(Map.Entry entry, int i2) {
        this.a = i2;
        this.b = entry;
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.dy3, java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.a) {
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (hya.y(getKey(), entry.getKey()) && hya.y(getValue(), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // defpackage.dy3
    public final Map.Entry i() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.dy3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.a) {
            case 0:
                MutableClassToInstanceMap.cast((Class) getKey(), obj);
                break;
            default:
                obj.getClass();
                break;
        }
        return super.setValue(obj);
    }
}
