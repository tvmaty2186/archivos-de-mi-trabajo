package com.newleaf.app.android.victor.hall.plantgrass;

import android.content.Intent;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import defpackage.kr7;
import defpackage.rea;
import defpackage.w17;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class PlantGrassSeriesDetailActivity$showMoreOptions$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public PlantGrassSeriesDetailActivity$showMoreOptions$1(Object obj) {
        super(1, obj, PlantGrassSeriesDetailActivity.class, "handleOptionClick", "handleOptionClick(I)V", 0);
    }

    public final void invoke(int i2) {
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) this.receiver;
        int i3 = PlantGrassSeriesDetailActivity.G;
        SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) ((b) plantGrassSeriesDetailActivity.D()).j.getValue();
        if (seriesCombineInfo == null) {
            return;
        }
        int i4 = 1;
        boolean z = seriesCombineInfo.isCreatedByMe() == 1;
        if (i2 == 1) {
            if (z) {
                ((b) plantGrassSeriesDetailActivity.D()).k("edit_click", plantGrassSeriesDetailActivity.D);
                if (seriesCombineInfo.getAuditStatus() == 1) {
                    rea.g(R.string.ugc_under_review_cannot_edit);
                    return;
                }
                String str = ((b) plantGrassSeriesDetailActivity.D()).m;
                Intent intent = new Intent(plantGrassSeriesDetailActivity, (Class<?>) UgcPlaylistPublishActivity.class);
                intent.putExtra("_pre_page_name", "watch_list_detail");
                intent.putExtra("extra_mode", 1);
                intent.putExtra("extra_playlist_id", str);
                plantGrassSeriesDetailActivity.startActivity(intent);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (z) {
                ((b) plantGrassSeriesDetailActivity.D()).k("remove_click", plantGrassSeriesDetailActivity.D);
                new w17(plantGrassSeriesDetailActivity, new kr7(plantGrassSeriesDetailActivity, i4)).show();
                return;
            }
            return;
        }
        if (i2 == 3 && !z) {
            ((b) plantGrassSeriesDetailActivity.D()).k("report_click", plantGrassSeriesDetailActivity.D);
            if (seriesCombineInfo.getAuditStatus() != 2) {
                rea.g(R.string.ugc_report_not_supported);
                return;
            }
            String str2 = ((b) plantGrassSeriesDetailActivity.D()).m;
            str2.getClass();
            Intent intent2 = new Intent(plantGrassSeriesDetailActivity, (Class<?>) ReportActivity.class);
            intent2.putExtra("_pre_page_name", "watch_list_detail");
            intent2.putExtra("book_id", "");
            intent2.putExtra("chapter_id", "");
            intent2.putExtra("extra_report_book_type", 0);
            intent2.putExtra("extra_report_is_actor", false);
            intent2.putExtra("extra_report_type", 1);
            intent2.putExtra("extra_report_play_list_id", str2);
            plantGrassSeriesDetailActivity.startActivity(intent2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.a;
    }
}
