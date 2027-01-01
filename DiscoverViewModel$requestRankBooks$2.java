package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.os.Parcelable;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestRankBooks$2", f = "DiscoverViewModel.kt", i = {1, 1}, l = {554, 583}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {560, 586}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverViewModel$requestRankBooks$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $shelfId;
    final /* synthetic */ Function2<List<HallBookBean>, Parcelable, Unit> $successCallback;
    final /* synthetic */ String $tabName;
    final /* synthetic */ int $timeFilter;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverViewModel$requestRankBooks$2(int i2, String str, int i3, c cVar, Function2<? super List<HallBookBean>, ? super Parcelable, Unit> function2, Continuation<? super DiscoverViewModel$requestRankBooks$2> continuation) {
        super(2, continuation);
        this.$shelfId = i2;
        this.$tabName = str;
        this.$timeFilter = i3;
        this.this$0 = cVar;
        this.$successCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverViewModel$requestRankBooks$2(this.$shelfId, this.$tabName, this.$timeFilter, this.this$0, this.$successCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverViewModel$requestRankBooks$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (defpackage.ki1.S(r11, r3, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L5e
        L16:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L1d:
            kotlin.b.b(r11)
            goto L37
        L21:
            kotlin.b.b(r11)
            n3b r11 = defpackage.qp.c()
            int r1 = r10.$shelfId
            java.lang.String r4 = r10.$tabName
            int r5 = r10.$timeFilter
            r10.label = r3
            java.lang.Object r11 = r11.t1(r1, r4, r5, r10)
            if (r11 != r0) goto L37
            goto L5d
        L37:
            r5 = r11
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            com.newleaf.app.android.victor.hall.discover.viewmodel.c r6 = r10.this$0
            int r7 = r10.$shelfId
            java.lang.String r8 = r10.$tabName
            kotlin.jvm.functions.Function2<java.util.List<com.newleaf.app.android.victor.hall.bean.HallBookBean>, android.os.Parcelable, kotlin.Unit> r9 = r10.$successCallback
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1 r3 = new com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r10.L$0 = r1
            r1 = 0
            r10.I$0 = r1
            r10.label = r2
            java.lang.Object r10 = defpackage.ki1.S(r11, r3, r10)
            if (r10 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestRankBooks$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
