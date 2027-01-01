package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sa extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final ImageView q;
    public final tw4 r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final geb w;
    public final geb x;
    public long y;

    static {
        rl7 rl7Var = new rl7(12);
        z = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.iv_top_bg, 3);
        sparseIntArray.put(R.id.view_gradient_bg, 4);
        sparseIntArray.put(R.id.iv_exit, 5);
        sparseIntArray.put(R.id.iv_top, 6);
        sparseIntArray.put(R.id.tv_video, 7);
        sparseIntArray.put(R.id.tv_welcome, 8);
        sparseIntArray.put(R.id.vs_style_a, 9);
        sparseIntArray.put(R.id.vs_style_b, 10);
        sparseIntArray.put(R.id.tv_terms_services, 11);
    }

    public sa(View view) {
        Object[] objArrM = w7b.m(view, 12, z, A);
        ImageView imageView = (ImageView) objArrM[5];
        tw4 tw4Var = (tw4) objArrM[2];
        TextView textView = (TextView) objArrM[11];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[8];
        View view2 = (View) objArrM[4];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        geb gebVar2 = new geb((ViewStub) objArrM[10]);
        super(view, 1, null);
        this.q = imageView;
        this.r = tw4Var;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = view2;
        this.w = gebVar;
        this.x = gebVar2;
        this.y = -1L;
        ((ScrollView) objArrM[0]).setTag(null);
        ((ConstraintLayout) objArrM[1]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        gebVar.c = this;
        gebVar2.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
        this.r.g();
        w7b w7bVar = (w7b) this.w.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.x.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.r.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 2L;
        }
        this.r.k();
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
            this.y |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
