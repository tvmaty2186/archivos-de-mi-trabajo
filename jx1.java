package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.sqlite.db.framework.a;
import com.appsflyer.AppsFlyerProperties;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverWebFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.h;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.view.ForYouGuideView;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.notification.FcmCustomPushWorker;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RetainRewardBean;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.dialog.HDExperienceBottomHintDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.newleaf.app.android.victor.view.floatview.EarnRewardGuideFloatView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jx1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0346  */
    /* JADX WARN: Code duplicated, block: B:176:0x0357  */
    /* JADX WARN: Code duplicated, block: B:178:0x035c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0363  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:188:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:238:0x0475  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [androidx.fragment.app.Fragment, com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.newleaf.app.android.victor.hall.bean.BookSortInfo] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r18v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v59, types: [com.newleaf.app.android.victor.player.bean.PlayletEntity] */
    /* JADX WARN: Type inference failed for: r1v60, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [int] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v54 */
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
        List list;
        ArrayList<FilterTagInfo> list2;
        String str;
        Integer intOrNull;
        EpisodeEntity episodeEntity;
        qr5 lifecycle;
        RetainRewardBean exitRetainReward;
        RecommendBook book;
        RetainRewardBean exitRetainReward2;
        RetainRewardBean exitRetainReward3;
        RecommendBook book2;
        String book_id;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Integer intOrNull6;
        Integer intOrNull7;
        Integer intOrNull8;
        Object string;
        Object obj;
        Integer num;
        Integer num2;
        PushChannel pushChannelB;
        int iIntValue;
        String json;
        int i2;
        String t_book_id;
        String chapter_id;
        String book_id2;
        a aVar;
        int i3 = this.a;
        boolean z = false;
        reward_num = 0;
        int reward_num = 0;
        int i4 = 1;
        String string2 = null;
        Unit unit = null;
        wo2Var = null;
        wo2 wo2Var = null;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                CurVoteCountView curVoteCountView = (CurVoteCountView) obj2;
                int i5 = CurVoteCountView.v;
                c cVar = lt8.a;
                p57.p("get_vip_click", "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                Activity activityD = os6.a.d();
                AppCompatActivity appCompatActivity = activityD instanceof AppCompatActivity ? (AppCompatActivity) activityD : null;
                if (appCompatActivity != null) {
                    com.newleaf.app.android.victor.dialog.vip.a.a(appCompatActivity, "story_vote_fast_pay", cVar.a, "main_scene", new op0(curVoteCountView, 23));
                }
                return Unit.a;
            case 1:
                w42 w42Var = (w42) obj2;
                Activity activityD2 = os6.a.d();
                activityD2.getClass();
                String book_id3 = w42Var.m.getBook_id();
                Integer book_type = w42Var.m.getBook_type();
                int iIntValue2 = book_type != null ? book_type.intValue() : 1;
                String chapter_id2 = w42Var.m.getChapter_id();
                c cVar2 = lt8.a;
                com.newleaf.app.android.victor.common.a.f(activityD2, book_id3, iIntValue2, chapter_id2, null, cVar2.a, true, 90009, w42Var.p, null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870168);
                w42Var.q = true;
                c.i0(cVar2, "confirm", "goto_story", "main_scene", cVar2.a, qc4.a.toJson(w42Var.m), 32);
                String str2 = cVar2.a;
                String book_id4 = w42Var.m.getBook_id();
                String t_book_id2 = w42Var.m.getT_book_id();
                String str3 = w42Var.p;
                Integer book_type2 = w42Var.m.getBook_type();
                c.j(cVar2, str2, book_id4, null, null, 90009, 0, t_book_id2, null, str3, book_type2 != null && book_type2.intValue() == 2, null, null, null, null, 0, 0, null, 130188);
                w42Var.r(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                b.I.G();
                w42Var.dismiss();
                return Unit.a;
            case 2:
                x42 x42Var = (x42) obj2;
                Activity activityD3 = os6.a.d();
                activityD3.getClass();
                String book_id5 = x42Var.l.getBook_id();
                Integer book_type3 = x42Var.l.getBook_type();
                int iIntValue3 = book_type3 != null ? book_type3.intValue() : 1;
                String chapter_id3 = x42Var.l.getChapter_id();
                c cVar3 = lt8.a;
                com.newleaf.app.android.victor.common.a.f(activityD3, book_id5, iIntValue3, chapter_id3, null, cVar3.a, true, 90012, x42Var.o, null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870168);
                x42Var.p = true;
                c.i0(cVar3, "confirm", "goto_story_v2", "chap_play_scene", cVar3.a, qc4.a.toJson(x42Var.l), 32);
                String str4 = cVar3.a;
                String book_id6 = x42Var.l.getBook_id();
                String t_book_id3 = x42Var.l.getT_book_id();
                String str5 = x42Var.o;
                Integer book_type4 = x42Var.l.getBook_type();
                c.j(cVar3, str4, book_id6, null, null, 90012, 0, t_book_id3, null, str5, book_type4 != null && book_type4.intValue() == 2, null, null, null, null, 0, 0, null, 130188);
                x42Var.r(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                b.I.G();
                x42Var.dismiss();
                return Unit.a;
            case 3:
                wd2 wd2Var = (wd2) obj2;
                wd2Var.j = true;
                wd2Var.f4483h.invoke("confirm_click");
                wd2Var.dismiss();
                return Unit.a;
            case 4:
                pe2 pe2Var = ((DeleteLibraryView2) obj2).t;
                if (pe2Var != null) {
                    MyListEditView myListEditView = (MyListEditView) ((du4) pe2Var).a;
                    d viewModel = myListEditView.getViewModel();
                    ArrayList arrayList = viewModel != null ? viewModel.f2122h : null;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        Context context = myListEditView.getContext();
                        context.getClass();
                        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
                        if (activityB != null) {
                            ar5 ar5Var = new ar5(activityB);
                            ar5Var.l = ji1.o(R.string.library_delete_dialog_tips1);
                            ar5Var.k = ji1.o(R.string.cancel);
                            ar5Var.j = ji1.o(R.string.remove);
                            ar5Var.f289h = new si5(myListEditView, 7);
                            ar5Var.show();
                        }
                    }
                }
                return Unit.a;
            case 5:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) obj2;
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l();
                f fVar = bVar.f2034h;
                if (fVar != null && (list = (List) bVar.E.getValue()) != null) {
                    int i6 = fVar.p;
                    List<b21> list3 = list;
                    for (b21 b21Var : list3) {
                        List list4 = b21Var.e;
                        if (b21Var.a) {
                            z11 z11Var = (z11) CollectionsKt.firstOrNull(list4);
                            fVar.p = (z11Var == null || (str = z11Var.b) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? z : intOrNull.intValue();
                            ?? N = fVar.n();
                            int size = N.size();
                            ?? r11 = z;
                            while (r11 < size) {
                                Object obj3 = N.get(r11);
                                int i7 = r11 + 1;
                                ?? r12 = (BookSortInfo) obj3;
                                r12.setSelect(r12.getType() == fVar.p ? i4 : z);
                                r11 = i7;
                            }
                        } else {
                            DiscoverCategoryInfo discoverCategoryInfo = b21Var.b;
                            if (discoverCategoryInfo != null && (list2 = discoverCategoryInfo.getList()) != null) {
                                int size2 = list2.size();
                                ?? r13 = z;
                                while (r13 < size2) {
                                    FilterTagInfo filterTagInfo = list2.get(r13);
                                    int i8 = r13 + 1;
                                    FilterTagInfo filterTagInfo2 = filterTagInfo;
                                    List list5 = list4;
                                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                        Iterator it = list5.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z = false;
                                                break;
                                            }
                                            z11 z11Var2 = (z11) it.next();
                                            if (Intrinsics.b(z11Var2.b, "ID_ALL") ? filterTagInfo2.isAll() : !filterTagInfo2.isAll() && Intrinsics.b(filterTagInfo2.getId(), z11Var2.b)) {
                                                z = true;
                                                break;
                                            }
                                        }
                                    }
                                    filterTagInfo2.setSelect(z);
                                    z = false;
                                    r13 = i8;
                                }
                            }
                        }
                        z = false;
                        i4 = 1;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (!((b21) obj4).a) {
                            arrayList2.add(obj4);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList2.get(i9);
                        i9++;
                        DiscoverCategoryInfo discoverCategoryInfo2 = ((b21) obj5).b;
                        if (discoverCategoryInfo2 != null) {
                            arrayList3.add(discoverCategoryInfo2);
                        }
                    }
                    fVar.o = new ArrayList(arrayList3);
                    bVar.J(list);
                    ArrayList arrayList4 = fVar.o;
                    int i10 = fVar.p;
                    wo2Var = new wo2(arrayList4, i10, i6 == i10 ? RequestScene.REQUEST_FILTER : RequestScene.REQUEST_SORT);
                }
                if (wo2Var != null) {
                    int i11 = wo2Var.b;
                    List list6 = wo2Var.a;
                    discoverCategoryFragmentV2.J();
                    discoverCategoryFragmentV2.F();
                    com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar2 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l();
                    list6.getClass();
                    if (bVar2.Q.get(new xo2(bVar2.J, i11, com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.A(list6))) != null) {
                        discoverCategoryFragmentV2.M();
                    } else {
                        discoverCategoryFragmentV2.U();
                    }
                    discoverCategoryFragmentV2.S(list6, i11, wo2Var.c);
                }
                return Unit.a;
            case 6:
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d.m((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d) ((DiscoverFilterRankingFragment) obj2).l(), null, 3);
                return Unit.a;
            case 7:
                ((jr2) obj2).k.setValue(UIStatus.STATE_SHOW_DIALOG_LOADING);
                return Unit.a;
            case 8:
                DiscoverWebFragment discoverWebFragment = (DiscoverWebFragment) obj2;
                CharSequence charSequence = (CharSequence) ((h) discoverWebFragment.l()).n.getValue();
                if (charSequence == null || charSequence.length() == 0) {
                    h.k((h) discoverWebFragment.l(), null, 3);
                }
                return Unit.a;
            case 9:
                EarnRewardGuideFloatView earnRewardGuideFloatView = (EarnRewardGuideFloatView) obj2;
                boolean z2 = EarnRewardGuideFloatView.D;
                ViewParent parent = earnRewardGuideFloatView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(earnRewardGuideFloatView);
                }
                EarnRewardGuideFloatView.D = true;
                g gVar = g.a;
                String str6 = g.e() + SubSlotAdStatusManager.SPLIT_S + System.currentTimeMillis();
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.j("earn_reward_manual_close_float_time_record_" + xxa.a.A(), str6);
                Function0 function0 = earnRewardGuideFloatView.C;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 10:
                int i12 = EarnRewardGuideFloatView.EarnRewardGuideFloatChildView.d;
                ((jx1) obj2).invoke();
                return Unit.a;
            case 11:
                ?? r0 = (EpisodeCatalogFragment) obj2;
                ?? r1 = r0.h().E;
                if (r1 != 0 && (episodeEntity = r0.h().F) != null) {
                    ?? r3 = r1.is_collect() == 0 ? 1 : 0;
                    ds5 viewLifecycleOwner = r0.getViewLifecycleOwner();
                    rh1 rh1Var = new rh1();
                    rh1Var.a = r3;
                    rh1Var.b = r1.getBook_id();
                    rh1Var.c = episodeEntity.getChapter_id();
                    rh1Var.d = Integer.valueOf(episodeEntity.getSerial_number());
                    rh1Var.e = "chap_play_scene";
                    rh1Var.f = "player";
                    rh1Var.g = r1.getT_book_id();
                    rh1Var.f4050h = episodeEntity.getVideo_type();
                    rh1Var.f4051i = "chap_list";
                    rh1Var.l = new yr1(r3, i4);
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    yt9 yt9VarC = com.newleaf.app.android.victor.util.c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                    if (viewLifecycleOwner != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
                        lifecycle.a(new m2b(yt9VarC, i4));
                    }
                    r1.set_collect(r3);
                    int collect_count = r1.getCollect_count() + (r3 == 0 ? -1 : 1);
                    r1.setCollect_count(collect_count >= 0 ? collect_count : 0);
                    r0.f2181h = r3;
                    r0.k(r3, r3 ^ 1);
                }
                return Unit.a;
            case 12:
                ((EpisodeVoteActivity) obj2).finish();
                return Unit.a;
            case 13:
                oh ohVar = (oh) obj2;
                return cd1.k(new LinearGradient(ohVar.getBounds().right, ohVar.getBounds().top, (ohVar.getBounds().width() * 0.56f) + ohVar.getBounds().left, ohVar.getBounds().bottom, new int[]{Color.parseColor("#3B180C"), Color.parseColor("#1E0C06"), -16777216}, new float[]{0.0f, 0.36f, 0.6f}, Shader.TileMode.CLAMP));
            case 14:
                ExitRetainRewardDialog exitRetainRewardDialog = (ExitRetainRewardDialog) obj2;
                if (!exitRetainRewardDialog.k) {
                    exitRetainRewardDialog.k = true;
                    exitRetainRewardDialog.dismissAllowingStateLoss();
                    BaseEpisodeEntity baseEpisodeEntity = exitRetainRewardDialog.m;
                    if (baseEpisodeEntity != null) {
                        PlayRetainBean playRetainBean = exitRetainRewardDialog.l;
                        String str7 = (playRetainBean == null || (exitRetainReward3 = playRetainBean.getExitRetainReward()) == null || (book2 = exitRetainReward3.getBook()) == null || (book_id = book2.getBook_id()) == null) ? "" : book_id;
                        String book_id7 = baseEpisodeEntity.getBook_id();
                        String chapter_id4 = baseEpisodeEntity.getChapter_id();
                        int serial_number = baseEpisodeEntity.getSerial_number();
                        PlayRetainBean playRetainBean2 = exitRetainRewardDialog.l;
                        int iA = ExitRetainRewardDialog.A(playRetainBean2 != null ? Integer.valueOf(playRetainBean2.getType()) : null);
                        PlayRetainBean playRetainBean3 = exitRetainRewardDialog.l;
                        if (playRetainBean3 != null && (exitRetainReward2 = playRetainBean3.getExitRetainReward()) != null) {
                            reward_num = exitRetainReward2.getReward_num();
                        }
                        com.newleaf.app.android.victor.player.report.a.a("watch_click", str7, book_id7, chapter_id4, serial_number, iA, reward_num);
                        PlayRetainBean playRetainBean4 = exitRetainRewardDialog.l;
                        if (ExitRetainRewardDialog.A(playRetainBean4 != null ? Integer.valueOf(playRetainBean4.getType()) : null) == 4) {
                            String strJ = ji1.j(1, 40002, 1);
                            PlayRetainBean playRetainBean5 = exitRetainRewardDialog.l;
                            if (playRetainBean5 == null || (exitRetainReward = playRetainBean5.getExitRetainReward()) == null || (book = exitRetainReward.getBook()) == null) {
                                rv.C("ExitRetainRewardDialog", "user coupon without book info");
                            } else {
                                u44 u44Var = exitRetainRewardDialog.f2207h;
                                if (u44Var != null) {
                                    u44Var.invoke(40002, strJ, book);
                                    unit = Unit.a;
                                }
                                if (unit == null) {
                                    rv.C("ExitRetainRewardDialog", "user coupon without book info");
                                }
                            }
                        } else {
                            Function1 function1 = exitRetainRewardDialog.f2208i;
                            if (function1 != null) {
                                PlayRetainBean playRetainBean6 = exitRetainRewardDialog.l;
                                function1.invoke(Integer.valueOf(ExitRetainRewardDialog.A(playRetainBean6 != null ? Integer.valueOf(playRetainBean6.getType()) : null)));
                            }
                        }
                    }
                }
                return Unit.a;
            case 15:
                ExpandTextView2 expandTextView2 = (ExpandTextView2) obj2;
                expandTextView2.collapsed = expandTextView2.f2359i;
                expandTextView2.setText(expandTextView2.m(expandTextView2.j, String.valueOf(expandTextView2.m), expandTextView2.r));
                Function1 function2 = expandTextView2.clickExpandAction;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE);
                }
                return Unit.a;
            case 16:
                FcmCustomPushWorker fcmCustomPushWorker = (FcmCustomPushWorker) obj2;
                Map mapUnmodifiableMap = Collections.unmodifiableMap(fcmCustomPushWorker.b.b.a);
                mapUnmodifiableMap.getClass();
                Bundle bundle = new Bundle();
                for (String str8 : mapUnmodifiableMap.keySet()) {
                    Object obj6 = mapUnmodifiableMap.get(str8);
                    if (obj6 instanceof String) {
                        bundle.putString(str8, (String) obj6);
                    } else if (obj6 instanceof Integer) {
                        bundle.putInt(str8, ((Number) obj6).intValue());
                    } else if (obj6 instanceof Boolean) {
                        bundle.putBoolean(str8, ((Boolean) obj6).booleanValue());
                    } else if (obj6 instanceof Long) {
                        bundle.putLong(str8, ((Number) obj6).longValue());
                    } else if (obj6 instanceof Float) {
                        bundle.putFloat(str8, ((Number) obj6).floatValue());
                    } else if (obj6 instanceof Double) {
                        bundle.putDouble(str8, ((Number) obj6).doubleValue());
                    } else if (obj6 instanceof Short) {
                        bundle.putShort(str8, ((Number) obj6).shortValue());
                    } else if (obj6 instanceof Character) {
                        bundle.putChar(str8, ((Character) obj6).charValue());
                    }
                }
                String string3 = bundle.getString("google.message_id");
                if (string3 == null) {
                    string3 = bundle.getString("message_id");
                }
                String str9 = string3;
                if (str9 != null) {
                    String string4 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                    try {
                        JSONObject jSONObject = new JSONObject(bundle.getString("notification", ""));
                        strOptString2 = jSONObject.optString("title");
                        strOptString2.getClass();
                        try {
                            strOptString3 = jSONObject.optString(TtmlNode.TAG_BODY);
                            strOptString3.getClass();
                            try {
                                strOptString = jSONObject.optString("image");
                                strOptString.getClass();
                                try {
                                    String string5 = bundle.getString("ui_type");
                                    intOrNull2 = string5 != null ? StringsKt.toIntOrNull(string5) : null;
                                    try {
                                        try {
                                            String string6 = bundle.getString("is_resident");
                                            intOrNull3 = string6 != null ? StringsKt.toIntOrNull(string6) : null;
                                            try {
                                                String string7 = bundle.getString("is_call_type");
                                                intOrNull4 = string7 != null ? StringsKt.toIntOrNull(string7) : null;
                                                try {
                                                    String string8 = bundle.getString("tag");
                                                    intOrNull5 = string8 != null ? StringsKt.toIntOrNull(string8) : null;
                                                    try {
                                                        String string9 = bundle.getString("btn_num");
                                                        intOrNull6 = string9 != null ? StringsKt.toIntOrNull(string9) : null;
                                                        try {
                                                            String string10 = bundle.getString("intent_theme");
                                                            intOrNull7 = string10 != null ? StringsKt.toIntOrNull(string10) : null;
                                                            try {
                                                                String string11 = bundle.getString("type");
                                                                intOrNull8 = string11 != null ? StringsKt.toIntOrNull(string11) : null;
                                                                try {
                                                                    string = bundle.getString("btn_content");
                                                                    try {
                                                                        string2 = bundle.getString("btn_content_2");
                                                                        obj = string;
                                                                    } catch (Exception e) {
                                                                        e = e;
                                                                        e.printStackTrace();
                                                                        obj = string;
                                                                    }
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    string = null;
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                intOrNull8 = null;
                                                                string = intOrNull8;
                                                                e.printStackTrace();
                                                                obj = string;
                                                                String str10 = strOptString3;
                                                                String str11 = strOptString;
                                                                String str12 = strOptString2;
                                                                Integer num3 = intOrNull7;
                                                                num = intOrNull8;
                                                                Integer num4 = intOrNull5;
                                                                Integer num5 = intOrNull6;
                                                                num2 = intOrNull4;
                                                                ?? r18 = obj;
                                                                String str13 = string2;
                                                                bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                                                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                                                                Context context2 = fcmCustomPushWorker.a;
                                                                if (num2 == null) {
                                                                    pushChannelB = PushChannel.DEFAULT;
                                                                } else {
                                                                    PushChannel.Companion.getClass();
                                                                    pushChannelB = uc8.b(string4);
                                                                }
                                                                PushChannel pushChannel = pushChannelB;
                                                                if (num != null) {
                                                                    iIntValue = num.intValue();
                                                                } else {
                                                                    iIntValue = 99;
                                                                }
                                                                dd8.l(context2, str9, pushChannel, str12, str10, str11, intOrNull2, intOrNull3, r18, num2, bundle, num4, num5, str13, num3, iIntValue, 0, 0);
                                                                c cVar4 = lt8.a;
                                                                json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                                                String string12 = bundle.getString("google.c.a.m_l", "");
                                                                string12.getClass();
                                                                String string13 = bundle.getString("ui_type", "");
                                                                string13.getClass();
                                                                String string14 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                                                string14.getClass();
                                                                if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                                    i2 = 1;
                                                                } else {
                                                                    i2 = 2;
                                                                }
                                                                c.t(cVar4, "show", str9, json, string12, string13, i2, string14, null, 0, 384);
                                                                return Unit.a;
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            intOrNull7 = null;
                                                            intOrNull8 = intOrNull7;
                                                            string = intOrNull8;
                                                            e.printStackTrace();
                                                            obj = string;
                                                            String str14 = strOptString3;
                                                            String str15 = strOptString;
                                                            String str16 = strOptString2;
                                                            Integer num6 = intOrNull7;
                                                            num = intOrNull8;
                                                            Integer num7 = intOrNull5;
                                                            Integer num8 = intOrNull6;
                                                            num2 = intOrNull4;
                                                            ?? r19 = obj;
                                                            String str17 = string2;
                                                            bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                                            CopyOnWriteArrayList copyOnWriteArrayList2 = dd8.a;
                                                            Context context3 = fcmCustomPushWorker.a;
                                                            if (num2 == null) {
                                                                pushChannelB = PushChannel.DEFAULT;
                                                            } else {
                                                                PushChannel.Companion.getClass();
                                                                pushChannelB = uc8.b(string4);
                                                            }
                                                            PushChannel pushChannel2 = pushChannelB;
                                                            if (num != null) {
                                                                iIntValue = num.intValue();
                                                            } else {
                                                                iIntValue = 99;
                                                            }
                                                            dd8.l(context3, str9, pushChannel2, str16, str14, str15, intOrNull2, intOrNull3, r19, num2, bundle, num7, num8, str17, num6, iIntValue, 0, 0);
                                                            c cVar5 = lt8.a;
                                                            json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                                            String string15 = bundle.getString("google.c.a.m_l", "");
                                                            string15.getClass();
                                                            String string16 = bundle.getString("ui_type", "");
                                                            string16.getClass();
                                                            String string17 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                                            string17.getClass();
                                                            if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = 2;
                                                            }
                                                            c.t(cVar5, "show", str9, json, string15, string16, i2, string17, null, 0, 384);
                                                            return Unit.a;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        intOrNull6 = null;
                                                        intOrNull7 = intOrNull6;
                                                        intOrNull8 = intOrNull7;
                                                        string = intOrNull8;
                                                        e.printStackTrace();
                                                        obj = string;
                                                        String str18 = strOptString3;
                                                        String str19 = strOptString;
                                                        String str110 = strOptString2;
                                                        Integer num9 = intOrNull7;
                                                        num = intOrNull8;
                                                        Integer num10 = intOrNull5;
                                                        Integer num11 = intOrNull6;
                                                        num2 = intOrNull4;
                                                        ?? r110 = obj;
                                                        String str111 = string2;
                                                        bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                                        CopyOnWriteArrayList copyOnWriteArrayList3 = dd8.a;
                                                        Context context4 = fcmCustomPushWorker.a;
                                                        if (num2 == null) {
                                                            pushChannelB = PushChannel.DEFAULT;
                                                        } else {
                                                            PushChannel.Companion.getClass();
                                                            pushChannelB = uc8.b(string4);
                                                        }
                                                        PushChannel pushChannel3 = pushChannelB;
                                                        if (num != null) {
                                                            iIntValue = num.intValue();
                                                        } else {
                                                            iIntValue = 99;
                                                        }
                                                        dd8.l(context4, str9, pushChannel3, str110, str18, str19, intOrNull2, intOrNull3, r110, num2, bundle, num10, num11, str111, num9, iIntValue, 0, 0);
                                                        c cVar6 = lt8.a;
                                                        json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                                        String string18 = bundle.getString("google.c.a.m_l", "");
                                                        string18.getClass();
                                                        String string19 = bundle.getString("ui_type", "");
                                                        string19.getClass();
                                                        String string110 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                                        string110.getClass();
                                                        if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                            i2 = 1;
                                                        } else {
                                                            i2 = 2;
                                                        }
                                                        c.t(cVar6, "show", str9, json, string18, string19, i2, string110, null, 0, 384);
                                                        return Unit.a;
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    intOrNull5 = null;
                                                    intOrNull6 = intOrNull5;
                                                    intOrNull7 = intOrNull6;
                                                    intOrNull8 = intOrNull7;
                                                    string = intOrNull8;
                                                    e.printStackTrace();
                                                    obj = string;
                                                    String str112 = strOptString3;
                                                    String str113 = strOptString;
                                                    String str114 = strOptString2;
                                                    Integer num12 = intOrNull7;
                                                    num = intOrNull8;
                                                    Integer num13 = intOrNull5;
                                                    Integer num14 = intOrNull6;
                                                    num2 = intOrNull4;
                                                    ?? r111 = obj;
                                                    String str115 = string2;
                                                    bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                                    CopyOnWriteArrayList copyOnWriteArrayList4 = dd8.a;
                                                    Context context5 = fcmCustomPushWorker.a;
                                                    if (num2 == null) {
                                                        pushChannelB = PushChannel.DEFAULT;
                                                    } else {
                                                        PushChannel.Companion.getClass();
                                                        pushChannelB = uc8.b(string4);
                                                    }
                                                    PushChannel pushChannel4 = pushChannelB;
                                                    if (num != null) {
                                                        iIntValue = num.intValue();
                                                    } else {
                                                        iIntValue = 99;
                                                    }
                                                    dd8.l(context5, str9, pushChannel4, str114, str112, str113, intOrNull2, intOrNull3, r111, num2, bundle, num13, num14, str115, num12, iIntValue, 0, 0);
                                                    c cVar7 = lt8.a;
                                                    json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                                    String string111 = bundle.getString("google.c.a.m_l", "");
                                                    string111.getClass();
                                                    String string112 = bundle.getString("ui_type", "");
                                                    string112.getClass();
                                                    String string113 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                                    string113.getClass();
                                                    if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = 2;
                                                    }
                                                    c.t(cVar7, "show", str9, json, string111, string112, i2, string113, null, 0, 384);
                                                    return Unit.a;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                intOrNull4 = null;
                                                intOrNull5 = intOrNull4;
                                                intOrNull6 = intOrNull5;
                                                intOrNull7 = intOrNull6;
                                                intOrNull8 = intOrNull7;
                                                string = intOrNull8;
                                                e.printStackTrace();
                                                obj = string;
                                                String str116 = strOptString3;
                                                String str117 = strOptString;
                                                String str118 = strOptString2;
                                                Integer num15 = intOrNull7;
                                                num = intOrNull8;
                                                Integer num16 = intOrNull5;
                                                Integer num17 = intOrNull6;
                                                num2 = intOrNull4;
                                                ?? r112 = obj;
                                                String str119 = string2;
                                                bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                                CopyOnWriteArrayList copyOnWriteArrayList5 = dd8.a;
                                                Context context6 = fcmCustomPushWorker.a;
                                                if (num2 == null) {
                                                    pushChannelB = PushChannel.DEFAULT;
                                                } else {
                                                    PushChannel.Companion.getClass();
                                                    pushChannelB = uc8.b(string4);
                                                }
                                                PushChannel pushChannel5 = pushChannelB;
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 99;
                                                }
                                                dd8.l(context6, str9, pushChannel5, str118, str116, str117, intOrNull2, intOrNull3, r112, num2, bundle, num16, num17, str119, num15, iIntValue, 0, 0);
                                                c cVar8 = lt8.a;
                                                json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                                String string114 = bundle.getString("google.c.a.m_l", "");
                                                string114.getClass();
                                                String string115 = bundle.getString("ui_type", "");
                                                string115.getClass();
                                                String string116 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                                string116.getClass();
                                                if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = 2;
                                                }
                                                c.t(cVar8, "show", str9, json, string114, string115, i2, string116, null, 0, 384);
                                                return Unit.a;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            intOrNull3 = null;
                                            intOrNull4 = intOrNull3;
                                            intOrNull5 = intOrNull4;
                                            intOrNull6 = intOrNull5;
                                            intOrNull7 = intOrNull6;
                                            intOrNull8 = intOrNull7;
                                            string = intOrNull8;
                                            e.printStackTrace();
                                            obj = string;
                                            String str1110 = strOptString3;
                                            String str1111 = strOptString;
                                            String str1112 = strOptString2;
                                            Integer num18 = intOrNull7;
                                            num = intOrNull8;
                                            Integer num19 = intOrNull5;
                                            Integer num110 = intOrNull6;
                                            num2 = intOrNull4;
                                            ?? r113 = obj;
                                            String str1113 = string2;
                                            bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                            CopyOnWriteArrayList copyOnWriteArrayList6 = dd8.a;
                                            Context context7 = fcmCustomPushWorker.a;
                                            if (num2 == null) {
                                                pushChannelB = PushChannel.DEFAULT;
                                            } else {
                                                PushChannel.Companion.getClass();
                                                pushChannelB = uc8.b(string4);
                                            }
                                            PushChannel pushChannel6 = pushChannelB;
                                            if (num != null) {
                                                iIntValue = num.intValue();
                                            } else {
                                                iIntValue = 99;
                                            }
                                            dd8.l(context7, str9, pushChannel6, str1112, str1110, str1111, intOrNull2, intOrNull3, r113, num2, bundle, num19, num110, str1113, num18, iIntValue, 0, 0);
                                            c cVar9 = lt8.a;
                                            json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                            String string117 = bundle.getString("google.c.a.m_l", "");
                                            string117.getClass();
                                            String string118 = bundle.getString("ui_type", "");
                                            string118.getClass();
                                            String string119 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                            string119.getClass();
                                            if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                                i2 = 1;
                                            } else {
                                                i2 = 2;
                                            }
                                            c.t(cVar9, "show", str9, json, string117, string118, i2, string119, null, 0, 384);
                                            return Unit.a;
                                        }
                                        json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                    } catch (Exception unused) {
                                        json = "";
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    intOrNull2 = null;
                                    intOrNull3 = null;
                                    intOrNull4 = intOrNull3;
                                    intOrNull5 = intOrNull4;
                                    intOrNull6 = intOrNull5;
                                    intOrNull7 = intOrNull6;
                                    intOrNull8 = intOrNull7;
                                    string = intOrNull8;
                                    e.printStackTrace();
                                    obj = string;
                                    String str1114 = strOptString3;
                                    String str1115 = strOptString;
                                    String str1116 = strOptString2;
                                    Integer num111 = intOrNull7;
                                    num = intOrNull8;
                                    Integer num112 = intOrNull5;
                                    Integer num113 = intOrNull6;
                                    num2 = intOrNull4;
                                    ?? r114 = obj;
                                    String str1117 = string2;
                                    bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                                    CopyOnWriteArrayList copyOnWriteArrayList7 = dd8.a;
                                    Context context8 = fcmCustomPushWorker.a;
                                    if (num2 == null) {
                                        pushChannelB = PushChannel.DEFAULT;
                                    } else {
                                        PushChannel.Companion.getClass();
                                        pushChannelB = uc8.b(string4);
                                    }
                                    PushChannel pushChannel7 = pushChannelB;
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 99;
                                    }
                                    dd8.l(context8, str9, pushChannel7, str1116, str1114, str1115, intOrNull2, intOrNull3, r114, num2, bundle, num112, num113, str1117, num111, iIntValue, 0, 0);
                                    c cVar10 = lt8.a;
                                    json = qc4.a.toJson(d94.U(bundle, new b73(false)));
                                    String string1110 = bundle.getString("google.c.a.m_l", "");
                                    string1110.getClass();
                                    String string1111 = bundle.getString("ui_type", "");
                                    string1111.getClass();
                                    String string1112 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                                    string1112.getClass();
                                    if (AppConfig.INSTANCE.isKeyguardLocked()) {
                                        i2 = 1;
                                    } else {
                                        i2 = 2;
                                    }
                                    c.t(cVar10, "show", str9, json, string1110, string1111, i2, string1112, null, 0, 384);
                                    return Unit.a;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                strOptString = "";
                            }
                        } catch (Exception e11) {
                            e = e11;
                            strOptString = "";
                            strOptString3 = strOptString;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        strOptString = "";
                        strOptString2 = strOptString;
                        strOptString3 = strOptString2;
                    }
                    String str1118 = strOptString3;
                    String str1119 = strOptString;
                    String str11110 = strOptString2;
                    Integer num114 = intOrNull7;
                    num = intOrNull8;
                    Integer num115 = intOrNull5;
                    Integer num116 = intOrNull6;
                    num2 = intOrNull4;
                    ?? r115 = obj;
                    String str11111 = string2;
                    bundle.putInt("cms.v.local.fcm_local_push_type", 2);
                    CopyOnWriteArrayList copyOnWriteArrayList8 = dd8.a;
                    Context context9 = fcmCustomPushWorker.a;
                    if (num2 == null && num2.intValue() == 1) {
                        PushChannel.Companion.getClass();
                        pushChannelB = uc8.b(string4);
                    } else {
                        pushChannelB = PushChannel.DEFAULT;
                    }
                    PushChannel pushChannel8 = pushChannelB;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 99;
                    }
                    dd8.l(context9, str9, pushChannel8, str11110, str1118, str1119, intOrNull2, intOrNull3, r115, num2, bundle, num115, num116, str11111, num114, iIntValue, 0, 0);
                    c cVar11 = lt8.a;
                    String string1113 = bundle.getString("google.c.a.m_l", "");
                    string1113.getClass();
                    String string1114 = bundle.getString("ui_type", "");
                    string1114.getClass();
                    String string1115 = bundle.getString(AppsFlyerProperties.CHANNEL, "Other");
                    string1115.getClass();
                    if (AppConfig.INSTANCE.isKeyguardLocked()) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    c.t(cVar11, "show", str9, json, string1113, string1114, i2, string1115, null, 0, 384);
                    break;
                }
                return Unit.a;
            case 17:
                int i13 = FilterRankingBookActivity.G;
                ((FilterRankingBookActivity) obj2).finish();
                return Unit.a;
            case 18:
                return ForYouGuideView.q((ForYouGuideView) obj2);
            case 19:
                HallBookBean hallBookBean = (HallBookBean) obj2;
                lt8.a.D0("close", "for_you", hallBookBean != null ? hallBookBean.getSerial_number() : 0, "main_play_scene", (hallBookBean == null || (book_id2 = hallBookBean.getBook_id()) == null) ? "" : book_id2, hallBookBean != null ? Integer.valueOf(hallBookBean.getVideo_type()) : null, 10001, (hallBookBean == null || (chapter_id = hallBookBean.getChapter_id()) == null) ? "" : chapter_id, (hallBookBean == null || (t_book_id = hallBookBean.getT_book_id()) == null) ? "" : t_book_id);
                return Unit.a;
            case 20:
                ((e) ((ForYouPlaylistFragment) obj2).l()).k(true);
                return Unit.a;
            case 21:
                ((com.newleaf.app.android.victor.hall.foryou.viewmodel.f) obj2).x.setValue(UIStatus.STATE_SHOW_DIALOG_LOADING);
                return Unit.a;
            case 22:
                o34 o34Var = (o34) obj2;
                String str20 = o34Var.b;
                if (str20 == null || !o34Var.d) {
                    aVar = new a(o34Var.a, o34Var.b, new aa4(16), o34Var.c, o34Var.e);
                } else {
                    Context context10 = o34Var.a;
                    context10.getClass();
                    File noBackupFilesDir = context10.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    aVar = new a(o34Var.a, new File(noBackupFilesDir, str20).getAbsolutePath(), new aa4(16), o34Var.c, o34Var.e);
                }
                aVar.setWriteAheadLoggingEnabled(o34Var.g);
                return aVar;
            case 23:
                HDExperienceBottomHintDialog hDExperienceBottomHintDialog = (HDExperienceBottomHintDialog) obj2;
                hDExperienceBottomHintDialog.dismissAllowingStateLoss();
                Function0 function3 = hDExperienceBottomHintDialog.l;
                if (function3 != null) {
                    function3.invoke();
                }
                return Unit.a;
            case 24:
                lg4 lg4Var = (lg4) obj2;
                return cd1.k(new LinearGradient(lg4Var.getBounds().right, lg4Var.getBounds().top, (lg4Var.getBounds().width() * 0.56f) + lg4Var.getBounds().left, lg4Var.getBounds().right, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), Color.parseColor("#00000000")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            case 25:
                wo4.h((wo4) obj2, AppConfig.INSTANCE.getApplication(), null, null, 12);
                return Unit.a;
            case 26:
                return new wp(new File((File) obj2, "anr-traces"));
            case 27:
                return (wp) ((kw4) obj2).f3531h.getValue();
            case 28:
                z15 z15Var = (z15) obj2;
                z15Var.f4681i.removeCallbacks(z15Var.k);
                z15Var.dismiss();
                return Unit.a;
            default:
                ((f25) obj2).invoke();
                return Unit.a;
        }
    }
}
