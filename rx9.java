package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rx9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreVipOption b;
    public final /* synthetic */ StoreOldFragment c;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder d;

    public /* synthetic */ rx9(StoreVipOption storeVipOption, StoreOldFragment storeOldFragment, QuickMultiTypeViewHolder2.Holder holder, int i2) {
        this.a = i2;
        this.b = storeVipOption;
        this.c = storeOldFragment;
        this.d = holder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        int i2 = this.a;
        QuickMultiTypeViewHolder2.Holder holder = this.d;
        StoreOldFragment storeOldFragment = this.c;
        StoreVipOption storeVipOption = this.b;
        Integer num = (Integer) obj;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                List<VipSkuDetail> vipListByType = storeVipOption.getVipListByType(num);
                ((zx9) storeOldFragment.l()).y = iIntValue;
                ((bg5) holder.getDataBinding()).q.s(storeVipOption.getVipListByTitle(num));
                ((bg5) holder.getDataBinding()).r.j(vipListByType, true, new gx9(storeOldFragment, 6));
                c.u1(iIntValue, lt8.a, ((zx9) storeOldFragment.l()).z);
                break;
            default:
                int iIntValue2 = num.intValue();
                List<VipSkuDetail> vipListByType2 = storeVipOption.getVipListByType(num);
                ((zx9) storeOldFragment.l()).y = iIntValue2;
                ((cg5) holder.getDataBinding()).q.s(storeVipOption.getVipListByTitle(num));
                VipListViewV3 vipListViewV3 = ((cg5) holder.getDataBinding()).r;
                vipListViewV3.getClass();
                gx9 gx9Var = new gx9(storeOldFragment, 8);
                ArrayList arrayList = vipListViewV3.b;
                vipListByType2.getClass();
                List<VipSkuDetail> list = vipListByType2;
                if (list.isEmpty()) {
                    vipListViewV3.setVisibility(8);
                } else {
                    Object obj2 = null;
                    vipListViewV3.e = null;
                    vipListViewV3.o = true;
                    vipListViewV3.c = gx9Var;
                    vipListViewV3.setVisibility(0);
                    vipListViewV3.m = false;
                    List<VipSkuDetail> list2 = vipListByType2;
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((VipSkuDetail) next).isLimitDiscount());
                    VipSkuDetail vipSkuDetail = (VipSkuDetail) next;
                    if (vipSkuDetail != null) {
                        long count_down = ((long) vipSkuDetail.getCount_down()) - (vipSkuDetail.getCountDownUpdateTime() > 0 ? (System.currentTimeMillis() - vipSkuDetail.getCountDownUpdateTime()) / 1000 : 0L);
                        p.a.A((int) (count_down >= 0 ? count_down : 0L));
                    }
                    for (Object obj3 : list2) {
                        String vipSubtitle = ((VipSkuDetail) obj3).getVipSubtitle();
                        if (vipSubtitle != null && vipSubtitle.length() != 0) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    if (((VipSkuDetail) obj2) != null) {
                        vipListViewV3.m = true;
                    }
                    arrayList.clear();
                    arrayList.addAll(list);
                    VipListViewV3.f(arrayList);
                    vipListViewV3.a.setNewData(vipListViewV3.d(vipListViewV3.vipFoldingMax, true, vipListViewV3.vipFolding));
                    if (vipListViewV3.getAdapter() == null) {
                        vipListViewV3.e();
                    }
                    vipListViewV3.post(new tgb(vipListViewV3, 1));
                }
                c.u1(iIntValue2, lt8.a, ((zx9) storeOldFragment.l()).z);
                break;
        }
        return Unit.a;
    }
}
