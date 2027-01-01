package defpackage;

import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kx9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ep4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kx9(String str, ep4 ep4Var) {
        this.a = 0;
        this.c = str;
        this.b = ep4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        String str = this.c;
        ep4 ep4Var = this.b;
        switch (i2) {
            case 0:
                WebPageParams webPageParams = (WebPageParams) obj;
                webPageParams.getClass();
                webPageParams.setPageUrl(str);
                webPageParams.setPageTitle(ep4Var.title());
                break;
            case 1:
                WebPageParams webPageParams2 = (WebPageParams) obj;
                webPageParams2.getClass();
                webPageParams2.setPageTitle(((AdvertPopBean) ep4Var).title());
                webPageParams2.setPageUrl(str);
                break;
            default:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                String voteId = ep4Var.getVoteId();
                if (voteId == null) {
                    voteId = "";
                }
                arguments.setVoteId(voteId);
                arguments.setAppEntry(str);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kx9(ep4 ep4Var, String str, int i2) {
        this.a = i2;
        this.b = ep4Var;
        this.c = str;
    }
}
