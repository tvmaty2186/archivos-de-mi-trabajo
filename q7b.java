package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q7b extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final CardView q;
    public final ConstraintLayout r;
    public final FrameLayout s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_book_name, 3);
        sparseIntArray.put(R.id.tv_chapter_name, 4);
        sparseIntArray.put(R.id.icon_play2, 5);
        sparseIntArray.put(R.id.img_poster, 6);
        sparseIntArray.put(R.id.tv_continue, 7);
        sparseIntArray.put(R.id.icon_play, 8);
        sparseIntArray.put(R.id.img_close_bg, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q7b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 10, B);
        View view = viewArr[0];
        CardView cardView = (CardView) objArrN[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[0];
        FrameLayout frameLayout = (FrameLayout) objArrN[2];
        ImageView imageView = (ImageView) objArrN[8];
        ImageView imageView2 = (ImageView) objArrN[5];
        ImageView imageView3 = (ImageView) objArrN[9];
        ImageView imageView4 = (ImageView) objArrN[6];
        TextView textView = (TextView) objArrN[3];
        TextView textView2 = (TextView) objArrN[4];
        TextView textView3 = (TextView) objArrN[7];
        super(view, 0, null);
        this.q = cardView;
        this.r = constraintLayout;
        this.s = frameLayout;
        this.t = imageView;
        this.u = imageView2;
        this.v = imageView3;
        this.w = imageView4;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = -1L;
        cardView.setTag(null);
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        t(viewArr);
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
