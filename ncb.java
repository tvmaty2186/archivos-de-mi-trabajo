package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ncb extends qcb {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewPager2 b;

    public /* synthetic */ ncb(ViewPager2 viewPager2, int i2) {
        this.a = i2;
        this.b = viewPager2;
    }

    @Override // defpackage.qcb
    public void a(int i2) {
        switch (this.a) {
            case 0:
                if (i2 == 0) {
                    this.b.g();
                }
                break;
        }
    }

    @Override // defpackage.qcb
    public final void c(int i2) {
        int i3 = this.a;
        ViewPager2 viewPager2 = this.b;
        switch (i3) {
            case 0:
                if (viewPager2.d != i2) {
                    viewPager2.d = i2;
                    viewPager2.t.g0();
                }
                break;
            default:
                viewPager2.clearFocus();
                if (viewPager2.hasFocus()) {
                    viewPager2.j.requestFocus(2);
                }
                break;
        }
    }
}
