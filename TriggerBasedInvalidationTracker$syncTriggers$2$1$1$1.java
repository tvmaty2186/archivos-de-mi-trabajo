package androidx.room;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.fia;
import defpackage.gia;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lfia;", "", "<anonymous>", "(Lfia;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", f = "InvalidationTracker.kt", i = {0, 0, 1, 1}, l = {Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv", "$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$0", "L$0", "I$0"})
public final class TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 extends SuspendLambda implements Function2<fia, Continuation<? super Unit>, Object> {
    final /* synthetic */ gia $connection;
    final /* synthetic */ ObservedTableStates$ObserveOp[] $tablesToSync;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr, k kVar, gia giaVar, Continuation<? super TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1> continuation) {
        super(2, continuation);
        this.$tablesToSync = observedTableStates$ObserveOpArr;
        this.this$0 = kVar;
        this.$connection = giaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(this.$tablesToSync, this.this$0, this.$connection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(fia fiaVar, Continuation<? super Unit> continuation) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1) create(fiaVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:27:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto Lf
            if (r1 != r3) goto L25
        Lf:
            int r1 = r12.I$2
            int r5 = r12.I$1
            int r6 = r12.I$0
            java.lang.Object r7 = r12.L$2
            gia r7 = (defpackage.gia) r7
            java.lang.Object r8 = r12.L$1
            androidx.room.k r8 = (androidx.room.k) r8
            java.lang.Object r9 = r12.L$0
            androidx.room.ObservedTableStates$ObserveOp[] r9 = (androidx.room.ObservedTableStates$ObserveOp[]) r9
            kotlin.b.b(r13)
            goto L67
        L25:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L2b:
            kotlin.b.b(r13)
            androidx.room.ObservedTableStates$ObserveOp[] r13 = r12.$tablesToSync
            androidx.room.k r1 = r12.this$0
            gia r5 = r12.$connection
            int r6 = r13.length
            r7 = 0
            r9 = r13
            r8 = r1
            r13 = r5
            r1 = r6
            r5 = r7
        L3b:
            if (r5 >= r1) goto L86
            r6 = r9[r5]
            int r10 = r7 + 1
            int[] r11 = androidx.room.j.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r11[r6]
            if (r6 == r4) goto L83
            if (r6 == r3) goto L6e
            r11 = 3
            if (r6 != r11) goto L6a
            r12.L$0 = r9
            r12.L$1 = r8
            r12.L$2 = r13
            r12.I$0 = r10
            r12.I$1 = r5
            r12.I$2 = r1
            r12.label = r3
            java.lang.Object r6 = androidx.room.k.d(r8, r13, r7, r12)
            if (r6 != r0) goto L65
            goto L82
        L65:
            r7 = r13
            r6 = r10
        L67:
            r13 = r7
            r7 = r6
            goto L84
        L6a:
            defpackage.l2c.g()
            return r2
        L6e:
            r12.L$0 = r9
            r12.L$1 = r8
            r12.L$2 = r13
            r12.I$0 = r10
            r12.I$1 = r5
            r12.I$2 = r1
            r12.label = r4
            java.lang.Object r6 = androidx.room.k.c(r8, r13, r7, r12)
            if (r6 != r0) goto L65
        L82:
            return r0
        L83:
            r7 = r10
        L84:
            int r5 = r5 + r4
            goto L3b
        L86:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
