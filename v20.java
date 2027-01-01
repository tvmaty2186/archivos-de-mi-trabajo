package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v20 {
    public final AudioManager a;
    public final t20 b;
    public mf3 c;
    public int d;
    public float e = 1.0f;

    public v20(Context context, Handler handler, mf3 mf3Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.a = audioManager;
        this.c = mf3Var;
        this.b = new t20(this, handler);
        this.d = 0;
    }

    public final void a() {
        if (this.d == 0) {
            return;
        }
        if (iya.a < 26) {
            this.a.abandonAudioFocus(this.b);
        }
        b(0);
    }

    public final void b(int i2) {
        if (this.d == i2) {
            return;
        }
        this.d = i2;
        float f = i2 == 3 ? 0.2f : 1.0f;
        if (this.e == f) {
            return;
        }
        this.e = f;
        mf3 mf3Var = this.c;
        if (mf3Var != null) {
            sf3 sf3Var = mf3Var.a;
            sf3Var.I(1, 2, Float.valueOf(sf3Var.b0 * sf3Var.A.e));
        }
    }

    public final int c(int i2, boolean z) {
        a();
        return z ? 1 : -1;
    }
}
