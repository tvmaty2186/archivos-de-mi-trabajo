package defpackage;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.executor.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class tj implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ j b;

    public /* synthetic */ tj(j jVar, int i2) {
        this.a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                AnalyticsClient.a(jVar);
                break;
            case 1:
                j.c(jVar);
                break;
            case 2:
                j.a(jVar);
                break;
            default:
                j.b(jVar);
                break;
        }
    }
}
