package defpackage;

import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.plantgrass.b;
import com.newleaf.app.android.victor.share.ui.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ir7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlantGrassSeriesDetailActivity b;

    public /* synthetic */ ir7(PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity, int i2) {
        this.a = i2;
        this.b = plantGrassSeriesDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        int i2 = this.a;
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = PlantGrassSeriesDetailActivity.G;
                plantGrassSeriesDetailActivity.finish();
                break;
            case 1:
                int i4 = PlantGrassSeriesDetailActivity.G;
                ((b) plantGrassSeriesDetailActivity.D()).k("cancel_remove_click", plantGrassSeriesDetailActivity.D);
                break;
            case 2:
                int i5 = PlantGrassSeriesDetailActivity.G;
                SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) ((b) plantGrassSeriesDetailActivity.D()).j.getValue();
                if (seriesCombineInfo != null) {
                    if (seriesCombineInfo.getAuditStatus() != 2) {
                        rea.g(R.string.ugc_share_not_supported);
                    } else {
                        ObservableArrayList observableArrayList = ((b) plantGrassSeriesDetailActivity.D()).g;
                        int size = observableArrayList.size();
                        int i6 = 0;
                        do {
                            if (i6 >= size) {
                                obj = null;
                                break;
                            }
                            obj = observableArrayList.get(i6);
                            i6++;
                        } while (!(obj instanceof or7));
                        or7 or7Var = obj instanceof or7 ? (or7) obj : null;
                        if (or7Var != null) {
                            String str = or7Var.g;
                            if (!StringsKt.V(str)) {
                                w supportFragmentManager = plantGrassSeriesDetailActivity.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                a.c(supportFragmentManager, or7Var.f, str, null, false, new t97(8, or7Var, plantGrassSeriesDetailActivity));
                            }
                        }
                    }
                }
                break;
            default:
                int i7 = PlantGrassSeriesDetailActivity.G;
                ((b) plantGrassSeriesDetailActivity.D()).j();
                break;
        }
        return Unit.a;
    }
}
