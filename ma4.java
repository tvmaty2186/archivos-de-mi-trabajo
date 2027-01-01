package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.iap.a;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ma4 implements Function2 {
    public final /* synthetic */ b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ProductDetails c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;

    public /* synthetic */ ma4(b bVar, String str, ProductDetails productDetails, String str2, String str3, int i2) {
        this.a = bVar;
        this.b = str;
        this.c = productDetails;
        this.d = str2;
        this.e = str3;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (TextUtils.isEmpty(str)) {
            c cVar = lt8.a;
            cVar.getClass();
            c.s(cVar, "3013 " + iIntValue, "doGooglePay  --> createProgramToken error", "pay", "", "", 0, 0, "", "", null, 512);
        }
        b bVar = this.a;
        WebPayConfig webPayConfig = bVar.k;
        if (webPayConfig != null) {
            webPayConfig.setComplianceToken(str);
        }
        BillingClient billingClient = a.a;
        Activity activityK = b.k();
        String str2 = bVar.d;
        String strA = xxa.a.A();
        SkuDetail skuDetail = bVar.o;
        String identifier = skuDetail != null ? skuDetail.getIdentifier() : null;
        SkuDetail skuDetail2 = bVar.o;
        String basePlanId = skuDetail2 != null ? skuDetail2.getBasePlanId() : null;
        WebPayConfig webPayConfig2 = bVar.k;
        a.b(activityK, str2, strA, this.b, this.c, identifier, this.d, this.e, this.f, basePlanId, str, webPayConfig2 != null ? webPayConfig2.getShowThirdPayUrl() : null);
        return Unit.a;
    }
}
