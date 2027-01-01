package defpackage;

import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.dialog.web.H5PopupDialog;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ld4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ H5PopupDialog b;

    public /* synthetic */ ld4(H5PopupDialog h5PopupDialog, int i2) {
        this.a = i2;
        this.b = h5PopupDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        H5PopupDialog h5PopupDialog = this.b;
        switch (i2) {
            case 0:
                h5PopupDialog.H();
                break;
            case 1:
                h5PopupDialog.j.removeCallbacksAndMessages(null);
                LinearLayout linearLayout = ((kk2) h5PopupDialog.o()).q;
                linearLayout.getClass();
                linearLayout.setVisibility(8);
                FragmentContainerView fragmentContainerView = ((kk2) h5PopupDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                WebFragment2 webFragment2 = h5PopupDialog.f1980h;
                if (webFragment2 != null) {
                    String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "popAction", qub.n(HandleInvocationsFromAdViewer.KEY_ACTION, "show"), 7, null));
                    json.getClass();
                    webFragment2.w(json);
                }
                break;
            case 2:
                h5PopupDialog.H();
                break;
            default:
                rv.C("H5PopupDialog", "stage=web_load_failed");
                h5PopupDialog.H();
                break;
        }
        return Unit.a;
    }
}
