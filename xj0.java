package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.google.android.gms.tasks.OnSuccessListener;
import com.newleaf.app.android.victor.paylib.iap.a;
import io.bidmachine.BidMachine;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xj0 implements kq5, ProductDetailsResponseListener, OnSuccessListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xj0(Context context, boolean z) {
        this.b = context;
        this.a = z;
    }

    @Override // defpackage.kq5
    public Object get() {
        return BidMachine.lambda$setConsentConfig$3(this.a, (String) this.b);
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        jna jnaVar = (jna) this.b;
        billingResult.getClass();
        queryProductDetailsResult.getClass();
        try {
            if (billingResult.getResponseCode() != 0) {
                jnaVar.S(new b17(103, null, "get sku detail info fail ResponseCode = " + billingResult.getResponseCode()));
                return;
            }
            List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
            productDetailsList.getClass();
            if (productDetailsList.isEmpty()) {
                jnaVar.S(new b17(52, null, "skuDetailsList is null"));
                return;
            }
            if (!this.a) {
                List<ProductDetails> productDetailsList2 = queryProductDetailsResult.getProductDetailsList();
                productDetailsList2.getClass();
                jnaVar.U(productDetailsList2);
            } else {
                ProductDetails productDetails = queryProductDetailsResult.getProductDetailsList().get(0);
                if (productDetails != null) {
                    jnaVar.T(productDetails);
                } else {
                    BillingClient billingClient = a.a;
                    a.i(52, null, "pay sku not match");
                }
            }
        } catch (Exception e) {
            jnaVar.S(new b17(54, null, String.valueOf(e.getMessage())));
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        SharedPreferences.Editor editorEdit = rv.O((Context) this.b).edit();
        editorEdit.putBoolean("proxy_retention", this.a);
        editorEdit.apply();
    }

    public /* synthetic */ xj0(boolean z, Object obj) {
        this.a = z;
        this.b = obj;
    }
}
