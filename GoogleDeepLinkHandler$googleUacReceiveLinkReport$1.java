package com.newleaf.app.android.victor.deeplink;

import android.os.SystemClock;
import android.text.TextUtils;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$googleUacReceiveLinkReport$1", f = "GoogleDeepLinkHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GoogleDeepLinkHandler$googleUacReceiveLinkReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $linkInfo;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeepLinkHandler$googleUacReceiveLinkReport$1(d dVar, String str, Continuation<? super GoogleDeepLinkHandler$googleUacReceiveLinkReport$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$linkInfo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleDeepLinkHandler$googleUacReceiveLinkReport$1(this.this$0, this.$linkInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleDeepLinkHandler$googleUacReceiveLinkReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        String linkInfo = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d dVar = this.this$0;
        String str = this.$linkInfo;
        linkedHashMap.put("_action", "recive_data");
        linkedHashMap.put("_dlink_channel", "gp");
        linkedHashMap.put("_dlink_type", "normal");
        linkedHashMap.put("_content_type", "video");
        AppLinkDetail appLinkDetail = dVar.b;
        linkedHashMap.put("_story_id", appLinkDetail != null ? appLinkDetail.getBookId() : null);
        AppLinkDetail appLinkDetail2 = dVar.b;
        linkedHashMap.put("_chap_id", appLinkDetail2 != null ? appLinkDetail2.getChapterId() : null);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(0));
        if (TextUtils.isEmpty(str)) {
            AppLinkDetail appLinkDetail3 = dVar.b;
            if (appLinkDetail3 != null) {
                linkInfo = appLinkDetail3.getLinkInfo();
            }
        } else {
            linkInfo = str;
        }
        linkedHashMap.put("dlink_info", linkInfo);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b bVar = b.I;
        linkedHashMap.put("event_duration", Boxing.boxLong(jElapsedRealtime - bVar.B));
        linkedHashMap.put("isFirstLaunch", Boxing.boxBoolean(bVar.z));
        lt8.a.v0("m_dlink_event", "", linkedHashMap);
        return Unit.a;
    }
}
