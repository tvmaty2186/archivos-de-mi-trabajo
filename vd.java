package defpackage;

import com.cms.ad.sdk.store.AdPointDao_Impl;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vd implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ vd(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return AdPointDao_Impl.getPointsByLimit$lambda$0("SELECT * FROM ad_point ORDER BY event_time ASC LIMIT ?", i3, (g29) obj);
            case 1:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException(ij6.o("Collection doesn't contain element at index ", i3, '.'));
            case 2:
                PopData popData = (PopData) obj;
                popData.getClass();
                return Boolean.valueOf(popData.getId() == i3);
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(((Number) entry.getValue()).intValue() == i3);
            case 4:
                return VictorRoomDao_Impl.lambda$getPendingReports$78(i3, (g29) obj);
            case 5:
                return VictorRoomDao_Impl.lambda$getPendingPerformance$80(i3, (g29) obj);
            case 6:
                return VictorRoomDao_Impl.lambda$getMapleAds$63(i3, (g29) obj);
            default:
                return VictorRoomDao_Impl.lambda$getRecentForyou$56(i3, (g29) obj);
        }
    }
}
