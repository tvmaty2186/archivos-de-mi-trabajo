package defpackage;

import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.iap.BillingMode;
import com.newleaf.app.android.victor.paylib.iap.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r36 extends jna {
    @Override // defpackage.jna
    public final void N() {
        b bVar = na4.a;
        if (bVar.l == BillingMode.US_CONTENT_PAY || !bVar.r()) {
            return;
        }
        k kVar = k.k;
        b.t(bVar, kVar.e(), "inapp");
        b.t(bVar, kVar.h(), "subs");
    }
}
