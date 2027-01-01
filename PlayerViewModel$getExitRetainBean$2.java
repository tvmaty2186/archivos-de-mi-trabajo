package com.newleaf.app.android.victor.player.view;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2", f = "PlayerViewModel.kt", i = {1, 2}, l = {2834, 2841, 2846}, m = "invokeSuspend", n = {"recommendResp", "recommendResp"}, nl = {2838, 2845, 2850}, s = {"L$0", "L$0"}, v = 2)
final class PlayerViewModel$getExitRetainBean$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ String $exitRetain;
    final /* synthetic */ Function0<Unit> $successAction;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $successAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$successAction = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$successAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Function0<Unit> function0 = this.$successAction;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$2", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Throwable, Unit> $errorAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$errorAction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$errorAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Function1<Throwable, Unit> function1 = this.$errorAction;
            if (function1 != null) {
                function1.invoke(null);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerViewModel$getExitRetainBean$2(h hVar, String str, String str2, String str3, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super PlayerViewModel$getExitRetainBean$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$exitRetain = str3;
        this.$successAction = function0;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getExitRetainBean$2(this.this$0, this.$bookId, this.$chapterId, this.$exitRetain, this.$successAction, this.$errorAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getExitRetainBean$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0087, code lost:
    
        if (defpackage.ki1.S(r1, r2, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a8, code lost:
    
        if (defpackage.ki1.S(r1, r3, r8) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r5
        L19:
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto Lab
        L22:
            kotlin.b.b(r9)
            goto L3f
        L26:
            kotlin.b.b(r9)
            com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$recommendResp$1 r9 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$recommendResp$1
            java.lang.String r1 = r8.$bookId
            java.lang.String r6 = r8.$chapterId
            java.lang.String r7 = r8.$exitRetain
            r9.<init>(r1, r6, r7, r5)
            r8.label = r4
            r6 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r9 = kotlinx.coroutines.c.k(r6, r9, r8)
            if (r9 != r0) goto L3f
            goto Laa
        L3f:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            java.lang.String r1 = "PlayDate"
            if (r9 == 0) goto L8a
            boolean r4 = r9.isResponceOk()
            if (r4 == 0) goto L8a
            com.newleaf.app.android.victor.player.view.h r2 = r8.this$0
            T r4 = r9.data
            com.newleaf.app.android.victor.player.bean.PlayRetainBean r4 = (com.newleaf.app.android.victor.player.bean.PlayRetainBean) r4
            r2.W1 = r4
            if (r4 == 0) goto L5e
            int r2 = r4.getType()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            goto L5f
        L5e:
            r2 = r5
        L5f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "[AdPay] exitRetain type="
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            defpackage.rv.C(r1, r2)
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$1 r2 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$1
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r8.$successAction
            r2.<init>(r4, r5)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.label = r3
            java.lang.Object r8 = defpackage.ki1.S(r1, r2, r8)
            if (r8 != r0) goto Lab
            goto Laa
        L8a:
            java.lang.String r3 = r8.$bookId
            java.lang.String r4 = "[AdPay] exitRetain fail bookId="
            defpackage.jl5.t(r4, r3, r1)
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$2 r3 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$2
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r4 = r8.$errorAction
            r3.<init>(r4, r5)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.label = r2
            java.lang.Object r8 = defpackage.ki1.S(r1, r3, r8)
            if (r8 != r0) goto Lab
        Laa:
            return r0
        Lab:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
