package com.moloco.sdk.internal.error.crash;

import com.facebook.d;
import com.moloco.sdk.acm.recorder.c;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.m55;
import defpackage.my5;
import defpackage.ws1;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final d a;
    public Thread.UncaughtExceptionHandler b;

    public b(d dVar) {
        this.a = dVar;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.error.crash.CrashDetectorServiceImpl$register$2", f = "CrashDetectorService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static final void a(b bVar, Thread thread, Throwable th) {
            d dVar = bVar.a;
            th.getClass();
            Iterator it = ((List) dVar.b).iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "CrashHandlerService", "App Crashed", null, false, 12, null);
                    break;
                }
                ((com.moloco.sdk.internal.error.crash.filters.a) it.next()).getClass();
                StackTraceElement[] stackTrace = th.getStackTrace();
                stackTrace.getClass();
                int length = stackTrace.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        String className = stackTrace[i2].getClassName();
                        className.getClass();
                        if (StringsKt.M(className, "com.moloco.sdk", false)) {
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoSDKExceptionFilter", "SDK detected in stacktrace", null, false, 12, null);
                        } else {
                            i2++;
                        }
                    } else {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            StackTraceElement[] stackTrace2 = cause.getStackTrace();
                            stackTrace2.getClass();
                            int length2 = stackTrace2.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length2) {
                                    String className2 = stackTrace2[i3].getClassName();
                                    className2.getClass();
                                    if (StringsKt.M(className2, "com.moloco.sdk", false)) {
                                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoSDKExceptionFilter", "SDK detected in stacktrace", null, false, 12, null);
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    ((c) dVar.c).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CrashDetected.c()));
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "ErrorReportingApi", "SDK Crashed", th, false, 8, null);
                    break loop0;
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = bVar.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                System.exit(2);
                my5.h("System.exit returned normally, while it was supposed to halt JVM.");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            b bVar = b.this;
            if (bVar.b == null) {
                bVar.b = Thread.getDefaultUncaughtExceptionHandler();
                final b bVar2 = b.this;
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.moloco.sdk.internal.error.crash.a
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        b.a.a(bVar2, thread, th);
                    }
                });
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }
    }
}
