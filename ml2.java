package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ml2 extends w7b {
    public static final SparseIntArray v;
    public final AppCompatImageView q;
    public final AppCompatImageView r;
    public final View s;
    public final AppCompatTextView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.iv_close, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_description, 3);
        sparseIntArray.put(R.id.tab_bar_shadow, 4);
        sparseIntArray.put(R.id.tab_bar, 5);
        sparseIntArray.put(R.id.iv_tab_home, 6);
        sparseIntArray.put(R.id.iv_tab_for_you, 7);
        sparseIntArray.put(R.id.iv_tab_library, 8);
        sparseIntArray.put(R.id.iv_tab_reward, 9);
        sparseIntArray.put(R.id.iv_tab_profile, 10);
        sparseIntArray.put(R.id.iv_guide_hand, 11);
        sparseIntArray.put(R.id.v_collect_button, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, v);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[11];
        View view2 = (View) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[12];
        this.q = appCompatImageView;
        this.r = appCompatImageView2;
        this.s = view2;
        this.t = appCompatTextView;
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
