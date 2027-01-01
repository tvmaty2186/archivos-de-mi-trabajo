package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zc5 extends w7b {
    public static final SparseIntArray z;
    public final ConstraintLayout q;
    public final RoundFrameLayout r;
    public final RoundImageView s;
    public final SLoadingIndicatorView2 t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final View x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.fl_poster, 1);
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.v_playing_mask, 3);
        sparseIntArray.put(R.id.iv_play, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
        sparseIntArray.put(R.id.tv_book_desc, 6);
        sparseIntArray.put(R.id.tv_progress, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundFrameLayout roundFrameLayout = (RoundFrameLayout) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        SLoadingIndicatorView2 sLoadingIndicatorView2 = (SLoadingIndicatorView2) objArrM[4];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[7];
        View view2 = (View) objArrM[3];
        this.q = constraintLayout;
        this.r = roundFrameLayout;
        this.s = roundImageView;
        this.t = sLoadingIndicatorView2;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = view2;
        this.y = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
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
