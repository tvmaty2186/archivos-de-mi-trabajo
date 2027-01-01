package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import com.newleaf.app.android.victor.view.HallBannerIndicatorView;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uq2 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final c b;
    public final ArrayList c;

    public uq2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_hall_banner_new_layout3);
        this.a = ds5Var;
        this.b = cVar;
        this.c = new ArrayList();
        cVar.b.observe(ds5Var, new f0(15, new kp2(this, 2)));
    }

    public static void a(Context context, String str, int i2, String str2, String str3, int i3, int i4, String str4, int i5, int i6, Integer num) {
        int i7 = FilterTagBookActivity.H;
        q57.g(context, "discover", str, i6, 1, i4, "", str2, str3, Integer.valueOf(i2 + 1), null, Integer.valueOf(i3), Integer.valueOf(i5), str4, num, null, 33792);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, nf4 nf4Var) {
        holder.getClass();
        nf4Var.getClass();
        super.onBindViewHolder(holder, nf4Var);
        b95 b95Var = (b95) holder.getDataBinding();
        HallBookShelf hallBookShelf = nf4Var.b;
        ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
        int size = banners != null ? banners.size() : 0;
        HallBannerIndicatorView hallBannerIndicatorView = b95Var.t;
        BannerRecyclerView bannerRecyclerView = b95Var.q;
        hallBannerIndicatorView.setPointCount(size);
        HallBannerIndicatorView hallBannerIndicatorView2 = b95Var.t;
        hallBannerIndicatorView2.getClass();
        hallBannerIndicatorView2.setVisibility(size <= 1 ? 8 : 0);
        bannerRecyclerView.setTag(R.id.list_auto_player_video, hallBookShelf);
        hc0 j72Var = z69.c ? new j72(6, nf4Var, this) : new b72(6, this, nf4Var);
        ArrayList<HallBannerInfo> banners2 = hallBookShelf.getBanners();
        if (banners2 == null) {
            banners2 = new ArrayList<>();
        }
        bannerRecyclerView.d(banners2, this.b.k, j72Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((b95) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        b95 b95Var = (b95) holderOnCreateViewHolder.getDataBinding();
        qr5 lifecycle = this.a.getLifecycle();
        BannerRecyclerView bannerRecyclerView = b95Var.q;
        LinearLayout linearLayout = b95Var.s;
        bannerRecyclerView.getClass();
        lifecycle.a(bannerRecyclerView);
        RoundFrameLayout roundFrameLayout = b95Var.r;
        roundFrameLayout.setRadius(z69.c ? 0.0f : 4.0f);
        int i2 = z69.i();
        if (z69.c) {
            linearLayout.setPadding(0, 0, 0, 0);
            u8b.a(roundFrameLayout, -1, Integer.valueOf((i2 * 255) / 768));
        } else {
            int iA = z69.a(16.0f);
            linearLayout.setPadding(iA, 0, iA, 0);
            u8b.a(roundFrameLayout, -1, Integer.valueOf(i2 - (iA * 2)));
        }
        BannerRecyclerView bannerRecyclerView2 = b95Var.q;
        nq2 nq2Var = new nq2(b95Var, this, 1);
        bannerRecyclerView2.getClass();
        bannerRecyclerView2.f2341i.add(nq2Var);
        return holderOnCreateViewHolder;
    }
}
