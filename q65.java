package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RewardCoinsCountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q65 extends w7b {
    public static final SparseIntArray x;
    public final ConstraintLayout q;
    public final ImageView r;
    public final TextView s;
    public final RewardCoinsCountDownText t;
    public final TextView u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.v_divider, 1);
        sparseIntArray.put(R.id.tv_expires, 2);
        sparseIntArray.put(R.id.tv_bonus_validity_desc, 3);
        sparseIntArray.put(R.id.tv_bonus_count, 4);
        sparseIntArray.put(R.id.iv_bonus_icon, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[5];
        TextView textView = (TextView) objArrM[4];
        RewardCoinsCountDownText rewardCoinsCountDownText = (RewardCoinsCountDownText) objArrM[3];
        TextView textView2 = (TextView) objArrM[2];
        View view2 = (View) objArrM[1];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = textView;
        this.t = rewardCoinsCountDownText;
        this.u = textView2;
        this.v = view2;
        this.w = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
