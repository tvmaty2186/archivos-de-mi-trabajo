package com.crazymaple.eventtracking.internal;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.zg0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "", "", "retryCount", "", "retryIntervalMillis", "callTimeoutMillis", "Lkotlin/Function0;", "nanoTime", "Lkotlin/Function1;", "", "sleepNanos", "<init>", "(IJJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "attempt", "execute", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "I", "getRetryCount", "()I", "b", "J", "getRetryIntervalMillis", "()J", "c", "getCallTimeoutMillis", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UploadRetryPolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int retryCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long retryIntervalMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long callTimeoutMillis;
    public final Function0 d;
    public final Function1 e;

    /* JADX INFO: renamed from: com.crazymaple.eventtracking.internal.UploadRetryPolicy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    public UploadRetryPolicy(int i2, long j, long j2, @NotNull Function0<Long> function0, @NotNull Function1<? super Long, Unit> function1) {
        function0.getClass();
        function1.getClass();
        this.retryCount = i2;
        this.retryIntervalMillis = j;
        this.callTimeoutMillis = j2;
        this.d = function0;
        this.e = function1;
        if (i2 < 0) {
            zg0.p("retryCount must be non-negative");
            throw null;
        }
        if (j < 0) {
            zg0.p("retryIntervalMillis must be non-negative");
            throw null;
        }
        if (j2 > 0) {
            return;
        }
        zg0.p("callTimeoutMillis must be positive");
        throw null;
    }

    public static final /* synthetic */ long access$remainingNanos(UploadRetryPolicy uploadRetryPolicy, long j, IOException iOException) {
        return uploadRetryPolicy.a(iOException, j);
    }

    public final long a(IOException iOException, long j) throws InterruptedIOException {
        long jLongValue = j - ((Number) this.d.invoke()).longValue();
        if (jLongValue > 0) {
            return jLongValue;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("Upload call timed out");
        if (iOException == null) {
            throw interruptedIOException;
        }
        interruptedIOException.initCause(iOException);
        throw interruptedIOException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.io.IOException, java.lang.Throwable] */
    public final <T> T execute(@NotNull Function1<? super Function0<Long>, ? extends T> attempt) throws InterruptedIOException {
        attempt.getClass();
        long jLongValue = ((Number) this.d.invoke()).longValue();
        long j = this.callTimeoutMillis;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        final long nanos = timeUnit.toNanos(j) + jLongValue;
        long nanos2 = timeUnit.toNanos(this.retryIntervalMillis);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        int i2 = this.retryCount;
        ?? r11 = this;
        while (true) {
            r11.a((IOException) ref$ObjectRef.element, nanos);
            try {
                return (T) attempt.invoke(new Function0<Long>() { // from class: com.crazymaple.eventtracking.internal.UploadRetryPolicy.execute.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Long invoke() {
                        return Long.valueOf(UploadRetryPolicy.access$remainingNanos(UploadRetryPolicy.this, nanos, ref$ObjectRef.element));
                    }
                });
            } catch (IOException 
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                */
            /*
                this = this;
                r12.getClass()
                kotlin.jvm.functions.Function0 r0 = r11.d
                java.lang.Object r0 = r0.invoke()
                java.lang.Number r0 = (java.lang.Number) r0
                long r0 = r0.longValue()
                long r2 = r11.callTimeoutMillis
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r2 = r4.toNanos(r2)
                long r2 = r2 + r0
                long r0 = r11.retryIntervalMillis
                long r0 = r4.toNanos(r0)
                kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
                r4.<init>()
                int r5 = r11.retryCount
            L25:
                T r6 = r4.element
                java.io.IOException r6 = (java.io.IOException) r6
                r11.a(r6, r2)
                com.crazymaple.eventtracking.internal.UploadRetryPolicy$execute$1 r6 = new com.crazymaple.eventtracking.internal.UploadRetryPolicy$execute$1     // Catch: java.io.IOException -> L36
                r6.<init>()     // Catch: java.io.IOException -> L36
                java.lang.Object r11 = r12.invoke(r6)     // Catch: java.io.IOException -> L36
                return r11
            L36:
                r6 = move-exception
                r4.element = r6
                if (r5 == 0) goto L6c
                int r5 = r5 + (-1)
                long r7 = r11.a(r6, r2)
                long r7 = java.lang.Math.min(r0, r7)
                r9 = 0
                int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r9 <= 0) goto L68
                kotlin.jvm.functions.Function1 r9 = r11.e     // Catch: java.lang.InterruptedException -> L55
                java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.InterruptedException -> L55
                r9.invoke(r7)     // Catch: java.lang.InterruptedException -> L55
                goto L68
            L55:
                r11 = move-exception
                java.lang.Thread r12 = java.lang.Thread.currentThread()
                r12.interrupt()
                java.io.InterruptedIOException r12 = new java.io.InterruptedIOException
                java.lang.String r0 = "Upload retry was interrupted"
                r12.<init>(r0)
                r12.initCause(r11)
                throw r12
            L68:
                r11.a(r6, r2)
                goto L25
            L6c:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.eventtracking.internal.UploadRetryPolicy.execute(kotlin.jvm.functions.Function1):java.lang.Object");
        }

        public final long getCallTimeoutMillis() {
            return this.callTimeoutMillis;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public final long getRetryIntervalMillis() {
            return this.retryIntervalMillis;
        }

        public UploadRetryPolicy() {
            this(0, 0L, 0L, null, null, 31, null);
        }

        public /* synthetic */ UploadRetryPolicy(int i2, long j, long j2, Function0 function0, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 1500L : j, (i3 & 4) != 0 ? 15000L : j2, (i3 & 8) != 0 ? AnonymousClass1.INSTANCE : function0, (i3 & 16) != 0 ? new Function1<Long, Unit>() { // from class: com.crazymaple.eventtracking.internal.UploadRetryPolicy.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
                    invoke(((Number) obj).longValue());
                    return Unit.a;
                }

                public final void invoke(long j3) throws InterruptedException {
                    TimeUnit.NANOSECONDS.sleep(j3);
                }
            } : function1);
        }
    }
