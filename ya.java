package defpackage;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.apm.crash.internal.engine.BreadcrumbType;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailFragment;
import com.newleaf.app.android.victor.base.multitype.KotlinClassLinker;
import com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractChapterProgress;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.player.ad.CommonVideoCardData;
import com.newleaf.app.android.victor.player.ad.RewardVideoCardContent;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.ktor.util.StringValuesBuilderImpl;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ya implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ya(NewPlayerPanelView newPlayerPanelView, AppCompatActivity appCompatActivity) {
        this.a = 20;
        this.b = newPlayerPanelView;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004b  */
    /* JADX WARN: Code duplicated, block: B:409:0x081b  */
    /* JADX WARN: Code duplicated, block: B:459:0x0908  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        Object obj3;
        int i2;
        int serial_status;
        String book_id;
        SubScribeSuccessPopupInfo subSuccessPopup;
        String str;
        String chapter_id;
        ct6 ct6VarM;
        RecyclerView recyclerViewA;
        LoadFailView loadFailView;
        Group group;
        TextView textView;
        TextView textView2;
        bl2 bl2Var;
        MaxHeightRecyclerView maxHeightRecyclerView;
        ImageView imageView;
        AppCompatTextView appCompatTextView;
        LinearLayout linearLayout;
        geb gebVar;
        ViewStub viewStub;
        Group group2;
        LoadFailView loadFailView2;
        bl2 bl2Var2;
        SmartRefreshLayoutV2 smartRefreshLayoutV2;
        bl2 bl2Var3;
        SmartRefreshLayoutV2 smartRefreshLayoutV3;
        String chapter_id2;
        int i3;
        FragmentActivity activity;
        sp4 sp4Var;
        int i4 = this.a;
        int i5 = 5;
        String str2 = "";
        int i6 = 3;
        xh5 xh5Var = null;
        Object obj4 = null;
        boolean z = false;
        i = 0;
        i = 0;
        i = 0;
        int i7 = 0;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        z = false;
        boolean z3 = false;
        int i8 = 0;
        z = false;
        boolean z4 = false;
        z = false;
        boolean z5 = false;
        z = false;
        z = false;
        Object obj5 = this.b;
        switch (i4) {
            case 0:
                ActorDetailFragment actorDetailFragment = (ActorDetailFragment) obj5;
                View view = (View) obj;
                int iIntValue = ((Integer) obj2).intValue();
                view.getClass();
                if ((iIntValue > 0 && ((xy3) actorDetailFragment.k()).D.canScrollVertically(1)) || (iIntValue < 0 && !view.canScrollVertically(-1) && ((xy3) actorDetailFragment.k()).D.canScrollVertically(-1))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                String str3 = (String) obj;
                BreadcrumbType breadcrumbType = (BreadcrumbType) obj2;
                str3.getClass();
                breadcrumbType.getClass();
                ((yq) obj5).a(str3, b.d(), breadcrumbType);
                return Unit.a;
            case 2:
                Long l = (Long) obj;
                l.longValue();
                Long l2 = (Long) obj2;
                l2.longValue();
                Iterator it = ((xt0) obj5).d.iterator();
                while (it.hasNext()) {
                    ((Function2) it.next()).invoke(l, l2);
                }
                return Unit.a;
            case 3:
                CategoryFilterActivity categoryFilterActivity = (CategoryFilterActivity) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i9 = CategoryFilterActivity.J;
                ((View) obj).getClass();
                categoryFilterActivity.M();
                return Boolean.valueOf(iIntValue2 >= 0 ? ((w6) categoryFilterActivity.C()).x.canScrollVertically(1) : false);
            case 4:
                ((ef1) obj5).invoke((BookInfoEntity) obj);
                return Unit.a;
            case 5:
                return CommonVideoCardView.v((CommonVideoCardView) obj5, (CommonVideoCardData) obj, ((Integer) obj2).intValue());
            case 6:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                ((View) obj).getClass();
                discoverCategoryFragmentV2.J();
                return Boolean.valueOf(iIntValue3 >= 0 ? ((wz3) discoverCategoryFragmentV2.k()).x.canScrollVertically(1) : false);
            case 7:
                EpisodeCatalogFragment episodeCatalogFragment = (EpisodeCatalogFragment) obj5;
                Integer num = (Integer) obj;
                int iIntValue4 = num.intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Function1 function1 = episodeCatalogFragment.j;
                if (function1 != null) {
                    function1.invoke(num);
                    return Unit.a;
                }
                if (zBooleanValue) {
                    return Unit.a;
                }
                try {
                    CatalogBean catalogBean = (CatalogBean) episodeCatalogFragment.f.get(iIntValue4);
                    PlayletEntity playletEntity = episodeCatalogFragment.h().E;
                    if (playletEntity == null || !xxa.a.i0() || 1 > (serial_status = playletEntity.getSerial_status()) || serial_status >= 3) {
                        i2 = 0;
                    } else {
                        g gVar = g.a;
                        if (g.U(SharedPUtil$SerialBookFollowGuideScene.CATALOG)) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                    }
                    c cVar = lt8.a;
                    String str4 = episodeCatalogFragment.d;
                    String chapter_id3 = catalogBean.getChapter_id();
                    int serial_number = catalogBean.getSerial_number();
                    int i10 = catalogBean.is_lock() == 1 ? 0 : 1;
                    String str5 = episodeCatalogFragment.c;
                    FragmentActivity activity2 = episodeCatalogFragment.getActivity();
                    int iE = activity2 != null ? u8b.e(activity2) : 0;
                    List list = episodeCatalogFragment.f2182i;
                    int serial_status2 = playletEntity != null ? playletEntity.getSerial_status() : 0;
                    Type type = rd8.a;
                    Map mapA = rd8.a(playletEntity != null ? playletEntity.getUpdate_schedule() : null);
                    if (mapA == null) {
                        mapA = b.d();
                    }
                    c.J0(cVar, "chap_play_scene", "player", "chap_click", str4, chapter_id3, serial_number, i10, str5, null, null, iE, list, serial_status2, mapA, i2, 768);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (iIntValue4 == 0) {
                    LiveEventBus.get("catalogue_select").post(num);
                    w01 w01Var = episodeCatalogFragment.k;
                    if (w01Var != null) {
                        w01Var.invoke();
                    }
                } else {
                    Iterator it2 = CollectionsKt.l0(episodeCatalogFragment.f, iIntValue4).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        Object next = it2.next();
                        if (((CatalogBean) next).is_lock() == 1) {
                            obj3 = next;
                            break;
                        }
                    }
                    if (obj3 != null) {
                        rea.g(R.string.jump_episode_toast);
                    } else {
                        LiveEventBus.get("catalogue_select").post(num);
                        w01 w01Var2 = episodeCatalogFragment.k;
                        if (w01Var2 != null) {
                            w01Var2.invoke();
                        }
                    }
                }
                return Unit.a;
            case 8:
                EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) obj5;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                String str6 = (String) obj2;
                Regex regex = EpisodePlayerActivity.c0;
                EpisodeEntity episodeEntity = ((h) episodePlayerActivity.D()).F;
                PlayletEntity playletEntity2 = ((h) episodePlayerActivity.D()).E;
                if (playletEntity2 != null) {
                    playletEntity2.setVip_status(1);
                }
                if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
                    book_id = "";
                }
                if (episodeEntity != null && (chapter_id = episodeEntity.getChapter_id()) != null) {
                    str2 = chapter_id;
                }
                Integer numValueOf = episodeEntity != null ? Integer.valueOf(episodeEntity.getSerial_number()) : null;
                String value = PopPosition.VIP_DISCOUNT.getValue();
                if (vipSkuDetail != null) {
                    str = value;
                    subSuccessPopup = vipSkuDetail.getSubSuccessPopup();
                } else {
                    subSuccessPopup = null;
                    str = value;
                }
                t57.l(episodePlayerActivity, "chap_play_scene", "player", book_id, str2, numValueOf, str, str6, subSuccessPopup, episodePlayerActivity.getSupportFragmentManager(), new y4(episodeEntity, i5));
                return Unit.a;
            case 9:
                EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) obj5;
                int iIntValue5 = ((Integer) obj2).intValue();
                ((View) obj).getClass();
                if (iIntValue5 >= 0 && ((oz3) episodeVoteChannelFragment.k()).A.canScrollVertically(1)) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 10:
                FilterRankingBookActivity filterRankingBookActivity = (FilterRankingBookActivity) obj5;
                View view2 = (View) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                int i11 = FilterRankingBookActivity.G;
                view2.getClass();
                if (((z7) filterRankingBookActivity.C()).y.getScrollY() < filterRankingBookActivity.L()) {
                    if (view2 instanceof SmartRefreshLayout) {
                        View childAt = ((SmartRefreshLayout) view2).getChildAt(0);
                        view2 = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                    }
                    if (((z7) filterRankingBookActivity.C()).y.getScrollY() != 0 || iIntValue6 >= 0) {
                        z4 = true;
                    } else if (!(view2 != null ? view2.canScrollVertically(-1) : true)) {
                        z4 = true;
                    }
                }
                return Boolean.valueOf(z4);
            case 11:
                HallBookBean hallBookBean = (HallBookBean) obj;
                ImageView imageView2 = (ImageView) obj2;
                int i12 = FilterTagBookActivity.H;
                hallBookBean.getClass();
                imageView2.getClass();
                ((FilterTagBookActivity) obj5).M(hallBookBean, imageView2, true);
                return Unit.a;
            case 12:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str7 = (String) obj2;
                DiscoverFirstChannelFragment discoverFirstChannelFragment = ((dq2) obj5).a;
                FragmentActivity activity3 = discoverFirstChannelFragment.getActivity();
                if (activity3 != null) {
                    t57.l(activity3, "main_scene", "discover", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, PopPosition.VIP_DISCOUNT.getValue(), (56 & 128) != 0 ? "" : str7, vipSkuDetail2 != null ? vipSkuDetail2.getSubSuccessPopup() : null, discoverFirstChannelFragment.getChildFragmentManager(), (56 & 1024) != 0 ? null : new v71(i6));
                }
                return Unit.a;
            case 13:
                InteractCatalogFragment interactCatalogFragment = (InteractCatalogFragment) obj5;
                Integer num2 = (Integer) obj;
                int iIntValue7 = num2.intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                Function1 function2 = interactCatalogFragment.f;
                if (function2 != null) {
                    function2.invoke(num2);
                    return Unit.a;
                }
                if (zBooleanValue2) {
                    return Unit.a;
                }
                try {
                    InteractCatalogBean interactCatalogBean = (InteractCatalogBean) interactCatalogFragment.e.get(iIntValue7);
                    c.J0(lt8.a, "chap_play_scene", "player", "chap_click", interactCatalogFragment.c, interactCatalogBean.getChapter_id(), interactCatalogBean.getSerial_number(), interactCatalogBean.is_lock() == 1 ? 0 : 1, interactCatalogFragment.b, null, null, 0, null, 0, null, 0, 32512);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (iIntValue7 == 0) {
                    interactCatalogFragment.h(iIntValue7);
                } else {
                    InteractChapterProgress progress = ((InteractCatalogBean) interactCatalogFragment.e.get(iIntValue7 - 1)).getProgress();
                    if (progress == null || progress.is_finish() != 1) {
                        rea.g(R.string.interact_play_catalog_move_to_next_tips);
                        return Unit.a;
                    }
                    for (Object obj6 : CollectionsKt.l0(interactCatalogFragment.e, iIntValue7)) {
                        if (((InteractCatalogBean) obj6).is_lock() == 1) {
                            obj4 = obj6;
                            break;
                        }
                    }
                    if (obj4 != null) {
                        rea.g(R.string.jump_episode_toast);
                    } else {
                        interactCatalogFragment.h(iIntValue7);
                    }
                }
                return Unit.a;
            case 14:
                InteractNewRechargeDialog interactNewRechargeDialog = (InteractNewRechargeDialog) obj5;
                int iIntValue8 = ((Integer) obj).intValue();
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                if (iIntValue8 != 1 || zBooleanValue3) {
                    interactNewRechargeDialog.J();
                    return Unit.a;
                }
                interactNewRechargeDialog.I(false);
                return Unit.a;
            case 15:
                InteractPlayerOptionsFragment interactPlayerOptionsFragment = (InteractPlayerOptionsFragment) obj5;
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ((Boolean) obj2).getClass();
                if (zBooleanValue4) {
                    interactPlayerOptionsFragment.y();
                } else {
                    LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_RESUME, Boolean.TYPE).post(Boolean.FALSE);
                }
                return Unit.a;
            case 16:
                cn5 cn5Var = (cn5) obj5;
                String str8 = (String) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                str8.getClass();
                JSONObject jSONObjectE = cn5Var.e();
                int iOptInt = cn5Var.e().optInt("repeat_suppressed_count") + iIntValue9;
                if (iOptInt < 0) {
                    iOptInt = 0;
                }
                jSONObjectE.put("repeat_suppressed_count", iOptInt);
                JSONObject jSONObjectOptJSONObject = cn5Var.e().optJSONObject("suppressed_stacks");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (!jSONObjectOptJSONObject.has(str8) && jSONObjectOptJSONObject.length() >= 100) {
                    str8 = "other";
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt(str8) + iIntValue9;
                jSONObjectOptJSONObject.put(str8, iOptInt2 >= 0 ? iOptInt2 : 0);
                cn5Var.e().put("suppressed_stacks", jSONObjectOptJSONObject);
                return Unit.a;
            case 17:
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj5;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj;
                ((Integer) obj2).getClass();
                int i13 = MyListBooksEditView.C;
                libraryBookBean.getClass();
                LinkedHashSet linkedHashSet = myListBooksEditView.y;
                com.newleaf.app.android.victor.library.viewmodel.c cVar2 = myListBooksEditView.v;
                if (cVar2 != null && (ct6VarM = cVar2.m(myListBooksEditView.w)) != null && !ct6VarM.f2570h && myListBooksEditView.A == null) {
                    if (myListBooksEditView.x) {
                        myListBooksEditView.x = false;
                        linkedHashSet.clear();
                        ObservableArrayList observableArrayList = ct6VarM.a;
                        int size = observableArrayList.size();
                        while (i8 < size) {
                            T t = observableArrayList.get(i8);
                            i8++;
                            linkedHashSet.add(((LibraryBookBean) t).getBook_id());
                        }
                        linkedHashSet.remove(libraryBookBean.getBook_id());
                    } else if (!linkedHashSet.add(libraryBookBean.getBook_id())) {
                        linkedHashSet.remove(libraryBookBean.getBook_id());
                    }
                    myListBooksEditView.u();
                }
                return Unit.a;
            case 18:
                MyListFragment myListFragment = (MyListFragment) obj5;
                int iIntValue10 = ((Integer) obj2).intValue();
                ((View) obj).getClass();
                if ((iIntValue10 > 0 && ((x04) myListFragment.k()).B.canScrollVertically(1)) || (iIntValue10 < 0 && !((x04) myListFragment.k()).A.canScrollVertically(-1) && ((x04) myListFragment.k()).B.canScrollVertically(-1))) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 19:
                NewMyListFragment newMyListFragment = (NewMyListFragment) obj5;
                int iIntValue11 = ((Integer) obj2).intValue();
                ((View) obj).getClass();
                if ((iIntValue11 > 0 && ((a14) newMyListFragment.k()).B.canScrollVertically(1)) || (iIntValue11 < 0 && (((recyclerViewA = newMyListFragment.A()) == null || !recyclerViewA.canScrollVertically(-1)) && ((a14) newMyListFragment.k()).B.canScrollVertically(-1)))) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 20:
                NewPlayerPanelView newPlayerPanelView = (NewPlayerPanelView) obj5;
                int iIntValue12 = ((Integer) obj).intValue();
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                int i14 = NewPlayerPanelView.z;
                if (iIntValue12 != 1 || zBooleanValue5) {
                    newPlayerPanelView.u(false);
                    return Unit.a;
                }
                newPlayerPanelView.t(false);
                return Unit.a;
            case 21:
                View view3 = (View) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                int i15 = NewVipListView.q;
                view3.getClass();
                ((NewVipListView) obj5).g(iIntValue13, view3);
                return Unit.a;
            case 22:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) obj5;
                BookInfoEntity bookInfoEntity = (BookInfoEntity) obj;
                List list2 = (List) obj2;
                novelCatalogDialog.k = bookInfoEntity;
                novelCatalogDialog.m = bookInfoEntity != null ? bookInfoEntity.getCurrentPage() : 1;
                novelCatalogDialog.n = bookInfoEntity != null ? bookInfoEntity.getCurrentPage() : 1;
                if (novelCatalogDialog.m == 1 && (bl2Var3 = (bl2) novelCatalogDialog.c) != null && (smartRefreshLayoutV3 = bl2Var3.u) != null) {
                    smartRefreshLayoutV3.B = false;
                }
                if ((bookInfoEntity != null ? bookInfoEntity.isLoadFinished(bookInfoEntity.getCurrentPage(), novelCatalogDialog.o) : false) && (bl2Var2 = (bl2) novelCatalogDialog.c) != null && (smartRefreshLayoutV2 = bl2Var2.u) != null) {
                    smartRefreshLayoutV2.A(false);
                }
                novelCatalogDialog.y();
                List list3 = list2;
                if (list3 != null && !list3.isEmpty()) {
                    bl2 bl2Var4 = (bl2) novelCatalogDialog.c;
                    if (bl2Var4 != null && (loadFailView2 = bl2Var4.t) != null) {
                        loadFailView2.f();
                    }
                    Integer num3 = novelCatalogDialog.l;
                    int value2 = CatalogOpenType.DETAIL.getValue();
                    if (num3 != null && num3.intValue() == value2) {
                        bl2 bl2Var5 = (bl2) novelCatalogDialog.c;
                        if (bl2Var5 != null && (group2 = bl2Var5.q) != null) {
                            group2.setVisibility(8);
                        }
                    } else {
                        BookInfoEntity bookInfoEntity2 = novelCatalogDialog.k;
                        if (bookInfoEntity2 != null) {
                            bl2 bl2Var6 = (bl2) novelCatalogDialog.c;
                            f6c.A(bl2Var6 != null ? bl2Var6.r : null, bookInfoEntity2.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, Integer.valueOf(goa.e(54.0f)), 6136);
                            bl2 bl2Var7 = (bl2) novelCatalogDialog.c;
                            if (bl2Var7 != null && (textView2 = bl2Var7.w) != null) {
                                String book_title = bookInfoEntity2.getBook_title();
                                textView2.setText(book_title != null ? book_title : "");
                            }
                            bl2 bl2Var8 = (bl2) novelCatalogDialog.c;
                            if (bl2Var8 != null && (textView = bl2Var8.x) != null) {
                                textView.setText(bookInfoEntity2.getUpdateStatusDesc());
                            }
                        }
                        bl2 bl2Var9 = (bl2) novelCatalogDialog.c;
                        if (bl2Var9 != null && (group = bl2Var9.q) != null) {
                            group.setVisibility(0);
                        }
                    }
                    BookInfoEntity bookInfoEntity3 = novelCatalogDialog.k;
                    String vipOffDiscountText = bookInfoEntity3 != null ? bookInfoEntity3.getVipOffDiscountText() : null;
                    if (vipOffDiscountText == null || vipOffDiscountText.length() <= 0) {
                        View view4 = novelCatalogDialog.t;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    } else {
                        bl2 bl2Var10 = (bl2) novelCatalogDialog.c;
                        View viewInflate = (bl2Var10 == null || (gebVar = bl2Var10.A) == null || (viewStub = (ViewStub) gebVar.a) == null) ? null : viewStub.inflate();
                        novelCatalogDialog.t = viewInflate;
                        if (viewInflate != null) {
                            ofb ofbVar = (ofb) z02.a(viewInflate);
                            if (ofbVar != null && (linearLayout = ofbVar.s) != null) {
                                u8b.r(goa.e(4.0f), linearLayout);
                            }
                            if (ofbVar != null && (appCompatTextView = ofbVar.r) != null) {
                                appCompatTextView.setText(vipOffDiscountText);
                            }
                            if (ofbVar != null && (imageView = ofbVar.q) != null) {
                                BookInfoEntity bookInfoEntity4 = novelCatalogDialog.k;
                                f6c.A(imageView, bookInfoEntity4 != null ? bookInfoEntity4.getIconPic() : null, Integer.valueOf(R.drawable.icon_bell), null, null, new Pair(Integer.valueOf(z69.a(24.0f)), Integer.valueOf(z69.a(24.0f))), false, null, 8120);
                            }
                        }
                    }
                    novelCatalogDialog.f816h.setNewData(list3);
                    try {
                        String str9 = novelCatalogDialog.j;
                        if (str9 != null && str9.length() > 0) {
                            int i16 = 0;
                            for (Object obj7 : list2) {
                                int i17 = i16 + 1;
                                if (i16 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if (Intrinsics.b(((BookCatalog) obj7).getChapterId(), novelCatalogDialog.j)) {
                                    i7 = i16;
                                    break;
                                }
                                i16 = i17;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (i7 >= 0) {
                        try {
                            if (i7 < list2.size() && (bl2Var = (bl2) novelCatalogDialog.c) != null && (maxHeightRecyclerView = bl2Var.v) != null) {
                                maxHeightRecyclerView.post(new s20(novelCatalogDialog, i7, 16));
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    rv.S("NovelCatalogDialog", "scrollToTargetPosition  position=" + i7 + "  catalogs size=" + list2.size() + " ");
                    break;
                } else {
                    bl2 bl2Var11 = (bl2) novelCatalogDialog.c;
                    if (bl2Var11 != null && (loadFailView = bl2Var11.t) != null) {
                        loadFailView.h();
                    }
                }
                rv.S("NovelCatalogDialog", "getFirstNetData   netPage=" + (bookInfoEntity != null ? Integer.valueOf(bookInfoEntity.getCurrentPage()) : null) + "   previousPage=" + novelCatalogDialog.m + "   nextPage=" + novelCatalogDialog.n + "   list.size=" + (list2 != null ? Integer.valueOf(list2.size()) : null));
                return Unit.a;
            case 23:
                return OneToManyEndpoint.withKotlinClassLinker$lambda$0((KotlinClassLinker) obj5, ((Integer) obj).intValue(), obj2);
            case 24:
                a aVar = (a) obj5;
                int iIntValue14 = ((Integer) obj).intValue();
                SubscribeVipDialog subscribeVipDialog = (SubscribeVipDialog) obj2;
                aVar.f2199h = false;
                PlayerContainerView2 playerContainerView2 = aVar.d;
                if (iIntValue14 != 3 && iIntValue14 != 5) {
                    playerContainerView2.getR().p();
                    aVar.f2200i = null;
                    if (!playerContainerView2.getIsUserPause()) {
                        rp4.c(playerContainerView2, false, null, false, 7);
                    }
                }
                if (iIntValue14 == 1) {
                    h hVar = aVar.b;
                    EpisodeEntity episodeEntityK = hVar != null ? hVar.K() : null;
                    String book_id2 = episodeEntityK != null ? episodeEntityK.getBook_id() : null;
                    String chapter_id4 = episodeEntityK != null ? episodeEntityK.getChapter_id() : null;
                    Integer numValueOf2 = episodeEntityK != null ? Integer.valueOf(episodeEntityK.getSerial_number()) : null;
                    LiveEventBus.get("recharge_success").post(new fo8(book_id2 == null ? "" : book_id2, chapter_id4 == null ? "" : chapter_id4, "player_dialog", numValueOf2 != null ? numValueOf2.intValue() : 0, true, "normal"));
                }
                if (iIntValue14 == 5) {
                    aVar.f2200i = subscribeVipDialog;
                }
                return Unit.a;
            case 25:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) obj5;
                int iIntValue15 = ((Integer) obj).intValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                if (iIntValue15 == 1 && !zBooleanValue6) {
                    return Unit.a;
                }
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ = playerContainerFragment.J();
                InteractEntity interactEntity = playerContainerFragment.J().s;
                String str10 = (interactEntity == null || (chapter_id2 = interactEntity.getChapter_id()) == null) ? "" : chapter_id2;
                Integer num4 = (Integer) playerContainerFragment.J().m.getValue();
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a.G(aVarJ, null, str10, 1, num4 != null ? num4.intValue() : 0, 81);
                return Unit.a;
            case 26:
                PlayingDetailFragment playingDetailFragment = (PlayingDetailFragment) obj5;
                g08 g08Var = (g08) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                g08Var.getClass();
                BookDetailSeriesItem bookDetailSeriesItem = g08Var.m;
                String strB0 = te6.B0(bookDetailSeriesItem);
                if (strB0 != null) {
                    int iF0 = te6.F0(bookDetailSeriesItem);
                    String strC0 = te6.C0(bookDetailSeriesItem);
                    String strL = ji1.l(String.valueOf(((k) playingDetailFragment.l()).r), "-1", "-1", ((k) playingDetailFragment.l()).p + 1, "-1", true, iIntValue16, g08Var.n + 1);
                    c cVar3 = lt8.a;
                    String str11 = ((k) playingDetailFragment.l()).f2036h;
                    String str12 = ((k) playingDetailFragment.l()).g;
                    String strL2 = ((k) playingDetailFragment.l()).l();
                    HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                    c.j(cVar3, str11, strB0, str12, strL2, iIntValue16, iF0, book_info != null ? book_info.getT_book_id() : null, null, strL, iF0 == 2, 0, strC0, null, null, 0, 0, null, 127104);
                    if (!"player".equals(((k) playingDetailFragment.l()).g) || iF0 == 2 || (((sp4Var = ((k) playingDetailFragment.l()).l) != null && sp4Var.getBook_type() == 2) || iF0 == 3 || iF0 == 4)) {
                        FragmentActivity activity4 = playingDetailFragment.getActivity();
                        if (activity4 != null) {
                            i3 = iF0;
                            com.newleaf.app.android.victor.common.a.f(activity4, strB0, i3, "", null, "story_detail", false, iIntValue16, strL, te6.D0(bookDetailSeriesItem), null, null, strC0, false, 0, 0, null, null, null, null, null, false, true, 268417112);
                        }
                        if ("player".equals(((k) playingDetailFragment.l()).g) && i3 != 3 && i3 != 4 && (activity = playingDetailFragment.getActivity()) != null) {
                            activity.finish();
                        }
                    } else {
                        LiveEventBus.get("book_switch").post(new SwitchBookBean(strB0, te6.D0(bookDetailSeriesItem), 0L, iIntValue16, strL, strC0, 4, null));
                    }
                    i3 = iF0;
                    if ("player".equals(((k) playingDetailFragment.l()).g)) {
                        activity.finish();
                    }
                }
                return Unit.a;
            case 27:
                return RewardVideoCardView.u((RewardVideoCardView) obj5, (RewardVideoCardContent) obj, ((Integer) obj2).intValue());
            case 28:
                int iIntValue17 = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                kotlin.coroutines.g key = element.getKey();
                CoroutineContext.Element element2 = ((SafeCollector) obj5).collectContext.get(key);
                if (key == xj6.f4567h) {
                    xh5 xh5Var2 = (xh5) element2;
                    xh5 parent = (xh5) element;
                    while (parent != null) {
                        if (parent == xh5Var2 || !(parent instanceof u69)) {
                            xh5Var = parent;
                            break;
                        }
                        c61 c61VarT = ((u69) parent).T();
                        parent = c61VarT != null ? c61VarT.getParent() : null;
                    }
                    if (xh5Var != xh5Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + xh5Var + ", expected child of " + xh5Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (xh5Var2 != null) {
                        iIntValue17++;
                    }
                } else if (element != element2) {
                    iIntValue17 = Integer.MIN_VALUE;
                } else {
                    iIntValue17++;
                }
                return Integer.valueOf(iIntValue17);
            default:
                String str13 = (String) obj;
                List list4 = (List) obj2;
                str13.getClass();
                list4.getClass();
                ((StringValuesBuilderImpl) obj5).c(list4, str13);
                return Unit.a;
        }
    }

    public /* synthetic */ ya(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
