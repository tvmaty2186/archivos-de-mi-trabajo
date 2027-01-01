package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.profile.store.StoreBanner;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lx9 implements jcb {
    public final /* synthetic */ StoreOldFragment a;

    public lx9(StoreOldFragment storeOldFragment) {
        this.a = storeOldFragment;
    }

    @Override // defpackage.jcb
    public final void onPageSelected(int i2) {
        String play_info;
        Object obj;
        BannerJumpParam jump_param;
        StartPlay start_play;
        List<BannerDetail> bannerList;
        StoreOldFragment storeOldFragment = this.a;
        ObservableArrayList observableArrayList = ((zx9) storeOldFragment.l()).g;
        int size = observableArrayList.size();
        int i3 = 0;
        do {
            play_info = null;
            if (i3 >= size) {
                obj = null;
                break;
            } else {
                obj = observableArrayList.get(i3);
                i3++;
            }
        } while (!(obj instanceof StoreBanner));
        StoreBanner storeBanner = obj instanceof StoreBanner ? (StoreBanner) obj : null;
        BannerDetail bannerDetail = (storeBanner == null || (bannerList = storeBanner.getBannerList()) == null || !(bannerList.isEmpty() ^ true)) ? null : storeBanner.getBannerList().get(i2);
        if (bannerDetail != null && !((zx9) storeOldFragment.l()).C.contains(Integer.valueOf(bannerDetail.getId()))) {
            c.w(lt8.a, "show", "main_scene", "store", ji1.D(bannerDetail), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, storeOldFragment.getViewLifecycleOwner(), 262128);
            ((zx9) storeOldFragment.l()).C.add(Integer.valueOf(bannerDetail.getId()));
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = gj.a;
        if (bannerDetail != null && (jump_param = bannerDetail.getJump_param()) != null && (start_play = jump_param.getStart_play()) != null) {
            play_info = start_play.getPlay_info();
        }
        gj.b(play_info, "StoreOldFragment");
    }

    @Override // defpackage.jcb
    public final void onPageScrollStateChanged(int i2) {
    }

    @Override // defpackage.jcb
    public final void onPageScrolled(int i2, float f, int i3) {
    }
}
