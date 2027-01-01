package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import com.newleaf.app.android.victor.view.HallBannerIndicatorView;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vq2 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final c b;
    public final ArrayList c;

    public vq2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_hall_banner_new_layout4);
        this.a = ds5Var;
        this.b = cVar;
        this.c = new ArrayList();
        cVar.b.observe(ds5Var, new f0(16, new kp2(this, 3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, of4 of4Var) {
        holder.getClass();
        of4Var.getClass();
        super.onBindViewHolder(holder, of4Var);
        c95 c95Var = (c95) holder.getDataBinding();
        HallBookShelf hallBookShelf = of4Var.b;
        ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
        int size = banners != null ? banners.size() : 0;
        HallBannerIndicatorView hallBannerIndicatorView = c95Var.t;
        BannerRecyclerView bannerRecyclerView = c95Var.q;
        hallBannerIndicatorView.setPointCount(size);
        HallBannerIndicatorView hallBannerIndicatorView2 = c95Var.t;
        hallBannerIndicatorView2.getClass();
        hallBannerIndicatorView2.setVisibility(size <= 1 ? 8 : 0);
        bannerRecyclerView.setTag(R.id.list_auto_player_video, hallBookShelf);
        ArrayList<HallBannerInfo> banners2 = hallBookShelf.getBanners();
        if (banners2 == null) {
            banners2 = new ArrayList<>();
        }
        bannerRecyclerView.d(banners2, this.b.k, new j72(7, of4Var, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((c95) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        c95 c95Var = (c95) holderOnCreateViewHolder.getDataBinding();
        qr5 lifecycle = this.a.getLifecycle();
        BannerRecyclerView bannerRecyclerView = c95Var.q;
        RoundFrameLayout roundFrameLayout = c95Var.r;
        LinearLayout linearLayout = c95Var.s;
        bannerRecyclerView.getClass();
        lifecycle.a(bannerRecyclerView);
        int i2 = z69.i();
        if (z69.c) {
            linearLayout.setPadding(0, 0, 0, 0);
            roundFrameLayout.setRadius(0.0f);
            u8b.a(roundFrameLayout, -1, Integer.valueOf((i2 * 255) / 768));
        } else {
            int iA = z69.a(16.0f);
            linearLayout.setPadding(iA, 0, iA, 0);
            roundFrameLayout.setRadius(4.0f);
            u8b.a(roundFrameLayout, -1, Integer.valueOf(((i2 - (iA * 2)) * 183) / 343));
        }
        BannerRecyclerView bannerRecyclerView2 = c95Var.q;
        nq2 nq2Var = new nq2(c95Var, this, 2);
        bannerRecyclerView2.getClass();
        bannerRecyclerView2.f2341i.add(nq2Var);
        return holderOnCreateViewHolder;
    }
}
