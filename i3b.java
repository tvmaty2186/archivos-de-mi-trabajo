package defpackage;

import com.newleaf.app.android.victor.database.BookWatchRecordEntity;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ BookWatchRecordEntity c;

    public /* synthetic */ i3b(VictorRoomDao_Impl victorRoomDao_Impl, BookWatchRecordEntity bookWatchRecordEntity, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = bookWatchRecordEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BookWatchRecordEntity bookWatchRecordEntity = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$upsertBookWatch$2(bookWatchRecordEntity, g29Var);
            case 1:
                return victorRoomDao_Impl.lambda$updateBookWatch$32(bookWatchRecordEntity, g29Var);
            default:
                return victorRoomDao_Impl.lambda$deleteBookWatch$18(bookWatchRecordEntity, g29Var);
        }
    }
}
