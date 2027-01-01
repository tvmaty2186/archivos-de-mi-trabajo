package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mcb extends ip8 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mcb(Object obj, int i2) {
        this.b = i2;
        this.c = obj;
    }

    @Override // defpackage.ip8
    public final void onChanged() {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                viewPager2.e = true;
                viewPager2.l.l = true;
                break;
            default:
                ((ve9) obj).g0();
                break;
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeChanged(int i2, int i3) {
        onChanged();
    }

    @Override // defpackage.ip8
    public final void onItemRangeInserted(int i2, int i3) {
        onChanged();
    }

    @Override // defpackage.ip8
    public final void onItemRangeMoved(int i2, int i3, int i4) {
        onChanged();
    }

    @Override // defpackage.ip8
    public final void onItemRangeRemoved(int i2, int i3) {
        onChanged();
    }

    @Override // defpackage.ip8
    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        onChanged();
    }
}
