package com.newleaf.app.android.victor.report.kissreport;

import defpackage.j2b;
import defpackage.m55;
import defpackage.rd8;
import defpackage.ws1;
import java.util.LinkedHashMap;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportForYouToPlayerEvent$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportForYouToPlayerEvent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $chapOrderId;
    final /* synthetic */ String $chatId;
    final /* synthetic */ String $clickedChapId;
    final /* synthetic */ Integer $clickedChapOrderId;
    final /* synthetic */ String $clickedStoryId;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $reportInfo;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportForYouToPlayerEvent$1(c cVar, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, Integer num, Continuation<? super ReportManage$reportForYouToPlayerEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$action = str;
        this.$bookId = str2;
        this.$chatId = str3;
        this.$chapOrderId = i2;
        this.$playTraceId = str4;
        this.$reportInfo = str5;
        this.$clickedStoryId = str6;
        this.$clickedChapId = str7;
        this.$clickedChapOrderId = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportForYouToPlayerEvent$1(this.this$0, this.$action, this.$bookId, this.$chatId, this.$chapOrderId, this.$playTraceId, this.$reportInfo, this.$clickedStoryId, this.$clickedChapId, this.$clickedChapOrderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportForYouToPlayerEvent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$action;
        String str2 = this.$bookId;
        String str3 = this.$chatId;
        int i2 = this.$chapOrderId;
        String str4 = this.$playTraceId;
        String str5 = this.$reportInfo;
        String str6 = this.$clickedStoryId;
        String str7 = this.$clickedChapId;
        Integer num = this.$clickedChapOrderId;
        if (str != null && str.length() != 0) {
            linkedHashMap.put("_action", str);
        }
        linkedHashMap.put("_scene_name", "main_play_scene");
        linkedHashMap.put("_page_name", "for_you");
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("_story_id", str2);
        }
        if (str3 != null && str3.length() != 0) {
            linkedHashMap.put("_chap_id", str3);
        }
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(i2));
        if (str4 != null && str4.length() != 0) {
            linkedHashMap.put("play_trace_id", str4);
        }
        if (str5 != null && str5.length() != 0) {
            LinkedHashMap linkedHashMapA = rd8.a(str5);
            if (linkedHashMapA != null) {
                obj2 = str5;
                obj2 = linkedHashMapA;
            }
            obj2 = str5;
            linkedHashMap.put("report_info", obj2);
        }
        if (str6 != null) {
            linkedHashMap.put("clicked_story_id", str6);
        }
        if (str7 != null) {
            linkedHashMap.put("clicked_chap_id", str7);
        }
        if (num != null) {
            linkedHashMap.put("clicked_chap_order_id", num);
        }
        this.this$0.I("m_custom_event", "foryou_to_player", linkedHashMap);
        return Unit.a;
    }
}
