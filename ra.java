package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ra extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final FragmentContainerView q;
    public final RecyclerView r;
    public final RadioGroup s;
    public final Space t;
    public final uw4 u;
    public long v;

    static {
        rl7 rl7Var = new rl7(9);
        w = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 2);
        sparseIntArray.put(R.id.rg_image_process_quality, 3);
        sparseIntArray.put(R.id.rb_image_process_quality_80, 4);
        sparseIntArray.put(R.id.rb_image_process_quality_90, 5);
        sparseIntArray.put(R.id.rb_image_process_quality_original, 6);
        sparseIntArray.put(R.id.space, 7);
        sparseIntArray.put(R.id.fc_web_checkin, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 9, w, x);
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[8];
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        RadioGroup radioGroup = (RadioGroup) objArrM[3];
        Space space = (Space) objArrM[7];
        uw4 uw4Var = (uw4) objArrM[1];
        this.q = fragmentContainerView;
        this.r = recyclerView;
        this.s = radioGroup;
        this.t = space;
        this.u = uw4Var;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
        this.u.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
                    return true;
                }
                return this.u.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 2L;
        }
        this.u.k();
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
            this.v |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.u.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
