package defpackage;

import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.xbanner.XBanner;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ix9 implements y9, XBanner.OnItemClickListener {
    public final /* synthetic */ StoreOldFragment a;

    public /* synthetic */ ix9(StoreOldFragment storeOldFragment) {
        this.a = storeOldFragment;
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        StoreOldFragment storeOldFragment = this.a;
        ActivityResult activityResult = (ActivityResult) obj;
        activityResult.getClass();
        try {
            if (activityResult.getResultCode() == 65538) {
                ((zx9) storeOldFragment.l()).k(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.xbanner.XBanner.OnItemClickListener
    public void onItemClick(XBanner xBanner, Object obj, View view, int i2) {
        BannerJumpParam jump_param;
        BannerJumpParam jump_param2;
        BannerJumpParam jump_param3;
        BannerJumpParam jump_param4;
        obj.getClass();
        ep4 ep4Var = (ep4) obj;
        String strJ = ji1.j(1, 90001, 1);
        int jumpType = ep4Var.getJumpType();
        StoreOldFragment storeOldFragment = this.a;
        if (2 == jumpType && 2 == ep4Var.getAppPage()) {
            c cVar = lt8.a;
            String book_id = ep4Var.getBook_id();
            c.j(cVar, "store", book_id == null ? "" : book_id, null, null, 90001, 0, null, null, strJ, false, null, null, null, null, 0, 0, null, 130796);
            Context context = storeOldFragment.getContext();
            if (context != null) {
                w childFragmentManager = storeOldFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                qr5 lifecycle = storeOldFragment.getLifecycle();
                lifecycle.getClass();
                String book_id2 = ep4Var.getBook_id();
                b.a(context, childFragmentManager, lifecycle, "store", book_id2 == null ? "" : book_id2, 90001, strJ, null, null, null, 896);
            }
        } else {
            Object start_play = null;
            if (4 == ep4Var.getJumpType()) {
                boolean z = obj instanceof BannerDetail;
                BannerDetail bannerDetail = z ? (BannerDetail) obj : null;
                String activity_id = (bannerDetail == null || (jump_param4 = bannerDetail.getJump_param()) == null) ? null : jump_param4.getActivity_id();
                BannerDetail bannerDetail2 = z ? (BannerDetail) obj : null;
                String activity_url = (bannerDetail2 == null || (jump_param3 = bannerDetail2.getJump_param()) == null) ? null : jump_param3.getActivity_url();
                BannerDetail bannerDetail3 = z ? (BannerDetail) obj : null;
                if (bannerDetail3 != null && (jump_param2 = bannerDetail3.getJump_param()) != null) {
                    start_play = jump_param2.getVersion();
                }
                if (activity_url != null && activity_url.length() != 0) {
                    Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                    com.newleaf.app.android.victor.webReward.b.m(v57.p(), activity_id == null ? "" : activity_id, activity_url, start_play == null ? "" : start_play, "storeBanner", new t97(21, storeOldFragment, ep4Var), 16);
                }
            } else {
                BannerDetail bannerDetail4 = obj instanceof BannerDetail ? (BannerDetail) obj : null;
                if (bannerDetail4 != null && (jump_param = bannerDetail4.getJump_param()) != null) {
                    start_play = jump_param.getStart_play();
                }
                i.a(ep4Var, 90001, null, "iadBanner", 0, 0, 0, start_play, null, null, null, 0, 0, null, null, null, 130796);
            }
        }
        c.w(lt8.a, "click", "main_scene", "store", ji1.D(obj), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, null, 524272);
    }
}
