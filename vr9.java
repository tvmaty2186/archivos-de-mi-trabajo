package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.aliyun.player.nativeclass.TrackInfo;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.moloco.sdk.internal.d;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.t;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.HistoryVotedItem;
import com.newleaf.app.android.victor.common.vote.VoteEpisodeItem;
import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import com.newleaf.app.android.victor.common.vote.c;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.newunlock.VipListViewStyle3;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import com.newleaf.app.android.victor.splash.a;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.TestPlayerView;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.vip.VipTipsReplaceEntry;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.newleaf.app.android.victor.webReward.b;
import io.ktor.http.Url;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vr9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vr9(Function1 function1, VipSkuDetail vipSkuDetail) {
        this.a = 18;
        this.c = function1;
        this.b = vipSkuDetail;
    }

    /* JADX WARN: Code duplicated, block: B:272:0x06ac  */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        bt1 bt1Var;
        Function1<UgcDraftBook, Unit> onRemoveClick;
        String str;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        Account account3;
        ix1 ix1Var;
        ix1 ix1Var2;
        String str2;
        ix1 ix1Var3;
        String str3;
        bb3 bb3Var;
        qr5 lifecycle;
        int i2 = -1;
        i = -1;
        int i3 = -1;
        Object[] objArr = 0;
        z = false;
        boolean z = false;
        otpSource = 0;
        otpSource = 0;
        int otpSource = 0;
        int i4 = 0;
        objArr = 0;
        lifecycle$StateB = null;
        Lifecycle$State lifecycle$StateB = null;
        int i5 = 1;
        switch (this.a) {
            case 0:
                gs9 gs9Var = (gs9) this.b;
                Function1 function1 = (Function1) this.c;
                ab6 ab6Var = ct1.a;
                if (ab6Var.B().containsKey(1000)) {
                    Object obj = ab6Var.B().get(1000);
                    obj.getClass();
                    bt1Var = (bt1) obj;
                } else {
                    bt1Var = new bt1(1000);
                    ab6Var.B().put(1000, bt1Var);
                }
                bt1Var.d(gs9Var);
                function1.invoke(SplashScreenManage$SplashAdAction.SKIP);
                return Unit.a;
            case 1:
                a aVar = (a) this.b;
                Function0 function0 = (Function0) this.c;
                if (!aVar.c) {
                    aVar.c = true;
                    function0.invoke();
                }
                return Unit.a;
            case 2:
                nt9 nt9Var = (nt9) this.b;
                xg6 xg6Var = (xg6) this.c;
                if (nt9Var.f) {
                    String strOptString = nt9Var.c.e.optString("memory_level");
                    nt9Var.c.e.put("memory_level", xg6Var.a).put("memory_level_source", xg6Var.f4565h).put("memory_level_elapsed_ms", xg6Var.g).put("memory_limit_mb", xg6Var.f / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED).put("system_memory", new JSONObject().put("available_bytes", xg6Var.b).put(DownloadModel.TOTAL_BYTES, xg6Var.c).put("low_memory", xg6Var.d).put("low_memory_threshold_bytes", xg6Var.f4566i).put("captured_elapsed_ms", xg6Var.g).put("source", "activity_manager_memory_info"));
                    List listI = cd1.i("normal", "warn", "urgent", "critical", "terminal");
                    if (!Intrinsics.b(strOptString, xg6Var.a) || listI.indexOf(xg6Var.a) >= 2) {
                        nt9Var.c.b();
                    } else {
                        vq vqVar = nt9Var.f3754h;
                        if (vqVar == null) {
                            Intrinsics.h("context");
                            throw null;
                        }
                        if (!vqVar.l.g.a) {
                            nt9Var.c.b();
                        }
                    }
                }
                return Unit.a;
            case 3:
                nt9 nt9Var2 = (nt9) this.b;
                as5 as5Var = (as5) this.c;
                if (nt9Var2.f && nt9Var2.c.f != as5Var.a) {
                    objArr = 1;
                }
                if (nt9Var2.f) {
                    us usVar = nt9Var2.c;
                    if (objArr != 0) {
                        usVar.a(as5Var.d, as5Var.c, as5Var.a);
                    } else {
                        usVar.e.put("page", as5Var.c);
                    }
                }
                if (objArr != 0 || nt9Var2.k == null) {
                    nt9Var2.f();
                }
                return Unit.a;
            case 4:
                StoreOldFragment storeOldFragment = (StoreOldFragment) this.b;
                je5 je5Var = (je5) this.c;
                FragmentActivity activity = storeOldFragment.getActivity();
                if (activity != null) {
                    String string = activity.getString(R.string.balance_explain);
                    string.getClass();
                    fx fxVar = new fx(activity, i5);
                    fxVar.i(R.layout.dialog_earn_rewards_rulse);
                    razerdp.basepopup.a aVar2 = fxVar.c;
                    aVar2.z = null;
                    aVar2.q = true;
                    int color = Color.parseColor("#00000000");
                    razerdp.basepopup.a aVar3 = fxVar.c;
                    aVar3.z = new ColorDrawable(color);
                    aVar3.q = true;
                    fxVar.c.w = 81;
                    TextView textView = (TextView) fxVar.c(R.id.tv_tips);
                    textView.getClass();
                    textView.setText(string);
                    fxVar.j(je5Var.t);
                }
                return Unit.a;
            case 5:
                TestPlayerView testPlayerView = (TestPlayerView) this.b;
                TrackInfo trackInfo = (TrackInfo) this.c;
                Function1<TrackInfo, Unit> onClickItem = testPlayerView.getOnClickItem();
                if (onClickItem != null) {
                    onClickItem.invoke(trackInfo);
                }
                return Unit.a;
            case 6:
                UgcRemoveSeriesFragment ugcRemoveSeriesFragment = (UgcRemoveSeriesFragment) this.b;
                UgcDraftBook ugcDraftBook = (UgcDraftBook) this.c;
                LinkedHashSet linkedHashSet = ugcRemoveSeriesFragment.f2301i;
                if (!linkedHashSet.remove(ugcDraftBook.getBookId())) {
                    linkedHashSet.add(ugcDraftBook.getBookId());
                }
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = ugcRemoveSeriesFragment.j;
                if (observableListMultiTypeAdapter != null) {
                    ObservableArrayList observableArrayList = ugcRemoveSeriesFragment.f2300h;
                    int size = observableArrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        T t = observableArrayList.get(i6);
                        i6++;
                        if (Intrinsics.b(((UgcDraftBook) t).getBookId(), ugcDraftBook.getBookId())) {
                            i2 = i4;
                            break;
                        }
                        i4++;
                    }
                    observableListMultiTypeAdapter.notifyItemChanged(i2);
                }
                ugcRemoveSeriesFragment.v();
                return Unit.a;
            case 7:
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) this.b;
                UgcDraftBook ugcDraftBook2 = (UgcDraftBook) this.c;
                if (ugcSelectedPanelView.x && (onRemoveClick = ugcSelectedPanelView.getOnRemoveClick()) != null) {
                    onRemoveClick.invoke(ugcDraftBook2);
                }
                return Unit.a;
            case 8:
                ((c47) this.b).invoke((VipSkuDetail) this.c);
                return Unit.a;
            case 9:
                ((c47) this.b).invoke((VipSkuDetail) this.c);
                return Unit.a;
            case 10:
                return Url.encodedPath_delegate$lambda$3((List) this.b, (Url) this.c);
            case 11:
                View view = (View) this.b;
                Function0 function2 = (Function0) this.c;
                goa.i(view);
                function2.invoke();
                return Unit.a;
            case 12:
                VipListViewStyle3 vipListViewStyle3 = (VipListViewStyle3) this.b;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) this.c;
                Function1 function3 = vipListViewStyle3.b;
                if (function3 != null) {
                    function3.invoke(vipSkuDetail);
                }
                return Unit.a;
            case 13:
                VipListViewV2 vipListViewV2 = (VipListViewV2) this.b;
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) this.c;
                Function1 function4 = vipListViewV2.c;
                if (function4 != null) {
                    function4.invoke(vipSkuDetail2);
                }
                return Unit.a;
            case 14:
                VipListViewV2 vipListViewV3 = (VipListViewV2) this.b;
                ngb ngbVar = (ngb) this.c;
                ViewParent parent = vipListViewV3.getParent();
                ViewParent parent2 = parent != null ? parent.getParent() : null;
                MaxHeightRecyclerView maxHeightRecyclerView = parent2 instanceof MaxHeightRecyclerView ? (MaxHeightRecyclerView) parent2 : null;
                if (maxHeightRecyclerView != null) {
                    maxHeightRecyclerView.setMaxHeight(maxHeightRecyclerView.getMeasuredHeight());
                }
                vipListViewV3.a.setNewData(vipListViewV3.d(!ngbVar.a));
                vipListViewV3.addOnLayoutChangeListener(new qh(vipListViewV3, 16));
                return Unit.a;
            case 15:
                VipListViewV3 vipListViewV4 = (VipListViewV3) this.b;
                ugb ugbVar = (ugb) this.c;
                ViewParent parent3 = vipListViewV4.getParent();
                ViewParent parent4 = parent3 != null ? parent3.getParent() : null;
                MaxHeightRecyclerView maxHeightRecyclerView2 = parent4 instanceof MaxHeightRecyclerView ? (MaxHeightRecyclerView) parent4 : null;
                if (maxHeightRecyclerView2 != null) {
                    maxHeightRecyclerView2.setMaxHeight(maxHeightRecyclerView2.getMeasuredHeight());
                }
                vipListViewV4.a.setNewData(vipListViewV4.d(vipListViewV4.getVipFoldingMax(), !ugbVar.a, vipListViewV4.getVipFolding()));
                vipListViewV4.addOnLayoutChangeListener(new qh(vipListViewV4, 17));
                return Unit.a;
            case 16:
                VipTipsReplaceEntry vipTipsReplaceEntry = (VipTipsReplaceEntry) this.b;
                VipMainActivityV2 vipMainActivityV2 = (VipMainActivityV2) this.c;
                String linkUrl = vipTipsReplaceEntry.getLinkUrl();
                if (linkUrl != null) {
                    try {
                        vipMainActivityV2.N = false;
                        if (vipTipsReplaceEntry.getJumpType() == 0) {
                            vipMainActivityV2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(linkUrl)));
                        } else {
                            Lazy lazy = b.d;
                            String strL = b.l(v57.p(), linkUrl, null, 24);
                            int i7 = RewardWebActivity.H;
                            WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
                            webPageParams.setPageUrl(strL);
                            Unit unit = Unit.a;
                            Intent intent = new Intent(vipMainActivityV2, (Class<?>) RewardWebActivity.class);
                            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
                            vipMainActivityV2.T.b(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        vipMainActivityV2.N = true;
                    }
                    int i8 = VipMainActivityV2.W;
                    com.newleaf.app.android.victor.vip.v2.a aVar4 = (com.newleaf.app.android.victor.vip.v2.a) vipMainActivityV2.D();
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("_action", "cancel_sub_link_click");
                        linkedHashMap.put("_app_sku", -1);
                        linkedHashMap.put("_channel_sku", "-1");
                        linkedHashMap.put("price", -1);
                        switch (aVar4.n) {
                            case 107:
                                str = "clarity_panel";
                                break;
                            case 108:
                                str = "in_stream_ad";
                                break;
                            case 109:
                                str = "push_landing";
                                break;
                            case 110:
                            default:
                                str = aVar4.q;
                                break;
                            case 111:
                                str = "unlock_panel";
                                break;
                            case 112:
                                str = "library_main";
                                break;
                        }
                        linkedHashMap.put("appEntry", str);
                        l lVar = xxa.a;
                        linkedHashMap.put("sub_type", Integer.valueOf(lVar.x()));
                        linkedHashMap.put("trace_id", "");
                        VipMainInfoResp vipMainInfoResp = aVar4.t;
                        if (vipMainInfoResp != null && (account3 = vipMainInfoResp.getAccount()) != null) {
                            linkedHashMap.put("is_auto_renewal", Integer.valueOf(account3.is_vip_renew()));
                        }
                        UserInfo userInfoB = lVar.B();
                        linkedHashMap.put("opt_type", Integer.valueOf((userInfoB == null || (user_info2 = userInfoB.getUser_info()) == null || (account2 = user_info2.getAccount()) == null) ? 0 : account2.getOtpVipType()));
                        UserInfo userInfoB2 = lVar.B();
                        if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null && (account = user_info.getAccount()) != null) {
                            otpSource = account.getOtpSource();
                        }
                        linkedHashMap.put("opt_source", Integer.valueOf(otpSource));
                        lt8.a.v0("m_custom_event", "my_vip_page_click", linkedHashMap);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    break;
                }
                return Unit.a;
            case 17:
                return VipSubscribeVideoCardView.u((VipSubscribeVideoCardView) this.b, (VipSubscribeVideoCardContent) this.c);
            case 18:
                Function1 function5 = (Function1) this.c;
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) this.b;
                if (function5 != null) {
                    function5.invoke(vipSkuDetail3);
                }
                return Unit.a;
            case 19:
                ejb ejbVar = (ejb) this.b;
                zm2 zm2Var = (zm2) this.c;
                if (ejbVar.f2686h.getRemind_status() == 1 || zm2Var.s.getAlpha() != 1.0f) {
                    return Unit.a;
                }
                com.newleaf.app.android.victor.common.vote.v2.a aVar5 = new com.newleaf.app.android.victor.common.vote.v2.a(i5, ejbVar, zm2Var);
                Activity activityD = os6.a.d();
                AppCompatActivity appCompatActivity = activityD instanceof AppCompatActivity ? (AppCompatActivity) activityD : null;
                if (appCompatActivity != null) {
                    so7 so7VarE0 = tv.E(appCompatActivity).e0("android.permission.POST_NOTIFICATIONS");
                    int i9 = 6;
                    if (Build.VERSION.SDK_INT >= 33) {
                        so7VarE0.p = new xw6(appCompatActivity, i9);
                    } else {
                        so7VarE0.o = new xw6(appCompatActivity, 7);
                    }
                    so7VarE0.f(new eya(aVar5, i9));
                }
                return Unit.a;
            case 20:
                BookVoteBean bookVoteBean = (BookVoteBean) this.b;
                c cVar = (c) this.c;
                ActivityInfo web_vote_task_info = bookVoteBean.getWeb_vote_task_info();
                if (web_vote_task_info != null && (bb3Var = cVar.o) != null) {
                    bb3Var.invoke(web_vote_task_info);
                }
                Arguments arguments = cVar.a.f1944h;
                boolean isFromPlayer = arguments != null ? arguments.getIsFromPlayer() : false;
                String str4 = isFromPlayer ? "chap_play_scene" : "main_scene";
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String str5 = cVar2.a;
                String str6 = (!isFromPlayer || (ix1Var3 = cVar2.f2314i) == null || (str3 = ix1Var3.a) == null) ? "" : str3;
                String str7 = (!isFromPlayer || (ix1Var2 = cVar2.f2314i) == null || (str2 = ix1Var2.b) == null) ? "" : str2;
                if (isFromPlayer && (ix1Var = cVar2.f2314i) != null) {
                    i3 = ix1Var.c;
                }
                p57.p("get_more_vote_click", str4, str5, str6, str7, i3, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                return Unit.a;
            case 21:
                VoteCurrentRankingFragment voteCurrentRankingFragment = (VoteCurrentRankingFragment) this.b;
                VoteEpisodeItem voteEpisodeItem = (VoteEpisodeItem) this.c;
                w childFragmentManager = voteCurrentRankingFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                EpisodeVoteDialog episodeVoteDialog = new EpisodeVoteDialog();
                Bundle bundle = new Bundle();
                Arguments arguments2 = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                arguments2.setShowViewFullRank(false);
                String book_id = voteEpisodeItem.getBook_id();
                if (book_id == null) {
                    book_id = "";
                }
                arguments2.setBookId(book_id);
                String vote_id = voteEpisodeItem.getVote_id();
                if (vote_id == null) {
                    vote_id = "";
                }
                arguments2.setVoteId(vote_id);
                arguments2.setCoverClickable(true);
                Arguments arguments3 = voteCurrentRankingFragment.v().f1943i;
                arguments2.setHall(arguments3 != null ? arguments3.getIsHall() : false);
                Unit unit2 = Unit.a;
                bundle.putParcelable("argument_extra", arguments2);
                episodeVoteDialog.setArguments(bundle);
                episodeVoteDialog.D(childFragmentManager);
                String str8 = lt8.a.a;
                String book_id2 = voteEpisodeItem.getBook_id();
                p57.p("ranking_click", "main_scene", str8, book_id2 == null ? "" : book_id2, null, 0, 0, 0, 0, 0, voteEpisodeItem.getRank(), null, null, null, 0, 31728);
                return Unit.a;
            case 22:
                VoteHistoryFragment voteHistoryFragment = (VoteHistoryFragment) this.b;
                HistoryVotedItem historyVotedItem = (HistoryVotedItem) this.c;
                w childFragmentManager2 = voteHistoryFragment.getChildFragmentManager();
                childFragmentManager2.getClass();
                EpisodeVoteDialog episodeVoteDialog2 = new EpisodeVoteDialog();
                Bundle bundle2 = new Bundle();
                Arguments arguments4 = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                arguments4.setShowViewFullRank(false);
                String book_id3 = historyVotedItem.getBook_id();
                if (book_id3 == null) {
                    book_id3 = "";
                }
                arguments4.setBookId(book_id3);
                String vote_id2 = historyVotedItem.getVote_id();
                if (vote_id2 == null) {
                    vote_id2 = "";
                }
                arguments4.setVoteId(vote_id2);
                arguments4.setCoverClickable(true);
                Arguments arguments5 = voteHistoryFragment.v().f1943i;
                arguments4.setHall(arguments5 != null ? arguments5.getIsHall() : false);
                Unit unit3 = Unit.a;
                bundle2.putParcelable("argument_extra", arguments4);
                episodeVoteDialog2.setArguments(bundle2);
                episodeVoteDialog2.D(childFragmentManager2);
                String str9 = lt8.a.a;
                String book_id4 = historyVotedItem.getBook_id();
                p57.p("ranking_click", "main_scene", str9, book_id4 == null ? "" : book_id4, null, 0, 0, 0, 0, 0, historyVotedItem.getRank(), null, null, null, 0, 31728);
                return Unit.a;
            case 23:
                VoteWinnerItemV2 voteWinnerItemV2 = (VoteWinnerItemV2) this.b;
                VotePreviousWinsFragment votePreviousWinsFragment = (VotePreviousWinsFragment) this.c;
                String vote_id3 = voteWinnerItemV2.getVote_id();
                if (vote_id3 != null) {
                    com.newleaf.app.android.victor.common.vote.v2.c cVarV = votePreviousWinsFragment.v();
                    String title = voteWinnerItemV2.getTitle();
                    cVarV.l(vote_id3, title != null ? title : "");
                    p57.p("past_ranking_click", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, voteWinnerItemV2.getVote_id(), null, null, 0, 30712);
                }
                return Unit.a;
            case 24:
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) this.b;
                ds5 ds5Var = (ds5) this.c;
                if (!appCompatActivity2.isDestroyed()) {
                    if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
                        lifecycle$StateB = lifecycle.b();
                    }
                    if (lifecycle$StateB == Lifecycle$State.RESUMED) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 25:
                FrameLayout frameLayout = (FrameLayout) this.b;
                d dVar = (d) this.c;
                WeakHashMap weakHashMap = d7b.a;
                if (frameLayout.isAttachedToWindow()) {
                    d.a(dVar, frameLayout);
                } else {
                    frameLayout.addOnAttachStateChangeListener(new com.moloco.sdk.internal.c(frameLayout, dVar, frameLayout));
                }
                return Unit.a;
            case 26:
                ((MolocoInitializationListener) this.b).onMolocoInitializationStatus((MolocoInitStatus) this.c);
                return Unit.a;
            case 27:
                return U$a.a((View) this.b, (s) this.c);
            case 28:
                return U$b.a((qr5) this.b, (t) this.c);
            default:
                String str10 = (String) this.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) this.c;
                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a(str10, aVar6.b, aVar6.d);
        }
    }

    public /* synthetic */ vr9(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
