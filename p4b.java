package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class p4b {
    public final /* synthetic */ int a;
    public boolean b;
    public Surface c;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3856i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public final Object p;
    public final m4b q;
    public final Object r;

    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    public p4b(Context context, int i2) {
        m4b l4bVar;
        DisplayManager displayManager;
        DisplayManager displayManager2;
        this.a = i2;
        switch (i2) {
            case 1:
                gp3 gp3Var = new gp3();
                gp3Var.d = new fp3(1);
                gp3Var.e = new fp3(1);
                gp3Var.b = C.TIME_UNSET;
                this.p = gp3Var;
                if (context != null) {
                    Context applicationContext = context.getApplicationContext();
                    l4bVar = (iya.a < 17 || (displayManager = (DisplayManager) applicationContext.getSystemService("display")) == null) ? null : new l4b(displayManager);
                    if (l4bVar == null) {
                        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                        if (windowManager != null) {
                            l4bVar = new du4(windowManager);
                        } else {
                            l4bVar = null;
                        }
                    }
                } else {
                    l4bVar = null;
                }
                this.q = l4bVar;
                this.r = l4bVar != null ? o4b.e : null;
                this.f3856i = C.TIME_UNSET;
                this.j = C.TIME_UNSET;
                this.d = -1.0f;
                this.g = 1.0f;
                this.f3855h = 0;
                break;
            default:
                gp3 gp3Var2 = new gp3();
                gp3Var2.d = new fp3(0);
                gp3Var2.e = new fp3(0);
                gp3Var2.b = C.TIME_UNSET;
                this.p = gp3Var2;
                l4b l4bVar2 = (context == null || (displayManager2 = (DisplayManager) context.getSystemService("display")) == null) ? null : new l4b(this, displayManager2);
                this.q = l4bVar2;
                this.r = l4bVar2 != null ? n4b.e : null;
                this.f3856i = C.TIME_UNSET;
                this.j = C.TIME_UNSET;
                this.d = -1.0f;
                this.g = 1.0f;
                this.f3855h = 0;
                break;
        }
    }

    public static void a(p4b p4bVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            p4bVar.f3856i = refreshRate;
            p4bVar.j = (refreshRate * 80) / 100;
        } else {
            te6.J0("Unable to query display refresh rate");
            p4bVar.f3856i = C.TIME_UNSET;
            p4bVar.j = C.TIME_UNSET;
        }
    }

    public final void b() {
        Surface surface;
        Surface surface2;
        switch (this.a) {
            case 0:
                if (jya.a >= 30 && (surface = this.c) != null && this.f3855h != Integer.MIN_VALUE && this.f != 0.0f) {
                    this.f = 0.0f;
                    ci2.l(surface, 0.0f);
                    break;
                }
                break;
            default:
                if (iya.a >= 30 && (surface2 = this.c) != null && this.f3855h != Integer.MIN_VALUE && this.f != 0.0f) {
                    this.f = 0.0f;
                    k4b.a(surface2, 0.0f);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    public final void c() {
        float f;
        float f2;
        float f3;
        float f4;
        int i2 = this.a;
        long j = C.TIME_UNSET;
        Object obj = this.p;
        switch (i2) {
            case 0:
                gp3 gp3Var = (gp3) obj;
                if (jya.a >= 30 && this.c != null) {
                    if (!((fp3) gp3Var.d).a()) {
                        f = this.d;
                    } else if (((fp3) gp3Var.d).a()) {
                        fp3 fp3Var = (fp3) gp3Var.d;
                        long j2 = fp3Var.f;
                        f = (float) (1.0E9d / (j2 != 0 ? fp3Var.g / j2 : 0L));
                    } else {
                        f = -1.0f;
                    }
                    float f5 = this.e;
                    if (f != f5) {
                        if (f != -1.0f && f5 != -1.0f) {
                            if (((fp3) gp3Var.d).a()) {
                                if (((fp3) gp3Var.d).a()) {
                                    j = ((fp3) gp3Var.d).g;
                                }
                                if (j >= 5000000000L) {
                                    f2 = 0.02f;
                                } else {
                                    f2 = 1.0f;
                                }
                            } else {
                                f2 = 1.0f;
                            }
                            if (Math.abs(f - this.e) < f2) {
                            }
                        } else if (f == -1.0f && gp3Var.c < 30) {
                        }
                        this.e = f;
                        d(false);
                        break;
                    }
                }
                break;
            default:
                gp3 gp3Var2 = (gp3) obj;
                if (iya.a >= 30 && this.c != null) {
                    if (!((fp3) gp3Var2.d).a()) {
                        f3 = this.d;
                    } else if (((fp3) gp3Var2.d).a()) {
                        fp3 fp3Var2 = (fp3) gp3Var2.d;
                        long j3 = fp3Var2.f;
                        f3 = (float) (1.0E9d / (j3 != 0 ? fp3Var2.g / j3 : 0L));
                    } else {
                        f3 = -1.0f;
                    }
                    float f6 = this.e;
                    if (f3 != f6) {
                        if (f3 != -1.0f && f6 != -1.0f) {
                            if (((fp3) gp3Var2.d).a()) {
                                if (((fp3) gp3Var2.d).a()) {
                                    j = ((fp3) gp3Var2.d).g;
                                }
                                if (j >= 5000000000L) {
                                    f4 = 0.02f;
                                } else {
                                    f4 = 1.0f;
                                }
                            } else {
                                f4 = 1.0f;
                            }
                            if (Math.abs(f3 - this.e) < f4) {
                            }
                        } else if (f3 == -1.0f && gp3Var2.c < 30) {
                        }
                        this.e = f3;
                        d(false);
                        break;
                    }
                }
                break;
        }
    }

    public final void d(boolean z) {
        Surface surface;
        Surface surface2;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                if (jya.a >= 30 && (surface = this.c) != null && this.f3855h != Integer.MIN_VALUE) {
                    if (this.b) {
                        float f2 = this.e;
                        if (f2 != -1.0f) {
                            f = f2 * this.g;
                        }
                    }
                    if (z || this.f != f) {
                        this.f = f;
                        ci2.l(surface, f);
                    }
                    break;
                }
                break;
            default:
                if (iya.a >= 30 && (surface2 = this.c) != null && this.f3855h != Integer.MIN_VALUE) {
                    if (this.b) {
                        float f3 = this.e;
                        if (f3 != -1.0f) {
                            f = f3 * this.g;
                        }
                    }
                    if (z || this.f != f) {
                        this.f = f;
                        k4b.a(surface2, f);
                    }
                    break;
                }
                break;
        }
    }
}
