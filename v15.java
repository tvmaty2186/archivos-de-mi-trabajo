package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewWatchAdDialog b;

    public /* synthetic */ v15(InteractNewWatchAdDialog interactNewWatchAdDialog, int i2) {
        this.a = i2;
        this.b = interactNewWatchAdDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        InteractNewWatchAdDialog interactNewWatchAdDialog = this.b;
        switch (i2) {
            case 0:
                interactNewWatchAdDialog.H("click");
                FragmentActivity activity = interactNewWatchAdDialog.getActivity();
                if (activity != 0) {
                    InteractEntity interactEntity = interactNewWatchAdDialog.F().s;
                    List<Integer> adPriority = (interactEntity == null || (advUnlock = interactEntity.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    InteractEntity interactEntity2 = interactNewWatchAdDialog.F().s;
                    xc xcVar = (xc) interactNewWatchAdDialog.j.getValue();
                    String str = interactNewWatchAdDialog.F().w;
                    uc ucVar = (uc) activity;
                    InteractEntity interactEntity3 = interactNewWatchAdDialog.F().s;
                    if (interactEntity3 == null || (adReportInfoConvertToAdReportInfo = interactEntity3.convertToAdReportInfo()) == null) {
                        adReportInfoConvertToAdReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setBookType(2);
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(interactNewWatchAdDialog.F().w);
                    }
                    gc1.l(activity, adPriority, interactEntity2, str, xcVar, ucVar, adReportInfoConvertToAdReportInfo, null);
                }
                return Unit.a;
            case 1:
                return new xc(interactNewWatchAdDialog.getViewLifecycleOwner());
            default:
                ds5 viewLifecycleOwner = interactNewWatchAdDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new hc(viewLifecycleOwner);
        }
    }
}
