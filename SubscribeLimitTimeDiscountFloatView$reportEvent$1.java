package com.newleaf.app.android.victor.view.floatview;

import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qc4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView$reportEvent$1", f = "SubscribeLimitTimeDiscountFloatView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SubscribeLimitTimeDiscountFloatView$reportEvent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $chapOrder;
    final /* synthetic */ String $chapterId;
    int label;
    final /* synthetic */ SubscribeLimitTimeDiscountFloatView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeLimitTimeDiscountFloatView$reportEvent$1(SubscribeLimitTimeDiscountFloatView subscribeLimitTimeDiscountFloatView, String str, String str2, String str3, int i2, Continuation<? super SubscribeLimitTimeDiscountFloatView$reportEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = subscribeLimitTimeDiscountFloatView;
        this.$action = str;
        this.$bookId = str2;
        this.$chapterId = str3;
        this.$chapOrder = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribeLimitTimeDiscountFloatView$reportEvent$1(this.this$0, this.$action, this.$bookId, this.$chapterId, this.$chapOrder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeLimitTimeDiscountFloatView$reportEvent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.this$0.B;
        String json = vipLimitTimeDiscountInfo != null ? qc4.a.toJson(vipLimitTimeDiscountInfo) : "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$action;
        String str2 = this.$bookId;
        String str3 = this.$chapterId;
        int i2 = this.$chapOrder;
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "discover");
        linkedHashMap.put("_action", str);
        linkedHashMap.put("activity_info", json);
        linkedHashMap.put("_story_id", str2);
        linkedHashMap.put("_chap_id", str3);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(i2));
        lt8.a.I("m_custom_event", "activity_suspended_window_click", linkedHashMap);
        return Unit.a;
    }
}
