package defpackage;

import android.widget.FrameLayout;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class anb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebFragment2 b;

    public /* synthetic */ anb(WebFragment2 webFragment2, int i2) {
        this.a = i2;
        this.b = webFragment2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WebPageParams webPageParams;
        String sceneName;
        WebPageParams webPageParams2;
        String pageName;
        WebPageParams webPageParams3;
        String appEntry;
        int i2 = this.a;
        WebFragment2 webFragment2 = this.b;
        switch (i2) {
            case 0:
                Regex regex = WebFragment2.M;
                ((v69) obj).getClass();
                FrameLayout frameLayout = ((s24) webFragment2.k()).q;
                frameLayout.getClass();
                u8b.a(frameLayout, -1, -1);
                return Unit.a;
            case 1:
                String str = (String) obj;
                Regex regex2 = WebFragment2.M;
                str.getClass();
                int iHashCode = str.hashCode();
                if (iHashCode != -1126242307) {
                    if (iHashCode != -605221700) {
                        if (iHashCode == 1143655121 && str.equals("appEntry") && (webPageParams3 = webFragment2.l) != null && (appEntry = webPageParams3.getAppEntry()) != null) {
                            return appEntry;
                        }
                    } else if (str.equals("_page_name") && (webPageParams2 = webFragment2.l) != null && (pageName = webPageParams2.getPageName()) != null) {
                        return pageName;
                    }
                } else if (str.equals("_scene_name") && (webPageParams = webFragment2.l) != null && (sceneName = webPageParams.getSceneName()) != null) {
                    return sceneName;
                }
                return "";
            default:
                String str2 = (String) obj;
                Regex regex3 = WebFragment2.M;
                str2.getClass();
                EarnRewardWebView earnRewardWebView = webFragment2.g;
                if (earnRewardWebView != null) {
                    earnRewardWebView.a(str2);
                }
                return Unit.a;
        }
    }
}
