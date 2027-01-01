package com.newleaf.app.android.victor.paylib.iap;

import android.text.TextUtils;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CreateOrderResponse;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GooglePayHelper$generatePrepaymentOrder$2", f = "GooglePayHelper.kt", i = {}, l = {1040}, m = "invokeSuspend", n = {}, nl = {1039}, s = {}, v = 2)
final class GooglePayHelper$generatePrepaymentOrder$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProductDetails $productDetails;
    final /* synthetic */ Purchase $purchase;
    final /* synthetic */ Ref$ObjectRef<String> $purchaseHis;
    final /* synthetic */ List<Purchase> $purchaseList;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePayHelper$generatePrepaymentOrder$2(b bVar, Ref$ObjectRef<String> ref$ObjectRef, ProductDetails productDetails, Purchase purchase, List<Purchase> list, Continuation<? super GooglePayHelper$generatePrepaymentOrder$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$purchaseHis = ref$ObjectRef;
        this.$productDetails = productDetails;
        this.$purchase = purchase;
        this.$purchaseList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePayHelper$generatePrepaymentOrder$2(this.this$0, this.$purchaseHis, this.$productDetails, this.$purchase, this.$purchaseList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GooglePayHelper$generatePrepaymentOrder$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objY;
        String str;
        String str2;
        int sub_lev_trans_type;
        Object next;
        List<String> products;
        String str3;
        Object next2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        String purchaseToken = null;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b bVar = this.this$0;
            if (bVar.o == null) {
                bVar.h(56, ji1.o(R.string.purchase_failed), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
                return Unit.a;
            }
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            SkuDetail skuDetail = this.this$0.o;
            skuDetail.getClass();
            Integer numBoxInt = Boxing.boxInt(skuDetail.getGid());
            SkuDetail skuDetail2 = this.this$0.o;
            skuDetail2.getClass();
            String product_id = skuDetail2.getProduct_id();
            SkuDetail skuDetail3 = this.this$0.o;
            skuDetail3.getClass();
            String product_id2 = skuDetail3.getProduct_id();
            ReportBean reportBean = this.this$0.p;
            Integer numBoxInt2 = reportBean != null ? Boxing.boxInt(reportBean.getIsQuickBuy()) : null;
            SkuDetail skuDetail4 = this.this$0.o;
            skuDetail4.getClass();
            String order_source = skuDetail4.getOrder_source();
            ReportBean reportBean2 = this.this$0.p;
            String playTraceId = reportBean2 != null ? reportBean2.getPlayTraceId() : null;
            SkuDetail skuDetail5 = this.this$0.o;
            skuDetail5.getClass();
            String identifier = skuDetail5.getIdentifier();
            String str4 = this.$purchaseHis.element;
            SkuDetail skuDetail6 = this.this$0.o;
            skuDetail6.getClass();
            String basePlanId = skuDetail6.getBasePlanId();
            SkuDetail skuDetail7 = this.this$0.o;
            skuDetail7.getClass();
            String create_order_report = skuDetail7.getCreate_order_report();
            this.label = 1;
            objY = gi1Var.y(numBoxInt, product_id, product_id2, 0, numBoxInt2, order_source, playTraceId, identifier, str4, basePlanId, create_order_report, this);
            if (objY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objY = obj;
        }
        BaseResp baseResp = (BaseResp) objY;
        if (baseResp.isResponceOk()) {
            int status = ((CreateOrderResponse) baseResp.data).getStatus();
            if (status == 1) {
                this.this$0.b = ((CreateOrderResponse) baseResp.data).getOrder_id();
                WebPayConfig webPayConfig = this.this$0.k;
                if (webPayConfig != null) {
                    webPayConfig.setOrderId(((CreateOrderResponse) baseResp.data).getOrder_id());
                }
                WebPayConfig webPayConfig2 = this.this$0.k;
                if (webPayConfig2 != null) {
                    webPayConfig2.setCreateOrderTime(Boxing.boxLong(baseResp.getServerTime()));
                }
                WebPayConfig webPayConfig3 = this.this$0.k;
                if (webPayConfig3 != null) {
                    com.newleaf.app.android.victor.paylib.a.l.getClass();
                    webPayConfig3.setThirdPayUrl(com.newleaf.app.android.victor.paylib.a.c(webPayConfig3));
                }
                b bVar2 = this.this$0;
                bVar2.f2164i = this.$productDetails;
                Purchase purchase = this.$purchase;
                if (purchase != null) {
                    bVar2.c(purchase, bVar2.b);
                } else if (bVar2.g && ((CreateOrderResponse) baseResp.data).getVip_transfer() == 1) {
                    this.this$0.h(108, ((CreateOrderResponse) baseResp.data).getTrans_merchant_order_id(), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
                } else {
                    b bVar3 = this.this$0;
                    if (bVar3.g) {
                        bVar3.d = "subs";
                        int sub_lev_trans_type2 = ((CreateOrderResponse) baseResp.data).getSub_lev_trans_type();
                        if (sub_lev_trans_type2 == 1 || sub_lev_trans_type2 == 2 || sub_lev_trans_type2 == 3) {
                            sub_lev_trans_type = ((CreateOrderResponse) baseResp.data).getSub_lev_trans_type();
                            b bVar4 = this.this$0;
                            List<Purchase> list = this.$purchaseList;
                            String trans_merchant_order_id = ((CreateOrderResponse) baseResp.data).getTrans_merchant_order_id();
                            bVar4.getClass();
                            if (trans_merchant_order_id != null) {
                                try {
                                    if (trans_merchant_order_id.length() <= 0 || list == null) {
                                        str3 = null;
                                    } else {
                                        Iterator<T> it = list.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                        } while (!TextUtils.equals(((Purchase) next).getOrderId(), trans_merchant_order_id));
                                        Purchase purchase2 = (Purchase) next;
                                        if (purchase2 == null || (products = purchase2.getProducts()) == null) {
                                            str3 = null;
                                        } else {
                                            str3 = (String) CollectionsKt.firstOrNull(products);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            } else {
                                str3 = null;
                            }
                            b bVar5 = this.this$0;
                            List<Purchase> list2 = this.$purchaseList;
                            String trans_merchant_order_id2 = ((CreateOrderResponse) baseResp.data).getTrans_merchant_order_id();
                            bVar5.getClass();
                            if (trans_merchant_order_id2 != null) {
                                try {
                                    if (trans_merchant_order_id2.length() > 0 && list2 != null) {
                                        Iterator<T> it2 = list2.iterator();
                                        do {
                                            if (!it2.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it2.next();
                                        } while (!TextUtils.equals(((Purchase) next2).getOrderId(), trans_merchant_order_id2));
                                        Purchase purchase3 = (Purchase) next2;
                                        if (purchase3 != null) {
                                            purchaseToken = purchase3.getPurchaseToken();
                                        }
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                            str2 = str3;
                            str = purchaseToken;
                        }
                        int i3 = sub_lev_trans_type;
                        b bVar6 = this.this$0;
                        String str5 = bVar6.b;
                        str5.getClass();
                        bVar6.g(str5, this.$productDetails, str2, str, i3);
                    } else {
                        bVar3.d = "inapp";
                    }
                    sub_lev_trans_type = 0;
                    str2 = null;
                    str = null;
                    int i4 = sub_lev_trans_type;
                    b bVar7 = this.this$0;
                    String str6 = bVar7.b;
                    str6.getClass();
                    bVar7.g(str6, this.$productDetails, str2, str, i4);
                }
            } else if (status == 2) {
                this.this$0.h(101, ji1.o(R.string.pre_order_failed), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
                b bVar8 = this.this$0;
                SkuDetail skuDetail8 = bVar8.o;
                b.u(bVar8, "pay_failed", "", "", null, skuDetail8 != null ? skuDetail8.getProduct_id() : null, null, null, "3007   code = 2", "Pre-order failed", 0, null, null, 7784);
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String strO = ji1.o(R.string.pre_order_failed);
                cVar.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3007 code=2", strO, "pay", "", "", 0, 0, "", "", null, 512);
            }
        } else {
            this.this$0.h(101, ji1.o(R.string.pre_order_failed), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
            b bVar9 = this.this$0;
            SkuDetail skuDetail9 = bVar9.o;
            b.u(bVar9, "pay_failed", "", "", null, skuDetail9 != null ? skuDetail9.getProduct_id() : null, null, null, "3007", "Pre-order failed", 0, null, null, 7784);
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            cVar2.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "3007 code=2", "service return null data", "pay", "", "", 0, 0, "", "", null, 512);
        }
        return Unit.a;
    }
}
