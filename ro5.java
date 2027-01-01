package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ro5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatTextView q;
    public final LinearLayout r;
    public final ConstraintLayout s;
    public final MaxDialogHeightNestedScrollView t;
    public final RecyclerViewAtViewPager2 u;
    public final ImageView v;
    public final ExpandableFlowLayout w;
    public final TextView x;
    public final AppCompatTextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.task_icon, 1);
        sparseIntArray.put(R.id.tv_task_title, 2);
        sparseIntArray.put(R.id.tv_recommend_title, 3);
        sparseIntArray.put(R.id.nsv_recommend_list, 4);
        sparseIntArray.put(R.id.rlv_list, 5);
        sparseIntArray.put(R.id.tv_book_name, 6);
        sparseIntArray.put(R.id.theme_layout, 7);
        sparseIntArray.put(R.id.exit_btn, 8);
        sparseIntArray.put(R.id.fl_play_btn, 9);
        sparseIntArray.put(R.id.iv_watch, 10);
        sparseIntArray.put(R.id.tv_watch_tips, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, B);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        LinearLayout linearLayout = (LinearLayout) objArrM[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[4];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[5];
        ImageView imageView = (ImageView) objArrM[1];
        ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) objArrM[7];
        TextView textView = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[2];
        this.q = appCompatTextView;
        this.r = linearLayout;
        this.s = constraintLayout;
        this.t = maxDialogHeightNestedScrollView;
        this.u = recyclerViewAtViewPager2;
        this.v = imageView;
        this.w = expandableFlowLayout;
        this.x = textView;
        this.y = appCompatTextView2;
        this.z = textView2;
        this.A = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 1L;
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
