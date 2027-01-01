package defpackage;

import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.iab.mraid.MraidViewState;
import io.bidmachine.iab.mraid.c;
import io.bidmachine.iab.mraid.h;
import io.bidmachine.rendering.internal.detector.engagedclick.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yo6 extends c {
    public final /* synthetic */ int b;
    public final /* synthetic */ MraidAdView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo6(MraidAdView mraidAdView, int i2) {
        super(mraidAdView);
        this.b = i2;
        this.c = mraidAdView;
    }

    @Override // io.bidmachine.iab.mraid.c
    public void a(yq4 yq4Var) {
        switch (this.b) {
            case 1:
                this.c.o.set(false);
                super.a(yq4Var);
                break;
            default:
                super.a(yq4Var);
                break;
        }
    }

    @Override // io.bidmachine.iab.mraid.c
    public final void c() {
        switch (this.b) {
            case 0:
                MraidAdView mraidAdView = this.c;
                mraidAdView.f.Q(mraidAdView);
                break;
        }
    }

    @Override // io.bidmachine.iab.mraid.c
    public final void d(String str) {
        int i2 = this.b;
        MraidAdView mraidAdView = this.c;
        str.getClass();
        switch (i2) {
            case 0:
                h hVar = mraidAdView.t;
                if (mraidAdView.mraidViewState == MraidViewState.LOADING && mraidAdView.j.compareAndSet(false, true)) {
                    hVar.c(mraidAdView.q);
                    MraidPlacementType mraidPlacementType = mraidAdView.a;
                    if (mraidPlacementType != null) {
                        hVar.g("mraid.setPlacementType('" + mraidPlacementType.b() + "');");
                    }
                    hVar.d(mraidAdView.x);
                    hVar.g(null);
                    mraidAdView.setViewState(MraidViewState.DEFAULT);
                    mraidAdView.f();
                    if (mraidAdView.k.compareAndSet(false, true)) {
                        hVar.g("mraid.fireReadyEvent();");
                    }
                    mraidAdView.f.L(mraidAdView, str, hVar.d, hVar.j);
                }
                break;
            default:
                h hVar2 = mraidAdView.secondaryMraidWebViewController;
                if (hVar2 != null) {
                    hVar2.c(mraidAdView.q);
                    MraidPlacementType mraidPlacementType2 = mraidAdView.a;
                    if (mraidPlacementType2 != null) {
                        hVar2.g("mraid.setPlacementType('" + mraidPlacementType2.b() + "');");
                    }
                    hVar2.d(mraidAdView.x);
                    hVar2.b(mraidAdView.mraidViewState);
                    hVar2.g(null);
                    hVar2.g("mraid.fireReadyEvent();");
                }
                mraidAdView.f.K(mraidAdView);
                break;
        }
    }

    @Override // io.bidmachine.iab.mraid.c
    public final void e() {
        int i2 = this.b;
        MraidAdView mraidAdView = this.c;
        switch (i2) {
            case 0:
                mraidAdView.f.B(mraidAdView, mraidAdView.t.j);
                break;
            default:
                h secondaryMraidWebViewController = mraidAdView.getSecondaryMraidWebViewController();
                if (secondaryMraidWebViewController != null) {
                    mraidAdView.f.B(mraidAdView, secondaryMraidWebViewController.j);
                    break;
                }
                break;
        }
    }

    @Override // io.bidmachine.iab.mraid.c
    public final void f() {
        b bVar;
        switch (this.b) {
            case 0:
                MraidAdView mraidAdView = this.c;
                if (mraidAdView.mraidViewState != MraidViewState.EXPANDED && (bVar = mraidAdView.y) != null) {
                    bVar.e();
                }
                break;
        }
    }

    private final void g() {
    }

    private final void h() {
    }
}
