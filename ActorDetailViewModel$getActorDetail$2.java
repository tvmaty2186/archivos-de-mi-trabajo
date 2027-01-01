package com.newleaf.app.android.victor.actor;

import defpackage.mr6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.actor.ActorDetailViewModel$getActorDetail$2", f = "ActorDetailViewModel.kt", i = {1, 1}, l = {87, 105}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {90, 108}, s = {"L$0", "I$0"}, v = 2)
final class ActorDetailViewModel$getActorDetail$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $channelTab;
    final /* synthetic */ mr6 $statueLiveData;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorDetailViewModel$getActorDetail$2(d dVar, String str, mr6 mr6Var, Continuation<? super ActorDetailViewModel$getActorDetail$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$channelTab = str;
        this.$statueLiveData = mr6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActorDetailViewModel$getActorDetail$2(this.this$0, this.$channelTab, this.$statueLiveData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActorDetailViewModel$getActorDetail$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        if (defpackage.ki1.S(r12, r5, r11) == r0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r11 = r11.L$0
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            kotlin.b.b(r12)
            goto L7a
        L17:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L1d:
            kotlin.b.b(r12)
            goto L41
        L21:
            kotlin.b.b(r12)
            java.lang.Class<n3b> r12 = defpackage.n3b.class
            java.lang.Object r12 = defpackage.ji1.n(r12)
            n3b r12 = (defpackage.n3b) r12
            com.newleaf.app.android.victor.actor.d r1 = r11.this$0
            java.lang.String r1 = r1.k
            java.lang.String r5 = r11.$channelTab
            java.lang.String r6 = "Hot"
            boolean r5 = kotlin.jvm.internal.Intrinsics.b(r5, r6)
            r11.label = r4
            java.lang.Object r12 = r12.G1(r1, r5, r11)
            if (r12 != r0) goto L41
            goto L79
        L41:
            r9 = r12
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            if (r9 == 0) goto L7d
            boolean r12 = r9.isResponceOk()
            if (r12 != r4) goto L7d
            T r12 = r9.data
            com.newleaf.app.android.victor.actor.bean.ActorDetailEntity r12 = (com.newleaf.app.android.victor.actor.bean.ActorDetailEntity) r12
            if (r12 == 0) goto L56
            com.newleaf.app.android.victor.actor.bean.ActorInfoEntity r2 = r12.getActorInfo()
        L56:
            if (r2 == 0) goto L7d
            mr6 r7 = r11.$statueLiveData
            com.newleaf.app.android.victor.actor.d r8 = r11.this$0
            java.lang.String r10 = r11.$channelTab
            pa2 r12 = defpackage.ow2.a
            yg4 r12 = defpackage.b46.a
            com.newleaf.app.android.victor.actor.ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.actor.ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r11.L$0 = r1
            r1 = 0
            r11.I$0 = r1
            r11.label = r3
            java.lang.Object r11 = defpackage.ki1.S(r12, r5, r11)
            if (r11 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L7d:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            if (r9 == 0) goto L85
            java.lang.String r12 = r9.msg
            if (r12 != 0) goto L87
        L85:
            java.lang.String r12 = ""
        L87:
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.actor.ActorDetailViewModel$getActorDetail$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
