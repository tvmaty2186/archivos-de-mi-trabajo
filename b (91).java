package androidx.drawerlayout.widget;

import android.view.View;
import defpackage.c6;
import defpackage.h8b;
import defpackage.hya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends hya {
    public final int j;
    public h8b k;
    public final c6 l = new c6(this, 19);
    public final /* synthetic */ DrawerLayout m;

    public b(DrawerLayout drawerLayout, int i2) {
        this.m = drawerLayout;
        this.j = i2;
    }

    @Override // defpackage.hya
    public final int K(View view) {
        if (DrawerLayout.l(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // defpackage.hya
    public final void Y(int i2, int i3) {
        int i4 = i2 & 1;
        DrawerLayout drawerLayout = this.m;
        View viewE = i4 == 1 ? drawerLayout.e(3) : drawerLayout.e(5);
        if (viewE == null || drawerLayout.g(viewE) != 0) {
            return;
        }
        this.k.c(i3, viewE);
    }

    @Override // defpackage.hya
    public final void Z() {
        this.m.postDelayed(this.l, 160L);
    }

    @Override // defpackage.hya
    public final void a0(int i2, View view) {
        ((DrawerLayout.LayoutParams) view.getLayoutParams()).c = false;
        int i3 = this.j == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.m;
        View viewE = drawerLayout.e(i3);
        if (viewE != null) {
            drawerLayout.c(viewE, true);
        }
    }

    @Override // defpackage.hya
    public final void b0(int i2) {
        this.m.r(i2, this.k.t);
    }

    @Override // defpackage.hya
    public final void c0(View view, int i2, int i3) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.m;
        float width2 = (drawerLayout.b(3, view) ? i2 + width : drawerLayout.getWidth() - i2) / width;
        drawerLayout.o(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // defpackage.hya
    public final void d0(View view, float f, float f2) {
        int i2;
        int[] iArr = DrawerLayout.C;
        float f3 = ((DrawerLayout.LayoutParams) view.getLayoutParams()).b;
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.m;
        if (drawerLayout.b(3, view)) {
            i2 = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i2 = width2;
        }
        this.k.s(i2, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // defpackage.hya
    public final int s(int i2, View view) {
        DrawerLayout drawerLayout = this.m;
        if (drawerLayout.b(3, view)) {
            return Math.max(-view.getWidth(), Math.min(i2, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i2, width));
    }

    @Override // defpackage.hya
    public final int t(int i2, View view) {
        return view.getTop();
    }

    @Override // defpackage.hya
    public final boolean u0(int i2, View view) {
        if (!DrawerLayout.l(view)) {
            return false;
        }
        int i3 = this.j;
        DrawerLayout drawerLayout = this.m;
        return drawerLayout.b(i3, view) && drawerLayout.g(view) == 0;
    }
}
