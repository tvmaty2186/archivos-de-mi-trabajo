package com.newleaf.app.android.victor.hall.plantgrass;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.lr7;
import defpackage.od8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class PlantGrassSeriesDetailActivity$detailAdapter$2$1$3 extends FunctionReferenceImpl implements Function2<HallBookBean, Integer, Unit> {
    public PlantGrassSeriesDetailActivity$detailAdapter$2$1$3(Object obj) {
        super(2, obj, PlantGrassSeriesDetailActivity.class, "reportBookExposure", "reportBookExposure(Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;I)V", 0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    public final void invoke(HallBookBean hallBookBean, int i2) {
        hallBookBean.getClass();
        PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) this.receiver;
        int i3 = PlantGrassSeriesDetailActivity.G;
        plantGrassSeriesDetailActivity.getClass();
        if (i2 == -1 || StringsKt.V(hallBookBean.getBook_id())) {
            return;
        }
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list == null) {
            tag_list = EmptyList.INSTANCE;
        }
        List<TagBean> listL0 = CollectionsKt.l0(tag_list, 2);
        ArrayList arrayList = new ArrayList();
        for (TagBean tagBean : listL0) {
            String tagName = tagBean.getTagName();
            String str = null;
            if (tagName != null) {
                if (StringsKt.V(tagName)) {
                    tagName = null;
                }
                if (tagName != null) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null) {
                        str = tagName;
                    } else {
                        str = StringsKt.V(tagId) ? null : tagId;
                        if (str == null) {
                            str = tagName;
                        }
                    }
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        ExecutorService executorService = od8.a;
        od8.b(PvPage.WatchListDetail, 0, null, plantGrassSeriesDetailActivity, new lr7(i2, hallBookBean, plantGrassSeriesDetailActivity, arrayList, 0), 22);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((HallBookBean) obj, ((Number) obj2).intValue());
        return Unit.a;
    }
}
