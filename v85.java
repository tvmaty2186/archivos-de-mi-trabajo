package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v85 extends w7b {
    public static final SparseIntArray w;
    public final ImageView q;
    public final RoundImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.img_poster, 1);
        sparseIntArray.put(R.id.ll_content, 2);
        sparseIntArray.put(R.id.tv_book_name, 3);
        sparseIntArray.put(R.id.tv_chapter, 4);
        sparseIntArray.put(R.id.tv_introduction, 5);
        sparseIntArray.put(R.id.img_collect_icon, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, w);
        ImageView imageView = (ImageView) objArrM[6];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[5];
        this.q = imageView;
        this.r = roundImageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
