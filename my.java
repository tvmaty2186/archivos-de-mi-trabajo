package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class my implements Map.Entry {
    public final int a;
    public final /* synthetic */ ty b;

    public my(ty tyVar, int i2) {
        this.b = tyVar;
        this.a = i2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return hya.y(getKey(), entry.getKey()) && hya.y(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        ty tyVar = this.b;
        int i2 = this.a;
        if (i2 < 0) {
            tyVar.getClass();
            return null;
        }
        if (i2 >= tyVar.a) {
            return null;
        }
        return tyVar.b[i2 << 1];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        int i2;
        ty tyVar = this.b;
        int i3 = this.a;
        if (i3 < 0) {
            tyVar.getClass();
            return null;
        }
        if (i3 < tyVar.a && (i2 = (i3 << 1) + 1) >= 0) {
            return tyVar.b[i2];
        }
        return null;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        ty tyVar = this.b;
        int i2 = tyVar.a;
        int i3 = this.a;
        if (i3 < 0 || i3 >= i2) {
            kd4.l();
            return null;
        }
        int i4 = (i3 << 1) + 1;
        Object obj2 = i4 >= 0 ? tyVar.b[i4] : null;
        tyVar.b[i4] = obj;
        return obj2;
    }
}
