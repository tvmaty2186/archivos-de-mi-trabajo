package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xh1 extends w7b {
    public static final SparseIntArray A;
    public final LinearLayout q;
    public final Space r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public final AppCompatTextView v;
    public final TextView w;
    public final TextView x;
    public final AppCompatTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.iv_icon, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_content, 4);
        sparseIntArray.put(R.id.button_group, 5);
        sparseIntArray.put(R.id.tv_left, 6);
        sparseIntArray.put(R.id.button_space, 7);
        sparseIntArray.put(R.id.tv_right, 8);
        sparseIntArray.put(R.id.iv_close, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh1(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        LinearLayout linearLayout = (LinearLayout) objArrM[5];
        Space space = (Space) objArrM[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ImageView imageView = (ImageView) objArrM[9];
        ImageView imageView2 = (ImageView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[8];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        this.q = linearLayout;
        this.r = space;
        this.s = constraintLayout;
        this.t = imageView;
        this.u = imageView2;
        this.v = appCompatTextView;
        this.w = textView;
        this.x = textView2;
        this.y = appCompatTextView2;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
