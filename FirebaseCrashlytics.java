package com.google.firebase.crashlytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.a;
import defpackage.au1;
import defpackage.be;
import defpackage.dy1;
import defpackage.go3;
import defpackage.im0;
import defpackage.j2b;
import defpackage.yt1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCrashlytics {
    public final au1 a;

    public FirebaseCrashlytics(au1 au1Var) {
        this.a = au1Var;
    }

    @NonNull
    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) go3.c().b(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        j2b.o("FirebaseCrashlytics component is not present.");
        return null;
    }

    @NonNull
    public Task<Boolean> checkForUnsentReports() {
        a aVar = this.a.f294h;
        return !aVar.r.compareAndSet(false, true) ? Tasks.forResult(Boolean.FALSE) : aVar.o.getTask();
    }

    public void deleteUnsentReports() {
        a aVar = this.a.f294h;
        aVar.p.trySetResult(Boolean.FALSE);
        aVar.q.getTask();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.g;
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.a.b.h();
    }

    public void log(@NonNull String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        au1 au1Var = this.a;
        au1Var.p.a.a(new yt1(au1Var, jCurrentTimeMillis - au1Var.d, str, 0));
    }

    public void recordException(@NonNull Throwable th) {
        if (th == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        au1 au1Var = this.a;
        au1Var.p.a.a(new be(au1Var, th));
    }

    public void sendUnsentReports() {
        a aVar = this.a.f294h;
        aVar.p.trySetResult(Boolean.TRUE);
        aVar.q.getTask();
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.d(Boolean.valueOf(z));
    }

    public void setCustomKey(@NonNull String str, boolean z) {
        this.a.e(str, Boolean.toString(z));
    }

    public void setCustomKeys(@NonNull dy1 dy1Var) {
        throw null;
    }

    public void setUserId(@NonNull String str) {
        au1 au1Var = this.a;
        au1Var.p.a.a(new im0(20, au1Var, str));
    }

    public void setCrashlyticsCollectionEnabled(@Nullable Boolean bool) {
        this.a.d(bool);
    }

    public void setCustomKey(@NonNull String str, double d) {
        this.a.e(str, Double.toString(d));
    }

    public void setCustomKey(@NonNull String str, float f) {
        this.a.e(str, Float.toString(f));
    }

    public void setCustomKey(@NonNull String str, int i2) {
        this.a.e(str, Integer.toString(i2));
    }

    public void setCustomKey(@NonNull String str, long j) {
        this.a.e(str, Long.toString(j));
    }

    public void setCustomKey(@NonNull String str, @NonNull String str2) {
        this.a.e(str, str2);
    }

    public void recordException(@NonNull Throwable th, @NonNull dy1 dy1Var) {
        if (th != null) {
            throw null;
        }
    }
}
