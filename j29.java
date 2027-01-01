package defpackage;

import android.database.Cursor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j29 implements k29, kq5 {
    public final /* synthetic */ long a;

    @Override // defpackage.k29
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        cursor.moveToNext();
        return new bda(cursor.getLong(0), this.a);
    }

    @Override // defpackage.kq5
    public Object get() {
        return ij6.l(this.a, "reschedule init request (", ")");
    }
}
