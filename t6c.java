package defpackage;

import android.content.Context;
import com.iab.omid.library.appodeal.adsession.Partner;
import io.bidmachine.ExtraParamsManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class t6c {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static Partner c;

    public static void a(Context context) {
        if (a.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            if (ExtraParamsManager.get().getInternalDataRetriever(applicationContext).g("omsdk_disabled", false)) {
                return;
            }
            rya.l(new cfa(applicationContext, 9));
        }
    }
}
