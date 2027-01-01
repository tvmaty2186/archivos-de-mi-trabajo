package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hv9 implements Map.Entry, el5 {
    public final Object a;
    public Object b;
    public final /* synthetic */ iv9 c;

    public hv9(iv9 iv9Var) {
        this.c = iv9Var;
        Map.Entry entry = iv9Var.d;
        entry.getClass();
        this.a = entry.getKey();
        Map.Entry entry2 = iv9Var.d;
        entry2.getClass();
        this.b = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        iv9 iv9Var = this.c;
        kp9 kp9Var = iv9Var.a;
        if (kp9Var.a().d != iv9Var.c) {
            cp.m();
            return null;
        }
        Object obj2 = this.b;
        kp9Var.put(this.a, obj);
        this.b = obj;
        return obj2;
    }
}
