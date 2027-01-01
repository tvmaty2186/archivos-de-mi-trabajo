package defpackage;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a62 {
    public final ox3 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f30[] f31i;

    public a62(ox3 ox3Var, int i2, int i3, int i4, int i5, int i6, int i7, int i8, f30[] f30VarArr) {
        this.a = ox3Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.f30h = i8;
        this.f31i = f30VarArr;
    }

    public static AudioAttributes c(c20 c20Var, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) c20Var.a().b;
    }

    public final AudioTrack a(boolean z, c20 c20Var, int i2) throws AudioSink$InitializationException {
        int i3 = this.c;
        try {
            AudioTrack audioTrackB = b(z, c20Var, i2);
            int state = audioTrackB.getState();
            if (state == 1) {
                return audioTrackB;
            }
            try {
                audioTrackB.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.e, this.f, this.f30h, this.a, i3 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink$InitializationException(0, this.e, this.f, this.f30h, this.a, i3 == 1, e);
        }
    }

    public final AudioTrack b(boolean z, c20 c20Var, int i2) {
        int i3 = iya.a;
        int i4 = this.g;
        int i5 = this.f;
        int i6 = this.e;
        if (i3 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(c(c20Var, z)).setAudioFormat(j62.e(i6, i5, i4)).setTransferMode(1).setBufferSizeInBytes(this.f30h).setSessionId(i2).setOffloadedPlayback(this.c == 1).build();
        }
        if (i3 >= 21) {
            return new AudioTrack(c(c20Var, z), j62.e(i6, i5, i4), this.f30h, 1, i2);
        }
        int iQ = iya.q(c20Var.c);
        if (i2 == 0) {
            return new AudioTrack(iQ, this.e, this.f, this.g, this.f30h, 1);
        }
        return new AudioTrack(iQ, this.e, this.f, this.g, this.f30h, 1, i2);
    }
}
