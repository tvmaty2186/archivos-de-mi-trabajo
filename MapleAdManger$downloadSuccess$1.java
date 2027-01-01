package com.newleaf.app.android.victor.ad.mapleAd;

import com.newleaf.app.android.victor.database.MapleAdEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1", f = "MapleAdManger.kt", i = {}, l = {225, 225}, m = "invokeSuspend", n = {}, nl = {228, 229}, s = {}, v = 2)
final class MapleAdManger$downloadSuccess$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapleAdEntity $entity;
    final /* synthetic */ Function0<Unit> $onCompleted;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1", f = "MapleAdManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onCompleted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onCompleted = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onCompleted, continuation);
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
            b.b(obj);
            this.$onCompleted.invoke();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapleAdManger$downloadSuccess$1(MapleAdEntity mapleAdEntity, Function0<Unit> function0, Continuation<? super MapleAdManger$downloadSuccess$1> continuation) {
        super(2, continuation);
        this.$entity = mapleAdEntity;
        this.$onCompleted = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapleAdManger$downloadSuccess$1(this.$entity, this.$onCompleted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MapleAdManger$downloadSuccess$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0082, code lost:
    
        if (defpackage.ki1.S(r0, r4, r35) == r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a4, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws java.lang.Throwable {
        /*
            r35 = this;
            r1 = r35
            java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L24
            if (r0 == r5) goto L20
            if (r0 == r4) goto L17
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L17:
            java.lang.Object r0 = r1.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.b.b(r36)
            goto La5
        L20:
            kotlin.b.b(r36)
            goto L85
        L24:
            kotlin.b.b(r36)
            com.newleaf.app.android.victor.database.MapleAdRepository$Companion r0 = com.newleaf.app.android.victor.database.MapleAdRepository.INSTANCE     // Catch: java.lang.Throwable -> L88
            com.newleaf.app.android.victor.database.MapleAdRepository r0 = r0.getInstance()     // Catch: java.lang.Throwable -> L88
            com.newleaf.app.android.victor.database.MapleAdEntity r6 = r1.$entity     // Catch: java.lang.Throwable -> L88
            r0.insert(r6)     // Catch: java.lang.Throwable -> L88
            com.newleaf.app.android.victor.report.kissreport.c r7 = defpackage.lt8.a     // Catch: java.lang.Throwable -> L88
            java.lang.String r8 = "preload"
            java.lang.String r20 = "rs_ad"
            com.newleaf.app.android.victor.database.MapleAdEntity r0 = r1.$entity     // Catch: java.lang.Throwable -> L88
            java.lang.String r21 = r0.getId()     // Catch: java.lang.Throwable -> L88
            r33 = 0
            r34 = 67096574(0x3ffcffe, float:1.5035306E-36)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            com.newleaf.app.android.victor.report.kissreport.c.n1(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)     // Catch: java.lang.Throwable -> L88
            a67 r0 = defpackage.a67.a
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            kotlin.coroutines.CoroutineContext r0 = r0.plus(r4)
            com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1 r4 = new com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r1.$onCompleted
            r4.<init>(r6, r3)
            r1.label = r5
            java.lang.Object r0 = defpackage.ki1.S(r0, r4, r1)
            if (r0 != r2) goto L85
            goto La4
        L85:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L88:
            r0 = move-exception
            a67 r5 = defpackage.a67.a
            pa2 r6 = defpackage.ow2.a
            yg4 r6 = defpackage.b46.a
            kotlin.coroutines.CoroutineContext r5 = r5.plus(r6)
            com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1 r6 = new com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1$1
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r1.$onCompleted
            r6.<init>(r7, r3)
            r1.L$0 = r0
            r1.label = r4
            java.lang.Object r1 = defpackage.ki1.S(r5, r6, r1)
            if (r1 != r2) goto La5
        La4:
            return r2
        La5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downloadSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
