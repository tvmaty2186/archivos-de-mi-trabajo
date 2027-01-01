package com.newleaf.app.android.victor.player.statistics;

import android.os.SystemClock;
import defpackage.bt7;
import defpackage.ct7;
import defpackage.dt7;
import defpackage.et7;
import defpackage.ft7;
import defpackage.gt7;
import defpackage.j2b;
import defpackage.kt7;
import defpackage.m55;
import defpackage.ss7;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3", f = "PlayStatisticsViewModel.kt", i = {1}, l = {554, 555}, m = "invokeSuspend", n = {"result"}, nl = {555, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE}, s = {"L$0"}, v = 2)
final class PlayStatisticsViewModel$requestReport$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ct7 $batch;
    final /* synthetic */ kt7 $cycle;
    final /* synthetic */ long $generation;
    final /* synthetic */ String $requestBook;
    final /* synthetic */ long $requestSequence;
    Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ ct7 $batch;
        final /* synthetic */ kt7 $cycle;
        final /* synthetic */ long $generation;
        final /* synthetic */ String $requestBook;
        final /* synthetic */ long $requestSequence;
        final /* synthetic */ gt7 $result;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, e eVar, kt7 kt7Var, long j2, String str, gt7 gt7Var, ct7 ct7Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestSequence = j;
            this.this$0 = eVar;
            this.$cycle = kt7Var;
            this.$generation = j2;
            this.$requestBook = str;
            this.$result = gt7Var;
            this.$batch = ct7Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestSequence, this.this$0, this.$cycle, this.$generation, this.$requestBook, this.$result, this.$batch, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0250 A[Catch: all -> 0x026c, TryCatch #4 {all -> 0x026c, blocks: (B:83:0x0204, B:85:0x020a, B:91:0x0221, B:93:0x0228, B:95:0x023b, B:99:0x0248, B:101:0x0250, B:103:0x0263), top: B:147:0x0204 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x0263 A[Catch: all -> 0x026c, TRY_LEAVE, TryCatch #4 {all -> 0x026c, blocks: (B:83:0x0204, B:85:0x020a, B:91:0x0221, B:93:0x0228, B:95:0x023b, B:99:0x0248, B:101:0x0250, B:103:0x0263), top: B:147:0x0204 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x0270  */
        /* JADX WARN: Code duplicated, block: B:114:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:117:0x02f3  */
        /* JADX WARN: Code duplicated, block: B:126:0x0313  */
        /* JADX WARN: Code duplicated, block: B:135:0x032e  */
        /* JADX WARN: Code duplicated, block: B:147:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x01e2 A[Catch: all -> 0x01d8, TryCatch #2 {all -> 0x01d8, blocks: (B:64:0x0198, B:66:0x01bd, B:68:0x01c3, B:70:0x01cd, B:78:0x01e2, B:80:0x01f1, B:88:0x0217, B:110:0x0271, B:115:0x02e9), top: B:143:0x0198 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:85:0x020a A[Catch: all -> 0x026c, TRY_LEAVE, TryCatch #4 {all -> 0x026c, blocks: (B:83:0x0204, B:85:0x020a, B:91:0x0221, B:93:0x0228, B:95:0x023b, B:99:0x0248, B:101:0x0250, B:103:0x0263), top: B:147:0x0204 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0217 A[Catch: all -> 0x01d8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01d8, blocks: (B:64:0x0198, B:66:0x01bd, B:68:0x01c3, B:70:0x01cd, B:78:0x01e2, B:80:0x01f1, B:88:0x0217, B:110:0x0271, B:115:0x02e9), top: B:143:0x0198 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0220  */
        /* JADX WARN: Code duplicated, block: B:93:0x0228 A[Catch: all -> 0x026c, TryCatch #4 {all -> 0x026c, blocks: (B:83:0x0204, B:85:0x020a, B:91:0x0221, B:93:0x0228, B:95:0x023b, B:99:0x0248, B:101:0x0250, B:103:0x0263), top: B:147:0x0204 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x023b A[Catch: all -> 0x026c, TryCatch #4 {all -> 0x026c, blocks: (B:83:0x0204, B:85:0x020a, B:91:0x0221, B:93:0x0228, B:95:0x023b, B:99:0x0248, B:101:0x0250, B:103:0x0263), top: B:147:0x0204 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x0245  */
        /* JADX WARN: Code duplicated, block: B:98:0x0247  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j;
            e eVar;
            long j2;
            Long lBoxLong;
            e eVar2;
            kt7 kt7Var;
            kt7 kt7Var2;
            long jB;
            long jB2;
            kt7 kt7Var3;
            long j3;
            bt7 bt7Var;
            e eVar3;
            String str;
            int i2;
            kt7 kt7Var4;
            boolean z;
            e eVar4;
            long j4;
            e eVar5;
            AnonymousClass1 anonymousClass1 = this;
            m55.getCOROUTINE_SUSPENDED();
            if (anonymousClass1.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j5 = anonymousClass1.$requestSequence;
            e eVar6 = anonymousClass1.this$0;
            if (j5 != eVar6.A || anonymousClass1.$cycle.d) {
                return Unit.a;
            }
            boolean z2 = false;
            boolean z3 = anonymousClass1.$generation == eVar6.O && Intrinsics.b(anonymousClass1.$requestBook, eVar6.q) && Intrinsics.b(anonymousClass1.$cycle.a, anonymousClass1.this$0.p) && Intrinsics.b(anonymousClass1.$cycle.a, xxa.a.A());
            boolean z4 = !z3;
            try {
                gt7 gt7Var = anonymousClass1.$result;
                try {
                    if (Intrinsics.b(gt7Var, dt7.b)) {
                        Boxing.boxBoolean(anonymousClass1.this$0.o(anonymousClass1.$cycle));
                    } else {
                        if (!Intrinsics.b(gt7Var, dt7.a)) {
                            if (gt7Var instanceof et7) {
                                if (z3) {
                                    e eVar7 = anonymousClass1.this$0;
                                    eVar7.R = true;
                                    eVar7.Q = SystemClock.elapsedRealtime() + 30000;
                                }
                                zy5 zy5Var = zy5.a;
                                ct7 ct7Var = anonymousClass1.$batch;
                                zy5Var.f("PlayStatistics", "[report] 失败 batch=" + ct7Var.c + ", book=" + ct7Var.b + ", currentOwner=" + z3 + ", retryNotBefore=" + anonymousClass1.this$0.Q + ", error=" + ((et7) anonymousClass1.$result).a.getClass().getSimpleName() + ", message=" + ((et7) anonymousClass1.$result).a.getMessage());
                            } else {
                                if (!(gt7Var instanceof ft7)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!anonymousClass1.this$0.o(anonymousClass1.$cycle)) {
                                    Unit unit = Unit.a;
                                    long j6 = anonymousClass1.$requestSequence;
                                    e eVar8 = anonymousClass1.this$0;
                                    if (j6 == eVar8.A) {
                                        eVar8.r(z4);
                                    }
                                    return unit;
                                }
                                if (!Intrinsics.b(((ft7) anonymousClass1.$result).a.activityKey(), anonymousClass1.$batch.f)) {
                                    zy5 zy5Var2 = zy5.a;
                                    ss7 ss7Var = anonymousClass1.$batch.f;
                                    zy5Var2.f("PlayStatistics", "[report] 响应活动变化，停止确认旧批次 task=" + ss7Var.a + ", index=" + ss7Var.b);
                                    e eVar9 = anonymousClass1.this$0;
                                    if (!eVar9.P && eVar9.o == anonymousClass1.$cycle) {
                                        eVar9.F = true;
                                    }
                                    Unit unit2 = Unit.a;
                                    if (anonymousClass1.$requestSequence == eVar9.A) {
                                        eVar9.r(false);
                                    }
                                    return unit2;
                                }
                                try {
                                    e eVar10 = anonymousClass1.this$0;
                                    kt7 kt7Var5 = anonymousClass1.$cycle;
                                    eVar10.getClass();
                                    long jB3 = e.B(kt7Var5);
                                    Integer numBoxInt = Boxing.boxInt(((ft7) anonymousClass1.$result).a.getPlaySeconds());
                                    kt7 kt7Var6 = anonymousClass1.$cycle;
                                    gt7 gt7Var2 = anonymousClass1.$result;
                                    try {
                                        if (numBoxInt.intValue() >= 0) {
                                            j2 = 30000;
                                            if (kt7Var6.j || ((ft7) gt7Var2).b >= kt7Var6.g || SystemClock.elapsedRealtime() >= kt7Var6.g) {
                                            }
                                            if (numBoxInt != null) {
                                                lBoxLong = Boxing.boxLong(((long) numBoxInt.intValue()) * 1000);
                                            } else {
                                                lBoxLong = null;
                                            }
                                            anonymousClass1.$cycle.e.a(anonymousClass1.$batch.d, lBoxLong);
                                            eVar2 = anonymousClass1.this$0;
                                            if (!eVar2.P) {
                                                try {
                                                    kt7Var = eVar2.o;
                                                    kt7Var2 = anonymousClass1.$cycle;
                                                    if (kt7Var == kt7Var2) {
                                                        jB = (e.B(kt7Var2) / j2) - (jB3 / j2);
                                                        if (jB > 0) {
                                                            anonymousClass1.this$0.J += jB;
                                                        }
                                                        anonymousClass1.this$0.w();
                                                        if (lBoxLong != null) {
                                                            e eVar11 = anonymousClass1.this$0;
                                                            kt7 kt7Var7 = anonymousClass1.$cycle;
                                                            eVar11.getClass();
                                                            jB2 = e.B(kt7Var7);
                                                            kt7Var3 = anonymousClass1.$cycle;
                                                            j3 = kt7Var3.f;
                                                            if (jB2 >= j3) {
                                                                bt7Var = kt7Var3.e;
                                                                eVar3 = anonymousClass1.this$0;
                                                                str = eVar3.q;
                                                                if (eVar3.r) {
                                                                    i2 = 2;
                                                                } else {
                                                                    i2 = 1;
                                                                }
                                                                if (bt7Var.c(i2, j3, str) == 0) {
                                                                    e eVar12 = anonymousClass1.this$0;
                                                                    kt7Var4 = anonymousClass1.$cycle;
                                                                    eVar12.getClass();
                                                                    if (!e.x(kt7Var4).isEmpty()) {
                                                                        anonymousClass1.this$0.y(anonymousClass1.$cycle, true);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    z4 = true;
                                                    z2 = z4;
                                                    j = anonymousClass1.$requestSequence;
                                                    eVar = anonymousClass1.this$0;
                                                    if (j == eVar.A) {
                                                        eVar.r(z2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            zy5 zy5Var3 = zy5.a;
                                            ct7 ct7Var2 = anonymousClass1.$batch;
                                            ss7 ss7Var2 = ct7Var2.f;
                                            String str2 = ss7Var2.a;
                                            int i3 = ss7Var2.b;
                                            long j7 = ct7Var2.c;
                                            String str3 = ct7Var2.b;
                                            int playSeconds = ((ft7) anonymousClass1.$result).a.getPlaySeconds();
                                            e eVar13 = anonymousClass1.this$0;
                                            kt7 kt7Var8 = anonymousClass1.$cycle;
                                            eVar13.getClass();
                                            long jB4 = e.B(kt7Var8);
                                            zy5Var3.f("PlayStatistics", "[report] 成功确认 task=" + str2 + ", index=" + i3 + ", batch=" + j7 + ", book=" + str3 + ", serverPlaySeconds=" + playSeconds + ", rewardMs=" + jB4 + ", remainingPendingMs=" + anonymousClass1.$cycle.e.b() + ", currentOwner=" + z3);
                                            if (z3) {
                                                anonymousClass1 = this;
                                                e eVar14 = anonymousClass1.this$0;
                                                eVar14.R = false;
                                                eVar14.Q = 0L;
                                            } else {
                                                anonymousClass1 = this;
                                            }
                                            z = true;
                                        } else {
                                            j2 = 30000;
                                        }
                                        zy5Var3.f("PlayStatistics", "[report] 成功确认 task=" + str2 + ", index=" + i3 + ", batch=" + j7 + ", book=" + str3 + ", serverPlaySeconds=" + playSeconds + ", rewardMs=" + jB4 + ", remainingPendingMs=" + anonymousClass1.$cycle.e.b() + ", currentOwner=" + z3);
                                        if (z3) {
                                            anonymousClass1 = this;
                                            e eVar15 = anonymousClass1.this$0;
                                            eVar15.R = false;
                                            eVar15.Q = 0L;
                                        } else {
                                            anonymousClass1 = this;
                                        }
                                        z = true;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        anonymousClass1 = this;
                                        z2 = true;
                                        j = anonymousClass1.$requestSequence;
                                        eVar = anonymousClass1.this$0;
                                        if (j == eVar.A) {
                                            eVar.r(z2);
                                        }
                                        throw th;
                                    }
                                    numBoxInt = null;
                                    if (numBoxInt != null) {
                                        lBoxLong = Boxing.boxLong(((long) numBoxInt.intValue()) * 1000);
                                    } else {
                                        lBoxLong = null;
                                    }
                                    anonymousClass1.$cycle.e.a(anonymousClass1.$batch.d, lBoxLong);
                                    eVar2 = anonymousClass1.this$0;
                                    if (!eVar2.P) {
                                        kt7Var = eVar2.o;
                                        kt7Var2 = anonymousClass1.$cycle;
                                        if (kt7Var == kt7Var2) {
                                            jB = (e.B(kt7Var2) / j2) - (jB3 / j2);
                                            if (jB > 0) {
                                                anonymousClass1.this$0.J += jB;
                                            }
                                            anonymousClass1.this$0.w();
                                            if (lBoxLong != null) {
                                                e eVar16 = anonymousClass1.this$0;
                                                kt7 kt7Var9 = anonymousClass1.$cycle;
                                                eVar16.getClass();
                                                jB2 = e.B(kt7Var9);
                                                kt7Var3 = anonymousClass1.$cycle;
                                                j3 = kt7Var3.f;
                                                if (jB2 >= j3) {
                                                    bt7Var = kt7Var3.e;
                                                    eVar3 = anonymousClass1.this$0;
                                                    str = eVar3.q;
                                                    if (eVar3.r) {
                                                        i2 = 2;
                                                    } else {
                                                        i2 = 1;
                                                    }
                                                    if (bt7Var.c(i2, j3, str) == 0) {
                                                        e eVar17 = anonymousClass1.this$0;
                                                        kt7Var4 = anonymousClass1.$cycle;
                                                        eVar17.getClass();
                                                        if (!e.x(kt7Var4).isEmpty()) {
                                                            anonymousClass1.this$0.y(anonymousClass1.$cycle, true);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    zy5 zy5Var4 = zy5.a;
                                    ct7 ct7Var3 = anonymousClass1.$batch;
                                    ss7 ss7Var3 = ct7Var3.f;
                                    String str4 = ss7Var3.a;
                                    int i4 = ss7Var3.b;
                                    long j8 = ct7Var3.c;
                                    String str5 = ct7Var3.b;
                                    int playSeconds2 = ((ft7) anonymousClass1.$result).a.getPlaySeconds();
                                    e eVar18 = anonymousClass1.this$0;
                                    kt7 kt7Var10 = anonymousClass1.$cycle;
                                    eVar18.getClass();
                                    long jB5 = e.B(kt7Var10);
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            eVar4 = anonymousClass1.this$0;
                            if (!eVar4.P && eVar4.o == anonymousClass1.$cycle) {
                                eVar4.q(SystemClock.elapsedRealtime());
                            }
                            j4 = anonymousClass1.$requestSequence;
                            eVar5 = anonymousClass1.this$0;
                            if (j4 == eVar5.A) {
                                eVar5.r(z);
                            }
                            return Unit.a;
                        }
                        zy5 zy5Var5 = zy5.a;
                        ct7 ct7Var4 = anonymousClass1.$batch;
                        zy5Var5.f("PlayStatistics", "[report] 发送前已过期 batch=" + ct7Var4.c + ", book=" + ct7Var4.b);
                        kt7 kt7Var11 = anonymousClass1.$cycle;
                        kt7Var11.j = true;
                        e eVar19 = anonymousClass1.this$0;
                        if (!eVar19.P && eVar19.o == kt7Var11) {
                            eVar19.q(SystemClock.elapsedRealtime());
                        }
                    }
                    z = z4;
                    eVar4 = anonymousClass1.this$0;
                    if (!eVar4.P) {
                        eVar4.q(SystemClock.elapsedRealtime());
                    }
                    j4 = anonymousClass1.$requestSequence;
                    eVar5 = anonymousClass1.this$0;
                    if (j4 == eVar5.A) {
                        eVar5.r(z);
                    }
                    return Unit.a;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$requestReport$3(e eVar, ct7 ct7Var, long j, kt7 kt7Var, long j2, String str, Continuation<? super PlayStatisticsViewModel$requestReport$3> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$batch = ct7Var;
        this.$requestSequence = j;
        this.$cycle = kt7Var;
        this.$generation = j2;
        this.$requestBook = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$requestReport$3(this.this$0, this.$batch, this.$requestSequence, this.$cycle, this.$generation, this.$requestBook, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$requestReport$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (defpackage.ki1.S(r15, r3, r14) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r14 = r14.L$0
            gt7 r14 = (defpackage.gt7) r14
            kotlin.b.b(r15)
            goto L5b
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r14)
            r14 = 0
            return r14
        L1d:
            kotlin.b.b(r15)
            goto L33
        L21:
            kotlin.b.b(r15)
            com.newleaf.app.android.victor.player.statistics.e r15 = r14.this$0
            com.newleaf.app.android.victor.player.statistics.d r15 = r15.f2239i
            ct7 r1 = r14.$batch
            r14.label = r3
            java.lang.Object r15 = r15.b(r1, r14)
            if (r15 != r0) goto L33
            goto L5a
        L33:
            r11 = r15
            gt7 r11 = (defpackage.gt7) r11
            pa2 r15 = defpackage.ow2.a
            yg4 r15 = defpackage.b46.a
            com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3$1 r3 = new com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3$1
            long r4 = r14.$requestSequence
            com.newleaf.app.android.victor.player.statistics.e r6 = r14.this$0
            kt7 r7 = r14.$cycle
            long r8 = r14.$generation
            java.lang.String r10 = r14.$requestBook
            ct7 r12 = r14.$batch
            r13 = 0
            r3.<init>(r4, r6, r7, r8, r10, r11, r12, r13)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r14.L$0 = r1
            r14.label = r2
            java.lang.Object r14 = defpackage.ki1.S(r15, r3, r14)
            if (r14 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$requestReport$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
