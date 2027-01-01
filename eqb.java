package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.a;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class eqb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eqb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return WebViewAdPlayer.sendOfferwallEvent$lambda$15((OfferwallEvent) obj);
            case 1:
                q93.a((nub) obj);
                return Unit.a;
            default:
                a aVar = (a) obj;
                WorkDatabase workDatabase = aVar.c;
                Context context = aVar.a;
                String str = t5a.f;
                if (Build.VERSION.SDK_INT >= 34) {
                    ji5.b(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListE = t5a.e(context, jobScheduler);
                if (arrayListE != null && !arrayListE.isEmpty()) {
                    int size = arrayListE.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayListE.get(i3);
                        i3++;
                        t5a.c(jobScheduler, ((JobInfo) obj2).getId());
                    }
                }
                jvb jvbVar = (jvb) workDatabase.workSpecDao();
                WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                q5a q5aVar = jvbVar.n;
                c3a c3aVarA = q5aVar.a();
                try {
                    workDatabase_Impl.beginTransaction();
                    try {
                        c3aVarA.x();
                        workDatabase_Impl.setTransactionSuccessful();
                        workDatabase_Impl.endTransaction();
                        q5aVar.c(c3aVarA);
                        m69.b(aVar.b, workDatabase, aVar.e);
                        return Unit.a;
                    } catch (Throwable th) {
                        workDatabase_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    q5aVar.c(c3aVarA);
                    throw th2;
                }
        }
    }
}
