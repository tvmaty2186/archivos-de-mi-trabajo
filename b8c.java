package defpackage;

import com.applovin.impl.adview.g;
import com.applovin.impl.y1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b8c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ b8c(g gVar, Runnable runnable, int i2) {
        this.a = i2;
        this.b = gVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y1.b(this.b, this.c);
                break;
            case 1:
                y1.a(this.b, this.c);
                break;
            default:
                y1.c(this.b, this.c);
                break;
        }
    }
}
