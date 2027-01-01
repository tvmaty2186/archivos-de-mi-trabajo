package defpackage;

import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class me1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SkuDetail b;

    public /* synthetic */ me1(SkuDetail skuDetail, int i2) {
        this.a = i2;
        this.b = skuDetail;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SkuDetail skuDetail = this.b;
        SkuDetail skuDetail2 = (SkuDetail) obj;
        switch (i2) {
            case 0:
                skuDetail2.getClass();
                return Boolean.valueOf(skuDetail != null && skuDetail2.getGid() == skuDetail.getGid());
            default:
                int i3 = UnlockControlHelpView.q;
                skuDetail2.getClass();
                return Boolean.valueOf(skuDetail != null && skuDetail2.getGid() == skuDetail.getGid());
        }
    }
}
