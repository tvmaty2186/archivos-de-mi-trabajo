package defpackage;

import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c18 implements ve7, ne7 {
    public final /* synthetic */ PlaylistCreatorStudioActivity a;

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
        int i2 = PlaylistCreatorStudioActivity.G;
        this.a.L(PlaylistCreatorStudioViewModel.RefreshType.PULL_DOWN_REFRESH);
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        int i2 = PlaylistCreatorStudioActivity.G;
        this.a.L(PlaylistCreatorStudioViewModel.RefreshType.LOAD_MORE);
    }
}
