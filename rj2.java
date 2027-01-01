package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rj2 extends w7b {
    public static final SparseIntArray E;
    public final TextView A;
    public final TextView B;
    public final View C;
    public long D;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final RoundImageView t;
    public final ImageView u;
    public final MaxDialogHeightNestedScrollView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.nsv_content, 1);
        sparseIntArray.put(R.id.iv_img_cover, 2);
        sparseIntArray.put(R.id.tv_content_desc, 3);
        sparseIntArray.put(R.id.cl_coupon_view, 4);
        sparseIntArray.put(R.id.iv_coupon_img, 5);
        sparseIntArray.put(R.id.tv_coupon_name, 6);
        sparseIntArray.put(R.id.tv_coupon_expired_time, 7);
        sparseIntArray.put(R.id.iv_icon_coupon, 8);
        sparseIntArray.put(R.id.tv_coupon_num, 9);
        sparseIntArray.put(R.id.iv_close, 10);
        sparseIntArray.put(R.id.v_bottom_divider, 11);
        sparseIntArray.put(R.id.tv_watch_now, 12);
        sparseIntArray.put(R.id.tv_feedback, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 14, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[10];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[2];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[6];
        TextView textView4 = (TextView) objArrM[9];
        TextView textView5 = (TextView) objArrM[13];
        TextView textView6 = (TextView) objArrM[12];
        View view2 = (View) objArrM[11];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = imageView;
        this.t = roundImageView;
        this.u = imageView2;
        this.v = maxDialogHeightNestedScrollView;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
        this.B = textView6;
        this.C = view2;
        this.D = -1L;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 1L;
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
