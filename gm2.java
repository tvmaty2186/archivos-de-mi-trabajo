package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gm2 extends w7b {
    public static final SparseIntArray E;
    public final AppCompatTextView A;
    public final View B;
    public final View C;
    public long D;
    public final View q;
    public final View r;
    public final View s;
    public final Group t;
    public final Group u;
    public final AppCompatImageView v;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.v_edit_delete_background, 3);
        sparseIntArray.put(R.id.cl_edit, 4);
        sparseIntArray.put(R.id.iv_edit, 5);
        sparseIntArray.put(R.id.tv_edit, 6);
        sparseIntArray.put(R.id.iv_edit_right, 7);
        sparseIntArray.put(R.id.cl_delete, 8);
        sparseIntArray.put(R.id.iv_delete, 9);
        sparseIntArray.put(R.id.tv_delete, 10);
        sparseIntArray.put(R.id.iv_delete_right, 11);
        sparseIntArray.put(R.id.v_edit_delete_divider, 12);
        sparseIntArray.put(R.id.cl_report, 13);
        sparseIntArray.put(R.id.iv_report, 14);
        sparseIntArray.put(R.id.tv_report, 15);
        sparseIntArray.put(R.id.iv_report_right, 16);
        sparseIntArray.put(R.id.group_creator_options, 17);
        sparseIntArray.put(R.id.group_report_option, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 19, null, E);
        View view2 = (View) objArrM[8];
        View view3 = (View) objArrM[4];
        View view4 = (View) objArrM[13];
        Group group = (Group) objArrM[17];
        Group group2 = (Group) objArrM[18];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[11];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrM[7];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrM[14];
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrM[16];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[15];
        View view5 = (View) objArrM[3];
        View view6 = (View) objArrM[12];
        this.q = view2;
        this.r = view3;
        this.s = view4;
        this.t = group;
        this.u = group2;
        this.v = appCompatImageView;
        this.w = appCompatImageView2;
        this.x = appCompatImageView3;
        this.y = appCompatImageView4;
        this.z = appCompatImageView5;
        this.A = appCompatTextView;
        this.B = view5;
        this.C = view6;
        this.D = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 1L;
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
