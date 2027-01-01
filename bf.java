package defpackage;

import android.widget.FrameLayout;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.b;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.util.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class bf implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                int i3 = AdView.q;
                fVar.getClass();
                e.h(fVar);
                break;
            case 1:
                AdView adView = (AdView) obj;
                int i4 = AdView.q;
                adView.d.removeAllViews();
                adView.removeAllViews();
                break;
            case 2:
                ((i54) obj).j();
                break;
            case 3:
                ((a) ((v0c) obj)).j();
                break;
            default:
                b bVar = (b) obj;
                bVar.e.e();
                FrameLayout frameLayout = bVar.c;
                io.bidmachine.rendering.internal.a aVar = bVar.f;
                if (aVar != null) {
                    aVar.i();
                }
                bVar.d.clear();
                frameLayout.removeAllViews();
                e.h(frameLayout);
                break;
        }
    }
}
