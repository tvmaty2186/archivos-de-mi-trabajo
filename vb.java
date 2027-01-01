package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.f;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.profile.myprops.PropsDetail;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vb(int i2, Object obj, Object obj2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        Object next;
        Object obj;
        Object next2;
        String bookId;
        EpisodeEntity episodeEntity;
        int i2 = this.a;
        int i3 = 4;
        int i4 = 0;
        int i5 = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                ActorSeriesFragment actorSeriesFragment = (ActorSeriesFragment) obj3;
                HallBookBean hallBookBean = (HallBookBean) obj2;
                actorSeriesFragment.w().f1902h.setValue(hallBookBean.getBook_id());
                String strL = ji1.l("-1", "-1", "-1", 1, "-1", false, actorSeriesFragment.k, i5 + 1);
                c cVar = lt8.a;
                String str = actorSeriesFragment.w().l;
                String str2 = str == null ? "" : str;
                String book_id = hallBookBean.getBook_id();
                int i6 = actorSeriesFragment.k;
                String t_book_id = hallBookBean.getT_book_id();
                boolean z2 = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                c.j(cVar, "actor_info", book_id, str2, "main_scene", i6, 0, t_book_id, null, strL, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, 0, 0, null, 127104);
                FragmentActivity activity = actorSeriesFragment.getActivity();
                if (activity != null) {
                    a.f(activity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "actor_info", false, actorSeriesFragment.k, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852568);
                }
                hallBookBean.setNewBookMark(0);
                return Unit.a;
            case 1:
                nn4 nn4Var = (nn4) obj2;
                Function2 function2 = ((CatalogView) obj3).f2241h;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i5), Boolean.valueOf(nn4Var.getIs_Playing()));
                }
                return Unit.a;
            case 2:
                BookCatalog bookCatalog = (BookCatalog) obj2;
                Function2 function3 = ((lf1) obj3).b;
                if (function3 != null) {
                    function3.invoke(Integer.valueOf(i5), bookCatalog);
                }
                return Unit.a;
            case 3:
                nh1 nh1Var = (nh1) obj3;
                HallBookBean hallBookBean2 = (HallBookBean) obj2;
                int i7 = nh1Var.e;
                if (i7 == 0) {
                    i7 = 20004;
                }
                String strJ = ji1.j(-1, i7, i5 + 1);
                if (hallBookBean2.getHave_trailer()) {
                    chb chbVar = nh1Var.d;
                    int i8 = nh1Var.e;
                    chbVar.invoke(hallBookBean2, Integer.valueOf(i8 != 0 ? i8 : 20004), strJ);
                } else {
                    nh1Var.c.invoke(hallBookBean2, strJ);
                }
                return Unit.a;
            case 4:
                String str3 = (String) obj3;
                ca3 ca3Var = (ca3) obj2;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i5];
                for (int i9 = 0; i9 < i5; i9++) {
                    StringBuilder sbM = do3.m(str3, '.');
                    sbM.append(ca3Var.e[i9]);
                    serialDescriptorArr[i9] = w34.j(sbM.toString(), pz9.u, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
            case 5:
                int i10 = FilterTagBookActivity.H;
                ((FilterTagBookActivity) obj3).K((HallBookBean) obj2, i5);
                return Unit.a;
            case 6:
                return GoogleMobileAdsInitializer.startInitialization$initializeMobileAds$lambda$1(i5, (Context) obj3, (zi1) obj2);
            case 7:
                PropsDetail propsDetail = (PropsDetail) obj3;
                FragmentActivity fragmentActivity = (FragmentActivity) obj2;
                int type = propsDetail.getType();
                if (type == 1) {
                    int i11 = InteractiveListActivity.G;
                    Intent intent = new Intent(fragmentActivity, (Class<?>) InteractiveListActivity.class);
                    intent.putExtra("_pre_page_name", "props_management");
                    fragmentActivity.startActivity(intent);
                    lt8.a.u0(i5 + 1, propsDetail.getNum(), propsDetail.getExpireTime(), "click", "interactive_card");
                } else if (type == 3) {
                    int i12 = EpisodeVoteActivity.E;
                    sa2.G(fragmentActivity, new ks6(propsDetail, i3));
                    lt8.a.u0(i5 + 1, propsDetail.getNum(), propsDetail.getExpireTime(), "click", "story_vote");
                }
                return Unit.a;
            case 8:
                t17 t17Var = (t17) obj3;
                HallBookBean hallBookBean3 = (HallBookBean) obj2;
                d dVar = t17Var.b;
                MovePlayer movePlayer = MovePlayer.MOVE_TO;
                dVar.getClass();
                ObservableArrayList observableArrayList = dVar.k;
                movePlayer.getClass();
                zy5 zy5Var = zy5.a;
                zy5Var.f("ForYouNewBookFragment", "startPlayer, position-->" + i5 + ",sid=" + dVar.t);
                ej ejVar = dVar.q;
                if (ejVar == null || !ejVar.v || ejVar.w || i5 != dVar.v) {
                    if (ejVar != null && !ejVar.v) {
                        ejVar.j();
                        zy5Var.f("ForYouNewBookFragment", "startPlayer trigger stopPlay");
                    }
                    dVar.v = i5;
                    ej ejVar2 = dVar.q;
                    if (ejVar2 != null) {
                        SparseArray sparseArray = ejVar2.c;
                        String str4 = (String) sparseArray.get(i5);
                        ejVar2.n = str4;
                        String str5 = ejVar2.o;
                        StringBuilder sbN = dv9.n(i5, "startPlay position=", ",duration=0,u=", str4, ",p=");
                        sbN.append(str5);
                        rv.S("PlayerCore", sbN.toString());
                        ejVar2.v = false;
                        ejVar2.w = false;
                        ejVar2.t = false;
                        ejVar2.g = 0;
                        ejVar2.u = 0L;
                        if (ejVar2.d().getParent() != null) {
                            ViewParent parent = ejVar2.d().getParent();
                            parent.getClass();
                            ((ViewGroup) parent).removeView(ejVar2.d());
                        }
                        t4b t4bVar = ejVar2.x;
                        if (t4bVar != null) {
                            t4bVar.e(ejVar2.d(), i5);
                        }
                        if (Intrinsics.b(ejVar2.k().getCurrentUid(), sparseArray.get(i5))) {
                            rv.C("PlayerCore", "start Play end by resumePlay on the pause video " + ejVar2.n);
                            ejVar2.g();
                        } else {
                            int i13 = aj.$EnumSwitchMapping$1[movePlayer.ordinal()];
                            if (i13 == 1) {
                                ejVar2.k().moveTo((String) sparseArray.get(i5));
                            } else if (i13 == 2) {
                                ejVar2.k().moveToNext();
                            } else if (i13 == 3) {
                                ejVar2.k().moveToPrev();
                            }
                            ij6.x("startPlay end,u=", ejVar2.n, ",p=", ejVar2.o, "PlayerCore");
                        }
                    }
                    ej ejVar3 = dVar.q;
                    if (ejVar3 != null) {
                        z = true;
                        ejVar3.k().setLoop(true);
                    } else {
                        z = true;
                    }
                    dVar.t = System.currentTimeMillis();
                    dVar.s = false;
                    dVar.u = 0L;
                    dVar.o("begin", z);
                    zy5Var.f("ForYouNewBookFragment", "startPlayer=su,sid=" + dVar.t);
                } else {
                    dVar.r = false;
                    dVar.p(true);
                    zy5Var.f("ForYouNewBookFragment", "startPlayer trigger resumePlay position-->" + i5);
                }
                if (i5 == 0) {
                    t17Var.getAdapter().notifyItemRangeChanged(1, observableArrayList.size() - 1, "Reset");
                } else if (i5 == observableArrayList.size() - 1) {
                    t17Var.getAdapter().notifyItemRangeChanged(0, observableArrayList.size() - 1, "Reset");
                } else {
                    t17Var.getAdapter().notifyItemRangeChanged(0, i5, "Reset");
                    t17Var.getAdapter().notifyItemRangeChanged(i5 + 1, observableArrayList.size() - i5, "Reset");
                }
                String book_id2 = hallBookBean3.getBook_id();
                Lazy lazy = qy9.a;
                if (book_id2 == null) {
                    book_id2 = "";
                }
                String chapter_id = hallBookBean3.getChapter_id();
                d.r(hallBookBean3.getSerial_number(), "trailer_play", book_id2, chapter_id != null ? chapter_id : "");
                return Unit.a;
            case 9:
                BookCatalog bookCatalog2 = (BookCatalog) obj2;
                Function2 function4 = ((o97) obj3).b;
                if (function4 != null) {
                    function4.invoke(Integer.valueOf(i5), bookCatalog2);
                }
                return Unit.a;
            case 10:
                PlayerAudioDialog playerAudioDialog = (PlayerAudioDialog) obj2;
                rv.C("VideoPlay", "onClick   mCurOption=" + i5);
                if (((Integer) obj3).intValue() != i5) {
                    Iterator it = f.f2233h.entrySet().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Number) ((Map.Entry) next).getValue()).intValue() != i5);
                    Map.Entry entry = (Map.Entry) next;
                    obj = entry != null ? (String) entry.getKey() : null;
                    playerAudioDialog.y(obj != null ? obj : "");
                    playerAudioDialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            case 11:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) obj2;
                int i14 = PlayerContainerView2.m0;
                c cVar2 = lt8.a;
                String json = qc4.a.toJson((LinkedHashMap) obj3);
                Context context = playerContainerView2.getContext();
                context.getClass();
                cVar2.h0(u8b.e((Activity) context), "confirm", "history_toast", "chap_play_scene", "player", json);
                LiveEventBus.get("catalogue_select").post(Integer.valueOf(i5));
                playerContainerView2.Y();
                return Unit.a;
            case 12:
                PlayerSubtitleDialog playerSubtitleDialog = (PlayerSubtitleDialog) obj2;
                rv.C("VideoPlay", "onClick   mCurOption=" + i5);
                if (((Integer) obj3).intValue() != i5) {
                    Iterator it2 = f.f2233h.entrySet().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((Number) ((Map.Entry) next2).getValue()).intValue() != i5);
                    Map.Entry entry2 = (Map.Entry) next2;
                    obj = entry2 != null ? (String) entry2.getKey() : null;
                    playerSubtitleDialog.z(obj != null ? obj : "");
                    playerSubtitleDialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            case 13:
                wz7 wz7Var = (wz7) obj3;
                TagBean tagBean = (TagBean) obj2;
                PlayingDetailFragment playingDetailFragment = wz7Var.a;
                k kVar = wz7Var.b;
                if (playingDetailFragment == null) {
                    playingDetailFragment = null;
                }
                if (playingDetailFragment != null) {
                    c cVar3 = lt8.a;
                    String strL2 = kVar.l();
                    String str6 = kVar.f2036h;
                    sp4 sp4Var = kVar.l;
                    String str7 = (sp4Var == null || (bookId = sp4Var.getBookId()) == null) ? "" : bookId;
                    String tagId = tagBean.getTagId();
                    String str8 = tagId == null ? "" : tagId;
                    String tagName = tagBean.getTagName();
                    cVar3.Z0(str6, "story_detail", str7, str8, tagName == null ? "" : tagName, 1, Integer.valueOf(i5 + 1), strL2);
                    playingDetailFragment.f1994i = true;
                    w childFragmentManager = playingDetailFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    String str9 = kVar.g;
                    String strL3 = kVar.l();
                    sp4 sp4Var2 = kVar.l;
                    n39.H(childFragmentManager, str9, strL3, "story_detail", tagBean, sp4Var2, 6, sp4Var2 != null ? Integer.valueOf(sp4Var2.getBook_type()) : null, new uz7(playingDetailFragment, i4));
                }
                return Unit.a;
            case 14:
                so8 so8Var = (so8) obj3;
                HallBookBean hallBookBean4 = (HallBookBean) obj2;
                int i15 = so8Var.d;
                if (i15 == 0) {
                    i15 = 20003;
                }
                String strJ2 = ji1.j(-1, i15, i5 + 1);
                chb chbVar2 = so8Var.c;
                int i16 = so8Var.d;
                chbVar2.invoke(hallBookBean4, Integer.valueOf(i16 != 0 ? i16 : 20003), strJ2);
                return Unit.a;
            case 15:
                return ((Regex) obj3).find((CharSequence) obj2, i5);
            case 16:
                SeeAllActivity.K((SeeAllActivity) obj3, (HallBookBean) obj2, i5);
                return Unit.a;
            case 17:
                TagRecommendFragment tagRecommendFragment = (TagRecommendFragment) obj3;
                HallBookBean hallBookBean5 = (HallBookBean) obj2;
                tagRecommendFragment.w().f3972h.setValue(hallBookBean5.getBook_id());
                tagRecommendFragment.w();
                String strL4 = ji1.l("-1", "-1", "-1", 1, "-1", true, tagRecommendFragment.l, i5 + 1);
                String str10 = tagRecommendFragment.k;
                EpisodeEntity episodeEntity2 = tagRecommendFragment.w().j;
                if (episodeEntity2 != null) {
                    c.X0(lt8.a, "play_click", hallBookBean5.getBook_id(), episodeEntity2.getBook_id(), episodeEntity2.getChapter_id(), episodeEntity2.getSerial_number(), 4, 1, null, null, null, tagRecommendFragment.w().k, hallBookBean5.getReport(), str10, 896);
                }
                c cVar4 = lt8.a;
                String book_id3 = hallBookBean5.getBook_id();
                int i17 = tagRecommendFragment.l;
                String t_book_id2 = hallBookBean5.getT_book_id();
                boolean z3 = hallBookBean5.getBook_type() == 2;
                BookMarkInfo book_mark2 = hallBookBean5.getBook_mark();
                c.j(cVar4, "player", book_id3, "player", "chap_play_scene", i17, 0, t_book_id2, null, strL4, z3, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, hallBookBean5.getReport(), null, null, 0, 0, null, 127104);
                if (hallBookBean5.getBook_type() == 2 || (((episodeEntity = tagRecommendFragment.w().j) != null && episodeEntity.getBook_type() == 2) || hallBookBean5.getBook_type() == 3 || hallBookBean5.getBook_type() == 4)) {
                    FragmentActivity activity2 = tagRecommendFragment.getActivity();
                    if (activity2 != null) {
                        a.f(activity2, hallBookBean5.getBook_id(), hallBookBean5.getBook_type(), "", null, "player", false, tagRecommendFragment.l, strL4, hallBookBean5.getStart_play(), null, null, hallBookBean5.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852568);
                    }
                } else {
                    LiveEventBus.get("book_switch").post(new SwitchBookBean(hallBookBean5.getBook_id(), hallBookBean5.getStart_play(), 0L, tagRecommendFragment.l, strL4, hallBookBean5.getReport(), 4, null));
                }
                hallBookBean5.setNewBookMark(0);
                return Unit.a;
            case 18:
                ((Function2) obj3).invoke(Integer.valueOf(i5), (TagBean) obj2);
                return Unit.a;
            default:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj3;
                VipListViewV4 vipListViewV4 = (VipListViewV4) obj2;
                if (vipSkuDetail.getIs_select() == 0) {
                    ObservableArrayList observableArrayList2 = vipListViewV4.a;
                    int size = observableArrayList2.size();
                    int i18 = 0;
                    while (i18 < size) {
                        T t = observableArrayList2.get(i18);
                        i18++;
                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) t;
                        vipSkuDetail2.set_select(vipSkuDetail2 == vipSkuDetail ? 1 : 0);
                    }
                    q adapter = vipListViewV4.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemRangeChanged(0, observableArrayList2.size());
                    }
                    vipListViewV4.scrollToPosition(i5);
                    vipListViewV4.setSelectedVipItem(vipSkuDetail);
                    Function1 function1 = vipListViewV4.c;
                    if (function1 != null) {
                        function1.invoke(vipSkuDetail);
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ vb(Object obj, int i2, Object obj2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
        this.d = obj2;
    }

    public /* synthetic */ vb(Object obj, Object obj2, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
    }
}
