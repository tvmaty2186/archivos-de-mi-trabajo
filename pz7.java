package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pz7 extends QuickMultiTypeViewHolder2 {
    public final String a;
    public final String b;
    public final String c;
    public final uz7 d;
    public final Lazy e;
    public final LinkedHashSet f;

    public pz7(PlayingDetailFragment playingDetailFragment, String str, uz7 uz7Var) {
        super(playingDetailFragment, 0, R.layout.item_playing_detail_banner);
        this.a = "story_detail";
        this.b = "story_detail";
        this.c = str;
        this.d = uz7Var;
        this.e = a.b(new r97(23));
        this.f = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BannerDetail bannerDetail) {
        Integer numValueOf = Integer.valueOf(R.drawable.bg_discover_hor_banner_place_img);
        holder.getClass();
        bannerDetail.getClass();
        super.onBindViewHolder(holder, bannerDetail);
        nc5 nc5Var = (nc5) holder.getDataBinding();
        RoundImageView roundImageView = nc5Var.q;
        RoundImageView roundImageView2 = nc5Var.q;
        roundImageView.setContentDescription(bannerDetail.getTitle());
        String new_pic = bannerDetail.getNew_pic();
        if (new_pic == null) {
            new_pic = "";
        }
        if (new_pic.length() == 0 && (new_pic = bannerDetail.getPic()) == null) {
            new_pic = "";
        }
        String str = new_pic;
        Set set = x94.a;
        roundImageView2.getClass();
        x94.g(str, roundImageView2, numValueOf, numValueOf, null, (Pair) this.e.getValue(), true, false, false, null, 7760);
        goa.n(new qv7(5, this, bannerDetail), roundImageView2);
        if (this.f.add(Integer.valueOf(bannerDetail.getId()))) {
            c cVar = lt8.a;
            String strD = ji1.D(bannerDetail);
            uz7 uz7Var = this.d;
            String str2 = uz7Var != null ? (String) uz7Var.invoke() : null;
            c.w(cVar, "show", this.c, "story_detail", strD, str2 == null ? "" : str2, null, 0, null, bannerDetail.getBook_type(), 0, 2, 0, null, null, null, null, null, null, getMLifecycleOwner(), 260832);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}
