package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rc9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SeriesBookDialog b;

    public /* synthetic */ rc9(SeriesBookDialog seriesBookDialog, int i2) {
        this.a = i2;
        this.b = seriesBookDialog;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        SeriesBookDialog seriesBookDialog = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                seriesBookDialog.x();
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                int iY = SeriesBookDialog.y(seriesBookDialog);
                Integer numValueOf = Integer.valueOf(iY);
                if (iY <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    seriesBookDialog.x();
                } else {
                    seriesBookDialog.z(numValueOf.intValue());
                }
                break;
        }
    }
}
