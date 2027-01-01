package com.newleaf.app.android.victor.hall.plantgrass;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.ji1;
import defpackage.lt8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class PlantGrassSeriesDetailActivity$detailAdapter$2$1$2 extends FunctionReferenceImpl implements Function2<HallBookBean, Integer, Unit> {
    public PlantGrassSeriesDetailActivity$detailAdapter$2$1$2(Object obj) {
        super(2, obj, PlantGrassSeriesDetailActivity.class, "openBook", "openBook(Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;I)V", 0);
    }

    public final void invoke(HallBookBean hallBookBean, int i2) {
        hallBookBean.getClass();
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) this.receiver;
        int i3 = PlantGrassSeriesDetailActivity.G;
        plantGrassSeriesDetailActivity.getClass();
        if (i2 == -1 || StringsKt.V(hallBookBean.getBook_id())) {
            return;
        }
        String string = StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString();
        String strL = ji1.l("-1", "-1", "-1", 1, string, false, 50020, i2);
        c cVar = lt8.a;
        String str = plantGrassSeriesDetailActivity.D;
        String book_id = hallBookBean.getBook_id();
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        c.j(cVar, "watch_list_detail", book_id, str, null, 50020, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, 0, 0, null, 127112);
        com.newleaf.app.android.victor.common.a.f(plantGrassSeriesDetailActivity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "watch_list_detail", false, 50020, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, string, false, true, 201308504);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((HallBookBean) obj, ((Number) obj2).intValue());
        return Unit.a;
    }
}
