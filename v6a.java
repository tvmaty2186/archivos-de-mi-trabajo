package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v6a extends a7a {
    public final Object a;
    public final Object b;
    public Object c;

    public v6a(Object obj, Object obj2, Object obj3) {
        xz8.o(obj, "row");
        this.a = obj;
        xz8.o(obj2, "column");
        this.b = obj2;
        xz8.o(obj3, "value");
        this.c = obj3;
    }

    @Override // defpackage.o6a
    public final Object getColumnKey() {
        return this.b;
    }

    @Override // defpackage.o6a
    public final Object getRowKey() {
        return this.a;
    }

    @Override // defpackage.o6a
    public final Object getValue() {
        return this.c;
    }
}
