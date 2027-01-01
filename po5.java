package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class po5 extends w7b {
    public static final SparseIntArray z;
    public final AppCompatTextView q;
    public final LinearLayout r;
    public final RoundImageView s;
    public final ConstraintLayout t;
    public final MaxDialogHeightNestedScrollView u;
    public final FrameLayout v;
    public final ExpandableFlowLayout w;
    public final AppCompatTextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.tv_recommend_title, 1);
        sparseIntArray.put(R.id.nsv_content, 2);
        sparseIntArray.put(R.id.play_container, 3);
        sparseIntArray.put(R.id.iv_book_poster, 4);
        sparseIntArray.put(R.id.theme_layout, 5);
        sparseIntArray.put(R.id.fl_play_btn, 6);
        sparseIntArray.put(R.id.iv_watch, 7);
        sparseIntArray.put(R.id.tv_watch_tips, 8);
        sparseIntArray.put(R.id.exit_btn, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, z);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[2];
        FrameLayout frameLayout = (FrameLayout) objArrM[3];
        ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        this.q = appCompatTextView;
        this.r = linearLayout;
        this.s = roundImageView;
        this.t = constraintLayout;
        this.u = maxDialogHeightNestedScrollView;
        this.v = frameLayout;
        this.w = expandableFlowLayout;
        this.x = appCompatTextView2;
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
