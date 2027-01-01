package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.appchannel.b;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.VoteHead;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.discover.d;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import com.newleaf.app.android.victor.profile.actor.FollowedActorEntity;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.MessageInfo;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReplaceableInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import net.a;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class we implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ we(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final Object a() {
        LibraryBookBean libraryBookBean = (LibraryBookBean) this.b;
        ib5 ib5Var = (ib5) this.c;
        HistoryNewFragment historyNewFragment = (HistoryNewFragment) this.d;
        boolean zIsCollect = libraryBookBean.isCollect();
        boolean z = !zIsCollect;
        libraryBookBean.setCollect(z);
        ImageView imageView = ib5Var.w;
        if (zIsCollect) {
            imageView.getClass();
            lb0.r(imageView);
        } else {
            imageView.getClass();
            lb0.p(imageView);
        }
        a.b(((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment.l()).k(libraryBookBean), z, "", -1, "main_scene", "library_play_history", historyNewFragment, 0, 0, "library_play_history", null, null, 7040);
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object b() {
        FollowedActorEntity followedActorEntity = (FollowedActorEntity) this.b;
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.c;
        MyFollowedActorActivity myFollowedActorActivity = (MyFollowedActorActivity) this.d;
        followedActorEntity.setNew_num(0L);
        AppCompatTextView appCompatTextView = ((bb5) holder.getDataBinding()).t;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(8);
        int i2 = ActorDetailActivity.E;
        String actor_id = followedActorEntity.getActor_id();
        if (actor_id == null) {
            actor_id = "";
        }
        h36.p(myFollowedActorActivity, "my_follows", actor_id, null, 56);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:406:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:409:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:412:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:416:0x0b7d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String replaceableUrl;
        String name;
        BookMarkInfo book_mark;
        BookMarkInfo book_mark2;
        Object book_pic = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                Activity activity = (Activity) this.b;
                on4 on4Var = (on4) this.c;
                String str6 = (String) this.d;
                rea.h(activity, R.string.video_not_ready);
                c.n1(lt8.a, "fail", 0, 20002, "", "", "", on4Var.getBook_id(), on4Var.getChapter_id(), Integer.valueOf(on4Var.serialNumber()), on4Var.tBookId(), "has not load ad yet", null, null, null, 0, str6, null, "not_ready", null, null, null, null, null, null, null, null, 66942976);
                return Unit.a;
            case 1:
                xw5 xw5Var = (xw5) this.c;
                we weVar = (we) this.d;
                if (xw5Var.isShowing()) {
                    xw5Var.dismiss();
                    weVar.invoke();
                }
                return Unit.a;
            case 2:
                ((AdjoeActivity) this.b).a((String[]) this.c, (int[]) this.d);
                return null;
            case 3:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                cs5 cs5Var = (cs5) this.d;
                T t = ref$ObjectRef.element;
                if (t != 0) {
                    return Boolean.valueOf(((nt9) t).f && atomicBoolean.get() && cs5Var.g.a);
                }
                Intrinsics.h("stability");
                throw null;
            case 4:
                pr prVar = (pr) this.b;
                String str7 = (String) this.d;
                String str8 = (String) this.c;
                wr wrVar = wr.a;
                if (str7.length() == 0) {
                    str7 = str8;
                }
                vr vrVar = wr.b;
                String str9 = vrVar.g;
                String strA = str9 == null ? prVar.a : wr.a(str9, str7);
                String str10 = vrVar.a;
                if (str10 == null) {
                    str10 = prVar.c;
                }
                String str11 = str10;
                String str12 = vrVar.b;
                if (str12 == null) {
                    str12 = prVar.b;
                }
                String str13 = str12;
                String str14 = vrVar.c;
                if (str14 != null) {
                    if (StringsKt.V(str14)) {
                        str = null;
                    }
                    str2 = vrVar.d;
                    if (str2 == null) {
                        str2 = prVar.f3905i;
                    }
                    String str15 = str2;
                    str3 = vrVar.e;
                    if (str3 == null) {
                        str3 = prVar.j;
                    }
                    String str16 = str3;
                    str4 = vrVar.f;
                    if (str4 == null) {
                        if (!StringsKt.V(str4)) {
                            str5 = str4;
                        }
                        String str17 = prVar.d;
                        String str18 = prVar.f;
                        Long l = prVar.g;
                        Integer num = prVar.f3904h;
                        long j = prVar.k;
                        strA.getClass();
                        return new pr(strA, str13, str11, str17, str, str18, l, num, str15, str16, j, str5);
                    }
                    book_pic = prVar.l;
                    str5 = book_pic;
                    String str19 = prVar.d;
                    String str110 = prVar.f;
                    Long l2 = prVar.g;
                    Integer num2 = prVar.f3904h;
                    long j2 = prVar.k;
                    strA.getClass();
                    return new pr(strA, str13, str11, str19, str, str110, l2, num2, str15, str16, j2, str5);
                }
                str14 = prVar.e;
                str = str14;
                str2 = vrVar.d;
                if (str2 == null) {
                    str2 = prVar.f3905i;
                }
                String str111 = str2;
                str3 = vrVar.e;
                if (str3 == null) {
                    str3 = prVar.j;
                }
                String str112 = str3;
                str4 = vrVar.f;
                if (str4 == null) {
                    if (!StringsKt.V(str4)) {
                        str5 = str4;
                    }
                    String str113 = prVar.d;
                    String str114 = prVar.f;
                    Long l3 = prVar.g;
                    Integer num3 = prVar.f3904h;
                    long j3 = prVar.k;
                    strA.getClass();
                    return new pr(strA, str13, str11, str113, str, str114, l3, num3, str111, str112, j3, str5);
                }
                book_pic = prVar.l;
                str5 = book_pic;
                String str115 = prVar.d;
                String str116 = prVar.f;
                Long l4 = prVar.g;
                Integer num4 = prVar.f3904h;
                long j4 = prVar.k;
                strA.getClass();
                return new pr(strA, str13, str11, str115, str, str116, l4, num4, str111, str112, j4, str5);
            case 5:
                AppChannelActivity appChannelActivity = (AppChannelActivity) this.b;
                ht htVar = (ht) this.c;
                QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) this.d;
                int i3 = AppChannelActivity.L;
                AppDescImageDetailView appDescImageDetailView = ((m6) appChannelActivity.C()).t;
                int position = htVar.getPosition(holder);
                ObservableArrayList observableArrayList = ((b) appChannelActivity.D()).f1916i;
                appDescImageDetailView.getClass();
                observableArrayList.getClass();
                appDescImageDetailView.setVisibility(0);
                appDescImageDetailView.a();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(appDescImageDetailView.getContext(), R.anim.anim_bottom_in);
                animationLoadAnimation.setDuration(500L);
                appDescImageDetailView.c = animationLoadAnimation;
                appDescImageDetailView.startAnimation(animationLoadAnimation);
                x5b x5bVar = appDescImageDetailView.a;
                if (x5bVar != null) {
                    x5bVar.q.post(new mv(appDescImageDetailView, x5bVar, observableArrayList, position, 0));
                }
                return Unit.a;
            case 6:
                AppChannelActivity appChannelActivity2 = (AppChannelActivity) this.b;
                m6 m6Var = (m6) this.c;
                AppInfoBean appInfoBean = (AppInfoBean) this.d;
                int i4 = AppChannelActivity.L;
                ObservableArrayList observableArrayList2 = ((b) appChannelActivity2.D()).g;
                int size = observableArrayList2.size();
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    if (i6 < size) {
                        T t2 = observableArrayList2.get(i6);
                        i6++;
                        int i7 = i5 + 1;
                        if (i5 < 0) {
                            cd1.n();
                            throw null;
                        }
                        if (Intrinsics.b((AppInfoBean) t2, appInfoBean)) {
                            i2 = i5;
                        } else {
                            i5 = i7;
                        }
                    }
                    int i8 = AppChannelActivity.L;
                    Context context = m6Var.E.getContext();
                    context.getClass();
                    hw6.r0(context, appInfoBean.getApp_id(), i2, "app_download");
                    c.L(i2 + 1, 840, lt8.a, "app_click", appChannelActivity2.F, null, appChannelActivity2.G, appInfoBean.getApp_name(), null);
                    return Unit.a;
                }
            case 7:
                BaseMessageFragment baseMessageFragment = (BaseMessageFragment) this.b;
                ya5 ya5Var = (ya5) this.c;
                MessageInfo messageInfo = (MessageInfo) this.d;
                AppCompatImageView appCompatImageView = ya5Var.t;
                appCompatImageView.getClass();
                baseMessageFragment.v(appCompatImageView, messageInfo);
                return Unit.a;
            case 8:
                BaseMessageFragment baseMessageFragment2 = (BaseMessageFragment) this.b;
                wa5 wa5Var = (wa5) this.c;
                MessageInfo messageInfo2 = (MessageInfo) this.d;
                AppCompatImageView appCompatImageView2 = wa5Var.r;
                appCompatImageView2.getClass();
                baseMessageFragment2.v(appCompatImageView2, messageInfo2);
                return Unit.a;
            case 9:
                BaseMessageFragment baseMessageFragment3 = (BaseMessageFragment) this.b;
                za5 za5Var = (za5) this.c;
                MessageInfo messageInfo3 = (MessageInfo) this.d;
                AppCompatImageView appCompatImageView3 = za5Var.s;
                appCompatImageView3.getClass();
                baseMessageFragment3.v(appCompatImageView3, messageInfo3);
                return Unit.a;
            case 10:
                CatalogRelatedBooksFragment catalogRelatedBooksFragment = (CatalogRelatedBooksFragment) this.b;
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) this.c;
                String str20 = (String) this.d;
                String strB0 = te6.B0(bookDetailSeriesItem);
                if (strB0 != null && strB0.length() != 0 && !strB0.equals(catalogRelatedBooksFragment.f2177h)) {
                    int iF0 = te6.F0(bookDetailSeriesItem);
                    String strC0 = te6.C0(bookDetailSeriesItem);
                    catalogRelatedBooksFragment.v("story_click", strB0);
                    if (te6.l0(bookDetailSeriesItem)) {
                        Context context2 = catalogRelatedBooksFragment.getContext();
                        if (context2 != null) {
                            w childFragmentManager = catalogRelatedBooksFragment.getChildFragmentManager();
                            childFragmentManager.getClass();
                            com.newleaf.app.android.victor.hall.discover.dialog.b.a(context2, childFragmentManager, catalogRelatedBooksFragment.getViewLifecycleOwner().getLifecycle(), "player", strB0, 50015, str20, strC0, "chap_play_scene", null, 512);
                        }
                    } else {
                        try {
                            Activity activityC = os6.a.c("PlayingDetailActivity");
                            if (activityC != null) {
                                activityC.finish();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        FragmentActivity activity2 = catalogRelatedBooksFragment.getActivity();
                        if (activity2 != null) {
                            com.newleaf.app.android.victor.common.a.f(activity2, strB0, iF0, "", null, "player", false, 50015, str20, te6.D0(bookDetailSeriesItem), null, null, strC0, false, 0, 0, null, null, null, null, null, false, false, 536852568);
                        }
                    }
                    break;
                }
                return Unit.a;
            case 11:
                z11 z11Var = (z11) this.b;
                QuickMultiTypeViewHolder2.Holder holder2 = (QuickMultiTypeViewHolder2.Holder) this.c;
                CategoryFilterView categoryFilterView = (CategoryFilterView) this.d;
                z11 z11Var2 = z11Var.d.d;
                if (Intrinsics.b(z11Var2 != null ? z11Var2.b : null, z11Var.b)) {
                    return Unit.a;
                }
                z11Var.d.d = z11Var;
                q bindingAdapter = holder2.getBindingAdapter();
                if (bindingAdapter != null) {
                    bindingAdapter.notifyItemRangeChanged(0, bindingAdapter.getItemCount(), "update");
                }
                Function0<Unit> onClickListener = categoryFilterView.getOnClickListener();
                if (onClickListener != null) {
                    onClickListener.invoke();
                }
                return Unit.a;
            case 12:
                Function0 function0 = (Function0) this.b;
                Fragment fragment = (Fragment) this.c;
                DeleteAccountReplaceableInfo deleteAccountReplaceableInfo = (DeleteAccountReplaceableInfo) this.d;
                function0.invoke();
                FragmentActivity activity3 = fragment.getActivity();
                if (activity3 != null && (replaceableUrl = deleteAccountReplaceableInfo.getReplaceableUrl()) != null) {
                    if (replaceableUrl.length() <= 0) {
                        replaceableUrl = null;
                    }
                    if (replaceableUrl != null) {
                        try {
                            if (deleteAccountReplaceableInfo.getReplaceableType() == 0) {
                                activity3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(replaceableUrl)));
                            } else {
                                Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                                String strL = com.newleaf.app.android.victor.webReward.b.l(v57.p(), replaceableUrl, null, 24);
                                int i9 = RewardWebActivity.H;
                                WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
                                webPageParams.setPageUrl(strL);
                                Unit unit = Unit.a;
                                Intent intent = new Intent(activity3, (Class<?>) RewardWebActivity.class);
                                intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
                                activity3.startActivity(intent);
                            }
                        } catch (Exception e2) {
                            yz0.n(e2, "openReplaceableLink error=", "DeleteAccountTextHelper");
                        }
                    }
                    break;
                }
                return Unit.a;
            case 13:
                bg4 bg4Var = (bg4) this.b;
                QuickMultiTypeViewHolder2.Holder holder3 = (QuickMultiTypeViewHolder2.Holder) this.c;
                qs2 qs2Var = (qs2) this.d;
                c cVar = lt8.a;
                int i10 = bg4Var.a + 1;
                int i11 = bg4Var.c;
                HallBookBean hallBookBean = bg4Var.b;
                cVar.p0("actor", i10, i11, hallBookBean);
                int i12 = FilterRankingBookActivity.G;
                Context context3 = holder3.itemView.getContext();
                context3.getClass();
                int i13 = bg4Var.c;
                int i14 = bg4Var.d;
                int i15 = bg4Var.f3481i;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar2 = qs2Var.a;
                int i16 = cVar2.n;
                Integer ranking_period = hallBookBean.getRanking_period();
                p57.k(context3, null, i13, i15, i14, 2, i16, ranking_period != null ? ranking_period.intValue() : -1, hallBookBean.getRanking_rule(), null, cVar2.l, EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE);
                return Unit.a;
            case 14:
                e eVar = (e) this.b;
                g85 g85Var = (g85) this.c;
                ws2 ws2Var = (ws2) this.d;
                c cVar3 = lt8.a;
                int i17 = eVar.a + 1;
                HallBookBean hallBookBean2 = eVar.b;
                String book_id = hallBookBean2.getBook_id();
                String str21 = book_id == null ? "" : book_id;
                RankTag rank_tag = hallBookBean2.getRank_tag();
                int rankingPeriod = rank_tag != null ? rank_tag.getRankingPeriod() : -1;
                RankTag rank_tag2 = hallBookBean2.getRank_tag();
                c.Q0(cVar3, "popular_post", i17, str21, rankingPeriod, (rank_tag2 == null || (name = rank_tag2.getName()) == null) ? "" : name, 96);
                int i18 = FilterRankingBookActivity.G;
                Context context4 = g85Var.d.getContext();
                context4.getClass();
                int i19 = eVar.c;
                int i20 = eVar.d;
                int i21 = eVar.f3481i;
                int i22 = ws2Var.a.n;
                RankTag rank_tag3 = hallBookBean2.getRank_tag();
                p57.k(context4, null, i19, i21, i20, 1, i22, rank_tag3 != null ? rank_tag3.getRankingPeriod() : -1, 0, null, null, 1794);
                return Unit.a;
            case 15:
                ys2 ys2Var = (ys2) this.b;
                QuickMultiTypeViewHolder2.Holder holder4 = (QuickMultiTypeViewHolder2.Holder) this.c;
                BookDetailSeriesItem bookDetailSeriesItem2 = (BookDetailSeriesItem) this.d;
                f fVar = ys2Var.a;
                if (fVar != null) {
                    int i23 = fVar.c;
                    int position2 = ys2Var.getPosition(holder4);
                    if (position2 != -1) {
                        Object objR = CollectionsKt.R(position2, ys2Var.getAdapter().getItems());
                        BookDetailSeriesItem bookDetailSeriesItem3 = objR instanceof BookDetailSeriesItem ? (BookDetailSeriesItem) objR : null;
                        if (bookDetailSeriesItem3 != null) {
                            bookDetailSeriesItem2 = bookDetailSeriesItem3;
                        }
                    }
                    String strB1 = te6.B0(bookDetailSeriesItem2);
                    if (strB1 != null) {
                        String str22 = strB1.length() > 0 ? strB1 : null;
                        if (str22 != null) {
                            HallBookBean book_info = bookDetailSeriesItem2.getBook_info();
                            com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar4 = ys2Var.c.a;
                            int i24 = cVar4.n;
                            String strS = cVar4.s();
                            if (ys2Var.getPosition(holder4) != -1) {
                                String strK = ji1.k(fVar.d + 1, i23, fVar.a + 1, String.valueOf(i24));
                                c cVar5 = lt8.a;
                                int i25 = fVar.c;
                                String t_book_id = book_info != null ? book_info.getT_book_id() : null;
                                boolean z = te6.F0(bookDetailSeriesItem2) == 2;
                                Integer numValueOf = (book_info == null || (book_mark = book_info.getBook_mark()) == null) ? null : Integer.valueOf(book_mark.getType());
                                String strC1 = te6.C0(bookDetailSeriesItem2);
                                book_pic = book_info != null ? book_info.getBook_pic() : null;
                                String str23 = str22;
                                c.j(cVar5, "discover", str23, "discover", null, i25, 0, t_book_id, null, strK, z, numValueOf, strC1, null, book_pic == null ? "" : book_pic, fVar.l, i24, strS, 4232);
                                if (book_info == null || book_info.is_preview() != 1 || book_info.getHave_trailer()) {
                                    Context context5 = holder4.itemView.getContext();
                                    context5.getClass();
                                    com.newleaf.app.android.victor.common.a.f(context5, str23, te6.F0(bookDetailSeriesItem2), "", null, "discover", false, fVar.c, strK, te6.D0(bookDetailSeriesItem2), null, null, te6.C0(bookDetailSeriesItem2), false, fVar.l, i24, strS, null, null, null, null, false, true, 266582360);
                                } else {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(str23, i23, strK, te6.C0(bookDetailSeriesItem2)));
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            case 16:
                bt2 bt2Var = (bt2) this.b;
                QuickMultiTypeViewHolder2.Holder holder5 = (QuickMultiTypeViewHolder2.Holder) this.c;
                BookDetailSeriesItem bookDetailSeriesItem4 = (BookDetailSeriesItem) this.d;
                f fVar2 = bt2Var.a;
                if (fVar2 != null) {
                    int i26 = fVar2.c;
                    int position3 = bt2Var.getPosition(holder5);
                    if (position3 != -1) {
                        Object objR2 = CollectionsKt.R(position3, bt2Var.getAdapter().getItems());
                        BookDetailSeriesItem bookDetailSeriesItem5 = objR2 instanceof BookDetailSeriesItem ? (BookDetailSeriesItem) objR2 : null;
                        if (bookDetailSeriesItem5 != null) {
                            bookDetailSeriesItem4 = bookDetailSeriesItem5;
                        }
                    }
                    String strB2 = te6.B0(bookDetailSeriesItem4);
                    if (strB2 != null) {
                        String str24 = strB2.length() > 0 ? strB2 : null;
                        if (str24 != null) {
                            HallBookBean book_info2 = bookDetailSeriesItem4.getBook_info();
                            com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar6 = bt2Var.c.a;
                            int i27 = cVar6.n;
                            String strS2 = cVar6.s();
                            if (bt2Var.getPosition(holder5) != -1) {
                                String strK2 = ji1.k(fVar2.d + 1, i26, fVar2.a + 1, String.valueOf(i27));
                                c cVar7 = lt8.a;
                                int i28 = fVar2.c;
                                String t_book_id2 = book_info2 != null ? book_info2.getT_book_id() : null;
                                boolean z2 = te6.F0(bookDetailSeriesItem4) == 2;
                                Integer numValueOf2 = (book_info2 == null || (book_mark2 = book_info2.getBook_mark()) == null) ? null : Integer.valueOf(book_mark2.getType());
                                String strC2 = te6.C0(bookDetailSeriesItem4);
                                book_pic = book_info2 != null ? book_info2.getBook_pic() : null;
                                String str25 = str24;
                                c.j(cVar7, "discover", str25, "discover", null, i28, 0, t_book_id2, null, strK2, z2, numValueOf2, strC2, null, book_pic == null ? "" : book_pic, fVar2.l, i27, strS2, 4232);
                                if (book_info2 == null || book_info2.is_preview() != 1 || book_info2.getHave_trailer()) {
                                    Context context6 = holder5.itemView.getContext();
                                    context6.getClass();
                                    com.newleaf.app.android.victor.common.a.f(context6, str25, te6.F0(bookDetailSeriesItem4), "", null, "discover", false, fVar2.c, strK2, te6.D0(bookDetailSeriesItem4), null, null, te6.C0(bookDetailSeriesItem4), false, fVar2.l, i27, strS2, null, null, null, null, false, true, 266582360);
                                } else {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(str25, i26, strK2, te6.C0(bookDetailSeriesItem4)));
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            case 17:
                et2 et2Var = (et2) this.b;
                QuickMultiTypeViewHolder2.Holder holder6 = (QuickMultiTypeViewHolder2.Holder) this.c;
                HallBookBean hallBookBean3 = (HallBookBean) this.d;
                h hVar = et2Var.a;
                if (hVar != null) {
                    int position4 = et2Var.getPosition(holder6);
                    if (position4 != -1) {
                        Object objR3 = CollectionsKt.R(position4, et2Var.getAdapter().getItems());
                        HallBookBean hallBookBean4 = objR3 instanceof HallBookBean ? (HallBookBean) objR3 : null;
                        if (hallBookBean4 != null) {
                            hallBookBean3 = hallBookBean4;
                        }
                    }
                    String book_id2 = hallBookBean3.getBook_id();
                    String str26 = book_id2.length() > 0 ? book_id2 : null;
                    if (str26 != null) {
                        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar8 = et2Var.b.a;
                        int i29 = cVar8.n;
                        String strS3 = cVar8.s();
                        if (et2Var.getPosition(holder6) != -1) {
                            String strL2 = ji1.l(String.valueOf(i29), hVar.c(), String.valueOf(hVar.b.getSortType()), hVar.d + 1, "-1", false, hVar.c, hVar.a + 1);
                            c cVar9 = lt8.a;
                            int i30 = hVar.c;
                            String t_book_id3 = hallBookBean3.getT_book_id();
                            boolean z3 = hallBookBean3.getBook_type() == 2;
                            BookMarkInfo book_mark3 = hallBookBean3.getBook_mark();
                            Integer numValueOf3 = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null;
                            String report = hallBookBean3.getReport();
                            String book_pic2 = hallBookBean3.getBook_pic();
                            c.j(cVar9, "discover", str26, "discover", null, i30, 0, t_book_id3, null, strL2, z3, numValueOf3, report, null, book_pic2 == null ? "" : book_pic2, hVar.l, i29, strS3, 4232);
                            if (hallBookBean3.is_preview() != 1 || hallBookBean3.getHave_trailer()) {
                                Context context7 = holder6.itemView.getContext();
                                context7.getClass();
                                com.newleaf.app.android.victor.common.a.f(context7, str26, hallBookBean3.getBook_type(), "", null, "discover", false, hVar.c, strL2, hallBookBean3.getStart_play(), null, null, hallBookBean3.getReport(), false, hVar.l, i29, strS3, null, null, null, null, false, true, 266582360);
                            } else {
                                LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(str26, hVar.c, strL2, hallBookBean3.getReport()));
                            }
                        }
                    }
                }
                return Unit.a;
            case 18:
                ht2 ht2Var = (ht2) this.b;
                QuickMultiTypeViewHolder2.Holder holder7 = (QuickMultiTypeViewHolder2.Holder) this.c;
                HallBookBean hallBookBean5 = (HallBookBean) this.d;
                h hVar2 = ht2Var.a;
                if (hVar2 != null) {
                    int position5 = ht2Var.getPosition(holder7);
                    if (position5 != -1) {
                        Object objR4 = CollectionsKt.R(position5, ht2Var.getAdapter().getItems());
                        HallBookBean hallBookBean6 = objR4 instanceof HallBookBean ? (HallBookBean) objR4 : null;
                        if (hallBookBean6 != null) {
                            hallBookBean5 = hallBookBean6;
                        }
                    }
                    String book_id3 = hallBookBean5.getBook_id();
                    String str27 = book_id3.length() > 0 ? book_id3 : null;
                    if (str27 != null) {
                        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar10 = ht2Var.b.a;
                        int i31 = cVar10.n;
                        String strS4 = cVar10.s();
                        if (ht2Var.getPosition(holder7) != -1) {
                            String strL3 = ji1.l(String.valueOf(i31), hVar2.c(), String.valueOf(hVar2.b.getSortType()), hVar2.d + 1, "-1", false, hVar2.c, hVar2.a + 1);
                            c cVar11 = lt8.a;
                            int i32 = hVar2.c;
                            String t_book_id4 = hallBookBean5.getT_book_id();
                            boolean z4 = hallBookBean5.getBook_type() == 2;
                            BookMarkInfo book_mark4 = hallBookBean5.getBook_mark();
                            Integer numValueOf4 = book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : null;
                            String report2 = hallBookBean5.getReport();
                            String book_pic3 = hallBookBean5.getBook_pic();
                            c.j(cVar11, "discover", str27, "discover", null, i32, 0, t_book_id4, null, strL3, z4, numValueOf4, report2, null, book_pic3 == null ? "" : book_pic3, hVar2.l, i31, strS4, 4232);
                            if (hallBookBean5.is_preview() != 1 || hallBookBean5.getHave_trailer()) {
                                Context context8 = holder7.itemView.getContext();
                                context8.getClass();
                                com.newleaf.app.android.victor.common.a.f(context8, str27, hallBookBean5.getBook_type(), "", null, "discover", false, hVar2.c, strL3, hallBookBean5.getStart_play(), null, null, hallBookBean5.getReport(), false, hVar2.l, i31, strS4, null, null, null, null, false, true, 266582360);
                            } else {
                                LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(str27, hVar2.c, strL3, hallBookBean5.getReport()));
                            }
                        }
                    }
                }
                return Unit.a;
            case 19:
                d dVar = (d) this.b;
                QuickMultiTypeViewHolder2.Holder holder8 = (QuickMultiTypeViewHolder2.Holder) this.c;
                com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar2 = (com.newleaf.app.android.victor.hall.discover.viewmodel.d) this.d;
                HallBookBean hallBookBean7 = dVar2.b;
                c cVar12 = lt8.a;
                int i33 = dVar2.a + 1;
                String book_id4 = hallBookBean7.getBook_id();
                Integer ranking_period2 = hallBookBean7.getRanking_period();
                c.Q0(cVar12, "view_ranking", i33, book_id4, ranking_period2 != null ? ranking_period2.intValue() : -1, null, 112);
                int i34 = FilterRankingBookActivity.G;
                Context context9 = holder8.itemView.getContext();
                context9.getClass();
                int i35 = dVar2.c;
                int i36 = dVar2.d;
                int i37 = dVar2.f3481i;
                int i38 = dVar.a.n;
                Integer ranking_period3 = hallBookBean7.getRanking_period();
                p57.k(context9, null, i35, i37, i36, 2, i38, ranking_period3 != null ? ranking_period3.intValue() : -1, hallBookBean7.getRanking_rule(), null, null, 1538);
                return Unit.a;
            case 20:
                wt2 wt2Var = (wt2) this.b;
                QuickMultiTypeViewHolder2.Holder holder9 = (QuickMultiTypeViewHolder2.Holder) this.c;
                HallBookBean hallBookBean8 = (HallBookBean) this.d;
                com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar3 = wt2Var.a;
                if (dVar3 != null) {
                    int position6 = wt2Var.getPosition(holder9);
                    if (position6 != -1) {
                        Object objR5 = CollectionsKt.R(position6, wt2Var.getAdapter().getItems());
                        HallBookBean hallBookBean9 = objR5 instanceof HallBookBean ? (HallBookBean) objR5 : null;
                        if (hallBookBean9 != null) {
                            hallBookBean8 = hallBookBean9;
                        }
                    }
                    HallBookBean hallBookBean10 = dVar3.b;
                    com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar13 = wt2Var.b.a;
                    int i39 = cVar13.n;
                    String strS5 = cVar13.s();
                    int i40 = dVar3.d + 1;
                    int i41 = dVar3.c;
                    int i42 = dVar3.a + 1;
                    String strValueOf = String.valueOf(i39);
                    String title = hallBookBean10.getTitle();
                    if (title == null) {
                        title = "-1";
                    }
                    Integer ranking_period4 = hallBookBean10.getRanking_period();
                    String strL4 = ji1.l(strValueOf, title, String.valueOf(ranking_period4 != null ? ranking_period4.intValue() : -1), i40, "-1", false, i41, i42);
                    c cVar14 = lt8.a;
                    String book_id5 = hallBookBean8.getBook_id();
                    int i43 = dVar3.c;
                    String t_book_id5 = hallBookBean8.getT_book_id();
                    boolean z5 = hallBookBean8.getBook_type() == 2;
                    BookMarkInfo book_mark5 = hallBookBean8.getBook_mark();
                    c.j(cVar14, "discover", book_id5, "discover", null, i43, 0, t_book_id5, null, strL4, z5, book_mark5 != null ? Integer.valueOf(book_mark5.getType()) : null, hallBookBean8.getReport(), null, null, dVar3.l, i39, strS5, 12424);
                    Context context10 = holder9.itemView.getContext();
                    context10.getClass();
                    com.newleaf.app.android.victor.common.a.f(context10, hallBookBean8.getBook_id(), hallBookBean8.getBook_type(), "", null, "discover", false, dVar3.c, strL4, hallBookBean8.getStart_play(), null, null, hallBookBean8.getReport(), false, dVar3.l, i39, strS5, null, null, null, null, false, true, 266582360);
                }
                return Unit.a;
            case 21:
                kg4 kg4Var = (kg4) this.b;
                View view = (View) this.c;
                fo2 fo2Var = (fo2) this.d;
                HallBookShelf hallBookShelf = kg4Var.b;
                Iterable books = hallBookShelf.getBooks();
                if (books == null) {
                    books = EmptyList.INSTANCE;
                }
                int i44 = SeeAllActivity.M;
                Context context11 = view.getContext();
                context11.getClass();
                int bs_id = hallBookShelf.getBs_id();
                String bookshelf_name = hallBookShelf.getBookshelf_name();
                String str28 = bookshelf_name == null ? "" : bookshelf_name;
                int i45 = kg4Var.c;
                String strU = CollectionsKt.U(books, ",", null, null, new ls1(11), 30);
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar15 = fo2Var.c;
                h36.o(context11, bs_id, str28, i45, 1, strU, cVar15.n, cVar15.l, hallBookShelf.getBatchId(), true, 2);
                c.S(lt8.a, "main_scene", "view_all_click", null, null, null, hallBookShelf.getBs_id(), 92);
                return Unit.a;
            case 22:
                kg4 kg4Var2 = (kg4) this.b;
                View view2 = (View) this.c;
                fo2 fo2Var2 = (fo2) this.d;
                HallBookShelf hallBookShelf2 = kg4Var2.b;
                Iterable books2 = hallBookShelf2.getBooks();
                if (books2 == null) {
                    books2 = EmptyList.INSTANCE;
                }
                int i46 = SeeAllActivity.M;
                Context context12 = view2.getContext();
                context12.getClass();
                int bs_id2 = hallBookShelf2.getBs_id();
                String bookshelf_name2 = hallBookShelf2.getBookshelf_name();
                String str29 = bookshelf_name2 == null ? "" : bookshelf_name2;
                int i47 = kg4Var2.c;
                String strU2 = CollectionsKt.U(books2, ",", null, null, new ls1(14), 30);
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar16 = fo2Var2.c;
                h36.o(context12, bs_id2, str29, i47, 1, strU2, cVar16.n, cVar16.l, hallBookShelf2.getBatchId(), true, 2);
                c.S(lt8.a, "main_scene", "view_all_click", null, null, null, hallBookShelf2.getBs_id(), 92);
                return Unit.a;
            case 23:
                VoteHead voteHead = (VoteHead) this.b;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = (EpisodeVoteFragmentV2) this.c;
                pg5 pg5Var = (pg5) this.d;
                String book_id6 = voteHead.getBook_id();
                if (book_id6 != null && book_id6.length() != 0) {
                    Arguments arguments = ((com.newleaf.app.android.victor.common.vote.v2.d) episodeVoteFragmentV2.l()).f1944h;
                    int i48 = (arguments == null || !arguments.getIsHall()) ? 95201 : 95203;
                    Context context13 = pg5Var.r.getContext();
                    context13.getClass();
                    com.newleaf.app.android.victor.common.a.f(context13, voteHead.getBook_id(), voteHead.getBook_type(), null, null, lt8.a.a, false, i48, ji1.j(-1, i48, -1), voteHead.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                return Unit.a;
            case 24:
                FilterTagBookActivity filterTagBookActivity = (FilterTagBookActivity) this.b;
                HallBookBean hallBookBean11 = (HallBookBean) this.c;
                v85 v85Var = (v85) this.d;
                int i49 = FilterTagBookActivity.H;
                ImageView imageView = v85Var.q;
                imageView.getClass();
                filterTagBookActivity.M(hallBookBean11, imageView, false);
                return Unit.a;
            case 25:
                nn3 nn3Var = (nn3) this.b;
                HallBookBean hallBookBean12 = (HallBookBean) this.c;
                w85 w85Var = (w85) this.d;
                ya yaVar = nn3Var.b;
                ImageView imageView2 = w85Var.r;
                imageView2.getClass();
                yaVar.invoke(hallBookBean12, imageView2);
                return Unit.a;
            case 26:
                nn3 nn3Var2 = (nn3) this.b;
                nn3Var2.a.invoke((HallBookBean) this.c, Integer.valueOf(nn3Var2.getPosition((QuickMultiTypeViewHolder2.Holder) this.d)));
                return Unit.a;
            case 27:
                return a();
            case 28:
                return b();
            default:
                com.newleaf.app.android.victor.library.viewmodel.c cVar17 = (com.newleaf.app.android.victor.library.viewmodel.c) this.b;
                String str30 = (String) this.d;
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) this.c;
                cVar17.l(str30, CollectionsKt.t0(myListBooksEditView.y), myListBooksEditView.x);
                return Unit.a;
        }
    }

    public /* synthetic */ we(Object obj, String str, int i2, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }
}
