package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gkb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VoteRewardWebDialog b;

    public /* synthetic */ gkb(VoteRewardWebDialog voteRewardWebDialog, int i2) {
        this.a = i2;
        this.b = voteRewardWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VoteRewardWebDialog voteRewardWebDialog = this.b;
        switch (i2) {
            case 0:
                voteRewardWebDialog.j.removeCallbacksAndMessages(null);
                voteRewardWebDialog.F();
                break;
            case 1:
                FragmentContainerView fragmentContainerView = ((gn2) voteRewardWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                voteRewardWebDialog.j.removeCallbacksAndMessages(null);
                ((gn2) voteRewardWebDialog.o()).q.setVisibility(8);
                WebFragment2 webFragment2 = voteRewardWebDialog.f1987i;
                if (webFragment2 != null) {
                    String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "popAction", qub.n(HandleInvocationsFromAdViewer.KEY_ACTION, "show"), 7, null));
                    json.getClass();
                    webFragment2.w(json);
                }
                break;
            default:
                voteRewardWebDialog.F();
                voteRewardWebDialog.j.removeCallbacksAndMessages(null);
                break;
        }
        return Unit.a;
    }
}
