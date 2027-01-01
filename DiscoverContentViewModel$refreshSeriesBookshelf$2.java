package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import defpackage.pd9;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$refreshSeriesBookshelf$2", f = "DiscoverContentViewModel.kt", i = {1, 1, 1, 1}, l = {999, 1052}, m = "invokeSuspend", n = {"ret", "data", "updated", "$i$f$runOnMain"}, nl = {1000, 1055}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class DiscoverContentViewModel$refreshSeriesBookshelf$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ pd9 $shelf;
    final /* synthetic */ long $version;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$refreshSeriesBookshelf$2(pd9 pd9Var, c cVar, long j, Continuation<? super DiscoverContentViewModel$refreshSeriesBookshelf$2> continuation) {
        super(2, continuation);
        this.$shelf = pd9Var;
        this.this$0 = cVar;
        this.$version = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$refreshSeriesBookshelf$2(this.$shelf, this.this$0, this.$version, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$refreshSeriesBookshelf$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (defpackage.ki1.S(r2, r4, r11) == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 != r3) goto L20
            java.lang.Object r0 = r11.L$2
            pd9 r0 = (defpackage.pd9) r0
            java.lang.Object r0 = r11.L$1
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r0 = (com.newleaf.app.android.victor.hall.bean.HallBookShelf) r0
            java.lang.Object r11 = r11.L$0
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            kotlin.b.b(r12)
            goto Lb6
        L20:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L26:
            kotlin.b.b(r12)
            goto L41
        L2a:
            kotlin.b.b(r12)
            n3b r12 = defpackage.qp.c()
            pd9 r1 = r11.$shelf
            int r5 = r1.b
            int r1 = r1.c
            r11.label = r4
            java.lang.Object r12 = r12.M1(r5, r1, r11)
            if (r12 != r0) goto L41
            goto Lb5
        L41:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            boolean r1 = r12.isResponceOk()
            if (r1 == 0) goto Lb9
            T r1 = r12.data
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r1 = (com.newleaf.app.android.victor.hall.bean.HallBookShelf) r1
            if (r1 == 0) goto L87
            int r4 = r1.getBs_id()
            if (r4 > 0) goto L56
            goto L87
        L56:
            int r4 = r1.getBs_id()
            pd9 r5 = r11.$shelf
            int r5 = r5.b
            if (r4 != r5) goto L81
            java.util.ArrayList r4 = r1.getBooks()
            if (r4 == 0) goto L81
            pd9 r4 = r11.$shelf
            int r4 = r4.c
            r1.setTabId(r4)
            pd9 r4 = r11.$shelf
            int r5 = r4.f3875h
            int r4 = r4.d
            pd9 r4 = defpackage.iw6.y(r5, r4, r1)
            if (r4 == 0) goto L7b
            r10 = r4
            goto L88
        L7b:
            java.lang.String r11 = "refreshSeriesBookshelf missing released season"
            defpackage.ho3.h(r11)
            return r2
        L81:
            java.lang.String r11 = "refreshSeriesBookshelf invalid shelf data"
            defpackage.ho3.h(r11)
            return r2
        L87:
            r10 = r2
        L88:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c r6 = r11.this$0
            pd9 r7 = r11.$shelf
            long r8 = r11.$version
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1
            r5 = 0
            r4.<init>(r5, r6, r7, r8, r10)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$0 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r11.L$2 = r12
            r12 = 0
            r11.I$0 = r12
            r11.label = r3
            java.lang.Object r11 = defpackage.ki1.S(r2, r4, r11)
            if (r11 != r0) goto Lb6
        Lb5:
            return r0
        Lb6:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        Lb9:
            java.lang.String r11 = "refreshSeriesBookshelf error"
            defpackage.ho3.h(r11)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$refreshSeriesBookshelf$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
