package defpackage;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment$observe$lambda$3$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment$observe$lambda$4$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ls2 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSeriesCombineFragment b;

    public /* synthetic */ ls2(DiscoverSeriesCombineFragment discoverSeriesCombineFragment, int i2) {
        this.a = i2;
        this.b = discoverSeriesCombineFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        DiscoverSeriesCombineFragment discoverSeriesCombineFragment = this.b;
        switch (i2) {
            case 0:
                if (((qs7) obj).e && !((g) discoverSeriesCombineFragment.l()).f2035i.isEmpty()) {
                    ((g) discoverSeriesCombineFragment.l()).C = true;
                    break;
                }
                break;
            case 1:
                ed9 ed9Var = (ed9) obj;
                boolean zIsAdded = discoverSeriesCombineFragment.isAdded();
                LinkedHashMap linkedHashMap = discoverSeriesCombineFragment.o;
                if (zIsAdded && discoverSeriesCombineFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    if (ed9Var.a) {
                        linkedHashMap.clear();
                        discoverSeriesCombineFragment.J(RefreshScene.OTHER);
                    } else {
                        for (PlayListCollectItem playListCollectItem : ed9Var.b) {
                            String playListId = playListCollectItem.getPlayListId();
                            if (playListId == null) {
                                playListId = "";
                            }
                            String string = StringsKt.x0(playListId).toString();
                            if (string.length() > 0) {
                                linkedHashMap.put(string, playListCollectItem);
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                if (((g) discoverSeriesCombineFragment.l()).x((String) obj)) {
                    ki1.C(b.a(discoverSeriesCombineFragment), null, null, new DiscoverSeriesCombineFragment$observe$lambda$3$$inlined$withOnResumed$1(discoverSeriesCombineFragment, null, discoverSeriesCombineFragment), 3);
                }
                break;
            default:
                if (((g) discoverSeriesCombineFragment.l()).x((String) obj)) {
                    ki1.C(b.a(discoverSeriesCombineFragment), null, null, new DiscoverSeriesCombineFragment$observe$lambda$4$$inlined$withOnResumed$1(discoverSeriesCombineFragment, null, discoverSeriesCombineFragment), 3);
                }
                break;
        }
    }
}
