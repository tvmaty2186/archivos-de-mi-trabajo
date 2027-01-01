package androidx.compose.ui.platform;

import defpackage.m41;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", i = {0}, l = {63}, m = "invokeSuspend", n = {"$this$consume$iv$iv"}, s = {"L$0"})
final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ m41 $channel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(m41 m41Var, Continuation<? super GlobalSnapshotManager$ensureStarted$1> continuation) {
        super(2, continuation);
        this.$channel = m41Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GlobalSnapshotManager$ensureStarted$1(this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((GlobalSnapshotManager$ensureStarted$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:6:0x0014, B:17:0x0037, B:19:0x003f, B:20:0x0047, B:28:0x005f, B:14:0x002a, B:30:0x0062, B:31:0x0066, B:32:0x0067, B:13:0x0025, B:21:0x0048, B:23:0x0055), top: B:39:0x0008, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #1 {, blocks: (B:21:0x0048, B:23:0x0055), top: B:41:0x0048, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:6:0x0014, B:17:0x0037, B:19:0x003f, B:20:0x0047, B:28:0x005f, B:14:0x002a, B:30:0x0062, B:31:0x0066, B:32:0x0067, B:13:0x0025, B:21:0x0048, B:23:0x0055), top: B:39:0x0008, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0034 -> B:17:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 != r3) goto L1a
            java.lang.Object r1 = r7.L$1
            et0 r1 = (defpackage.et0) r1
            java.lang.Object r4 = r7.L$0
            m41 r4 = (defpackage.m41) r4
            kotlin.b.b(r8)     // Catch: java.lang.Throwable -> L18
            goto L37
        L18:
            r7 = move-exception
            goto L6e
        L1a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L20:
            kotlin.b.b(r8)
            m41 r4 = r7.$channel
            et0 r8 = r4.iterator()     // Catch: java.lang.Throwable -> L18
            r1 = r8
        L2a:
            r7.L$0 = r4     // Catch: java.lang.Throwable -> L18
            r7.L$1 = r1     // Catch: java.lang.Throwable -> L18
            r7.label = r3     // Catch: java.lang.Throwable -> L18
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L18
            if (r8 != r0) goto L37
            return r0
        L37:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L18
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L18
            if (r8 == 0) goto L68
            java.lang.Object r8 = r1.d()     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Throwable -> L18
            java.lang.Object r8 = androidx.compose.runtime.snapshots.c.c     // Catch: java.lang.Throwable -> L18
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L18
            java.util.concurrent.atomic.AtomicReference r5 = androidx.compose.runtime.snapshots.c.j     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L5d
            androidx.compose.runtime.snapshots.a r5 = (androidx.compose.runtime.snapshots.a) r5     // Catch: java.lang.Throwable -> L5d
            ur6 r5 = r5.f4580h     // Catch: java.lang.Throwable -> L5d
            r6 = 0
            if (r5 == 0) goto L5f
            boolean r5 = r5.c()     // Catch: java.lang.Throwable -> L5d
            if (r5 != r3) goto L5f
            r6 = r3
            goto L5f
        L5d:
            r7 = move-exception
            goto L66
        L5f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L18
            if (r6 == 0) goto L2a
            androidx.compose.runtime.snapshots.c.a()     // Catch: java.lang.Throwable -> L18
            goto L2a
        L66:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L18
            throw r7     // Catch: java.lang.Throwable -> L18
        L68:
            r4.h(r2)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L6e:
            throw r7     // Catch: java.lang.Throwable -> L6f
        L6f:
            r8 = move-exception
            defpackage.xz8.e(r4, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
