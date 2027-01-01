package defpackage;

import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vx9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreOldFragment b;
    public final /* synthetic */ SkuDetail c;

    public /* synthetic */ vx9(StoreOldFragment storeOldFragment, SkuDetail skuDetail, int i2) {
        this.a = i2;
        this.b = storeOldFragment;
        this.c = skuDetail;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SkuDetail skuDetail = this.c;
        StoreOldFragment storeOldFragment = this.b;
        switch (i2) {
            case 0:
                storeOldFragment.k = 11;
                ((zx9) storeOldFragment.l()).j(skuDetail);
                storeOldFragment.x(skuDetail, ((zx9) storeOldFragment.l()).l);
                break;
            default:
                storeOldFragment.k = 11;
                ((zx9) storeOldFragment.l()).j(skuDetail);
                storeOldFragment.x(skuDetail, ((zx9) storeOldFragment.l()).l);
                break;
        }
        return Unit.a;
    }
}
