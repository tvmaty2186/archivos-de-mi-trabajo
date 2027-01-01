package com.newleaf.app.android.victor.report.kissreport;

import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.j2b;
import defpackage.m55;
import defpackage.oz;
import defpackage.rd8;
import defpackage.ws1;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$paymentEventReport$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$paymentEventReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap<String, Object> $additionalInfo;
    final /* synthetic */ Integer $amount;
    final /* synthetic */ String $appOrderId;
    final /* synthetic */ Map<String, Object> $channelChooseJumpInfo;
    final /* synthetic */ String $chapId;
    final /* synthetic */ Integer $chapOrderId;
    final /* synthetic */ Integer $checkOrderStatus;
    final /* synthetic */ int $choosePanelUiType;
    final /* synthetic */ String $clickClipId;
    final /* synthetic */ String $clipId;
    final /* synthetic */ List<PayPromotionItem> $discountChannelInfo;
    final /* synthetic */ String $discountId;
    final /* synthetic */ JsonObject $discountInfo;
    final /* synthetic */ String $errCode;
    final /* synthetic */ String $errInfo;
    final /* synthetic */ String $gid;
    final /* synthetic */ String $page;
    final /* synthetic */ Integer $payChannel;
    final /* synthetic */ String $payChannelSubClass;
    final /* synthetic */ String $payLocation;
    final /* synthetic */ Integer $payMode;
    final /* synthetic */ String $payOrderId;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $scene;
    final /* synthetic */ Integer $screenOrientation;
    final /* synthetic */ String $secondEvent;
    final /* synthetic */ String $severPaymentInfo;
    final /* synthetic */ String $sku;
    final /* synthetic */ String $storyId;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ String $traceId;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$paymentEventReport$1(c cVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, Integer num2, String str12, Integer num3, String str13, String str14, String str15, String str16, String str17, Integer num4, String str18, String str19, Integer num5, String str20, JsonObject jsonObject, List<PayPromotionItem> list, int i2, Map<String, ? extends Object> map, Integer num6, String str21, HashMap<String, Object> map2, Continuation<? super ReportManage$paymentEventReport$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$secondEvent = str;
        this.$scene = str2;
        this.$page = str3;
        this.$payLocation = str4;
        this.$appOrderId = str5;
        this.$payOrderId = str6;
        this.$gid = str7;
        this.$sku = str8;
        this.$amount = num;
        this.$traceId = str9;
        this.$storyId = str10;
        this.$chapId = str11;
        this.$chapOrderId = num2;
        this.$tBookId = str12;
        this.$payChannel = num3;
        this.$playTraceId = str13;
        this.$clipId = str14;
        this.$clickClipId = str15;
        this.$reportInfo = str16;
        this.$discountId = str17;
        this.$screenOrientation = num4;
        this.$errCode = str18;
        this.$errInfo = str19;
        this.$payMode = num5;
        this.$payChannelSubClass = str20;
        this.$discountInfo = jsonObject;
        this.$discountChannelInfo = list;
        this.$choosePanelUiType = i2;
        this.$channelChooseJumpInfo = map;
        this.$checkOrderStatus = num6;
        this.$severPaymentInfo = str21;
        this.$additionalInfo = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$paymentEventReport$1(this.this$0, this.$secondEvent, this.$scene, this.$page, this.$payLocation, this.$appOrderId, this.$payOrderId, this.$gid, this.$sku, this.$amount, this.$traceId, this.$storyId, this.$chapId, this.$chapOrderId, this.$tBookId, this.$payChannel, this.$playTraceId, this.$clipId, this.$clickClipId, this.$reportInfo, this.$discountId, this.$screenOrientation, this.$errCode, this.$errInfo, this.$payMode, this.$payChannelSubClass, this.$discountInfo, this.$discountChannelInfo, this.$choosePanelUiType, this.$channelChooseJumpInfo, this.$checkOrderStatus, this.$severPaymentInfo, this.$additionalInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$paymentEventReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Set setQ = oz.Q(new String[]{"pay_start", "pay_cancel", "pay_complete", "pay_end", "optional_pay_click", "pay_pending", "optional_pay_start", "pay_failed", "pay_close", "3rd_pay_alternatives_click"});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$scene;
        String str2 = this.$page;
        String str3 = this.$payLocation;
        String str4 = this.$appOrderId;
        String str5 = this.$payOrderId;
        String str6 = this.$gid;
        String str7 = this.$sku;
        Integer num = this.$amount;
        String str8 = this.$traceId;
        String str9 = this.$storyId;
        String str10 = this.$chapId;
        Integer num2 = this.$chapOrderId;
        String str11 = this.$tBookId;
        Integer num3 = this.$payChannel;
        String str12 = this.$playTraceId;
        String str13 = this.$clipId;
        String str14 = this.$clickClipId;
        String str15 = this.$reportInfo;
        String str16 = this.$discountId;
        Integer num4 = this.$screenOrientation;
        String str17 = this.$errCode;
        String str18 = this.$errInfo;
        Integer num5 = this.$payMode;
        String str19 = this.$payChannelSubClass;
        JsonObject jsonObject = this.$discountInfo;
        List<PayPromotionItem> list = this.$discountChannelInfo;
        String str20 = this.$secondEvent;
        int i2 = this.$choosePanelUiType;
        Map<String, Object> map = this.$channelChooseJumpInfo;
        Integer num6 = this.$checkOrderStatus;
        String str21 = this.$severPaymentInfo;
        HashMap<String, Object> map2 = this.$additionalInfo;
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_order_src", str3);
        linkedHashMap.put("_app_orderid", str4);
        linkedHashMap.put("_channel_orderid", str5);
        linkedHashMap.put("_app_sku", str6);
        linkedHashMap.put("_channel_sku", str7);
        linkedHashMap.put("_order_amount", num);
        linkedHashMap.put("_order_currency_type", AppConstants.CURRENCY_TYPE);
        linkedHashMap.put("_trace_id", str8);
        linkedHashMap.put("_story_id", str9);
        linkedHashMap.put("_chap_id", str10);
        linkedHashMap.put("_chap_order_id", num2);
        linkedHashMap.put("t_book_id", str11);
        linkedHashMap.put("pay_channel", num3);
        linkedHashMap.put("play_trace_id", str12);
        linkedHashMap.put("clip_id", str13);
        linkedHashMap.put("click_clip_id", str14);
        Object objA = rd8.a(str15);
        if (objA == null) {
            objA = str15;
        }
        linkedHashMap.put("report_info", objA);
        linkedHashMap.put("discount_config_id", str16);
        linkedHashMap.put("screen_play_type", num4);
        linkedHashMap.put("_err_code", str17);
        linkedHashMap.put("_err_info", str18);
        linkedHashMap.put("pay_mode", num5);
        linkedHashMap.put("pay_channel_sub_class", str19);
        linkedHashMap.put("discount_info", jsonObject);
        linkedHashMap.put("channel_discount_info", list);
        if (Intrinsics.b(str20, "pay_start")) {
            linkedHashMap.put("choose_panel_ui_type", Boxing.boxInt(i2));
            linkedHashMap.put("channel_choose_jump_info", map);
        }
        if (Intrinsics.b(str20, "pay_complete")) {
            linkedHashMap.put("check_order_status", num6);
            linkedHashMap.put("sever_payment_info", str21);
        }
        if (Intrinsics.b(str20, "pay_start") || (setQ.contains(str20) && CollectionsKt.H(oz.Q(new String[]{"lucky_draw_popup", "vip_discount", "vip_retain"}), str3))) {
            linkedHashMap.put("additional_info", map2);
        }
        this.this$0.v0("m_pay_event", this.$secondEvent, linkedHashMap);
        return Unit.a;
    }
}
