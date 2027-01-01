package defpackage;

import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.a;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dqa implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcPlaylistEditFragment b;

    public /* synthetic */ dqa(UgcPlaylistEditFragment ugcPlaylistEditFragment, int i2) {
        this.a = i2;
        this.b = ugcPlaylistEditFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ;
        int i2 = this.a;
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.b;
        switch (i2) {
            case 0:
                ugcPlaylistEditFragment.x();
                return Unit.a;
            case 1:
                ugcPlaylistEditFragment.y();
                return Unit.a;
            case 2:
                ugcPlaylistEditFragment.w().n();
                return Unit.a;
            case 3:
                ugcPlaylistEditFragment.E("confirm_click");
                UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ2 = ugcPlaylistEditFragment.z();
                if (ugcPlaylistPublishActivityZ2 != null) {
                    ugcPlaylistPublishActivityZ2.K();
                }
                return Unit.a;
            case 4:
                ugcPlaylistEditFragment.E("cancel_click");
                return Unit.a;
            case 5:
                ugcPlaylistEditFragment.E("add_series_click");
                if (!ugcPlaylistEditFragment.w().s) {
                    if (ugcPlaylistEditFragment.w().l.size() >= 12) {
                        rea.g(R.string.ugc_select_limit_toast);
                    } else {
                        a aVarW = ugcPlaylistEditFragment.w();
                        aVarW.A = new ArrayList(aVarW.l);
                        UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ3 = ugcPlaylistEditFragment.z();
                        if (ugcPlaylistPublishActivityZ3 != null) {
                            UgcSelectSeriesFragment ugcSelectSeriesFragment = new UgcSelectSeriesFragment();
                            w supportFragmentManager = ugcPlaylistPublishActivityZ3.getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                            aVar.d(R.id.fragment_container, ugcSelectSeriesFragment, null);
                            if (!aVar.f4534h) {
                                j2b.h("This FragmentTransaction is not allowed to be added to the back stack.");
                                return null;
                            }
                            aVar.g = true;
                            aVar.f4535i = null;
                            aVar.f(true);
                        }
                    }
                }
                return Unit.a;
            case 6:
                ugcPlaylistEditFragment.E("edit_series_click");
                if (ugcPlaylistEditFragment.w().l.isEmpty()) {
                    return Unit.a;
                }
                if (!ugcPlaylistEditFragment.w().s && (ugcPlaylistPublishActivityZ = ugcPlaylistEditFragment.z()) != null) {
                    w supportFragmentManager2 = ugcPlaylistPublishActivityZ.getSupportFragmentManager();
                    androidx.fragment.app.a aVarG = y02.g(supportFragmentManager2, supportFragmentManager2);
                    aVarG.b = R.anim.ugc_edit_slide_in_right;
                    aVarG.c = R.anim.anim_hold_300;
                    aVarG.d = R.anim.anim_hold_300;
                    aVarG.e = R.anim.slide_out_right;
                    aVarG.d(R.id.fragment_container, new UgcRemoveSeriesFragment(), null);
                    if (!aVarG.f4534h) {
                        j2b.h("This FragmentTransaction is not allowed to be added to the back stack.");
                        return null;
                    }
                    aVarG.g = true;
                    aVarG.f4535i = null;
                    aVarG.f(true);
                }
                return Unit.a;
            case 7:
                ugcPlaylistEditFragment.C();
                return Unit.a;
            case 8:
                ugcPlaylistEditFragment.y();
                ugcPlaylistEditFragment.C();
                return Unit.a;
            case 9:
                ugcPlaylistEditFragment.w().k(ugcPlaylistEditFragment.w().f2294h);
                return Unit.a;
            default:
                ugcPlaylistEditFragment.n = !ugcPlaylistEditFragment.n;
                ((k24) ugcPlaylistEditFragment.k()).u.setImageResource(ugcPlaylistEditFragment.n ? R.drawable.ic_report_reason_selected : R.drawable.ic_report_reason_unselected);
                ugcPlaylistEditFragment.K();
                return Unit.a;
        }
    }
}
