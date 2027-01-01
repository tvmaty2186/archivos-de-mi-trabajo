package com.newleaf.app.android.victor.report.kissreport;

import defpackage.j2b;
import defpackage.m55;
import defpackage.rd8;
import defpackage.ws1;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportChangeCoins$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportChangeCoins$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $changeReason;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Integer $chapterPosition;
    final /* synthetic */ String $clickClipId;
    final /* synthetic */ String $clipId;
    final /* synthetic */ Integer $curAmount;
    final /* synthetic */ String $pageName;
    final /* synthetic */ Integer $payAmount;
    final /* synthetic */ String $playScene;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ String $taskId;
    final /* synthetic */ String $vcId;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportChangeCoins$1(c cVar, String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Continuation<? super ReportManage$reportChangeCoins$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$playScene = str;
        this.$pageName = str2;
        this.$bookId = str3;
        this.$chapterId = str4;
        this.$chapterPosition = num;
        this.$vcId = str5;
        this.$payAmount = num2;
        this.$curAmount = num3;
        this.$changeReason = str6;
        this.$tBookId = str7;
        this.$taskId = str8;
        this.$playTraceId = str9;
        this.$clipId = str10;
        this.$clickClipId = str11;
        this.$reportInfo = str12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportChangeCoins$1(this.this$0, this.$playScene, this.$pageName, this.$bookId, this.$chapterId, this.$chapterPosition, this.$vcId, this.$payAmount, this.$curAmount, this.$changeReason, this.$tBookId, this.$taskId, this.$playTraceId, this.$clipId, this.$clickClipId, this.$reportInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportChangeCoins$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$playScene;
        String str2 = this.$pageName;
        String str3 = this.$bookId;
        String str4 = this.$chapterId;
        Integer num = this.$chapterPosition;
        String str5 = this.$vcId;
        Integer num2 = this.$payAmount;
        Integer num3 = this.$curAmount;
        String str6 = this.$changeReason;
        String str7 = this.$tBookId;
        String str8 = this.$taskId;
        String str9 = this.$playTraceId;
        String str10 = this.$clipId;
        String str11 = this.$clickClipId;
        String str12 = this.$reportInfo;
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("_chap_id", str4);
        linkedHashMap.put("_chap_order_id", num);
        linkedHashMap.put("_vc_id", str5);
        linkedHashMap.put("_change_amount", num2);
        linkedHashMap.put("_latter_amount", num3);
        linkedHashMap.put("_change_reason", str6);
        linkedHashMap.put("t_book_id", str7);
        linkedHashMap.put("task_id", str8);
        linkedHashMap.put("play_trace_id", str9);
        linkedHashMap.put("clip_id", str10);
        linkedHashMap.put("click_clip_id", str11);
        LinkedHashMap linkedHashMapA = rd8.a(str12);
        linkedHashMap.put("report_info", linkedHashMapA != null ? linkedHashMapA : str12);
        c cVar = this.this$0;
        cVar.getClass();
        cVar.I("m_currency_change", "", linkedHashMap);
        return Unit.a;
    }
}
