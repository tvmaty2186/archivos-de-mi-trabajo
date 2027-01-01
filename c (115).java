package com.moloco.sdk.acm.services;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.oz;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static final Lazy a = kotlin.a.b(new com.facebook.imageformat.d(4));
    public static final String b;
    public static final ArrayList c;
    public static final boolean d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.acm.services.ApplicationLifecycleTrackerImpl", f = "ApplicationLifecycleTracker.kt", i = {}, l = {40}, m = "startObserving", n = {}, s = {})
    public final class a extends ContinuationImpl {
        public /* synthetic */ Object a;
        public final /* synthetic */ com.moloco.sdk.acm.services.b b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.moloco.sdk.acm.services.b bVar, Continuation<? super a> continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.a(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.acm.services.ApplicationLifecycleTrackerImpl$startObserving$2", f = "ApplicationLifecycleTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.acm.services.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.moloco.sdk.acm.services.b bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.b.c.compareAndSet(false, true)) {
                Lazy lazy = c.a;
                c.b("ApplicationLifecycleObserver", "Start observing application lifecycle events");
                com.moloco.sdk.acm.services.b bVar = this.b;
                bVar.a.a(bVar.b);
            }
            return Unit.a;
        }
    }

    static {
        String processName = "unknown";
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                processName = Application.getProcessName();
            } catch (Throwable unused) {
            }
        }
        b = processName;
        c = new ArrayList();
        String str = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "debug.moloco.enable_logs");
            objInvoke.getClass();
            String str2 = (String) objInvoke;
            try {
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
        d = Boolean.parseBoolean(str);
    }

    public static String a(String str) {
        try {
            return "[" + e() + "] " + str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static void b(String str, String str2) {
        if (d) {
            d(f(str), a(str2));
        }
    }

    public static void c(String str, String str2, Exception exc, int i2) {
        if ((i2 & 4) != 0) {
            exc = null;
        }
        str.getClass();
        if (d) {
            String strF = f(str);
            String strA = a(str2);
            Log.e(strF, strA, exc);
            d(strF, strA);
        }
    }

    public static void d(String str, String str2) {
        ws1 ws1Var = (ws1) a.getValue();
        if (ws1Var != null) {
            ki1.C(ws1Var, null, null, new e$b(str, str2, null), 3);
        }
    }

    public static String e() throws ClassNotFoundException {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace.getClass();
        int length = stackTrace.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                stackTraceElement = (StackTraceElement) oz.x(stackTrace);
                break;
            }
            stackTraceElement = stackTrace[i2];
            if (!Intrinsics.b(stackTraceElement.getClassName(), c.class.getCanonicalName())) {
                break;
            }
            i2++;
        }
        String className = stackTraceElement.getClassName();
        stackTraceElement.getMethodName();
        Class<?> cls = Class.forName(className);
        cls.isAnonymousClass();
        cls.getDeclaredMethods();
        String methodName = stackTraceElement.getMethodName();
        if (Intrinsics.b(methodName, "invokeSuspend")) {
            String className2 = stackTraceElement.getClassName();
            className2.getClass();
            methodName = StringsKt.p0(StringsKt.b0(className2, "$1"), "$");
        }
        methodName.getClass();
        return methodName;
    }

    public static String f(String str) {
        return kotlin.text.d.y(str, "ACM", false) ? str : "ACM".concat(str);
    }

    public static void g(int i2, String str, String str2) {
        if (d) {
            d(f(str), a(str2));
        }
    }

    public static void h(String str, String str2) {
        if (d) {
            String strF = f(str);
            String strA = a(str2);
            Log.i(strF, strA);
            d(strF, strA);
        }
    }
}
