package defpackage;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mvb extends ak9 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mvb(RoomDatabase roomDatabase, int i2) {
        super(roomDatabase);
        this.d = i2;
    }

    @Override // defpackage.ak9
    public final String b() {
        switch (this.d) {
            case 0:
                return "DELETE FROM worktag WHERE work_spec_id=?";
            case 1:
                return "DELETE FROM events";
            default:
                return "DELETE FROM sqlite_sequence WHERE name='events'";
        }
    }
}
