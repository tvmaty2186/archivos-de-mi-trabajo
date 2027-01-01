package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.ad.splash.a;
import com.newleaf.app.android.victor.ad.splash.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ Context c;

    public /* synthetic */ dd(b bVar, Context context, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Context context = this.c;
        b bVar = this.b;
        switch (i2) {
            case 0:
                a aVar = b.n;
                bVar.h(context);
                break;
            default:
                b.b(bVar, context);
                break;
        }
    }
}
