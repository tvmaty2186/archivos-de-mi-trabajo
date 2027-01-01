package com.newleaf.app.android.victor.paylib.iap;

import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingProgramReportingDetailsParams;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CreateOrderResponse;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.b46;
import defpackage.fa4;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.kw3;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.zy5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GoogleUSPayBilling$createOrder$2", f = "GoogleUSPayBilling.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, nl = {157}, s = {}, v = 2)
final class GoogleUSPayBilling$createOrder$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public GoogleUSPayBilling$createOrder$2(Continuation<? super GoogleUSPayBilling$createOrder$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleUSPayBilling$createOrder$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleUSPayBilling$createOrder$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0150  */
    /* JADX WARN: Code duplicated, block: B:47:0x0164  */
    /* JADX WARN: Code duplicated, block: B:48:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objY;
        SkuDetail skuDetail;
        String product_id;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            if (d.c == null) {
                String strO = ji1.o(R.string.purchase_failed);
                Integer numBoxInt = Boxing.boxInt(56);
                pa2 pa2Var = ow2.a;
                ki1.C(fa4.a, b46.a, null, new GoogleUSPayBilling$payFail$1(101, strO, numBoxInt, null), 2);
                return Unit.a;
            }
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            SkuDetail skuDetail2 = d.c;
            skuDetail2.getClass();
            Integer numBoxInt2 = Boxing.boxInt(skuDetail2.getGid());
            SkuDetail skuDetail3 = d.c;
            skuDetail3.getClass();
            String product_id2 = skuDetail3.getProduct_id();
            SkuDetail skuDetail4 = d.c;
            skuDetail4.getClass();
            String product_id3 = skuDetail4.getProduct_id();
            ReportBean reportBean = d.d;
            Integer numBoxInt3 = reportBean != null ? Boxing.boxInt(reportBean.getIsQuickBuy()) : null;
            SkuDetail skuDetail5 = d.c;
            skuDetail5.getClass();
            String order_source = skuDetail5.getOrder_source();
            ReportBean reportBean2 = d.d;
            String playTraceId = reportBean2 != null ? reportBean2.getPlayTraceId() : null;
            SkuDetail skuDetail6 = d.c;
            skuDetail6.getClass();
            String identifier = skuDetail6.getIdentifier();
            SkuDetail skuDetail7 = d.c;
            skuDetail7.getClass();
            String basePlanId = skuDetail7.getBasePlanId();
            SkuDetail skuDetail8 = d.c;
            skuDetail8.getClass();
            String create_order_report = skuDetail8.getCreate_order_report();
            this.label = 1;
            objY = gi1Var.y(numBoxInt2, product_id2, product_id3, 0, numBoxInt3, order_source, playTraceId, identifier, "", basePlanId, create_order_report, this);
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
        if (baseResp.isResponceOk() && ((CreateOrderResponse) baseResp.data).getStatus() == 1) {
            CreateOrderResponse createOrderResponse = (CreateOrderResponse) baseResp.data;
            if (TextUtils.isEmpty(createOrderResponse != null ? createOrderResponse.getOrder_id() : null)) {
                d.a(101, ji1.o(R.string.pre_order_failed), Boxing.boxInt(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
                skuDetail = d.c;
                if (skuDetail != null) {
                    product_id = skuDetail.getProduct_id();
                } else {
                    product_id = null;
                }
                d.b(3688, "pay_failed", "", null, product_id);
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                cVar.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3007 code=2", "service return null data", "pay", "", "", 0, 0, "", "", null, 512);
            } else {
                d.f = ((CreateOrderResponse) baseResp.data).getOrder_id();
                WebPayConfig webPayConfig = d.b;
                if (webPayConfig != null) {
                    webPayConfig.setOrderId(((CreateOrderResponse) baseResp.data).getOrder_id());
                }
                WebPayConfig webPayConfig2 = d.b;
                if (webPayConfig2 != null) {
                    webPayConfig2.setCreateOrderTime(Boxing.boxLong(baseResp.getServerTime()));
                }
                WebPayConfig webPayConfig3 = d.b;
                if (webPayConfig3 != null) {
                    com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
                    WebPayConfig webPayConfig4 = d.b;
                    aVar.getClass();
                    webPayConfig3.setThirdPayUrl(com.newleaf.app.android.victor.paylib.a.c(webPayConfig4));
                }
                zy5.a.f("cms_pay", "US pay create order orderId = " + d.f);
                c cVar2 = new c();
                BillingProgramReportingDetailsParams billingProgramReportingDetailsParamsBuild = BillingProgramReportingDetailsParams.newBuilder().setBillingProgram(1).build();
                billingProgramReportingDetailsParamsBuild.getClass();
                BillingClient billingClient = d.a;
                if (billingClient != null) {
                    billingClient.createBillingProgramReportingDetailsAsync(billingProgramReportingDetailsParamsBuild, new kw3(cVar2, 4));
                }
            }
        } else {
            d.a(101, ji1.o(R.string.pre_order_failed), Boxing.boxInt(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
            skuDetail = d.c;
            if (skuDetail != null) {
                product_id = skuDetail.getProduct_id();
            } else {
                product_id = null;
            }
            d.b(3688, "pay_failed", "", null, product_id);
            com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
            cVar3.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.s(cVar3, "3007 code=2", "service return null data", "pay", "", "", 0, 0, "", "", null, 512);
        }
        return Unit.a;
    }
}
