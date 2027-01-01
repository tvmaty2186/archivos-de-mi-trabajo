package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.CleanScreenButton;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dz7 extends w7b {
    public static final rl7 Z;
    public static final SparseIntArray a0;
    public final ConstraintLayout A;
    public final FrameLayout B;
    public final LoadFailView C;
    public final oj2 D;
    public final geb E;
    public final LinearLayout F;
    public final ConstraintLayout G;
    public final ImageView H;
    public final ConstraintLayout I;
    public final ImageView J;
    public final SeekBar K;
    public final TextView L;
    public final Space M;
    public final RelativeLayout N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final FrameLayout V;
    public final geb W;
    public final geb X;
    public long Y;
    public final CleanScreenButton q;
    public final qw4 r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final LottieAnimationView v;
    public final ImageView w;
    public final ConstraintLayout x;
    public final ConstraintLayout y;
    public final LinearLayout z;

    static {
        rl7 rl7Var = new rl7(37);
        Z = rl7Var;
        rl7Var.g0(1, new int[]{2, 3}, new String[]{"include_layout_player_control", "dialog_common_view_loading"}, new int[]{R.layout.include_layout_player_control, R.layout.dialog_common_view_loading});
        SparseIntArray sparseIntArray = new SparseIntArray();
        a0 = sparseIntArray;
        sparseIntArray.put(R.id.video_play_layout, 4);
        sparseIntArray.put(R.id.subtitle_layout, 5);
        sparseIntArray.put(R.id.iv_video_poster, 6);
        sparseIntArray.put(R.id.img_control_bg, 7);
        sparseIntArray.put(R.id.set_landscape, 8);
        sparseIntArray.put(R.id.space, 9);
        sparseIntArray.put(R.id.seek_bar, 10);
        sparseIntArray.put(R.id.iv_video_loading, 11);
        sparseIntArray.put(R.id.layout_bottom, 12);
        sparseIntArray.put(R.id.layout_catalog, 13);
        sparseIntArray.put(R.id.img_catalog, 14);
        sparseIntArray.put(R.id.layout_catalog_text, 15);
        sparseIntArray.put(R.id.tv_catalog_series, 16);
        sparseIntArray.put(R.id.tv_catalog_name, 17);
        sparseIntArray.put(R.id.img_arrow, 18);
        sparseIntArray.put(R.id.layout_playlist_bottom, 19);
        sparseIntArray.put(R.id.playlist_catalog, 20);
        sparseIntArray.put(R.id.img_playlist_catalog, 21);
        sparseIntArray.put(R.id.tv_playlist_season, 22);
        sparseIntArray.put(R.id.tv_playlist_episode, 23);
        sparseIntArray.put(R.id.tv_playlist_episode_total, 24);
        sparseIntArray.put(R.id.playlist_entry, 25);
        sparseIntArray.put(R.id.tv_playlist_title, 26);
        sparseIntArray.put(R.id.tv_playlist_count, 27);
        sparseIntArray.put(R.id.img_playlist_arrow, 28);
        sparseIntArray.put(R.id.rstv_entry, 29);
        sparseIntArray.put(R.id.rstv_reward_icon, 30);
        sparseIntArray.put(R.id.rstv_close, 31);
        sparseIntArray.put(R.id.btn_clean_screen, 32);
        sparseIntArray.put(R.id.load_fail_view, 33);
        sparseIntArray.put(R.id.player_control_land, 34);
        sparseIntArray.put(R.id.view_stub_pay_panel, 35);
        sparseIntArray.put(R.id.view_stub_interact_pay_panel, 36);
    }

    public dz7(View view) {
        Object[] objArrM = w7b.m(view, 37, Z, a0);
        CleanScreenButton cleanScreenButton = (CleanScreenButton) objArrM[32];
        qw4 qw4Var = (qw4) objArrM[2];
        ImageView imageView = (ImageView) objArrM[7];
        ImageView imageView2 = (ImageView) objArrM[28];
        ImageView imageView3 = (ImageView) objArrM[21];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[11];
        ImageView imageView4 = (ImageView) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[12];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[13];
        LinearLayout linearLayout = (LinearLayout) objArrM[15];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[19];
        FrameLayout frameLayout = (FrameLayout) objArrM[1];
        LoadFailView loadFailView = (LoadFailView) objArrM[33];
        oj2 oj2Var = (oj2) objArrM[3];
        geb gebVar = new geb((ViewStub) objArrM[34]);
        LinearLayout linearLayout2 = (LinearLayout) objArrM[20];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM[25];
        ImageView imageView5 = (ImageView) objArrM[31];
        ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrM[29];
        ImageView imageView6 = (ImageView) objArrM[30];
        SeekBar seekBar = (SeekBar) objArrM[10];
        TextView textView = (TextView) objArrM[8];
        Space space = (Space) objArrM[9];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[5];
        TextView textView2 = (TextView) objArrM[17];
        TextView textView3 = (TextView) objArrM[16];
        TextView textView4 = (TextView) objArrM[27];
        TextView textView5 = (TextView) objArrM[23];
        TextView textView6 = (TextView) objArrM[24];
        TextView textView7 = (TextView) objArrM[22];
        TextView textView8 = (TextView) objArrM[26];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[4];
        geb gebVar2 = new geb((ViewStub) objArrM[36]);
        geb gebVar3 = new geb((ViewStub) objArrM[35]);
        super(view, 2, null);
        this.q = cleanScreenButton;
        this.r = qw4Var;
        this.s = imageView;
        this.t = imageView2;
        this.u = imageView3;
        this.v = lottieAnimationView;
        this.w = imageView4;
        this.x = constraintLayout;
        this.y = constraintLayout2;
        this.z = linearLayout;
        this.A = constraintLayout3;
        this.B = frameLayout;
        this.C = loadFailView;
        this.D = oj2Var;
        this.E = gebVar;
        this.F = linearLayout2;
        this.G = constraintLayout4;
        this.H = imageView5;
        this.I = constraintLayout5;
        this.J = imageView6;
        this.K = seekBar;
        this.L = textView;
        this.M = space;
        this.N = relativeLayout;
        this.O = textView2;
        this.P = textView3;
        this.Q = textView4;
        this.R = textView5;
        this.S = textView6;
        this.T = textView7;
        this.U = textView8;
        this.V = frameLayout2;
        this.W = gebVar2;
        this.X = gebVar3;
        this.Y = -1L;
        if (qw4Var != null) {
            qw4Var.f4466i = this;
        }
        frameLayout.setTag(null);
        if (oj2Var != null) {
            oj2Var.f4466i = this;
        }
        ((ConstraintLayout) objArrM[0]).setTag(null);
        gebVar.c = this;
        gebVar2.c = this;
        gebVar3.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.Y = 0L;
        }
        this.r.g();
        this.D.g();
        w7b w7bVar = (w7b) this.E.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.W.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
        }
        w7b w7bVar3 = (w7b) this.X.b;
        if (w7bVar3 != null) {
            w7bVar3.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.Y != 0) {
                    return true;
                }
                return this.r.j() || this.D.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.Y = 4L;
        }
        this.r.k();
        this.D.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.Y |= 1;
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
            this.Y |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.r.s(ds5Var);
        this.D.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
