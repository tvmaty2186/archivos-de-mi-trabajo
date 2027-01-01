package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import androidx.loader.content.ModernAsyncTask$Status;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x8c implements SignInConnectionListener {
    public sw5 a;
    public Context b;
    public Executor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile v00 f4550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile v00 f4551i;
    public final Set k;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public boolean f = false;
    public final Semaphore j = new Semaphore(0);

    public x8c(SignInHubActivity signInHubActivity, Set set) {
        this.b = signInHubActivity.getApplicationContext();
        this.k = set;
    }

    public final void a() {
        if (this.f4550h != null) {
            boolean z = this.c;
            if (!z) {
                if (z) {
                    a();
                    this.f4550h = new v00(this);
                    b();
                } else {
                    this.f = true;
                }
            }
            v00 v00Var = this.f4551i;
            v00 v00Var2 = this.f4550h;
            if (v00Var != null) {
                v00Var2.getClass();
                this.f4550h = null;
                return;
            }
            v00Var2.getClass();
            v00 v00Var3 = this.f4550h;
            v00Var3.c.set(true);
            if (v00Var3.a.cancel(false)) {
                this.f4551i = this.f4550h;
            }
            this.f4550h = null;
        }
    }

    public final void b() {
        if (this.f4551i != null || this.f4550h == null) {
            return;
        }
        this.f4550h.getClass();
        if (this.g == null) {
            this.g = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        v00 v00Var = this.f4550h;
        Executor executor = this.g;
        if (v00Var.b == ModernAsyncTask$Status.PENDING) {
            v00Var.b = ModernAsyncTask$Status.RUNNING;
            executor.execute(v00Var.a);
            return;
        }
        int i2 = yl6.a[v00Var.b.ordinal()];
        if (i2 == 1) {
            j2b.h("Cannot execute task: the task is already running.");
        } else if (i2 != 2) {
            j2b.h("We should never reach this state");
        } else {
            j2b.h("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    @Override // com.google.android.gms.common.api.internal.SignInConnectionListener
    public final void onComplete() {
        this.j.release();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
