package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import com.newleaf.app.android.victor.view.HallBannerIndicatorView;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qq2 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final c b;
    public final ArrayList c;
    public final Lazy d;
    public yt9 e;
    public final long f;

    public qq2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_hall_banner_new_layout2);
        this.a = ds5Var;
        this.b = cVar;
        this.c = new ArrayList();
        this.d = a.b(new kq2(this, 1));
        this.f = 2000L;
        cVar.b.observe(ds5Var, new f0(14, new kp2(this, 1)));
    }

    public static final void a(qq2 qq2Var, boolean z, String str, int i2, long j, String str2, Long l) {
        c cVar = qq2Var.b;
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        String str3 = z ? "play_start" : "play_end";
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        String str4 = str == null ? "" : str;
        String strValueOf = String.valueOf(j);
        Long lValueOf = l != null ? Long.valueOf(l.longValue() / 1000) : null;
        Integer numQ = cVar.q();
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar2, str3, "main_scene", "discover", "", str4, "", 0, jCurrentTimeMillis, 0, 0L, "", "", 0, i2, 0, "", 0, 0, null, null, null, null, null, null, false, null, 0L, null, null, null, null, null, null, 0, null, null, null, null, strValueOf, str2, null, null, 0, lValueOf, 0, numQ != null ? numQ.intValue() : 0, cVar.n, cVar.s(), 0, null, -65536, 405119);
    }

    public static final void b(qq2 qq2Var, HallBannerInfo hallBannerInfo, int i2, ExoTextureView exoTextureView) {
        qq2Var.getClass();
        Lazy lazy = qg4.a;
        qg4.a(hallBannerInfo.getPlay_url(), new com.newleaf.app.android.victor.hall.discover.c(qq2Var, hallBannerInfo, i2, exoTextureView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, mf4 mf4Var) {
        holder.getClass();
        mf4Var.getClass();
        super.onBindViewHolder(holder, mf4Var);
        a95 a95Var = (a95) holder.getDataBinding();
        HallBookShelf hallBookShelf = mf4Var.b;
        ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
        int size = banners != null ? banners.size() : 0;
        HallBannerIndicatorView hallBannerIndicatorView = a95Var.r;
        BannerRecyclerView bannerRecyclerView = a95Var.q;
        hallBannerIndicatorView.setPointCount(size);
        HallBannerIndicatorView hallBannerIndicatorView2 = a95Var.r;
        hallBannerIndicatorView2.getClass();
        hallBannerIndicatorView2.setVisibility(size <= 1 ? 8 : 0);
        bannerRecyclerView.setTag(R.id.list_auto_player_video, hallBookShelf);
        ArrayList<HallBannerInfo> banners2 = hallBookShelf.getBanners();
        if (banners2 == null) {
            banners2 = new ArrayList<>();
        }
        bannerRecyclerView.d(banners2, this.b.k, new b72(5, mf4Var, this));
        if (xxa.a.Z()) {
            return;
        }
        LinkedHashMap linkedHashMap = yf4.a;
        ds5 mLifecycleOwner = getMLifecycleOwner();
        int bs_id = hallBookShelf.getBs_id();
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        LinkedHashMap linkedHashMap2 = yf4.a;
        Object obj = linkedHashMap2.get(String.valueOf(bs_id));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(obj, bool)) {
            return;
        }
        linkedHashMap2.put(String.valueOf(bs_id), bool);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("_action", "show");
        linkedHashMap3.put("_scene_name", "main_scene");
        yz0.t(linkedHashMap3, "_page_name", "discover", bs_id, "shelf_id");
        linkedHashMap3.put("shelf_name", bookshelf_name);
        lt8.a.r1(mLifecycleOwner, linkedHashMap3, "home_banner_show");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((a95) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        a95 a95Var = (a95) holderOnCreateViewHolder.getDataBinding();
        qr5 lifecycle = this.a.getLifecycle();
        BannerRecyclerView bannerRecyclerView = a95Var.q;
        bannerRecyclerView.getClass();
        lifecycle.a(bannerRecyclerView);
        BannerRecyclerView bannerRecyclerView2 = a95Var.q;
        bannerRecyclerView2.getClass();
        int i2 = z69.i();
        if (z69.c) {
            u8b.a(bannerRecyclerView2, -1, Integer.valueOf((i2 * 460) / EventTypeExtended.EVENT_TYPE_EXTENDED_COMPLETE_VALUE));
        } else {
            u8b.a(bannerRecyclerView2, -1, Integer.valueOf((i2 * 460) / 375));
        }
        bannerRecyclerView2.f2341i.add(new nq2(a95Var, this, 0));
        this.b.j = new kq2(this, 0);
        return holderOnCreateViewHolder;
    }
}
