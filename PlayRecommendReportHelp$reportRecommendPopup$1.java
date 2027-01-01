package com.newleaf.app.android.victor.player.report;

import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.rd8;
import defpackage.ws1;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.report.PlayRecommendReportHelp$reportRecommendPopup$1", f = "PlayRecommendReportHelp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayRecommendReportHelp$reportRecommendPopup$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ int $cornermarkType;
    final /* synthetic */ Integer $isManual;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $rankLevel;
    final /* synthetic */ int $recRank;
    final /* synthetic */ int $recScene;
    final /* synthetic */ String $recallLevel;
    final /* synthetic */ String $referrerChapId;
    final /* synthetic */ int $referrerChapOrderId;
    final /* synthetic */ String $referrerStoryId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $storyId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayRecommendReportHelp$reportRecommendPopup$1(String str, String str2, String str3, String str4, String str5, int i2, int i3, int i4, String str6, String str7, int i5, String str8, String str9, Integer num, Continuation<? super PlayRecommendReportHelp$reportRecommendPopup$1> continuation) {
        super(2, continuation);
        this.$pageName = str;
        this.$action = str2;
        this.$storyId = str3;
        this.$referrerStoryId = str4;
        this.$referrerChapId = str5;
        this.$referrerChapOrderId = i2;
        this.$recScene = i3;
        this.$recRank = i4;
        this.$playTraceId = str6;
        this.$reportInfo = str7;
        this.$cornermarkType = i5;
        this.$recallLevel = str8;
        this.$rankLevel = str9;
        this.$isManual = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayRecommendReportHelp$reportRecommendPopup$1(this.$pageName, this.$action, this.$storyId, this.$referrerStoryId, this.$referrerChapId, this.$referrerChapOrderId, this.$recScene, this.$recRank, this.$playTraceId, this.$reportInfo, this.$cornermarkType, this.$recallLevel, this.$rankLevel, this.$isManual, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayRecommendReportHelp$reportRecommendPopup$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$pageName;
        String str2 = this.$action;
        String str3 = this.$storyId;
        String str4 = this.$referrerStoryId;
        String str5 = this.$referrerChapId;
        int i2 = this.$referrerChapOrderId;
        int i3 = this.$recScene;
        int i4 = this.$recRank;
        String str6 = this.$playTraceId;
        String str7 = this.$reportInfo;
        int i5 = this.$cornermarkType;
        String str8 = this.$recallLevel;
        String str9 = this.$rankLevel;
        Integer num = this.$isManual;
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", str);
        linkedHashMap.put("_action", str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("referrer_story_id", str4);
        linkedHashMap.put("referre_chap_id", str5);
        linkedHashMap.put("referre_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("rec_scene", Boxing.boxInt(i3));
        linkedHashMap.put("rec_rank", Boxing.boxInt(i4 + 1));
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("play_trace_id", str6);
        LinkedHashMap linkedHashMapA = rd8.a(str7);
        Object obj2 = str7;
        if (linkedHashMapA != null) {
            obj2 = linkedHashMapA;
        } else if (str7 == null) {
            obj2 = "";
        }
        linkedHashMap.put("report_info", obj2);
        linkedHashMap.put("cornermark_type", Boxing.boxInt(i5));
        if (str8 != null) {
            linkedHashMap.put("recall_level", str8);
        }
        if (str9 != null) {
            linkedHashMap.put("rank_level", str9);
        }
        if (num != null) {
            linkedHashMap.put("is_manual", num);
        }
        lt8.a.I("m_custom_event", "story_rec_popup_click", linkedHashMap);
        return Unit.a;
    }
}
