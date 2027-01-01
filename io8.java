package defpackage;

import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class io8 implements df7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cq4 b;

    public /* synthetic */ io8(cq4 cq4Var, int i2) {
        this.a = i2;
        this.b = cq4Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    @Override // defpackage.df7
    public final void d() {
        int iIntValue;
        View viewFindSnapView;
        Integer numValueOf;
        int iIntValue2;
        View viewFindSnapView2;
        int i2 = this.a;
        cq4 cq4Var = this.b;
        switch (i2) {
            case 0:
                jo8 jo8Var = (jo8) cq4Var;
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = jo8Var.q;
                if (playerExitRecommendLayoutManager == null || (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) == null) {
                    iIntValue = -1;
                } else {
                    jo8Var.f3413h = viewFindSnapView.getWidth();
                    PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager2 = jo8Var.q;
                    numValueOf = playerExitRecommendLayoutManager2 != null ? Integer.valueOf(playerExitRecommendLayoutManager2.getPosition(viewFindSnapView)) : null;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = -1;
                    }
                }
                jo8Var.f = iIntValue;
                np0 np0Var = jo8Var.r;
                int iA = np0Var != null ? np0Var.a(iIntValue) : 0;
                if (iA != -1) {
                    jo8Var.e = iA;
                }
                jo8.b(jo8Var);
                jo8Var.b.post(new ho8(jo8Var, 1));
                jo8Var.g = 0;
                if (jo8Var.c.b() != Lifecycle$State.RESUMED) {
                    jo8.i(jo8Var);
                } else {
                    jo8.h(jo8Var, iA);
                }
                break;
            default:
                lo8 lo8Var = (lo8) cq4Var;
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager3 = lo8Var.k;
                if (playerExitRecommendLayoutManager3 == null || (viewFindSnapView2 = playerExitRecommendLayoutManager3.A.findSnapView(playerExitRecommendLayoutManager3)) == null) {
                    iIntValue2 = -1;
                } else {
                    lo8Var.u = viewFindSnapView2.getWidth();
                    PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager4 = lo8Var.k;
                    numValueOf = playerExitRecommendLayoutManager4 != null ? Integer.valueOf(playerExitRecommendLayoutManager4.getPosition(viewFindSnapView2)) : null;
                    if (numValueOf != null) {
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                }
                lo8Var.e = iIntValue2;
                no8 no8Var = lo8Var.l;
                int iA2 = no8Var != null ? no8Var.a(iIntValue2) : 0;
                if (iA2 != -1) {
                    lo8Var.d = iA2;
                }
                lo8.e(lo8Var);
                lo8Var.t = 0;
                if (lo8Var.c.b() != Lifecycle$State.RESUMED) {
                    lo8Var.n(false, false);
                } else {
                    lo8.m(lo8Var, lo8Var.d);
                }
                break;
        }
    }

    @Override // defpackage.df7
    public final void e(View view, int i2, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                lo8 lo8Var = (lo8) this.b;
                no8 no8Var = lo8Var.l;
                if (lo8Var.d == (no8Var != null ? no8Var.a(i2) : 0)) {
                    lo8Var.n(false, false);
                }
                break;
        }
    }

    @Override // defpackage.df7
    public final void g(int i2) {
        int i3 = this.a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[PHI: r7
      0x00ae: PHI (r7v7 androidx.recyclerview.widget.c0) = (r7v5 androidx.recyclerview.widget.c0), (r7v9 androidx.recyclerview.widget.c0) binds: [B:45:0x00ba, B:42:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.df7
    public final void h(int i2) {
        c0 c0VarFindViewHolderForLayoutPosition;
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        int i3 = this.a;
        cq4 cq4Var = this.b;
        switch (i3) {
            case 0:
                jo8 jo8Var = (jo8) cq4Var;
                jo8Var.g += i2;
                RecyclerView recyclerView = jo8Var.b;
                int childCount = recyclerView.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = recyclerView.getChildAt(i4);
                    if (childAt != null) {
                        childAt.setAlpha(0.3f);
                    }
                }
                c0 c0VarFindViewHolderForLayoutPosition2 = recyclerView.findViewHolderForLayoutPosition(jo8Var.f);
                mp0 mp0Var = null;
                mp0 mp0Var2 = c0VarFindViewHolderForLayoutPosition2 instanceof mp0 ? (mp0) c0VarFindViewHolderForLayoutPosition2 : null;
                float fC = jg8.c(Math.abs(jo8Var.g) / jo8Var.f3413h, 0.0f, 1.0f);
                if (mp0Var2 != null && (view2 = mp0Var2.itemView) != null) {
                    view2.setAlpha(1.0f - (fC * 0.7f));
                }
                int i5 = jo8Var.g;
                int i6 = jo8Var.f;
                if (i5 < 0) {
                    c0VarFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i6 - 1);
                    if (c0VarFindViewHolderForLayoutPosition instanceof mp0) {
                        mp0Var = (mp0) c0VarFindViewHolderForLayoutPosition;
                    }
                } else {
                    c0VarFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i6 + 1);
                    if (c0VarFindViewHolderForLayoutPosition instanceof mp0) {
                        mp0Var = (mp0) c0VarFindViewHolderForLayoutPosition;
                    }
                }
                if (mp0Var != null && (view = mp0Var.itemView) != null) {
                    view.setAlpha((fC * 0.7f) + 0.3f);
                    break;
                }
                break;
            default:
                lo8 lo8Var = (lo8) cq4Var;
                lo8Var.t += i2;
                gc5 gc5VarH = lo8Var.h(lo8Var.e);
                if (gc5VarH != null && (view5 = gc5VarH.t) != null) {
                    view5.setVisibility(0);
                }
                float fAbs = Math.abs(lo8Var.t) / lo8Var.u;
                if (gc5VarH != null && (view4 = gc5VarH.t) != null) {
                    view4.setAlpha(fAbs);
                }
                int i7 = lo8Var.t;
                int i8 = lo8Var.e;
                gc5 gc5VarH2 = i7 < 0 ? lo8Var.h(i8 - 1) : lo8Var.h(i8 + 1);
                if (gc5VarH2 != null && (view3 = gc5VarH2.t) != null) {
                    view3.setAlpha(1.0f - fAbs);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.df7
    public final void onPageSelected(int i2) {
        int i3 = this.a;
        cq4 cq4Var = this.b;
        switch (i3) {
            case 0:
                jo8 jo8Var = (jo8) cq4Var;
                np0 np0Var = jo8Var.r;
                int iA = np0Var != null ? np0Var.a(i2) : 0;
                if (jo8Var.f != i2) {
                    jo8Var.f = i2;
                    jo8.h(jo8Var, iA);
                    jo8.b(jo8Var);
                    jo8Var.g = 0;
                    break;
                }
                break;
            default:
                lo8 lo8Var = (lo8) cq4Var;
                no8 no8Var = lo8Var.l;
                int iA2 = no8Var != null ? no8Var.a(i2) : 0;
                if (lo8Var.e != i2) {
                    lo8Var.e = i2;
                    RecommendBook recommendBookF = lo8Var.f(lo8Var.d);
                    if (recommendBookF != null) {
                        lo8Var.k(recommendBookF, "other");
                    }
                    lo8.m(lo8Var, iA2);
                    if (!ji1.w(lo8Var.a)) {
                        rea.g(R.string.network_exception_des);
                    }
                    lo8.e(lo8Var);
                    lo8Var.t = 0;
                    break;
                }
                break;
        }
    }

    private final void a(int i2) {
    }

    private final void b(int i2) {
    }

    private final void c(View view, int i2, boolean z) {
    }
}
