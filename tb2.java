package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tb2 {
    public final /* synthetic */ int a = 0;
    public final Spatializer b;
    public final boolean c;
    public Handler d;
    public Object e;

    public tb2(Context context, cc2 cc2Var) {
        int i2 = 0;
        AudioManager audioManagerP = context == null ? null : x20.p(context);
        if (audioManagerP != null) {
            context.getClass();
            if (!jya.N(context)) {
                Spatializer spatializer = audioManagerP.getSpatializer();
                this.b = spatializer;
                this.c = spatializer.getImmersiveAudioLevel() != 0;
                sb2 sb2Var = new sb2(cc2Var, i2);
                this.e = sb2Var;
                Looper looperMyLooper = Looper.myLooper();
                bxb.n(looperMyLooper);
                Handler handler = new Handler(looperMyLooper);
                this.d = handler;
                spatializer.addOnSpatializerStateChangedListener(new f62(handler, 1), sb2Var);
                return;
            }
        }
        this.b = null;
        this.c = false;
        this.d = null;
        this.e = null;
    }

    public static tb2 g(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return new tb2(audioManager.getSpatializer());
    }

    public boolean a(c20 c20Var, ox3 ox3Var) {
        String str = ox3Var.l;
        int i2 = ox3Var.y;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str) && i2 == 16) {
            i2 = 12;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iya.k(i2));
        int i3 = ox3Var.z;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        return this.b.canBeSpatialized((AudioAttributes) c20Var.a().b, channelMask.build());
    }

    public boolean b(d20 d20Var, b bVar) {
        String str = bVar.n;
        String str2 = bVar.n;
        int i2 = bVar.D;
        if (Objects.equals(str, MimeTypes.AUDIO_E_AC3_JOC)) {
            if (i2 == 16) {
                i2 = 12;
            }
        } else if (Objects.equals(str2, "audio/iamf")) {
            if (i2 == -1) {
                i2 = 6;
            }
        } else if (Objects.equals(str2, "audio/ac4") && (i2 == 18 || i2 == 21)) {
            i2 = 24;
        }
        int iS = jya.s(i2);
        if (iS == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iS);
        int i3 = bVar.E;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        Spatializer spatializer = this.b;
        spatializer.getClass();
        return spatializer.canBeSpatialized((AudioAttributes) d20Var.a().b, channelMask.build());
    }

    public void c(dc2 dc2Var, Looper looper) {
        if (((sb2) this.e) == null && this.d == null) {
            this.e = new sb2(dc2Var, 1);
            Handler handler = new Handler(looper);
            this.d = handler;
            this.b.addOnSpatializerStateChangedListener(new f62(handler, 1), (sb2) this.e);
        }
    }

    public final boolean d() {
        switch (this.a) {
            case 0:
                Spatializer spatializer = this.b;
                spatializer.getClass();
                return spatializer.isAvailable();
            default:
                return this.b.isAvailable();
        }
    }

    public final boolean e() {
        switch (this.a) {
            case 0:
                Spatializer spatializer = this.b;
                spatializer.getClass();
                return spatializer.isEnabled();
            default:
                return this.b.isEnabled();
        }
    }

    public final void f() {
        sb2 sb2Var;
        switch (this.a) {
            case 0:
                Handler handler = this.d;
                Spatializer spatializer = this.b;
                if (spatializer != null && (sb2Var = (sb2) this.e) != null && handler != null) {
                    spatializer.removeOnSpatializerStateChangedListener(sb2Var);
                    handler.removeCallbacksAndMessages(null);
                    break;
                }
                break;
            default:
                sb2 sb2Var2 = (sb2) this.e;
                if (sb2Var2 != null && this.d != null) {
                    this.b.removeOnSpatializerStateChangedListener(sb2Var2);
                    Handler handler2 = this.d;
                    int i2 = iya.a;
                    handler2.removeCallbacksAndMessages(null);
                    this.d = null;
                    this.e = null;
                    break;
                }
                break;
        }
    }

    public tb2(Spatializer spatializer) {
        this.b = spatializer;
        this.c = spatializer.getImmersiveAudioLevel() != 0;
    }
}
