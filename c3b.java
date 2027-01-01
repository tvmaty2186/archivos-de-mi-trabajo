package defpackage;

import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ PushConfigEntity c;

    public /* synthetic */ c3b(VictorRoomDao_Impl victorRoomDao_Impl, PushConfigEntity pushConfigEntity, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = pushConfigEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        PushConfigEntity pushConfigEntity = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$upsertPushConfig$11(pushConfigEntity, g29Var);
            default:
                return victorRoomDao_Impl.lambda$updatePushConfig$34(pushConfigEntity, g29Var);
        }
    }
}
