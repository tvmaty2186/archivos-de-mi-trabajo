package defpackage;

import com.google.common.collect.ArrayTable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class az extends a7a {
    public final int a;
    public final int b;
    public final /* synthetic */ ArrayTable c;

    public az(ArrayTable arrayTable, int i2) {
        this.c = arrayTable;
        this.a = i2 / arrayTable.columnList.size();
        this.b = i2 % arrayTable.columnList.size();
    }

    @Override // defpackage.o6a
    public final Object getColumnKey() {
        return this.c.columnList.get(this.b);
    }

    @Override // defpackage.o6a
    public final Object getRowKey() {
        return this.c.rowList.get(this.a);
    }

    @Override // defpackage.o6a
    public final Object getValue() {
        return this.c.at(this.a, this.b);
    }
}
