package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qc5 extends w7b {
    public static final SparseIntArray F;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final KoLevelTagView D;
    public long E;
    public final FrameLayout q;
    public final RoundImageView r;
    public final ImageView s;
    public final RecyclerView t;
    public final RecyclerView u;
    public final TextView v;
    public final ExpandTextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 1);
        sparseIntArray.put(R.id.tv_name, 2);
        sparseIntArray.put(R.id.cl_series_info, 3);
        sparseIntArray.put(R.id.tv_series_name, 4);
        sparseIntArray.put(R.id.iv_series_divider, 5);
        sparseIntArray.put(R.id.tv_latest_episode, 6);
        sparseIntArray.put(R.id.tv_schedule_text, 7);
        sparseIntArray.put(R.id.fr_hot, 8);
        sparseIntArray.put(R.id.tv_hot, 9);
        sparseIntArray.put(R.id.tv_des_title, 10);
        sparseIntArray.put(R.id.rc_tags, 11);
        sparseIntArray.put(R.id.tv_des, 12);
        sparseIntArray.put(R.id.tv_collapse, 13);
        sparseIntArray.put(R.id.view_ko_level_tag, 14);
        sparseIntArray.put(R.id.rc_casts, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, F);
        FrameLayout frameLayout = (FrameLayout) objArrM[8];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        ImageView imageView = (ImageView) objArrM[5];
        RecyclerView recyclerView = (RecyclerView) objArrM[15];
        RecyclerView recyclerView2 = (RecyclerView) objArrM[11];
        TextView textView = (TextView) objArrM[13];
        ExpandTextView expandTextView = (ExpandTextView) objArrM[12];
        TextView textView2 = (TextView) objArrM[10];
        TextView textView3 = (TextView) objArrM[9];
        TextView textView4 = (TextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[2];
        TextView textView6 = (TextView) objArrM[7];
        TextView textView7 = (TextView) objArrM[4];
        KoLevelTagView koLevelTagView = (KoLevelTagView) objArrM[14];
        this.q = frameLayout;
        this.r = roundImageView;
        this.s = imageView;
        this.t = recyclerView;
        this.u = recyclerView2;
        this.v = textView;
        this.w = expandTextView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
        this.B = textView6;
        this.C = textView7;
        this.D = koLevelTagView;
        this.E = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 1L;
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
