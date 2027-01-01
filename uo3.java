package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.concurrency.a;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class uo3 {
    public boolean a;
    public final Object b;
    public Serializable c;
    public final /* synthetic */ Object d;

    public uo3(em3 em3Var, boolean z) {
        this.d = em3Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new pm5(z ? 8192 : 1024), false);
    }

    public synchronized void a() {
        try {
            if (this.a) {
                return;
            }
            Boolean boolC = c();
            this.c = boolC;
            if (boolC == null) {
                ho3 ho3Var = new ho3(this, 2);
                yb3 yb3Var = (yb3) ((a1a) this.b);
                yb3Var.a(yb3Var.c, ho3Var);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean b() {
        Boolean bool;
        try {
            a();
            bool = (Boolean) this.c;
        } catch (Throwable th) {
            throw th;
        }
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.d).a.g();
    }

    public Boolean c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        go3 go3Var = ((FirebaseMessaging) this.d).a;
        go3Var.a();
        Context context = go3Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public boolean d(String str, String str2) {
        synchronized (this) {
            try {
                if (!((pm5) ((AtomicMarkableReference) this.b).getReference()).b(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
                atomicMarkableReference.set((pm5) atomicMarkableReference.getReference(), true);
                rz9 rz9Var = new rz9(this, 15);
                if (dv9.A((AtomicReference) this.c, rz9Var)) {
                    ((a) ((em3) this.d).c).b.a(rz9Var);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public uo3(FirebaseMessaging firebaseMessaging, a1a a1aVar) {
        this.d = firebaseMessaging;
        this.b = a1aVar;
    }
}
