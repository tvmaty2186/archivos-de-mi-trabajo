package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class la extends w7b {
    public static final rl7 s;
    public static final SparseIntArray t;
    public final ww4 q;
    public long r;

    static {
        rl7 rl7Var = new rl7(3);
        s = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 3, s, t);
        ww4 ww4Var = (ww4) objArrM[1];
        this.q = ww4Var;
        this.r = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.r = 0L;
        }
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.r != 0) {
                    return true;
                }
                return this.q.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.r = 2L;
        }
        this.q.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
