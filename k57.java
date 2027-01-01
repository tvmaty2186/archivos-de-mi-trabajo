package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k57 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewWatchAdDialog b;

    public /* synthetic */ k57(NewWatchAdDialog newWatchAdDialog, int i2) {
        this.a = i2;
        this.b = newWatchAdDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        NewWatchAdDialog newWatchAdDialog = this.b;
        switch (i2) {
            case 0:
                return new xc(newWatchAdDialog.getViewLifecycleOwner());
            case 1:
                ds5 viewLifecycleOwner = newWatchAdDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new hc(viewLifecycleOwner);
            default:
                newWatchAdDialog.H("click");
                FragmentActivity activity = newWatchAdDialog.getActivity();
                if (activity != 0) {
                    EpisodeEntity episodeEntity = newWatchAdDialog.F().F;
                    List<Integer> adPriority = (episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    EpisodeEntity episodeEntity2 = newWatchAdDialog.F().F;
                    xc xcVar = (xc) newWatchAdDialog.j.getValue();
                    String str = newWatchAdDialog.F().R0;
                    uc ucVar = (uc) activity;
                    ki kiVarE = newWatchAdDialog.F().W().e();
                    EpisodeEntity episodeEntity3 = newWatchAdDialog.F().F;
                    if (episodeEntity3 == null || (adReportInfoConvertToAdReportInfo = episodeEntity3.convertToAdReportInfo()) == null) {
                        adReportInfoConvertToAdReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(newWatchAdDialog.F().R0);
                        PlayletEntity playletEntity = newWatchAdDialog.F().E;
                        adReportInfoConvertToAdReportInfo.setConvertFree(playletEntity != null ? playletEntity.getConvert_free() : 0);
                    }
                    gc1.l(activity, adPriority, episodeEntity2, str, xcVar, ucVar, adReportInfoConvertToAdReportInfo, kiVarE);
                }
                return Unit.a;
        }
    }
}
