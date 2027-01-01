package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class an3 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FilterRankingBookActivity b;

    public /* synthetic */ an3(FilterRankingBookActivity filterRankingBookActivity, int i2) {
        this.a = i2;
        this.b = filterRankingBookActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        FilterRankingBookActivity filterRankingBookActivity = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                int i11 = FilterRankingBookActivity.G;
                filterRankingBookActivity.M();
                filterRankingBookActivity.N();
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                int i12 = FilterRankingBookActivity.G;
                filterRankingBookActivity.K(true);
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                int i13 = FilterRankingBookActivity.G;
                filterRankingBookActivity.N();
                break;
        }
    }
}
