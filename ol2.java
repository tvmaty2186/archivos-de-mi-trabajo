package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.SwitchButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ol2 extends w7b {
    public static final SparseIntArray X;
    public final LinearLayout A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final LinearLayout E;
    public final LinearLayout F;
    public final MaxDialogHeightNestedScrollView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final SwitchButton K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final View T;
    public final View U;
    public final View V;
    public long W;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final TextView w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.fl_close, 2);
        sparseIntArray.put(R.id.nestedScrollView, 3);
        sparseIntArray.put(R.id.dialog_more0, 4);
        sparseIntArray.put(R.id.more_audio, 5);
        sparseIntArray.put(R.id.tv_audio, 6);
        sparseIntArray.put(R.id.audio_text, 7);
        sparseIntArray.put(R.id.arrow_view0, 8);
        sparseIntArray.put(R.id.more_subtitle, 9);
        sparseIntArray.put(R.id.tv_subtitle, 10);
        sparseIntArray.put(R.id.subtitle_text, 11);
        sparseIntArray.put(R.id.arrow_view1, 12);
        sparseIntArray.put(R.id.dialog_more1, 13);
        sparseIntArray.put(R.id.more_speed, 14);
        sparseIntArray.put(R.id.tv_speed, 15);
        sparseIntArray.put(R.id.speed_text, 16);
        sparseIntArray.put(R.id.arrow_view2, 17);
        sparseIntArray.put(R.id.v_line, 18);
        sparseIntArray.put(R.id.more_quality, 19);
        sparseIntArray.put(R.id.tv_quality, 20);
        sparseIntArray.put(R.id.quality_text, 21);
        sparseIntArray.put(R.id.arrow_view3, 22);
        sparseIntArray.put(R.id.dialog_more2, 23);
        sparseIntArray.put(R.id.more_pip, 24);
        sparseIntArray.put(R.id.tv_pip, 25);
        sparseIntArray.put(R.id.switch_auto, 26);
        sparseIntArray.put(R.id.v_line2, 27);
        sparseIntArray.put(R.id.more_share, 28);
        sparseIntArray.put(R.id.tv_share, 29);
        sparseIntArray.put(R.id.arrow_view4, 30);
        sparseIntArray.put(R.id.v_line3, 31);
        sparseIntArray.put(R.id.ll_negative_feedback, 32);
        sparseIntArray.put(R.id.tv_feed_back, 33);
        sparseIntArray.put(R.id.arrow_view5, 34);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 35, null, X);
        ImageView imageView = (ImageView) objArrM[8];
        ImageView imageView2 = (ImageView) objArrM[12];
        ImageView imageView3 = (ImageView) objArrM[17];
        ImageView imageView4 = (ImageView) objArrM[22];
        ImageView imageView5 = (ImageView) objArrM[30];
        ImageView imageView6 = (ImageView) objArrM[34];
        TextView textView = (TextView) objArrM[7];
        LinearLayout linearLayout = (LinearLayout) objArrM[4];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[13];
        ImageView imageView7 = (ImageView) objArrM[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[32];
        LinearLayout linearLayout4 = (LinearLayout) objArrM[24];
        LinearLayout linearLayout5 = (LinearLayout) objArrM[19];
        LinearLayout linearLayout6 = (LinearLayout) objArrM[28];
        LinearLayout linearLayout7 = (LinearLayout) objArrM[14];
        LinearLayout linearLayout8 = (LinearLayout) objArrM[9];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[3];
        TextView textView2 = (TextView) objArrM[21];
        TextView textView3 = (TextView) objArrM[16];
        TextView textView4 = (TextView) objArrM[11];
        SwitchButton switchButton = (SwitchButton) objArrM[26];
        TextView textView5 = (TextView) objArrM[6];
        TextView textView6 = (TextView) objArrM[33];
        TextView textView7 = (TextView) objArrM[25];
        TextView textView8 = (TextView) objArrM[20];
        TextView textView9 = (TextView) objArrM[29];
        TextView textView10 = (TextView) objArrM[15];
        TextView textView11 = (TextView) objArrM[10];
        TextView textView12 = (TextView) objArrM[1];
        View view2 = (View) objArrM[18];
        View view3 = (View) objArrM[27];
        View view4 = (View) objArrM[31];
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = imageView4;
        this.u = imageView5;
        this.v = imageView6;
        this.w = textView;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = imageView7;
        this.A = linearLayout3;
        this.B = linearLayout4;
        this.C = linearLayout5;
        this.D = linearLayout6;
        this.E = linearLayout7;
        this.F = linearLayout8;
        this.G = maxDialogHeightNestedScrollView;
        this.H = textView2;
        this.I = textView3;
        this.J = textView4;
        this.K = switchButton;
        this.L = textView5;
        this.M = textView6;
        this.N = textView7;
        this.O = textView8;
        this.P = textView9;
        this.Q = textView10;
        this.R = textView11;
        this.S = textView12;
        this.T = view2;
        this.U = view3;
        this.V = view4;
        this.W = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.W = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.W != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.W = 1L;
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
