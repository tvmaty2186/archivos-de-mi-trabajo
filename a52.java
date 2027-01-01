package defpackage;

import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.config.WebPageConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a52 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ a52(s42 s42Var, int i2) {
        this.a = i2;
        this.b = s42Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        s42 s42Var = this.b;
        switch (i2) {
            case 0:
                WebPageConfig webPageConfig = (WebPageConfig) obj;
                webPageConfig.getClass();
                webPageConfig.setPageTitle("");
                webPageConfig.setPageUrl(s42Var.c());
                webPageConfig.setFromPage("deeplink");
                webPageConfig.setFromSrc("deeplink");
                break;
            case 1:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                String strM = s42Var.m();
                if (strM == null) {
                    strM = "";
                }
                arguments.setBookId(strM);
                String strQ = s42Var.q();
                arguments.setVoteId(strQ != null ? strQ : "");
                arguments.setNeedVotePage(1);
                arguments.setAppEntry("h5");
                break;
            case 2:
                Arguments arguments2 = (Arguments) obj;
                arguments2.getClass();
                String strQ2 = s42Var.q();
                arguments2.setVoteId(strQ2 != null ? strQ2 : "");
                arguments2.setAppEntry("h5");
                break;
            case 3:
                WebPageConfig webPageConfig2 = (WebPageConfig) obj;
                webPageConfig2.getClass();
                webPageConfig2.setPageTitle("");
                webPageConfig2.setPageUrl(s42Var.c());
                webPageConfig2.setFromPage("deeplink");
                webPageConfig2.setFromSrc("deeplink");
                break;
            case 4:
                Arguments arguments3 = (Arguments) obj;
                arguments3.getClass();
                String strM2 = s42Var.m();
                if (strM2 == null) {
                    strM2 = "";
                }
                arguments3.setBookId(strM2);
                String strQ3 = s42Var.q();
                arguments3.setVoteId(strQ3 != null ? strQ3 : "");
                arguments3.setNeedVotePage(1);
                arguments3.setAppEntry("h5");
                break;
            default:
                Arguments arguments4 = (Arguments) obj;
                arguments4.getClass();
                String strQ4 = s42Var.q();
                arguments4.setVoteId(strQ4 != null ? strQ4 : "");
                arguments4.setAppEntry("h5");
                break;
        }
        return Unit.a;
    }
}
