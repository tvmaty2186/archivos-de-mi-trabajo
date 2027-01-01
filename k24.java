package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k24 extends w7b {
    public static final rl7 E;
    public static final SparseIntArray F;
    public final TextView A;
    public final TextView B;
    public final DrawableLeftTextView C;
    public long D;
    public final TextView q;
    public final TextView r;
    public final FrameLayout s;
    public final ImageView t;
    public final ImageView u;
    public final View v;
    public final LinearLayout w;
    public final LoadFailView x;
    public final RecyclerView y;
    public final tw4 z;

    static {
        rl7 rl7Var = new rl7(15);
        E = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.btn_top_submit, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.barrier_tip_top, 5);
        sparseIntArray.put(R.id.line, 6);
        sparseIntArray.put(R.id.tv_upload_tip, 7);
        sparseIntArray.put(R.id.ll_privacy_tip, 8);
        sparseIntArray.put(R.id.iv_privacy_check, 9);
        sparseIntArray.put(R.id.tv_privacy_tip, 10);
        sparseIntArray.put(R.id.btn_submit, 11);
        sparseIntArray.put(R.id.load_fail_view, 12);
        sparseIntArray.put(R.id.fl_done_bar, 13);
        sparseIntArray.put(R.id.tv_done, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 15, E, F);
        TextView textView = (TextView) objArrM[11];
        TextView textView2 = (TextView) objArrM[3];
        FrameLayout frameLayout = (FrameLayout) objArrM[13];
        ImageView imageView = (ImageView) objArrM[2];
        ImageView imageView2 = (ImageView) objArrM[9];
        View view2 = (View) objArrM[6];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        LoadFailView loadFailView = (LoadFailView) objArrM[12];
        RecyclerView recyclerView = (RecyclerView) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView3 = (TextView) objArrM[14];
        TextView textView4 = (TextView) objArrM[10];
        DrawableLeftTextView drawableLeftTextView = (DrawableLeftTextView) objArrM[7];
        this.q = textView;
        this.r = textView2;
        this.s = frameLayout;
        this.t = imageView;
        this.u = imageView2;
        this.v = view2;
        this.w = linearLayout;
        this.x = loadFailView;
        this.y = recyclerView;
        this.z = tw4Var;
        this.A = textView3;
        this.B = textView4;
        this.C = drawableLeftTextView;
        this.D = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
        this.z.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.z.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 2L;
        }
        this.z.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.z.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
