package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1", f = "PlayerViewModel.kt", i = {1}, l = {3320, 3322}, m = "invokeSuspend", n = {"resp"}, nl = {3321, 3328}, s = {"L$0"}, v = 2)
final class PlayerViewModel$reportUserRead$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ boolean $clearOnSuccessOnly;
    final /* synthetic */ Set<String> $reportedChapterIds;
    final /* synthetic */ long $userId;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ Set<String> $reportedChapterIds;
        final /* synthetic */ long $userId;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, String str, long j, Set<String> set, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$bookId = str;
            this.$userId = j;
            this.$reportedChapterIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bookId, this.$userId, this.$reportedChapterIds, continuation);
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
            PlayletEntity playletEntity = this.this$0.E;
            if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, this.$bookId) && xxa.a.z() == this.$userId) {
                ((Set) this.this$0.u.get()).removeAll(this.$reportedChapterIds);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$reportUserRead$1(h hVar, String str, Set<String> set, boolean z, long j, Continuation<? super PlayerViewModel$reportUserRead$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$reportedChapterIds = set;
        this.$clearOnSuccessOnly = z;
        this.$userId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$reportUserRead$1(this.this$0, this.$bookId, this.$reportedChapterIds, this.$clearOnSuccessOnly, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$reportUserRead$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        if (defpackage.ki1.S(r1, r3, r11) == r0) goto L20;
     */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r11 = r11.L$0
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            kotlin.b.b(r12)
            goto L74
        L16:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            r11 = 0
            return r11
        L1d:
            kotlin.b.b(r12)
            goto L45
        L21:
            kotlin.b.b(r12)
            com.newleaf.app.android.victor.player.view.h r12 = r11.this$0
            n3b r12 = com.newleaf.app.android.victor.player.view.h.n(r12)
            java.lang.String r1 = r11.$bookId
            java.util.Set<java.lang.String> r4 = r11.$reportedChapterIds
            r5 = r4
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r9 = 0
            r10 = 62
            java.lang.String r6 = ","
            r7 = 0
            r8 = 0
            java.lang.String r4 = kotlin.collections.CollectionsKt.U(r5, r6, r7, r8, r9, r10)
            r11.label = r3
            java.lang.Object r12 = r12.z1(r1, r4, r11)
            if (r12 != r0) goto L45
            goto L73
        L45:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            boolean r1 = r11.$clearOnSuccessOnly
            if (r1 == 0) goto L74
            if (r12 == 0) goto L74
            boolean r1 = r12.isResponceOk()
            if (r1 != r3) goto L74
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1$1 r3 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1$1
            com.newleaf.app.android.victor.player.view.h r4 = r11.this$0
            java.lang.String r5 = r11.$bookId
            long r6 = r11.$userId
            java.util.Set<java.lang.String> r8 = r11.$reportedChapterIds
            r9 = 0
            r3.<init>(r4, r5, r6, r8, r9)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$0 = r12
            r11.label = r2
            java.lang.Object r11 = defpackage.ki1.S(r1, r3, r11)
            if (r11 != r0) goto L74
        L73:
            return r0
        L74:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$reportUserRead$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
