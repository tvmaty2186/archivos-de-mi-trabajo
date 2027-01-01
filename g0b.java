package defpackage;

import android.view.View;
import io.bidmachine.iab.vast.activity.VastView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g0b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ VastView b;

    public /* synthetic */ g0b(VastView vastView, int i2) {
        this.a = i2;
        this.b = vastView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        VastView vastView = this.b;
        switch (i2) {
            case 0:
                int i3 = VastView.i0;
                vastView.z();
                break;
            case 1:
                VastView.a(vastView);
                break;
            default:
                int i4 = VastView.i0;
                vastView.z();
                break;
        }
    }
}
