package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.AutoSizeWrapContentTextView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xj2 extends w7b {
    public static final SparseIntArray y;
    public final AppCompatImageView q;
    public final MaxHeightRecyclerView r;
    public final AppCompatTextView s;
    public final AutoSizeWrapContentTextView t;
    public final View u;
    public final View v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.v_top_mask, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.iv_close, 3);
        sparseIntArray.put(R.id.v_header_divider, 4);
        sparseIntArray.put(R.id.rv_preference, 5);
        sparseIntArray.put(R.id.footer_container, 6);
        sparseIntArray.put(R.id.v_footer_divider, 7);
        sparseIntArray.put(R.id.tv_save, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, y);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        AutoSizeWrapContentTextView autoSizeWrapContentTextView = (AutoSizeWrapContentTextView) objArrM[2];
        View view2 = (View) objArrM[7];
        View view3 = (View) objArrM[4];
        View view4 = (View) objArrM[1];
        this.q = appCompatImageView;
        this.r = maxHeightRecyclerView;
        this.s = appCompatTextView;
        this.t = autoSizeWrapContentTextView;
        this.u = view2;
        this.v = view3;
        this.w = view4;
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
