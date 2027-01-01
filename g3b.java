package defpackage;

import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ g3b(String str, String str2, String str3, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        String str = this.d;
        String str2 = this.c;
        String str3 = this.b;
        switch (i2) {
            case 0:
                return VictorRoomDao_Impl.lambda$findCacheBooks$46(str3, str2, str, (g29) obj);
            case 1:
                return VictorRoomDao_Impl.lambda$findBookWatch$41(str3, str2, str, (g29) obj);
            default:
                WebPageParams webPageParams = (WebPageParams) obj;
                webPageParams.setPageUrl(str3);
                webPageParams.setPageName(str2);
                webPageParams.setAppEntry(str);
                return Unit.a;
        }
    }
}
