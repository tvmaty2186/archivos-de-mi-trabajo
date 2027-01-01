package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mg5 extends w7b {
    public static final SparseIntArray z;
    public final View q;
    public final ImageView r;
    public final View s;
    public final LinearLayout t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.iv_cover, 1);
        sparseIntArray.put(R.id.cover_mask, 2);
        sparseIntArray.put(R.id.iv_icon_play, 3);
        sparseIntArray.put(R.id.tv_ranking, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
        sparseIntArray.put(R.id.ll_tags, 6);
        sparseIntArray.put(R.id.iv_tick, 7);
        sparseIntArray.put(R.id.tv_tick_num, 8);
        sparseIntArray.put(R.id.tv_vote, 9);
        sparseIntArray.put(R.id.line, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        View view2 = (View) objArrM[2];
        ImageView imageView = (ImageView) objArrM[1];
        View view3 = (View) objArrM[10];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[8];
        TextView textView4 = (TextView) objArrM[9];
        this.q = view2;
        this.r = imageView;
        this.s = view3;
        this.t = linearLayout;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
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
