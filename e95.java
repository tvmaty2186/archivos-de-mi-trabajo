package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e95 extends w7b implements be7 {
    public final /* synthetic */ int q;
    public xf4 r;
    public final FrameLayout s;
    public final g5 t;
    public long u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e95(int i2, View view) {
        super(view, 0, null);
        this.q = i2;
        switch (i2) {
            case 1:
                Object[] objArrM = w7b.m(view, 1, null, null);
                super(view, 0, null);
                this.u = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrM[0];
                this.s = frameLayout;
                frameLayout.setTag(null);
                view.setTag(R.id.dataBinding, this);
                this.t = new g5(this, 6);
                k();
                break;
            default:
                Object[] objArrM2 = w7b.m(view, 1, null, null);
                this.u = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrM2[0];
                this.s = frameLayout2;
                frameLayout2.setTag(null);
                view.setTag(R.id.dataBinding, this);
                this.t = new g5(this, 6);
                k();
                break;
        }
    }

    @Override // defpackage.be7
    public final void a(View view) {
        switch (this.q) {
            case 0:
                xf4 xf4Var = this.r;
                if (xf4Var != null) {
                    xf4Var.j(view);
                }
                break;
            default:
                xf4 xf4Var2 = this.r;
                if (xf4Var2 != null) {
                    xf4Var2.j(view);
                }
                break;
        }
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        long j2;
        switch (this.q) {
            case 0:
                synchronized (this) {
                    j = this.u;
                    this.u = 0L;
                    break;
                }
                if ((j & 2) != 0) {
                    this.s.setOnClickListener(this.t);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j2 = this.u;
                    this.u = 0L;
                    break;
                }
                if ((j2 & 2) != 0) {
                    this.s.setOnClickListener(this.t);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        switch (this.q) {
            case 0:
                synchronized (this) {
                    try {
                        return this.u != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.u != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        switch (this.q) {
            case 0:
                synchronized (this) {
                    this.u = 2L;
                    break;
                }
                q();
                return;
            default:
                synchronized (this) {
                    this.u = 2L;
                    break;
                }
                q();
                return;
        }
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        switch (this.q) {
        }
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        switch (this.q) {
            case 0:
                if (4 != i2) {
                    return false;
                }
                this.r = (xf4) obj;
                synchronized (this) {
                    this.u |= 1;
                    break;
                }
                notifyPropertyChanged(4);
                q();
                return true;
            default:
                if (4 != i2) {
                    return false;
                }
                this.r = (xf4) obj;
                synchronized (this) {
                    this.u |= 1;
                    break;
                }
                notifyPropertyChanged(4);
                q();
                return true;
        }
    }
}
