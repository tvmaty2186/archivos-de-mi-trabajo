package defpackage;

import android.view.View;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ij7 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PagerTabStrip b;

    public /* synthetic */ ij7(PagerTabStrip pagerTabStrip, int i2) {
        this.a = i2;
        this.b = pagerTabStrip;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        PagerTabStrip pagerTabStrip = this.b;
        switch (i2) {
            case 0:
                ViewPager viewPager = pagerTabStrip.a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                break;
            default:
                ViewPager viewPager2 = pagerTabStrip.a;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
                break;
        }
    }
}
