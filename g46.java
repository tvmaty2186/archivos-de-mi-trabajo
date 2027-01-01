package defpackage;

import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.skin.FestivalSkinBean;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g46 {
    public final WeakReference a;

    public g46(WeakReference weakReference) {
        this.a = weakReference;
    }

    public final void a(FestivalSkinBean festivalSkinBean) {
        MainFragment mainFragment = (MainFragment) this.a.get();
        if (mainFragment != null) {
            mainFragment.n = festivalSkinBean;
            ((k8) mainFragment.k()).d.post(new f46(mainFragment, 0));
        }
    }
}
