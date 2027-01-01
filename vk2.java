package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vk2 extends w7b {
    public static final SparseIntArray x;
    public final Barrier q;
    public final RoundImageView r;
    public final ImageView s;
    public final MaxHeightRecyclerView t;
    public final TextView u;
    public final TextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 1);
        sparseIntArray.put(R.id.tv_book_title, 2);
        sparseIntArray.put(R.id.iv_close, 3);
        sparseIntArray.put(R.id.barrier_bottom, 4);
        sparseIntArray.put(R.id.cl_content, 5);
        sparseIntArray.put(R.id.tv_reason_title, 6);
        sparseIntArray.put(R.id.rv_feedback_options, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, x);
        Barrier barrier = (Barrier) objArrM[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        ImageView imageView = (ImageView) objArrM[3];
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM[7];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[6];
        this.q = barrier;
        this.r = roundImageView;
        this.s = imageView;
        this.t = maxHeightRecyclerView;
        this.u = textView;
        this.v = textView2;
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
