package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.b;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i26 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ i26(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                Drawable.Callback callback = bVar.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(bVar);
                    return;
                }
                return;
            default:
                Semaphore semaphore = bVar.Q;
                cm1 cm1Var = bVar.r;
                if (cm1Var == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    cm1Var.q(bVar.b.e());
                    if (b.V && bVar.N) {
                        if (bVar.R == null) {
                            bVar.R = new Handler(Looper.getMainLooper());
                            bVar.S = new i26(bVar, 0);
                        }
                        bVar.R.post(bVar.S);
                    }
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
        }
    }
}
