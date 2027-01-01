package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class so2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragmentV2 b;

    public /* synthetic */ so2(DiscoverCategoryFragmentV2 discoverCategoryFragmentV2, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragmentV2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                discoverCategoryFragmentV2.W(view.getMeasuredHeight());
                discoverCategoryFragmentV2.Y();
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                discoverCategoryFragmentV2.Y();
                break;
        }
    }
}
