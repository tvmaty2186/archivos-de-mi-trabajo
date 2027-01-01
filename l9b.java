package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l9b extends w7b {
    public static final rl7 B;
    public static final SparseIntArray C;
    public long A;
    public final vf5 q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(11);
        B = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"item_vip_ais_expired_layout"}, new int[]{R.layout.item_vip_ais_expired_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.iv_crown, 2);
        sparseIntArray.put(R.id.tv_vip_type, 3);
        sparseIntArray.put(R.id.tv_vip_expire_time, 4);
        sparseIntArray.put(R.id.tv_vip_des, 5);
        sparseIntArray.put(R.id.cl_vip_point, 6);
        sparseIntArray.put(R.id.tv_my_point, 7);
        sparseIntArray.put(R.id.iv_arrow, 8);
        sparseIntArray.put(R.id.iv_diamond, 9);
        sparseIntArray.put(R.id.tv_vip_points, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 11, B, C);
        vf5 vf5Var = (vf5) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[6];
        ImageView imageView = (ImageView) objArrM[8];
        ImageView imageView2 = (ImageView) objArrM[2];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[4];
        TextView textView4 = (TextView) objArrM[10];
        TextView textView5 = (TextView) objArrM[3];
        this.q = vf5Var;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = imageView;
        this.u = imageView2;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = textView5;
        this.A = -1L;
        if (vf5Var != null) {
            vf5Var.f4466i = this;
        }
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 2L;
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
            this.A |= 1;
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
