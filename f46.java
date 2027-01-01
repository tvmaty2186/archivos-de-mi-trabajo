package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.b;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.discover.fragment.DiscoverHomeFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.skin.FestivalSkinBean;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f46 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainFragment b;

    public /* synthetic */ f46(MainFragment mainFragment, int i2) {
        this.a = i2;
        this.b = mainFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DiscoverFirstChannelFragment discoverFirstChannelFragmentV;
        DiscoverFirstChannelFragment discoverFirstChannelFragmentV2;
        int i2 = this.a;
        MainFragment mainFragment = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = mainFragment.g;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        if (MainFragment.v(mainFragment) != null) {
                            FestivalSkinBean festivalSkinBean = mainFragment.n;
                            festivalSkinBean.getClass();
                            festivalSkinBean.getResources().getClass();
                            return;
                        }
                        return;
                    }
                    Object obj = arrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    h46 h46Var = (h46) obj;
                    b bVarH = ((k8) mainFragment.k()).x.h(i3);
                    View view = bVarH != null ? bVarH.f : null;
                    if (view != null) {
                        mainFragment.X(view, h46Var, mainFragment.n, view.isSelected());
                    }
                    i3 = i5;
                }
                break;
            case 1:
                DiscoverHomeFragment discoverHomeFragmentV = MainFragment.v(mainFragment);
                if (discoverHomeFragmentV == null || (discoverFirstChannelFragmentV = discoverHomeFragmentV.v()) == null) {
                    return;
                }
                discoverFirstChannelFragmentV.f2023i = true;
                if (ji1.u(1200)) {
                    return;
                }
                try {
                    Fragment fragmentY = discoverFirstChannelFragmentV.y();
                    if (fragmentY instanceof DiscoverSecondChannelFragment) {
                        Fragment fragmentC = ((DiscoverSecondChannelFragment) fragmentY).C();
                        if (fragmentC instanceof BaseDiscoverFragment) {
                            BaseDiscoverFragment baseDiscoverFragment = (BaseDiscoverFragment) fragmentC;
                            if (baseDiscoverFragment.isAdded()) {
                                baseDiscoverFragment.E();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                DiscoverHomeFragment discoverHomeFragmentV2 = MainFragment.v(mainFragment);
                if (discoverHomeFragmentV2 == null || (discoverFirstChannelFragmentV2 = discoverHomeFragmentV2.v()) == null) {
                    return;
                }
                discoverFirstChannelFragmentV2.I();
                return;
        }
    }
}
