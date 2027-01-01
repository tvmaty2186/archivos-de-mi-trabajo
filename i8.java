package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.j0;
import com.google.android.material.datepicker.g;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i8(g gVar, long j) {
        this.a = 2;
        this.c = gVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                long j = this.b;
                String str = (String) this.c;
                if (j8.g == null) {
                    j8.g = new jf9(Long.valueOf(j), null);
                }
                jf9 jf9Var = j8.g;
                if (jf9Var != null) {
                    jf9Var.b = Long.valueOf(j);
                }
                if (j8.f.get() <= 0) {
                    i8 i8Var = new i8(j, str, 1);
                    synchronized (j8.e) {
                        ScheduledExecutorService scheduledExecutorService = j8.b;
                        a0 a0VarB = c0.b(j0.b());
                        j8.d = scheduledExecutorService.schedule(i8Var, a0VarB == null ? 60 : a0VarB.d, TimeUnit.SECONDS);
                        Unit unit = Unit.a;
                    }
                }
                long j2 = j8.j;
                fa0.i(str, j2 > 0 ? (j - j2) / 1000 : 0L);
                jf9 jf9Var2 = j8.g;
                if (jf9Var2 != null) {
                    jf9Var2.a();
                    return;
                }
                return;
            case 1:
                long j3 = this.b;
                String str2 = (String) this.c;
                if (j8.g == null) {
                    j8.g = new jf9(Long.valueOf(j3), null);
                }
                if (j8.f.get() <= 0) {
                    mf9.s(str2, j8.g, j8.f3379i);
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(j0.a()).edit();
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(j0.a()).edit();
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    editorEdit2.apply();
                    j8.g = null;
                }
                synchronized (j8.e) {
                    j8.d = null;
                    Unit unit2 = Unit.a;
                }
                return;
            default:
                g gVar = (g) this.c;
                gVar.a.setError(String.format(gVar.e, ofa.q(this.b).replace(' ', (char) 160)));
                gVar.a();
                return;
        }
    }

    public /* synthetic */ i8(long j, String str, int i2) {
        this.a = i2;
        this.b = j;
        this.c = str;
    }
}
