package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "Lkotlinx/coroutines/flow/SharingCommand;", "", "count", "", "<anonymous>", "(Lir3;I)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {174, 176, 178, 179, 181}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements u44 {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(e0 e0Var, Continuation<? super StartedWhileSubscribed$command$1> continuation) {
        super(3, continuation);
        this.this$0 = e0Var;
    }

    public final Object invoke(ir3 ir3Var, int i2, Continuation<? super Unit> continuation) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.this$0, continuation);
        startedWhileSubscribed$command$1.L$0 = ir3Var;
        startedWhileSubscribed$command$1.I$0 = i2;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[PHI: r1
      0x0079: PHI (r1v4 ir3) = (r1v3 ir3), (r1v9 ir3) binds: [B:27:0x0076, B:13:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[PHI: r1
      0x0088: PHI (r1v5 ir3) = (r1v3 ir3), (r1v4 ir3), (r1v11 ir3) binds: [B:25:0x006a, B:30:0x0085, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r1.emit(r11, r10) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        if (r1.emit(r11, r10) == r0) goto L34;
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
            r2 = 0
            r3 = 0
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r1 == 0) goto L3d
            if (r1 == r9) goto L39
            if (r1 == r8) goto L31
            if (r1 == r7) goto L29
            if (r1 == r6) goto L21
            if (r1 != r5) goto L1b
            goto L39
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L21:
            java.lang.Object r1 = r10.L$0
            ir3 r1 = (defpackage.ir3) r1
            kotlin.b.b(r11)
            goto L88
        L29:
            java.lang.Object r1 = r10.L$0
            ir3 r1 = (defpackage.ir3) r1
            kotlin.b.b(r11)
            goto L79
        L31:
            java.lang.Object r1 = r10.L$0
            ir3 r1 = (defpackage.ir3) r1
            kotlin.b.b(r11)
            goto L64
        L39:
            kotlin.b.b(r11)
            goto L95
        L3d:
            kotlin.b.b(r11)
            java.lang.Object r11 = r10.L$0
            r1 = r11
            ir3 r1 = (defpackage.ir3) r1
            int r11 = r10.I$0
            if (r11 <= 0) goto L54
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.START
            r10.label = r9
            java.lang.Object r10 = r1.emit(r11, r10)
            if (r10 != r0) goto L95
            goto L94
        L54:
            kotlinx.coroutines.flow.e0 r11 = r10.this$0
            r11.getClass()
            r10.L$0 = r1
            r10.label = r8
            java.lang.Object r11 = defpackage.l8c.e(r3, r10)
            if (r11 != r0) goto L64
            goto L94
        L64:
            kotlinx.coroutines.flow.e0 r11 = r10.this$0
            long r8 = r11.a
            int r11 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r11 <= 0) goto L88
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.STOP
            r10.L$0 = r1
            r10.label = r7
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L79
            goto L94
        L79:
            kotlinx.coroutines.flow.e0 r11 = r10.this$0
            long r3 = r11.a
            r10.L$0 = r1
            r10.label = r6
            java.lang.Object r11 = defpackage.l8c.e(r3, r10)
            if (r11 != r0) goto L88
            goto L94
        L88:
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
            r10.L$0 = r2
            r10.label = r5
            java.lang.Object r10 = r1.emit(r11, r10)
            if (r10 != r0) goto L95
        L94:
            return r0
        L95:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((ir3) obj, ((Number) obj2).intValue(), (Continuation<? super Unit>) obj3);
    }
}
