package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import defpackage.hr7;
import defpackage.ol4;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class PlaylistCreatorStudioActivity$listAdapter$2$1$2 extends FunctionReferenceImpl implements Function1<hr7, Unit> {
    public PlaylistCreatorStudioActivity$listAdapter$2$1$2(Object obj) {
        super(1, obj, PlaylistCreatorStudioActivity.class, "openPlaylist", "openPlaylist(Lcom/newleaf/app/android/victor/hall/bean/PlantGrassSeriesCombineItemModel;)V", 0);
    }

    public final void invoke(hr7 hr7Var) {
        hr7Var.getClass();
        PlaylistCreatorStudioActivity playlistCreatorStudioActivity = (PlaylistCreatorStudioActivity) this.receiver;
        int i2 = PlaylistCreatorStudioActivity.G;
        playlistCreatorStudioActivity.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() == 0) {
            return;
        }
        ((PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D()).k("click", hr7Var);
        int jumpType = seriesCombineInfo.getJumpType();
        if (jumpType == 1) {
            int i3 = PlantGrassSeriesDetailActivity.G;
            ol4.B(playlistCreatorStudioActivity, "wl_creator_studio", 0, string);
        } else {
            if (jumpType == 2) {
                playlistCreatorStudioActivity.K(string);
                return;
            }
            rv.C("TAG", "openPlaylist jumpType error=jumpType=" + seriesCombineInfo.getJumpType());
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((hr7) obj);
        return Unit.a;
    }
}
