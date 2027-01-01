package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q14 extends q implements rv9 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qr5 f3929i;
    public final w j;
    public final w06 k;
    public final w06 l;
    public final w06 m;
    public e36 n;
    public final ec0 o;
    public boolean p;
    public boolean q;

    public q14(w wVar, qr5 qr5Var) {
        this.k = new w06();
        this.l = new w06();
        this.m = new w06();
        ec0 ec0Var = new ec0();
        ec0Var.a = new CopyOnWriteArrayList();
        this.o = ec0Var;
        this.p = false;
        this.q = false;
        this.j = wVar;
        this.f3929i = qr5Var;
        super.setHasStableIds(true);
    }

    public static void a(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            j2b.h("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean b(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public abstract Fragment c(int i2);

    public final void d() {
        w06 w06Var;
        w06 w06Var2;
        Fragment fragment;
        View view;
        if (!this.q || this.j.N()) {
            return;
        }
        yy yyVar = new yy(0);
        int i2 = 0;
        while (true) {
            w06Var = this.k;
            int iG = w06Var.g();
            w06Var2 = this.m;
            if (i2 >= iG) {
                break;
            }
            long jD = w06Var.d(i2);
            if (!b(jD)) {
                yyVar.add(Long.valueOf(jD));
                w06Var2.f(jD);
            }
            i2++;
        }
        if (!this.p) {
            this.q = false;
            for (int i3 = 0; i3 < w06Var.g(); i3++) {
                long jD2 = w06Var.d(i3);
                if (w06Var2.c(jD2) < 0 && ((fragment = (Fragment) w06Var.b(jD2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    yyVar.add(Long.valueOf(jD2));
                }
            }
        }
        xy xyVar = new xy(yyVar);
        while (xyVar.hasNext()) {
            g(((Long) xyVar.next()).longValue());
        }
    }

    public final Long e(int i2) {
        int i3 = 0;
        Long lValueOf = null;
        while (true) {
            w06 w06Var = this.m;
            if (i3 >= w06Var.g()) {
                return lValueOf;
            }
            if (((Integer) w06Var.h(i3)).intValue() == i2) {
                if (lValueOf != null) {
                    j2b.h("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(w06Var.d(i3));
            }
            i3++;
        }
    }

    public final void f(o24 o24Var) {
        Fragment fragment = (Fragment) this.k.b(o24Var.getItemId());
        if (fragment == null) {
            j2b.h("Design assumption violated.");
            return;
        }
        FrameLayout frameLayout = (FrameLayout) o24Var.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            j2b.h("Design assumption violated.");
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        w wVar = this.j;
        if (zIsAdded && view == null) {
            wVar.U(new o14(this, fragment, frameLayout), false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                a(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            a(view, frameLayout);
            return;
        }
        if (wVar.N()) {
            if (wVar.J) {
                return;
            }
            this.f3929i.a(new qw3(this, o24Var));
            return;
        }
        wVar.U(new o14(this, fragment, frameLayout), false);
        ec0 ec0Var = this.o;
        ec0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ec0Var.a.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        try {
            fragment.setMenuVisibility(false);
            a aVar = new a(wVar);
            aVar.c(0, fragment, "f" + o24Var.getItemId(), 1);
            aVar.l(fragment, Lifecycle$State.STARTED);
            aVar.g();
            this.n.k(false);
        } finally {
            ec0.a(arrayList);
        }
    }

    public final void g(long j) {
        ViewParent parent;
        w06 w06Var = this.k;
        Fragment fragment = (Fragment) w06Var.b(j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zB = b(j);
        w06 w06Var2 = this.l;
        if (!zB) {
            w06Var2.f(j);
        }
        if (!fragment.isAdded()) {
            w06Var.f(j);
            return;
        }
        w wVar = this.j;
        if (wVar.N()) {
            this.q = true;
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        ec0 ec0Var = this.o;
        if (zIsAdded && b(j)) {
            ec0Var.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ec0Var.a.iterator();
            if (it.hasNext()) {
                throw dv9.e(it);
            }
            Fragment.SavedState savedStateZ = wVar.Z(fragment);
            ec0.a(arrayList);
            w06Var2.e(j, savedStateZ);
        }
        ec0Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ec0Var.a.iterator();
        if (it2.hasNext()) {
            throw dv9.e(it2);
        }
        try {
            a aVar = new a(wVar);
            aVar.k(fragment);
            aVar.g();
            w06Var.f(j);
        } finally {
            ec0.a(arrayList2);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.n != null) {
            gx8.c();
            return;
        }
        e36 e36Var = new e36();
        e36Var.f = this;
        e36Var.a = -1L;
        this.n = e36Var;
        ViewPager2 viewPager2A = e36.a(recyclerView);
        e36Var.e = viewPager2A;
        int i2 = 3;
        bj0 bj0Var = new bj0(e36Var, i2);
        e36Var.b = bj0Var;
        viewPager2A.b(bj0Var);
        p14 p14Var = new p14(e36Var, 0);
        e36Var.c = p14Var;
        registerAdapterDataObserver(p14Var);
        wc wcVar = new wc(e36Var, i2);
        e36Var.d = wcVar;
        this.f3929i.a(wcVar);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        o24 o24Var = (o24) c0Var;
        long itemId = o24Var.getItemId();
        int id = ((FrameLayout) o24Var.itemView).getId();
        Long lE = e(id);
        w06 w06Var = this.m;
        if (lE != null && lE.longValue() != itemId) {
            g(lE.longValue());
            w06Var.f(lE.longValue());
        }
        w06Var.e(itemId, Integer.valueOf(id));
        long itemId2 = getItemId(i2);
        w06 w06Var2 = this.k;
        if (w06Var2.c(itemId2) < 0) {
            Fragment fragmentC = c(i2);
            fragmentC.setInitialSavedState((Fragment.SavedState) this.l.b(itemId2));
            w06Var2.e(itemId2, fragmentC);
        }
        FrameLayout frameLayout = (FrameLayout) o24Var.itemView;
        WeakHashMap weakHashMap = d7b.a;
        if (frameLayout.isAttachedToWindow()) {
            f(o24Var);
        }
        d();
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = o24.c;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = d7b.a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new o24(frameLayout);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        e36 e36Var = this.n;
        e36Var.getClass();
        e36.a(recyclerView).f((bj0) e36Var.b);
        q14 q14Var = (q14) e36Var.f;
        q14Var.unregisterAdapterDataObserver((p14) e36Var.c);
        q14Var.f3929i.c((wc) e36Var.d);
        e36Var.e = null;
        this.n = null;
    }

    @Override // androidx.recyclerview.widget.q
    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(c0 c0Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        f((o24) c0Var);
        d();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        Long lE = e(((FrameLayout) ((o24) c0Var).itemView).getId());
        if (lE != null) {
            g(lE.longValue());
            this.m.f(lE.longValue());
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public q14(Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public q14(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }
}
