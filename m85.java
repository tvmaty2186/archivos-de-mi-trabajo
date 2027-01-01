package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m85 extends w7b {
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final RoundImageView r;
    public final RecyclerView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final View v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.img_blur_poster, 1);
        sparseIntArray.put(R.id.v_mask, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.tv_button, 5);
        sparseIntArray.put(R.id.v_bottom_space, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        View view2 = (View) objArrM[6];
        View view3 = (View) objArrM[2];
        this.q = constraintLayout;
        this.r = roundImageView;
        this.s = recyclerView;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = view2;
        this.w = view3;
        this.x = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 1L;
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
