package defpackage;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.MediaAssetType;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.nativead.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wu6 extends vra {
    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        String str;
        String str2;
        String str3;
        fv6 fv6Var = (fv6) oraVar;
        dx6 dx6Var = (dx6) praVar;
        contextProvider.getClass();
        fv6Var.getClass();
        dx6Var.getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        String strP = ldVar.p("title");
        String strP2 = ldVar.p(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
        String strP3 = ldVar.p("cta");
        Float fC = ((fo4) ldVar.b).C(ldVar.k(CampaignEx.JSON_KEY_STAR, null));
        String strP4 = ldVar.p("iconUrl");
        String strP5 = ldVar.p("imageUrl");
        String strP6 = ldVar.p("videoUrl");
        String strP7 = ldVar.p("videoAdm");
        String strP8 = ldVar.p("clickUrl");
        h5c h5cVar = null;
        try {
            ldVar.k("adLabel", null);
        } catch (Exception unused) {
        }
        try {
            ldVar.k("privacySheet", null);
        } catch (Exception unused2) {
        }
        try {
            Object objK = ldVar.k("disclaimer", null);
            if (objK != null) {
                h5cVar = objK instanceof h5c ? (h5c) objK : null;
            }
        } catch (Exception unused3) {
        }
        AdProcessCallback adProcessCallback = (AdProcessCallback) fv6Var.b;
        if (strP == null || strP.length() == 0) {
            adProcessCallback.processLoadFail(eb0.d("title"));
            return;
        }
        if (strP3 == null || strP3.length() == 0) {
            adProcessCallback.processLoadFail(eb0.d("cta"));
            return;
        }
        hv6 hv6VarA = dx6Var.a();
        hv6VarA.getClass();
        if (hv6VarA.b && hv6VarA.a(MediaAssetType.Icon) && (strP4 == null || strP4.length() == 0)) {
            adProcessCallback.processLoadFail(eb0.d("iconUrl"));
            return;
        }
        if (hv6VarA.b && hv6VarA.a(MediaAssetType.Image) && (strP5 == null || strP5.length() == 0)) {
            adProcessCallback.processLoadFail(eb0.d("imageUrl"));
            return;
        }
        if (hv6VarA.b && hv6VarA.a(MediaAssetType.Video) && ((strP7 == null || strP7.length() == 0) && (strP6 == null || strP6.length() == 0))) {
            adProcessCallback.processLoadFail(eb0.d("videoAdm or videoUrl"));
            return;
        }
        VisibilitySource visibilitySource = VisibilitySource.BidMachine;
        visibilitySource.getClass();
        ((AdProcessCallback) fv6Var.b).setVisibilitySource(visibilitySource);
        mw6 mw6Var = new mw6();
        mw6Var.d = -1.0f;
        boolean z = true;
        mw6Var.k = true;
        mw6Var.a = strP;
        mw6Var.b = strP2;
        mw6Var.c = strP3;
        mw6Var.e = new ImageDataImpl(strP4);
        mw6Var.f = new ImageDataImpl(strP5);
        mw6Var.f3675h = strP6;
        mw6Var.f3676i = strP7;
        if ((strP7 == null || strP7.length() == 0) && (strP6 == null || strP6.length() == 0)) {
            z = false;
        }
        mw6Var.j = z;
        mw6Var.d = fC != null ? fC.floatValue() : -1.0f;
        mw6Var.g = strP8;
        mw6Var.k = false;
        mw6Var.l = h5cVar;
        b bVar = fv6Var.c;
        try {
            bVar.o = mw6Var;
            bVar.k = new ImageDataImpl(mw6Var.e);
            bVar.l = new ImageDataImpl(mw6Var.f);
            if (!((hv6) ((ex6) bVar.getAdRequest()).getAdRequestParameters()).b || ((str = mw6Var.a) != null && str.length() != 0 && (str2 = mw6Var.b) != null && str2.length() != 0 && (str3 = mw6Var.c) != null && str3.length() != 0)) {
                if (mw6Var.k) {
                    adProcessCallback.processLoadSuccess();
                    return;
                } else {
                    b.f(bVar, bVar.getApplicationContext(), mw6Var);
                    return;
                }
            }
            adProcessCallback.processLoadFail(eb0.b("Native ad does not contain all required assets"));
        } catch (Exception e) {
            az5.d.f(bVar.a, e);
            adProcessCallback.processLoadFail(eb0.e("Exception loading native ad assets", e));
        }
    }
}
