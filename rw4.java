package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rw4 extends w7b {
    public static final SparseIntArray C;
    public final FrameLayout A;
    public long B;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ConstraintLayout u;
    public final View v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.layout_details, 1);
        sparseIntArray.put(R.id.iv_play_status, 2);
        sparseIntArray.put(R.id.layout_more, 3);
        sparseIntArray.put(R.id.iv_vote, 4);
        sparseIntArray.put(R.id.tv_vote_num, 5);
        sparseIntArray.put(R.id.iv_collect, 6);
        sparseIntArray.put(R.id.tv_collect_num, 7);
        sparseIntArray.put(R.id.iv_like, 8);
        sparseIntArray.put(R.id.tv_like_num, 9);
        sparseIntArray.put(R.id.iv_more, 10);
        sparseIntArray.put(R.id.red_dot, 11);
        sparseIntArray.put(R.id.tv_more, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw4(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, C);
        ImageView imageView = (ImageView) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[8];
        ImageView imageView3 = (ImageView) objArrM[10];
        ImageView imageView4 = (ImageView) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        View view2 = (View) objArrM[11];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[12];
        TextView textView4 = (TextView) objArrM[5];
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = imageView4;
        this.u = constraintLayout;
        this.v = view2;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
