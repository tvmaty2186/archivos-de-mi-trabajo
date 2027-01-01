package com.newleaf.app.android.victor.player.statistics;

import defpackage.dt7;
import defpackage.et7;
import defpackage.ft7;
import defpackage.gt7;
import defpackage.j2b;
import defpackage.kt7;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1", f = "PlayStatisticsViewModel.kt", i = {1}, l = {661, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE}, m = "invokeSuspend", n = {"result"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, 688}, s = {"L$0"}, v = 2)
final class PlayStatisticsViewModel$requestTaskRefresh$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ kt7 $cycle;
    final /* synthetic */ long $generation;
    final /* synthetic */ long $previousDeadline;
    final /* synthetic */ boolean $refreshExpired;
    final /* synthetic */ String $requestBook;
    final /* synthetic */ long $requestSequence;
    final /* synthetic */ long $requestStartedAt;
    Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ kt7 $cycle;
        final /* synthetic */ long $generation;
        final /* synthetic */ long $previousDeadline;
        final /* synthetic */ boolean $refreshExpired;
        final /* synthetic */ String $requestBook;
        final /* synthetic */ long $requestSequence;
        final /* synthetic */ long $requestStartedAt;
        final /* synthetic */ gt7 $result;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, e eVar, kt7 kt7Var, long j2, String str, long j3, gt7 gt7Var, long j4, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestSequence = j;
            this.this$0 = eVar;
            this.$cycle = kt7Var;
            this.$generation = j2;
            this.$requestBook = str;
            this.$requestStartedAt = j3;
            this.$result = gt7Var;
            this.$previousDeadline = j4;
            this.$refreshExpired = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestSequence, this.this$0, this.$cycle, this.$generation, this.$requestBook, this.$requestStartedAt, this.$result, this.$previousDeadline, this.$refreshExpired, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00d7 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #0 {all -> 0x007c, blocks: (B:10:0x0021, B:13:0x0027, B:15:0x002f, B:17:0x0039, B:19:0x0047, B:21:0x0057, B:23:0x0061, B:25:0x0067, B:27:0x006d, B:30:0x0080, B:32:0x0084, B:33:0x00c0, B:35:0x00c8, B:38:0x00d1, B:39:0x00d6, B:40:0x00d7), top: B:54:0x0021 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:40:0x00d7, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j = this.$requestSequence;
            e eVar = this.this$0;
            if (j != eVar.A || this.$cycle.d) {
                return Unit.a;
            }
            try {
                if (!eVar.P && this.$generation == eVar.O && Intrinsics.b(this.$requestBook, eVar.q) && Intrinsics.b(this.$cycle.a, this.this$0.p) && Intrinsics.b(this.$cycle.a, xxa.a.A())) {
                    long j2 = this.$requestStartedAt;
                    e eVar2 = this.this$0;
                    if (j2 >= eVar2.K) {
                        kt7 kt7Var = eVar2.o;
                        kt7 kt7Var2 = this.$cycle;
                        if (kt7Var == kt7Var2) {
                            gt7 gt7Var = this.$result;
                            if (gt7Var instanceof ft7) {
                                eVar2.S = false;
                                eVar2.j(kt7Var2, (ft7) gt7Var, this.$previousDeadline, this.$refreshExpired);
                            } else if (gt7Var instanceof et7) {
                                eVar2.S = true;
                                zy5.a.f("PlayStatistics", "[task] 刷新失败 cycle=" + kt7Var2.b + ", error=" + ((et7) gt7Var).a.getClass().getSimpleName() + ", message=" + ((et7) this.$result).a.getMessage());
                            } else if (!Intrinsics.b(gt7Var, dt7.a) && !Intrinsics.b(gt7Var, dt7.b)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            zy5.a.f("PlayStatistics", "[task] 忽略迟到响应 cycle=" + this.$cycle.b + ", contextBook=" + this.$requestBook + ", closed=" + this.this$0.P);
                        }
                    } else {
                        zy5.a.f("PlayStatistics", "[task] 忽略迟到响应 cycle=" + this.$cycle.b + ", contextBook=" + this.$requestBook + ", closed=" + this.this$0.P);
                    }
                } else {
                    zy5.a.f("PlayStatistics", "[task] 忽略迟到响应 cycle=" + this.$cycle.b + ", contextBook=" + this.$requestBook + ", closed=" + this.this$0.P);
                }
                long j3 = this.$requestSequence;
                e eVar3 = this.this$0;
                if (j3 == eVar3.A) {
                    eVar3.r(true);
                }
                return Unit.a;
            } catch (Throwable th) {
                long j4 = this.$requestSequence;
                e eVar4 = this.this$0;
                if (j4 != eVar4.A) {
                    throw th;
                }
                eVar4.r(true);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$requestTaskRefresh$1(e eVar, kt7 kt7Var, long j, long j2, String str, long j3, long j4, boolean z, Continuation<? super PlayStatisticsViewModel$requestTaskRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$cycle = kt7Var;
        this.$requestSequence = j;
        this.$generation = j2;
        this.$requestBook = str;
        this.$requestStartedAt = j3;
        this.$previousDeadline = j4;
        this.$refreshExpired = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$requestTaskRefresh$1(this.this$0, this.$cycle, this.$requestSequence, this.$generation, this.$requestBook, this.$requestStartedAt, this.$previousDeadline, this.$refreshExpired, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$requestTaskRefresh$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        if (defpackage.ki1.S(r2, r4, r19) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L18
            java.lang.Object r0 = r0.L$0
            gt7 r0 = (defpackage.gt7) r0
            kotlin.b.b(r20)
            goto L6e
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L1f:
            kotlin.b.b(r20)
            r2 = r20
            goto L39
        L25:
            kotlin.b.b(r20)
            com.newleaf.app.android.victor.player.statistics.e r2 = r0.this$0
            com.newleaf.app.android.victor.player.statistics.d r2 = r2.f2239i
            kt7 r5 = r0.$cycle
            java.lang.String r5 = r5.a
            r0.label = r4
            java.lang.Object r2 = r2.a(r5, r0)
            if (r2 != r1) goto L39
            goto L6d
        L39:
            r14 = r2
            gt7 r14 = (defpackage.gt7) r14
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1$1 r4 = new com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1$1
            long r5 = r0.$requestSequence
            com.newleaf.app.android.victor.player.statistics.e r7 = r0.this$0
            kt7 r8 = r0.$cycle
            long r9 = r0.$generation
            java.lang.String r11 = r0.$requestBook
            long r12 = r0.$requestStartedAt
            r20 = r4
            long r3 = r0.$previousDeadline
            boolean r15 = r0.$refreshExpired
            r18 = 0
            r17 = r15
            r15 = r3
            r4 = r20
            r4.<init>(r5, r7, r8, r9, r11, r12, r14, r15, r17, r18)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r0.L$0 = r3
            r3 = 2
            r0.label = r3
            java.lang.Object r0 = defpackage.ki1.S(r2, r4, r0)
            if (r0 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestTaskRefresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
