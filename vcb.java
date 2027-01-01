package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vcb extends w7b {
    public static final SparseIntArray E;
    public final AppCompatTextView A;
    public final AppCompatTextView B;
    public final View C;
    public long D;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final Group s;
    public final AppCompatImageView t;
    public final RecyclerViewAtViewPager2 u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_my_creations, 2);
        sparseIntArray.put(R.id.tv_watched, 3);
        sparseIntArray.put(R.id.badge_info_row, 4);
        sparseIntArray.put(R.id.tv_watch_list_badge, 5);
        sparseIntArray.put(R.id.tv_badge_watched, 6);
        sparseIntArray.put(R.id.tv_status, 7);
        sparseIntArray.put(R.id.bottom_info_barrier, 8);
        sparseIntArray.put(R.id.v_collection_background, 9);
        sparseIntArray.put(R.id.iv_collection, 10);
        sparseIntArray.put(R.id.tv_collection_count, 11);
        sparseIntArray.put(R.id.group_collection, 12);
        sparseIntArray.put(R.id.rv_series, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vcb(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 14, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[4];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        Group group = (Group) objArrM[12];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[10];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[13];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[11];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[1];
        AppCompatTextView appCompatTextView6 = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView7 = (AppCompatTextView) objArrM[3];
        View view2 = (View) objArrM[9];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = group;
        this.t = appCompatImageView;
        this.u = recyclerViewAtViewPager2;
        this.v = appCompatTextView;
        this.w = appCompatTextView2;
        this.x = appCompatTextView3;
        this.y = appCompatTextView4;
        this.z = appCompatTextView5;
        this.A = appCompatTextView6;
        this.B = appCompatTextView7;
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
