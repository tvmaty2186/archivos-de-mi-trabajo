package io.adjoe.utils;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.iy;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00124\u0010\n\u001a0\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0004j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005`\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/adjoe/utils/UncaughtExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "Lkotlin/Function1;", "Lkotlin/Pair;", "Ljava/lang/Thread;", "", "", "Lio/adjoe/utils/Action;", "onError", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "register", "()V", "unregister", "t", "e", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final Function1 b;
    public volatile Thread.UncaughtExceptionHandler c;
    public volatile boolean d;

    public UncaughtExceptionHandler(@NotNull String str, @NotNull Function1<? super Pair<? extends Thread, ? extends Throwable>, Unit> function1) {
        str.getClass();
        function1.getClass();
        this.a = str;
        this.b = function1;
    }

    public final boolean a(Throwable th) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        iy iyVar = new iy();
        iyVar.addLast(th);
        while (true) {
            if (iyVar.isEmpty()) {
                return false;
            }
            Throwable th2 = (Throwable) iyVar.removeFirst();
            if (setNewSetFromMap.add(th2)) {
                StackTraceElement[] stackTrace = th2.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stackTraceElement.getClass();
                    if (Intrinsics.b(stackTraceElement.getClassName(), this.a)) {
                        return true;
                    }
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (d.y(className, this.a + '.', false)) {
                        return true;
                    }
                }
                Throwable cause = th2.getCause();
                if (cause != null) {
                    iyVar.addLast(cause);
                }
                Throwable[] suppressed = th2.getSuppressed();
                suppressed.getClass();
                for (Throwable th3 : suppressed) {
                    th3.getClass();
                    iyVar.addLast(th3);
                }
            }
        }
    }

    public final void register() {
        if (this.d) {
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == this) {
            this.d = true;
            return;
        }
        this.c = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.d = true;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NotNull Thread t, @NotNull Throwable e) {
        t.getClass();
        e.getClass();
        try {
            if (a(e)) {
                try {
                    this.b.invoke(new Pair(t, e));
                } catch (Throwable unused) {
                }
            }
        } finally {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
            if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
                uncaughtExceptionHandler.uncaughtException(t, e);
            }
        }
    }

    public final void unregister() {
        if (this.d) {
            if (Thread.getDefaultUncaughtExceptionHandler() == this) {
                Thread.setDefaultUncaughtExceptionHandler(this.c);
            }
            this.c = null;
            this.d = false;
        }
    }
}
