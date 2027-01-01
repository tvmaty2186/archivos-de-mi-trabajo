package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u85 extends w7b {
    public static final SparseIntArray C;
    public final View A;
    public long B;
    public final RoundImageView q;
    public final ImageView r;
    public final ItemFilterTagLayout s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final AppCompatTextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.tv_ranking, 1);
        sparseIntArray.put(R.id.img_poster, 2);
        sparseIntArray.put(R.id.tv_book_name, 3);
        sparseIntArray.put(R.id.ll_tag, 4);
        sparseIntArray.put(R.id.tv_tag1, 5);
        sparseIntArray.put(R.id.tv_tag2, 6);
        sparseIntArray.put(R.id.tv_collect, 7);
        sparseIntArray.put(R.id.v_divider, 8);
        sparseIntArray.put(R.id.tv_likes, 9);
        sparseIntArray.put(R.id.iv_hot, 10);
        sparseIntArray.put(R.id.tv_hot, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, C);
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        ImageView imageView = (ImageView) objArrM[10];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[11];
        TextView textView4 = (TextView) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        TextView textView5 = (TextView) objArrM[5];
        TextView textView6 = (TextView) objArrM[6];
        View view2 = (View) objArrM[8];
        this.q = roundImageView;
        this.r = imageView;
        this.s = itemFilterTagLayout;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = textView4;
        this.x = appCompatTextView;
        this.y = textView5;
        this.z = textView6;
        this.A = view2;
        this.B = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
