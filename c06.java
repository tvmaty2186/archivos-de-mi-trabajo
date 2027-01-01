package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c06 extends w7b {
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final ConstraintLayout F;
    public long G;
    public final Group q;
    public final Group r;
    public final Group s;
    public final Group t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final TextView w;
    public final AppCompatTextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.tv_login_reward_tips, 1);
        sparseIntArray.put(R.id.v_facebook, 2);
        sparseIntArray.put(R.id.iv_reward_coin, 3);
        sparseIntArray.put(R.id.g_login_reward_tips, 4);
        sparseIntArray.put(R.id.iv_fb_logo, 5);
        sparseIntArray.put(R.id.tv_login_facebook, 6);
        sparseIntArray.put(R.id.v_google, 7);
        sparseIntArray.put(R.id.iv_google_logo, 8);
        sparseIntArray.put(R.id.tv_login_google, 9);
        sparseIntArray.put(R.id.v_tiktok, 10);
        sparseIntArray.put(R.id.iv_tiktok_logo, 11);
        sparseIntArray.put(R.id.tv_login_tiktok, 12);
        sparseIntArray.put(R.id.g_login_tiktok, 13);
        sparseIntArray.put(R.id.v_email, 14);
        sparseIntArray.put(R.id.iv_email_logo, 15);
        sparseIntArray.put(R.id.tv_login_email, 16);
        sparseIntArray.put(R.id.g_login_email, 17);
        sparseIntArray.put(R.id.v_phone, 18);
        sparseIntArray.put(R.id.iv_phone_logo, 19);
        sparseIntArray.put(R.id.tv_login_phone, 20);
        sparseIntArray.put(R.id.g_login_phone, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 22, null, H);
        Group group = (Group) objArrM[17];
        Group group2 = (Group) objArrM[21];
        Group group3 = (Group) objArrM[4];
        Group group4 = (Group) objArrM[13];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        TextView textView = (TextView) objArrM[9];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[20];
        TextView textView2 = (TextView) objArrM[1];
        TextView textView3 = (TextView) objArrM[12];
        View view2 = (View) objArrM[14];
        View view3 = (View) objArrM[2];
        View view4 = (View) objArrM[7];
        View view5 = (View) objArrM[18];
        View view6 = (View) objArrM[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        this.q = group;
        this.r = group2;
        this.s = group3;
        this.t = group4;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = textView;
        this.x = appCompatTextView3;
        this.y = textView2;
        this.z = textView3;
        this.A = view2;
        this.B = view3;
        this.C = view4;
        this.D = view5;
        this.E = view6;
        this.F = constraintLayout;
        this.G = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 1L;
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
