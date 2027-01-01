package com.newleaf.app.android.victor.actor;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.actor.ActorDetailReportHelp$reportFollow$1", f = "ActorDetailReportHelp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ActorDetailReportHelp$reportFollow$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $actorId;
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isFollow;
    final /* synthetic */ String $location;
    final /* synthetic */ String $pageName;
    final /* synthetic */ int $position;
    final /* synthetic */ String $scene;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ int $videoType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorDetailReportHelp$reportFollow$1(boolean z, String str, String str2, String str3, String str4, String str5, int i2, String str6, int i3, String str7, Continuation<? super ActorDetailReportHelp$reportFollow$1> continuation) {
        super(2, continuation);
        this.$isFollow = z;
        this.$scene = str;
        this.$pageName = str2;
        this.$actorId = str3;
        this.$bookId = str4;
        this.$chapterId = str5;
        this.$position = i2;
        this.$tBookId = str6;
        this.$videoType = i3;
        this.$location = str7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActorDetailReportHelp$reportFollow$1(this.$isFollow, this.$scene, this.$pageName, this.$actorId, this.$bookId, this.$chapterId, this.$position, this.$tBookId, this.$videoType, this.$location, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActorDetailReportHelp$reportFollow$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        boolean z = this.$isFollow;
        String str = this.$scene;
        String str2 = this.$pageName;
        String str3 = this.$actorId;
        String str4 = this.$bookId;
        String str5 = this.$chapterId;
        int i2 = this.$position;
        String str6 = this.$tBookId;
        int i3 = this.$videoType;
        String str7 = this.$location;
        linkedHashMap.put("_action", z ? "follow" : "unFollow");
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("actor_id", str3);
        linkedHashMap.put("_story_id", str4);
        linkedHashMap.put("_chap_id", str5);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("t_book_id", str6);
        linkedHashMap.put("video_type", Boxing.boxInt(i3));
        linkedHashMap.put(RequestParameters.POSITION, str7);
        lt8.a.I("m_custom_event", "actor_follow", linkedHashMap);
        return Unit.a;
    }
}
