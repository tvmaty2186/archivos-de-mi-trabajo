package defpackage;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aw4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ InAppPurchaseUtils.BillingClientVersion b;
    public final /* synthetic */ Context c;

    public /* synthetic */ aw4(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context, int i2) {
        this.a = i2;
        this.b = billingClientVersion;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Context context = this.c;
        InAppPurchaseUtils.BillingClientVersion billingClientVersion = this.b;
        switch (i2) {
            case 0:
                if (!st1.a.contains(b.class)) {
                    try {
                        b bVar = b.a;
                        String packageName = context.getPackageName();
                        packageName.getClass();
                        bVar.a(billingClientVersion, packageName);
                    } catch (Throwable th) {
                        st1.a(b.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!st1.a.contains(b.class)) {
                    try {
                        b bVar2 = b.a;
                        String packageName2 = context.getPackageName();
                        packageName2.getClass();
                        bVar2.a(billingClientVersion, packageName2);
                    } catch (Throwable th2) {
                        st1.a(b.class, th2);
                    }
                    break;
                }
                break;
        }
    }
}
