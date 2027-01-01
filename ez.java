package defpackage;

import com.google.common.collect.ArrayTable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ez extends dz {
    public final /* synthetic */ int b;
    public final int c;
    public final /* synthetic */ ArrayTable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(ArrayTable arrayTable, int i2, int i3) {
        super(arrayTable.rowKeyToIndex);
        this.b = i3;
        switch (i3) {
            case 1:
                this.d = arrayTable;
                super(arrayTable.columnKeyToIndex);
                this.c = i2;
                break;
            default:
                this.d = arrayTable;
                this.c = i2;
                break;
        }
    }

    @Override // defpackage.dz
    public final String b() {
        switch (this.b) {
            case 0:
                return "Row";
            default:
                return "Column";
        }
    }

    @Override // defpackage.dz
    public final Object c(int i2) {
        int i3 = this.b;
        int i4 = this.c;
        ArrayTable arrayTable = this.d;
        switch (i3) {
            case 0:
                return arrayTable.at(i2, i4);
            default:
                return arrayTable.at(i4, i2);
        }
    }

    @Override // defpackage.dz
    public final Object d(int i2, Object obj) {
        int i3 = this.b;
        int i4 = this.c;
        ArrayTable arrayTable = this.d;
        switch (i3) {
            case 0:
                return arrayTable.set(i2, i4, obj);
            default:
                return arrayTable.set(i4, i2, obj);
        }
    }
}
