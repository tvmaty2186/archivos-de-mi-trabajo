package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class vyb implements j7c, o, s43 {
    public final vxb a;
    public final a b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicLong g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public iqb f4429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4430i;
    public Uri j;
    public long k;
    public long l;

    public vyb(Context context) {
        context.getClass();
        this.a = new vxb(this);
        this.b = new a(context);
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicLong(-1L);
        this.k = -1L;
    }

    @Override // defpackage.j7c
    public final void a(Integer num) {
        a aVar = this.b;
        aVar.c.set(true);
        aVar.c();
        try {
            n(1.0f);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        if (this.f.compareAndSet(false, true)) {
            a aVar = this.b;
            aVar.c.set(false);
            aVar.b();
            iqb iqbVar = this.f4429h;
            if (iqbVar != null) {
                uyb uybVar = (uyb) iqbVar.b;
                VideoMeasurer videoMeasurer = uybVar.x;
                if (videoMeasurer != null) {
                    videoMeasurer.onMediaCompleted();
                }
                uybVar.a.b(EventType.OnComplete, null, null);
            }
        }
    }

    public abstract long c();

    @Override // defpackage.j7c
    public final void d(Integer num) {
        a aVar = this.b;
        aVar.c.set(false);
        aVar.b();
        try {
            n(0.0f);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public abstract void e(float f);

    public abstract void f(long j);

    public final void g(boolean z, Long l) {
        iqb iqbVar;
        if (l != null) {
            try {
                this.l = l.longValue();
            } catch (Exception e) {
                eb3 eb3Var = new eb3(e);
                if (this.f4430i) {
                    j(eb3Var);
                    return;
                } else {
                    if (this.f.get() || (iqbVar = this.f4429h) == null) {
                        return;
                    }
                    ((uyb) iqbVar.b).E(eb3Var);
                    return;
                }
            }
        }
        if (z) {
            if (l != null) {
                try {
                    f(l.longValue());
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                }
            }
            z();
            return;
        }
        t();
        Uri uri = this.j;
        if (uri != null) {
            k(uri);
        }
        s();
    }

    public abstract long h();

    public final void i(float f) {
        iqb iqbVar;
        VideoMeasurer videoMeasurer;
        iqb iqbVar2;
        boolean z = f == 0.0f;
        boolean zCompareAndSet = this.d.compareAndSet(!z, z);
        AtomicBoolean atomicBoolean = this.f;
        if (zCompareAndSet && !atomicBoolean.get() && (iqbVar2 = this.f4429h) != null) {
            uyb uybVar = (uyb) iqbVar2.b;
            View viewB = uybVar.B();
            Integer numValueOf = viewB != null ? Integer.valueOf(viewB.getId()) : null;
            b bVar = uybVar.a;
            if (z) {
                bVar.b(EventType.OnMute, numValueOf, cd1.j(numValueOf));
            } else {
                bVar.b(EventType.OnUnMute, numValueOf, cd1.j(numValueOf));
            }
        }
        if (atomicBoolean.get() || (iqbVar = this.f4429h) == null || (videoMeasurer = ((uyb) iqbVar.b).x) == null) {
            return;
        }
        videoMeasurer.onMediaVolumeChanged(f);
    }

    public final void j(eb3 eb3Var) {
        if (this.f.get()) {
            return;
        }
        iqb iqbVar = this.f4429h;
        if (iqbVar != null) {
            uyb uybVar = (uyb) iqbVar.b;
            VideoMeasurer videoMeasurer = uybVar.x;
            if (videoMeasurer != null) {
                videoMeasurer.onError(eb3Var);
            }
            uybVar.g.d(uybVar, eb3Var);
        }
        b();
    }

    public abstract void k(Uri uri);

    public final void l(Long l) {
        iqb iqbVar;
        if (l == null || this.g.getAndSet(l.longValue()) == l.longValue() || this.f.get() || (iqbVar = this.f4429h) == null) {
            return;
        }
        b bVar = ((uyb) iqbVar.b).a;
        long j = this.k;
        bVar.b(EventType.OnProgress, Long.valueOf(j), cd1.i(Long.valueOf(j), l));
    }

    public abstract float m();

    @Override // defpackage.s43
    public final void n() {
        iqb iqbVar;
        if (!this.f4430i || this.f.get()) {
            return;
        }
        try {
            this.e.set(false);
            y();
            this.l = c();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        try {
            f(this.k);
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
        }
        if (this.f.get() || (iqbVar = this.f4429h) == null) {
            return;
        }
        uyb uybVar = (uyb) iqbVar.b;
        VideoMeasurer videoMeasurer = uybVar.x;
        if (videoMeasurer != null) {
            videoMeasurer.onMediaSkipped();
        }
        uybVar.a.b(EventType.OnSkip, null, null);
    }

    public abstract void o();

    public abstract boolean p();

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public abstract View u();

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        iqb iqbVar;
        this.b.b();
        if (!this.f.get() && (iqbVar = this.f4429h) != null) {
            uyb uybVar = (uyb) iqbVar.b;
            VideoMeasurer videoMeasurer = uybVar.x;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaPaused();
            }
            uybVar.a.b(EventType.OnPause, null, null);
        }
        vxb vxbVar = this.a;
        ((AtomicBoolean) vxbVar.b).set(false);
        gra.a.getClass();
        try {
            if (vxbVar instanceof qz0) {
                ((qz0) vxbVar).a(true);
            }
        } catch (Throwable unused) {
        }
        foa.a.removeCallbacks(vxbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w() {
        iqb iqbVar;
        a aVar = this.b;
        if (aVar.c.get()) {
            aVar.c();
        }
        AtomicBoolean atomicBoolean = this.f;
        if (!atomicBoolean.get() && (iqbVar = this.f4429h) != null) {
            uyb uybVar = (uyb) iqbVar.b;
            uybVar.s();
            VideoMeasurer videoMeasurer = uybVar.x;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaResumed();
            }
            uybVar.a.b(EventType.OnResume, null, null);
        }
        if (atomicBoolean.get()) {
            return;
        }
        vxb vxbVar = this.a;
        ((AtomicBoolean) vxbVar.b).set(false);
        gra.a.getClass();
        try {
            if (vxbVar instanceof qz0) {
                ((qz0) vxbVar).a(true);
            }
        } catch (Throwable unused) {
        }
        foa.a.removeCallbacks(vxbVar);
        ((AtomicBoolean) vxbVar.b).set(true);
        gra.a(vxbVar);
    }

    public final void x() {
        iqb iqbVar;
        try {
            this.k = h();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        if (this.e.compareAndSet(true, false)) {
            g(true, Long.valueOf(this.l));
        }
        if (this.c.compareAndSet(false, true) && (iqbVar = this.f4429h) != null) {
            uyb uybVar = (uyb) iqbVar.b;
            VideoMeasurer videoMeasurer = uybVar.x;
            if (videoMeasurer != null) {
                videoMeasurer.onViewReady(u());
            }
            uybVar.g.c(uybVar);
            uybVar.q();
        }
    }

    public void y() {
        q();
    }

    public void z() {
        r();
    }

    @Override // defpackage.o
    public final void l() {
        try {
            this.f.set(false);
            ((AtomicInteger) this.a.c).set(0);
            this.e.set(true);
            g(false, 0L);
        } catch (Exception e) {
            j(new eb3(e));
        }
    }

    public void n(float f) {
        e(f);
    }
}
