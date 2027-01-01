package defpackage;

import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.SystemComponent;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class i54 implements jw0, d8c, j7c, o, k8c, ji3, s43, z4c {
    public final b a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public volatile boolean c = true;

    public i54(b bVar) {
        this.a = bVar;
    }

    public void g(SystemComponent systemComponent, a91 a91Var) {
        this.a.b(EventType.OnClickResolved, systemComponent, oz.v(new Object[]{systemComponent, a91Var}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        CopyOnWriteArrayList<h54> copyOnWriteArrayList = this.b;
        for (h54 h54Var : copyOnWriteArrayList) {
            h54Var.a = Math.max(h54Var.b - System.currentTimeMillis(), 0L);
            gra.a.getClass();
            try {
                if (h54Var instanceof qz0) {
                    ((qz0) h54Var).a(true);
                }
            } catch (Throwable unused) {
            }
            foa.a.removeCallbacks(h54Var);
        }
        copyOnWriteArrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        for (h54 h54Var : this.b) {
            long j = h54Var.a;
            if (j > 0) {
                gra.a.getClass();
                try {
                    if (h54Var instanceof qz0) {
                        ((qz0) h54Var).a(false);
                    }
                } catch (Throwable unused) {
                }
                foa.a.postDelayed(h54Var, j);
            } else {
                gra.a(h54Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        for (h54 h54Var : this.b) {
            h54Var.a = Math.max(h54Var.b - System.currentTimeMillis(), 0L);
            gra.a.getClass();
            try {
                if (h54Var instanceof qz0) {
                    ((qz0) h54Var).a(true);
                }
            } catch (Throwable unused) {
            }
            foa.a.removeCallbacks(h54Var);
        }
    }

    public abstract String o();

    public void a(Integer num) {
    }

    @Override // defpackage.k8c
    public void c(long j, long j2, float f) {
    }

    @Override // defpackage.z4c
    public void c() {
    }

    @Override // defpackage.o
    public void l() {
    }

    @Override // defpackage.s43
    public void n() {
    }

    @Override // defpackage.d8c
    public void pause() {
    }

    @Override // defpackage.d8c
    public void play() {
    }

    @Override // defpackage.ji3
    public void a(String str) {
    }

    public void d(Integer num) {
    }

    public void h(boolean z) {
    }
}
