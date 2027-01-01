package net;

import defpackage.ds5;
import defpackage.rs7;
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
@DebugMetadata(c = "net.VictorApiUtils$addPlayListCollect$job$2", f = "VictorApiUtils.kt", i = {1, 1}, l = {248, 474}, m = "invokeSuspend", n = {"collectResult", "$i$f$runOnMain"}, nl = {252, 477}, s = {"L$0", "I$0"}, v = 2)
final class VictorApiUtils$addPlayListCollect$job$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ds5 $lifecycle;
    final /* synthetic */ rs7 $params;
    final /* synthetic */ String $playListId;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VictorApiUtils$addPlayListCollect$job$2(rs7 rs7Var, String str, ds5 ds5Var, Continuation<? super VictorApiUtils$addPlayListCollect$job$2> continuation) {
        super(2, continuation);
        this.$params = rs7Var;
        this.$playListId = str;
        this.$lifecycle = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VictorApiUtils$addPlayListCollect$job$2(this.$params, this.$playListId, this.$lifecycle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VictorApiUtils$addPlayListCollect$job$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (defpackage.ki1.S(r5, r6, r12) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r12 = r12.L$0
            l2b r12 = (defpackage.l2b) r12
            kotlin.b.b(r13)
            goto L6b
        L17:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L1d:
            kotlin.b.b(r13)
            goto L35
        L21:
            kotlin.b.b(r13)
            rs7 r13 = r12.$params
            boolean r13 = r13.a
            java.lang.String r1 = r12.$playListId
            r12.label = r4
            net.a r4 = net.a.a
            java.lang.Object r13 = net.a.a(r4, r13, r1, r12)
            if (r13 != r0) goto L35
            goto L6a
        L35:
            l2b r13 = (defpackage.l2b) r13
            com.newleaf.app.android.victor.report.kissreport.c r4 = defpackage.lt8.a
            rs7 r1 = r12.$params
            boolean r5 = r1.a
            java.lang.String r6 = r1.c
            java.lang.String r7 = r1.d
            java.lang.String r8 = r12.$playListId
            int r9 = r1.e
            java.lang.String r10 = r1.f
            java.lang.String r11 = r1.g
            r4.H(r5, r6, r7, r8, r9, r10, r11)
            rs7 r1 = r12.$params
            ds5 r4 = r12.$lifecycle
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            net.VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1 r6 = new net.VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r1, r4, r13)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r12.L$0 = r13
            r13 = 0
            r12.I$0 = r13
            r12.label = r3
            java.lang.Object r12 = defpackage.ki1.S(r5, r6, r12)
            if (r12 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: net.VictorApiUtils$addPlayListCollect$job$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
