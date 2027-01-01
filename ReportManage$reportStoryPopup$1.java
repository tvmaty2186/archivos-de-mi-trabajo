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
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportStoryPopup$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportStoryPopup$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ String $bookId;
    final /* synthetic */ Integer $isManual;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $rankLevel;
    final /* synthetic */ int $recRank;
    final /* synthetic */ int $recScene;
    final /* synthetic */ String $recallLevel;
    final /* synthetic */ int $referreChapterOrder;
    final /* synthetic */ String $referrerBookId;
    final /* synthetic */ String $referrerChapterId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $tagId;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportStoryPopup$1(c cVar, String str, String str2, String str3, String str4, int i2, int i3, int i4, String str5, String str6, String str7, String str8, Integer num, String str9, Continuation<? super ReportManage$reportStoryPopup$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$action = str;
        this.$bookId = str2;
        this.$referrerBookId = str3;
        this.$referrerChapterId = str4;
        this.$referreChapterOrder = i2;
        this.$recScene = i3;
        this.$recRank = i4;
        this.$playTraceId = str5;
        this.$reportInfo = str6;
        this.$recallLevel = str7;
        this.$rankLevel = str8;
        this.$isManual = num;
        this.$tagId = str9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportStoryPopup$1(this.this$0, this.$action, this.$bookId, this.$referrerBookId, this.$referrerChapterId, this.$referreChapterOrder, this.$recScene, this.$recRank, this.$playTraceId, this.$reportInfo, this.$recallLevel, this.$rankLevel, this.$isManual, this.$tagId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportStoryPopup$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        String str = this.$action;
        String str2 = this.$bookId;
        String str3 = this.$referrerBookId;
        String str4 = this.$referrerChapterId;
        int i2 = this.$referreChapterOrder;
        int i3 = this.$recScene;
        int i4 = this.$recRank;
        String str5 = this.$playTraceId;
        String str6 = this.$reportInfo;
        String str7 = this.$recallLevel;
        String str8 = this.$rankLevel;
        Integer num = this.$isManual;
        String str9 = this.$tagId;
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_story_id", str2);
        linkedHashMap.put("referrer_story_id", str3);
        linkedHashMap.put("referre_chap_id", str4);
        linkedHashMap.put("referre_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("rec_scene", Boxing.boxInt(i3));
        linkedHashMap.put("rec_rank", Boxing.boxInt(i4));
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("play_trace_id", str5);
        LinkedHashMap linkedHashMapA = rd8.a(str6);
        Object obj2 = str6;
        if (linkedHashMapA != null) {
            obj2 = linkedHashMapA;
        } else if (str6 == null) {
            obj2 = "";
        }
        linkedHashMap.put("report_info", obj2);
        if (str7 != null) {
            linkedHashMap.put("recall_level", str7);
        }
        if (str8 != null) {
            linkedHashMap.put("rank_level", str8);
        }
        if (num != null) {
            linkedHashMap.put("is_manual", num);
        }
        if (str9 != null) {
            linkedHashMap.put("tag_id", str9);
        }
        this.this$0.I("m_custom_event", "story_rec_popup_click", linkedHashMap);
        return Unit.a;
    }
}
