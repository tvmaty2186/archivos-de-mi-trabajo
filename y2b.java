package defpackage;

import com.newleaf.app.android.victor.database.ForyouCacheEntity;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y2b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ ForyouCacheEntity c;

    public /* synthetic */ y2b(VictorRoomDao_Impl victorRoomDao_Impl, ForyouCacheEntity foryouCacheEntity, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = foryouCacheEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ForyouCacheEntity foryouCacheEntity = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$upsertForyou$6(foryouCacheEntity, g29Var);
            default:
                return victorRoomDao_Impl.lambda$deleteForyou$21(foryouCacheEntity, g29Var);
        }
    }
}
