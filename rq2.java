package defpackage;

import android.content.Context;
import android.widget.TextView;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.BannerTagInfo;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rq2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4067i;

    public /* synthetic */ rq2(DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment, int i2, int i3, int i4, HallBookBean hallBookBean, int i5, String str, QuickMultiTypeViewHolder2.Holder holder) {
        this.a = 2;
        this.b = discoverFilterRankingBookFragment;
        this.e = i2;
        this.f = i3;
        this.f4066h = i4;
        this.c = hallBookBean;
        this.f4067i = i5;
        this.g = str;
        this.d = holder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String tagId;
        List<BannerTagInfo> themeList;
        String book_id;
        String tagId2;
        List<BannerTagInfo> themeList2;
        String book_id2;
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                HallBannerInfo hallBannerInfo = (HallBannerInfo) obj3;
                TextView textView = ((f65) obj2).w;
                nf4 nf4Var = (nf4) obj;
                BannerJumpParam jump_param = hallBannerInfo.getJump_param();
                String str = (jump_param == null || (book_id = jump_param.getBook_id()) == null) ? "" : book_id;
                BannerJumpParam jump_param2 = hallBannerInfo.getJump_param();
                BannerTagInfo bannerTagInfo = (jump_param2 == null || (themeList = jump_param2.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.firstOrNull(themeList);
                Context context = textView.getContext();
                context.getClass();
                String string = textView.getText().toString();
                String str2 = (bannerTagInfo == null || (tagId = bannerTagInfo.getTagId()) == null) ? "" : tagId;
                int i3 = nf4Var.d;
                BannerJumpParam jump_param3 = hallBannerInfo.getJump_param();
                uq2.a(context, string, this.e, str, str2, i3, this.f, this.g, this.f4066h, this.f4067i, jump_param3 != null ? Integer.valueOf(jump_param3.getBook_type()) : null);
                break;
            case 1:
                HallBannerInfo hallBannerInfo2 = (HallBannerInfo) obj3;
                TextView textView2 = ((f65) obj2).x;
                nf4 nf4Var2 = (nf4) obj;
                BannerJumpParam jump_param4 = hallBannerInfo2.getJump_param();
                String str3 = (jump_param4 == null || (book_id2 = jump_param4.getBook_id()) == null) ? "" : book_id2;
                BannerJumpParam jump_param5 = hallBannerInfo2.getJump_param();
                BannerTagInfo bannerTagInfo2 = (jump_param5 == null || (themeList2 = jump_param5.getThemeList()) == null) ? null : (BannerTagInfo) CollectionsKt.R(1, themeList2);
                Context context2 = textView2.getContext();
                context2.getClass();
                String string2 = textView2.getText().toString();
                String str4 = (bannerTagInfo2 == null || (tagId2 = bannerTagInfo2.getTagId()) == null) ? "" : tagId2;
                int i4 = nf4Var2.d;
                BannerJumpParam jump_param6 = hallBannerInfo2.getJump_param();
                uq2.a(context2, string2, this.e, str3, str4, i4, this.f, this.g, this.f4066h, this.f4067i, jump_param6 != null ? Integer.valueOf(jump_param6.getBook_type()) : null);
                break;
            default:
                DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = (DiscoverFilterRankingBookFragment) obj3;
                HallBookBean hallBookBean = (HallBookBean) obj2;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) obj;
                int i5 = this.f + 1;
                int i6 = this.f4066h;
                String strValueOf = String.valueOf(i6);
                String str5 = ((d) discoverFilterRankingBookFragment.l()).y;
                String strValueOf2 = String.valueOf(((d) discoverFilterRankingBookFragment.l()).x);
                int i7 = this.e;
                String strL = ji1.l(strValueOf, str5, strValueOf2, 1, "-1", false, i7, i5);
                c cVar = lt8.a;
                String book_id3 = hallBookBean.getBook_id();
                String t_book_id = hallBookBean.getT_book_id();
                boolean z = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                String report = hallBookBean.getReport();
                int i8 = this.f4067i;
                String str6 = this.g;
                c.j(cVar, "discover", book_id3, null, null, i7, 0, t_book_id, null, strL, z, numValueOf, report, null, null, i8, i6, str6, 12428);
                Context context3 = ((u85) holder.getDataBinding()).d.getContext();
                context3.getClass();
                a.f(context3, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "discover", false, i7, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, i8, i6, str6, null, null, null, null, false, true, 266582360);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rq2(HallBannerInfo hallBannerInfo, f65 f65Var, nf4 nf4Var, uq2 uq2Var, int i2, int i3, String str, int i4, int i5, int i6) {
        this.a = i6;
        this.b = hallBannerInfo;
        this.c = f65Var;
        this.d = nf4Var;
        this.e = i2;
        this.f = i3;
        this.g = str;
        this.f4066h = i4;
        this.f4067i = i5;
    }
}
