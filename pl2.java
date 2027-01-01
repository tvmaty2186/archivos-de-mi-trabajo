package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pl2 extends w7b {
    public static final SparseIntArray b0;
    public final LinearLayout A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final LinearLayout E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final LinearLayout H;
    public final LinearLayout I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final TextView V;
    public final TextView W;
    public final TextView X;
    public final TextView Y;
    public final TextView Z;
    public long a0;
    public final LinearLayout q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final ImageView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        b0 = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.fl_close, 2);
        sparseIntArray.put(R.id.dialog_quality, 3);
        sparseIntArray.put(R.id.more_quality_4K, 4);
        sparseIntArray.put(R.id.iv_4K, 5);
        sparseIntArray.put(R.id.tv_4K, 6);
        sparseIntArray.put(R.id.ll_vip_mark_4K, 7);
        sparseIntArray.put(R.id.tv_Ultra, 8);
        sparseIntArray.put(R.id.tv_vip_text_4K, 9);
        sparseIntArray.put(R.id.tv_limited4k, 10);
        sparseIntArray.put(R.id.more_quality_2K, 11);
        sparseIntArray.put(R.id.iv_2K, 12);
        sparseIntArray.put(R.id.tv_2K, 13);
        sparseIntArray.put(R.id.ll_vip_mark_2K, 14);
        sparseIntArray.put(R.id.tv_Quad, 15);
        sparseIntArray.put(R.id.tv_vip_text_2K, 16);
        sparseIntArray.put(R.id.tv_limited2k, 17);
        sparseIntArray.put(R.id.more_quality_1080P, 18);
        sparseIntArray.put(R.id.iv_1080, 19);
        sparseIntArray.put(R.id.tv_1080, 20);
        sparseIntArray.put(R.id.ll_vip_mark, 21);
        sparseIntArray.put(R.id.tv_full, 22);
        sparseIntArray.put(R.id.tv_vip, 23);
        sparseIntArray.put(R.id.tv_limited, 24);
        sparseIntArray.put(R.id.more_quality_720P, 25);
        sparseIntArray.put(R.id.iv_720, 26);
        sparseIntArray.put(R.id.tv_720, 27);
        sparseIntArray.put(R.id.more_quality_540P, 28);
        sparseIntArray.put(R.id.iv_540, 29);
        sparseIntArray.put(R.id.tv_540, 30);
        sparseIntArray.put(R.id.more_quality_360P, 31);
        sparseIntArray.put(R.id.iv_360, 32);
        sparseIntArray.put(R.id.tv_360, 33);
        sparseIntArray.put(R.id.more_quality_auto, 34);
        sparseIntArray.put(R.id.iv_auto, 35);
        sparseIntArray.put(R.id.tv_auto, 36);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 37, null, b0);
        LinearLayout linearLayout = (LinearLayout) objArrM[3];
        ImageView imageView = (ImageView) objArrM[2];
        ImageView imageView2 = (ImageView) objArrM[19];
        ImageView imageView3 = (ImageView) objArrM[12];
        ImageView imageView4 = (ImageView) objArrM[32];
        ImageView imageView5 = (ImageView) objArrM[5];
        ImageView imageView6 = (ImageView) objArrM[29];
        ImageView imageView7 = (ImageView) objArrM[26];
        ImageView imageView8 = (ImageView) objArrM[35];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[21];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[14];
        LinearLayout linearLayout4 = (LinearLayout) objArrM[7];
        LinearLayout linearLayout5 = (LinearLayout) objArrM[18];
        LinearLayout linearLayout6 = (LinearLayout) objArrM[11];
        LinearLayout linearLayout7 = (LinearLayout) objArrM[31];
        LinearLayout linearLayout8 = (LinearLayout) objArrM[4];
        LinearLayout linearLayout9 = (LinearLayout) objArrM[28];
        LinearLayout linearLayout10 = (LinearLayout) objArrM[25];
        LinearLayout linearLayout11 = (LinearLayout) objArrM[34];
        TextView textView = (TextView) objArrM[20];
        TextView textView2 = (TextView) objArrM[13];
        TextView textView3 = (TextView) objArrM[33];
        TextView textView4 = (TextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[30];
        TextView textView6 = (TextView) objArrM[27];
        TextView textView7 = (TextView) objArrM[36];
        TextView textView8 = (TextView) objArrM[22];
        TextView textView9 = (TextView) objArrM[24];
        TextView textView10 = (TextView) objArrM[17];
        TextView textView11 = (TextView) objArrM[10];
        TextView textView12 = (TextView) objArrM[15];
        TextView textView13 = (TextView) objArrM[1];
        TextView textView14 = (TextView) objArrM[8];
        TextView textView15 = (TextView) objArrM[23];
        TextView textView16 = (TextView) objArrM[16];
        TextView textView17 = (TextView) objArrM[9];
        this.q = linearLayout;
        this.r = imageView;
        this.s = imageView2;
        this.t = imageView3;
        this.u = imageView4;
        this.v = imageView5;
        this.w = imageView6;
        this.x = imageView7;
        this.y = imageView8;
        this.z = linearLayout2;
        this.A = linearLayout3;
        this.B = linearLayout4;
        this.C = linearLayout5;
        this.D = linearLayout6;
        this.E = linearLayout7;
        this.F = linearLayout8;
        this.G = linearLayout9;
        this.H = linearLayout10;
        this.I = linearLayout11;
        this.J = textView;
        this.K = textView2;
        this.L = textView3;
        this.M = textView4;
        this.N = textView5;
        this.O = textView6;
        this.P = textView7;
        this.Q = textView8;
        this.R = textView9;
        this.S = textView10;
        this.T = textView11;
        this.U = textView12;
        this.V = textView13;
        this.W = textView14;
        this.X = textView15;
        this.Y = textView16;
        this.Z = textView17;
        this.a0 = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.a0 = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.a0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.a0 = 1L;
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
