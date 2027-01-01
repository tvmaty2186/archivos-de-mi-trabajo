package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.eka;
import defpackage.jw;
import defpackage.ld2;
import defpackage.lwa;
import defpackage.mv;
import defpackage.w68;
import defpackage.y90;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int i2 = jobParameters.getExtras().getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        int i3 = jobParameters.getExtras().getInt("attemptNumber");
        eka.b(getApplicationContext());
        jw jwVarA = y90.a();
        jwVarA.t(string);
        jwVarA.d = w68.b(i2);
        if (string2 != null) {
            jwVarA.c = Base64.decode(string2, 0);
        }
        lwa lwaVar = eka.a().d;
        lwaVar.e.execute(new mv(lwaVar, jwVarA.c(), i3, new ld2(29, this, jobParameters), 6));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
