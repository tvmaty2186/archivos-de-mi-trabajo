package defpackage;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vs2 implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vs2(yt2 yt2Var, zt2 zt2Var, HallBookBean hallBookBean, int i2, String str, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder) {
        this.d = yt2Var;
        this.e = zt2Var;
        this.f = hallBookBean;
        this.b = i2;
        this.c = str;
        this.g = baseRecyclerViewRootViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String title;
        Integer ranking_period;
        int i2 = this.a;
        int i3 = 2;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                e eVar = (e) obj3;
                String str = (String) obj;
                int i4 = FilterTagBookActivity.H;
                Context context = ((g85) obj4).d.getContext();
                context.getClass();
                int i5 = eVar.d;
                HallBookBean hallBookBean = eVar.b;
                String book_id = hallBookBean.getBook_id();
                int i6 = eVar.a + 1;
                String tagId = ((TagBean) obj2).getTagId();
                if (tagId == null) {
                    tagId = "";
                }
                q57.g(context, null, this.c, i5, 1, this.b, "popular_post", book_id, tagId, Integer.valueOf(i6), null, Integer.valueOf(eVar.l), Integer.valueOf(eVar.c), str, Integer.valueOf(hallBookBean.getBook_type()), null, 33794);
                break;
            case 1:
                yt2 yt2Var = (yt2) obj4;
                HallBookBean hallBookBean2 = (HallBookBean) obj2;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) obj;
                d dVar = yt2Var.a;
                HallBookBean hallBookBean3 = dVar.b;
                int i7 = dVar.d + 1;
                int i8 = dVar.c;
                int i9 = dVar.a + 1;
                String strValueOf = String.valueOf(((zt2) obj3).a.n);
                if (hallBookBean3 == null || (title = hallBookBean3.getTitle()) == null) {
                    title = "-1";
                }
                String strL = ji1.l(strValueOf, title, String.valueOf((hallBookBean3 == null || (ranking_period = hallBookBean3.getRanking_period()) == null) ? -1 : ranking_period.intValue()), i7, "-1", false, i8, i9);
                c cVar = lt8.a;
                String book_id2 = hallBookBean2.getBook_id();
                int i10 = yt2Var.a.c;
                String t_book_id = hallBookBean2.getT_book_id();
                boolean z = hallBookBean2.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                String report = hallBookBean2.getReport();
                int i11 = yt2Var.a.l;
                int i12 = this.b;
                String str2 = this.c;
                c.j(cVar, "discover", book_id2, "discover", null, i10, 0, t_book_id, null, strL, z, numValueOf, report, null, null, i11, i12, str2, 12424);
                Context context2 = baseRecyclerViewRootViewHolder.itemView.getContext();
                context2.getClass();
                a.f(context2, hallBookBean2.getBook_id(), hallBookBean2.getBook_type(), "", null, "discover", false, yt2Var.a.c, strL, hallBookBean2.getStart_play(), null, null, hallBookBean2.getReport(), false, yt2Var.a.l, i12, str2, null, null, null, null, false, true, 266582360);
                break;
            default:
                SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) obj4;
                vcb vcbVar = (vcb) obj3;
                ds5 ds5Var = (ds5) obj2;
                hr7 hr7Var = (hr7) obj;
                String str3 = this.c;
                if (str3.length() != 0) {
                    ?? r3 = seriesCombineInfo.isCollect() != 1 ? 1 : 0;
                    seriesCombineInfo.setCollect(r3);
                    long collectCount = seriesCombineInfo.getCollectCount();
                    long j = 0;
                    if (collectCount < 0) {
                        collectCount = 0;
                    }
                    if (r3 != 0) {
                        j = collectCount == Long.MAX_VALUE ? collectCount : collectCount + 1;
                    } else if (collectCount != 0) {
                        j = collectCount - 1;
                    }
                    seriesCombineInfo.setCollectCount(j);
                    AppCompatTextView appCompatTextView = vcbVar.w;
                    AppCompatImageView appCompatImageView = vcbVar.t;
                    appCompatTextView.setText(mq5.R(seriesCombineInfo.getCollectCount()));
                    appCompatImageView.setTag(Boolean.valueOf((boolean) r3));
                    appCompatImageView.clearAnimation();
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(appCompatImageView.getContext(), R.anim.baner_text_anim_click_in);
                    animationLoadAnimation.setDuration(120L);
                    animationLoadAnimation.setAnimationListener(new hr1(new t37(appCompatImageView, (boolean) r3, this.b), i3));
                    appCompatImageView.startAnimation(animationLoadAnimation);
                    net.a.c(ds5Var, new ve1((boolean) r3, str3, hr7Var, 8));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vs2(g85 g85Var, e eVar, TagBean tagBean, String str, int i2, String str2) {
        this.d = g85Var;
        this.e = eVar;
        this.f = tagBean;
        this.c = str;
        this.b = i2;
        this.g = str2;
    }

    public /* synthetic */ vs2(String str, SeriesCombineInfo seriesCombineInfo, vcb vcbVar, int i2, ds5 ds5Var, hr7 hr7Var) {
        this.c = str;
        this.d = seriesCombineInfo;
        this.e = vcbVar;
        this.b = i2;
        this.f = ds5Var;
        this.g = hr7Var;
    }
}
