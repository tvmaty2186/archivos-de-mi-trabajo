package defpackage;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.t;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Map b;
    public final /* synthetic */ t c;

    public /* synthetic */ rm1(t tVar, Map map) {
        this.c = tVar;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ConfigManager.a(this.c, this.b);
                break;
            default:
                ConfigManager.a(this.b, this.c);
                break;
        }
    }

    public /* synthetic */ rm1(Map map, t tVar) {
        this.b = map;
        this.c = tVar;
    }
}
