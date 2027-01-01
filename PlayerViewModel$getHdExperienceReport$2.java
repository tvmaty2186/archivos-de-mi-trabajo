package com.newleaf.app.android.victor.player.view;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getHdExperienceReport$2", f = "PlayerViewModel.kt", i = {1, 1}, l = {3574, 3944}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {3575, 3947}, s = {"L$0", "I$0"}, v = 2)
final class PlayerViewModel$getHdExperienceReport$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ Function2<Integer, Integer, Unit> $successAction;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerViewModel$getHdExperienceReport$2(h hVar, Function2<? super Integer, ? super Integer, Unit> function2, Function1<? super Throwable, Unit> function1, Continuation<? super PlayerViewModel$getHdExperienceReport$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$successAction = function2;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getHdExperienceReport$2(this.this$0, this.$successAction, this.$errorAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getHdExperienceReport$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L6f
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L4e
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            com.newleaf.app.android.victor.player.view.h r1 = r7.this$0
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r1 = r1.F
            java.lang.String r5 = ""
            if (r1 == 0) goto L36
            java.lang.String r1 = r1.getBook_id()
            if (r1 != 0) goto L37
        L36:
            r1 = r5
        L37:
            com.newleaf.app.android.victor.player.view.h r6 = r7.this$0
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r6 = r6.F
            if (r6 == 0) goto L45
            java.lang.String r6 = r6.getChapter_id()
            if (r6 != 0) goto L44
            goto L45
        L44:
            r5 = r6
        L45:
            r7.label = r4
            java.lang.Object r8 = r8.J(r1, r5, r7)
            if (r8 != r0) goto L4e
            goto L6e
        L4e:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, kotlin.Unit> r1 = r7.$successAction
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r4 = r7.$errorAction
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r8, r1, r4)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L6f
        L6e:
            return r0
        L6f:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$getHdExperienceReport$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
