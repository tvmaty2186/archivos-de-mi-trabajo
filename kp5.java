package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.v2.ProfileVipCardV2View;
import com.newleaf.app.android.victor.view.UserAvatarView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class kp5 extends w7b {
    public static final SparseIntArray K;
    public final TextView A;
    public final TextView B;
    public final AppCompatTextView C;
    public final LinearLayout D;
    public final View E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final ProfileVipCardV2View H;
    public final FrameLayout I;
    public long J;
    public final ImageView q;
    public final UserAvatarView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final Space w;
    public final RecyclerView x;
    public final RecyclerView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.v_top_gradient, 1);
        sparseIntArray.put(R.id.scrollview, 2);
        sparseIntArray.put(R.id.iv_head, 3);
        sparseIntArray.put(R.id.tv_user_name, 4);
        sparseIntArray.put(R.id.v_uid_copy, 5);
        sparseIntArray.put(R.id.iv_account_type, 6);
        sparseIntArray.put(R.id.tv_uid, 7);
        sparseIntArray.put(R.id.iv_copy, 8);
        sparseIntArray.put(R.id.v_sign_in, 9);
        sparseIntArray.put(R.id.tv_login_reward, 10);
        sparseIntArray.put(R.id.vip_card_view, 11);
        sparseIntArray.put(R.id.v_wallet_entry, 12);
        sparseIntArray.put(R.id.iv_wallet_arrow, 13);
        sparseIntArray.put(R.id.rv_wallet_assets, 14);
        sparseIntArray.put(R.id.rv_profile_entries, 15);
        sparseIntArray.put(R.id.tv_gray_compatibility_test, 16);
        sparseIntArray.put(R.id.logo_top_space, 17);
        sparseIntArray.put(R.id.iv_reelshort_logo, 18);
        sparseIntArray.put(R.id.top_navigation, 19);
        sparseIntArray.put(R.id.iv_invitation, 20);
        sparseIntArray.put(R.id.iv_setting, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 22, null, K);
        ImageView imageView = (ImageView) objArrM[6];
        UserAvatarView userAvatarView = (UserAvatarView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[20];
        ImageView imageView3 = (ImageView) objArrM[18];
        ImageView imageView4 = (ImageView) objArrM[21];
        ImageView imageView5 = (ImageView) objArrM[13];
        Space space = (Space) objArrM[17];
        RecyclerView recyclerView = (RecyclerView) objArrM[15];
        RecyclerView recyclerView2 = (RecyclerView) objArrM[14];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[16];
        TextView textView = (TextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[9];
        View view2 = (View) objArrM[1];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[5];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[12];
        ProfileVipCardV2View profileVipCardV2View = (ProfileVipCardV2View) objArrM[11];
        this.q = imageView;
        this.r = userAvatarView;
        this.s = imageView2;
        this.t = imageView3;
        this.u = imageView4;
        this.v = imageView5;
        this.w = space;
        this.x = recyclerView;
        this.y = recyclerView2;
        this.z = appCompatTextView;
        this.A = textView;
        this.B = textView2;
        this.C = appCompatTextView2;
        this.D = linearLayout;
        this.E = view2;
        this.F = linearLayout2;
        this.G = linearLayout3;
        this.H = profileVipCardV2View;
        this.J = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.I = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.J = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.J = 1L;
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
