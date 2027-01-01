package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q61 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChristmasWebDialog b;

    public /* synthetic */ q61(ChristmasWebDialog christmasWebDialog, int i2) {
        this.a = i2;
        this.b = christmasWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strValueOf;
        int i2 = this.a;
        ChristmasWebDialog christmasWebDialog = this.b;
        switch (i2) {
            case 0:
                christmasWebDialog.n.removeCallbacksAndMessages(null);
                christmasWebDialog.H();
                break;
            case 1:
                FragmentContainerView fragmentContainerView = ((jj2) christmasWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                christmasWebDialog.n.removeCallbacksAndMessages(null);
                ((jj2) christmasWebDialog.o()).q.setVisibility(8);
                yt9 yt9Var = e.a;
                PopData popData = christmasWebDialog.f1977i;
                int id = popData != null ? popData.getId() : 0;
                PopData popData2 = christmasWebDialog.f1977i;
                e.n(id, popData2 != null ? popData2.getFrequency() : 0);
                WebFragment2 webFragment2 = christmasWebDialog.l;
                if (webFragment2 != null) {
                    String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "popAction", qub.n(HandleInvocationsFromAdViewer.KEY_ACTION, "show"), 7, null));
                    json.getClass();
                    webFragment2.w(json);
                }
                PopData popData3 = christmasWebDialog.f1977i;
                if (popData3 != null && popData3.getCondition() == PopScene.PAYWALL.getCondition()) {
                    Lazy lazy = s2b.a;
                    String strC = s2b.c();
                    if (strC.length() == 0) {
                        strValueOf = String.valueOf(System.currentTimeMillis());
                    } else {
                        strValueOf = strC + SubSlotAdStatusManager.SPLIT_S + System.currentTimeMillis();
                    }
                    s2b.k().j(xxa.a.A() + "#christmas_dialog_show_in_paywall_time", strValueOf);
                }
                break;
            default:
                christmasWebDialog.H();
                christmasWebDialog.n.removeCallbacksAndMessages(null);
                break;
        }
        return Unit.a;
    }
}
