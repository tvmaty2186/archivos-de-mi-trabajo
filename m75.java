package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.bean.CouponBean;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m75 extends w7b {
    public static final SparseIntArray A;
    public final RoundImageView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final View w;
    public final View x;
    public CouponBean y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_left_bg, 2);
        sparseIntArray.put(R.id.v_right_bg, 3);
        sparseIntArray.put(R.id.iv_poster, 4);
        sparseIntArray.put(R.id.tv_name, 5);
        sparseIntArray.put(R.id.tv_expires, 6);
        sparseIntArray.put(R.id.iv_coupon, 7);
        sparseIntArray.put(R.id.v_btn, 8);
        sparseIntArray.put(R.id.iv_play, 9);
        sparseIntArray.put(R.id.tv_btn, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, A);
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        TextView textView = (TextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[1];
        TextView textView3 = (TextView) objArrM[6];
        TextView textView4 = (TextView) objArrM[5];
        View view2 = (View) objArrM[8];
        View view3 = (View) objArrM[2];
        View view4 = (View) objArrM[3];
        this.q = roundImageView;
        this.r = textView;
        this.s = textView2;
        this.t = textView3;
        this.u = textView4;
        this.v = view2;
        this.w = view3;
        this.x = view4;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String strH;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        CouponBean couponBean = this.y;
        long j2 = j & 3;
        if (j2 != 0) {
            strH = jl5.h("x", String.valueOf(couponBean != null ? couponBean.getRemain() : 0));
        } else {
            strH = null;
        }
        if (j2 != 0) {
            sa2.O(this.s, strH);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 2L;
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
        this.y = (CouponBean) obj;
        synchronized (this) {
            this.z |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
