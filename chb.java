package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class chb implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipMainActivityV2 b;

    public /* synthetic */ chb(VipMainActivityV2 vipMainActivityV2, int i2) {
        this.a = i2;
        this.b = vipMainActivityV2;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.a;
        VipMainActivityV2 vipMainActivityV2 = this.b;
        HallBookBean hallBookBean = (HallBookBean) obj;
        int iIntValue = ((Integer) obj2).intValue();
        String str = (String) obj3;
        switch (i2) {
            case 0:
                int i3 = VipMainActivityV2.W;
                hallBookBean.getClass();
                str.getClass();
                vipMainActivityV2.S(hallBookBean, iIntValue, str);
                break;
            default:
                int i4 = VipMainActivityV2.W;
                hallBookBean.getClass();
                str.getClass();
                vipMainActivityV2.S(hallBookBean, iIntValue, str);
                break;
        }
        return Unit.a;
    }
}
