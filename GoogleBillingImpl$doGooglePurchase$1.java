package com.newleaf.app.android.victor.paylib.iap;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.DeveloperBillingOptionParams;
import com.android.billingclient.api.ProductDetails;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zy5;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GoogleBillingImpl$doGooglePurchase$1", f = "GoogleBillingImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GoogleBillingImpl$doGooglePurchase$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $basePlanId;
    final /* synthetic */ String $offerId;
    final /* synthetic */ String $oldProductId;
    final /* synthetic */ String $oldPurchaseToken;
    final /* synthetic */ String $paymentToken;
    final /* synthetic */ ProductDetails $productDetails;
    final /* synthetic */ String $skuType;
    final /* synthetic */ int $subChangeMode;
    final /* synthetic */ String $thirdPayUrl;
    final /* synthetic */ String $tranOrder;
    final /* synthetic */ String $tranUuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleBillingImpl$doGooglePurchase$1(ProductDetails productDetails, String str, String str2, String str3, String str4, int i2, String str5, Activity activity, String str6, String str7, String str8, String str9, Continuation<? super GoogleBillingImpl$doGooglePurchase$1> continuation) {
        super(2, continuation);
        this.$productDetails = productDetails;
        this.$offerId = str;
        this.$tranUuid = str2;
        this.$tranOrder = str3;
        this.$oldProductId = str4;
        this.$subChangeMode = i2;
        this.$basePlanId = str5;
        this.$activity = activity;
        this.$skuType = str6;
        this.$paymentToken = str7;
        this.$thirdPayUrl = str8;
        this.$oldPurchaseToken = str9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleBillingImpl$doGooglePurchase$1(this.$productDetails, this.$offerId, this.$tranUuid, this.$tranOrder, this.$oldProductId, this.$subChangeMode, this.$basePlanId, this.$activity, this.$skuType, this.$paymentToken, this.$thirdPayUrl, this.$oldPurchaseToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleBillingImpl$doGooglePurchase$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BillingFlowParams.ProductDetailsParams productDetailsParamsBuild;
        String str;
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParamsBuild;
        String str2;
        int i2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            zy5.a.f("cms_pay", "start fo pay  itemSKU=>" + this.$productDetails.getProductId() + "  itemOfferId=>" + this.$offerId + "  tranUuid=>" + this.$tranUuid + "  tranOrder=>" + this.$tranOrder + "  oldProductId=>" + this.$oldProductId + "  subChangeMode=>" + this.$subChangeMode + "  basePlanId=>" + this.$basePlanId);
            Activity activity = this.$activity;
            if (activity == null || activity.isFinishing()) {
                BillingClient billingClient = a.a;
                a.i(54, null, "purchase activity is null or destroyed");
            } else {
                Activity activity2 = this.$activity;
                activity2.getClass();
                if (activity2.isDestroyed()) {
                    BillingClient billingClient2 = a.a;
                    a.i(54, null, "purchase activity is null or destroyed");
                } else {
                    BillingClient billingClient3 = a.a;
                    if (Intrinsics.b(this.$skuType, "subs")) {
                        BillingClient billingClient4 = a.a;
                        String strA = a.a(this.$offerId, this.$basePlanId, this.$productDetails.getSubscriptionOfferDetails());
                        if (this.$subChangeMode <= 0 || (str2 = this.$oldProductId) == null || str2.length() <= 0) {
                            subscriptionProductReplacementParamsBuild = null;
                        } else {
                            int i3 = this.$subChangeMode;
                            if (i3 == 1) {
                                i2 = 4;
                            } else if (i3 != 2) {
                                i2 = 3;
                                if (i3 != 3) {
                                    i2 = 4;
                                }
                            } else {
                                i2 = 5;
                            }
                            subscriptionProductReplacementParamsBuild = BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams.newBuilder().setOldProductId(this.$oldProductId).setReplacementMode(i2).build();
                        }
                        if (TextUtils.isEmpty(strA)) {
                            a.i(54, null, "offerToken is null or empty,offerId=" + this.$offerId);
                            productDetailsParamsBuild = null;
                        } else if (subscriptionProductReplacementParamsBuild != null) {
                            BillingFlowParams.ProductDetailsParams.Builder subscriptionProductReplacementParams = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(this.$productDetails).setSubscriptionProductReplacementParams(subscriptionProductReplacementParamsBuild);
                            strA.getClass();
                            productDetailsParamsBuild = subscriptionProductReplacementParams.setOfferToken(strA).build();
                        } else {
                            BillingFlowParams.ProductDetailsParams.Builder productDetails = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(this.$productDetails);
                            strA.getClass();
                            productDetailsParamsBuild = productDetails.setOfferToken(strA).build();
                        }
                    } else {
                        productDetailsParamsBuild = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(this.$productDetails).build();
                    }
                    if (productDetailsParamsBuild != null) {
                        String str3 = this.$paymentToken;
                        DeveloperBillingOptionParams developerBillingOptionParamsBuild = (str3 == null || str3.length() == 0 || (str = this.$thirdPayUrl) == null || str.length() == 0) ? null : DeveloperBillingOptionParams.newBuilder().setBillingProgram(4).setLinkUri(Uri.parse(this.$thirdPayUrl)).setLaunchMode(2).build();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(productDetailsParamsBuild);
                        BillingFlowParams.Builder builderNewBuilder = BillingFlowParams.newBuilder();
                        String str4 = this.$tranUuid;
                        String str5 = this.$tranOrder;
                        String str6 = this.$oldPurchaseToken;
                        builderNewBuilder.setProductDetailsParamsList(arrayList);
                        builderNewBuilder.setObfuscatedAccountId(str4);
                        builderNewBuilder.setObfuscatedProfileId(str5);
                        if (developerBillingOptionParamsBuild != null) {
                            builderNewBuilder.enableDeveloperBillingOption(developerBillingOptionParamsBuild);
                        }
                        if (str6 != null) {
                            builderNewBuilder.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(str6).build());
                        }
                        BillingFlowParams billingFlowParamsBuild = builderNewBuilder.build();
                        billingFlowParamsBuild.getClass();
                        BillingClient billingClient5 = a.a;
                        billingClient5.getClass();
                        billingClient5.launchBillingFlow(this.$activity, billingFlowParamsBuild);
                    }
                }
            }
        } catch (Exception e) {
            BillingClient billingClient6 = a.a;
            a.i(54, null, String.valueOf(e.getMessage()));
        }
        return Unit.a;
    }
}
