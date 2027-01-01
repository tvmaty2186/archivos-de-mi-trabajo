package com.newleaf.app.android.victor.util;

import android.app.Activity;
import defpackage.eh4;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mu3;
import defpackage.nu3;
import defpackage.qtb;
import defpackage.u44;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1", f = "ScreenConfig.kt", i = {1}, l = {194, 201}, m = "invokeSuspend", n = {"windowInfoTracker"}, nl = {197, 204}, s = {"L$0"}, v = 2)
final class FoldableDeviceHelper$register$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "Lqtb;", "", "e", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$1", f = "ScreenConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements u44 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.b.b(obj);
                return Unit.a;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqtb;", "windowLayoutInfo", "", "<anonymous>", "(Lqtb;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$2", f = "ScreenConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<qtb, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(qtb qtbVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qtbVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            mu3 mu3Var;
            qtb qtbVar = (qtb) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            f0 f0Var = d.a;
            List list = qtbVar.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof eh4) {
                    arrayList.add(obj2);
                }
            }
            eh4 eh4Var = (eh4) CollectionsKt.firstOrNull(arrayList);
            if (eh4Var != null) {
                nu3 nu3Var = eh4Var.c;
                FoldState foldState = nu3Var != nu3.c ? nu3Var != nu3.d ? FoldState.CLOSED : FoldState.HALF_OPENED : FoldState.FLAT;
                mu3Var = new mu3(true, foldState, foldState == FoldState.FLAT, foldState == FoldState.HALF_OPENED, foldState == FoldState.CLOSED);
            } else {
                mu3Var = new mu3();
            }
            f0 f0Var2 = d.a;
            f0Var2.getClass();
            f0Var2.k(null, mu3Var);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDeviceHelper$register$1(Activity activity, Continuation<? super FoldableDeviceHelper$register$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FoldableDeviceHelper$register$1(this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FoldableDeviceHelper$register$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (kotlinx.coroutines.flow.e.f(r5, r1, r6) == r0) goto L19;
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
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L17
            java.lang.Object r6 = r6.L$0
            nsb r6 = (defpackage.nsb) r6
            kotlin.b.b(r7)     // Catch: java.lang.Throwable -> L5e
            goto L5e
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r4
        L1d:
            kotlin.b.b(r7)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            goto L36
        L21:
            kotlin.b.b(r7)
            pa2 r7 = defpackage.ow2.a     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$windowInfoTracker$1 r1 = new com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$windowInfoTracker$1     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            android.app.Activity r5 = r6.$activity     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r1.<init>(r5, r4)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r6.label = r3     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            java.lang.Object r7 = defpackage.ki1.S(r7, r1, r6)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            if (r7 != r0) goto L36
            goto L5d
        L36:
            nsb r7 = (defpackage.nsb) r7     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            android.app.Activity r1 = r6.$activity     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            androidx.window.layout.c r7 = (androidx.window.layout.c) r7     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            gr3 r1 = r7.a(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$1 r3 = new com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$1     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            kotlinx.coroutines.flow.j r5 = new kotlinx.coroutines.flow.j     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r5.<init>(r1, r3)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$2 r1 = new com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$2     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            r6.label = r2     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            java.lang.Object r6 = kotlinx.coroutines.flow.e.f(r5, r1, r6)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L5e
            if (r6 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
