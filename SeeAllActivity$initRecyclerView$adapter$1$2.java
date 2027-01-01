package com.newleaf.app.android.victor.hall.seeall;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.lh1;
import defpackage.od8;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class SeeAllActivity$initRecyclerView$adapter$1$2 extends FunctionReferenceImpl implements Function2<HallBookBean, Integer, Unit> {
    public SeeAllActivity$initRecyclerView$adapter$1$2(Object obj) {
        super(2, obj, SeeAllActivity.class, "reportBookExposure", "reportBookExposure(Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;I)V", 0);
    }

    public final void invoke(HallBookBean hallBookBean, int i2) {
        hallBookBean.getClass();
        SeeAllActivity seeAllActivity = (SeeAllActivity) this.receiver;
        int i3 = SeeAllActivity.M;
        seeAllActivity.getClass();
        if (i2 == -1) {
            return;
        }
        ExecutorService executorService = od8.a;
        od8.b(PvPage.SeeAll, 0, null, seeAllActivity, new lh1(i2, hallBookBean, seeAllActivity, 14), 22);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((HallBookBean) obj, ((Number) obj2).intValue());
        return Unit.a;
    }
}
