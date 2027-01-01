package defpackage;

import android.os.Bundle;
import com.cms.ad.sdk.inner.InnerBaseAd;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class by4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ by4(int i2, Bundle bundle) {
        this.a = i2;
        this.b = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Bundle bundle = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                return InnerBaseAd.bundleToReadableString$lambda$0(bundle, str);
            default:
                return MaxAdRevenueListener.bundleToTraceString$lambda$1(bundle, str);
        }
    }
}
