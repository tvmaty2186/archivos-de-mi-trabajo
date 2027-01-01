package defpackage;

import android.content.Intent;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.a;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hqa implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcPlaylistEditFragment b;

    public /* synthetic */ hqa(UgcPlaylistEditFragment ugcPlaylistEditFragment, int i2) {
        this.a = i2;
        this.b = ugcPlaylistEditFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ;
        int i2 = this.a;
        int i3 = 4;
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.b;
        switch (i2) {
            case 0:
                ugcPlaylistEditFragment.K();
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    LoadFailView loadFailView = ((k24) ugcPlaylistEditFragment.k()).x;
                    loadFailView.getClass();
                    loadFailView.setVisibility(0);
                    ((k24) ugcPlaylistEditFragment.k()).x.k();
                } else if (num != null && num.intValue() == 11) {
                    LoadFailView loadFailView2 = ((k24) ugcPlaylistEditFragment.k()).x;
                    loadFailView2.getClass();
                    loadFailView2.setVisibility(0);
                    if (!ugcPlaylistEditFragment.w().k) {
                        ((k24) ugcPlaylistEditFragment.k()).x.setShowButtonToFail(false);
                        ((k24) ugcPlaylistEditFragment.k()).x.setFailErrorMsg(ji1.o(R.string.ugc_playlist_temporarily_unavailable));
                    }
                    ((k24) ugcPlaylistEditFragment.k()).x.i();
                } else if (num != null && num.intValue() == 4) {
                    rea.g(R.string.series_offline_des);
                    ((k24) ugcPlaylistEditFragment.k()).x.setEmptyErrorMsg(ji1.o(R.string.common_no_data));
                    ((k24) ugcPlaylistEditFragment.k()).x.h();
                } else if (num != null && num.intValue() == -1) {
                    ((k24) ugcPlaylistEditFragment.k()).x.f();
                    LoadFailView loadFailView3 = ((k24) ugcPlaylistEditFragment.k()).x;
                    loadFailView3.getClass();
                    loadFailView3.setVisibility(8);
                    a aVarW = ugcPlaylistEditFragment.w();
                    if (aVarW.g == 1 && aVarW.f2295i == 1) {
                        rea.l(R.string.ugc_under_review_cannot_edit);
                        if (ugcPlaylistEditFragment.isAdded() && (ugcPlaylistPublishActivityZ = ugcPlaylistEditFragment.z()) != null) {
                            ugcPlaylistPublishActivityZ.K();
                        }
                    } else {
                        ugcPlaylistEditFragment.D(true);
                        ugcPlaylistEditFragment.K();
                    }
                }
                break;
            case 2:
                Integer num2 = (Integer) obj;
                xw5 xw5Var = ugcPlaylistEditFragment.o;
                if (xw5Var != null && xw5Var.isShowing()) {
                    xw5Var.dismiss();
                }
                if (num2 != null && num2.intValue() == 1) {
                    rea.l(ugcPlaylistEditFragment.w().t ? R.string.ugc_watchlist_published : R.string.ugc_publish_success_toast);
                    UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ2 = ugcPlaylistEditFragment.z();
                    if (ugcPlaylistPublishActivityZ2 != null) {
                        Intent intent = new Intent(ugcPlaylistPublishActivityZ2, (Class<?>) PlaylistCreatorStudioActivity.class);
                        intent.putExtra("_pre_page_name", "wl_create_edit");
                        ugcPlaylistPublishActivityZ2.startActivity(intent);
                        ugcPlaylistPublishActivityZ2.finish();
                    }
                } else if (num2 != null && num2.intValue() == 2) {
                    String str = ugcPlaylistEditFragment.w().r;
                    if (str == null || StringsKt.V(str)) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        rea.j(str);
                    }
                }
                break;
            default:
                v17 v17Var = (v17) obj;
                v17Var.getClass();
                v17Var.a = ugcPlaylistEditFragment.getString(R.string.ugc_discard_title);
                v17Var.b = ugcPlaylistEditFragment.getString(R.string.ugc_discard_content);
                v17Var.c = ugcPlaylistEditFragment.getString(R.string.ugc_cancel);
                v17Var.d = ugcPlaylistEditFragment.getString(R.string.ugc_discard);
                v17Var.g = new dqa(ugcPlaylistEditFragment, 3);
                v17Var.f = new dqa(ugcPlaylistEditFragment, i3);
                break;
        }
        return Unit.a;
    }
}
