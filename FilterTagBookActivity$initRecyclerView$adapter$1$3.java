package com.newleaf.app.android.victor.hall.tag;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class FilterTagBookActivity$initRecyclerView$adapter$1$3 extends FunctionReferenceImpl implements Function2<HallBookBean, Integer, Unit> {
    public FilterTagBookActivity$initRecyclerView$adapter$1$3(Object obj) {
        super(2, obj, FilterTagBookActivity.class, "reportBookExposure", "reportBookExposure(Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((HallBookBean) obj, ((Number) obj2).intValue());
        return Unit.a;
    }

    public final void invoke(HallBookBean hallBookBean, int i2) {
        hallBookBean.getClass();
        FilterTagBookActivity filterTagBookActivity = (FilterTagBookActivity) this.receiver;
        int i3 = FilterTagBookActivity.H;
        filterTagBookActivity.L(hallBookBean, i2);
    }
}
