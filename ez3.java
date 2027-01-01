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
public final class ez3 extends w7b {
    public static final rl7 K;
    public static final SparseIntArray L;
    public final ImageView A;
    public final ImageView B;
    public final ow4 C;
    public final tw4 D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final AppCompatTextView G;
    public final AppCompatTextView H;
    public final geb I;
    public long J;
    public final View q;
    public final ConstraintLayout r;
    public final FrameLayout s;
    public final LinearLayout t;
    public final LinearLayout u;
    public final LinearLayout v;
    public final pw4 w;
    public final ImageView x;
    public final ImageView y;
    public final ImageView z;

    static {
        rl7 rl7Var = new rl7(21);
        K = rl7Var;
        rl7Var.g0(0, new int[]{2, 3, 4}, new String[]{"include_statusbar_space", "include_layout_level_tag", "include_comic_title_bar"}, new int[]{R.layout.include_statusbar_space, R.layout.include_layout_level_tag, R.layout.include_comic_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.view_stub_guide, 5);
        sparseIntArray.put(R.id.cl_bottom, 6);
        sparseIntArray.put(R.id.iv_last_chapter, 7);
        sparseIntArray.put(R.id.iv_next_chapter, 8);
        sparseIntArray.put(R.id.cl_seek_bar_layout, 9);
        sparseIntArray.put(R.id.tv_chapter_name, 10);
        sparseIntArray.put(R.id.tv_chapter_progress, 11);
        sparseIntArray.put(R.id.fl_catalog, 12);
        sparseIntArray.put(R.id.iv_catalog, 13);
        sparseIntArray.put(R.id.fl_collection, 14);
        sparseIntArray.put(R.id.iv_collect, 15);
        sparseIntArray.put(R.id.tv_collect_num, 16);
        sparseIntArray.put(R.id.fl_like, 17);
        sparseIntArray.put(R.id.iv_like, 18);
        sparseIntArray.put(R.id.tv_like_num, 19);
        sparseIntArray.put(R.id.fl_share, 20);
    }

    public ez3(View view) {
        Object[] objArrM = w7b.m(view, 21, K, L);
        View view2 = (View) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[6];
        FrameLayout frameLayout = (FrameLayout) objArrM[12];
        LinearLayout linearLayout = (LinearLayout) objArrM[14];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[17];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[20];
        pw4 pw4Var = (pw4) objArrM[3];
        ImageView imageView = (ImageView) objArrM[13];
        ImageView imageView2 = (ImageView) objArrM[15];
        ImageView imageView3 = (ImageView) objArrM[7];
        ImageView imageView4 = (ImageView) objArrM[18];
        ImageView imageView5 = (ImageView) objArrM[8];
        ow4 ow4Var = (ow4) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[11];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[19];
        geb gebVar = new geb((ViewStub) objArrM[5]);
        super(view, 3, null);
        this.q = view2;
        this.r = constraintLayout;
        this.s = frameLayout;
        this.t = linearLayout;
        this.u = linearLayout2;
        this.v = linearLayout3;
        this.w = pw4Var;
        this.x = imageView;
        this.y = imageView2;
        this.z = imageView3;
        this.A = imageView4;
        this.B = imageView5;
        this.C = ow4Var;
        this.D = tw4Var;
        this.E = appCompatTextView;
        this.F = appCompatTextView2;
        this.G = appCompatTextView3;
        this.H = appCompatTextView4;
        this.I = gebVar;
        this.J = -1L;
        view2.setTag(null);
        if (pw4Var != null) {
            pw4Var.f4466i = this;
        }
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (ow4Var != null) {
            ow4Var.f4466i = this;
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
            j = this.J;
            this.J = 0L;
        }
        if ((j & 8) != 0) {
            c6b.a(this.q, -1, Integer.valueOf(z69.e()));
        }
        this.D.g();
        this.w.g();
        this.C.g();
        w7b w7bVar = (w7b) this.I.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.D.j() || this.w.j() || this.C.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.J = 8L;
        }
        this.D.k();
        this.w.k();
        this.C.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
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
            this.J |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.D.s(ds5Var);
        this.w.s(ds5Var);
        this.C.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
