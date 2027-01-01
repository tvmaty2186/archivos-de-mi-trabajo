package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.KoLevelTagView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rf5 extends w7b {
    public static final rl7 E;
    public static final SparseIntArray F;
    public final geb A;
    public final geb B;
    public final FrameLayout C;
    public long D;
    public final rw4 q;
    public final FrameLayout r;
    public final ImageView s;
    public final LottieAnimationView t;
    public final ConstraintLayout u;
    public final FrameLayout v;
    public final SeekBar w;
    public final tw4 x;
    public final RelativeLayout y;
    public final KoLevelTagView z;

    static {
        rl7 rl7Var = new rl7(13);
        E = rl7Var;
        rl7Var.g0(1, new int[]{2, 3}, new String[]{"include_statusbar_space", "include_layout_player_control_foryou"}, new int[]{R.layout.include_statusbar_space, R.layout.include_layout_player_control_foryou});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.img_bg, 4);
        sparseIntArray.put(R.id.subtitle_layout, 5);
        sparseIntArray.put(R.id.iv_video_loading, 6);
        sparseIntArray.put(R.id.view_ko_level_tag, 7);
        sparseIntArray.put(R.id.vs_ai_level_tag, 8);
        sparseIntArray.put(R.id.view_stub_seek_thumbnail, 9);
        sparseIntArray.put(R.id.seek_bar, 10);
        sparseIntArray.put(R.id.guide_container, 11);
        sparseIntArray.put(R.id.promotion_container, 12);
    }

    public rf5(View view) {
        Object[] objArrM = w7b.m(view, 13, E, F);
        rw4 rw4Var = (rw4) objArrM[3];
        FrameLayout frameLayout = (FrameLayout) objArrM[11];
        ImageView imageView = (ImageView) objArrM[4];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[12];
        SeekBar seekBar = (SeekBar) objArrM[10];
        tw4 tw4Var = (tw4) objArrM[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[5];
        KoLevelTagView koLevelTagView = (KoLevelTagView) objArrM[7];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        geb gebVar2 = new geb((ViewStub) objArrM[8]);
        super(view, 2, null);
        this.q = rw4Var;
        this.r = frameLayout;
        this.s = imageView;
        this.t = lottieAnimationView;
        this.u = constraintLayout;
        this.v = frameLayout2;
        this.w = seekBar;
        this.x = tw4Var;
        this.y = relativeLayout;
        this.z = koLevelTagView;
        this.A = gebVar;
        this.B = gebVar2;
        this.D = -1L;
        if (rw4Var != null) {
            rw4Var.f4466i = this;
        }
        constraintLayout.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrM[0];
        this.C = frameLayout3;
        frameLayout3.setTag(null);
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
            this.D = 0L;
        }
        this.x.g();
        this.q.g();
        w7b w7bVar = (w7b) this.A.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.B.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.j() || this.q.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 8L;
        }
        this.x.k();
        this.q.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.x.s(ds5Var);
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
