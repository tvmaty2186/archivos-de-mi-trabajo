package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mk2 extends w7b {
    public static final SparseIntArray v;
    public final AppCompatImageView q;
    public final LinearLayout r;
    public final AppCompatTextView s;
    public final TextView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.ll_root, 1);
        sparseIntArray.put(R.id.tv_reward_amount, 2);
        sparseIntArray.put(R.id.tv_go_login, 3);
        sparseIntArray.put(R.id.iv_close, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        TextView textView = (TextView) objArrM[2];
        this.q = appCompatImageView;
        this.r = linearLayout;
        this.s = appCompatTextView;
        this.t = textView;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
