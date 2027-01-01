package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e14 extends w7b {
    public static final rl7 O;
    public static final SparseIntArray P;
    public final ImageView A;
    public final ImageView B;
    public final ImageView C;
    public final ImageView D;
    public final ImageView E;
    public final sw4 F;
    public final tw4 G;
    public final AppCompatTextView H;
    public final AppCompatTextView I;
    public final AppCompatTextView J;
    public final AppCompatTextView K;
    public final AppCompatTextView L;
    public final geb M;
    public long N;
    public final View q;
    public final ConstraintLayout r;
    public final FrameLayout s;
    public final LinearLayout t;
    public final LinearLayout u;
    public final FrameLayout v;
    public final LinearLayout w;
    public final pw4 x;
    public final ImageView y;
    public final ImageView z;

    static {
        rl7 rl7Var = new rl7(25);
        O = rl7Var;
        rl7Var.g0(0, new int[]{2, 3, 4}, new String[]{"include_statusbar_space", "include_layout_level_tag", "include_novel_title_bar"}, new int[]{R.layout.include_statusbar_space, R.layout.include_layout_level_tag, R.layout.include_novel_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.view_stub_guide, 5);
        sparseIntArray.put(R.id.cl_bottom_setting, 6);
        sparseIntArray.put(R.id.layout_progress, 7);
        sparseIntArray.put(R.id.tv_chapter_name, 8);
        sparseIntArray.put(R.id.tv_chapter_progress, 9);
        sparseIntArray.put(R.id.iv_last_chapter, 10);
        sparseIntArray.put(R.id.iv_next_chapter, 11);
        sparseIntArray.put(R.id.fl_catalog, 12);
        sparseIntArray.put(R.id.iv_catalog, 13);
        sparseIntArray.put(R.id.fl_collection, 14);
        sparseIntArray.put(R.id.iv_collect, 15);
        sparseIntArray.put(R.id.tv_collect_num, 16);
        sparseIntArray.put(R.id.fl_like, 17);
        sparseIntArray.put(R.id.iv_like, 18);
        sparseIntArray.put(R.id.tv_like_num, 19);
        sparseIntArray.put(R.id.fl_share, 20);
        sparseIntArray.put(R.id.iv_share, 21);
        sparseIntArray.put(R.id.tv_share, 22);
        sparseIntArray.put(R.id.fl_setting, 23);
        sparseIntArray.put(R.id.iv_setting, 24);
    }

    public e14(View view) {
        Object[] objArrM = w7b.m(view, 25, O, P);
        View view2 = (View) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[6];
        FrameLayout frameLayout = (FrameLayout) objArrM[12];
        LinearLayout linearLayout = (LinearLayout) objArrM[14];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[17];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[23];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[20];
        pw4 pw4Var = (pw4) objArrM[3];
        ImageView imageView = (ImageView) objArrM[13];
        ImageView imageView2 = (ImageView) objArrM[15];
        ImageView imageView3 = (ImageView) objArrM[10];
        ImageView imageView4 = (ImageView) objArrM[18];
        ImageView imageView5 = (ImageView) objArrM[11];
        ImageView imageView6 = (ImageView) objArrM[24];
        ImageView imageView7 = (ImageView) objArrM[21];
        sw4 sw4Var = (sw4) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[9];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[19];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[22];
        geb gebVar = new geb((ViewStub) objArrM[5]);
        super(view, 3, null);
        this.q = view2;
        this.r = constraintLayout;
        this.s = frameLayout;
        this.t = linearLayout;
        this.u = linearLayout2;
        this.v = frameLayout2;
        this.w = linearLayout3;
        this.x = pw4Var;
        this.y = imageView;
        this.z = imageView2;
        this.A = imageView3;
        this.B = imageView4;
        this.C = imageView5;
        this.D = imageView6;
        this.E = imageView7;
        this.F = sw4Var;
        this.G = tw4Var;
        this.H = appCompatTextView;
        this.I = appCompatTextView2;
        this.J = appCompatTextView3;
        this.K = appCompatTextView4;
        this.L = appCompatTextView5;
        this.M = gebVar;
        this.N = -1L;
        view2.setTag(null);
        if (pw4Var != null) {
            pw4Var.f4466i = this;
        }
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (sw4Var != null) {
            sw4Var.f4466i = this;
        }
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        if ((j & 8) != 0) {
            c6b.a(this.q, -1, Integer.valueOf(z69.e()));
        }
        this.G.g();
        this.x.g();
        this.F.g();
        w7b w7bVar = (w7b) this.M.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.N != 0) {
                    return true;
                }
                return this.G.j() || this.x.j() || this.F.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.N = 8L;
        }
        this.G.k();
        this.x.k();
        this.F.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.G.s(ds5Var);
        this.x.s(ds5Var);
        this.F.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
