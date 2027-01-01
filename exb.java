package defpackage;

import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidViewState;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.h;
import io.bidmachine.rendering.internal.detector.engagedclick.b;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.engagedclick.EngagedClickAction;
import io.bidmachine.util.e;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class exb implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ syb b;

    public /* synthetic */ exb(syb sybVar, int i2) {
        this.a = i2;
        this.b = sybVar;
    }

    @Override // defpackage.h49
    public final void p() {
        HtmlMeasurer htmlMeasurer;
        MraidWebView mraidWebView;
        HtmlMeasurer htmlMeasurer2;
        int i2 = this.a;
        syb sybVar = this.b;
        switch (i2) {
            case 0:
                MraidAdView mraidAdView = sybVar.z;
                if (mraidAdView != null) {
                    if (mraidAdView.l.compareAndSet(false, true) && mraidAdView.j.get() && mraidAdView.k.compareAndSet(false, true)) {
                        mraidAdView.t.g("mraid.fireReadyEvent();");
                    }
                    mraidAdView.k(true);
                }
                break;
            case 1:
                MraidAdView mraidAdView2 = sybVar.z;
                if (mraidAdView2 != null) {
                    mraidAdView2.e();
                }
                sybVar.z = null;
                break;
            case 2:
                MraidAdView mraidAdView3 = sybVar.z;
                if (mraidAdView3 != null) {
                    mraidAdView3.k(false);
                }
                break;
            case 3:
                MraidAdView mraidAdView4 = sybVar.z;
                if (mraidAdView4 != null) {
                    mraidAdView4.j();
                }
                break;
            case 4:
                if (sybVar.z != null) {
                    sybVar.s();
                }
                break;
            case 5:
                MraidAdView mraidAdView5 = sybVar.z;
                if (mraidAdView5 != null && mraidAdView5.mraidViewState != MraidViewState.EXPANDED) {
                    h hVar = mraidAdView5.secondaryMraidWebViewController;
                    if (hVar != null && (mraidWebView = hVar.d) != null && mraidWebView.getParent() != mraidAdView5) {
                        try {
                            mraidAdView5.removeAllViews();
                            Unit unit = Unit.a;
                            break;
                        } catch (Throwable unused) {
                        }
                        e.c(2, mraidWebView, null, mraidAdView5);
                    }
                    mraidAdView5.o.set(false);
                    mraidAdView5.setViewState(MraidViewState.EXPANDED);
                    b bVar = mraidAdView5.y;
                    if (bVar != null) {
                        yt9 yt9Var = bVar.m;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        bVar.m = null;
                        bVar.d(EngagedClickAction.EXPAND);
                    }
                    h hVar2 = mraidAdView5.secondaryMraidWebViewController;
                    if (hVar2 != null && (htmlMeasurer = hVar2.c) != null) {
                        htmlMeasurer.onShown();
                        break;
                    }
                }
                break;
            case 6:
                MraidAdView mraidAdView6 = sybVar.z;
                if (mraidAdView6 != null && (htmlMeasurer2 = mraidAdView6.t.c) != null) {
                    htmlMeasurer2.onShown();
                    break;
                }
                break;
            default:
                MraidAdView mraidAdView7 = sybVar.z;
                if (mraidAdView7 != null) {
                    mraidAdView7.d();
                }
                break;
        }
    }
}
