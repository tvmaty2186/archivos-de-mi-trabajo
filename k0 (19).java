package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij6;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends s {
    public final VungleAdSize q;
    public volatile VungleAdSize r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, VungleAdSize vungleAdSize) {
        super(context);
        context.getClass();
        vungleAdSize.getClass();
        this.q = vungleAdSize;
    }

    @Override // com.vungle.ads.internal.s
    public final void a(com.vungle.ads.internal.model.i0 i0Var) throws Throwable {
        i0Var.getClass();
        super.a(i0Var);
        com.vungle.ads.internal.util.s sVarE = e();
        Long lA = sVarE != null ? sVarE.a() : null;
        if ((lA != null && lA.longValue() == 3) || (lA != null && lA.longValue() == 4)) {
            l();
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("req=");
        sbA.append(this.q.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String());
        sbA.append('x');
        sbA.append(this.q.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String());
        sbA.append(" resp=");
        sbA.append(i0Var.d());
        sbA.append('x');
        sbA.append(i0Var.a());
        sbA.append(" adaptW=");
        sbA.append(this.q.getIsAdaptiveWidth());
        sbA.append(" adaptH=");
        sbA.append(this.q.getIsAdaptiveHeight());
        String string = sbA.toString();
        if (this.q.getIsAdaptiveWidth() || this.q.getIsAdaptiveHeight()) {
            Pair pairA = com.vungle.ads.internal.util.a0.a(d());
            int iIntValue = ((Number) pairA.component1()).intValue();
            int iIntValue2 = ((Number) pairA.component2()).intValue();
            string = string + " device=" + iIntValue + 'x' + iIntValue2;
            int iD = this.q.getIsAdaptiveWidth() ? i0Var.d() : this.q.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String();
            int iA = this.q.getIsAdaptiveHeight() ? i0Var.a() : this.q.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String();
            int iMin = Math.min(iIntValue, iD);
            int iMin2 = Math.min(iIntValue2, iA);
            if (this.q.getIsAdaptiveHeight() && this.q.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String() > 0) {
                iMin2 = Math.min(this.q.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String(), iMin2);
            }
            this.r = new VungleAdSize(iMin, iMin2);
        }
        VungleAdSize vungleAdSizeM = m();
        StringBuilder sbS = ij6.s(string, " final=");
        sbS.append(vungleAdSizeM.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String());
        sbS.append('x');
        sbS.append(vungleAdSizeM.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String());
        AnalyticsClient.INSTANCE.a(new k2(Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED), e(), sbS.toString());
    }

    @Override // com.vungle.ads.internal.s
    public final VungleAdSize b() {
        return this.q;
    }

    public final VungleAdSize m() {
        VungleAdSize vungleAdSize = this.r;
        return vungleAdSize == null ? this.q : vungleAdSize;
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(j3 j3Var) {
        j3Var.getClass();
        return j3Var.e() || j3Var.h() || j3Var.f();
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(VungleAdSize vungleAdSize) {
        if (vungleAdSize != null) {
            return vungleAdSize.isValidSize$vungle_ads_release();
        }
        return false;
    }

    public final j0 a(com.vungle.ads.internal.presenter.b bVar) {
        bVar.getClass();
        return new j0(bVar, this);
    }
}
