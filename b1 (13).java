package com.vungle.ads.internal;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b1 implements Runnable {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ c1 c;

    public b1(c1 c1Var) {
        this.c = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0 z0VarA;
        z0 z0VarA2;
        this.c.g = false;
        for (Map.Entry entry : this.c.a.entrySet()) {
            View view = (View) entry.getKey();
            if (c1.a(this.c, view, ((a1) entry.getValue()).b())) {
                this.a.add(view);
            } else {
                this.b.add(view);
            }
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            View view2 = (View) obj;
            a1 a1Var = (a1) this.c.a.get(view2);
            if (a1Var != null && (z0VarA2 = a1Var.a()) != null) {
                z0VarA2.onImpression(view2);
            }
            c1 c1Var = this.c;
            view2.getClass();
            c1Var.a(view2);
        }
        this.a.clear();
        ArrayList arrayList2 = this.b;
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            View view3 = (View) obj2;
            a1 a1Var2 = (a1) this.c.a.get(view3);
            if (a1Var2 != null && (z0VarA = a1Var2.a()) != null) {
                z0VarA.onViewInvisible(view3);
            }
        }
        this.b.clear();
        if (this.c.a.isEmpty() || this.c.f2506h) {
            return;
        }
        c1.d(this.c);
    }
}
