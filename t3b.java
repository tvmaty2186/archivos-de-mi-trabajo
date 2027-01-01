package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.moloco.sdk.internal.publisher.g;
import com.moloco.sdk.internal.publisher.h;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.P$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.webReward.BrowserParams;
import com.newleaf.app.android.victor.webReward.SecondaryPageParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t3b(BrowserParams browserParams, String str) {
        this.a = 6;
        this.c = browserParams;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String pageName;
        int i2 = this.a;
        String str = "";
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                String str2 = (String) obj3;
                d dVar = (d) obj2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                StringBuilder sbO = dv9.o("getVideoCardConfig error bookId=", str2, ", curBookId=", dVar.k(), " : ");
                sbO.append(errException);
                rv.C("VideoCardManager", sbO.toString());
                if (Intrinsics.b(dVar.e, str2)) {
                    dVar.e = null;
                }
                if (!dVar.t(str2)) {
                    dVar.f2167h = false;
                }
                return Unit.a;
            case 1:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                arguments.setVoteId((String) obj3);
                arguments.setFromPlayer(((mjb) obj2).j);
                return Unit.a;
            case 2:
                return Boolean.valueOf(WebFragment2.H((WebFragment2) obj3, (WebProtocol) obj2, (WebProtocol) obj));
            case 3:
                WebFragment2 webFragment2 = (WebFragment2) obj2;
                Intent intent = (Intent) obj;
                Regex regex = WebFragment2.M;
                intent.getClass();
                if (((SecondaryPageParams) obj3).getCheckBack() == 1) {
                    intent.addFlags(131072);
                } else {
                    WebPageParams webPageParams = webFragment2.l;
                    if (webPageParams != null && (pageName = webPageParams.getPageName()) != null) {
                        str = pageName;
                    }
                    if (str.equals("earn_rewards")) {
                        intent.addFlags(131072);
                    }
                }
                return Unit.a;
            case 4:
                WebPageParams webPageParams2 = (WebPageParams) obj;
                webPageParams2.setPageUrl((String) obj3);
                ((yk5) obj2).getClass();
                webPageParams2.setPageTitle("");
                return Unit.a;
            case 5:
                WebPageParams webPageParams3 = (WebPageParams) obj;
                webPageParams3.setPageUrl((String) obj3);
                webPageParams3.setPageTitle(((HallBannerInfo) obj2).title());
                return Unit.a;
            case 6:
                String str3 = (String) obj3;
                WebPageParams webPageParams4 = (WebPageParams) obj;
                webPageParams4.getClass();
                String title = ((BrowserParams) obj2).getTitle();
                webPageParams4.setPageTitle(title != null ? title : "");
                webPageParams4.setPageUrl(str3);
                return Unit.a;
            case 7:
                ((Boolean) obj).getClass();
                ((h) obj3).onRewardedVideoCompleted(MolocoAdKt.createAdInfo$default(((g) obj2).b, null, null, 6, null));
                return Unit.a;
            case 8:
                return P$b.a((p) obj3, (t) obj2, (e) obj);
            case 9:
                l lVar = (l) obj2;
                String str4 = (String) obj;
                str4.getClass();
                ((Function0) obj3).invoke();
                if (lVar != null) {
                    lVar.a(str4);
                }
                return Unit.a;
            case 10:
                c cVar = (c) obj;
                cVar.getClass();
                ((zr6) obj2).setValue(cVar);
                ((Function1) obj3).invoke(cVar);
                return Unit.a;
            case 11:
                c cVar2 = (c) obj3;
                Function1 function1 = (Function1) obj2;
                no5 no5Var = (no5) obj;
                no5Var.getClass();
                a$a$c$a a_a_c_a = cVar2.a;
                a_a_c_a.getClass();
                f fVar = new f(((int) vc7.b(lu0.l0(no5Var))) / Resources.getSystem().getDisplayMetrics().density, ((int) vc7.c(lu0.l0(no5Var))) / Resources.getSystem().getDisplayMetrics().density);
                androidx.compose.ui.node.f fVar2 = (androidx.compose.ui.node.f) no5Var;
                float f = ((int) (fVar2.c & 4294967295L)) / Resources.getSystem().getDisplayMetrics().density;
                float f2 = ((int) (fVar2.c >> 32)) / Resources.getSystem().getDisplayMetrics().density;
                c cVar3 = new c(a_a_c_a, fVar, new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(f2, f));
                if (f > 0.0f && f2 > 0.0f && !cVar3.equals(cVar2)) {
                    function1.invoke(cVar3);
                }
                return Unit.a;
            default:
                Context context = (Context) obj;
                context.getClass();
                return (View) ((Function2) obj3).invoke(context, (m) obj2);
        }
    }

    public /* synthetic */ t3b(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
