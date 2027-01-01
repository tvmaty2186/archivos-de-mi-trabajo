package com.newleaf.app.android.victor.report.kissreport;

import defpackage.j2b;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportChangePoints$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportChangePoints$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $changeReason;
    final /* synthetic */ Integer $curAmount;
    final /* synthetic */ String $pageName;
    final /* synthetic */ Integer $payAmount;
    final /* synthetic */ String $playScene;
    final /* synthetic */ String $vcId;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportChangePoints$1(c cVar, String str, String str2, String str3, Integer num, Integer num2, String str4, Continuation<? super ReportManage$reportChangePoints$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$playScene = str;
        this.$pageName = str2;
        this.$vcId = str3;
        this.$payAmount = num;
        this.$curAmount = num2;
        this.$changeReason = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportChangePoints$1(this.this$0, this.$playScene, this.$pageName, this.$vcId, this.$payAmount, this.$curAmount, this.$changeReason, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportChangePoints$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        String str3 = this.$vcId;
        Integer num = this.$payAmount;
        Integer num2 = this.$curAmount;
        String str4 = this.$changeReason;
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_vc_id", str3);
        linkedHashMap.put("_change_amount", num);
        linkedHashMap.put("_latter_amount", num2);
        linkedHashMap.put("_change_reason", str4);
        this.this$0.I("m_custom_event", "m_points_currency_change", linkedHashMap);
        return Unit.a;
    }
}
