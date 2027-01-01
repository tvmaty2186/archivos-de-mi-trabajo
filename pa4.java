package defpackage;

import com.android.billingclient.api.ProductDetails;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.iap.BillingMode;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pa4 extends jna {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f3868i;
    public final /* synthetic */ Object j;

    public pa4(String str, b bVar) {
        this.f3867h = 2;
        this.j = str;
        this.f3868i = bVar;
    }

    @Override // defpackage.jna
    public void N() {
        switch (this.f3867h) {
            case 1:
                BillingMode billingMode = BillingMode.US_CONTENT_PAY;
                b bVar = this.f3868i;
                bVar.getClass();
                billingMode.getClass();
                bVar.l = billingMode;
                ((r36) this.j).N();
                break;
        }
    }

    @Override // defpackage.jna
    public void O() {
        switch (this.f3867h) {
            case 1:
                this.f3868i.q(BillingMode.NORMAL, (r36) this.j);
                break;
        }
    }

    @Override // defpackage.jna
    public void S(b17 b17Var) {
        int i2 = this.f3867h;
        Object obj = this.j;
        b bVar = this.f3868i;
        int i3 = 0;
        switch (i2) {
            case 0:
                int i4 = b17Var.b;
                List list = (List) obj;
                ArrayList arrayList = bVar.e;
                int size = arrayList.size();
                ProductDetails productDetails = null;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ProductDetails productDetails2 = (ProductDetails) obj2;
                    String productId = productDetails2.getProductId();
                    SkuDetail skuDetail = bVar.o;
                    if (Intrinsics.b(productId, skuDetail != null ? skuDetail.getProduct_id() : null)) {
                        productDetails = productDetails2;
                    }
                }
                if (productDetails == null) {
                    bVar.h(101, ji1.o(R.string.purchase_failed), Integer.valueOf(i4));
                    c cVar = lt8.a;
                    String strH = dv9.h("3009 code=", i4);
                    String str = (String) b17Var.c;
                    cVar.getClass();
                    c.s(cVar, strH, str, "pay", "", "", 0, 0, "", "", null, 512);
                } else {
                    bVar.j(productDetails, list);
                }
                break;
            case 2:
                String str2 = (String) b17Var.c;
                String str3 = (String) obj;
                if (str3.equals("inapp")) {
                    dv9.v("onSkuDetailFail  INAPP ", str2, "cms_pay");
                    bVar.m = false;
                }
                if (str3.equals("subs")) {
                    dv9.v("onSkuDetailFail  SUBS  ", str2, "cms_pay");
                    bVar.n = false;
                }
                break;
        }
    }

    @Override // defpackage.jna
    public void T(ProductDetails productDetails) {
        switch (this.f3867h) {
            case 0:
                this.f3868i.j(productDetails, (List) this.j);
                break;
        }
    }

    @Override // defpackage.jna
    public void U(List list) {
        switch (this.f3867h) {
            case 2:
                list.getClass();
                if (((String) this.j).equals("inapp")) {
                    rv.S("cms_pay", "onSkuDetailFinished  INAPP");
                    this.f3868i.m = false;
                }
                if (((String) this.j).equals("subs")) {
                    rv.S("cms_pay", "onSkuDetailFinished  SUBS");
                    this.f3868i.n = false;
                }
                b bVar = this.f3868i;
                synchronized (bVar.e) {
                    if (!ji1.s(list)) {
                        bVar.e.addAll(list);
                    }
                    break;
                }
                return;
            default:
                super.U(list);
                return;
        }
    }

    public /* synthetic */ pa4(b bVar, Object obj, int i2) {
        this.f3867h = i2;
        this.f3868i = bVar;
        this.j = obj;
    }
}
