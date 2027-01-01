package defpackage;

import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.newleaf.app.android.victor.player.ad.c;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class av6 implements Runnable {
    public final String a;
    public final /* synthetic */ c b;

    public av6(c cVar, String str) {
        str.getClass();
        this.b = cVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = c.p;
        c cVar = this.b;
        Map mapE = cVar.e();
        String str = this.a;
        bv6 bv6Var = (bv6) mapE.get(str);
        if (bv6Var != null) {
            AdLoader adLoader = bv6Var.a;
            if (cVar.d().get(str) != null || adLoader.isLoading()) {
                return;
            }
            bv6Var.c = null;
            bv6Var.b++;
            adLoader.loadAd(new AdRequest.Builder().build());
        }
    }
}
