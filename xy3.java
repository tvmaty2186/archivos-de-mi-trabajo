package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.UserAvatarView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xy3 extends w7b {
    public static final rl7 S;
    public static final SparseIntArray T;
    public final ConstraintLayout A;
    public final LoadFailView B;
    public final FrameLayout C;
    public final CustomNestedScrollView D;
    public final LoadFailView E;
    public final ww4 F;
    public final ExpandTextView2 G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final View O;
    public final View P;
    public final ViewPager2 Q;
    public long R;
    public final ConstraintLayout q;
    public final TextView r;
    public final Group s;
    public final ConstraintLayout t;
    public final ConstraintLayout u;
    public final View v;
    public final FrameLayout w;
    public final ImageView x;
    public final ImageView y;
    public final UserAvatarView z;

    static {
        rl7 rl7Var = new rl7(28);
        S = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.scroll_layout, 2);
        sparseIntArray.put(R.id.cl_content, 3);
        sparseIntArray.put(R.id.fl_mask, 4);
        sparseIntArray.put(R.id.iv_blur_book_poster, 5);
        sparseIntArray.put(R.id.v_blur_book_cover, 6);
        sparseIntArray.put(R.id.v_top_cover, 7);
        sparseIntArray.put(R.id.cl_detail, 8);
        sparseIntArray.put(R.id.iv_head, 9);
        sparseIntArray.put(R.id.tv_name, 10);
        sparseIntArray.put(R.id.tv_follow_num, 11);
        sparseIntArray.put(R.id.tv_follow, 12);
        sparseIntArray.put(R.id.des_layout, 13);
        sparseIntArray.put(R.id.tv_actor_des, 14);
        sparseIntArray.put(R.id.tv_collapse, 15);
        sparseIntArray.put(R.id.btn_follow, 16);
        sparseIntArray.put(R.id.iv_follow_icon, 17);
        sparseIntArray.put(R.id.btn_tv_follow, 18);
        sparseIntArray.put(R.id.ll_page, 19);
        sparseIntArray.put(R.id.tv_episode_title, 20);
        sparseIntArray.put(R.id.channel_tab, 21);
        sparseIntArray.put(R.id.tv_hot, 22);
        sparseIntArray.put(R.id.divider_line, 23);
        sparseIntArray.put(R.id.tv_new, 24);
        sparseIntArray.put(R.id.vp2, 25);
        sparseIntArray.put(R.id.series_load_fail_view, 26);
        sparseIntArray.put(R.id.load_fail_view, 27);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 28, S, T);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[16];
        TextView textView = (TextView) objArrM[18];
        Group group = (Group) objArrM[21];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[3];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[8];
        View view2 = (View) objArrM[23];
        FrameLayout frameLayout = (FrameLayout) objArrM[4];
        ImageView imageView = (ImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[17];
        UserAvatarView userAvatarView = (UserAvatarView) objArrM[9];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM[19];
        LoadFailView loadFailView = (LoadFailView) objArrM[27];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        CustomNestedScrollView customNestedScrollView = (CustomNestedScrollView) objArrM[2];
        LoadFailView loadFailView2 = (LoadFailView) objArrM[26];
        ww4 ww4Var = (ww4) objArrM[1];
        ExpandTextView2 expandTextView2 = (ExpandTextView2) objArrM[14];
        TextView textView2 = (TextView) objArrM[15];
        TextView textView3 = (TextView) objArrM[20];
        TextView textView4 = (TextView) objArrM[12];
        TextView textView5 = (TextView) objArrM[11];
        TextView textView6 = (TextView) objArrM[22];
        TextView textView7 = (TextView) objArrM[10];
        TextView textView8 = (TextView) objArrM[24];
        View view3 = (View) objArrM[6];
        View view4 = (View) objArrM[7];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[25];
        this.q = constraintLayout;
        this.r = textView;
        this.s = group;
        this.t = constraintLayout2;
        this.u = constraintLayout3;
        this.v = view2;
        this.w = frameLayout;
        this.x = imageView;
        this.y = imageView2;
        this.z = userAvatarView;
        this.A = constraintLayout4;
        this.B = loadFailView;
        this.C = frameLayout2;
        this.D = customNestedScrollView;
        this.E = loadFailView2;
        this.F = ww4Var;
        this.G = expandTextView2;
        this.H = textView2;
        this.I = textView3;
        this.J = textView4;
        this.K = textView5;
        this.L = textView6;
        this.M = textView7;
        this.N = textView8;
        this.O = view3;
        this.P = view4;
        this.Q = viewPager2;
        this.R = -1L;
        frameLayout2.setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.R = 0L;
        }
        this.F.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.R != 0) {
                    return true;
                }
                return this.F.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.R = 2L;
        }
        this.F.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.R |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.F.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
