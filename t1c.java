package defpackage;

import com.vungle.ads.internal.util.y;
import io.adjoe.executor.AbstractC3006r;
import io.adjoe.johttp.c;
import io.adjoe.johttp.d;
import io.adjoe.johttp.f;
import io.adjoe.johttp.g;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t1c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ t1c(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                c.a(function0);
                break;
            case 1:
                d.a(function0);
                break;
            case 2:
                f.a(function0);
                break;
            case 3:
                g.a(function0);
                break;
            case 4:
                AbstractC3006r.a(function0);
                break;
            default:
                y.b(function0);
                break;
        }
    }
}
