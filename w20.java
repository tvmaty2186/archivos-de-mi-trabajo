package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class w20 {
    public final int a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final d20 d;
    public final boolean e;
    public final Object f;

    public w20(int i2, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, d20 d20Var, boolean z) {
        this.a = i2;
        this.c = handler;
        this.d = d20Var;
        this.e = z;
        int i3 = jya.a;
        if (i3 < 26) {
            this.b = new t20(onAudioFocusChangeListener, handler);
        } else {
            this.b = onAudioFocusChangeListener;
        }
        if (i3 >= 26) {
            this.f = new AudioFocusRequest.Builder(i2).setAudioAttributes((AudioAttributes) d20Var.a().b).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        } else {
            this.f = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w20)) {
            return false;
        }
        w20 w20Var = (w20) obj;
        return this.a == w20Var.a && this.e == w20Var.e && Objects.equals(this.b, w20Var.b) && Objects.equals(this.c, w20Var.c) && Objects.equals(this.d, w20Var.d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
