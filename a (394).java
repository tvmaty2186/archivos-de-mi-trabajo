package com.newleaf.app.android.victor.hall.plantgrass;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.profile.report.ReportMoreDialog;
import defpackage.nr7;
import defpackage.or7;
import defpackage.pr7;
import defpackage.qr7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlantGrassSeriesDetailActivity b;

    public /* synthetic */ a(PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity, int i2) {
        this.a = i2;
        this.b = plantGrassSeriesDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SeriesCombineInfo seriesCombineInfo;
        int i2 = this.a;
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = PlantGrassSeriesDetailActivity.G;
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) plantGrassSeriesDetailActivity.D()).g);
                observableListMultiTypeAdapter.register(or7.class, (ItemViewDelegate) new pr7(plantGrassSeriesDetailActivity, (b) plantGrassSeriesDetailActivity.D(), new PlantGrassSeriesDetailActivity$detailAdapter$2$1$1(plantGrassSeriesDetailActivity.D())));
                observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new nr7(plantGrassSeriesDetailActivity, new PlantGrassSeriesDetailActivity$detailAdapter$2$1$2(plantGrassSeriesDetailActivity), new PlantGrassSeriesDetailActivity$detailAdapter$2$1$3(plantGrassSeriesDetailActivity)));
                return observableListMultiTypeAdapter;
            case 1:
                int i4 = PlantGrassSeriesDetailActivity.G;
                ((b) plantGrassSeriesDetailActivity.D()).k("confirm_remove_click", plantGrassSeriesDetailActivity.D);
                b bVar = (b) plantGrassSeriesDetailActivity.D();
                if (!bVar.p && !StringsKt.V(bVar.m) && (seriesCombineInfo = (SeriesCombineInfo) bVar.j.getValue()) != null && seriesCombineInfo.isCreatedByMe() == 1) {
                    bVar.p = true;
                    bVar.l.setValue(1);
                    bVar.h("api/ms/playlist/delete", new qr7(bVar, 1), new PlantGrassSeriesDetailViewModel$deletePlaylist$2(bVar, null));
                }
                return Unit.a;
            default:
                int i5 = PlantGrassSeriesDetailActivity.G;
                SeriesCombineInfo seriesCombineInfo2 = (SeriesCombineInfo) ((b) plantGrassSeriesDetailActivity.D()).j.getValue();
                if (seriesCombineInfo2 != null) {
                    boolean z = seriesCombineInfo2.isCreatedByMe() == 1;
                    ((b) plantGrassSeriesDetailActivity.D()).k("extra_info_click", plantGrassSeriesDetailActivity.D);
                    w supportFragmentManager = plantGrassSeriesDetailActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    boolean z2 = seriesCombineInfo2.getAuditStatus() == 2;
                    PlantGrassSeriesDetailActivity$showMoreOptions$1 plantGrassSeriesDetailActivity$showMoreOptions$1 = new PlantGrassSeriesDetailActivity$showMoreOptions$1(plantGrassSeriesDetailActivity);
                    if (!supportFragmentManager.J && !supportFragmentManager.N()) {
                        Fragment fragmentD = supportFragmentManager.D("ReportMoreDialog");
                        ReportMoreDialog reportMoreDialog = fragmentD instanceof ReportMoreDialog ? (ReportMoreDialog) fragmentD : null;
                        if (reportMoreDialog != null) {
                            reportMoreDialog.f2282h = plantGrassSeriesDetailActivity$showMoreOptions$1;
                            reportMoreDialog.f2283i = z;
                            reportMoreDialog.j = z2;
                            reportMoreDialog.y();
                        } else {
                            ReportMoreDialog reportMoreDialog2 = new ReportMoreDialog();
                            reportMoreDialog2.f2282h = plantGrassSeriesDetailActivity$showMoreOptions$1;
                            reportMoreDialog2.f2283i = z;
                            reportMoreDialog2.j = z2;
                            reportMoreDialog2.y();
                            reportMoreDialog2.show(supportFragmentManager, "ReportMoreDialog");
                        }
                    }
                }
                return Unit.a;
        }
    }
}
