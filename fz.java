package defpackage;

import com.google.common.collect.ArrayTable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fz extends dz {
    public final /* synthetic */ ArrayTable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz(ArrayTable arrayTable) {
        super(arrayTable.columnKeyToIndex);
        this.b = arrayTable;
    }

    @Override // defpackage.dz
    public final String b() {
        return "Column";
    }

    @Override // defpackage.dz
    public final Object c(int i2) {
        return new ez(this.b, i2, 0);
    }

    @Override // defpackage.dz
    public final Object d(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.dz, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }
}
