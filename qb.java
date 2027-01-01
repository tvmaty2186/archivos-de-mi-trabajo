package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.PurchaseParams;
import com.newleaf.app.android.victor.webReward.PurchaseResp;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeParams;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb(int i2, qc qcVar, pc pcVar, Context context) {
        this.a = 1;
        this.b = i2;
        this.d = qcVar;
        this.e = pcVar;
        this.c = context;
    }

    private final Object a() {
        sp4 sp4Var;
        BaseEpisodeEntity curEpisodeEntity;
        FragmentActivity activity;
        sp4 sp4Var2;
        SameTagDialog sameTagDialog = (SameTagDialog) this.d;
        HallBookBean hallBookBean = (HallBookBean) this.e;
        p49 p49Var = (p49) this.c;
        sameTagDialog.dismiss();
        int i2 = ((h) sameTagDialog.p()).k;
        int i3 = this.b;
        String strL = ji1.l(String.valueOf(((h) sameTagDialog.p()).s), "-1", "-1", 1, "-1", true, i2, i3 + 1);
        c cVar = lt8.a;
        String str = ((h) sameTagDialog.p()).n;
        String str2 = str == null ? "" : str;
        String str3 = ((h) sameTagDialog.p()).o;
        String str4 = str3 == null ? "" : str3;
        String str5 = ((h) sameTagDialog.p()).p;
        String book_id = hallBookBean.getBook_id();
        book_id.getClass();
        int i4 = ((h) sameTagDialog.p()).k;
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        c.j(cVar, str2, book_id, str4, str5, i4, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, 0, 0, null, 127104);
        if (!"player".equals(((h) sameTagDialog.p()).o) || hallBookBean.getBook_type() == 2 || (((sp4Var2 = ((h) sameTagDialog.p()).u) != null && sp4Var2.getBook_type() == 2) || hallBookBean.getBook_type() == 3 || hallBookBean.getBook_type() == 4)) {
            if (Intrinsics.b(((h) sameTagDialog.p()).n, "for_you") && (sp4Var = ((h) sameTagDialog.p()).u) != null && (curEpisodeEntity = sp4Var.getCurEpisodeEntity()) != null) {
                cVar.g0(curEpisodeEntity.getSerial_number(), -1, "rec_book_click", curEpisodeEntity.getBook_id(), curEpisodeEntity.getChapter_id(), strL, hallBookBean.getReport(), hallBookBean.getBook_id(), "");
            }
            FragmentActivity activity2 = sameTagDialog.getActivity();
            if (activity2 != null) {
                String book_id2 = hallBookBean.getBook_id();
                int book_type = hallBookBean.getBook_type();
                String str6 = ((h) sameTagDialog.p()).o;
                a.f(activity2, book_id2, book_type, "", null, str6 == null ? "" : str6, false, ((h) sameTagDialog.p()).k, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417112);
            }
        } else {
            LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean.getBook_id(), hallBookBean.getStart_play(), 0L, ((h) sameTagDialog.p()).k, strL, hallBookBean.getReport(), 4, null));
        }
        hallBookBean.setNewBookMark(0);
        p49Var.getAdapter().notifyItemChanged(i3);
        if ("player".equals(((h) sameTagDialog.p()).o) && hallBookBean.getBook_type() != 3 && hallBookBean.getBook_type() != 4 && (activity = sameTagDialog.getActivity()) != null && (activity instanceof PlayingDetailActivity)) {
            activity.finish();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String book_share_url;
        String share_text;
        FragmentActivity activity;
        String bookId;
        sp4 sp4Var;
        sp4 sp4Var2;
        BaseEpisodeEntity curEpisodeEntity;
        sp4 sp4Var3;
        Activity activityD;
        sp4 sp4Var4;
        BaseEpisodeEntity curEpisodeEntity2;
        sp4 sp4Var5;
        sp4 sp4Var6;
        BaseEpisodeEntity curEpisodeEntity3;
        sp4 sp4Var7;
        String str2;
        String id;
        String string;
        int i2 = this.a;
        int i3 = 0;
        int i4 = this.b;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (i2) {
            case 0:
                HallActorRankBean hallActorRankBean = (HallActorRankBean) obj3;
                sb sbVar = (sb) obj2;
                Context context = (Context) obj;
                String actor_id = hallActorRankBean.getActor_id();
                if (actor_id != null) {
                    String str3 = !StringsKt.V(actor_id) ? actor_id : null;
                    if (str3 != null) {
                        c cVar = lt8.a;
                        String str4 = sbVar.a;
                        String actor_name = hallActorRankBean.getActor_name();
                        c.J(this.b, 68, cVar, str4, "actor_ranking", null, str3, actor_name == null ? "" : actor_name, null);
                        int i5 = ActorDetailActivity.E;
                        h36.p(context, sbVar.a, str3, null, 56);
                        return Unit.a;
                    }
                }
                return Unit.a;
            case 1:
                qc qcVar = (qc) obj3;
                Context context2 = (Context) obj;
                long j = qcVar.a;
                rv.S("AdJoeOfferWallManager", "AdJoe onCatalogLaunched, activityHash=" + i4 + ", requestId=" + j + ", " + ((pc) obj2).c);
                if (f.e != qcVar) {
                    str = "AdJoe onCatalogLaunched ignored, request already changed, requestId=";
                } else {
                    if (((d) qcVar.d).isActive()) {
                        context2.getClass();
                        try {
                            PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
                            builder.placement = "earn_reward";
                            Playtime.sendUserEvent(context2, 14, null, new PlaytimeParams(builder));
                            break;
                        } catch (Exception e) {
                            yz0.q("sendTeaser fail, type=", e.getClass().getSimpleName(), ", msg=", e.getMessage(), "AdJoeOfferWallManager");
                        }
                        return Unit.a;
                    }
                    str = "AdJoe onCatalogLaunched ignored, task already completed, requestId=";
                }
                dv9.s(j, str, "AdJoeOfferWallManager");
                return Unit.a;
            case 2:
                r11 r11Var = (r11) obj3;
                ff4 ff4Var = (ff4) obj2;
                HallBookBean hallBookBean = (HallBookBean) obj;
                int i6 = ff4Var.d + 1;
                int i7 = ff4Var.a + 1;
                int i8 = this.b;
                String strL = ji1.l("-1", "-1", "-1", i6, "-1", false, i8, i7);
                c cVar2 = lt8.a;
                String book_id = hallBookBean.getBook_id();
                String t_book_id = hallBookBean.getT_book_id();
                boolean z = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                c.j(cVar2, "categories", book_id, null, "main_scene", i8, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, ff4Var.l, -1, "", 12420);
                Activity activityD2 = goa.d(r11Var.a);
                if (activityD2 != null) {
                    a.f(activityD2, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "categories", false, i8, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ff4Var.l, -1, "", null, null, null, null, false, true, 266582104);
                }
                return Unit.a;
            case 3:
                le0 le0Var = (le0) obj2;
                yu2 yu2Var = (yu2) obj;
                int i9 = SeeAllActivity.M;
                Context context3 = ((pu2) obj3).itemView.getContext();
                context3.getClass();
                HallBookShelf hallBookShelf = le0Var.b;
                int bs_id = hallBookShelf.getBs_id();
                String bookshelf_name = hallBookShelf.getBookshelf_name();
                Lazy lazy = qy9.a;
                String str5 = bookshelf_name == null ? "" : bookshelf_name;
                int i10 = le0Var.c;
                ArrayList<HallBookBean> books = hallBookShelf.getBooks();
                h36.o(context3, bs_id, str5, i10, 1, books != null ? CollectionsKt.U(books, ",", null, null, new ls1(20), 30) : "", this.b, yu2Var.c.l, hallBookShelf.getBatchId(), yu2Var.d, 2);
                c.S(lt8.a, "main_scene", "view_all_click", null, null, null, hallBookShelf.getBs_id(), 92);
                return Unit.a;
            case 4:
                FilterRankingBookFragment filterRankingBookFragment = (FilterRankingBookFragment) obj3;
                HallBookBean hallBookBean2 = (HallBookBean) obj2;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) obj;
                String strL2 = ji1.l(String.valueOf(((b) filterRankingBookFragment.l()).q), ((b) filterRankingBookFragment.l()).t, String.valueOf(((b) filterRankingBookFragment.l()).s), ((b) filterRankingBookFragment.l()).o + 1, "-1", false, ((b) filterRankingBookFragment.l()).l(), i4 + 1);
                c cVar3 = lt8.a;
                String str6 = ((b) filterRankingBookFragment.l()).x;
                String book_id2 = hallBookBean2.getBook_id();
                int iL = ((b) filterRankingBookFragment.l()).l();
                String t_book_id2 = hallBookBean2.getT_book_id();
                boolean z2 = hallBookBean2.getBook_type() == 2;
                BookMarkInfo book_mark2 = hallBookBean2.getBook_mark();
                c.j(cVar3, "rank", book_id2, str6, null, iL, 0, t_book_id2, null, strL2, z2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, hallBookBean2.getReport(), null, null, 0, 0, null, 127112);
                Context context4 = ((u85) holder.getDataBinding()).d.getContext();
                context4.getClass();
                a.f(context4, hallBookBean2.getBook_id(), hallBookBean2.getBook_type(), "", null, "rank", false, ((b) filterRankingBookFragment.l()).l(), strL2, hallBookBean2.getStart_play(), null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417368);
                return Unit.a;
            case 5:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) obj3;
                PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) obj2;
                HallBookBean hallBookBean3 = (HallBookBean) obj;
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar = forYouNewFragment.k;
                if (aVar != null) {
                    aVar.k("ForYouNewFragment.shareAction");
                }
                w parentFragmentManager = playerMoreDialog.getParentFragmentManager();
                parentFragmentManager.getClass();
                com.newleaf.app.android.victor.share.ui.a.c(parentFragmentManager, (hallBookBean3 == null || (share_text = hallBookBean3.getShare_text()) == null) ? "" : share_text, (hallBookBean3 == null || (book_share_url = hallBookBean3.getBook_share_url()) == null) ? "" : book_share_url, new hw3(forYouNewFragment, 5), false, new mw3(hallBookBean3, i4, i3));
                return Unit.a;
            case 6:
                com.newleaf.app.android.victor.hall.discover.rank.a aVar2 = (com.newleaf.app.android.victor.hall.discover.rank.a) obj3;
                HallBookBean hallBookBean4 = (HallBookBean) obj;
                try {
                    Context context5 = ((BaseRecyclerViewRootViewHolder) obj2).itemView.getContext();
                    context5.getClass();
                    aVar2.a(context5, i4, hallBookBean4);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return Unit.a;
            case 7:
                MyListFragment myListFragment = (MyListFragment) obj3;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                ImageView imageView = ((ib5) obj).w;
                String strJ = ji1.j(1, myListFragment.j, i4 + 1);
                boolean z3 = libraryBookBean.is_collect() == 0;
                if (z3) {
                    libraryBookBean.set_collect(1);
                    imageView.getClass();
                    lb0.q(imageView, R.drawable.icon_item_video_collect);
                } else {
                    libraryBookBean.set_collect(0);
                    imageView.getClass();
                    lb0.s(imageView, R.drawable.icon_item_video_collect_empty);
                }
                CollectBookEntity collectBookEntityK = ((com.newleaf.app.android.victor.library.viewmodel.d) myListFragment.l()).k(libraryBookBean);
                StartPlay start_play = libraryBookBean.getStart_play();
                net.a.b(collectBookEntityK, z3, "", -1, "main_scene", "library_main", myListFragment, 0, start_play != null ? start_play.getVideo_type() : 1, "mylist_history_shelf", strJ, libraryBookBean.getReport(), 640);
                return Unit.a;
            case 8:
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj3;
                ob5 ob5Var = (ob5) obj2;
                o37 o37Var = (o37) obj;
                if (ji1.t()) {
                    return Unit.a;
                }
                if (libraryBookBean2.is_preview() == 1 && !libraryBookBean2.getHave_trailer()) {
                    rea.j(ob5Var.d.getContext().getString(R.string.coming_soon));
                    return Unit.a;
                }
                String strJ2 = ji1.j(1, o37Var.c, i4);
                c cVar4 = lt8.a;
                String book_id3 = libraryBookBean2.getBook_id();
                int i11 = o37Var.c;
                String t_book_id3 = libraryBookBean2.getT_book_id();
                boolean z4 = libraryBookBean2.getBook_type() == 2;
                BookMarkInfo book_mark3 = libraryBookBean2.getBook_mark();
                c.j(cVar4, "library_main", book_id3, null, null, i11, 0, t_book_id3, null, strJ2, z4, book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null, null, null, null, 0, 0, null, 129196);
                NewMyListSavedFragment newMyListSavedFragment = o37Var.a;
                NewMyListSavedFragment newMyListSavedFragment2 = newMyListSavedFragment != null ? newMyListSavedFragment : null;
                if (newMyListSavedFragment2 != null && (activity = newMyListSavedFragment2.getActivity()) != null) {
                    a.f(activity, libraryBookBean2.getBook_id(), libraryBookBean2.getBook_type(), libraryBookBean2.getRead_chapter_id(), null, "library_main", false, o37Var.c, strJ2, libraryBookBean2.getStart_play(), null, null, libraryBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                }
                return Unit.a;
            case 9:
                wz7 wz7Var = (wz7) obj3;
                Cast cast = (Cast) obj2;
                w65 w65Var = (w65) obj;
                PlayingDetailFragment playingDetailFragment = wz7Var.a;
                k kVar = wz7Var.b;
                if ((playingDetailFragment != null ? playingDetailFragment : null) != null) {
                    c cVar5 = lt8.a;
                    String strL3 = kVar.l();
                    sp4 sp4Var8 = kVar.l;
                    String str7 = (sp4Var8 == null || (bookId = sp4Var8.getBookId()) == null) ? "" : bookId;
                    String actor_id2 = cast.getActor_id();
                    String str8 = actor_id2 == null ? "" : actor_id2;
                    String actor_name2 = cast.getActor_name();
                    c.J(i4 + 1, 128, cVar5, "story_detail", "story_detail", str7, str8, actor_name2 == null ? "" : actor_name2, strL3);
                    int i12 = ActorDetailActivity.E;
                    Context context6 = w65Var.d.getContext();
                    context6.getClass();
                    String actor_id3 = cast.getActor_id();
                    h36.p(context6, "story_detail", actor_id3 != null ? actor_id3 : "", kVar.s, 40);
                }
                return Unit.a;
            case 10:
                f08 f08Var = (f08) obj3;
                HallBookBean hallBookBean5 = (HallBookBean) obj2;
                e08 e08Var = (e08) obj;
                k kVar2 = f08Var.b;
                PlayingDetailFragment playingDetailFragment2 = f08Var.a;
                String strL4 = ji1.l(String.valueOf(kVar2.r), "-1", "-1", kVar2.p + 1, "-1", true, kVar2.o, i4 + 1);
                c cVar6 = lt8.a;
                String str9 = kVar2.f2036h;
                String str10 = str9 == null ? "" : str9;
                String str11 = kVar2.g;
                String str12 = str11 == null ? "" : str11;
                String strL5 = kVar2.l();
                String book_id4 = hallBookBean5.getBook_id();
                book_id4.getClass();
                int i13 = kVar2.o;
                String t_book_id4 = hallBookBean5.getT_book_id();
                boolean z5 = hallBookBean5.getBook_type() == 2;
                BookMarkInfo book_mark4 = hallBookBean5.getBook_mark();
                c.j(cVar6, str10, book_id4, str12, strL5, i13, 0, t_book_id4, null, strL4, z5, book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : null, hallBookBean5.getReport(), null, null, 0, 0, null, 127104);
                if (!"player".equals(kVar2.g) || hallBookBean5.getBook_type() == 2 || (((sp4Var = kVar2.l) != null && sp4Var.getBook_type() == 2) || hallBookBean5.getBook_type() == 3 || hallBookBean5.getBook_type() == 4)) {
                    playingDetailFragment2.getClass();
                    FragmentActivity activity2 = playingDetailFragment2.getActivity();
                    if (activity2 != null) {
                        a.f(activity2, hallBookBean5.getBook_id(), hallBookBean5.getBook_type(), "", null, "story_detail", false, kVar2.o, strL4, hallBookBean5.getStart_play(), null, null, hallBookBean5.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417112);
                    }
                } else {
                    LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean5.getBook_id(), hallBookBean5.getStart_play(), 0L, kVar2.o, strL4, hallBookBean5.getReport(), 4, null));
                }
                hallBookBean5.setNewBookMark(0);
                e08Var.getAdapter().notifyItemChanged(i4);
                if ("player".equals(kVar2.g) && hallBookBean5.getBook_type() != 3 && hallBookBean5.getBook_type() != 4) {
                    playingDetailFragment2.getClass();
                    FragmentActivity activity3 = playingDetailFragment2.getActivity();
                    if (activity3 != null) {
                        activity3.finish();
                    }
                }
                return Unit.a;
            case 11:
                p08 p08Var = (p08) obj2;
                HallBookBean hallBookBean6 = (HallBookBean) obj;
                q bindingAdapter = ((QuickMultiTypeViewHolder2.Holder) obj3).getBindingAdapter();
                l08 l08Var = bindingAdapter instanceof l08 ? (l08) bindingAdapter : null;
                if (l08Var != null) {
                    g gVar = p08Var.b;
                    SameCastDialog sameCastDialog = p08Var.a;
                    if (sameCastDialog == null) {
                        sameCastDialog = null;
                    }
                    if (sameCastDialog != null) {
                        sameCastDialog.dismiss();
                    }
                    gVar.getClass();
                    String strL6 = ji1.l(String.valueOf(gVar.m), "-1", "-1", 1, "-1", true, gVar.f2056i, i4 + 1);
                    c cVar7 = lt8.a;
                    String str13 = gVar.o;
                    String str14 = str13 == null ? "" : str13;
                    String str15 = gVar.p;
                    String str16 = str15 == null ? "" : str15;
                    String str17 = gVar.n;
                    String book_id5 = hallBookBean6.getBook_id();
                    int i14 = gVar.f2056i;
                    String t_book_id5 = hallBookBean6.getT_book_id();
                    boolean z6 = hallBookBean6.getBook_type() == 2;
                    BookMarkInfo book_mark5 = hallBookBean6.getBook_mark();
                    c.j(cVar7, str14, book_id5, str16, str17, i14, 0, t_book_id5, null, strL6, z6, book_mark5 != null ? Integer.valueOf(book_mark5.getType()) : null, hallBookBean6.getReport(), null, null, 0, 0, null, 127104);
                    ps6 ps6Var = os6.a;
                    Activity activityD3 = ps6Var.d();
                    if (activityD3 != null) {
                        if (!"player".equals(gVar.p) || hallBookBean6.getBook_type() == 2 || (((sp4Var3 = gVar.q) != null && sp4Var3.getBook_type() == 2) || hallBookBean6.getBook_type() == 3 || hallBookBean6.getBook_type() == 4)) {
                            if (Intrinsics.b(gVar.o, "for_you") && (sp4Var2 = gVar.q) != null && (curEpisodeEntity = sp4Var2.getCurEpisodeEntity()) != null) {
                                cVar7.g0(curEpisodeEntity.getSerial_number(), -1, "actor_book_click", curEpisodeEntity.getBook_id(), curEpisodeEntity.getChapter_id(), strL6, hallBookBean6.getReport(), hallBookBean6.getBook_id(), "");
                            }
                            String book_id6 = hallBookBean6.getBook_id();
                            int book_type = hallBookBean6.getBook_type();
                            String str18 = gVar.p;
                            a.f(activityD3, book_id6, book_type, "", null, str18 == null ? "" : str18, false, gVar.f2056i, strL6, hallBookBean6.getStart_play(), null, null, hallBookBean6.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417112);
                        } else {
                            LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean6.getBook_id(), hallBookBean6.getStart_play(), 0L, gVar.f2056i, strL6, hallBookBean6.getReport(), 4, null));
                        }
                    }
                    hallBookBean6.setNewBookMark(0);
                    l08Var.notifyItemChanged(i4);
                    if ("player".equals(gVar.p) && hallBookBean6.getBook_type() != 3 && hallBookBean6.getBook_type() != 4) {
                        Activity activityD4 = ps6Var.d();
                        PlayingDetailActivity playingDetailActivity = activityD4 instanceof PlayingDetailActivity ? (PlayingDetailActivity) activityD4 : null;
                        if (playingDetailActivity != null) {
                            playingDetailActivity.finish();
                        }
                    }
                }
                return Unit.a;
            case 12:
                u08 u08Var = (u08) obj3;
                HallBookBean hallBookBean7 = (HallBookBean) obj2;
                s08 s08Var = (s08) obj;
                SameCastDialog sameCastDialog2 = u08Var.a;
                sameCastDialog2.getClass();
                sameCastDialog2.dismiss();
                g gVar2 = u08Var.b;
                gVar2.getClass();
                String strL7 = ji1.l(String.valueOf(gVar2.m), "-1", "-1", 1, "-1", true, gVar2.f2056i, i4 + 1);
                c cVar8 = lt8.a;
                String str19 = gVar2.o;
                String str20 = str19 == null ? "" : str19;
                String str21 = gVar2.p;
                String str22 = str21 == null ? "" : str21;
                String str23 = gVar2.n;
                String book_id7 = hallBookBean7.getBook_id();
                int i15 = gVar2.f2056i;
                String t_book_id6 = hallBookBean7.getT_book_id();
                boolean z7 = hallBookBean7.getBook_type() == 2;
                BookMarkInfo book_mark6 = hallBookBean7.getBook_mark();
                c.j(cVar8, str20, book_id7, str22, str23, i15, 0, t_book_id6, null, strL7, z7, book_mark6 != null ? Integer.valueOf(book_mark6.getType()) : null, hallBookBean7.getReport(), null, null, 0, 0, null, 127104);
                ps6 ps6Var2 = os6.a;
                Activity activityD5 = ps6Var2.d();
                if (activityD5 != null) {
                    if (!"player".equals(gVar2.p) || hallBookBean7.getBook_type() == 2 || (((sp4Var5 = gVar2.q) != null && sp4Var5.getBook_type() == 2) || hallBookBean7.getBook_type() == 3 || hallBookBean7.getBook_type() == 4)) {
                        if (Intrinsics.b(gVar2.o, "for_you") && (sp4Var4 = gVar2.q) != null && (curEpisodeEntity2 = sp4Var4.getCurEpisodeEntity()) != null) {
                            cVar8.g0(curEpisodeEntity2.getSerial_number(), -1, "actor_book_click", curEpisodeEntity2.getBook_id(), curEpisodeEntity2.getChapter_id(), strL7, hallBookBean7.getReport(), hallBookBean7.getBook_id(), "");
                        }
                        String book_id8 = hallBookBean7.getBook_id();
                        int book_type2 = hallBookBean7.getBook_type();
                        String str24 = gVar2.p;
                        a.f(activityD5, book_id8, book_type2, "", null, str24 == null ? "" : str24, false, gVar2.f2056i, strL7, hallBookBean7.getStart_play(), null, null, hallBookBean7.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417112);
                    } else {
                        LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean7.getBook_id(), hallBookBean7.getStart_play(), 0L, gVar2.f2056i, strL7, hallBookBean7.getReport(), 4, null));
                    }
                }
                hallBookBean7.setNewBookMark(0);
                s08Var.getAdapter().notifyItemChanged(i4);
                if ("player".equals(gVar2.p) && hallBookBean7.getBook_type() != 3 && hallBookBean7.getBook_type() != 4 && (activityD = ps6Var2.d()) != null && (activityD instanceof PlayingDetailActivity)) {
                    activityD.finish();
                }
                return Unit.a;
            case 13:
                w08 w08Var = (w08) obj3;
                QuickMultiTypeViewHolder2.Holder holder2 = (QuickMultiTypeViewHolder2.Holder) obj2;
                HallBookBean hallBookBean8 = (HallBookBean) obj;
                SameTagDialog sameTagDialog = w08Var.a;
                sameTagDialog.dismiss();
                h hVar = w08Var.b;
                hVar.getClass();
                String strL8 = ji1.l(String.valueOf(hVar.s), "-1", "-1", 1, "-1", true, hVar.k, i4 + 1);
                c cVar9 = lt8.a;
                String str25 = hVar.n;
                String str26 = str25 == null ? "" : str25;
                String str27 = hVar.o;
                String str28 = str27 == null ? "" : str27;
                String str29 = hVar.p;
                String book_id9 = hallBookBean8.getBook_id();
                String str30 = book_id9 == null ? "" : book_id9;
                int i16 = hVar.k;
                String t_book_id7 = hallBookBean8.getT_book_id();
                boolean z8 = hallBookBean8.getBook_type() == 2;
                BookMarkInfo book_mark7 = hallBookBean8.getBook_mark();
                c.j(cVar9, str26, str30, str28, str29, i16, 0, t_book_id7, null, strL8, z8, book_mark7 != null ? Integer.valueOf(book_mark7.getType()) : null, hallBookBean8.getReport(), null, null, 0, 0, null, 127104);
                if (!"player".equals(hVar.o) || hallBookBean8.getBook_type() == 2 || (((sp4Var7 = hVar.u) != null && sp4Var7.getBook_type() == 2) || hallBookBean8.getBook_type() == 3 || hallBookBean8.getBook_type() == 4)) {
                    if (Intrinsics.b(hVar.n, "for_you") && (sp4Var6 = hVar.u) != null && (curEpisodeEntity3 = sp4Var6.getCurEpisodeEntity()) != null) {
                        cVar9.g0(curEpisodeEntity3.getSerial_number(), -1, "rec_book_click", curEpisodeEntity3.getBook_id(), curEpisodeEntity3.getChapter_id(), strL8, hallBookBean8.getReport(), hallBookBean8.getBook_id(), "");
                    }
                    FragmentActivity activity4 = sameTagDialog.getActivity();
                    if (activity4 != null) {
                        String book_id10 = hallBookBean8.getBook_id();
                        int book_type3 = hallBookBean8.getBook_type();
                        String str31 = hVar.o;
                        a.f(activity4, book_id10, book_type3, "", null, str31 == null ? "" : str31, false, hVar.k, strL8, hallBookBean8.getStart_play(), null, null, hallBookBean8.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417112);
                    }
                } else {
                    LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean8.getBook_id(), hallBookBean8.getStart_play(), 0L, hVar.k, strL8, hallBookBean8.getReport(), 4, null));
                }
                hallBookBean8.setNewBookMark(0);
                q bindingAdapter2 = holder2.getBindingAdapter();
                if (bindingAdapter2 != null) {
                    bindingAdapter2.notifyItemChanged(i4);
                }
                if ("player".equals(hVar.o) && hallBookBean8.getBook_type() != 3 && hallBookBean8.getBook_type() != 4) {
                    FragmentActivity activity5 = sameTagDialog.getActivity();
                    PlayingDetailActivity playingDetailActivity2 = activity5 instanceof PlayingDetailActivity ? (PlayingDetailActivity) activity5 : null;
                    if (playingDetailActivity2 != null) {
                        playingDetailActivity2.finish();
                    }
                }
                return Unit.a;
            case 14:
                return a();
            case 15:
                HallBookBean hallBookBean9 = (HallBookBean) obj3;
                com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar3 = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) obj2;
                e5b e5bVar = (e5b) obj;
                SeriesCombineInfo playList = hallBookBean9.getPlayList();
                if (playList == null || (id = playList.getId()) == null || (string = StringsKt.x0(id).toString()) == null) {
                    str2 = "-1";
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string == null) {
                        str2 = "-1";
                    } else {
                        str2 = string;
                    }
                }
                int i17 = i4 + 1;
                String strL9 = ji1.l("-1", "-1", "-1", 1, str2, false, 10005, i17);
                c cVar10 = lt8.a;
                cVar10.o1(Integer.valueOf(hallBookBean9.getSerial_number()), hallBookBean9.getBook_id(), hallBookBean9.getChapter_id(), "click");
                cVar10.g0(hallBookBean9.getSerial_number(), null, "watch_full_drama", hallBookBean9.getBook_id(), hallBookBean9.getChapter_id(), ji1.j(1, 10005, i17), hallBookBean9.getReport(), null, null);
                if (aVar3.f3402h.length() > 0) {
                    cVar10.e0(2, Integer.valueOf(hallBookBean9.getSerial_number()), "jump_player", "main_play_scene", "for_you", hallBookBean9.getBook_id(), hallBookBean9.getChapter_id(), aVar3.f3402h, "foryou");
                }
                cq4 cq4Var = e5bVar.f2660i;
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar4 = cq4Var instanceof com.newleaf.app.android.victor.hall.foryou.manage.a ? (com.newleaf.app.android.victor.hall.foryou.manage.a) cq4Var : null;
                if (aVar4 != null) {
                    aVar4.s = true;
                }
                ForYouNewFragment forYouNewFragment2 = e5bVar.k;
                wi wiVar = aVar3.e;
                a.g(forYouNewFragment2, hallBookBean9, wiVar != null ? wiVar.j : 0L, 10005, strL9);
                return Unit.a;
            default:
                PurchaseParams.PayParams payParams = (PurchaseParams.PayParams) obj3;
                WebFragment2 webFragment2 = (WebFragment2) obj2;
                WebProtocol webProtocol = (WebProtocol) obj;
                if (payParams.isSubscribe()) {
                    WebFragment2.v(webFragment2, payParams.getBookId(), payParams.getChapId(), payParams.getChapOrderId());
                }
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new PurchaseResp("23", i4), 6, null));
                json.getClass();
                EarnRewardWebView earnRewardWebView = webFragment2.g;
                if (earnRewardWebView != null) {
                    earnRewardWebView.a(json);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ qb(Object obj, int i2, Object obj2, Object obj3, int i3) {
        this.a = i3;
        this.d = obj;
        this.b = i2;
        this.e = obj2;
        this.c = obj3;
    }

    public /* synthetic */ qb(Object obj, Object obj2, int i2, Object obj3, int i3) {
        this.a = i3;
        this.d = obj;
        this.e = obj2;
        this.b = i2;
        this.c = obj3;
    }

    public /* synthetic */ qb(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.a = i3;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = i2;
    }
}
