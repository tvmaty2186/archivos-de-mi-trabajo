package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bumptech.glide.a;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.i;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qt2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_plant_grass_series_v2_layout);
        cVar.getClass();
        this.a = cVar;
    }

    public static void a(AppCompatImageView appCompatImageView, SeriesCombineBookInfo seriesCombineBookInfo, int i2, int i3, Integer num) {
        ColorDrawable colorDrawable;
        appCompatImageView.setVisibility(seriesCombineBookInfo != null ? 0 : 8);
        u8b.r(goa.e(8.0f), appCompatImageView);
        if (num != null) {
            colorDrawable = new ColorDrawable(pq1.getColor(appCompatImageView.getContext(), num.intValue()));
        } else {
            colorDrawable = null;
        }
        appCompatImageView.setForeground(colorDrawable);
        if (seriesCombineBookInfo == null) {
            mv8 mv8VarE = a.e(appCompatImageView);
            mv8VarE.getClass();
            mv8VarE.l(new kv8(appCompatImageView));
            appCompatImageView.setImageDrawable(null);
            return;
        }
        String bookPic = seriesCombineBookInfo.getBookPic();
        if (bookPic == null) {
            bookPic = "";
        }
        float f = i2;
        f6c.A(appCompatImageView, bookPic, Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), new Pair(Integer.valueOf(goa.e(f)), Integer.valueOf(goa.e(i3))), false, Integer.valueOf(goa.e(f)), 5800);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, i iVar) {
        holder.getClass();
        iVar.getClass();
        super.onBindViewHolder(holder, iVar);
        goa.n(new gr1(14, this, holder), ((r85) holder.getDataBinding()).d);
        r85 r85Var = (r85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = r85Var.v;
        HallBookBean hallBookBean = iVar.b;
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        String title = playList != null ? playList.getTitle() : null;
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = r85Var.u;
        SeriesCombineInfo playList2 = hallBookBean.getPlayList();
        String strP = playList2 != null ? ji1.p(R.string.watched_x_y, String.valueOf(playList2.getReadCount()), String.valueOf(playList2.getTotalCount())) : null;
        if (strP == null) {
            strP = "";
        }
        appCompatTextView2.setText(strP);
        SeriesCombineInfo playList3 = hallBookBean.getPlayList();
        List<SeriesCombineBookInfo> list = playList3 != null ? playList3.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List listL0 = CollectionsKt.l0(list, 3);
        AppCompatImageView appCompatImageView = r85Var.q;
        appCompatImageView.getClass();
        a(appCompatImageView, (SeriesCombineBookInfo) CollectionsKt.R(0, listL0), 64, 86, null);
        AppCompatImageView appCompatImageView2 = r85Var.r;
        appCompatImageView2.getClass();
        a(appCompatImageView2, (SeriesCombineBookInfo) CollectionsKt.R(1, listL0), 53, 71, Integer.valueOf(R.color.color_black50));
        AppCompatImageView appCompatImageView3 = r85Var.s;
        appCompatImageView3.getClass();
        a(appCompatImageView3, (SeriesCombineBookInfo) CollectionsKt.R(2, listL0), 45, 60, Integer.valueOf(R.color.color_black70));
        c cVar = this.a;
        iVar.a(cVar.n, cVar.s(), getMLifecycleOwner());
        SeriesCombineInfo playList4 = hallBookBean.getPlayList();
        String id = playList4 != null ? playList4.getId() : null;
        String str = id == null ? "" : id;
        String str2 = iVar.c + SubSlotAdStatusManager.SPLIT_S + str;
        if (str.length() <= 0 || !cVar.p.add(str2)) {
            return;
        }
        int i2 = iVar.l;
        int i3 = cVar.n;
        int i4 = iVar.c;
        SeriesCombineInfo playList5 = hallBookBean.getPlayList();
        ql4.K("show", 3, i2, i3, i4, "discover", str, playList5 != null ? playList5.getAuditStatus() : -1, null, 528, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((r85) holderOnCreateViewHolder.getDataBinding()).d;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#05182B"), Color.parseColor("#234B84")});
        gradientDrawable.setCornerRadius(goa.e(12.0f));
        view.setBackground(gradientDrawable);
        View view2 = ((r85) holderOnCreateViewHolder.getDataBinding()).d;
        view2.getClass();
        u8b.r(goa.e(12.0f), view2);
        return holderOnCreateViewHolder;
    }
}
