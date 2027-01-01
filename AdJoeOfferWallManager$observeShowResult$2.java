package com.newleaf.app.android.victor.ad;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.qc;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.yz0;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2", f = "AdJoeOfferWallManager.kt", i = {1}, l = {382, 383}, m = "invokeSuspend", n = {"result"}, nl = {383, 404}, s = {"L$0"}, v = 2)
final class AdJoeOfferWallManager$observeShowResult$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ qc $task;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2$1", f = "AdJoeOfferWallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdJoeOfferWallManager$ShowResult $result;
        final /* synthetic */ qc $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult, qc qcVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = adJoeOfferWallManager$ShowResult;
            this.$task = qcVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$task, continuation);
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
            int i2 = c.$EnumSwitchMapping$0[this.$result.ordinal()];
            if (i2 == 1) {
                rv.S("AdJoeOfferWallManager", "showAdJoe task completed, result=" + this.$result + ", requestId=" + this.$task.a);
                LinkedHashSet linkedHashSet = f.a;
                f.e(this.$task);
                qc qcVar = this.$task;
                try {
                    xw5 xw5Var = qcVar.e;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    xw5 xw5Var2 = qcVar.e;
                    if (xw5Var2 != null) {
                        xw5Var2.show();
                    }
                } catch (Exception e) {
                    yz0.q("requestTapjoyChange show loading fail, type=", e.getClass().getSimpleName(), ", msg=", e.getMessage(), "AdJoeOfferWallManager");
                    qcVar.e = null;
                }
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, null, new AdJoeOfferWallManager$requestTapjoyChange$2(qcVar, null), new AdJoeOfferWallManager$requestTapjoyChange$3(qcVar, null));
            } else if (i2 == 2) {
                LinkedHashSet linkedHashSet2 = f.a;
                f.b(this.$task);
                f.d(this.$task, true);
                if (!this.$task.f3952h) {
                    f.j();
                }
            } else {
                if (i2 != 3) {
                    l2c.g();
                    return null;
                }
                dv9.s(this.$task.a, "showAdJoe task canceled by activity destroy, requestId=", "AdJoeOfferWallManager");
                LinkedHashSet linkedHashSet3 = f.a;
                f.b(this.$task);
                f.d(this.$task, true);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdJoeOfferWallManager$observeShowResult$2(qc qcVar, Continuation<? super AdJoeOfferWallManager$observeShowResult$2> continuation) {
        super(2, continuation);
        this.$task = qcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdJoeOfferWallManager$observeShowResult$2(this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdJoeOfferWallManager$observeShowResult$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$ShowResult r6 = (com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$ShowResult) r6
            kotlin.b.b(r7)
            goto L4f
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L33
        L21:
            kotlin.b.b(r7)
            qc r7 = r6.$task
            zi1 r7 = r7.d
            r6.label = r4
            aj1 r7 = (defpackage.aj1) r7
            java.lang.Object r7 = r7.m(r6)
            if (r7 != r0) goto L33
            goto L4e
        L33:
            com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$ShowResult r7 = (com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$ShowResult) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2$1 r4 = new com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2$1
            qc r5 = r6.$task
            r4.<init>(r7, r5, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
