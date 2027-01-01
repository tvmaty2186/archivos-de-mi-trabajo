package defpackage;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i6a implements icb {
    public boolean a;
    public final /* synthetic */ TabLayout b;

    public i6a(TabLayout tabLayout) {
        this.b = tabLayout;
    }

    @Override // defpackage.icb
    public final void a(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        TabLayout tabLayout = this.b;
        if (tabLayout.O == viewPager) {
            tabLayout.m(pagerAdapter2, this.a);
        }
    }
}
