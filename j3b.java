package defpackage;

import com.newleaf.app.android.victor.database.MapleAdEntity;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ MapleAdEntity c;

    public /* synthetic */ j3b(VictorRoomDao_Impl victorRoomDao_Impl, MapleAdEntity mapleAdEntity, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = mapleAdEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        MapleAdEntity mapleAdEntity = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$upsertMapleAd$8(mapleAdEntity, g29Var);
            default:
                return victorRoomDao_Impl.lambda$deleteMapleAd$23(mapleAdEntity, g29Var);
        }
    }
}
