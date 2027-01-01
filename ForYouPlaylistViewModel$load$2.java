package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouPlaylistViewModel$load$2", f = "ForYouPlaylistViewModel.kt", i = {1, 1, 1}, l = {61, 170}, m = "invokeSuspend", n = {"response", "data", "$i$f$runOnMain"}, nl = {67, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class ForYouPlaylistViewModel$load$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $nextPage;
    final /* synthetic */ boolean $refresh;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouPlaylistViewModel$load$2(e eVar, int i2, boolean z, Continuation<? super ForYouPlaylistViewModel$load$2> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$nextPage = i2;
        this.$refresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouPlaylistViewModel$load$2(this.this$0, this.$nextPage, this.$refresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouPlaylistViewModel$load$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        if (defpackage.ki1.S(r14, r5, r13) == r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.io.IOException {
        /*
            r14 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L27
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r0 = r14.L$1
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r0 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r0
            java.lang.Object r14 = r14.L$0
            com.newleaf.app.android.victor.base.BaseResp r14 = (com.newleaf.app.android.victor.base.BaseResp) r14
            kotlin.b.b(r15)
            goto L9d
        L1c:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r14)
            return r4
        L22:
            kotlin.b.b(r15)
            r13 = r14
            goto L66
        L27:
            kotlin.b.b(r15)
            com.newleaf.app.android.victor.hall.foryou.viewmodel.e r15 = r14.this$0
            java.lang.String r15 = r15.j
            boolean r15 = kotlin.text.StringsKt.V(r15)
            if (r15 != 0) goto La6
            n3b r5 = defpackage.qp.c()
            r5.getClass()
            com.newleaf.app.android.victor.hall.foryou.viewmodel.e r15 = r14.this$0
            java.lang.String r6 = r15.j
            int r7 = r15.k
            int r8 = r14.$nextPage
            boolean r1 = r14.$refresh
            if (r1 == 0) goto L49
            r10 = r4
            goto L4c
        L49:
            java.lang.String r9 = r15.r
            r10 = r9
        L4c:
            if (r1 == 0) goto L50
            r11 = r4
            goto L53
        L50:
            java.lang.String r9 = r15.s
            r11 = r9
        L53:
            if (r1 == 0) goto L57
            r12 = r4
            goto L5a
        L57:
            java.lang.String r15 = r15.t
            r12 = r15
        L5a:
            r14.label = r3
            r9 = 24
            r13 = r14
            java.lang.Object r15 = r5.E(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L66
            goto L9c
        L66:
            com.newleaf.app.android.victor.base.BaseResp r15 = (com.newleaf.app.android.victor.base.BaseResp) r15
            T r14 = r15.data
            r9 = r14
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r9 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r9
            boolean r14 = r15.isResponceOk()
            if (r14 == 0) goto La0
            if (r9 == 0) goto La0
            boolean r7 = r13.$refresh
            com.newleaf.app.android.victor.hall.foryou.viewmodel.e r8 = r13.this$0
            int r10 = r13.$nextPage
            pa2 r14 = defpackage.ow2.a
            yg4 r14 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
            r13.L$0 = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r13.L$1 = r15
            r15 = 0
            r13.I$0 = r15
            r13.label = r2
            java.lang.Object r14 = defpackage.ki1.S(r14, r5, r13)
            if (r14 != r0) goto L9d
        L9c:
            return r0
        L9d:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        La0:
            java.lang.String r14 = r15.msg
            defpackage.ho3.h(r14)
            return r4
        La6:
            java.lang.String r14 = "Missing ForYou playlist cfg_id"
            defpackage.ho3.h(r14)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouPlaylistViewModel$load$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
