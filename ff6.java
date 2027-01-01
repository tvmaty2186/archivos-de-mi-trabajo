package defpackage;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ff6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ IOException b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ff6(Object obj, Object obj2, Object obj3, Object obj4, IOException iOException, boolean z, int i2) {
        this.a = i2;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.b = iOException;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                v13 v13Var = (v13) obj4;
                ((lf6) obj3).c(v13Var.a, v13Var.b, (fw5) obj2, (yd6) obj, this.b, this.c);
                break;
            default:
                Pair pair = (Pair) obj3;
                ((q52) ((tf6) obj4).b.j).c(((Integer) pair.first).intValue(), (xe6) pair.second, (ew5) obj2, (xd6) obj, this.b, this.c);
                break;
        }
    }
}
