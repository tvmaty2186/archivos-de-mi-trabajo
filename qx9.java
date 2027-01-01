package defpackage;

import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreBanner;
import com.newleaf.app.android.victor.profile.store.StoreBottomTip;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StorePaymentMethod;
import com.newleaf.app.android.victor.profile.store.StoreSkuTitle;
import com.newleaf.app.android.victor.profile.store.StoreTopTip;
import com.newleaf.app.android.victor.profile.store.StoreValentine;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qx9 extends x3 {
    public final /* synthetic */ StoreOldFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx9(StoreOldFragment storeOldFragment) {
        super(5, false);
        this.c = storeOldFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        StoreOldFragment storeOldFragment = this.c;
        if (((zx9) storeOldFragment.l()).g.isEmpty()) {
            return 1;
        }
        T t = ((zx9) storeOldFragment.l()).g.get(i2);
        if ((t instanceof StoreSkuTitle) || (t instanceof StoreVipOption) || (t instanceof ResumeSubscriptionModule) || (t instanceof StoreTopTip) || (t instanceof StoreBottomTip) || (t instanceof StorePaymentMethod) || (t instanceof StoreBanner) || (t instanceof StoreValentine)) {
            return 6;
        }
        return z69.c ? 2 : 3;
    }
}
