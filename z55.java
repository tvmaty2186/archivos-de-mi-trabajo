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
public final class z55 extends w7b {
    public static final SparseIntArray x;
    public final ImageView q;
    public final TextView r;
    public final AppCompatTextView s;
    public final TextView t;
    public final AppCompatTextView u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.tv_lab_name, 1);
        sparseIntArray.put(R.id.v_card, 2);
        sparseIntArray.put(R.id.bg_v, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.tv_active, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z55(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ImageView imageView = (ImageView) objArrM[3];
        TextView textView = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        TextView textView2 = (TextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        View view2 = (View) objArrM[2];
        this.q = imageView;
        this.r = textView;
        this.s = appCompatTextView;
        this.t = textView2;
        this.u = appCompatTextView2;
        this.v = view2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
