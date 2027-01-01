package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.a4a;
import defpackage.aa4;
import defpackage.ah6;
import defpackage.gf8;
import defpackage.ir;
import defpackage.ng9;
import defpackage.qg9;
import defpackage.ra2;
import defpackage.xj6;
import defpackage.zr;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final Context a;
    public final qg9 b;
    public final aa4 c;
    public final a4a d;
    public final zr e;
    public final ra2 f;
    public final ir g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f1094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f1095i;

    public a(Context context, qg9 qg9Var, a4a a4aVar, aa4 aa4Var, zr zrVar, ra2 ra2Var, ir irVar) {
        AtomicReference atomicReference = new AtomicReference();
        this.f1094h = atomicReference;
        this.f1095i = new AtomicReference(new TaskCompletionSource());
        this.a = context;
        this.b = qg9Var;
        this.d = a4aVar;
        this.c = aa4Var;
        this.e = zrVar;
        this.f = ra2Var;
        this.g = irVar;
        atomicReference.set(xj6.h(a4aVar));
    }

    public final ng9 a(SettingsCacheBehavior settingsCacheBehavior) {
        JSONObject jSONObjectC;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior) && (jSONObjectC = this.e.c()) != null) {
                ng9 ng9VarL = this.c.l(jSONObjectC);
                jSONObjectC.toString();
                this.d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) || ng9VarL.c >= jCurrentTimeMillis) {
                    return ng9VarL;
                }
            }
            return null;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
            return null;
        }
    }

    public final ng9 b() {
        return (ng9) this.f1094h.get();
    }

    public final Task c(com.google.firebase.crashlytics.internal.concurrency.a aVar) {
        Task task;
        ng9 ng9VarA;
        SettingsCacheBehavior settingsCacheBehavior = SettingsCacheBehavior.USE_CACHE;
        AtomicReference atomicReference = this.f1095i;
        AtomicReference atomicReference2 = this.f1094h;
        boolean z = false;
        if (this.a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(this.b.f) && (ng9VarA = a(settingsCacheBehavior)) != null) {
            atomicReference2.set(ng9VarA);
            ((TaskCompletionSource) atomicReference.get()).trySetResult(ng9VarA);
            return Tasks.forResult(null);
        }
        ng9 ng9VarA2 = a(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (ng9VarA2 != null) {
            atomicReference2.set(ng9VarA2);
            ((TaskCompletionSource) atomicReference.get()).trySetResult(ng9VarA2);
        }
        ir irVar = this.g;
        Task task2 = ((TaskCompletionSource) irVar.g).getTask();
        synchronized (irVar.d) {
            task = ((TaskCompletionSource) irVar.e).getTask();
        }
        return gf8.M(task2, task).onSuccessTask(aVar.a, new ah6(this, 15, aVar, z));
    }
}
