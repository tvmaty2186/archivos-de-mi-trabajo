package defpackage;

import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b18 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlaylistCreatorStudioActivity b;

    public /* synthetic */ b18(PlaylistCreatorStudioActivity playlistCreatorStudioActivity, int i2) {
        this.a = i2;
        this.b = playlistCreatorStudioActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.a;
        PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
        switch (i3) {
            case 0:
                hr7 hr7Var = (hr7) obj;
                int i4 = PlaylistCreatorStudioActivity.G;
                hr7Var.getClass();
                ((PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D()).k("show", hr7Var);
                break;
            case 1:
                UIStatus uIStatus = (UIStatus) obj;
                int i5 = PlaylistCreatorStudioActivity.G;
                i2 = uIStatus != null ? e18.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((m9) playlistCreatorStudioActivity.C()).q.k();
                } else if (i2 == 2) {
                    ((m9) playlistCreatorStudioActivity.C()).q.h();
                } else if (i2 == 3 || i2 == 4) {
                    if (((PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D()).g.isEmpty()) {
                        ((m9) playlistCreatorStudioActivity.C()).q.i();
                    } else {
                        ((m9) playlistCreatorStudioActivity.C()).q.f();
                    }
                    rea.g(R.string.network_exception_des);
                } else {
                    ((m9) playlistCreatorStudioActivity.C()).q.f();
                }
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                int i6 = PlaylistCreatorStudioActivity.G;
                bool.getClass();
                if (bool.booleanValue() && xxa.a.j0()) {
                    FrameLayout frameLayout = ((m9) playlistCreatorStudioActivity.C()).t.r;
                    frameLayout.getClass();
                    frameLayout.setVisibility(0);
                } else {
                    FrameLayout frameLayout2 = ((m9) playlistCreatorStudioActivity.C()).t.r;
                    frameLayout2.getClass();
                    frameLayout2.setVisibility(4);
                }
                break;
            case 3:
                Boolean bool2 = (Boolean) obj;
                int i7 = PlaylistCreatorStudioActivity.G;
                SmartRefreshLayout smartRefreshLayout = ((m9) playlistCreatorStudioActivity.C()).s;
                bool2.getClass();
                smartRefreshLayout.A(bool2.booleanValue());
                break;
            default:
                UIStatus uIStatus2 = (UIStatus) obj;
                int i8 = PlaylistCreatorStudioActivity.G;
                i2 = uIStatus2 != null ? e18.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                if (i2 == 5) {
                    ((m9) playlistCreatorStudioActivity.C()).s.s();
                } else if (i2 == 6) {
                    ((m9) playlistCreatorStudioActivity.C()).s.r(true);
                } else if (i2 == 7) {
                    ((m9) playlistCreatorStudioActivity.C()).s.s();
                    rea.g(R.string.network_exception_des);
                } else if (i2 == 8) {
                    ((m9) playlistCreatorStudioActivity.C()).s.r(true);
                    rea.g(R.string.network_exception_des);
                }
                break;
        }
        return Unit.a;
    }
}
