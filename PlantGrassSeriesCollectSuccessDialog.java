package com.newleaf.app.android.victor.dialog;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.PlantGrassSeriesCollectSuccessDialog;
import defpackage.fr7;
import defpackage.goa;
import defpackage.gr7;
import defpackage.ji1;
import defpackage.ks6;
import defpackage.ml2;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/PlantGrassSeriesCollectSuccessDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lml2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlantGrassSeriesCollectSuccessDialog extends BaseBottomDialog<ml2> {
    public PlantGrassSeriesCollectSuccessDialog() {
        this.e = false;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        ml2 ml2Var = (ml2) this.c;
        final int i2 = 0;
        if (ml2Var != null) {
            goa.n(new Function0(this) { // from class: er7
                public final /* synthetic */ PlantGrassSeriesCollectSuccessDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    PlantGrassSeriesCollectSuccessDialog plantGrassSeriesCollectSuccessDialog = this.b;
                    switch (i3) {
                        case 0:
                            plantGrassSeriesCollectSuccessDialog.dismissAllowingStateLoss();
                            break;
                        default:
                            plantGrassSeriesCollectSuccessDialog.dismissAllowingStateLoss();
                            break;
                    }
                    return Unit.a;
                }
            }, ml2Var.q);
            final int i3 = 1;
            goa.n(new Function0(this) { // from class: er7
                public final /* synthetic */ PlantGrassSeriesCollectSuccessDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    PlantGrassSeriesCollectSuccessDialog plantGrassSeriesCollectSuccessDialog = this.b;
                    switch (i4) {
                        case 0:
                            plantGrassSeriesCollectSuccessDialog.dismissAllowingStateLoss();
                            break;
                        default:
                            plantGrassSeriesCollectSuccessDialog.dismissAllowingStateLoss();
                            break;
                    }
                    return Unit.a;
                }
            }, ml2Var.t);
            ml2Var.r.setScaleX(ji1.x() ? -1.0f : 1.0f);
            View view = ml2Var.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new gr7(this, 0));
            } else {
                u();
            }
        }
        y(false);
        rv.Y(this, new ks6(this, 21));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_plant_grass_series_collect_success;
    }

    public final void y(boolean z) {
        try {
            m(z);
            ml2 ml2Var = (ml2) this.c;
            if (ml2Var == null) {
                return;
            }
            ml2Var.d.post(new fr7(0, ml2Var, this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
