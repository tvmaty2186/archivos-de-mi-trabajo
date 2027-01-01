package defpackage;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c10 implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ rc6 b;

    public /* synthetic */ c10(sb6 sb6Var, rc6 rc6Var, int i2) {
        this.a = i2;
        this.b = rc6Var;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        int i2 = this.a;
        rc6 rc6Var = this.b;
        switch (i2) {
            case 0:
                Handler handler = rc6Var.b;
                if (iya.a < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    tc6 tc6Var = (tc6) rc6Var.c;
                    if (rc6Var == tc6Var.l1) {
                        if (j == Long.MAX_VALUE) {
                            tc6Var.x0 = true;
                        } else {
                            try {
                                tc6Var.k0(j);
                                tc6Var.s0();
                                tc6Var.z0.f++;
                                tc6Var.r0();
                                tc6Var.T(j);
                            } catch (ExoPlaybackException e) {
                                tc6Var.y0 = e;
                                return;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                Handler handler2 = rc6Var.b;
                if (iya.a < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    tc6 tc6Var2 = (tc6) rc6Var.c;
                    if (rc6Var == tc6Var2.l1) {
                        if (j == Long.MAX_VALUE) {
                            tc6Var2.x0 = true;
                        } else {
                            try {
                                tc6Var2.k0(j);
                                tc6Var2.s0();
                                tc6Var2.z0.f++;
                                tc6Var2.r0();
                                tc6Var2.T(j);
                            } catch (ExoPlaybackException e2) {
                                tc6Var2.y0 = e2;
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
