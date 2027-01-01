package defpackage;

import com.cms.ad.sdk.store.AdPointDao_Impl;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wd implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ wd(String str, List list, int i2) {
        this.a = i2;
        this.b = str;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        List list = this.c;
        String str = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return AdPointDao_Impl.deleteByIds$lambda$0(str, list, g29Var);
            case 1:
                return VictorRoomDao_Impl.lambda$deleteHistoryKeys$88(str, list, g29Var);
            default:
                return VictorRoomDao_Impl.lambda$deleteCollectBooks$84(str, list, g29Var);
        }
    }
}
