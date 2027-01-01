package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.h;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.controller.a;
import io.bidmachine.rendering.internal.controller.c;
import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.view.WatermarkView;
import io.bidmachine.util.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class af implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ af(d3c d3cVar, AdView adView) {
        this.a = 1;
        this.c = d3cVar;
        this.b = adView;
    }

    @Override // defpackage.h49
    public final void p() {
        HtmlMeasurer htmlMeasurer;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AdView adView = (AdView) obj2;
                f fVar = (f) obj;
                int i3 = AdView.q;
                fVar.getClass();
                if (fVar.getParent() != adView) {
                    e.c(2, fVar, ci2.a(), adView);
                }
                e.j(fVar);
                fVar.bringToFront();
                d dVar = fVar.b;
                dVar.l(true);
                dVar.l(false);
                break;
            case 1:
                AdView adView2 = (AdView) obj2;
                int i4 = AdView.q;
                ((d) ((d3c) obj)).g(adView2, adView2.d);
                adView2.o = true;
                adView2.f3230h.a();
                adView2.k();
                break;
            case 2:
                c44 c44Var = (c44) obj2;
                ps0 ps0Var = (ps0) obj;
                pz pzVar = c44Var.c;
                if (pzVar != null) {
                    pzVar.A(c44Var, ps0Var);
                }
                break;
            case 3:
                c44 c44Var2 = (c44) obj2;
                h78 h78Var = (h78) obj;
                pz pzVar2 = c44Var2.c;
                if (pzVar2 != null) {
                    pzVar2.u(c44Var2, h78Var);
                }
                break;
            case 4:
                int i5 = WatermarkView.a;
                ((WatermarkView) obj2).setBackground((Drawable) obj);
                break;
            case 5:
                ViewGroup viewGroup = (ViewGroup) obj;
                MraidAdView mraidAdView = ((syb) obj2).z;
                if (mraidAdView != null) {
                    h hVar = mraidAdView.t;
                    HtmlMeasurer htmlMeasurer2 = hVar.c;
                    if (htmlMeasurer2 != null) {
                        htmlMeasurer2.onViewAddedToContainer(hVar.d, viewGroup);
                    }
                    h hVar2 = mraidAdView.secondaryMraidWebViewController;
                    if (hVar2 != null && (htmlMeasurer = hVar2.c) != null) {
                        htmlMeasurer.onViewAddedToContainer(hVar2.d, viewGroup);
                        break;
                    }
                }
                break;
            case 6:
                uyb uybVar = (uyb) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                vyb vybVar = uybVar.y;
                VideoMeasurer videoMeasurer = uybVar.x;
                if (videoMeasurer != null && vybVar != null) {
                    videoMeasurer.onViewAddedToContainer(vybVar.u(), viewGroup2);
                    break;
                }
                break;
            default:
                c cVar = (c) obj2;
                od odVar = (od) obj;
                if (cVar.l == null) {
                    f fVar2 = new f(cVar.d, odVar);
                    fVar2.setListener(new a(cVar));
                    mq5.b(fVar2.a, "load", false, new Object[0]);
                    fVar2.b.m();
                    cVar.l = fVar2;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ af(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
