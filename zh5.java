package defpackage;

import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zh5 extends AsyncTask {
    public final /* synthetic */ JobIntentService a;

    public zh5(JobIntentService jobIntentService) {
        this.a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        ci5 ci5VarB;
        while (true) {
            JobIntentService jobIntentService = this.a;
            ei5 ei5Var = jobIntentService.a;
            if (ei5Var != null) {
                ci5VarB = ei5Var.b();
            } else {
                synchronized (jobIntentService.e) {
                    try {
                        ci5VarB = jobIntentService.e.size() > 0 ? (ci5) jobIntentService.e.remove(0) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (ci5VarB == null) {
                return null;
            }
            JobIntentService jobIntentService2 = this.a;
            ci5VarB.getIntent();
            jobIntentService2.b();
            ci5VarB.a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.a.c();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.a.c();
    }
}
