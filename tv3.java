package defpackage;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.a;
import com.newleaf.app.android.victor.search.SearchActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tv3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouChannelFragment b;

    public /* synthetic */ tv3(ForYouChannelFragment forYouChannelFragment, int i2) {
        this.a = i2;
        this.b = forYouChannelFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ForYouChannelFragment forYouChannelFragment = this.b;
        switch (i2) {
            case 0:
                ((a) forYouChannelFragment.l()).k(false);
                break;
            case 1:
                FragmentActivity activity = forYouChannelFragment.getActivity();
                if (activity != null) {
                    int i3 = SearchActivity.J;
                    Intent intent = new Intent(activity, (Class<?>) SearchActivity.class);
                    intent.putExtra("page_from", "for_you");
                    intent.putExtra("default_key", "");
                    activity.startActivity(intent);
                }
                break;
            case 2:
                Fragment fragmentV = forYouChannelFragment.v();
                if (fragmentV != null) {
                    if (fragmentV instanceof ForYouNewFragment) {
                        ForYouNewFragment forYouNewFragment = (ForYouNewFragment) fragmentV;
                        com.newleaf.app.android.victor.hall.foryou.manage.a aVar = forYouNewFragment.k;
                        if (aVar != null) {
                            aVar.w();
                        }
                        forYouNewFragment.A();
                    } else {
                        boolean z = fragmentV instanceof ForYouNewBookFragment;
                    }
                }
                break;
            default:
                forYouChannelFragment.w();
                break;
        }
        return Unit.a;
    }
}
