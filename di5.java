package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class di5 implements ci5 {
    public final JobWorkItem a;
    public final /* synthetic */ ei5 b;

    public di5(ei5 ei5Var, JobWorkItem jobWorkItem) {
        this.b = ei5Var;
        this.a = jobWorkItem;
    }

    @Override // defpackage.ci5
    public final void a() {
        synchronized (this.b.b) {
            try {
                JobParameters jobParameters = this.b.c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ci5
    public final Intent getIntent() {
        return this.a.getIntent();
    }
}
