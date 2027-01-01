package com.newleaf.app.android.victor.paylib.dialog;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.un8;
import defpackage.ws1;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2", f = "RechargeConfirmDialog.kt", i = {0, 0, 1, 1}, l = {141, 143}, m = "invokeSuspend", n = {"map", "resp", "map", "resp"}, nl = {143, PsExtractor.PRIVATE_STREAM_1}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class RechargeConfirmDialog$checkOrder$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $orderId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ un8 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2$1", f = "RechargeConfirmDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref$ObjectRef<BaseResp<CheckResponse>> $resp;
        int label;
        final /* synthetic */ un8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef<BaseResp<CheckResponse>> ref$ObjectRef, un8 un8Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = ref$ObjectRef;
            this.this$0 = un8Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r20v0 */
        /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r20v2 */
        /* JADX WARN: Type inference failed for: r22v0 */
        /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r22v2 */
        /* JADX WARN: Type inference failed for: r28v0 */
        /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r28v2 */
        /* JADX WARN: Type inference failed for: r31v0 */
        /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r31v2 */
        /* JADX WARN: Type inference failed for: r32v0 */
        /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r32v2 */
        /* JADX WARN: Type inference failed for: r34v0 */
        /* JADX WARN: Type inference failed for: r34v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r34v2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PurchaseItem purchaseItem;
            String strValueOf;
            String str;
            int iIntValue;
            ReportBean reportBean;
            WebPayConfig.WebSkuDetail webSkuDetail;
            String pay_channel;
            WebPayConfig.WebSkuDetail webSkuDetail2;
            WebPayConfig.WebSkuDetail webSkuDetail3;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            if (this.$resp.element.isResponceOk() && (this.$resp.element.data.getStatus() == 1 || this.$resp.element.data.getStatus() == 3)) {
                com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
                CheckResponse checkResponse = this.$resp.element.data;
                checkResponse.getClass();
                aVar.h(checkResponse);
                WebPayConfig webPayConfig = this.this$0.k;
                if (webPayConfig != null && (purchaseItem = webPayConfig.getPurchaseItem()) != null) {
                    int type = purchaseItem.getType();
                    PurchaseItem.Companion.getClass();
                    if (type == PurchaseItem.WEB_SPECIFIC) {
                        un8 un8Var = this.this$0;
                        CheckResponse checkResponse2 = this.$resp.element.data;
                        WebPayConfig webPayConfig2 = un8Var.k;
                        c cVar = lt8.a;
                        ReportBean reportBean2 = un8Var.n;
                        String sceneName = reportBean2 != null ? reportBean2.getSceneName() : null;
                        ReportBean reportBean3 = un8Var.n;
                        String pageName = reportBean3 != null ? reportBean3.getPageName() : null;
                        ReportBean reportBean4 = un8Var.n;
                        String orderSrc = reportBean4 != null ? reportBean4.getOrderSrc() : null;
                        String str2 = un8Var.f4305i;
                        String merchant_order_id = checkResponse2 != null ? checkResponse2.getMerchant_order_id() : null;
                        if (webPayConfig2 == null || (webSkuDetail3 = webPayConfig2.getWebSkuDetail()) == null || (strValueOf = String.valueOf(webSkuDetail3.getGid())) == null) {
                            strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                        }
                        String str3 = strValueOf;
                        String productId = (webPayConfig2 == null || (webSkuDetail2 = webPayConfig2.getWebSkuDetail()) == null) ? null : webSkuDetail2.getProductId();
                        Double dValueOf = checkResponse2 != null ? Double.valueOf(checkResponse2.getAmount()) : null;
                        if (dValueOf == null) {
                            iIntValue = 0;
                            str = null;
                        } else {
                            str = null;
                            try {
                                iIntValue = new BigDecimal(String.valueOf(dValueOf.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                            } catch (Exception e) {
                                int iDoubleValue = (int) (dValueOf.doubleValue() * 100.0d);
                                e.printStackTrace();
                                iIntValue = iDoubleValue;
                            }
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        ReportBean reportBean5 = un8Var.n;
                        String traceId = reportBean5 != null ? reportBean5.getTraceId() : str;
                        ReportBean reportBean6 = un8Var.n;
                        String bookId = reportBean6 != null ? reportBean6.getBookId() : str;
                        ReportBean reportBean7 = un8Var.n;
                        String chapterId = reportBean7 != null ? reportBean7.getChapterId() : str;
                        ReportBean reportBean8 = un8Var.n;
                        ?? chapterOrderId = reportBean8 != null ? reportBean8.getChapterOrderId() : str;
                        ReportBean reportBean9 = un8Var.n;
                        String tBookId = reportBean9 != null ? reportBean9.getTBookId() : str;
                        ?? ValueOf = (checkResponse2 == null || (pay_channel = checkResponse2.getPay_channel()) == null) ? str : Integer.valueOf(Integer.parseInt(pay_channel));
                        ReportBean reportBean10 = un8Var.n;
                        String playTraceId = reportBean10 != null ? reportBean10.getPlayTraceId() : str;
                        ReportBean reportBean11 = un8Var.n;
                        String clipId = reportBean11 != null ? reportBean11.getClipId() : str;
                        ReportBean reportBean12 = un8Var.n;
                        String clickClipId = reportBean12 != null ? reportBean12.getClickClipId() : str;
                        ReportBean reportBean13 = un8Var.n;
                        String reportInfo = reportBean13 != null ? reportBean13.getReportInfo() : str;
                        String discountId = (webPayConfig2 == null || (webSkuDetail = webPayConfig2.getWebSkuDetail()) == null) ? str : webSkuDetail.getDiscountId();
                        ReportBean reportBean14 = un8Var.n;
                        ?? screenType = reportBean14 != null ? reportBean14.getScreenType() : str;
                        ?? ValueOf2 = checkResponse2 != null ? Integer.valueOf(checkResponse2.getStatus()) : str;
                        ReportBean reportBean15 = un8Var.n;
                        c.F(cVar, "pay_complete", sceneName, pageName, orderSrc, str2, merchant_order_id, str3, productId, numValueOf, traceId, bookId, chapterId, chapterOrderId, tBookId, ValueOf, playTraceId, clipId, clickClipId, reportInfo, discountId, screenType, null, null, ValueOf2, reportBean15 != null ? reportBean15.getPayMode() : str, checkResponse2 != null ? checkResponse2.getPayment_method() : str, webPayConfig2 != null ? webPayConfig2.getDiscountChannelInfo() : str, 0, null, null, checkResponse2 != null ? checkResponse2.getSever_payment_info() : str, 1952448512);
                        if (this.$resp.element.data.getStatus() == 1 && (reportBean = this.this$0.n) != null) {
                            Ref$ObjectRef<BaseResp<CheckResponse>> ref$ObjectRef = this.$resp;
                            if (ref$ObjectRef.element.data.getAdd_coins() > 0) {
                                lt8.a.O(reportBean.getSceneName(), reportBean.getPageName(), reportBean.getBookId(), reportBean.getChapterId(), reportBean.getChapterOrderId(), "vc_01", Boxing.boxInt(ref$ObjectRef.element.data.getAdd_coins()), Boxing.boxInt(ref$ObjectRef.element.data.getCoins()), "pay_get", reportBean.getTBookId(), "", reportBean.getPlayTraceId(), reportBean.getClipId(), reportBean.getClickClipId(), reportBean.getReportInfo());
                            }
                            if (ref$ObjectRef.element.data.getAdd_bonus() > 0) {
                                lt8.a.O(reportBean.getSceneName(), reportBean.getPageName(), reportBean.getBookId(), reportBean.getChapterId(), reportBean.getChapterOrderId(), "vc_02", Boxing.boxInt(ref$ObjectRef.element.data.getAdd_bonus()), Boxing.boxInt(ref$ObjectRef.element.data.getBonus()), "recharge_gift_get", reportBean.getTBookId(), "", reportBean.getPlayTraceId(), reportBean.getClipId(), reportBean.getClickClipId(), reportBean.getReportInfo());
                            }
                            if (ref$ObjectRef.element.data.getAdd_points() > 0) {
                                lt8.a.Q(reportBean.getSceneName(), reportBean.getPageName(), Boxing.boxInt(ref$ObjectRef.element.data.getAdd_points()), Boxing.boxInt(ref$ObjectRef.element.data.getPoints()));
                            }
                        }
                    }
                }
            } else {
                com.newleaf.app.android.victor.paylib.webpay.a.c(com.newleaf.app.android.victor.paylib.webpay.a.f, 101, "status = " + this.$resp.element.data.getStatus(), 4);
            }
            this.this$0.p().dismiss();
            this.this$0.dismiss();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeConfirmDialog$checkOrder$2(String str, un8 un8Var, Continuation<? super RechargeConfirmDialog$checkOrder$2> continuation) {
        super(2, continuation);
        this.$orderId = str;
        this.this$0 = un8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RechargeConfirmDialog$checkOrder$2(this.$orderId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RechargeConfirmDialog$checkOrder$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (defpackage.ki1.S(r8, r1, r7) == r0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1c
            java.lang.Object r0 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            java.lang.Object r7 = r7.L$0
            java.util.Map r7 = (java.util.Map) r7
            kotlin.b.b(r8)
            goto L9e
        L1c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L22:
            java.lang.Object r1 = r7.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r4 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
            java.lang.Object r5 = r7.L$0
            java.util.Map r5 = (java.util.Map) r5
            kotlin.b.b(r8)
            goto L7a
        L32:
            kotlin.b.b(r8)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r8 = "order_id"
            java.lang.String r1 = r7.$orderId
            r5.put(r8, r1)
            com.crazymaple.common.base.AppConfig r8 = com.crazymaple.common.base.AppConfig.INSTANCE
            android.app.Application r8 = r8.getApplication()
            java.lang.String r8 = r8.getPackageName()
            java.lang.String r1 = "package_name"
            r5.put(r1, r8)
            un8 r8 = r7.this$0
            java.lang.String r8 = r8.j
            java.lang.String r1 = "merchant_order_id"
            r5.put(r1, r8)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            java.lang.Class<gi1> r8 = defpackage.gi1.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            gi1 r8 = (defpackage.gi1) r8
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r7.L$0 = r6
            r7.L$1 = r1
            r7.L$2 = r1
            r7.label = r4
            java.lang.Object r8 = r8.p(r5, r7)
            if (r8 != r0) goto L79
            goto L9d
        L79:
            r4 = r1
        L7a:
            r1.element = r8
            pa2 r8 = defpackage.ow2.a
            yg4 r8 = defpackage.b46.a
            com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2$1 r1 = new com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2$1
            un8 r6 = r7.this$0
            r1.<init>(r4, r6, r2)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r7.L$0 = r5
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r7.L$1 = r4
            r7.L$2 = r2
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r8, r1, r7)
            if (r7 != r0) goto L9e
        L9d:
            return r0
        L9e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$checkOrder$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
