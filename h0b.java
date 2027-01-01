package defpackage;

import android.view.View;
import io.bidmachine.iab.vast.activity.VastView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h0b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ i0b b;

    public /* synthetic */ h0b(i0b i0bVar, int i2) {
        this.a = i2;
        this.b = i0bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        i0b i0bVar = this.b;
        switch (i2) {
            case 0:
                VastView vastView = i0bVar.g;
                int i3 = VastView.i0;
                vastView.z();
                vastView.u();
                break;
            default:
                VastView vastView2 = i0bVar.g;
                int i4 = VastView.i0;
                vastView2.z();
                break;
        }
    }
}
