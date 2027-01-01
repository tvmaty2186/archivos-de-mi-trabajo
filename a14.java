package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.view.LibraryHistoryRecyclerView;
import com.newleaf.app.android.victor.view.LibraryNestedScrollView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a14 extends w7b {
    public static final rl7 R;
    public static final SparseIntArray S;
    public final LibraryHistoryRecyclerView A;
    public final LibraryNestedScrollView B;
    public final SmartRefreshLayout C;
    public final View D;
    public final TabLayout E;
    public final LoadFailView F;
    public final TextView G;
    public final TextView H;
    public final AppCompatTextView I;
    public final AppCompatTextView J;
    public final MyListBooksEditView K;
    public final NewMyListEditView L;
    public final NewMyListWatchListEditView M;
    public final View N;
    public final VoteEntranceView O;
    public e P;
    public long Q;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final pb5 s;
    public final ConstraintLayout t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ViewPager2 x;
    public final LoadFailView y;
    public final RelativeLayout z;

    static {
        rl7 rl7Var = new rl7(29);
        R = rl7Var;
        rl7Var.g0(2, new int[]{4}, new String[]{"item_new_my_list_title_layout"}, new int[]{R.layout.item_new_my_list_title_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.rl_title, 5);
        sparseIntArray.put(R.id.iv_back, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.smart_layout, 8);
        sparseIntArray.put(R.id.scrollView, 9);
        sparseIntArray.put(R.id.cl_vip_sub, 10);
        sparseIntArray.put(R.id.view_vip_bg, 11);
        sparseIntArray.put(R.id.iv_vip_img, 12);
        sparseIntArray.put(R.id.tv_vip_sub, 13);
        sparseIntArray.put(R.id.iv_right_arrow, 14);
        sparseIntArray.put(R.id.view_vote_enter, 15);
        sparseIntArray.put(R.id.cl_history, 16);
        sparseIntArray.put(R.id.tv_module_name, 17);
        sparseIntArray.put(R.id.iv_view_all, 18);
        sparseIntArray.put(R.id.rlv_history, 19);
        sparseIntArray.put(R.id.tv_history_empty_view, 20);
        sparseIntArray.put(R.id.cl_close_browsing_history, 21);
        sparseIntArray.put(R.id.tv_close_browsing, 22);
        sparseIntArray.put(R.id.tv_turn_on_button, 23);
        sparseIntArray.put(R.id.tab_layout, 24);
        sparseIntArray.put(R.id.library_view_pager, 25);
        sparseIntArray.put(R.id.view_edit_mylist, 26);
        sparseIntArray.put(R.id.view_edit_watchlist, 27);
        sparseIntArray.put(R.id.view_edit_books, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a14(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 29, R, S);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[21];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[2];
        pb5 pb5Var = (pb5) objArrM[4];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[10];
        ImageView imageView = (ImageView) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[14];
        ImageView imageView3 = (ImageView) objArrM[18];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[25];
        LoadFailView loadFailView = (LoadFailView) objArrM[3];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[5];
        LibraryHistoryRecyclerView libraryHistoryRecyclerView = (LibraryHistoryRecyclerView) objArrM[19];
        LibraryNestedScrollView libraryNestedScrollView = (LibraryNestedScrollView) objArrM[9];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[8];
        View view2 = (View) objArrM[1];
        TabLayout tabLayout = (TabLayout) objArrM[24];
        LoadFailView loadFailView2 = (LoadFailView) objArrM[20];
        TextView textView = (TextView) objArrM[17];
        TextView textView2 = (TextView) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[23];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[13];
        MyListBooksEditView myListBooksEditView = (MyListBooksEditView) objArrM[28];
        NewMyListEditView newMyListEditView = (NewMyListEditView) objArrM[26];
        NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) objArrM[27];
        View view3 = (View) objArrM[11];
        VoteEntranceView voteEntranceView = (VoteEntranceView) objArrM[15];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = pb5Var;
        this.t = constraintLayout3;
        this.u = imageView;
        this.v = imageView2;
        this.w = imageView3;
        this.x = viewPager2;
        this.y = loadFailView;
        this.z = relativeLayout;
        this.A = libraryHistoryRecyclerView;
        this.B = libraryNestedScrollView;
        this.C = smartRefreshLayout;
        this.D = view2;
        this.E = tabLayout;
        this.F = loadFailView2;
        this.G = textView;
        this.H = textView2;
        this.I = appCompatTextView;
        this.J = appCompatTextView2;
        this.K = myListBooksEditView;
        this.L = newMyListEditView;
        this.M = newMyListWatchListEditView;
        this.N = view3;
        this.O = voteEntranceView;
        this.Q = -1L;
        constraintLayout2.setTag(null);
        if (pb5Var != null) {
            pb5Var.f4466i = this;
        }
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.Q;
            this.Q = 0L;
        }
        e eVar = this.P;
        long j2 = 8 & j;
        int i2 = j2 != 0 ? z69.b : 0;
        long j3 = j & 13;
        UIStatus uIStatus = null;
        if (j3 != 0) {
            mr6 mr6Var = eVar != null ? eVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j3 != 0) {
            c6b.f(this.y, uIStatus);
        }
        if (j2 != 0) {
            c6b.a(this.D, -1, Integer.valueOf(i2));
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.s.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.Q = 8L;
        }
        this.s.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.Q |= 1;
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
            this.Q |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.P = (e) obj;
        synchronized (this) {
            this.Q |= 4;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
