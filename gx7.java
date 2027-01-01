package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gx7 extends w7b {
    public static final SparseIntArray M;
    public final ConstraintLayout A;
    public final SeekBar B;
    public final TextView C;
    public final AppCompatTextView D;
    public final TextView E;
    public final AppCompatTextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public long L;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final RoundImageView u;
    public final ImageView v;
    public final ConstraintLayout w;
    public final RelativeLayout x;
    public final LinearLayout y;
    public final RelativeLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.tv_episode_title, 3);
        sparseIntArray.put(R.id.tv_play_speed, 4);
        sparseIntArray.put(R.id.iv_speed_icon, 5);
        sparseIntArray.put(R.id.rl_player_control, 6);
        sparseIntArray.put(R.id.tv_play_time, 7);
        sparseIntArray.put(R.id.tv_play_time_unit, 8);
        sparseIntArray.put(R.id.tv_total_time, 9);
        sparseIntArray.put(R.id.seek_bar, 10);
        sparseIntArray.put(R.id.ll_like, 11);
        sparseIntArray.put(R.id.iv_collect, 12);
        sparseIntArray.put(R.id.tv_collect_num, 13);
        sparseIntArray.put(R.id.iv_like, 14);
        sparseIntArray.put(R.id.tv_like_num, 15);
        sparseIntArray.put(R.id.layout_catalog, 16);
        sparseIntArray.put(R.id.img_catalog, 17);
        sparseIntArray.put(R.id.tv_catalog_name, 18);
        sparseIntArray.put(R.id.img_arrow, 19);
        sparseIntArray.put(R.id.ll_play_thumbnail, 20);
        sparseIntArray.put(R.id.tv_seek_time, 21);
        sparseIntArray.put(R.id.iv_play_thumbnail, 22);
        sparseIntArray.put(R.id.iv_play_status, 23);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gx7(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 24, M);
        View view = viewArr[0];
        ImageView imageView = (ImageView) objArrN[2];
        ImageView imageView2 = (ImageView) objArrN[12];
        ImageView imageView3 = (ImageView) objArrN[14];
        ImageView imageView4 = (ImageView) objArrN[23];
        RoundImageView roundImageView = (RoundImageView) objArrN[22];
        ImageView imageView5 = (ImageView) objArrN[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[16];
        RelativeLayout relativeLayout = (RelativeLayout) objArrN[1];
        LinearLayout linearLayout = (LinearLayout) objArrN[11];
        RelativeLayout relativeLayout2 = (RelativeLayout) objArrN[20];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrN[0];
        SeekBar seekBar = (SeekBar) objArrN[10];
        TextView textView = (TextView) objArrN[18];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrN[13];
        TextView textView2 = (TextView) objArrN[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrN[15];
        TextView textView3 = (TextView) objArrN[4];
        TextView textView4 = (TextView) objArrN[7];
        TextView textView5 = (TextView) objArrN[8];
        TextView textView6 = (TextView) objArrN[21];
        TextView textView7 = (TextView) objArrN[9];
        super(view, 0, null);
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = imageView4;
        this.u = roundImageView;
        this.v = imageView5;
        this.w = constraintLayout;
        this.x = relativeLayout;
        this.y = linearLayout;
        this.z = relativeLayout2;
        this.A = constraintLayout2;
        this.B = seekBar;
        this.C = textView;
        this.D = appCompatTextView;
        this.E = textView2;
        this.F = appCompatTextView2;
        this.G = textView3;
        this.H = textView4;
        this.I = textView5;
        this.J = textView6;
        this.K = textView7;
        this.L = -1L;
        relativeLayout.setTag(null);
        constraintLayout2.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.L = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.L = 1L;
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
