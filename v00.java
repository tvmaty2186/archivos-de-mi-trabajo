package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.os.OperationCanceledException;
import androidx.loader.content.ModernAsyncTask$Status;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v00 implements Runnable {
    public static Handler f;
    public final /* synthetic */ x8c e;
    public volatile ModernAsyncTask$Status b = ModernAsyncTask$Status.PENDING;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final s26 a = new s26(this, new wv2(this, 1));

    public v00(x8c x8cVar) {
        this.e = x8cVar;
    }

    public final void a() {
        try {
            x8c x8cVar = this.e;
            Iterator it = x8cVar.k.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((GoogleApiClient) it.next()).maybeSignIn(x8cVar)) {
                    i2++;
                }
            }
            try {
                x8cVar.j.tryAcquire(i2, 5L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
                Thread.currentThread().interrupt();
            }
        } catch (OperationCanceledException e2) {
            if (!this.c.get()) {
                throw e2;
            }
        }
    }

    public final void c(Object obj) {
        Handler handler;
        synchronized (v00.class) {
            try {
                if (f == null) {
                    f = new Handler(Looper.getMainLooper());
                }
                handler = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new s5(20, this, obj));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.b();
    }
}
