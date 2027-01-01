package defpackage;

import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class enb implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ WebProtocol b;
    public final /* synthetic */ WebFragment2 c;

    public /* synthetic */ enb(WebProtocol webProtocol, WebFragment2 webFragment2) {
        this.b = webProtocol;
        this.c = webFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        WebFragment2 webFragment2 = this.c;
        WebProtocol webProtocol = this.b;
        switch (i2) {
            case 0:
                Regex regex = WebFragment2.M;
                ((eob) webFragment2.l()).k = webProtocol;
                break;
            default:
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "transfer owned failed", webProtocol.getName(), new rc8("24")));
                json.getClass();
                EarnRewardWebView earnRewardWebView = webFragment2.g;
                if (earnRewardWebView != null) {
                    earnRewardWebView.a(json);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ enb(WebFragment2 webFragment2, WebProtocol webProtocol) {
        this.c = webFragment2;
        this.b = webProtocol;
    }
}
