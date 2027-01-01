package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.newleaf.app.android.victor.interackPlayer.bgm.a;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qf7 {
    public final Handler a = new Handler(Looper.getMainLooper());
    public a b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile int e;

    public final boolean a() {
        return this.c && !this.d;
    }

    public final void b() {
        if (this.d && this.b == null) {
            return;
        }
        this.e++;
        this.d = true;
        this.c = false;
        this.a.removeCallbacksAndMessages(null);
        a aVar = this.b;
        this.b = null;
        if (aVar == null) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            aVar.setVolume(0.0f, 0.0f);
            if (aVar.isPlaying()) {
                aVar.pause();
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        try {
            aVar.release();
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            js1.u(th2);
        }
    }
}
