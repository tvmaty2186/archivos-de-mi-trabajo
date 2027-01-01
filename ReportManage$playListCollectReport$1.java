package com.newleaf.app.android.victor.report.kissreport;

import defpackage.j2b;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$playListCollectReport$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$playListCollectReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $hallId;
    final /* synthetic */ boolean $isCollect;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $playListId;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ String $sonTabId;
    final /* synthetic */ String $subPageId;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$playListCollectReport$1(c cVar, boolean z, String str, String str2, String str3, int i2, String str4, String str5, Continuation<? super ReportManage$playListCollectReport$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$isCollect = z;
        this.$sceneName = str;
        this.$pageName = str2;
        this.$playListId = str3;
        this.$hallId = i2;
        this.$subPageId = str4;
        this.$sonTabId = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$playListCollectReport$1(this.this$0, this.$isCollect, this.$sceneName, this.$pageName, this.$playListId, this.$hallId, this.$subPageId, this.$sonTabId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$playListCollectReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        boolean z = this.$isCollect;
        String str = this.$sceneName;
        String str2 = this.$pageName;
        String str3 = this.$playListId;
        int i2 = this.$hallId;
        String str4 = this.$subPageId;
        String str5 = this.$sonTabId;
        linkedHashMap.put("_action", z ? "collect" : "cancel_collect");
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("watch_list_id", str3);
        linkedHashMap.put("hall_id", Boxing.boxInt(i2));
        linkedHashMap.put("sub_page_id", str4);
        linkedHashMap.put("son_tab_id", str5);
        this.this$0.I("m_custom_event", "watch_list_collect", linkedHashMap);
        return Unit.a;
    }
}
