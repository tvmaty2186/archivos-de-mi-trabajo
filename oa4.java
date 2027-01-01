package defpackage;

import android.text.TextUtils;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.iap.PendingPurchase;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oa4 extends jna {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f3787i;

    public /* synthetic */ oa4(b bVar, int i2) {
        this.f3786h = i2;
        this.f3787i = bVar;
    }

    @Override // defpackage.jna
    public void N() {
        switch (this.f3786h) {
            case 0:
                rv.S("cms_pay", "checkGoogleServiceConnectStatus querySkuDetailsAsync");
                if (na4.a.r()) {
                    k kVar = k.k;
                    ArrayList arrayListE = kVar.e();
                    b bVar = this.f3787i;
                    b.t(bVar, arrayListE, "inapp");
                    b.t(bVar, kVar.h(), "subs");
                }
                break;
        }
    }

    @Override // defpackage.jna
    public void Q(b17 b17Var) {
        switch (this.f3786h) {
            case 1:
                String strO = ji1.o(R.string.purchase_failed);
                int i2 = b17Var.b;
                this.f3787i.h(101, strO, Integer.valueOf(i2));
                c cVar = lt8.a;
                String strH = dv9.h("3005 code=", i2);
                String str = (String) b17Var.c;
                cVar.getClass();
                c.s(cVar, strH, str, "pay", "", "", 0, 0, "", "", null, 512);
                break;
            case 2:
                dv9.v("queryAndRepairUnconsumedOrders INAPP fail: ", (String) b17Var.c, "cms_pay");
                break;
            case 3:
                dv9.v("queryAndRepairUnconsumedOrders SUBS fail: ", (String) b17Var.c, "cms_pay");
                break;
        }
    }

    @Override // defpackage.jna
    public void R(b17 b17Var, List list) {
        Object obj;
        String productId;
        SkuDetail skuDetail;
        int i2 = this.f3786h;
        b bVar = this.f3787i;
        switch (i2) {
            case 1:
                b bVar2 = this.f3787i;
                ArrayList arrayList = bVar2.e;
                Object obj2 = null;
                if (!ji1.s(list)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        SkuDetail skuDetail2 = bVar2.o;
                        String product_id = skuDetail2 != null ? skuDetail2.getProduct_id() : null;
                        List<String> products = purchase.getProducts();
                        products.getClass();
                        if (TextUtils.equals(product_id, (CharSequence) CollectionsKt.firstOrNull(products))) {
                            if (purchase.getPurchaseState() == 2) {
                                PendingPurchase pendingPurchase = new PendingPurchase();
                                pendingPurchase.setPendingPurchase(purchase);
                                pendingPurchase.setPendingProductType(bVar2.g ? "subs" : "inapp");
                                bVar2.j = pendingPurchase;
                                bVar2.d = bVar2.g ? "subs" : "inapp";
                                AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
                                String obfuscatedProfileId = accountIdentifiers != null ? accountIdentifiers.getObfuscatedProfileId() : null;
                                if (!TextUtils.isEmpty(obfuscatedProfileId)) {
                                    int size = arrayList.size();
                                    int i3 = 0;
                                    int i4 = 0;
                                    do {
                                        if (i4 >= size) {
                                            obj = null;
                                            break;
                                        }
                                        obj = arrayList.get(i4);
                                        i4++;
                                        productId = ((ProductDetails) obj).getProductId();
                                        skuDetail = bVar2.o;
                                    } while (!Intrinsics.b(productId, skuDetail != null ? skuDetail.getProduct_id() : null));
                                    if (obj != null) {
                                        obfuscatedProfileId.getClass();
                                        int size2 = arrayList.size();
                                        while (i3 < size2) {
                                            Object obj3 = arrayList.get(i3);
                                            i3++;
                                            String productId2 = ((ProductDetails) obj3).getProductId();
                                            SkuDetail skuDetail3 = bVar2.o;
                                            if (Intrinsics.b(productId2, skuDetail3 != null ? skuDetail3.getProduct_id() : null)) {
                                                obj2 = obj3;
                                                break;
                                            }
                                        }
                                        bVar2.g(obfuscatedProfileId, (ProductDetails) obj2, null, null, 0);
                                    }
                                }
                                b.f(bVar2, null, 3);
                            } else if (!bVar2.g) {
                                bVar2.f = true;
                                bVar2.d = "inapp";
                                bVar2.d(purchase);
                            } else if (!purchase.isAcknowledged()) {
                                bVar2.f = true;
                                bVar2.d = "subs";
                                bVar2.d(purchase);
                            } else {
                                b.f(bVar2, list, 1);
                            }
                            break;
                        } else if (bVar2.g && purchase.getPurchaseState() == 1) {
                            b.f(bVar2, list, 1);
                            break;
                        }
                    }
                }
                b.f(bVar2, null, 3);
                break;
            case 2:
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Purchase purchase2 = (Purchase) it2.next();
                    if (purchase2.getPurchaseState() == 1) {
                        dv9.v("queryAndRepairUnconsumedOrders: found unconsumed INAPP ", purchase2.getOrderId(), "cms_pay");
                        bVar.f = true;
                        bVar.d = "inapp";
                        bVar.d(purchase2);
                    }
                }
                break;
            case 3:
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    Purchase purchase3 = (Purchase) it3.next();
                    if (purchase3.getPurchaseState() == 1 && !purchase3.isAcknowledged()) {
                        dv9.v("queryAndRepairUnconsumedOrders: found unacknowledged SUBS ", purchase3.getOrderId(), "cms_pay");
                        bVar.f = true;
                        bVar.d = "subs";
                        bVar.d(purchase3);
                    }
                }
                break;
        }
    }
}
