package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jm2 extends w7b {
    public static final SparseIntArray N;
    public final TextView A;
    public final View B;
    public final TextView C;
    public final View D;
    public final TextView E;
    public final ProgressBar F;
    public final ScrollView G;
    public final View H;
    public final ImageView I;
    public final LinearLayout J;
    public final TextView K;
    public final FrameLayout L;
    public long M;
    public final TextView q;
    public final LinearLayout r;
    public final LinearLayout s;
    public final ImageView t;
    public final View u;
    public final TextView v;
    public final TextView w;
    public final FrameLayout x;
    public final TextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.sheet, 1);
        sparseIntArray.put(R.id.tv_logo, 2);
        sparseIntArray.put(R.id.title_skeleton, 3);
        sparseIntArray.put(R.id.panel_title, 4);
        sparseIntArray.put(R.id.description_skeleton, 5);
        sparseIntArray.put(R.id.description, 6);
        sparseIntArray.put(R.id.account_card, 7);
        sparseIntArray.put(R.id.avatar, 8);
        sparseIntArray.put(R.id.avatar_skeleton, 9);
        sparseIntArray.put(R.id.name_skeleton, 10);
        sparseIntArray.put(R.id.account_details, 11);
        sparseIntArray.put(R.id.account, 12);
        sparseIntArray.put(R.id.vip_badge, 13);
        sparseIntArray.put(R.id.vip_title, 14);
        sparseIntArray.put(R.id.guest_divider, 15);
        sparseIntArray.put(R.id.guest, 16);
        sparseIntArray.put(R.id.message, 17);
        sparseIntArray.put(R.id.cancel, 18);
        sparseIntArray.put(R.id.confirm_container, 19);
        sparseIntArray.put(R.id.confirm, 20);
        sparseIntArray.put(R.id.progress, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 22, null, N);
        TextView textView = (TextView) objArrM[12];
        LinearLayout linearLayout = (LinearLayout) objArrM[7];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[11];
        ImageView imageView = (ImageView) objArrM[8];
        View view2 = (View) objArrM[9];
        TextView textView2 = (TextView) objArrM[18];
        TextView textView3 = (TextView) objArrM[20];
        FrameLayout frameLayout = (FrameLayout) objArrM[19];
        TextView textView4 = (TextView) objArrM[6];
        View view3 = (View) objArrM[5];
        TextView textView5 = (TextView) objArrM[16];
        View view4 = (View) objArrM[15];
        TextView textView6 = (TextView) objArrM[17];
        View view5 = (View) objArrM[10];
        TextView textView7 = (TextView) objArrM[4];
        ProgressBar progressBar = (ProgressBar) objArrM[21];
        ScrollView scrollView = (ScrollView) objArrM[1];
        View view6 = (View) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[13];
        TextView textView8 = (TextView) objArrM[14];
        this.q = textView;
        this.r = linearLayout;
        this.s = linearLayout2;
        this.t = imageView;
        this.u = view2;
        this.v = textView2;
        this.w = textView3;
        this.x = frameLayout;
        this.y = textView4;
        this.z = view3;
        this.A = textView5;
        this.B = view4;
        this.C = textView6;
        this.D = view5;
        this.E = textView7;
        this.F = progressBar;
        this.G = scrollView;
        this.H = view6;
        this.I = imageView2;
        this.J = linearLayout3;
        this.K = textView8;
        this.M = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.L = frameLayout2;
        frameLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.M = 1L;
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
