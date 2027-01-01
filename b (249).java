package com.google.android.material.tabs;

import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public String a;
    public Drawable b;
    public CharSequence c;
    public CharSequence d;
    public int e;
    public View f;
    public TabLayout g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TabLayout.TabView f1069h;

    public final boolean a() {
        TabLayout tabLayout = this.g;
        if (tabLayout != null) {
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.e;
        }
        zg0.p("Tab not attached to a TabLayout");
        return false;
    }

    public final void b() {
        TabLayout tabLayout = this.g;
        if (tabLayout != null) {
            tabLayout.l(this, true);
        } else {
            zg0.p("Tab not attached to a TabLayout");
        }
    }

    public final void c() {
        TabLayout.TabView tabView = this.f1069h;
        if (tabView != null) {
            tabView.e();
            b bVar = tabView.a;
            tabView.setSelected(bVar != null && bVar.a());
        }
    }
}
