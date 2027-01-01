package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nl2 extends w7b {
    public static final SparseIntArray E;
    public final TextView A;
    public final TextView B;
    public final ViewPager2 C;
    public long D;
    public final ImageView q;
    public final RoundImageView r;
    public final ProgressBar s;
    public final RelativeLayout t;
    public final HorizontalScrollTabView u;
    public final ExpandableFlowLayout v;
    public final ConstraintLayout w;
    public final View x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.touch_bar, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.close, 3);
        sparseIntArray.put(R.id.recommend_layout, 4);
        sparseIntArray.put(R.id.iv_book_poster, 5);
        sparseIntArray.put(R.id.bookMarkView, 6);
        sparseIntArray.put(R.id.tv_hot, 7);
        sparseIntArray.put(R.id.tv_book_title, 8);
        sparseIntArray.put(R.id.tag_layout, 9);
        sparseIntArray.put(R.id.rl_play, 10);
        sparseIntArray.put(R.id.pb_progress, 11);
        sparseIntArray.put(R.id.tv_play, 12);
        sparseIntArray.put(R.id.tag_recommend_layout, 13);
        sparseIntArray.put(R.id.tab_layout, 14);
        sparseIntArray.put(R.id.view_page2, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, E);
        ImageView imageView = (ImageView) objArrM[3];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        ProgressBar progressBar = (ProgressBar) objArrM[11];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[4];
        HorizontalScrollTabView horizontalScrollTabView = (HorizontalScrollTabView) objArrM[14];
        ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) objArrM[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[13];
        View view2 = (View) objArrM[1];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[12];
        TextView textView4 = (TextView) objArrM[2];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[15];
        this.q = imageView;
        this.r = roundImageView;
        this.s = progressBar;
        this.t = relativeLayout;
        this.u = horizontalScrollTabView;
        this.v = expandableFlowLayout;
        this.w = constraintLayout;
        this.x = view2;
        this.y = textView;
        this.z = textView2;
        this.A = textView3;
        this.B = textView4;
        this.C = viewPager2;
        this.D = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
