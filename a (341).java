package com.google.firebase.installations;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.concurrent.b;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;
import com.google.firebase.installations.remote.InstallationResponse$ResponseCode;
import com.google.firebase.installations.remote.TokenResult$ResponseCode;
import defpackage.a4a;
import defpackage.bs4;
import defpackage.c84;
import defpackage.cg8;
import defpackage.d90;
import defpackage.fv8;
import defpackage.go3;
import defpackage.gv9;
import defpackage.m90;
import defpackage.mna;
import defpackage.mo3;
import defpackage.no3;
import defpackage.oc2;
import defpackage.oo3;
import defpackage.po3;
import defpackage.pp5;
import defpackage.py5;
import defpackage.qk1;
import defpackage.qya;
import defpackage.s74;
import defpackage.tb8;
import defpackage.w90;
import defpackage.wk1;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements po3 {
    public static final Object m = new Object();
    public final go3 a;
    public final mo3 b;
    public final py5 c;
    public final qya d;
    public final pp5 e;
    public final cg8 f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f1096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f1097i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public a(go3 go3Var, tb8 tb8Var, ExecutorService executorService, b bVar) {
        go3Var.a();
        mo3 mo3Var = new mo3(go3Var.a, tb8Var);
        py5 py5Var = new py5(go3Var);
        if (a4a.b == null) {
            a4a.b = new a4a(1);
        }
        a4a a4aVar = a4a.b;
        if (qya.c == null) {
            qya.c = new qya(a4aVar);
        }
        qya qyaVar = qya.c;
        pp5 pp5Var = new pp5(new qk1(go3Var, 2));
        cg8 cg8Var = new cg8();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = go3Var;
        this.b = mo3Var;
        this.c = py5Var;
        this.d = qyaVar;
        this.e = pp5Var;
        this.f = cg8Var;
        this.f1096h = executorService;
        this.f1097i = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0035, B:22:0x0062, B:23:0x0069, B:17:0x0042, B:19:0x0048, B:21:0x005a), top: B:40:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0035, B:22:0x0062, B:23:0x0069, B:17:0x0042, B:19:0x0048, B:21:0x005a), top: B:40:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0035, B:22:0x0062, B:23:0x0069, B:17:0x0042, B:19:0x0048, B:21:0x005a), top: B:40:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0035, B:22:0x0062, B:23:0x0069, B:17:0x0042, B:19:0x0048, B:21:0x005a), top: B:40:0x000e, outer: #0 }] */
    public final void a() {
        m90 m90VarG;
        String strA;
        synchronized (m) {
            try {
                go3 go3Var = this.a;
                go3Var.a();
                py5 py5VarC = py5.c(go3Var.a);
                try {
                    m90VarG = this.c.G();
                    PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus = m90VarG.b;
                    if (persistedInstallation$RegistrationStatus == PersistedInstallation$RegistrationStatus.NOT_GENERATED || persistedInstallation$RegistrationStatus == PersistedInstallation$RegistrationStatus.ATTEMPT_MIGRATION) {
                        cg8 cg8Var = this.f;
                        go3 go3Var2 = this.a;
                        go3Var2.a();
                        if (!go3Var2.b.equals("CHIME_ANDROID_SDK")) {
                            go3Var2.a();
                            if (!"[DEFAULT]".equals(go3Var2.b)) {
                                cg8Var.getClass();
                                strA = cg8.a();
                            } else if (m90VarG.b == PersistedInstallation$RegistrationStatus.ATTEMPT_MIGRATION) {
                                strA = ((bs4) this.e.get()).a();
                                if (TextUtils.isEmpty(strA)) {
                                    cg8Var.getClass();
                                    strA = cg8.a();
                                }
                            } else {
                                cg8Var.getClass();
                                strA = cg8.a();
                            }
                        } else if (m90VarG.b == PersistedInstallation$RegistrationStatus.ATTEMPT_MIGRATION) {
                            strA = ((bs4) this.e.get()).a();
                            if (TextUtils.isEmpty(strA)) {
                                cg8Var.getClass();
                                strA = cg8.a();
                            }
                        } else {
                            cg8Var.getClass();
                            strA = cg8.a();
                        }
                        py5 py5Var = this.c;
                        wk1 wk1VarA = m90VarG.a();
                        wk1VarA.a = strA;
                        wk1VarA.m(PersistedInstallation$RegistrationStatus.UNREGISTERED);
                        m90VarG = wk1VarA.h();
                        py5Var.B(m90VarG);
                    }
                    if (py5VarC != null) {
                        py5VarC.H();
                    }
                } catch (Throwable th) {
                    if (py5VarC != null) {
                        py5VarC.H();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h(m90VarG);
        this.f1097i.execute(new no3(this, 2));
    }

    public final m90 b(m90 m90Var) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        w90 w90VarF;
        mo3 mo3Var = this.b;
        go3 go3Var = this.a;
        go3Var.a();
        String str = go3Var.c.a;
        String str2 = m90Var.a;
        go3 go3Var2 = this.a;
        go3Var2.a();
        String str3 = go3Var2.c.g;
        String str4 = m90Var.d;
        fv8 fv8Var = mo3Var.c;
        if (!fv8Var.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = mo3.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = mo3Var.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    mo3.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    fv8Var.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        w90VarF = mo3.f(httpURLConnectionC);
                        break;
                    }
                    mo3.b(httpURLConnectionC, null);
                    if (responseCode == 401 || responseCode == 404) {
                        mna mnaVarA = w90.a();
                        mnaVarA.L(TokenResult$ResponseCode.AUTH_ERROR);
                        w90VarF = mnaVarA.l();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        mna mnaVarA2 = w90.a();
                        mnaVarA2.L(TokenResult$ResponseCode.BAD_CONFIG);
                        w90VarF = mnaVarA2.l();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i2++;
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i3 = oo3.b[w90VarF.b().ordinal()];
        if (i3 == 1) {
            String strC = w90VarF.c();
            long jD = w90VarF.d();
            this.d.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            wk1 wk1VarA = m90Var.a();
            wk1VarA.c = strC;
            wk1VarA.e = Long.valueOf(jD);
            wk1VarA.f = Long.valueOf(jCurrentTimeMillis);
            return wk1VarA.h();
        }
        if (i3 == 2) {
            wk1 wk1VarA2 = m90Var.a();
            wk1VarA2.g = "BAD CONFIG";
            wk1VarA2.m(PersistedInstallation$RegistrationStatus.REGISTER_ERROR);
            return wk1VarA2.h();
        }
        if (i3 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        synchronized (this) {
            this.j = null;
        }
        wk1 wk1VarA3 = m90Var.a();
        wk1VarA3.m(PersistedInstallation$RegistrationStatus.NOT_GENERATED);
        return wk1VarA3.h();
    }

    public final Task c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c84 c84Var = new c84(taskCompletionSource);
        synchronized (this.g) {
            this.l.add(c84Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f1096h.execute(new no3(this, 0));
        return task;
    }

    public final Task d() {
        e();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        s74 s74Var = new s74(this.d, taskCompletionSource);
        synchronized (this.g) {
            this.l.add(s74Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f1096h.execute(new no3(this, 1));
        return task;
    }

    public final void e() {
        go3 go3Var = this.a;
        go3Var.a();
        Preconditions.checkNotEmpty(go3Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        go3Var.a();
        Preconditions.checkNotEmpty(go3Var.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        go3Var.a();
        Preconditions.checkNotEmpty(go3Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        go3Var.a();
        String str = go3Var.c.b;
        Pattern pattern = qya.b;
        Preconditions.checkArgument(str.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        go3Var.a();
        Preconditions.checkArgument(qya.b.matcher(go3Var.c.a).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final m90 f(m90 m90Var) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        d90 d90VarE;
        String str = m90Var.a;
        String strC = (str == null || str.length() != 11) ? null : ((bs4) this.e.get()).c();
        go3 go3Var = this.a;
        go3Var.a();
        String str2 = go3Var.c.a;
        go3Var.a();
        String str3 = go3Var.c.g;
        go3Var.a();
        String str4 = go3Var.c.b;
        mo3 mo3Var = this.b;
        fv8 fv8Var = mo3Var.c;
        if (!fv8Var.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = mo3.a("projects/" + str3 + "/installations");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32769);
            httpURLConnectionC = mo3Var.c(urlA, str2);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (strC != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", strC);
                    }
                    mo3.g(httpURLConnectionC, str, str4);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    fv8Var.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        d90VarE = mo3.e(httpURLConnectionC);
                        break;
                    }
                    mo3.b(httpURLConnectionC, str4);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        oc2 oc2VarA = d90.a();
                        oc2VarA.p(InstallationResponse$ResponseCode.BAD_CONFIG);
                        d90VarE = oc2VarA.c();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i2++;
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i3 = oo3.a[d90VarE.e().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            wk1 wk1VarA = m90Var.a();
            wk1VarA.g = "BAD CONFIG";
            wk1VarA.m(PersistedInstallation$RegistrationStatus.REGISTER_ERROR);
            return wk1VarA.h();
        }
        String strC2 = d90VarE.c();
        String strD = d90VarE.d();
        this.d.a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strC3 = d90VarE.b().c();
        long jD = d90VarE.b().d();
        wk1 wk1VarA2 = m90Var.a();
        wk1VarA2.a = strC2;
        wk1VarA2.m(PersistedInstallation$RegistrationStatus.REGISTERED);
        wk1VarA2.c = strC3;
        wk1VarA2.d = strD;
        wk1VarA2.e = Long.valueOf(jD);
        wk1VarA2.f = Long.valueOf(jCurrentTimeMillis);
        return wk1VarA2.h();
    }

    public final void g(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((gv9) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(m90 m90Var) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((gv9) it.next()).b(m90Var)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
