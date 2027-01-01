package defpackage;

import android.os.Handler;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xc {
    public final Lazy a = a.b(new q(9));
    public vc b;
    public Function0 c;

    public xc(ds5 ds5Var) {
        qr5 lifecycle;
        if (ds5Var == null || (lifecycle = ds5Var.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new wc(this, 0));
    }

    public static void d(xc xcVar, AdReportInfo adReportInfo, Function0 function0, Function0 function1) {
        xcVar.getClass();
        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
        if (com.newleaf.app.android.victor.ad.backup.a.c()) {
            function0.invoke();
            if (adReportInfo != null) {
                adReportInfo.setAdName("pocket");
            }
            com.newleaf.app.android.victor.ad.backup.a.d(adReportInfo, null);
        } else {
            com.newleaf.app.android.victor.ad.backup.a.b();
            function1.invoke();
        }
        xcVar.c = function0;
    }

    public final boolean a() {
        return this.b != null;
    }

    public final void b(AdReportInfo adReportInfo, Function0 function0, Function0 function1, vr9 vr9Var) {
        String adUnitId;
        String playTraceId;
        String storyId;
        String tBookId;
        String chapterId;
        String adName;
        c cVar = lt8.a;
        String str = (adReportInfo == null || (adName = adReportInfo.getAdName()) == null) ? "" : adName;
        int location = adReportInfo != null ? adReportInfo.getLocation() : 0;
        int changeAmount = adReportInfo != null ? adReportInfo.getChangeAmount() : 0;
        String str2 = (adReportInfo == null || (chapterId = adReportInfo.getChapterId()) == null) ? "" : chapterId;
        String str3 = (adReportInfo == null || (tBookId = adReportInfo.getTBookId()) == null) ? "" : tBookId;
        String str4 = (adReportInfo == null || (storyId = adReportInfo.getStoryId()) == null) ? "" : storyId;
        if (adReportInfo == null || (adUnitId = adReportInfo.getAdUnitId()) == null) {
            adUnitId = "";
        }
        c.n1(cVar, "invoke_wait", Integer.valueOf(changeAmount), Integer.valueOf(location), adUnitId, null, null, str4, str2, Integer.valueOf(adReportInfo != null ? adReportInfo.getChapOrder() : 0), str3, null, Integer.valueOf(adReportInfo != null ? adReportInfo.getDuration() : 0), str, null, 0, (adReportInfo == null || (playTraceId = adReportInfo.getPlayTraceId()) == null) ? "" : playTraceId, null, null, null, null, null, null, null, null, null, null, 67068976);
        this.b = new vc((Object) this, (Object) vr9Var, (Object) function1, (Object) function0, (Object) adReportInfo, 0);
        Handler handler = (Handler) this.a.getValue();
        vc vcVar = this.b;
        vcVar.getClass();
        UserInfo userInfoB = xxa.a.B();
        handler.postDelayed(vcVar, ((long) (userInfoB != null ? userInfoB.getIncentive_fill_display_sec() : 5)) * 1000);
        this.c = function0;
    }

    public final void c() {
        vc vcVar = this.b;
        if (vcVar != null) {
            ((Handler) this.a.getValue()).removeCallbacks(vcVar);
        }
        this.b = null;
        Function0 function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
