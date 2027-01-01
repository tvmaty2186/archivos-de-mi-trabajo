package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y55 extends w7b {
    public static final SparseIntArray z;
    public final View q;
    public final ImageView r;
    public final ImageView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final AppCompatTextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.tv_ranking, 1);
        sparseIntArray.put(R.id.img_avatar, 2);
        sparseIntArray.put(R.id.actor_text, 3);
        sparseIntArray.put(R.id.tv_actor_name, 4);
        sparseIntArray.put(R.id.tv_series, 5);
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.tv_followers, 7);
        sparseIntArray.put(R.id.iv_hot, 8);
        sparseIntArray.put(R.id.tv_hot, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y55(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, z);
        View view2 = (View) objArrM[6];
        ImageView imageView = (ImageView) objArrM[2];
        ImageView imageView2 = (ImageView) objArrM[8];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        TextView textView4 = (TextView) objArrM[5];
        this.q = view2;
        this.r = imageView;
        this.s = imageView2;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = appCompatTextView;
        this.x = textView4;
        this.y = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
