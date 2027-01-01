package kotlinx.coroutines;

import defpackage.nb9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnb9;", "Lxh5;", "", "<anonymous>", "(Lnb9;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {1003, 1005}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<nb9, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(d dVar, Continuation<? super JobSupport$children$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, continuation);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(nb9 nb9Var, Continuation<? super Unit> continuation) {
        return ((JobSupport$children$1) create(nb9Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0068 -> B:27:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007b -> B:27:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L29
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1e
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.internal.a r1 = (kotlinx.coroutines.internal.a) r1
            java.lang.Object r3 = r5.L$1
            z57 r3 = (defpackage.z57) r3
            java.lang.Object r4 = r5.L$0
            nb9 r4 = (defpackage.nb9) r4
            kotlin.b.b(r6)
            goto L7e
        L1e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L25:
            kotlin.b.b(r6)
            goto L83
        L29:
            kotlin.b.b(r6)
            java.lang.Object r6 = r5.L$0
            nb9 r6 = (defpackage.nb9) r6
            kotlinx.coroutines.d r1 = r5.this$0
            java.lang.Object r1 = r1.V()
            boolean r4 = r1 instanceof defpackage.d61
            if (r4 == 0) goto L47
            d61 r1 = (defpackage.d61) r1
            kotlinx.coroutines.d r1 = r1.f2592h
            r5.label = r3
            java.lang.Object r5 = r6.b(r1, r5)
            if (r5 != r0) goto L83
            goto L7d
        L47:
            boolean r3 = r1 instanceof defpackage.yw4
            if (r3 == 0) goto L83
            yw4 r1 = (defpackage.yw4) r1
            z57 r1 = r1.b()
            if (r1 == 0) goto L83
            java.lang.Object r3 = r1.i()
            r3.getClass()
            kotlinx.coroutines.internal.a r3 = (kotlinx.coroutines.internal.a) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L60:
            boolean r6 = r1.equals(r3)
            if (r6 != 0) goto L83
            boolean r6 = r1 instanceof defpackage.d61
            if (r6 == 0) goto L7e
            r6 = r1
            d61 r6 = (defpackage.d61) r6
            kotlinx.coroutines.d r6 = r6.f2592h
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            java.lang.Object r6 = r4.b(r6, r5)
            if (r6 != r0) goto L7e
        L7d:
            return r0
        L7e:
            kotlinx.coroutines.internal.a r1 = r1.j()
            goto L60
        L83:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
