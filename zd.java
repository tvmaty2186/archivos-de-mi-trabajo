package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.applovin.impl.i1;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.splash.b;
import com.tapjoy.TJTracking;
import com.tiktok.appevents.TTIdentifierFactory;
import io.adjoe.core.net.v;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ zd(Context context, int i2) {
        this.a = i2;
        this.b = context;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    @Override // java.lang.Runnable
    public final void run() {
        Context applicationContext;
        tx5 tx5Var;
        Object systemService;
        Context context;
        int i2 = this.a;
        Context context2 = this.b;
        switch (i2) {
            case 0:
                ih.b(context2);
                break;
            case 1:
                AdFromChannel adFromChannel = c.a;
                b bVar = c.b;
                if (bVar != null && context2 != null && (applicationContext = context2.getApplicationContext()) != null && c.k()) {
                    bVar.h(applicationContext);
                    break;
                }
                break;
            case 2:
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i3 >= 33) {
                            yy yyVar = st.g;
                            yyVar.getClass();
                            xy xyVar = new xy(yyVar);
                            while (true) {
                                if (!xyVar.hasNext()) {
                                    systemService = null;
                                    break;
                                }
                                st stVar = (st) ((WeakReference) xyVar.next()).get();
                                if (stVar != null && (context = ((du) stVar).k) != null) {
                                    systemService = context.getSystemService("locale");
                                    break;
                                }
                            }
                            if (systemService != null) {
                                tx5Var = new tx5(new vx5(rt.a(systemService)));
                            } else {
                                tx5Var = tx5.b;
                            }
                        } else {
                            tx5Var = st.c;
                            if (tx5Var == null) {
                                tx5Var = tx5.b;
                            }
                        }
                        if (tx5Var.a.a.isEmpty()) {
                            String strG = w34.G(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                rt.b(systemService2, qt.a(strG));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                st.f = true;
                break;
            case 3:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new zd(context2, 4));
                break;
            case 4:
                lb0.h0(context2, new sx(1), lb0.d, false);
                break;
            case 5:
                TJTracking.a(context2);
                break;
            case 6:
                TTIdentifierFactory.lambda$updateAdIdInfo$0(context2);
                break;
            case 7:
                i1.b(context2);
                break;
            default:
                v.c(context2);
                break;
        }
    }
}
