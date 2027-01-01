package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.google.common.base.e;
import io.bidmachine.media3.exoplayer.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class u20 {
    public final k2a a;
    public final Handler b;
    public a c;
    public d20 d;
    public int f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w20 f4251h;
    public float g = 1.0f;
    public int e = 0;

    public u20(Context context, Looper looper, a aVar) {
        this.a = e.f(new r20(context, 0));
        this.c = aVar;
        this.b = new Handler(looper);
    }

    public final void a() {
        int i2 = this.e;
        if (i2 == 1 || i2 == 0 || this.f4251h == null) {
            return;
        }
        x20.b((AudioManager) this.a.get(), this.f4251h);
    }

    public final void b(int i2) {
        if (this.e == i2) {
            return;
        }
        this.e = i2;
        float f = i2 == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        a aVar = this.c;
        if (aVar != null) {
            aVar.f3206h.e(34);
        }
    }

    public final int c(int i2, boolean z) {
        int i3;
        rq9 rq9Var;
        boolean z2 = false;
        if (i2 == 1 || (i3 = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        int i4 = this.e;
        if (z) {
            if (i4 != 2) {
                w20 w20Var = this.f4251h;
                if (w20Var == null) {
                    if (w20Var == null) {
                        rq9Var = new rq9();
                        rq9Var.c = d20.c;
                        rq9Var.b = i3;
                    } else {
                        rq9 rq9Var2 = new rq9();
                        rq9Var2.b = w20Var.a;
                        rq9Var2.c = w20Var.d;
                        rq9Var2.a = w20Var.e;
                        rq9Var = rq9Var2;
                    }
                    d20 d20Var = this.d;
                    if (d20Var != null && d20Var.a == 1) {
                        z2 = true;
                    }
                    d20Var.getClass();
                    rq9Var.c = d20Var;
                    rq9Var.a = z2;
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: q20
                        @Override // android.media.AudioManager.OnAudioFocusChangeListener
                        public final void onAudioFocusChange(int i5) {
                            d20 d20Var2;
                            u20 u20Var = this.a;
                            u20Var.getClass();
                            if (i5 == -3 || i5 == -2) {
                                if (i5 != -2 && ((d20Var2 = u20Var.d) == null || d20Var2.a != 1)) {
                                    u20Var.b(4);
                                    return;
                                }
                                a aVar = u20Var.c;
                                if (aVar != null) {
                                    m5a m5aVar = aVar.f3206h;
                                    m5aVar.getClass();
                                    k5a k5aVarB = m5a.b();
                                    k5aVarB.a = m5aVar.a.obtainMessage(33, 0, 0);
                                    k5aVarB.b();
                                }
                                u20Var.b(3);
                                return;
                            }
                            if (i5 == -1) {
                                a aVar2 = u20Var.c;
                                if (aVar2 != null) {
                                    m5a m5aVar2 = aVar2.f3206h;
                                    m5aVar2.getClass();
                                    k5a k5aVarB2 = m5a.b();
                                    k5aVarB2.a = m5aVar2.a.obtainMessage(33, -1, 0);
                                    k5aVarB2.b();
                                }
                                u20Var.a();
                                u20Var.b(1);
                                return;
                            }
                            if (i5 != 1) {
                                ij6.t(i5, "Unknown focus change type: ");
                                return;
                            }
                            u20Var.b(2);
                            a aVar3 = u20Var.c;
                            if (aVar3 != null) {
                                m5a m5aVar3 = aVar3.f3206h;
                                m5aVar3.getClass();
                                k5a k5aVarB3 = m5a.b();
                                k5aVarB3.a = m5aVar3.a.obtainMessage(33, 1, 0);
                                k5aVarB3.b();
                            }
                        }
                    };
                    Handler handler = this.b;
                    handler.getClass();
                    this.f4251h = new w20(rq9Var.b, onAudioFocusChangeListener, handler, (d20) rq9Var.c, rq9Var.a);
                }
                if (x20.L((AudioManager) this.a.get(), this.f4251h) == 1) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (i4 == 1) {
                return -1;
            }
            if (i4 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
