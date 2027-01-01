package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pj2 extends w7b {
    public static final SparseIntArray F;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public long E;
    public final ConstraintLayout q;
    public final View r;
    public final AppCompatImageView s;
    public final ImageView t;
    public final RoundImageView u;
    public final RelativeLayout v;
    public final ScrollView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.rl_content, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.iv_compensation, 3);
        sparseIntArray.put(R.id.tv_bonus, 4);
        sparseIntArray.put(R.id.cl_specify_coupon_view, 5);
        sparseIntArray.put(R.id.iv_poster, 6);
        sparseIntArray.put(R.id.tv_book_name, 7);
        sparseIntArray.put(R.id.tv_coupons_valid, 8);
        sparseIntArray.put(R.id.iv_icon_coupon, 9);
        sparseIntArray.put(R.id.tv_coupons_num, 10);
        sparseIntArray.put(R.id.scroll_content, 11);
        sparseIntArray.put(R.id.tv_content, 12);
        sparseIntArray.put(R.id.content_gradient_bg, 13);
        sparseIntArray.put(R.id.tv_claim, 14);
        sparseIntArray.put(R.id.iv_close, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[5];
        View view2 = (View) objArrM[13];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[15];
        ImageView imageView = (ImageView) objArrM[3];
        RoundImageView roundImageView = (RoundImageView) objArrM[6];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[1];
        ScrollView scrollView = (ScrollView) objArrM[11];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[14];
        TextView textView4 = (TextView) objArrM[12];
        TextView textView5 = (TextView) objArrM[10];
        TextView textView6 = (TextView) objArrM[8];
        TextView textView7 = (TextView) objArrM[2];
        this.q = constraintLayout;
        this.r = view2;
        this.s = appCompatImageView;
        this.t = imageView;
        this.u = roundImageView;
        this.v = relativeLayout;
        this.w = scrollView;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = textView5;
        this.C = textView6;
        this.D = textView7;
        this.E = -1L;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 1L;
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
