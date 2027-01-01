package io.ktor.client.plugins.sse;

import defpackage.ws1;
import defpackage.zi1;
import io.ktor.client.statement.HttpStatement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", f = "builders.kt", i = {0, 1, 1}, l = {1121, 1124, 1136, 1136}, m = "invokeSuspend", n = {"this_$iv", "this_$iv", "response$iv"}, s = {"L$0", "L$0", "L$2"})
public final class BuildersKt$processSession$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ zi1 $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$processSession$2(HttpStatement httpStatement, zi1 zi1Var, Continuation<? super BuildersKt$processSession$2> continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = zi1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuildersKt$processSession$2(this.$statement, this.$sessionDeferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BuildersKt$processSession$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 4
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L52
            if (r1 == r3) goto L45
            r3 = 2
            if (r1 == r3) goto L30
            r0 = 3
            if (r1 == r0) goto L27
            if (r1 == r2) goto L1b
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r4
        L1b:
            java.lang.Object r0 = r5.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.b.b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            goto L82
        L23:
            r6 = move-exception
            goto L8a
        L25:
            r6 = move-exception
            goto L83
        L27:
            java.lang.Object r0 = r5.L$0
            kotlin.Unit r0 = (kotlin.Unit) r0
            kotlin.b.b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            goto L9d
        L30:
            java.lang.Object r1 = r5.L$2
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
            java.lang.Object r3 = r5.L$1
            zi1 r3 = (defpackage.zi1) r3
            java.lang.Object r3 = r5.L$0
            io.ktor.client.statement.HttpStatement r3 = (io.ktor.client.statement.HttpStatement) r3
            kotlin.b.b(r6)     // Catch: java.lang.Throwable -> L43
            kotlin.jvm.internal.Intrinsics.g()     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L43:
            r6 = move-exception
            goto L72
        L45:
            java.lang.Object r1 = r5.L$1
            zi1 r1 = (defpackage.zi1) r1
            java.lang.Object r1 = r5.L$0
            io.ktor.client.statement.HttpStatement r1 = (io.ktor.client.statement.HttpStatement) r1
            kotlin.b.b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r3 = r1
            goto L68
        L52:
            kotlin.b.b(r6)
            io.ktor.client.statement.HttpStatement r6 = r5.$statement     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            zi1 r1 = r5.$sessionDeferred     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.label = r3     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            java.lang.Object r1 = r6.c(r5)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            if (r1 != r0) goto L66
            goto L80
        L66:
            r3 = r6
            r6 = r1
        L68:
            r1 = r6
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r1.getA()     // Catch: java.lang.Throwable -> L43
            kotlin.jvm.internal.Intrinsics.g()     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L72:
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$1 = r4     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$2 = r4     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.label = r2     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            java.lang.Object r1 = r3.a(r1, r5)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            if (r1 != r0) goto L81
        L80:
            return r0
        L81:
            r0 = r6
        L82:
            throw r0     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
        L83:
            java.lang.Throwable r6 = io.ktor.client.utils.ExceptionUtilsJvmKt.a(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            throw r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
        L88:
            r6 = move-exception
            goto L96
        L8a:
            zi1 r5 = r5.$sessionDeferred
            io.ktor.client.plugins.sse.SSEClientException r6 = io.ktor.client.plugins.sse.BuildersKt.a(r4, r6)
            aj1 r5 = (defpackage.aj1) r5
            r5.x0(r6)
            goto L9d
        L96:
            zi1 r5 = r5.$sessionDeferred
            kotlinx.coroutines.d r5 = (kotlinx.coroutines.d) r5
            r5.E(r6)
        L9d:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt$processSession$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
