package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class so5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ImageView q;
    public final AppCompatTextView r;
    public final LinearLayout s;
    public final ImageView t;
    public final ConstraintLayout u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.main_contain, 1);
        sparseIntArray.put(R.id.tv_recommend_title, 2);
        sparseIntArray.put(R.id.tv_reward_amount, 3);
        sparseIntArray.put(R.id.tv_expire_time, 4);
        sparseIntArray.put(R.id.tv_description, 5);
        sparseIntArray.put(R.id.fl_play_btn, 6);
        sparseIntArray.put(R.id.iv_watch, 7);
        sparseIntArray.put(R.id.tv_watch_tips, 8);
        sparseIntArray.put(R.id.exit_btn, 9);
        sparseIntArray.put(R.id.iv_icon, 10);
        sparseIntArray.put(R.id.coupon_mark, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, B);
        ImageView imageView = (ImageView) objArrM[11];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[1];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView6 = (AppCompatTextView) objArrM[8];
        this.q = imageView;
        this.r = appCompatTextView;
        this.s = linearLayout;
        this.t = imageView2;
        this.u = constraintLayout2;
        this.v = appCompatTextView2;
        this.w = appCompatTextView3;
        this.x = appCompatTextView4;
        this.y = appCompatTextView5;
        this.z = appCompatTextView6;
        this.A = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 1L;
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
