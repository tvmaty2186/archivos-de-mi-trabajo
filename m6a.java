package defpackage;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m6a implements jcb {
    public final WeakReference a;
    public int b;
    public int c;

    public m6a(TabLayout tabLayout) {
        this.a = new WeakReference(tabLayout);
    }

    @Override // defpackage.jcb
    public final void onPageScrollStateChanged(int i2) {
        this.b = this.c;
        this.c = i2;
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout != null) {
            tabLayout.U = this.c;
        }
    }

    @Override // defpackage.jcb
    public final void onPageScrolled(int i2, float f, int i3) {
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout != null) {
            int i4 = this.c;
            boolean z = true;
            if (i4 == 2 && this.b != 1) {
                z = false;
            }
            if (i4 == 2 && this.b == 0) {
                z = false;
            }
            tabLayout.n(i2, f, z, z, false);
        }
    }

    @Override // defpackage.jcb
    public final void onPageSelected(int i2) {
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i2 || i2 >= tabLayout.getTabCount()) {
            return;
        }
        int i3 = this.c;
        tabLayout.l(tabLayout.h(i2), i3 == 0 || (i3 == 2 && this.b == 0));
    }
}
