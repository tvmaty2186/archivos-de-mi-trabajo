package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p6 extends w7b {
    public static final SparseIntArray F;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public long E;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final EditText s;
    public final ImageView t;
    public final View u;
    public final View v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.iv_email_mark, 3);
        sparseIntArray.put(R.id.tv_bind_email_title, 4);
        sparseIntArray.put(R.id.s_line, 5);
        sparseIntArray.put(R.id.cl_input_email_parent_view, 6);
        sparseIntArray.put(R.id.tv_input_email_desc, 7);
        sparseIntArray.put(R.id.et_input_email, 8);
        sparseIntArray.put(R.id.tv_email_error_tips, 9);
        sparseIntArray.put(R.id.tv_send_email, 10);
        sparseIntArray.put(R.id.cl_email_send_complete_parent_view, 11);
        sparseIntArray.put(R.id.tv_email_send_complete_desc, 12);
        sparseIntArray.put(R.id.tv_send_complete_email, 13);
        sparseIntArray.put(R.id.tv_send_complete_ok, 14);
        sparseIntArray.put(R.id.tv_send_complete_change_email, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[11];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[6];
        EditText editText = (EditText) objArrM[8];
        ImageView imageView = (ImageView) objArrM[2];
        View view2 = (View) objArrM[5];
        View view3 = (View) objArrM[1];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[12];
        TextView textView4 = (TextView) objArrM[7];
        TextView textView5 = (TextView) objArrM[15];
        TextView textView6 = (TextView) objArrM[13];
        TextView textView7 = (TextView) objArrM[14];
        TextView textView8 = (TextView) objArrM[10];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = editText;
        this.t = imageView;
        this.u = view2;
        this.v = view3;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
        this.B = textView6;
        this.C = textView7;
        this.D = textView8;
        this.E = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.v, -1, Integer.valueOf(i2));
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
