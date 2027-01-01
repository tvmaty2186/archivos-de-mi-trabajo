package defpackage;

import android.content.Context;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.n;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;
    public final /* synthetic */ b c;
    public final /* synthetic */ Context d;

    public /* synthetic */ t5c(n nVar, b bVar, Context context, int i2) {
        this.a = i2;
        this.b = nVar;
        this.c = bVar;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Context context = this.d;
        b bVar = this.c;
        n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.a(bVar, context);
                break;
            default:
                nVar.b(bVar, context);
                break;
        }
    }
}
