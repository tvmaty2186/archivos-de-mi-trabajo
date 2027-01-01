package defpackage;

import android.app.Activity;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class al4 implements fl9 {
    public static final al4 a = new al4();
    public static final WeakHashMap b = new WeakHashMap();
    public static Function2 c;

    @Override // defpackage.fl9
    public final void onActivityCreated(Activity activity) {
        activity.getClass();
        if (activity instanceof MainActivity) {
            b.put(activity, Boolean.TRUE);
        }
    }

    @Override // defpackage.fl9
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        AtomicBoolean atomicBoolean = VictorApplication.b;
        boolean z = false;
        boolean andSet = VictorApplication.b.getAndSet(false);
        if ((activity instanceof MainActivity) && Intrinsics.b(b.remove(activity), Boolean.TRUE)) {
            z = true;
        }
        Function2 function2 = c;
        c = null;
        if (!andSet || z) {
            return;
        }
        c cVar = lt8.a;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new Random().nextInt(8999) + 1000;
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        sb.append(iNextInt);
        String string = sb.toString();
        cVar.f2313h = string;
        yz0.t(linkedHashMap, "_hot_id", string, 1, TrackingParamKeys.FRONT_BACK_TYPE);
        cVar.v0("m_app_hot_start", "", linkedHashMap);
        String str = cVar.f2313h;
        if (str == null || function2 == null) {
            return;
        }
        function2.invoke(activity, str);
    }
}
