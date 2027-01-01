package defpackage;

import com.newleaf.app.android.victor.database.room.Room19ColumnSpec;
import com.newleaf.app.android.victor.database.room.Room19CopySqlBuilder;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class et6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Set b;

    public /* synthetic */ et6(int i2, Set set) {
        this.a = i2;
        this.b = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Set set = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(set.contains(((LibraryBookBean) obj).getBook_id()));
            case 1:
                return Boolean.valueOf(CollectionsKt.H(set, ((SeriesCombineInfo) obj).getId()));
            case 2:
                ReportParams reportParams = (ReportParams) obj;
                reportParams.getClass();
                return Boolean.valueOf(set.contains(reportParams.id));
            default:
                return Room19CopySqlBuilder.build$lambda$1(set, (Room19ColumnSpec) obj);
        }
    }
}
