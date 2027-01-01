package defpackage;

import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pb implements e92 {
    public final RecyclerView a;
    public final ds5 b;
    public final String c;
    public final Function0 d;
    public final Function0 e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z4 f3870i;
    public final ViewTreeObserver j;
    public final mb k;
    public final nb l;
    public final ob m;

    public pb(RecyclerViewAtViewPager2 recyclerViewAtViewPager2, ds5 ds5Var, String str, Function0 function0, Function0 function1) {
        recyclerViewAtViewPager2.getClass();
        ds5Var.getClass();
        this.a = recyclerViewAtViewPager2;
        this.b = ds5Var;
        this.c = str;
        this.d = function0;
        this.e = function1;
        this.g = true;
        this.f3870i = new z4(this, 2);
        ViewTreeObserver viewTreeObserver = recyclerViewAtViewPager2.getViewTreeObserver();
        this.j = viewTreeObserver;
        int i2 = 0;
        mb mbVar = new mb(this, i2);
        this.k = mbVar;
        nb nbVar = new nb(this, 0);
        this.l = nbVar;
        ob obVar = new ob(this, i2);
        this.m = obVar;
        viewTreeObserver.addOnPreDrawListener(mbVar);
        viewTreeObserver.addOnScrollChangedListener(nbVar);
        recyclerViewAtViewPager2.addOnScrollListener(obVar);
        ds5Var.getLifecycle().a(this);
    }

    public final void a(String str) {
        if (this.f || str == null || StringsKt.V(str)) {
            return;
        }
        lb lbVar = (lb) this.e.invoke();
        if (lbVar.b.contains(str) || !lbVar.a.add(str)) {
            return;
        }
        this.g = true;
    }

    public final void b() {
        if (this.f || !this.b.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        RecyclerView recyclerView = this.a;
        if (recyclerView.isShown() && recyclerView.getScrollState() == 0) {
            if (recyclerView.isComputingLayout() || recyclerView.isLayoutRequested() || recyclerView.hasPendingAdapterUpdates()) {
                this.g = true;
                return;
            }
            lb lbVar = (lb) this.e.invoke();
            LinkedHashSet linkedHashSet = lbVar.a;
            LinkedHashSet linkedHashSet2 = lbVar.b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (!linkedHashSet2.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            this.g = false;
            if (arrayList.isEmpty()) {
                return;
            }
            lt8.a.U0(1, "", this.c, 3, 100091, 1, ((Number) this.d.invoke()).intValue(), arrayList);
            linkedHashSet2.addAll(arrayList);
            lbVar.a.clear();
        }
    }

    public final void c() {
        RecyclerView recyclerView = this.a;
        z4 z4Var = this.f3870i;
        recyclerView.removeCallbacks(z4Var);
        if (this.f || !this.b.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        recyclerView.postDelayed(z4Var, 150L);
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        ds5Var.getClass();
        this.f = true;
        z4 z4Var = this.f3870i;
        RecyclerView recyclerView = this.a;
        recyclerView.removeCallbacks(z4Var);
        recyclerView.removeOnScrollListener(this.m);
        ViewTreeObserver viewTreeObserver = this.j;
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = recyclerView.getViewTreeObserver();
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.k);
            viewTreeObserver.removeOnScrollChangedListener(this.l);
        }
        ds5Var.getLifecycle().c(this);
    }

    @Override // defpackage.e92
    public final void onPause(ds5 ds5Var) {
        ds5Var.getClass();
        this.a.removeCallbacks(this.f3870i);
        this.f3869h = false;
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        this.g = true;
        this.a.invalidate();
    }
}
