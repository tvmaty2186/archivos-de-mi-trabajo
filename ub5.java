package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandTextView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ub5 extends w7b {
    public static final rl7 L;
    public static final SparseIntArray M;
    public final TextView A;
    public final TextView B;
    public final AppCompatTextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final View I;
    public final View J;
    public long K;
    public final ImageView q;
    public final RecyclerView r;
    public final RecyclerView s;
    public final tw4 t;
    public final AppCompatTextView u;
    public final ExpandTextView2 v;
    public final AppCompatTextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(24);
        L = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.tv_book_name, 3);
        sparseIntArray.put(R.id.tv_author_name, 4);
        sparseIntArray.put(R.id.tv_publisher_name, 5);
        sparseIntArray.put(R.id.v_watch_top_divider, 6);
        sparseIntArray.put(R.id.ll_watched, 7);
        sparseIntArray.put(R.id.tv_watched_num, 8);
        sparseIntArray.put(R.id.tv_watched_lab, 9);
        sparseIntArray.put(R.id.ll_collect, 10);
        sparseIntArray.put(R.id.tv_collect_num, 11);
        sparseIntArray.put(R.id.tv_collect_lab, 12);
        sparseIntArray.put(R.id.ll_words, 13);
        sparseIntArray.put(R.id.tv_words_num, 14);
        sparseIntArray.put(R.id.tv_words_lab, 15);
        sparseIntArray.put(R.id.v_watch_bottom_divider, 16);
        sparseIntArray.put(R.id.tv_tag_title, 17);
        sparseIntArray.put(R.id.rlv_tags, 18);
        sparseIntArray.put(R.id.tv_book_des, 19);
        sparseIntArray.put(R.id.tv_collapse, 20);
        sparseIntArray.put(R.id.tv_book_update_status, 21);
        sparseIntArray.put(R.id.tv_book_update_time, 22);
        sparseIntArray.put(R.id.rlv_episode, 23);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub5(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 24, L, M);
        ImageView imageView = (ImageView) objArrM[2];
        RecyclerView recyclerView = (RecyclerView) objArrM[23];
        RecyclerView recyclerView2 = (RecyclerView) objArrM[18];
        tw4 tw4Var = (tw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        ExpandTextView2 expandTextView2 = (ExpandTextView2) objArrM[19];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        TextView textView = (TextView) objArrM[21];
        TextView textView2 = (TextView) objArrM[22];
        TextView textView3 = (TextView) objArrM[20];
        TextView textView4 = (TextView) objArrM[12];
        TextView textView5 = (TextView) objArrM[11];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[5];
        TextView textView6 = (TextView) objArrM[17];
        TextView textView7 = (TextView) objArrM[9];
        TextView textView8 = (TextView) objArrM[8];
        TextView textView9 = (TextView) objArrM[15];
        TextView textView10 = (TextView) objArrM[14];
        View view2 = (View) objArrM[16];
        View view3 = (View) objArrM[6];
        this.q = imageView;
        this.r = recyclerView;
        this.s = recyclerView2;
        this.t = tw4Var;
        this.u = appCompatTextView;
        this.v = expandTextView2;
        this.w = appCompatTextView2;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = textView5;
        this.C = appCompatTextView3;
        this.D = textView6;
        this.E = textView7;
        this.F = textView8;
        this.G = textView9;
        this.H = textView10;
        this.I = view2;
        this.J = view3;
        this.K = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.K = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.t.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.K = 2L;
        }
        this.t.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.t.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
