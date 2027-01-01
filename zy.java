package defpackage;

import com.google.common.collect.ArrayTable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zy extends x0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayTable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(ArrayTable arrayTable, int i2, int i3) {
        super(i2, 0);
        this.c = i3;
        this.d = arrayTable;
    }

    @Override // defpackage.x0
    public final Object a(int i2) {
        int i3 = this.c;
        ArrayTable arrayTable = this.d;
        switch (i3) {
            case 0:
                return arrayTable.getCell(i2);
            default:
                return arrayTable.getValue(i2);
        }
    }
}
