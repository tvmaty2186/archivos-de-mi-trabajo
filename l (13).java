package io.adjoe.protection;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.as;
import defpackage.a0c;
import defpackage.bu9;
import defpackage.cu9;
import defpackage.du9;
import defpackage.h7c;
import defpackage.j2b;
import defpackage.j3c;
import defpackage.k1c;
import defpackage.mzb;
import defpackage.n1c;
import defpackage.p1c;
import defpackage.q1c;
import defpackage.r1c;
import defpackage.v4c;
import defpackage.yzb;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.concurrent.Semaphore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class l {
    private static volatile l g;
    private final io.adjoe.protection.core.u a;
    private final e b;
    private final long c;
    private cu9 d;
    private long e = 0;
    private final Semaphore f = new Semaphore(1);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class b {
        public abstract void a(Exception exc);

        public abstract void a(String str);
    }

    private l(e eVar, io.adjoe.protection.core.u uVar, long j) {
        this.b = eVar;
        this.c = j;
        this.a = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final m mVar, final String str, final b bVar, Context context) {
        try {
            this.f.acquire();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            if (this.d == null || jCurrentTimeMillis >= 86400000) {
                ((a0c) yzb.c(context).a.a()).a(new j3c(this.c)).addOnSuccessListener(new OnSuccessListener() { // from class: io.adjoe.protection.y
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        this.a.a(mVar, str, bVar, (cu9) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: io.adjoe.protection.z
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        this.a.a(mVar, bVar, exc);
                    }
                });
            } else {
                this.f.release();
                a(mVar, str, 0, bVar);
            }
        } catch (InterruptedException e) {
            this.b.a("prepare integrity token InterruptedException", mVar, e);
            this.f.release();
            bVar.a(e);
        } catch (Exception e2) {
            this.b.a("prepare integrity token Exception", mVar, e2);
            this.f.release();
            bVar.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(final b bVar, final bu9 bu9Var) {
        io.adjoe.protection.core.b.a().b(new Runnable() { // from class: io.adjoe.protection.w
            @Override // java.lang.Runnable
            public final void run() {
                l.a(bVar, bu9Var);
            }
        });
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends b {
        final /* synthetic */ Context a;
        final /* synthetic */ s b;
        final /* synthetic */ o c;
        final /* synthetic */ boolean d;
        final /* synthetic */ m e;

        public a(Context context, s sVar, o oVar, boolean z, m mVar) {
            this.a = context;
            this.b = sVar;
            this.c = oVar;
            this.d = z;
            this.e = mVar;
        }

        @Override // io.adjoe.protection.l.b
        public final void a(String str) {
            try {
                l.this.b.c(f.a(this.a, this.b.e(), this.b.d(), this.b.a(), l.this.c, str, this.c.b(), this.d).toString(), new C0412a());
            } catch (JSONException e) {
                l.this.b.a("integrity token error", this.e, new AdjoeProtectionException("caught JSONException", e));
            }
        }

        /* JADX INFO: renamed from: io.adjoe.protection.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public class C0412a extends e.d {
            public C0412a() {
            }

            @Override // io.adjoe.protection.e.c
            public final void a() {
                l.this.b.a("integrity token error", a.this.e, new AdjoeProtectionException("callback without response"));
            }

            @Override // io.adjoe.protection.e.d
            public final void a(JSONObject jSONObject) {
            }

            @Override // io.adjoe.protection.e.c
            public final void a(Exception exc) {
                l.this.b.a("integrity token error", a.this.e, new AdjoeProtectionException("postIntegrityTokenRequest onFailure", exc));
            }
        }

        @Override // io.adjoe.protection.l.b
        public final void a(Exception exc) {
            l.this.b.a("integrity token error", this.e, new AdjoeProtectionException("integrityRequest onFailure", exc));
        }
    }

    public static l a(e eVar, io.adjoe.protection.core.u uVar, long j) {
        if (g == null || j != g.c) {
            g = new l(eVar, uVar, j);
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(m mVar, String str, b bVar, cu9 cu9Var) {
        io.adjoe.protection.core.b.a().b(new x(cu9Var, bVar, this, mVar, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cu9 cu9Var, m mVar, String str, b bVar) {
        this.d = cu9Var;
        this.e = System.currentTimeMillis();
        this.f.release();
        a(mVar, str, 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final m mVar, final b bVar, final Exception exc) {
        io.adjoe.protection.core.b.a().b(new Runnable() { // from class: io.adjoe.protection.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a(exc, mVar, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Exception exc, m mVar, b bVar) {
        this.f.release();
        if (exc instanceof ApiException) {
            ApiException apiException = (ApiException) exc;
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("prepare integrity token api error, Status code: " + apiException.getStatusCode() + " Message: " + apiException.getMessage(), apiException);
            this.b.a("integrity token error", mVar, adjoeProtectionException);
            bVar.a(adjoeProtectionException);
            return;
        }
        this.b.a("integrity token error", mVar, exc);
        bVar.a(exc);
    }

    private void a(m mVar, String str, int i2, b bVar) {
        int iNextInt;
        if (i2 > 0) {
            iNextInt = new Random().nextInt(500) + (((int) Math.pow(2.0d, i2)) * 5000);
        } else {
            iNextInt = 0;
        }
        as asVarH = as.h();
        if (asVarH != null) {
            io.adjoe.protection.core.b.a().a(new a0(this, new v4c(str, asVarH), bVar, mVar, i2, str), iNextInt);
        } else {
            j2b.o("Null verdictOptOut");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(du9 du9Var, final b bVar, final m mVar, final int i2, final String str) {
        q1c q1cVar = (q1c) this.d;
        r1c r1cVar = q1cVar.a;
        long j = q1cVar.b;
        long j2 = q1cVar.c;
        n1c n1cVar = r1cVar.a;
        n1cVar.a.b("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        k1c k1cVar = new k1c(n1cVar, taskCompletionSource, du9Var, j, j2, taskCompletionSource);
        mzb mzbVar = n1cVar.e;
        mzbVar.getClass();
        mzbVar.a().post(new h7c(mzbVar, k1cVar.d(), taskCompletionSource, k1cVar));
        taskCompletionSource.getTask().addOnSuccessListener(new OnSuccessListener() { // from class: io.adjoe.protection.b0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                l.b(bVar, (bu9) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.adjoe.protection.c0
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                String str2 = str;
                l.b bVar2 = bVar;
                this.a.a(mVar, i2, str2, bVar2, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(b bVar, bu9 bu9Var) {
        bVar.a(((p1c) bu9Var).a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(m mVar, int i2, String str, b bVar, Exception exc) {
        io.adjoe.protection.core.b.a().b(new a0(i2, bVar, this, mVar, exc, str));
    }

    public final void a(Context context, s sVar, String str, b bVar) {
        m mVarA = n.a(context, sVar, this.a);
        mVarA.a(NotificationCompat.CATEGORY_EVENT, "integrity");
        mVarA.a("cloud_project_number", String.valueOf(this.c));
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
            bVar.a("play services unavailable");
            this.b.a("integrity token error", mVarA, new AdjoeProtectionException("play services unavailable"));
        } else {
            io.adjoe.protection.core.b.a().b(new x(this, mVarA, str, bVar, context));
        }
    }

    public final void a(Context context, s sVar, boolean z) {
        m mVarA = n.a(context, sVar, this.a);
        mVarA.a(NotificationCompat.CATEGORY_EVENT, "integrity");
        mVarA.a("cloud_project_number", String.valueOf(this.c));
        o oVar = new o(sVar.f(), sVar.b(), System.currentTimeMillis());
        try {
            a(context, sVar, oVar.a(), new a(context, sVar, oVar, z, mVarA));
        } catch (NoSuchAlgorithmException e) {
            this.b.a("integrity token error", mVarA, new AdjoeProtectionException("failed to get a nonce", e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Exception exc, m mVar, int i2, String str, b bVar) {
        AdjoeProtectionException adjoeProtectionException;
        if (exc instanceof ApiException) {
            ApiException apiException = (ApiException) exc;
            adjoeProtectionException = new AdjoeProtectionException("integrity token api error, Status code: " + apiException.getStatusCode() + " Message: " + apiException.getMessage(), apiException);
        } else {
            adjoeProtectionException = null;
        }
        mVar.a("attempt", String.valueOf(i2));
        e eVar = this.b;
        if (adjoeProtectionException != null) {
            eVar.a("integrity token error", mVar, adjoeProtectionException);
        } else {
            eVar.a("integrity token error", mVar, exc);
        }
        int i3 = i2 + 1;
        if (i3 < 3) {
            a(mVar, str, i3, bVar);
        } else {
            bVar.a(adjoeProtectionException);
        }
    }
}
