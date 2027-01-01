package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRoomDao_Impl b;
    public final /* synthetic */ ReportParams c;

    public /* synthetic */ l3b(VictorRoomDao_Impl victorRoomDao_Impl, ReportParams reportParams, int i2) {
        this.a = i2;
        this.b = victorRoomDao_Impl;
        this.c = reportParams;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ReportParams reportParams = this.c;
        VictorRoomDao_Impl victorRoomDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return victorRoomDao_Impl.lambda$deleteReport$30(reportParams, g29Var);
            case 1:
                return victorRoomDao_Impl.lambda$insertReportAndReturnId$16(reportParams, g29Var);
            default:
                return victorRoomDao_Impl.lambda$insertReport$15(reportParams, g29Var);
        }
    }
}
