package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.web.CheckInWebDialog;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y51 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CheckInWebDialog b;

    public /* synthetic */ y51(CheckInWebDialog checkInWebDialog, int i2) {
        this.a = i2;
        this.b = checkInWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        CheckInWebDialog checkInWebDialog = this.b;
        switch (i2) {
            case 0:
                FragmentContainerView fragmentContainerView = ((fj2) checkInWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                checkInWebDialog.n.removeCallbacksAndMessages(null);
                ((fj2) checkInWebDialog.o()).q.setVisibility(8);
                yt9 yt9Var = e.a;
                PopData popData = checkInWebDialog.f1975i;
                int id = popData != null ? popData.getId() : 0;
                PopData popData2 = checkInWebDialog.f1975i;
                e.n(id, popData2 != null ? popData2.getFrequency() : 0);
                WebFragment2 webFragment2 = checkInWebDialog.l;
                if (webFragment2 != null) {
                    String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "popAction", qub.n(HandleInvocationsFromAdViewer.KEY_ACTION, "show"), 7, null));
                    json.getClass();
                    webFragment2.w(json);
                }
                return Unit.a;
            case 1:
                checkInWebDialog.H();
                checkInWebDialog.n.removeCallbacksAndMessages(null);
                return Unit.a;
            case 2:
                PopData popData3 = checkInWebDialog.f1975i;
                return Integer.valueOf(popData3 != null ? popData3.getCondition() : -1);
            default:
                checkInWebDialog.n.removeCallbacksAndMessages(null);
                checkInWebDialog.H();
                return Unit.a;
        }
    }
}
