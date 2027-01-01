package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z2b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ List c;

    public /* synthetic */ z2b(VictorRoomDao_Impl victorRoomDao_Impl, List list, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        List list = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$deleteHistory$22(list, g29Var);
            case 1:
                return victorRoomDao_Impl.lambda$deleteReports$29(list, g29Var);
            case 2:
                return victorRoomDao_Impl.lambda$deletePushConfigs$25(list, g29Var);
            case 3:
                return victorRoomDao_Impl.lambda$deleteSearchHistory$28(list, g29Var);
            case 4:
                return victorRoomDao_Impl.lambda$updateReports$35(list, g29Var);
            case 5:
                return victorRoomDao_Impl.lambda$updatePerformance$36(list, g29Var);
            case 6:
                return victorRoomDao_Impl.lambda$deletePerformance$31(list, g29Var);
            default:
                return victorRoomDao_Impl.lambda$deletePushIndexes$27(list, g29Var);
        }
    }
}
