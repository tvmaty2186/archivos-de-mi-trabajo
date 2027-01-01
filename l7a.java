package defpackage;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.cms.ad.sdk.api.UmpCallback;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.VoteRuleDialog;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.a;
import com.newleaf.app.android.victor.player.newunlock.VipListViewStyle3;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.preference.PreferenceTagInfo;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.webReward.SecondaryPageParams;
import com.newleaf.app.android.victor.webReward.ShareContentParams;
import com.newleaf.app.android.victor.webReward.StarMobiAdsTaskParams;
import com.newleaf.app.android.victor.webReward.WebShareReport;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.services.core.di.UnityAdsModule;
import defpackage.rea;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l7a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l7a(e eVar, EpisodeEntity episodeEntity) {
        this.a = 14;
        this.b = episodeEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        mr6 mr6Var;
        String sceneName;
        String pageName;
        String story_id;
        String chap_id;
        String t_book_id;
        String play_trace_id;
        String user_scene;
        String report_info;
        int i2 = this.a;
        final int i3 = 0;
        String str = "";
        final int i4 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj2;
                ((ErrException) obj).getClass();
                aVar.f2205h.clear();
                aVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                aVar.f2206i = false;
                return Unit.a;
            case 1:
                yka ykaVar = (yka) obj2;
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                d81.a(d81Var, "first", ykaVar.a.getDescriptor());
                d81.a(d81Var, "second", ykaVar.b.getDescriptor());
                d81.a(d81Var, "third", ykaVar.c.getDescriptor());
                return Unit.a;
            case 2:
                final UgcRemoveSeriesFragment ugcRemoveSeriesFragment = (UgcRemoveSeriesFragment) obj2;
                v17 v17Var = (v17) obj;
                v17Var.getClass();
                v17Var.a = ugcRemoveSeriesFragment.getString(R.string.ugc_remove_confirm_title);
                v17Var.b = ugcRemoveSeriesFragment.getString(R.string.ugc_remove_confirm_content);
                v17Var.c = ugcRemoveSeriesFragment.getString(R.string.ugc_cancel);
                v17Var.d = ugcRemoveSeriesFragment.getString(R.string.ugc_remove);
                v17Var.f = new Function0() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.remove.a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i3;
                        UgcRemoveSeriesFragment ugcRemoveSeriesFragment2 = ugcRemoveSeriesFragment;
                        switch (i5) {
                            case 0:
                                Lazy lazy = c.a;
                                c.a(new UgcRemoveSeriesFragment$reportPageClick$1("cancel_remove_click", ugcRemoveSeriesFragment2, null));
                                break;
                            default:
                                Lazy lazy2 = c.a;
                                c.a(new UgcRemoveSeriesFragment$reportPageClick$1("confirm_remove_click", ugcRemoveSeriesFragment2, null));
                                com.newleaf.app.android.victor.profile.ugcPlayList.a aVar2 = (com.newleaf.app.android.victor.profile.ugcPlayList.a) ugcRemoveSeriesFragment2.g.getValue();
                                LinkedHashSet linkedHashSet = ugcRemoveSeriesFragment2.f2301i;
                                linkedHashSet.getClass();
                                ObservableArrayList observableArrayList = aVar2.l;
                                int size = observableArrayList.size() - 1;
                                if (size >= 0) {
                                    while (true) {
                                        int i6 = size - 1;
                                        if (linkedHashSet.contains(((UgcDraftBook) observableArrayList.get(size)).getBookId())) {
                                            observableArrayList.remove(size);
                                        }
                                        if (i6 < 0) {
                                            break;
                                        }
                                        size = i6;
                                    }
                                }
                                aVar2.n();
                                FragmentActivity activity = ugcRemoveSeriesFragment2.getActivity();
                                UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
                                if (ugcPlaylistPublishActivity != null) {
                                    ugcPlaylistPublishActivity.K();
                                }
                                rea.g(R.string.ugc_series_removed_toast);
                                break;
                        }
                        return Unit.a;
                    }
                };
                v17Var.g = new Function0() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.remove.a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        UgcRemoveSeriesFragment ugcRemoveSeriesFragment2 = ugcRemoveSeriesFragment;
                        switch (i5) {
                            case 0:
                                Lazy lazy = c.a;
                                c.a(new UgcRemoveSeriesFragment$reportPageClick$1("cancel_remove_click", ugcRemoveSeriesFragment2, null));
                                break;
                            default:
                                Lazy lazy2 = c.a;
                                c.a(new UgcRemoveSeriesFragment$reportPageClick$1("confirm_remove_click", ugcRemoveSeriesFragment2, null));
                                com.newleaf.app.android.victor.profile.ugcPlayList.a aVar2 = (com.newleaf.app.android.victor.profile.ugcPlayList.a) ugcRemoveSeriesFragment2.g.getValue();
                                LinkedHashSet linkedHashSet = ugcRemoveSeriesFragment2.f2301i;
                                linkedHashSet.getClass();
                                ObservableArrayList observableArrayList = aVar2.l;
                                int size = observableArrayList.size() - 1;
                                if (size >= 0) {
                                    while (true) {
                                        int i6 = size - 1;
                                        if (linkedHashSet.contains(((UgcDraftBook) observableArrayList.get(size)).getBookId())) {
                                            observableArrayList.remove(size);
                                        }
                                        if (i6 < 0) {
                                            break;
                                        }
                                        size = i6;
                                    }
                                }
                                aVar2.n();
                                FragmentActivity activity = ugcRemoveSeriesFragment2.getActivity();
                                UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
                                if (ugcPlaylistPublishActivity != null) {
                                    ugcPlaylistPublishActivity.K();
                                }
                                rea.g(R.string.ugc_series_removed_toast);
                                break;
                        }
                        return Unit.a;
                    }
                };
                return Unit.a;
            case 3:
                return UmpManager.outCheckUmp$lambda$0((UmpCallback) obj2, (CoroutineResult) obj);
            case 4:
                return UnityAdsModule.publicApiJob$lambda$1$lambda$0((DiagnosticEventRepository) obj2, (Throwable) obj);
            case 5:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                ((c47) obj2).invoke(subscriptionCouponInfo);
                return Unit.a;
            case 6:
                ((jc5) obj2).v.setText(mq5.f(((Integer) obj).intValue()));
                return Unit.a;
            case 7:
                ((ze5) obj2).s.setText(mq5.f(((Integer) obj).intValue()));
                return Unit.a;
            case 8:
                bua buaVar = (bua) obj2;
                v23 v23Var = (v23) obj;
                v23Var.getClass();
                v23Var.a(String.valueOf(buaVar.d), new s8a(26));
                v23Var.a(" ", new s8a(27));
                String strO = buaVar.d > 1 ? ji1.o(R.string.coins) : ji1.o(R.string.coin);
                strO.getClass();
                v23Var.a(strO, new s8a(28));
                return Unit.a;
            case 9:
                ((ErrException) obj).getClass();
                ((yy8) obj2).invoke();
                return Unit.a;
            case 10:
                ((ErrException) obj).getClass();
                ((ohb) obj2).invoke();
                return Unit.a;
            case 11:
                ((ErrException) obj).getClass();
                ((li1) obj2).invoke();
                return Unit.a;
            case 12:
                ((ErrException) obj).getClass();
                ((uy7) obj2).invoke();
                return Unit.a;
            case 13:
                RealCall realCall = (RealCall) obj2;
                if (((Throwable) obj) instanceof CancellationException) {
                    realCall.cancel();
                }
                return Unit.a;
            case 14:
                EpisodeEntity episodeEntity = (EpisodeEntity) obj;
                episodeEntity.getClass();
                return Boolean.valueOf(e.k(episodeEntity, (EpisodeEntity) obj2));
            case 15:
                List list = (List) obj;
                list.getClass();
                hw3 hw3Var = ((e5b) obj2).y;
                if (hw3Var != null) {
                    hw3Var.invoke(list);
                }
                return Unit.a;
            case 16:
                c5b c5bVar = (c5b) obj2;
                r58 r58Var = (r58) obj;
                r58Var.getClass();
                PreferenceTagInfo preferenceTagInfo = r58Var.c;
                preferenceTagInfo.setSelected(!preferenceTagInfo.isSelected());
                c5bVar.c.t.setEnabled(com.newleaf.app.android.victor.profile.preference.a.c(c5bVar.f));
                return Unit.a;
            case 17:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h hVar = ((k5b) obj2).n;
                if (hVar != null && (mr6Var = hVar.E1) != null) {
                    mr6Var.setValue(bool);
                }
                return Unit.a;
            case 18:
                int iIntValue = ((Integer) obj).intValue();
                int i5 = VipListViewStyle3.c;
                ((CountDownText) obj2).setText(mq5.f(iIntValue));
                return Unit.a;
            case 19:
                ((hg5) obj2).t.setText(mq5.f(((Integer) obj).intValue()));
                return Unit.a;
            case 20:
                ((lg5) obj2).u.setText(mq5.f(((Integer) obj).intValue()));
                return Unit.a;
            case 21:
                VotePreviousWinsRankingDialog votePreviousWinsRankingDialog = (VotePreviousWinsRankingDialog) obj2;
                ((v69) obj).getClass();
                votePreviousWinsRankingDialog.j();
                ((dn2) votePreviousWinsRankingDialog.o()).d.post(new rz9(votePreviousWinsRankingDialog, 29));
                return Unit.a;
            case 22:
                ((VoteRewardWebDialog) obj2).F();
                return Unit.a;
            case 23:
                ((v69) obj).getClass();
                ((VoteRuleDialog) obj2).j();
                return Unit.a;
            case 24:
                int i6 = WebActivity.R;
                ((vd7) obj).getClass();
                ((WebActivity) obj2).K();
                return Unit.a;
            case 25:
                Regex regex = WebFragment2.M;
                ((PaymentProtectionDialog) ((du4) obj2).a).dismissAllowingStateLoss();
                return Unit.a;
            case 26:
                WebPageConfig webPageConfig = (WebPageConfig) obj;
                Regex regex2 = WebFragment2.M;
                webPageConfig.getClass();
                webPageConfig.setHiddenNavBar(true);
                webPageConfig.setPageUrl(((StarMobiAdsTaskParams) obj2).getStarMobiUrl());
                return Unit.a;
            case 27:
                SecondaryPageParams secondaryPageParams = (SecondaryPageParams) obj2;
                Arguments arguments = (Arguments) obj;
                Regex regex3 = WebFragment2.M;
                arguments.getClass();
                String voteId = secondaryPageParams.getVoteId();
                if (voteId == null) {
                    voteId = "";
                }
                arguments.setVoteId(voteId);
                String fromPage = secondaryPageParams.getFromPage();
                arguments.setAppEntry(fromPage != null ? fromPage : "");
                arguments.setSelectTab(secondaryPageParams.getVoteTabType());
                return Unit.a;
            case 28:
                ShareContentParams shareContentParams = (ShareContentParams) obj2;
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                String content = shareContentParams.getContent();
                if (content == null) {
                    content = "";
                }
                shareReportParams.setShareUrl(content);
                WebShareReport report = shareContentParams.getReport();
                if (report == null || (sceneName = report.getSceneName()) == null) {
                    sceneName = "";
                }
                shareReportParams.setSceneName(sceneName);
                WebShareReport report2 = shareContentParams.getReport();
                if (report2 == null || (pageName = report2.getPageName()) == null) {
                    pageName = "";
                }
                shareReportParams.setPageName(pageName);
                WebShareReport report3 = shareContentParams.getReport();
                if (report3 == null || (story_id = report3.getStory_id()) == null) {
                    story_id = "";
                }
                shareReportParams.setBookId(story_id);
                WebShareReport report4 = shareContentParams.getReport();
                if (report4 == null || (chap_id = report4.getChap_id()) == null) {
                    chap_id = "";
                }
                shareReportParams.setChapterId(chap_id);
                WebShareReport report5 = shareContentParams.getReport();
                shareReportParams.setChapOrder(report5 != null ? report5.getChap_order_id() : -1);
                WebShareReport report6 = shareContentParams.getReport();
                if (report6 == null || (t_book_id = report6.getT_book_id()) == null) {
                    t_book_id = "";
                }
                shareReportParams.setTBookId(t_book_id);
                WebShareReport report7 = shareContentParams.getReport();
                if (report7 == null || (play_trace_id = report7.getPlay_trace_id()) == null) {
                    play_trace_id = "";
                }
                shareReportParams.setTraceId(play_trace_id);
                WebShareReport report8 = shareContentParams.getReport();
                if (report8 == null || (user_scene = report8.getUser_scene()) == null) {
                    user_scene = "";
                }
                shareReportParams.setUserScene(user_scene);
                WebShareReport report9 = shareContentParams.getReport();
                if (report9 != null && (report_info = report9.getReport_info()) != null) {
                    str = report_info;
                }
                shareReportParams.setReportInfo(str);
                shareReportParams.setH5Share(true);
                return Unit.a;
            default:
                w5c w5cVar = (w5c) obj2;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
                String str2 = w5cVar.a;
                editor.getClass();
                if (str2 == null) {
                    editor.remove("install_referrer_url");
                } else {
                    editor.putString("install_referrer_url", str2);
                }
                String str3 = w5cVar.b;
                if (str3 == null) {
                    editor.remove("install_version");
                } else {
                    editor.putString("install_version", str3);
                }
                gf8.J(editor, "install_referrer_click_sec", w5cVar.c);
                gf8.J(editor, "install_begin_sec", w5cVar.d);
                gf8.J(editor, "install_referrer_click_server_sec", w5cVar.e);
                gf8.J(editor, "install_begin_server_sec", w5cVar.f);
                Boolean bool2 = w5cVar.g;
                Integer numValueOf = bool2 != null ? Integer.valueOf(bool2.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    editor.remove("is_google_play_instant");
                } else {
                    editor.putInt("is_google_play_instant", numValueOf.intValue());
                }
                return Unit.a;
        }
    }

    public /* synthetic */ l7a(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
