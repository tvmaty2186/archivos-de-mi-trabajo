package defpackage;

import android.content.res.ColorStateList;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.plantgrass.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kr7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlantGrassSeriesDetailActivity b;

    public /* synthetic */ kr7(PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity, int i2) {
        this.a = i2;
        this.b = plantGrassSeriesDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = PlantGrassSeriesDetailActivity.G;
                int i4 = uIStatus == null ? -1 : mr7.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i4 == 1) {
                    ((l9) plantGrassSeriesDetailActivity.C()).t.k();
                } else if (i4 == 2) {
                    ((l9) plantGrassSeriesDetailActivity.C()).t.f();
                } else if (i4 == 3) {
                    ((l9) plantGrassSeriesDetailActivity.C()).t.h();
                } else if (i4 != 4) {
                    ((l9) plantGrassSeriesDetailActivity.C()).t.f();
                } else {
                    ((l9) plantGrassSeriesDetailActivity.C()).t.i();
                }
                break;
            case 1:
                v17 v17Var = (v17) obj;
                int i5 = PlantGrassSeriesDetailActivity.G;
                v17Var.getClass();
                v17Var.a = plantGrassSeriesDetailActivity.getString(R.string.ugc_delete_playlist_confirm_title);
                v17Var.b = plantGrassSeriesDetailActivity.getString(R.string.ugc_delete_playlist_confirm_content);
                v17Var.c = plantGrassSeriesDetailActivity.getString(R.string.ugc_cancel);
                v17Var.d = plantGrassSeriesDetailActivity.getString(R.string.ugc_delete);
                v17Var.f = new ir7(plantGrassSeriesDetailActivity, 1);
                v17Var.g = new a(plantGrassSeriesDetailActivity, 1);
                break;
            case 2:
                int i6 = PlantGrassSeriesDetailActivity.G;
                ((l9) plantGrassSeriesDetailActivity.C()).w.setText((String) obj);
                break;
            case 3:
                SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) obj;
                int i7 = PlantGrassSeriesDetailActivity.G;
                nu4.c(((l9) plantGrassSeriesDetailActivity.C()).s, ColorStateList.valueOf(pq1.getColor(plantGrassSeriesDetailActivity, (seriesCombineInfo == null || seriesCombineInfo.getAuditStatus() != 2) ? R.color.rs_texticon_default_disabled : R.color.rs_texticon_default_primary)));
                break;
            default:
                Integer num = (Integer) obj;
                int i8 = PlantGrassSeriesDetailActivity.G;
                if (num != null && num.intValue() == 1) {
                    plantGrassSeriesDetailActivity.K(true);
                } else if (num != null && num.intValue() == 2) {
                    plantGrassSeriesDetailActivity.K(false);
                    rea.g(R.string.network_exception_des);
                } else if (num != null && num.intValue() == 3) {
                    plantGrassSeriesDetailActivity.K(false);
                    rea.l(R.string.ugc_playlist_deleted);
                    plantGrassSeriesDetailActivity.finish();
                }
                break;
        }
        return Unit.a;
    }
}
