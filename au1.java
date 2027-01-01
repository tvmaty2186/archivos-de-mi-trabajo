package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.a;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class au1 {
    public final Context a;
    public final ir b;
    public final py5 c;
    public final long d;
    public py5 e;
    public py5 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ur4 f295i;
    public final em3 j;
    public final wj k;
    public final wj l;
    public final ut1 m;
    public final du1 n;
    public final aa4 o;
    public final com.google.firebase.crashlytics.internal.concurrency.a p;

    public au1(go3 go3Var, ur4 ur4Var, du1 du1Var, ir irVar, wj wjVar, wj wjVar2, em3 em3Var, ut1 ut1Var, aa4 aa4Var, com.google.firebase.crashlytics.internal.concurrency.a aVar) {
        this.b = irVar;
        go3Var.a();
        this.a = go3Var.a;
        this.f295i = ur4Var;
        this.n = du1Var;
        this.k = wjVar;
        this.l = wjVar2;
        this.j = em3Var;
        this.m = ut1Var;
        this.o = aa4Var;
        this.p = aVar;
        this.d = System.currentTimeMillis();
        this.c = new py5(13);
    }

    public final void a(com.google.firebase.crashlytics.internal.settings.a aVar) {
        com.google.firebase.crashlytics.internal.concurrency.a.a();
        com.google.firebase.crashlytics.internal.concurrency.a.a();
        this.e.f();
        try {
            try {
                this.k.b(new zt1(this));
                this.f294h.f();
                if (!aVar.b().b.a) {
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                a aVar2 = this.f294h;
                aVar2.getClass();
                com.google.firebase.crashlytics.internal.concurrency.a.a();
                hv1 hv1Var = aVar2.n;
                if (!(hv1Var != null && hv1Var.e.get())) {
                    try {
                        aVar2.b(true, aVar, true);
                    } catch (Exception e) {
                        Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
                    }
                }
                this.f294h.g(((TaskCompletionSource) aVar.f1095i.get()).getTask());
                c();
            } catch (Throwable th) {
                c();
                throw th;
            }
        } catch (Exception e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e2);
        }
    }

    public final void b(com.google.firebase.crashlytics.internal.settings.a aVar) {
        try {
            this.p.a.a.submit(new xt1(this, aVar, 1)).get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final void c() {
        com.google.firebase.crashlytics.internal.concurrency.a.a();
        try {
            py5 py5Var = this.e;
            em3 em3Var = (em3) py5Var.b;
            String str = (String) py5Var.c;
            em3Var.getClass();
            new File((File) em3Var.c, str).delete();
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public final void d(Boolean bool) {
        Boolean boolF;
        ir irVar = this.b;
        synchronized (irVar) {
            if (bool != null) {
                boolF = bool;
            } else {
                go3 go3Var = (go3) irVar.c;
                go3Var.a();
                boolF = irVar.f(go3Var.a);
            }
            irVar.f = boolF;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) irVar.b).edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (irVar.d) {
                try {
                    boolean zH = irVar.h();
                    boolean z = irVar.a;
                    if (zH) {
                        if (!z) {
                            ((TaskCompletionSource) irVar.e).trySetResult(null);
                            irVar.a = true;
                        }
                    } else if (z) {
                        irVar.e = new TaskCompletionSource();
                        irVar.a = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(String str, String str2) {
        this.p.a.a(new be(this, 15, str, str2));
    }
}
