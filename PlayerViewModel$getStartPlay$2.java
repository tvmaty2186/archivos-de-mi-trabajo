package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2", f = "PlayerViewModel.kt", i = {0, 1, 1, 1, 1, 2, 3, 4}, l = {737, 745, 759, 759, 759}, m = "invokeSuspend", n = {"startPlayFail", "startPlayFail", "result", "startPlay", "chapId", "startPlayFail", "startPlayFail", "startPlayFail"}, nl = {738, 751, 764, 764, 765}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$0"}, v = 2)
final class PlayerViewModel$getStartPlay$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $generation;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2$2", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ String $chapId;
        final /* synthetic */ int $generation;
        final /* synthetic */ StartPlay $startPlay;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(h hVar, int i2, String str, String str2, StartPlay startPlay, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$chapId = str2;
            this.$startPlay = startPlay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$generation, this.$bookId, this.$chapId, this.$startPlay, continuation);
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
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "startPlay_apply", str)) {
                return Unit.a;
            }
            this.this$0.b.setValue(Boxing.boxInt(0));
            h.q(this.this$0, this.$bookId, this.$chapId, this.$startPlay);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2$3", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ int $generation;
        final /* synthetic */ Ref$BooleanRef $startPlayFail;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(h hVar, int i2, String str, Ref$BooleanRef ref$BooleanRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$startPlayFail = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$generation, this.$bookId, this.$startPlayFail, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (!hVar.a0(i2, "startPlay_detail", str)) {
                h.h0(this.this$0, this.$bookId, this.$startPlayFail.element, false, this.$generation, 4);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getStartPlay$2(h hVar, String str, String str2, int i2, Continuation<? super PlayerViewModel$getStartPlay$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$generation = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getStartPlay$2(this.this$0, this.$bookId, this.$chapterId, this.$generation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getStartPlay$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x010b A[Catch: all -> 0x0054, Exception -> 0x0058, TRY_LEAVE, TryCatch #3 {Exception -> 0x0058, all -> 0x0054, blocks: (B:14:0x004f, B:21:0x005f, B:30:0x0086, B:32:0x0096, B:37:0x00a2, B:39:0x00ad, B:44:0x00bb, B:47:0x00c3, B:49:0x00c9, B:51:0x00d3, B:55:0x010b, B:42:0x00b4, B:24:0x006d, B:27:0x007a), top: B:74:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014e, code lost:
    
        if (defpackage.ki1.S(r0, r13, r22) == r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x018d, code lost:
    
        if (defpackage.ki1.S(r0, r13, r22) == r3) goto L70;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x010b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.lang.Object, kotlin.jvm.internal.Ref$BooleanRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$getStartPlay$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
