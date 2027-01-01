package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bn3 implements View.OnLayoutChangeListener {
    public final /* synthetic */ FilterRankingBookActivity a;
    public final /* synthetic */ int b;

    public bn3(FilterRankingBookActivity filterRankingBookActivity, int i2) {
        this.a = filterRankingBookActivity;
        this.b = i2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        FilterRankingBookActivity filterRankingBookActivity = this.a;
        if (filterRankingBookActivity.isDestroyed()) {
            return;
        }
        if (this.b == ((z7) filterRankingBookActivity.C()).E.getCurrentItem()) {
            ((z7) filterRankingBookActivity.C()).A.e();
        }
    }
}
