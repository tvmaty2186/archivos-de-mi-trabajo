package com.newleaf.app.android.victor.paylib.iap;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.Purchase;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.fa4;
import defpackage.g58;
import defpackage.gi1;
import defpackage.gz6;
import defpackage.i93;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.lj3;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qa4;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.y02;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GooglePayHelper$checkOrder$2", f = "GooglePayHelper.kt", i = {0}, l = {1175}, m = "invokeSuspend", n = {"resp"}, nl = {1177}, s = {"L$0"}, v = 2)
final class GooglePayHelper$checkOrder$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $map;
    final /* synthetic */ Purchase $purchase;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePayHelper$checkOrder$2(Map<String, String> map, b bVar, Purchase purchase, Continuation<? super GooglePayHelper$checkOrder$2> continuation) {
        super(2, continuation);
        this.$map = map;
        this.this$0 = bVar;
        this.$purchase = purchase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePayHelper$checkOrder$2(this.$map, this.this$0, this.$purchase, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GooglePayHelper$checkOrder$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v35, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRefO;
        Ref$ObjectRef ref$ObjectRef;
        T t;
        CheckResponse checkResponse;
        CheckResponse checkResponse2;
        String orderSrc;
        String str;
        String obfuscatedProfileId;
        int iIntValue;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Integer numBoxInt = null;
        if (i2 == 0) {
            ref$ObjectRefO = y02.o(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            Map<String, String> map = this.$map;
            this.L$0 = ref$ObjectRefO;
            this.L$1 = ref$ObjectRefO;
            this.label = 1;
            Object objP = gi1Var.p(map, this);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            t = objP;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            ref$ObjectRefO = (Ref$ObjectRef) this.L$0;
            kotlin.b.b(obj);
            t = obj;
        }
        ref$ObjectRef.element = t;
        if (((BaseResp) ref$ObjectRefO.element).isResponceOk() && (((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 1 || ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 3 || ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 7)) {
            if (((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 1) {
                g gVar = g.a;
                String strH = jl5.h("last_pay_type_record_", xxa.a.A());
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.h(1001, strH);
                ReportBean reportBean = this.this$0.p;
                if (reportBean != null) {
                    if (((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getAdd_coins() > 0) {
                        lt8.a.O(reportBean.getSceneName(), reportBean.getPageName(), reportBean.getBookId(), reportBean.getChapterId(), reportBean.getChapterOrderId(), "vc_01", Boxing.boxInt(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getAdd_coins()), Boxing.boxInt(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getCoins()), "pay_get", reportBean.getTBookId(), "", reportBean.getPlayTraceId(), reportBean.getClipId(), reportBean.getClickClipId(), reportBean.getReportInfo());
                    }
                    if (((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getAdd_bonus() > 0) {
                        lt8.a.O(reportBean.getSceneName(), reportBean.getPageName(), reportBean.getBookId(), reportBean.getChapterId(), reportBean.getChapterOrderId(), "vc_02", Boxing.boxInt(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getAdd_bonus()), Boxing.boxInt(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getBonus()), "recharge_gift_get", reportBean.getTBookId(), "", reportBean.getPlayTraceId(), reportBean.getClipId(), reportBean.getClickClipId(), reportBean.getReportInfo());
                    }
                }
            }
            ReportBean reportBean2 = this.this$0.p;
            String playTraceId = reportBean2 != null ? reportBean2.getPlayTraceId() : null;
            ReportBean reportBean3 = this.this$0.p;
            if (TextUtils.isEmpty(reportBean3 != null ? reportBean3.getPlayTraceId() : null)) {
                playTraceId = ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getPlay_trace_id();
            }
            String str2 = playTraceId;
            ReportBean reportBean4 = this.this$0.p;
            if (reportBean4 != null) {
                reportBean4.getPopPosition();
            }
            b bVar = this.this$0;
            if (bVar.f) {
                orderSrc = RequestParameters.X_OSS_RESTORE;
                str = orderSrc;
            } else {
                ReportBean reportBean5 = bVar.p;
                String orderSrc2 = reportBean5 != null ? reportBean5.getOrderSrc() : null;
                if (orderSrc2 == null || orderSrc2.length() == 0) {
                    orderSrc = RequestParameters.X_OSS_RESTORE;
                } else {
                    ReportBean reportBean6 = this.this$0.p;
                    if (reportBean6 != null) {
                        orderSrc = reportBean6.getOrderSrc();
                    } else {
                        str = null;
                    }
                }
                str = orderSrc;
            }
            AccountIdentifiers accountIdentifiers = this.$purchase.getAccountIdentifiers();
            accountIdentifiers.getClass();
            if (TextUtils.isEmpty(accountIdentifiers.getObfuscatedProfileId())) {
                obfuscatedProfileId = this.$map.get(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID);
            } else {
                AccountIdentifiers accountIdentifiers2 = this.$purchase.getAccountIdentifiers();
                accountIdentifiers2.getClass();
                obfuscatedProfileId = accountIdentifiers2.getObfuscatedProfileId();
            }
            String str3 = obfuscatedProfileId;
            String orderId = this.$purchase.getOrderId();
            List<String> products = this.$purchase.getProducts();
            products.getClass();
            String str4 = (String) CollectionsKt.firstOrNull(products);
            Double dBoxDouble = Boxing.boxDouble(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getAmount());
            if (dBoxDouble == null) {
                iIntValue = 0;
            } else {
                try {
                    iIntValue = new BigDecimal(String.valueOf(dBoxDouble.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                } catch (Exception e) {
                    int iDoubleValue = (int) (dBoxDouble.doubleValue() * 100.0d);
                    e.printStackTrace();
                    iIntValue = iDoubleValue;
                }
            }
            b.u(this.this$0, "pay_complete", str3, orderId, null, str4, str, str2, null, null, iIntValue, Boxing.boxInt(((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus()), ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getSever_payment_info(), 2440);
            boolean zEquals = TextUtils.equals(this.this$0.d, "inapp");
            b bVar2 = this.this$0;
            fa4 fa4Var = fa4.a;
            if (zEquals) {
                T t2 = ((BaseResp) ref$ObjectRefO.element).data;
                t2.getClass();
                CheckResponse checkResponse3 = (CheckResponse) t2;
                boolean zA = b.a(this.this$0, this.$map);
                boolean z = ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 1;
                bVar2.getClass();
                rv.S("GooglePayHelper", "success  payCoins=" + checkResponse3.getAdd_coins() + "  totalCoins" + checkResponse3.getCoins());
                if (z) {
                    Lazy lazy = lj3.a;
                    SkuDetail skuDetail = bVar2.o;
                    lj3.c(skuDetail != null ? skuDetail.getProduct_id() : null, checkResponse3.getAmount());
                    SkuDetail skuDetail2 = bVar2.o;
                    String product_id = skuDetail2 != null ? skuDetail2.getProduct_id() : null;
                    double amount = checkResponse3.getAmount();
                    SkuDetail skuDetail3 = bVar2.o;
                    com.newleaf.app.android.victor.report.kissreport.a.d(product_id, String.valueOf(skuDetail3 != null ? Integer.valueOf(skuDetail3.getGid()) : null), amount);
                }
                if (zA) {
                    l lVar = xxa.a;
                    lVar.y0(checkResponse3.getCoins());
                    lVar.x0(checkResponse3.getBonus());
                    if (checkResponse3.getAccount() != null) {
                        lVar.E0(checkResponse3.getAccount(), true);
                    }
                }
                pa2 pa2Var = ow2.a;
                ki1.C(fa4Var, b46.a, null, new GooglePayHelper$success$1(bVar2, checkResponse3, false, null), 2);
                bVar2.v();
                b bVar3 = this.this$0;
                Purchase purchase = this.$purchase;
                boolean z2 = bVar3.f;
                if (purchase != null) {
                    BillingClient billingClient = a.a;
                    qa4 qa4Var = new qa4(z2, bVar3);
                    try {
                        if (a.f()) {
                            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                            ref$ObjectRef2.element = purchase.getProducts().get(0);
                            String purchaseToken = purchase.getPurchaseToken();
                            purchaseToken.getClass();
                            if (purchaseToken.length() == 0) {
                                a.h(null, 201, "purchase token is empty", qa4Var);
                            } else {
                                ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchaseToken).build();
                                consumeParamsBuild.getClass();
                                i93 i93Var = new i93(ref$ObjectRef2, purchase, qa4Var, false, 5);
                                BillingClient billingClient2 = a.a;
                                if (billingClient2 != null) {
                                    billingClient2.consumeAsync(consumeParamsBuild, i93Var);
                                }
                            }
                        } else {
                            a.h(null, 51, "pay service not ready", qa4Var);
                        }
                    } catch (Exception unused) {
                    }
                }
            } else if (TextUtils.equals(bVar2.d, "subs")) {
                b bVar4 = this.this$0;
                T t3 = ((BaseResp) ref$ObjectRefO.element).data;
                t3.getClass();
                CheckResponse checkResponse4 = (CheckResponse) t3;
                boolean zA2 = b.a(this.this$0, this.$map);
                boolean z3 = ((CheckResponse) ((BaseResp) ref$ObjectRefO.element).data).getStatus() == 1;
                bVar4.getClass();
                if (z3) {
                    try {
                        Lazy lazy2 = lj3.a;
                        SkuDetail skuDetail4 = bVar4.o;
                        lj3.c(skuDetail4 != null ? skuDetail4.getProduct_id() : null, checkResponse4.getAmount());
                        SkuDetail skuDetail5 = bVar4.o;
                        String product_id2 = skuDetail5 != null ? skuDetail5.getProduct_id() : null;
                        double amount2 = checkResponse4.getAmount();
                        SkuDetail skuDetail6 = bVar4.o;
                        com.newleaf.app.android.victor.report.kissreport.a.d(product_id2, String.valueOf(skuDetail6 != null ? Integer.valueOf(skuDetail6.getGid()) : null), amount2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (zA2 && checkResponse4.getAccount() != null) {
                    try {
                        xxa.a.E0(checkResponse4.getAccount(), true);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                g gVar2 = g.a;
                g.s0(false);
                if (bVar4.c != null) {
                    pa2 pa2Var2 = ow2.a;
                    ki1.C(fa4Var, b46.a, null, new GooglePayHelper$subscribeSuccess$2(bVar4, checkResponse4, false, null), 2);
                }
                bVar4.v();
                BillingClient billingClient3 = a.a;
                Purchase purchase2 = this.$purchase;
                purchase2.getClass();
                purchase2.getProducts().get(0);
                if (a.f()) {
                    String purchaseToken2 = purchase2.getPurchaseToken();
                    purchaseToken2.getClass();
                    if (purchaseToken2.length() == 0) {
                        a.g(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, purchase2, "purchase token is empty");
                    } else {
                        AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase2.getPurchaseToken()).build();
                        acknowledgePurchaseParamsBuild.getClass();
                        BillingClient billingClient4 = a.a;
                        billingClient4.getClass();
                        billingClient4.acknowledgePurchase(acknowledgePurchaseParamsBuild, new gz6(purchase2, 24));
                    }
                } else {
                    a.g(51, null, "pay service not ready");
                }
            }
        } else {
            this.this$0.h(101, ji1.o(R.string.failed_place_the_order), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
            b bVar5 = this.this$0;
            AccountIdentifiers accountIdentifiers3 = this.$purchase.getAccountIdentifiers();
            accountIdentifiers3.getClass();
            String obfuscatedProfileId2 = accountIdentifiers3.getObfuscatedProfileId();
            String orderId2 = this.$purchase.getOrderId();
            List<String> products2 = this.$purchase.getProducts();
            products2.getClass();
            String str5 = (String) CollectionsKt.firstOrNull(products2);
            BaseResp baseResp = (BaseResp) ref$ObjectRefO.element;
            b.u(bVar5, "pay_failed", obfuscatedProfileId2, orderId2, null, str5, null, null, "3006  code=" + ((baseResp == null || (checkResponse2 = (CheckResponse) baseResp.data) == null) ? null : Boxing.boxInt(checkResponse2.getStatus())), "Failed to place the order", 0, null, null, 7784);
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            BaseResp baseResp2 = (BaseResp) ref$ObjectRefO.element;
            if (baseResp2 != null && (checkResponse = (CheckResponse) baseResp2.data) != null) {
                numBoxInt = Boxing.boxInt(checkResponse.getStatus());
            }
            String msg = ((BaseResp) ref$ObjectRefO.element).getMsg();
            cVar.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3006   status=" + numBoxInt, msg, "pay", "", "", 0, 0, "", "", null, 512);
        }
        return Unit.a;
    }
}
