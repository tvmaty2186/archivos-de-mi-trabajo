package com.newleaf.app.android.victor.common;

import android.app.Activity;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import defpackage.abc;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.lt8;
import defpackage.m41;
import defpackage.m55;
import defpackage.os6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2", f = "HeartBeatManager.kt", i = {0, 0, 1, 1}, l = {80, 81}, m = "invokeSuspend", n = {"$this$launch", AppsFlyerProperties.CHANNEL, "$this$launch", AppsFlyerProperties.CHANNEL}, nl = {81, 82}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class HeartBeatManager$startHeartBeat$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$1", f = "HeartBeatManager.kt", i = {0, 1}, l = {60, 61}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, nl = {61, 63}, s = {"L$0", "L$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ m41 $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m41 m41Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$channel = m41Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$channel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0027  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:11:0x0021). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ws1 ws1Var = (ws1) this.L$0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                } else if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this.L$0 = ws1Var;
                this.label = 2;
                if (l8c.e(30000L, this) != coroutine_suspended) {
                    if (abc.C(ws1Var) || this.$channel.g()) {
                        return Unit.a;
                    }
                    m41 m41Var = this.$channel;
                    Integer numBoxInt = Boxing.boxInt(1);
                    this.L$0 = ws1Var;
                    this.label = 1;
                    if (m41Var.x(numBoxInt, this) != coroutine_suspended) {
                        this.L$0 = ws1Var;
                        this.label = 2;
                        if (l8c.e(30000L, this) != coroutine_suspended) {
                            if (abc.C(ws1Var)) {
                            }
                            return Unit.a;
                        }
                    }
                }
                return coroutine_suspended;
            }
            kotlin.b.b(obj);
            if (abc.C(ws1Var)) {
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$2", f = "HeartBeatManager.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"$this$launch"}, nl = {67}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ m41 $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(m41 m41Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$channel = m41Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$channel, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:16:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ws1 ws1Var = (ws1) this.L$0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (abc.C(ws1Var) || this.$channel.t()) {
                    return Unit.a;
                }
                m41 m41Var = this.$channel;
                this.L$0 = ws1Var;
                this.label = 1;
                if (m41Var.j(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            Activity activityD = os6.a.d();
            if (activityD instanceof EpisodePlayerActivity) {
                ((EpisodePlayerActivity) activityD).P();
            } else if (activityD instanceof InteractPlayerActivity) {
                ((InteractPlayerActivity) activityD).P();
            } else if (activityD instanceof NovelActivity) {
                ((NovelActivity) activityD).K();
            } else if (activityD instanceof ComicActivity) {
                ((ComicActivity) activityD).K();
            } else {
                com.newleaf.app.android.victor.report.kissreport.c.y(lt8.a, null, null, null, null, 31);
            }
            if (abc.C(ws1Var)) {
            }
            return Unit.a;
        }
    }

    public HeartBeatManager$startHeartBeat$2(Continuation<? super HeartBeatManager$startHeartBeat$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartBeatManager$startHeartBeat$2 heartBeatManager$startHeartBeat$2 = new HeartBeatManager$startHeartBeat$2(continuation);
        heartBeatManager$startHeartBeat$2.L$0 = obj;
        return heartBeatManager$startHeartBeat$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HeartBeatManager$startHeartBeat$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        if (r8.m0(r7) == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1b
            java.lang.Object r7 = r7.L$1
            m41 r7 = (defpackage.m41) r7
            kotlin.b.b(r8)
            goto L80
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r5
        L21:
            java.lang.Object r2 = r7.L$1
            m41 r2 = (defpackage.m41) r2
            kotlin.b.b(r8)
            goto L67
        L29:
            kotlin.b.b(r8)
            r8 = 0
            r2 = 6
            kotlinx.coroutines.channels.a r2 = defpackage.r32.a(r8, r2, r5)
            com.newleaf.app.android.victor.common.c r8 = com.newleaf.app.android.victor.common.c.a
            pa2 r8 = defpackage.ow2.a
            u82 r8 = defpackage.u82.b
            com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$1 r6 = new com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$1
            r6.<init>(r2, r5)
            yt9 r6 = defpackage.ki1.C(r0, r8, r5, r6, r3)
            com.newleaf.app.android.victor.common.c.c = r6
            com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$2 r6 = new com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2$2
            r6.<init>(r2, r5)
            yt9 r8 = defpackage.ki1.C(r0, r8, r5, r6, r3)
            com.newleaf.app.android.victor.common.c.d = r8
            yt9 r8 = com.newleaf.app.android.victor.common.c.c
            if (r8 == 0) goto L67
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r7.L$1 = r5
            r7.label = r4
            java.lang.Object r8 = r8.m0(r7)
            if (r8 != r1) goto L67
            goto L7f
        L67:
            yt9 r8 = com.newleaf.app.android.victor.common.c.d
            if (r8 == 0) goto L80
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r7.L$1 = r0
            r7.label = r3
            java.lang.Object r7 = r8.m0(r7)
            if (r7 != r1) goto L80
        L7f:
            return r1
        L80:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
