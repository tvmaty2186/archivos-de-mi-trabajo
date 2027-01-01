package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.facebook.react.ReactActivity;
import com.newleaf.app.android.victor.dialog.web.H5PopupDialog;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sd0 extends vd7 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd0(Object obj, int i2) {
        super(true);
        this.d = i2;
        this.e = obj;
    }

    @Override // defpackage.vd7
    public final void b() {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                ((td0) obj).k();
                return;
            case 1:
                EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) obj;
                if (episodePlayerActivity.a0 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                f(false);
                episodePlayerActivity.getOnBackPressedDispatcher().d();
                f(true);
                return;
            case 2:
                ExitPlayRetainDialog exitPlayRetainDialog = (ExitPlayRetainDialog) obj;
                exitPlayRetainDialog.dismissAllowingStateLoss();
                FragmentActivity activity = exitPlayRetainDialog.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 3:
                ExitRecommendDialog exitRecommendDialog = (ExitRecommendDialog) obj;
                Function0 function0 = exitRecommendDialog.f811i;
                if (function0 != null) {
                    function0.invoke();
                    return;
                } else {
                    exitRecommendDialog.dismissAllowingStateLoss();
                    return;
                }
            case 4:
                ExitRecommendV3Dialog exitRecommendV3Dialog = (ExitRecommendV3Dialog) obj;
                Function0 function1 = exitRecommendV3Dialog.j;
                if (function1 != null) {
                    function1.invoke();
                    return;
                }
                exitRecommendV3Dialog.dismissAllowingStateLoss();
                FragmentActivity activity2 = exitRecommendV3Dialog.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                    return;
                }
                return;
            case 5:
                ExitRetainRewardDialog exitRetainRewardDialog = (ExitRetainRewardDialog) obj;
                exitRetainRewardDialog.dismissAllowingStateLoss();
                FragmentActivity activity3 = exitRetainRewardDialog.getActivity();
                if (activity3 != null) {
                    activity3.finish();
                    return;
                }
                return;
            case 6:
                H5PopupDialog h5PopupDialog = (H5PopupDialog) obj;
                WebFragment2 webFragment2 = h5PopupDialog.f1980h;
                if (webFragment2 != null) {
                    webFragment2.x();
                    return;
                } else {
                    h5PopupDialog.H();
                    return;
                }
            case 7:
                ((Function1) obj).invoke(this);
                return;
            case 8:
                ((qv7) obj).invoke();
                return;
            case 9:
                int i3 = RstvAuthActivity.I;
                ((RstvAuthViewModel) ((RstvAuthActivity) obj).D()).l();
                return;
            case 10:
                ((UgcPlaylistEditFragment) obj).x();
                return;
            case 11:
                ((UgcPlaylistPublishActivity) obj).K();
                return;
            case 12:
                ((UgcSelectSeriesFragment) obj).v();
                return;
            case 13:
                Regex regex = WebFragment2.M;
                ((WebFragment2) obj).x();
                return;
            default:
                f(false);
                ((ReactActivity) obj).onBackPressed();
                f(true);
                return;
        }
    }
}
