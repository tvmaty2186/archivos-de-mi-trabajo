package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y37 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewMyListWatchListFragment b;

    public /* synthetic */ y37(NewMyListWatchListFragment newMyListWatchListFragment, int i2) {
        this.a = i2;
        this.b = newMyListWatchListFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewMyListWatchListFragment newMyListWatchListFragment = this.b;
        switch (i2) {
            case 0:
                Fragment fragmentRequireParentFragment = newMyListWatchListFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            case 1:
                newMyListWatchListFragment.v().q(true);
                return Unit.a;
            default:
                c.S(lt8.a, "main_scene", "create_watchlist_entry", null, null, null, 20009, 92);
                int i3 = UgcPlaylistPublishActivity.E;
                Context contextRequireContext = newMyListWatchListFragment.requireContext();
                contextRequireContext.getClass();
                k53.r(contextRequireContext, "library_main", 0, null);
                return Unit.a;
        }
    }
}
