package defpackage;

import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.config.WebLoadFailureInfo;
import com.newleaf.app.android.victor.config.WebLoadStatus;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.webReward.AccountData;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.WebToWebEventParams;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class bnb implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebFragment2 b;

    public /* synthetic */ bnb(WebFragment2 webFragment2, int i2) {
        this.a = i2;
        this.b = webFragment2;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        String tag;
        WebProtocol webProtocol;
        WebProtocol webProtocol2;
        int i2 = this.a;
        WebFragment2 webFragment2 = this.b;
        switch (i2) {
            case 0:
                WebToWebEventParams webToWebEventParams = (WebToWebEventParams) obj;
                Regex regex = WebFragment2.M;
                zy5 zy5Var = zy5.a;
                WebPageParams webPageParams = webFragment2.l;
                if (webPageParams == null || (tag = webPageParams.getTag()) == null) {
                    tag = "reelshort";
                }
                zy5Var.f(tag, "LiveEventBus receive 'event_web_to_web_event'");
                EarnRewardWebView earnRewardWebView = webFragment2.g;
                if (earnRewardWebView != null) {
                    String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "webToWebEvent", webToWebEventParams, 7, null));
                    json.getClass();
                    earnRewardWebView.a(json);
                }
                break;
            case 1:
                WebPageParams webPageParams2 = webFragment2.l;
                if (webPageParams2 != null && webPageParams2.getExitPlayNeedRefresh()) {
                    webFragment2.y(false);
                    break;
                }
                break;
            case 2:
                Regex regex2 = WebFragment2.M;
                try {
                    obj.getClass();
                    WebLoadStatus webLoadStatus = (WebLoadStatus) obj;
                    boolean zD = webFragment2.D(webLoadStatus);
                    cfa cfaVar = webFragment2.L;
                    if (zD) {
                        int statusType = webLoadStatus.getStatusType();
                        if (statusType != 1) {
                            if (statusType == 3) {
                                Function0 function0 = webFragment2.y;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                webFragment2.f2428h = true;
                                webFragment2.L();
                                webFragment2.A().removeCallbacks(cfaVar);
                                Object param = webLoadStatus.getParam();
                                WebLoadFailureInfo webLoadFailureInfo = param instanceof WebLoadFailureInfo ? (WebLoadFailureInfo) param : null;
                                if (webLoadFailureInfo != null) {
                                    webFragment2.K(webLoadFailureInfo);
                                }
                                webFragment2.z("app_load_failed", true);
                            }
                            break;
                        } else if (!webFragment2.f2428h) {
                            Object param2 = webLoadStatus.getParam();
                            param2.getClass();
                            if (((Integer) param2).intValue() >= 80) {
                                ((s24) webFragment2.k()).s.setVisibility(8);
                                ((s24) webFragment2.k()).r.f();
                                webFragment2.A().removeCallbacks(cfaVar);
                                break;
                            } else {
                                WebPageParams webPageParams3 = webFragment2.l;
                                if (webPageParams3 != null && webPageParams3.getShowWebProgress()) {
                                    ((s24) webFragment2.k()).s.setVisibility(0);
                                    ProgressBar progressBar = ((s24) webFragment2.k()).s;
                                    Object param3 = webLoadStatus.getParam();
                                    param3.getClass();
                                    progressBar.setProgress(((Integer) param3).intValue());
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 3:
                String str = (String) obj;
                Regex regex3 = WebFragment2.M;
                if (str != null) {
                    ((s24) webFragment2.k()).t.v.setText(str);
                }
                break;
            case 4:
                Integer num = (Integer) obj;
                Regex regex4 = WebFragment2.M;
                WebProtocol webProtocol3 = ((eob) webFragment2.l()).o;
                if (webProtocol3 != null) {
                    ((eob) webFragment2.l()).o = null;
                    String json2 = qc4.a.toJson(new NativeProtocol(webProtocol3.getId(), 0, null, webProtocol3.getName(), t76.c(new Pair("bonus", num)), 6, null));
                    json2.getClass();
                    EarnRewardWebView earnRewardWebView2 = webFragment2.g;
                    if (earnRewardWebView2 != null) {
                        earnRewardWebView2.a(json2);
                    }
                }
                break;
            case 5:
                oc7 oc7Var = (oc7) obj;
                Regex regex5 = WebFragment2.M;
                try {
                    FragmentActivity activity = webFragment2.getActivity();
                    if (activity != null && activity.hashCode() == oc7Var.a && (webProtocol = ((eob) webFragment2.l()).j) != null) {
                        String id = webProtocol.getId();
                        String name = webProtocol.getName();
                        Pair pair = new Pair("rewardCoins", String.valueOf(oc7Var.b));
                        l lVar = xxa.a;
                        String json3 = qc4.a.toJson(new NativeProtocol(id, 0, null, name, b.f(pair, new Pair("account", new AccountData(lVar.j(), lVar.g()))), 6, null));
                        json3.getClass();
                        EarnRewardWebView earnRewardWebView3 = webFragment2.g;
                        if (earnRewardWebView3 != null) {
                            earnRewardWebView3.a(json3);
                        }
                        break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                oc7 oc7Var2 = (oc7) obj;
                Regex regex6 = WebFragment2.M;
                try {
                    FragmentActivity activity2 = webFragment2.getActivity();
                    if (activity2 != null && activity2.hashCode() == oc7Var2.a && (webProtocol2 = ((eob) webFragment2.l()).k) != null) {
                        String id2 = webProtocol2.getId();
                        String name2 = webProtocol2.getName();
                        Pair pair2 = new Pair("rewardCoins", String.valueOf(oc7Var2.b));
                        l lVar2 = xxa.a;
                        String json4 = qc4.a.toJson(new NativeProtocol(id2, 0, null, name2, b.f(pair2, new Pair("account", new AccountData(lVar2.j(), lVar2.g()))), 6, null));
                        json4.getClass();
                        EarnRewardWebView earnRewardWebView4 = webFragment2.g;
                        if (earnRewardWebView4 != null) {
                            earnRewardWebView4.a(json4);
                        }
                        break;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
        }
    }
}
