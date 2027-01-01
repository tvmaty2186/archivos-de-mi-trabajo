package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bf5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final DrawableLeftTextView q;
    public final DrawableLeftTextView r;
    public final ConstraintLayout s;
    public final LoadFailView t;
    public final EditText u;
    public final EditText v;
    public final ImageView w;
    public final LinearLayout x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_reject_reason, 1);
        sparseIntArray.put(R.id.cl_title_input, 2);
        sparseIntArray.put(R.id.et_title, 3);
        sparseIntArray.put(R.id.tv_char_count, 4);
        sparseIntArray.put(R.id.iv_title_clear, 5);
        sparseIntArray.put(R.id.et_desc, 6);
        sparseIntArray.put(R.id.ll_btns, 7);
        sparseIntArray.put(R.id.btn_add_series, 8);
        sparseIntArray.put(R.id.btn_edit_series, 9);
        sparseIntArray.put(R.id.empty_view, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, B);
        DrawableLeftTextView drawableLeftTextView = (DrawableLeftTextView) objArrM[8];
        DrawableLeftTextView drawableLeftTextView2 = (DrawableLeftTextView) objArrM[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        LoadFailView loadFailView = (LoadFailView) objArrM[10];
        EditText editText = (EditText) objArrM[6];
        EditText editText2 = (EditText) objArrM[3];
        ImageView imageView = (ImageView) objArrM[5];
        LinearLayout linearLayout = (LinearLayout) objArrM[7];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[1];
        this.q = drawableLeftTextView;
        this.r = drawableLeftTextView2;
        this.s = constraintLayout;
        this.t = loadFailView;
        this.u = editText;
        this.v = editText2;
        this.w = imageView;
        this.x = linearLayout;
        this.y = textView;
        this.z = textView2;
        this.A = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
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
