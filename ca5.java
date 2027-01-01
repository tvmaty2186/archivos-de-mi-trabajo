package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ca5 extends w7b implements be7 {
    public xf4 q;
    public final LinearLayout r;
    public final g5 s;
    public long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 1, null, null);
        this.t = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        this.r = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.s = new g5(this, 6);
        k();
    }

    @Override // defpackage.be7
    public final void a(View view) {
        xf4 xf4Var = this.q;
        if (xf4Var != null) {
            xf4Var.j(view);
        }
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        if ((j & 2) != 0) {
            this.r.setOnClickListener(this.s);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.q = (xf4) obj;
        synchronized (this) {
            this.t |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
