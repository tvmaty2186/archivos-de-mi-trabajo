package com.newleaf.app.android.victor.deeplink;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import defpackage.j2b;
import defpackage.l8c;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$googleUacLinkReport$1", f = "GoogleDeepLinkHandler.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, nl = {40}, s = {}, v = 2)
final class GoogleDeepLinkHandler$googleUacLinkReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ String $linkInfo;
    final /* synthetic */ Integer $unExcutedReson;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeepLinkHandler$googleUacLinkReport$1(String str, d dVar, String str2, Integer num, Continuation<? super GoogleDeepLinkHandler$googleUacLinkReport$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.this$0 = dVar;
        this.$linkInfo = str2;
        this.$unExcutedReson = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleDeepLinkHandler$googleUacLinkReport$1(this.$action, this.this$0, this.$linkInfo, this.$unExcutedReson, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleDeepLinkHandler$googleUacLinkReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.label = 1;
            if (l8c.e(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$action;
        d dVar = this.this$0;
        String linkInfo = this.$linkInfo;
        Integer num = this.$unExcutedReson;
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_dlink_channel", "gp");
        linkedHashMap.put("_dlink_type", "normal");
        linkedHashMap.put("_content_type", "video");
        AppLinkDetail appLinkDetail = dVar.b;
        linkedHashMap.put("_story_id", appLinkDetail != null ? appLinkDetail.getBookId() : null);
        AppLinkDetail appLinkDetail2 = dVar.b;
        linkedHashMap.put("_chap_id", appLinkDetail2 != null ? appLinkDetail2.getChapterId() : null);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(0));
        if (TextUtils.isEmpty(linkInfo)) {
            AppLinkDetail appLinkDetail3 = dVar.b;
            linkInfo = appLinkDetail3 != null ? appLinkDetail3.getLinkInfo() : null;
        }
        linkedHashMap.put("dlink_info", linkInfo);
        linkedHashMap.put("event_duration", Boxing.boxInt(-1));
        linkedHashMap.put("unexecuted_reason", num);
        linkedHashMap.put("isFirstLaunch", Boxing.boxBoolean(b.I.z));
        lt8.a.v0("m_dlink_event", "", linkedHashMap);
        if (TextUtils.equals(this.$action, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
            this.this$0.b = null;
        }
        return Unit.a;
    }
}
