package defpackage;

import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dea implements Runnable {
    public final /* synthetic */ int a;
    public final zu5 b;
    public final zz0 c;

    public dea(zu5 zu5Var, zz0 zz0Var, int i2) {
        this.a = i2;
        zu5Var.getClass();
        switch (i2) {
            case 1:
                this.b = zu5Var;
                this.c = zz0Var;
                break;
            default:
                this.b = zu5Var;
                this.c = zz0Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        Object obj;
        int i2 = this.a;
        zz0 zz0Var = this.c;
        zu5 zu5Var = this.b;
        switch (i2) {
            case 0:
                if (zu5Var.isCancelled()) {
                    zz0Var.a(null);
                    return;
                }
                try {
                    px8 px8Var = Result.Companion;
                    boolean z = false;
                    while (true) {
                        try {
                            obj = zu5Var.get();
                            break;
                        } catch (InterruptedException unused) {
                            z = true;
                        } catch (Throwable th) {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    zz0Var.resumeWith(Result.m806constructorimpl(obj));
                    return;
                } catch (ExecutionException e) {
                    px8 px8Var2 = Result.Companion;
                    Throwable cause = e.getCause();
                    cause.getClass();
                    zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(cause)));
                    return;
                }
            default:
                if (zu5Var.isCancelled()) {
                    zz0Var.a(null);
                    return;
                }
                try {
                    px8 px8Var3 = Result.Companion;
                    zz0Var.resumeWith(Result.m806constructorimpl(w2.g(zu5Var)));
                    return;
                } catch (ExecutionException e2) {
                    Throwable cause2 = e2.getCause();
                    if (cause2 == null) {
                        Intrinsics.f();
                    }
                    px8 px8Var4 = Result.Companion;
                    zz0Var.resumeWith(Result.m806constructorimpl(b.a(cause2)));
                    return;
                }
        }
    }
}
