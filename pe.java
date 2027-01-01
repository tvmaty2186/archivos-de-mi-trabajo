package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.d;
import androidx.work.impl.foreground.SystemForegroundService;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.notification.PushBooksCache;
import com.newleaf.app.android.victor.notification.PushBooksDataType;
import com.newleaf.app.android.victor.notification.PushBooksItem;
import com.newleaf.app.android.victor.notification.PushItemBean;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import io.adjoe.core.net.n;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pe implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pe(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final Object a() throws Throwable {
        sub subVar = (sub) this.b;
        UUID uuid = (UUID) this.c;
        zw3 zw3Var = (zw3) this.d;
        Context context = (Context) this.e;
        String string = uuid.toString();
        evb evbVarH = ((jvb) subVar.c).h(string);
        if (evbVarH == null || evbVarH.b.isFinished()) {
            j2b.h("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            return null;
        }
        w78 w78Var = subVar.b;
        synchronized (w78Var.k) {
            try {
                vy5.c().d(w78.l, "Moving WorkSpec (" + string + ") to the foreground");
                d dVar = (d) w78Var.g.remove(string);
                if (dVar != null) {
                    if (w78Var.a == null) {
                        PowerManager.WakeLock wakeLockA = hlb.a(w78Var.b, "ProcessorForegroundLck");
                        w78Var.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    w78Var.f.put(string, dVar);
                    pq1.startForegroundService(w78Var.b, j5a.a(w78Var.b, jr0.k(dVar.a), zw3Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tub tubVarK = jr0.k(evbVarH);
        String str = j5a.k;
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", zw3Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zw3Var.b);
        intent.putExtra("KEY_NOTIFICATION", zw3Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", tubVarK.a);
        intent.putExtra("KEY_GENERATION", tubVarK.b);
        context.startService(intent);
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer ranking_period;
        Integer ranking_period2;
        String book_id;
        InteractEntity episodeEntity;
        List<Cast> arrayList;
        FragmentActivity activity;
        EpisodeEntity episodeEntity2;
        PushBooksItem pushBooksItem;
        ReportBean reportConfig;
        MultiTypeAdapter adapter;
        int i2 = 8;
        int i3 = 1;
        switch (this.a) {
            case 0:
                Pair pair = (Pair) this.b;
                te teVar = (te) this.c;
                re reVar = (re) this.d;
                AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) this.e;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    te.a(reVar);
                }
                te.b(adChapterFreeConfig, reVar);
                if (teVar.a.W().h().size() <= 1) {
                    teVar.b = 0;
                }
                return Unit.a;
            case 1:
                eh1 eh1Var = (eh1) this.b;
                BookChapterEntity bookChapterEntity = (BookChapterEntity) this.c;
                ch1 ch1Var = (ch1) this.d;
                RecyclerView recyclerView = (RecyclerView) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                int i4 = eh1.k;
                eh1Var.f("notification_click", bookChapterEntity);
                int jumpType = ch1Var.a.getJumpType();
                if (jumpType == 1) {
                    int i5 = EarnRewardsActivity.H;
                    Context context = recyclerView.getContext();
                    context.getClass();
                    mf9.p((AppCompatActivity) context, "novel_reader", 12);
                } else if (jumpType == 2) {
                    Context context2 = recyclerView.getContext();
                    context2.getClass();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                    String t_book_id = bookChapterEntity.getT_book_id();
                    String book_id2 = bookChapterEntity.getBook_id();
                    String chapter_id = bookChapterEntity.getChapter_id();
                    Integer numValueOf = Integer.valueOf(bookChapterEntity.getSequence());
                    c cVar = eh1Var.e;
                    ql4.E(appCompatActivity, "player", t_book_id, book_id2, chapter_id, numValueOf, 111, cVar.l, cVar.k, cVar.D.getPay_mode(), null, 3072);
                    lt8.a.j1("appEntry_click", "unlock_panel", null);
                }
                return Unit.a;
            case 2:
                fo2 fo2Var = (fo2) this.b;
                View view = (View) this.c;
                wd4 wd4Var = (wd4) this.d;
                List list = (List) this.e;
                Context context3 = view.getContext();
                context3.getClass();
                fo2Var.e(context3, wd4Var, list, 1);
                com.newleaf.app.android.victor.report.kissreport.c.S(lt8.a, "main_scene", "view_all_click", null, null, null, wd4Var.b.getBs_id(), 92);
                return Unit.a;
            case 3:
                cr2 cr2Var = (cr2) this.b;
                l95 l95Var = (l95) this.c;
                SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) this.d;
                br2 br2Var = (br2) this.e;
                if (cr2Var != null) {
                    String id = seriesCombineInfo.getId();
                    ql4.K("click", 1, cr2Var.d, br2Var.a.n, cr2Var.b.getBs_id(), "discover", id == null ? "" : id, seriesCombineInfo.getAuditStatus(), null, 528, null);
                }
                int i6 = PlantGrassSeriesDetailActivity.G;
                Context context4 = l95Var.d.getContext();
                context4.getClass();
                String id2 = seriesCombineInfo.getId();
                ol4.B(context4, "discover", cr2Var != null ? cr2Var.d : 0, id2 != null ? id2 : "");
                return Unit.a;
            case 4:
                pt2 pt2Var = (pt2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) this.c;
                ot2 ot2Var = (ot2) this.d;
                p11 p11Var = (p11) this.e;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar2 = (com.newleaf.app.android.victor.hall.discover.viewmodel.c) pt2Var.b;
                int i7 = cVar2.n;
                int i8 = FilterTagBookActivity.H;
                Context context5 = baseRecyclerViewRootViewHolder.itemView.getContext();
                context5.getClass();
                int i9 = ot2Var.d;
                TagBean tagBean = ot2Var.a;
                String tagName = tagBean.getTagName();
                String str = tagName == null ? "" : tagName;
                int position = p11Var.getPosition(baseRecyclerViewRootViewHolder) + 1;
                String tagId = tagBean.getTagId();
                String str2 = tagId == null ? "" : tagId;
                int i10 = ot2Var.e + 1;
                int i11 = ot2Var.b;
                Integer numQ = cVar2.q();
                q57.g(context5, null, str, i9, 2, i7, "popular_tag", null, str2, Integer.valueOf(i10), Integer.valueOf(position), Integer.valueOf(numQ != null ? numQ.intValue() : 0), Integer.valueOf(i11), cVar2.s(), null, tagBean.getGenreListText(), 16514);
                return Unit.a;
            case 5:
                com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar = (com.newleaf.app.android.victor.hall.discover.viewmodel.d) this.b;
                HallBookBean hallBookBean = (HallBookBean) this.c;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = (BaseRecyclerViewRootViewHolder) this.d;
                zt2 zt2Var = (zt2) this.e;
                com.newleaf.app.android.victor.report.kissreport.c.Q0(lt8.a, "view_ranking", dVar.a + 1, (hallBookBean == null || (book_id = hallBookBean.getBook_id()) == null) ? "" : book_id, (hallBookBean == null || (ranking_period2 = hallBookBean.getRanking_period()) == null) ? -1 : ranking_period2.intValue(), null, 112);
                int i12 = FilterRankingBookActivity.G;
                Context context6 = baseRecyclerViewRootViewHolder2.itemView.getContext();
                context6.getClass();
                p57.k(context6, null, dVar.c, dVar.f3481i, dVar.d, 2, zt2Var.a.n, (hallBookBean == null || (ranking_period = hallBookBean.getRanking_period()) == null) ? -1 : ranking_period.intValue(), hallBookBean != null ? hallBookBean.getRanking_rule() : 0, null, null, 1538);
                return Unit.a;
            case 6:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) this.b;
                HallBookBean hallBookBean2 = (HallBookBean) this.c;
                PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) this.d;
                String str3 = (String) this.e;
                a aVar = forYouNewFragment.k;
                if (aVar != null) {
                    aVar.k("ForYouNewFragment.feedBackAction");
                }
                com.newleaf.app.android.victor.report.kissreport.c.E(lt8.a, "entry_click", "for_you", "main_play_scene", hallBookBean2 != null ? hallBookBean2.getBook_id() : null, hallBookBean2 != null ? hallBookBean2.getChapter_id() : null, hallBookBean2 != null ? hallBookBean2.getSerial_number() : -1, 0, null, 10001, 704);
                gc1.m(playerMoreDialog.requireActivity().getSupportFragmentManager(), new NegativeFeedBackBookInfo(hallBookBean2 != null ? hallBookBean2.getBook_id() : null, hallBookBean2 != null ? hallBookBean2.getBook_type() : 0, hallBookBean2 != null ? hallBookBean2.getBookGenre() : 0, hallBookBean2 != null ? hallBookBean2.getBookSource() : 0, hallBookBean2 != null ? hallBookBean2.getBook_title() : null, hallBookBean2 != null ? hallBookBean2.getBook_pic() : null, "for_you", "main_play_scene", 10001, 0, null, hallBookBean2 != null ? hallBookBean2.getChapter_id() : null, hallBookBean2 != null ? hallBookBean2.getSerial_number() : -1, 1536, null), new h63(playerMoreDialog, forYouNewFragment, str3), new iw3(forYouNewFragment, i2));
                return Unit.a;
            case 7:
                HistoryNewFragment historyNewFragment = (HistoryNewFragment) this.b;
                LibraryBookBean libraryBookBean = (LibraryBookBean) this.c;
                ib5 ib5Var = (ib5) this.d;
                String str4 = (String) this.e;
                if (Intrinsics.b(((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).f2116h.getValue(), Boolean.TRUE)) {
                    ImageView imageView = ib5Var.t;
                    imageView.getClass();
                    libraryBookBean.setCheck(!libraryBookBean.isCheck());
                    if (libraryBookBean.isCheck()) {
                        ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).f2117i.add(libraryBookBean);
                    } else {
                        ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).f2117i.remove(libraryBookBean);
                    }
                    int size = ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).f2117i.size();
                    int size2 = ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).g.size();
                    DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                    if (size == size2) {
                        if (deleteHistoryView != null) {
                            deleteHistoryView.setSelectAll(true);
                        }
                    } else if (deleteHistoryView != null) {
                        deleteHistoryView.setSelectAll(false);
                    }
                    HistoryNewFragment.y(libraryBookBean, imageView);
                    DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                    if (deleteHistoryView2 != null) {
                        deleteHistoryView2.setDeleteCount(((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).f2117i.size());
                    }
                } else {
                    if (ji1.t()) {
                        return Unit.a;
                    }
                    com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                    String book_id3 = libraryBookBean.getBook_id();
                    String str5 = historyNewFragment.f2101h;
                    int i13 = ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).s;
                    String t_book_id2 = libraryBookBean.getT_book_id();
                    boolean z = libraryBookBean.getBook_type() == 2;
                    BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                    com.newleaf.app.android.victor.report.kissreport.c.j(cVar3, "library_play_history", book_id3, str5, null, i13, 0, t_book_id2, null, str4, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, null, null, null, 0, 0, null, 129192);
                    Context context7 = historyNewFragment.getContext();
                    if (context7 != null) {
                        com.newleaf.app.android.victor.common.a.f(context7, libraryBookBean.getBook_id(), libraryBookBean.getBook_type(), libraryBookBean.getRead_chapter_id(), libraryBookBean.getStartPlayPosition(), "library_play_history", false, ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).s, str4, libraryBookBean.getStart_play(), null, null, libraryBookBean.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean.getStartPlayPosition() != null, false, 402635088);
                    }
                    libraryBookBean.setStartPlayPosition(null);
                }
                return Unit.a;
            case 8:
                InteractNewPlayerPanelView interactNewPlayerPanelView = (InteractNewPlayerPanelView) this.b;
                f15 f15Var = (f15) this.c;
                RecyclerView recyclerView2 = (RecyclerView) this.d;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                int i14 = InteractNewPlayerPanelView.k;
                interactNewPlayerPanelView.f("notification_click");
                int jumpType2 = f15Var.a.getJumpType();
                if (jumpType2 == 1) {
                    int i15 = EarnRewardsActivity.H;
                    Context context8 = recyclerView2.getContext();
                    context8.getClass();
                    mf9.p((AppCompatActivity) context8, "player", 12);
                } else if (jumpType2 == 2) {
                    InteractEntity interactEntity = aVar2.s;
                    if (interactEntity != null) {
                        Context context9 = recyclerView2.getContext();
                        context9.getClass();
                        ql4.E((AppCompatActivity) context9, "player", interactEntity.getT_book_id(), interactEntity.getBook_id(), interactEntity.getChapter_id(), Integer.valueOf(interactEntity.getSerial_number()), 111, aVar2.w, interactEntity.getReport(), aVar2.R.getPay_mode(), "interact", VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                        lt8.a.j1("appEntry_click", "unlock_panel", null);
                    }
                } else if (jumpType2 == 3 && (episodeEntity = interactNewPlayerPanelView.getEpisodeEntity()) != null) {
                    interactNewPlayerPanelView.h(episodeEntity);
                }
                return Unit.a;
            case 9:
                InteractPlayletEntity interactPlayletEntity = (InteractPlayletEntity) this.b;
                Cast cast = (Cast) this.c;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar3 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.d;
                y25 y25Var = (y25) this.e;
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String book_id4 = interactPlayletEntity.getBook_id();
                String actor_id = cast.getActor_id();
                String str6 = actor_id == null ? "" : actor_id;
                String actor_name = cast.getActor_name();
                com.newleaf.app.android.victor.report.kissreport.c.J(1, 128, cVar4, "player", "book_intro", book_id4, str6, actor_name == null ? "" : actor_name, "chap_play_scene");
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                InteractPlayletEntity interactPlayletEntity2 = aVar3.r;
                if (interactPlayletEntity2 != null) {
                    interactPlayletEntity2.setCurEpisodeEntity(aVar3.s);
                }
                Context context10 = y25Var.c.d.getContext();
                context10.getClass();
                w supportFragmentManager = ((AppCompatActivity) context10).getSupportFragmentManager();
                supportFragmentManager.getClass();
                String str7 = aVar3.Z;
                String actor_id2 = cast.getActor_id();
                InteractPlayletEntity interactPlayletEntity3 = aVar3.r;
                if (interactPlayletEntity3 == null || (arrayList = interactPlayletEntity3.getCast()) == null) {
                    arrayList = new ArrayList<>();
                }
                y25Var.e = mq5.W(supportFragmentManager, str7, "chap_play_scene", "player", actor_id2, arrayList, aVar3.r, 1, aVar3.W, new x25(y25Var, i3));
                return Unit.a;
            case 10:
                InteractPlayletEntity interactPlayletEntity4 = (InteractPlayletEntity) this.b;
                TagBean tagBean2 = (TagBean) this.c;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar4 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.d;
                y25 y25Var2 = (y25) this.e;
                com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                String book_id5 = interactPlayletEntity4.getBook_id();
                String tagId2 = tagBean2.getTagId();
                String str8 = tagId2 == null ? "" : tagId2;
                String tagName2 = tagBean2.getTagName();
                com.newleaf.app.android.victor.report.kissreport.c.a1(cVar5, "player", "book_intro", book_id5, str8, tagName2 == null ? "" : tagName2, 1, null, "chap_play_scene", 64);
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                InteractPlayletEntity interactPlayletEntity5 = aVar4.r;
                if (interactPlayletEntity5 != null) {
                    interactPlayletEntity5.setCurEpisodeEntity(aVar4.s);
                }
                Context context11 = y25Var2.c.d.getContext();
                context11.getClass();
                w supportFragmentManager2 = ((AppCompatActivity) context11).getSupportFragmentManager();
                supportFragmentManager2.getClass();
                n39.H(supportFragmentManager2, aVar4.Z, "chap_play_scene", "player", tagBean2, aVar4.r, 5, 2, new uo4(15));
                return Unit.a;
            case 11:
                HallBookBean hallBookBean3 = (HallBookBean) this.b;
                rn5 rn5Var = (rn5) this.c;
                QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) this.d;
                LandingPageActivity landingPageActivity = (LandingPageActivity) this.e;
                com.newleaf.app.android.victor.common.a.f(landingPageActivity, hallBookBean3.getBook_id(), hallBookBean3.getBook_type(), null, null, "landing_page", false, 10006, ji1.j(-1, 10006, rn5Var.getPosition(holder) + 1), hallBookBean3.getStart_play(), null, null, hallBookBean3.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852828);
                com.newleaf.app.android.victor.report.kissreport.c cVar6 = lt8.a;
                com.newleaf.app.android.victor.report.kissreport.c.j(cVar6, "landing_page", hallBookBean3.getBook_id(), null, null, 10006, 0, hallBookBean3.getT_book_id(), null, ji1.j(-1, 10006, rn5Var.getPosition(holder) + 1), false, null, null, null, null, 0, 0, null, 130732);
                String book_id6 = hallBookBean3.getBook_id();
                LandingPageInfo landingPageInfo = landingPageActivity.F;
                cVar6.k0(landingPageInfo != null ? Integer.valueOf(landingPageInfo.getEpisode_source()) : null, "story_click", book_id6);
                landingPageActivity.finish();
                return Unit.a;
            case 12:
                return LegacyShowUseCase.showCompleted$lambda$12((Listeners) this.b, (String) this.c, (ShowStatus) this.d, (LegacyShowUseCase) this.e);
            case 13:
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) this.b;
                vt6 vt6Var = (vt6) this.c;
                wt6 wt6Var = (wt6) this.d;
                vt6 vt6Var2 = (vt6) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                if (libraryBookBean2.is_preview() == 1 && !libraryBookBean2.getHave_trailer()) {
                    rea.j(vt6Var.itemView.getContext().getString(R.string.coming_soon));
                    return Unit.a;
                }
                String strJ = ji1.j(1, wt6Var.c, wt6Var.getPosition(vt6Var2) + 1);
                com.newleaf.app.android.victor.report.kissreport.c cVar7 = lt8.a;
                String book_id7 = libraryBookBean2.getBook_id();
                int i16 = wt6Var.c;
                String t_book_id3 = libraryBookBean2.getT_book_id();
                boolean z2 = libraryBookBean2.getBook_type() == 2;
                BookMarkInfo book_mark2 = libraryBookBean2.getBook_mark();
                com.newleaf.app.android.victor.report.kissreport.c.j(cVar7, "library_main", book_id7, null, null, i16, 0, t_book_id3, null, strJ, z2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, null, null, null, 0, 0, null, 129196);
                MyListFragment myListFragment = wt6Var.a;
                if (myListFragment == null) {
                    myListFragment = null;
                }
                if (myListFragment != null && (activity = myListFragment.getActivity()) != null) {
                    com.newleaf.app.android.victor.common.a.f(activity, libraryBookBean2.getBook_id(), libraryBookBean2.getBook_type(), libraryBookBean2.getRead_chapter_id(), libraryBookBean2.getStartPlayPosition(), "library_main", false, wt6Var.c, strJ, libraryBookBean2.getStart_play(), null, null, libraryBookBean2.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean2.getStartPlayPosition() != null, false, 402635088);
                    libraryBookBean2.setStartPlayPosition(null);
                }
                return Unit.a;
            case 14:
                LibraryBookBean libraryBookBean3 = (LibraryBookBean) this.b;
                l37 l37Var = (l37) this.c;
                m37 m37Var = (m37) this.d;
                l37 l37Var2 = (l37) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                if (libraryBookBean3.is_preview() == 1 && !libraryBookBean3.getHave_trailer()) {
                    rea.j(l37Var.itemView.getContext().getString(R.string.coming_soon));
                    return Unit.a;
                }
                String strJ2 = ji1.j(1, m37Var.c, m37Var.getPosition(l37Var2) + 1);
                com.newleaf.app.android.victor.report.kissreport.c cVar8 = lt8.a;
                String book_id8 = libraryBookBean3.getBook_id();
                int i17 = m37Var.c;
                String t_book_id4 = libraryBookBean3.getT_book_id();
                boolean z3 = libraryBookBean3.getBook_type() == 2;
                BookMarkInfo book_mark3 = libraryBookBean3.getBook_mark();
                com.newleaf.app.android.victor.report.kissreport.c.j(cVar8, "library_main", book_id8, null, null, i17, 0, t_book_id4, null, strJ2, z3, book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null, null, null, null, 0, 0, null, 129196);
                FragmentActivity activity2 = m37Var.a.getActivity();
                if (activity2 != null) {
                    com.newleaf.app.android.victor.common.a.f(activity2, libraryBookBean3.getBook_id(), libraryBookBean3.getBook_type(), libraryBookBean3.getRead_chapter_id(), libraryBookBean3.getStartPlayPosition(), "library_main", false, m37Var.c, strJ2, libraryBookBean3.getStart_play(), null, null, libraryBookBean3.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean3.getStartPlayPosition() != null, false, 402635088);
                    libraryBookBean3.setStartPlayPosition(null);
                }
                return Unit.a;
            case 15:
                NewPlayerPanelView newPlayerPanelView = (NewPlayerPanelView) this.b;
                h47 h47Var = (h47) this.c;
                RecyclerView recyclerView3 = (RecyclerView) this.d;
                h hVar = (h) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                int i18 = NewPlayerPanelView.z;
                newPlayerPanelView.v("notification_click");
                int jumpType3 = h47Var.a.getJumpType();
                if (jumpType3 == 1) {
                    int i19 = EarnRewardsActivity.H;
                    Context context12 = recyclerView3.getContext();
                    context12.getClass();
                    mf9.p((AppCompatActivity) context12, "player", 12);
                } else if (jumpType3 == 2) {
                    EpisodeEntity episodeEntity3 = hVar.F;
                    if (episodeEntity3 != null) {
                        Context context13 = recyclerView3.getContext();
                        context13.getClass();
                        ql4.E((AppCompatActivity) context13, "player", episodeEntity3.getT_book_id(), episodeEntity3.getBook_id(), episodeEntity3.getChapter_id(), Integer.valueOf(episodeEntity3.getSerial_number()), 111, hVar.R0, episodeEntity3.getReport(), hVar.l1.getPay_mode(), null, 3072);
                        lt8.a.j1("appEntry_click", "unlock_panel", null);
                    }
                } else if (jumpType3 == 3 && (episodeEntity2 = newPlayerPanelView.getEpisodeEntity()) != null) {
                    newPlayerPanelView.A(episodeEntity2);
                }
                return Unit.a;
            case 16:
                ra7 ra7Var = (ra7) this.b;
                BookChapterEntity bookChapterEntity2 = (BookChapterEntity) this.c;
                pa7 pa7Var = (pa7) this.d;
                RecyclerView recyclerView4 = (RecyclerView) this.e;
                if (ji1.t()) {
                    return Unit.a;
                }
                int i20 = ra7.k;
                ra7Var.d("notification_click", bookChapterEntity2);
                int jumpType4 = pa7Var.a.getJumpType();
                if (jumpType4 == 1) {
                    int i21 = EarnRewardsActivity.H;
                    Context context14 = recyclerView4.getContext();
                    context14.getClass();
                    mf9.p((AppCompatActivity) context14, "novel_reader", 12);
                } else if (jumpType4 == 2) {
                    Context context15 = recyclerView4.getContext();
                    context15.getClass();
                    AppCompatActivity appCompatActivity2 = (AppCompatActivity) context15;
                    String t_book_id5 = bookChapterEntity2.getT_book_id();
                    String book_id9 = bookChapterEntity2.getBook_id();
                    String chapter_id2 = bookChapterEntity2.getChapter_id();
                    Integer numValueOf2 = Integer.valueOf(bookChapterEntity2.getSequence());
                    com.crazymaple.reelshort.novel.read.activity.c cVar9 = ra7Var.e;
                    ql4.E(appCompatActivity2, "player", t_book_id5, book_id9, chapter_id2, numValueOf2, 111, cVar9.l, cVar9.k, cVar9.D.getPay_mode(), null, 3072);
                    lt8.a.j1("appEntry_click", "unlock_panel", null);
                }
                return Unit.a;
            case 17:
                Context context16 = (Context) this.b;
                PushBooksDataType pushBooksDataType = (PushBooksDataType) this.c;
                PushItemBean pushItemBean = (PushItemBean) this.d;
                xc8 xc8Var = (xc8) this.e;
                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                try {
                    if (!dd8.k(context16)) {
                        dd8.e = false;
                        return Unit.a;
                    }
                    PushBooksCache pushBooksCacheE = dd8.e(pushBooksDataType);
                    List<PushBooksItem> books = pushBooksCacheE != null ? pushBooksCacheE.getBooks() : null;
                    if (books != null && !books.isEmpty()) {
                        i3 = 0;
                    }
                    List<PushBooksItem> listF = i3 != 0 ? dd8.f(pushBooksDataType) : pushBooksCacheE.getBooks();
                    if (listF != null && (pushBooksItem = (PushBooksItem) CollectionsKt.firstOrNull(listF)) != null) {
                        String title = pushItemBean.getTitle();
                        String bookTitle = (title == null || title.length() == 0) ? pushBooksItem.getBookTitle() : pushItemBean.getTitle();
                        String content = pushItemBean.getContent();
                        String shareText = (content == null || content.length() == 0) ? pushBooksItem.getShareText() : pushItemBean.getContent();
                        String image = pushItemBean.getImage();
                        if (dd8.m(context16, xc8.a(xc8Var, PushItemBean.copy$default(pushItemBean, null, bookTitle, shareText, 0, (image == null || image.length() == 0) ? pushBooksItem.getBookPic() : pushItemBean.getImage(), null, null, 0, null, null, 1, pushBooksItem.getId(), Integer.valueOf(pushBooksItem.getBookType()), null, null, null, null, null, null, null, 0, 0, null, 0, 0, 0, null, null, null, null, null, null, null, null, 0, null, null, null, 0, 0, 0, pushBooksItem.getReportInfo(), null, null, null, null, 0, null, 0, 0, null, null, null, null, null, null, null, null, -7191, 67108351, null)))) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : listF) {
                                if (!Intrinsics.b((PushBooksItem) obj, pushBooksItem)) {
                                    arrayList2.add(obj);
                                }
                            }
                            dd8.p(pushBooksDataType, arrayList2, pushBooksCacheE != null ? pushBooksCacheE.getDate() : null);
                        } else if (i3 != 0) {
                            dd8.p(pushBooksDataType, listF, null);
                        }
                    }
                    dd8.e = false;
                    return Unit.a;
                } catch (Exception e) {
                    yz0.n(e, "getPushBook error : ", "PushManager");
                    dd8.e = false;
                }
                break;
            case 18:
                QuickMultiTypeViewHolder.Holder holder2 = (QuickMultiTypeViewHolder.Holder) this.b;
                RechargeMethodV2Dialog rechargeMethodV2Dialog = (RechargeMethodV2Dialog) this.c;
                eo8 eo8Var = (eo8) this.d;
                PurchaseItem purchaseItem = (PurchaseItem) this.e;
                int bindingAdapterPosition = holder2.getBindingAdapterPosition();
                int i22 = rechargeMethodV2Dialog.s;
                if (bindingAdapterPosition != i22 && bindingAdapterPosition >= 0) {
                    rechargeMethodV2Dialog.s = bindingAdapterPosition;
                    if (i22 >= 0 && i22 < rechargeMethodV2Dialog.m.size() && (adapter = eo8Var.getAdapter()) != null) {
                        adapter.notifyItemChanged(i22);
                    }
                    MultiTypeAdapter adapter2 = eo8Var.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(bindingAdapterPosition);
                    }
                    rechargeMethodV2Dialog.O();
                    WebPayConfig webPayConfig = rechargeMethodV2Dialog.f2162i;
                    if (webPayConfig != null && (reportConfig = webPayConfig.getReportConfig()) != null) {
                        com.newleaf.app.android.victor.report.kissreport.c cVar10 = lt8.a;
                        String sceneName = reportConfig.getSceneName();
                        String pageName = reportConfig.getPageName();
                        String orderSrc = reportConfig.getOrderSrc();
                        String bookId = reportConfig.getBookId();
                        String chapterId = reportConfig.getChapterId();
                        Integer chapterOrderId = reportConfig.getChapterOrderId();
                        String tBookId = reportConfig.getTBookId();
                        String clipId = reportConfig.getClipId();
                        String clickClipId = reportConfig.getClickClipId();
                        String playTraceId = reportConfig.getPlayTraceId();
                        int report_channel = purchaseItem.getReport_channel();
                        ShowPayMethodBean showPayMethodBean = rechargeMethodV2Dialog.o;
                        PayPromotionItem payPromotionItemY = rechargeMethodV2Dialog.y(purchaseItem);
                        com.newleaf.app.android.victor.report.kissreport.c.y0(cVar10, "choose_click", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, report_channel, showPayMethodBean, payPromotionItemY != null ? cd1.k(payPromotionItemY) : EmptyList.INSTANCE, 98304);
                    }
                }
                return Unit.a;
            case 19:
                return a();
            case 20:
                TextView textView = (TextView) this.b;
                XSlidingTabLayout3 xSlidingTabLayout3 = (XSlidingTabLayout3) this.c;
                ImageView imageView2 = (ImageView) this.d;
                ImageView imageView3 = (ImageView) this.e;
                int i23 = XSlidingTabLayout3.d0;
                textView.setVisibility(8);
                XSlidingTabLayout3.g(imageView3, imageView2);
                if (!xSlidingTabLayout3.isLaidOut() || xSlidingTabLayout3.isLayoutRequested()) {
                    xSlidingTabLayout3.addOnLayoutChangeListener(new qh(xSlidingTabLayout3, 18));
                } else {
                    xSlidingTabLayout3.e();
                }
                return Unit.a;
            default:
                ((n) this.b).a((Context) this.c, (String) this.d, (String) this.e);
                return null;
        }
    }
}
