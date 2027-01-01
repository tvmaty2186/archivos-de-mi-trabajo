package defpackage;

import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ h3b(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 0:
                return VictorRoomDao_Impl.lambda$getLatestCommonHistory$58(str, (g29) obj);
            case 1:
                return VictorRoomDao_Impl.lambda$findNoticesForUser$66(str, (g29) obj);
            case 2:
                return VictorRoomDao_Impl.lambda$deleteSearchHistory$95(str, (g29) obj);
            case 3:
                return VictorRoomDao_Impl.lambda$getPushConfigs$70(str, (g29) obj);
            case 4:
                return VictorRoomDao_Impl.lambda$getHistory$59(str, (g29) obj);
            case 5:
                return VictorRoomDao_Impl.lambda$findPlayStatisticsWatch$39(str, (g29) obj);
            case 6:
                return VictorRoomDao_Impl.lambda$deleteHistory$87(str, (g29) obj);
            case 7:
                return VictorRoomDao_Impl.lambda$getPushIndexes$71(str, (g29) obj);
            case 8:
                return VictorRoomDao_Impl.lambda$getHallHistory$60(str, (g29) obj);
            case 9:
                return VictorRoomDao_Impl.lambda$findPushIndex$72(str, (g29) obj);
            case 10:
                return VictorRoomDao_Impl.lambda$getMapleAd$64(str, (g29) obj);
            case 11:
                return VictorRoomDao_Impl.lambda$findPlayStatisticsTaskVersion$40(str, (g29) obj);
            case 12:
                return VictorRoomDao_Impl.lambda$countComicBook$52(str, (g29) obj);
            case 13:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                arguments.setPageType(2);
                arguments.setAppEntry(str);
                return Unit.a;
            default:
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                shareReportParams.setShareUrl(str);
                shareReportParams.setH5Share(true);
                return Unit.a;
        }
    }
}
