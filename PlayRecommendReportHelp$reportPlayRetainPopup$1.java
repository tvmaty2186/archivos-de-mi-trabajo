package com.newleaf.app.android.victor.player.report;

import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.report.PlayRecommendReportHelp$reportPlayRetainPopup$1", f = "PlayRecommendReportHelp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayRecommendReportHelp$reportPlayRetainPopup$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ int $amount;
    final /* synthetic */ int $panelType;
    final /* synthetic */ String $referrerChapId;
    final /* synthetic */ int $referrerChapOrderId;
    final /* synthetic */ String $referrerStoryId;
    final /* synthetic */ String $storyId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayRecommendReportHelp$reportPlayRetainPopup$1(String str, String str2, String str3, String str4, int i2, int i3, int i4, Continuation<? super PlayRecommendReportHelp$reportPlayRetainPopup$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.$storyId = str2;
        this.$referrerStoryId = str3;
        this.$referrerChapId = str4;
        this.$referrerChapOrderId = i2;
        this.$panelType = i3;
        this.$amount = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayRecommendReportHelp$reportPlayRetainPopup$1(this.$action, this.$storyId, this.$referrerStoryId, this.$referrerChapId, this.$referrerChapOrderId, this.$panelType, this.$amount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayRecommendReportHelp$reportPlayRetainPopup$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        String str = this.$action;
        String str2 = this.$storyId;
        String str3 = this.$referrerStoryId;
        String str4 = this.$referrerChapId;
        int i2 = this.$referrerChapOrderId;
        int i3 = this.$panelType;
        int i4 = this.$amount;
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_story_id", str2);
        linkedHashMap.put("referrer_story_id", str3);
        linkedHashMap.put("referre_chap_id", str4);
        linkedHashMap.put("referre_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("panel_type", Boxing.boxInt(i3));
        linkedHashMap.put("_change_amount", Boxing.boxInt(i4));
        lt8.a.I("m_custom_event", "exit_reten_panel_click", linkedHashMap);
        return Unit.a;
    }
}
