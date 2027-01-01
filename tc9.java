package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tc9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SeriesBookFragment b;

    public /* synthetic */ tc9(SeriesBookFragment seriesBookFragment, int i2) {
        this.a = i2;
        this.b = seriesBookFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SeriesBookFragment seriesBookFragment = this.b;
        switch (i2) {
            case 0:
                int iComputeVerticalScrollRange = ((m14) seriesBookFragment.k()).r.computeVerticalScrollRange();
                Integer numValueOf = Integer.valueOf(iComputeVerticalScrollRange);
                if (iComputeVerticalScrollRange <= 0) {
                    numValueOf = null;
                }
                int paddingBottom = ((m14) seriesBookFragment.k()).r.getPaddingBottom() + ((m14) seriesBookFragment.k()).r.getPaddingTop() + (numValueOf != null ? numValueOf.intValue() : ((m14) seriesBookFragment.k()).r.getMeasuredHeight());
                Fragment parentFragment = seriesBookFragment.getParentFragment();
                SeriesBookDialog seriesBookDialog = parentFragment instanceof SeriesBookDialog ? (SeriesBookDialog) parentFragment : null;
                if (seriesBookDialog != null && seriesBookDialog.f != null && paddingBottom > 0) {
                    seriesBookDialog.n = paddingBottom;
                    ((mm2) seriesBookDialog.o()).d.post(new s20(seriesBookDialog, paddingBottom, 22));
                    break;
                }
                break;
            default:
                ((m14) seriesBookFragment.k()).s.r(true);
                break;
        }
    }
}
