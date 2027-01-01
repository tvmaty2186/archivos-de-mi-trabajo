package defpackage;

import android.app.Activity;
import android.os.Handler;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.GoogleMediationAdapter;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.newleaf.app.android.victor.ad.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qg implements OnInitializationCompleteListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qg(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj2;
                Activity activity = (Activity) obj;
                initializationStatus.getClass();
                g.a(gVar, activity, initializationStatus);
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.post(new ae(3, gVar, activity));
                }
                break;
            default:
                ((GoogleMediationAdapter) obj2).lambda$initialize$0((MaxAdapter.OnCompletionListener) obj, initializationStatus);
                break;
        }
    }
}
