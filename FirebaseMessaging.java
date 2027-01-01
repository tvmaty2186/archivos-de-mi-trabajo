package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.a1a;
import defpackage.go3;
import defpackage.hf6;
import defpackage.kk3;
import defpackage.l8c;
import defpackage.n19;
import defpackage.p78;
import defpackage.po3;
import defpackage.py5;
import defpackage.qp9;
import defpackage.so3;
import defpackage.tb8;
import defpackage.to3;
import defpackage.tr;
import defpackage.uhc;
import defpackage.uj;
import defpackage.uk1;
import defpackage.uo3;
import defpackage.uy;
import defpackage.vhc;
import defpackage.vj6;
import defpackage.wn2;
import defpackage.xj6;
import defpackage.y3a;
import defpackage.zw9;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    public static qp9 j;
    public static tb8 k = new uk1(5);
    public static ScheduledThreadPoolExecutor l;
    public final go3 a;
    public final Context b;
    public final tr c;
    public final py5 d;
    public final uo3 e;
    public final ScheduledThreadPoolExecutor f;
    public final ThreadPoolExecutor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vj6 f1098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1099i;

    public FirebaseMessaging(go3 go3Var, tb8 tb8Var, tb8 tb8Var2, po3 po3Var, tb8 tb8Var3, a1a a1aVar) {
        go3Var.a();
        Context context = go3Var.a;
        final vj6 vj6Var = new vj6(context);
        final tr trVar = new tr(go3Var, vj6Var, tb8Var, tb8Var2, po3Var);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Task"));
        final int i2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("Firebase-Messaging-File-Io"));
        final int i3 = 0;
        this.f1099i = false;
        k = tb8Var3;
        this.a = go3Var;
        this.e = new uo3(this, a1aVar);
        go3Var.a();
        final Context context2 = go3Var.a;
        this.b = context2;
        kk3 kk3Var = new kk3();
        this.f1098h = vj6Var;
        this.c = trVar;
        this.d = new py5(executorServiceNewSingleThreadExecutor);
        this.f = scheduledThreadPoolExecutor;
        this.g = threadPoolExecutor;
        go3Var.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(kk3Var);
        } else {
            Objects.toString(context);
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ro3
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.e.b() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f1099i) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.b;
                        p78.b(context3);
                        rv.l0(context3, firebaseMessaging.c, firebaseMessaging.f());
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: sfa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                rfa rfaVar;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                vj6 vj6Var2 = vj6Var;
                tr trVar2 = trVar;
                synchronized (rfa.class) {
                    try {
                        WeakReference weakReference = rfa.c;
                        rfa rfaVar2 = weakReference != null ? (rfa) weakReference.get() : null;
                        if (rfaVar2 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            rfaVar = new rfa(sharedPreferences, scheduledThreadPoolExecutor3);
                            synchronized (rfaVar) {
                                rfaVar.a = kc1.b(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            rfa.c = new WeakReference(rfaVar);
                        } else {
                            rfaVar = rfaVar2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new tfa(firebaseMessaging, vj6Var2, rfaVar, trVar2, context3, scheduledThreadPoolExecutor3);
            }
        }).addOnSuccessListener(scheduledThreadPoolExecutor, new so3(this, i3));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ro3
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i2;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.e.b() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f1099i) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.b;
                        p78.b(context3);
                        rv.l0(context3, firebaseMessaging.c, firebaseMessaging.f());
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j2) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (l == null) {
                    l = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                l.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized qp9 c(Context context) {
        try {
            if (j == null) {
                j = new qp9(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull go3 go3Var) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) go3Var.b(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() {
        Task taskContinueWithTask;
        zw9 zw9VarD = d();
        if (!h(zw9VarD)) {
            return zw9VarD.a;
        }
        String strB = vj6.b(this.a);
        py5 py5Var = this.d;
        to3 to3Var = new to3(this, strB, zw9VarD);
        synchronized (py5Var) {
            taskContinueWithTask = (Task) ((uy) py5Var.c).get(strB);
            if (taskContinueWithTask == null) {
                taskContinueWithTask = to3Var.a().continueWithTask((Executor) py5Var.b, new hf6(6, py5Var, strB));
                ((uy) py5Var.c).put(strB, taskContinueWithTask);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    public final zw9 d() {
        zw9 zw9VarA;
        qp9 qp9VarC = c(this.b);
        go3 go3Var = this.a;
        go3Var.a();
        String strD = "[DEFAULT]".equals(go3Var.b) ? "" : go3Var.d();
        String strB = vj6.b(this.a);
        synchronized (qp9VarC) {
            zw9VarA = zw9.a(((SharedPreferences) qp9VarC.a).getString(strD + "|T|" + strB + "|*", null));
        }
        return zw9VarA;
    }

    public final void e() {
        Task taskForException;
        int i2;
        n19 n19Var = (n19) this.c.c;
        if (n19Var.c.a() >= 241100000) {
            vhc vhcVarA = vhc.a(n19Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (vhcVarA) {
                i2 = vhcVarA.d;
                vhcVarA.d = i2 + 1;
            }
            taskForException = vhcVarA.b(new uhc(i2, 5, bundle)).continueWith(wn2.c, xj6.p);
        } else {
            taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskForException.addOnSuccessListener(this.f, new so3(this, 1));
    }

    public final boolean f() {
        Context context = this.b;
        p78.b(context);
        if (!p78.c(context)) {
            return false;
        }
        if (this.a.b(uj.class) != null) {
            return true;
        }
        return l8c.g() && k != null;
    }

    public final synchronized void g(long j2) {
        b(new y3a(this, Math.min(Math.max(30L, 2 * j2), 28800L)), j2);
        this.f1099i = true;
    }

    public final boolean h(zw9 zw9Var) {
        if (zw9Var != null) {
            return System.currentTimeMillis() > zw9Var.c + 604800000 || !this.f1098h.a().equals(zw9Var.b);
        }
        return true;
    }
}
