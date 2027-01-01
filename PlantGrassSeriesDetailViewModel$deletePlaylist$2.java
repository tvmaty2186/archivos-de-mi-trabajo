package com.newleaf.app.android.victor.hall.plantgrass;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailViewModel$deletePlaylist$2", f = "PlantGrassSeriesDetailViewModel.kt", i = {1, 1, 1}, l = {146, 239}, m = "invokeSuspend", n = {"resp", "deletedPlayListId", "$i$f$runOnMain"}, nl = {147, 242}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class PlantGrassSeriesDetailViewModel$deletePlaylist$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlantGrassSeriesDetailViewModel$deletePlaylist$2(b bVar, Continuation<? super PlantGrassSeriesDetailViewModel$deletePlaylist$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlantGrassSeriesDetailViewModel$deletePlaylist$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlantGrassSeriesDetailViewModel$deletePlaylist$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r7.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L80
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L21:
            kotlin.b.b(r8)
            goto L39
        L25:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            com.newleaf.app.android.victor.hall.plantgrass.b r1 = r7.this$0
            java.lang.String r1 = r1.m
            r7.label = r4
            java.lang.Object r8 = r8.E1(r1, r7)
            if (r8 != r0) goto L39
            goto L7f
        L39:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            if (r8 == 0) goto L83
            boolean r1 = r8.isResponceOk()
            if (r1 != r4) goto L83
            T r1 = r8.data
            com.newleaf.app.android.victor.profile.ugcPlayList.bean.DeletePlaylistResp r1 = (com.newleaf.app.android.victor.profile.ugcPlayList.bean.DeletePlaylistResp) r1
            if (r1 == 0) goto L4e
            java.lang.String r1 = r1.getPlaylistId()
            goto L4f
        L4e:
            r1 = r3
        L4f:
            if (r1 != 0) goto L53
            java.lang.String r1 = ""
        L53:
            com.newleaf.app.android.victor.hall.plantgrass.b r4 = r7.this$0
            boolean r5 = kotlin.text.StringsKt.V(r1)
            if (r5 == 0) goto L5d
            java.lang.String r1 = r4.m
        L5d:
            com.newleaf.app.android.victor.hall.plantgrass.b r4 = r7.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailViewModel$deletePlaylist$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailViewModel$deletePlaylist$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r3, r4, r1)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r2
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L80
        L7f:
            return r0
        L80:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L83:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            if (r8 == 0) goto L89
            java.lang.String r3 = r8.msg
        L89:
            r2 = r3
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailViewModel$deletePlaylist$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
