package com.newleaf.app.android.victor.common;

import android.app.Activity;
import com.newleaf.app.android.victor.bean.NoticeDetail;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.DialogManagerImp$showDefaultDialog$1", f = "DialogManager.kt", i = {1, 1}, l = {391, 632}, m = "invokeSuspend", n = {"file", "$i$f$runOnMain"}, nl = {392, 635}, s = {"L$0", "I$0"}, v = 2)
final class DialogManagerImp$showDefaultDialog$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ NoticeDetail $detail;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogManagerImp$showDefaultDialog$1(NoticeDetail noticeDetail, Activity activity, Continuation<? super DialogManagerImp$showDefaultDialog$1> continuation) {
        super(2, continuation);
        this.$detail = noticeDetail;
        this.$context = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DialogManagerImp$showDefaultDialog$1(this.$detail, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DialogManagerImp$showDefaultDialog$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L20;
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
            java.lang.String r7 = (java.lang.String) r7
            kotlin.b.b(r8)
            goto L79
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L52
        L21:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.bean.NoticeDetail r8 = r7.$detail
            r7.label = r4
            mu8 r1 = new mu8
            r1.<init>()
            java.lang.String r4 = r8.getGif()
            kotlin.Lazy r5 = defpackage.qy9.a
            if (r4 != 0) goto L37
            java.lang.String r4 = ""
        L37:
            r1.h(r4)
            r1.d()
            ou8 r1 = r1.b()
            jd7 r4 = defpackage.ow8.a
            op0 r4 = new op0
            r5 = 15
            r4.<init>(r8, r5)
            r8 = 6
            java.lang.Object r8 = defpackage.ow8.b(r1, r2, r4, r8)
            if (r8 != r0) goto L52
            goto L78
        L52:
            java.lang.String r8 = (java.lang.String) r8
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 != 0) goto L79
            android.app.Activity r1 = r7.$context
            com.newleaf.app.android.victor.bean.NoticeDetail r4 = r7.$detail
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.common.DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.common.DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r1, r4)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L79
        L78:
            return r0
        L79:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.DialogManagerImp$showDefaultDialog$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
