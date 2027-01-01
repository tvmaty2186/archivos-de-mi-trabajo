package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hl2 extends w7b {
    public static final SparseIntArray R;
    public final LinearLayout A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final AppCompatTextView N;
    public final AppCompatTextView O;
    public final TextView P;
    public long Q;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final FrameLayout w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.ll_offer_container, 2);
        sparseIntArray.put(R.id.ll_offer_item_1, 3);
        sparseIntArray.put(R.id.iv_offer_icon_1, 4);
        sparseIntArray.put(R.id.tv_offer_value_1, 5);
        sparseIntArray.put(R.id.tv_offer_desc_1, 6);
        sparseIntArray.put(R.id.tv_offer_plus, 7);
        sparseIntArray.put(R.id.ll_offer_item_2, 8);
        sparseIntArray.put(R.id.iv_offer_icon_2, 9);
        sparseIntArray.put(R.id.tv_offer_value_2, 10);
        sparseIntArray.put(R.id.tv_offer_desc_2, 11);
        sparseIntArray.put(R.id.ll_fallback, 12);
        sparseIntArray.put(R.id.ll_fallback_card_bottom, 13);
        sparseIntArray.put(R.id.iv_fallback_avatar_bottom, 14);
        sparseIntArray.put(R.id.tv_fallback_bottom, 15);
        sparseIntArray.put(R.id.ll_fallback_card_middle, 16);
        sparseIntArray.put(R.id.iv_fallback_avatar_middle, 17);
        sparseIntArray.put(R.id.tv_fallback_middle, 18);
        sparseIntArray.put(R.id.ll_fallback_card_top, 19);
        sparseIntArray.put(R.id.iv_fallback_avatar_top, 20);
        sparseIntArray.put(R.id.tv_fallback_top, 21);
        sparseIntArray.put(R.id.ll_fallback_card_incoming, 22);
        sparseIntArray.put(R.id.iv_fallback_avatar_incoming, 23);
        sparseIntArray.put(R.id.tv_fallback_incoming, 24);
        sparseIntArray.put(R.id.tv_continue, 25);
        sparseIntArray.put(R.id.tv_exit, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 27, null, R);
        ImageView imageView = (ImageView) objArrM[14];
        ImageView imageView2 = (ImageView) objArrM[23];
        ImageView imageView3 = (ImageView) objArrM[17];
        ImageView imageView4 = (ImageView) objArrM[20];
        ImageView imageView5 = (ImageView) objArrM[4];
        ImageView imageView6 = (ImageView) objArrM[9];
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        FrameLayout frameLayout = (FrameLayout) objArrM[12];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[13];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[22];
        LinearLayout linearLayout4 = (LinearLayout) objArrM[16];
        LinearLayout linearLayout5 = (LinearLayout) objArrM[19];
        LinearLayout linearLayout6 = (LinearLayout) objArrM[2];
        LinearLayout linearLayout7 = (LinearLayout) objArrM[3];
        LinearLayout linearLayout8 = (LinearLayout) objArrM[8];
        TextView textView = (TextView) objArrM[25];
        TextView textView2 = (TextView) objArrM[26];
        TextView textView3 = (TextView) objArrM[15];
        TextView textView4 = (TextView) objArrM[24];
        TextView textView5 = (TextView) objArrM[18];
        TextView textView6 = (TextView) objArrM[21];
        TextView textView7 = (TextView) objArrM[6];
        TextView textView8 = (TextView) objArrM[11];
        TextView textView9 = (TextView) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[10];
        TextView textView10 = (TextView) objArrM[1];
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = imageView4;
        this.u = imageView5;
        this.v = imageView6;
        this.w = frameLayout;
        this.x = linearLayout2;
        this.y = linearLayout3;
        this.z = linearLayout4;
        this.A = linearLayout5;
        this.B = linearLayout6;
        this.C = linearLayout7;
        this.D = linearLayout8;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
        this.H = textView4;
        this.I = textView5;
        this.J = textView6;
        this.K = textView7;
        this.L = textView8;
        this.M = textView9;
        this.N = appCompatTextView;
        this.O = appCompatTextView2;
        this.P = textView10;
        this.Q = -1L;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.Q = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.Q = 1L;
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
