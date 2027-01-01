package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.LinearLayoutAtViewPager2;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oz3 extends w7b {
    public static final rl7 S;
    public static final SparseIntArray T;
    public final CustomNestedScrollView A;
    public final tw4 B;
    public final XSlidingTabLayout2 C;
    public final xw4 D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final AppCompatTextView G;
    public final AppCompatTextView H;
    public final AppCompatTextView I;
    public final VoteCountDownText J;
    public final AppCompatTextView K;
    public final AppCompatTextView L;
    public final ViewPager2 M;
    public final View N;
    public final View O;
    public final CurVoteCountView P;
    public c Q;
    public long R;
    public final View q;
    public final ConstraintLayout r;
    public final Group s;
    public final ImageView t;
    public final RoundImageView u;
    public final ImageView v;
    public final ConstraintLayout w;
    public final LinearLayoutAtViewPager2 x;
    public final LoadFailView y;
    public final VictorRefreshLayoutV4 z;

    static {
        rl7 rl7Var = new rl7(26);
        S = rl7Var;
        rl7Var.g0(0, new int[]{4}, new String[]{"include_title_vote_ranking"}, new int[]{R.layout.include_title_vote_ranking});
        rl7Var.g0(1, new int[]{3}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.scroll_layout, 5);
        sparseIntArray.put(R.id.iv_head, 6);
        sparseIntArray.put(R.id.tv_module_name, 7);
        sparseIntArray.put(R.id.tv_title, 8);
        sparseIntArray.put(R.id.tv_subtitle, 9);
        sparseIntArray.put(R.id.view_vote_count, 10);
        sparseIntArray.put(R.id.group_normal_header, 11);
        sparseIntArray.put(R.id.layout_previous_wins_header, 12);
        sparseIntArray.put(R.id.iv_previous_wins_head, 13);
        sparseIntArray.put(R.id.view_previous_wins_head_mask, 14);
        sparseIntArray.put(R.id.tv_previous_wins_module_name, 15);
        sparseIntArray.put(R.id.tv_previous_wins_round_title, 16);
        sparseIntArray.put(R.id.iv_previous_wins_cover, 17);
        sparseIntArray.put(R.id.bg_cover, 18);
        sparseIntArray.put(R.id.tv_previous_wins_book_title, 19);
        sparseIntArray.put(R.id.tv_previous_wins_subtitle, 20);
        sparseIntArray.put(R.id.tv_watch_season, 21);
        sparseIntArray.put(R.id.tab_layout, 22);
        sparseIntArray.put(R.id.ll_page, 23);
        sparseIntArray.put(R.id.view_page2, 24);
        sparseIntArray.put(R.id.view_title_mask, 25);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz3(View view) {
        super(view, 3, null);
        Object[] objArrM = w7b.m(view, 26, S, T);
        View view2 = (View) objArrM[18];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        Group group = (Group) objArrM[11];
        ImageView imageView = (ImageView) objArrM[6];
        RoundImageView roundImageView = (RoundImageView) objArrM[17];
        ImageView imageView2 = (ImageView) objArrM[13];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[12];
        LinearLayoutAtViewPager2 linearLayoutAtViewPager2 = (LinearLayoutAtViewPager2) objArrM[23];
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        CustomNestedScrollView customNestedScrollView = (CustomNestedScrollView) objArrM[5];
        tw4 tw4Var = (tw4) objArrM[3];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[22];
        xw4 xw4Var = (xw4) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[19];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[15];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[20];
        VoteCountDownText voteCountDownText = (VoteCountDownText) objArrM[9];
        AppCompatTextView appCompatTextView6 = (AppCompatTextView) objArrM[8];
        AppCompatTextView appCompatTextView7 = (AppCompatTextView) objArrM[21];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[24];
        View view3 = (View) objArrM[14];
        View view4 = (View) objArrM[25];
        CurVoteCountView curVoteCountView = (CurVoteCountView) objArrM[10];
        this.q = view2;
        this.r = constraintLayout;
        this.s = group;
        this.t = imageView;
        this.u = roundImageView;
        this.v = imageView2;
        this.w = constraintLayout2;
        this.x = linearLayoutAtViewPager2;
        this.y = loadFailView;
        this.z = victorRefreshLayoutV4;
        this.A = customNestedScrollView;
        this.B = tw4Var;
        this.C = xSlidingTabLayout2;
        this.D = xw4Var;
        this.E = appCompatTextView;
        this.F = appCompatTextView2;
        this.G = appCompatTextView3;
        this.H = appCompatTextView4;
        this.I = appCompatTextView5;
        this.J = voteCountDownText;
        this.K = appCompatTextView6;
        this.L = appCompatTextView7;
        this.M = viewPager2;
        this.N = view3;
        this.O = view4;
        this.P = curVoteCountView;
        this.R = -1L;
        constraintLayout.setTag(null);
        loadFailView.setTag(null);
        victorRefreshLayoutV4.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        if (xw4Var != null) {
            xw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.R;
            this.R = 0L;
        }
        c cVar = this.Q;
        long j2 = j & 25;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = cVar != null ? cVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.y, uIStatus);
        }
        this.B.g();
        this.D.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.R != 0) {
                    return true;
                }
                return this.B.j() || this.D.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.R = 16L;
        }
        this.B.k();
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
                this.R |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.R |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.R |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.B.s(ds5Var);
        this.D.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.Q = (c) obj;
        synchronized (this) {
            this.R |= 8;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
