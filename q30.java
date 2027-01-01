package defpackage;

import android.media.AudioTrack;
import com.facebook.g0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q30 {
    public final /* synthetic */ int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final Object g;

    public q30(AudioTrack audioTrack, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                if (iya.a < 19) {
                    this.g = null;
                    b(3);
                } else {
                    this.g = new o30(audioTrack);
                    a();
                }
                break;
            default:
                this.g = new p30(audioTrack);
                a();
                break;
        }
    }

    public final void a() {
        switch (this.a) {
            case 0:
                if (((p30) this.g) != null) {
                    b(0);
                }
                break;
            default:
                if (((o30) this.g) != null) {
                    b(0);
                }
                break;
        }
    }

    public final void b(int i2) {
        switch (this.a) {
            case 0:
                this.b = i2;
                if (i2 == 0) {
                    this.e = 0L;
                    this.f = -1L;
                    this.c = System.nanoTime() / 1000;
                    this.d = 10000L;
                } else if (i2 == 1) {
                    this.d = 10000L;
                } else if (i2 == 2 || i2 == 3) {
                    this.d = 10000000L;
                } else if (i2 != 4) {
                    g0.e();
                } else {
                    this.d = 500000L;
                }
                break;
            default:
                this.b = i2;
                if (i2 == 0) {
                    this.e = 0L;
                    this.f = -1L;
                    this.c = System.nanoTime() / 1000;
                    this.d = 10000L;
                } else if (i2 == 1) {
                    this.d = 10000L;
                } else if (i2 == 2 || i2 == 3) {
                    this.d = 10000000L;
                } else if (i2 != 4) {
                    g0.e();
                } else {
                    this.d = 500000L;
                }
                break;
        }
    }
}
