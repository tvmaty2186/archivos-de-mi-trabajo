package defpackage;

import androidx.core.app.NotificationCompat;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import com.newleaf.app.android.victor.actor.bean.FollowResult;
import com.newleaf.app.android.victor.ad.TapjoyBonusInfo;
import com.newleaf.app.android.victor.ad.backup.AdBackupResponse;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAd;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.appchannel.TaskClaimResponse;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CancelRetainPopupResp;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.bean.HeartBeatBean;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import com.newleaf.app.android.victor.bean.PopupInfo;
import com.newleaf.app.android.victor.bean.RateConfigJumpInfo;
import com.newleaf.app.android.victor.bean.ResumeSubscriptionPauseResponse;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipInterestTransferResp;
import com.newleaf.app.android.victor.common.VictorNoticeData;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import com.newleaf.app.android.victor.common.vote.PreviousWinsRankResp;
import com.newleaf.app.android.victor.common.vote.VoteBean;
import com.newleaf.app.android.victor.common.vote.VoteRankPageResp;
import com.newleaf.app.android.victor.common.vote.VoteWinsRemindResp;
import com.newleaf.app.android.victor.deeplink.PlayStoreBookShelvesHandler$Shelves;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.bean.PopConfig;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryResponse;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import com.newleaf.app.android.victor.hall.bean.HallRankInfo;
import com.newleaf.app.android.victor.hall.bean.HallReadHistoryBookInfo;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallTodayUpdateInfo;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedbackCouponsBean;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import com.newleaf.app.android.victor.hall.bean.StatusBean;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountPopup;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectResp;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListUncollectResp;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogList;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.UnlockClipOptionBean;
import com.newleaf.app.android.victor.library.bean.CouponList;
import com.newleaf.app.android.victor.library.bean.DelHistoryResp;
import com.newleaf.app.android.victor.library.bean.LibraryResp;
import com.newleaf.app.android.victor.library.bean.MyListBooksRemoveResp;
import com.newleaf.app.android.victor.library.bean.MyListBooksResp;
import com.newleaf.app.android.victor.library.bean.NewMyListPlaylistsResp;
import com.newleaf.app.android.victor.library.bean.NewMyListTabsResp;
import com.newleaf.app.android.victor.library.bean.UserHistoryAndListResp;
import com.newleaf.app.android.victor.login.email.BindEmailResp;
import com.newleaf.app.android.victor.login.phone.bean.BindPhoneResp;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp;
import com.newleaf.app.android.victor.notice.bean.TrailerSubscribeResp;
import com.newleaf.app.android.victor.notification.CachePushIndexRsp;
import com.newleaf.app.android.victor.notification.ForegroundServiceConfig;
import com.newleaf.app.android.victor.notification.PushBooksResult;
import com.newleaf.app.android.victor.notification.PushResponses;
import com.newleaf.app.android.victor.player.ad.VideoCardConfig;
import com.newleaf.app.android.victor.player.ad.VideoCardData;
import com.newleaf.app.android.victor.player.ad.VoteAvailableResp;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesPage;
import com.newleaf.app.android.victor.player.bean.BookDetailV2Bean;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.CatalogList;
import com.newleaf.app.android.victor.player.bean.CatalogPropsResponse;
import com.newleaf.app.android.victor.player.bean.CompletePlayRewardResp;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.HdExperience;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.player.bean.InteractBookDetailV2Bean;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.PlayerRecommendResp;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.RewardTaskStatus;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import com.newleaf.app.android.victor.player.statistics.DoubleRewardReportResp;
import com.newleaf.app.android.victor.profile.about.AboutUsResponse;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorData;
import com.newleaf.app.android.victor.profile.message.common.MessageCenterBean;
import com.newleaf.app.android.victor.profile.myprops.InteractiveListResp;
import com.newleaf.app.android.victor.profile.myprops.MyPropsListResp;
import com.newleaf.app.android.victor.profile.myprops.UsePropsHistoryResp;
import com.newleaf.app.android.victor.profile.preference.PreferenceDetailInfo;
import com.newleaf.app.android.victor.profile.preference.PreferenceSaveResp;
import com.newleaf.app.android.victor.profile.record.TransactionLog;
import com.newleaf.app.android.victor.profile.record.VipPointsHistory;
import com.newleaf.app.android.victor.profile.redeemcode.ExchangeCodeResponse;
import com.newleaf.app.android.victor.profile.report.ReportDataResp;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountInfoResp;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewData;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.CreatorStudioResp;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.DeletePlaylistResp;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcPlaylistPrecheckResp;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcPlaylistSubmitResp;
import com.newleaf.app.android.victor.rewards.bean.EmailVerifyCodeResp;
import com.newleaf.app.android.victor.search.SearchDefaultData;
import com.newleaf.app.android.victor.search.SearchListBody;
import com.newleaf.app.android.victor.upload.StsBean;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.webReward.QueryWebRewardData;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J:\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\fJ:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\b\u000e\u0010\nJ@\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u00052\b\b\u0003\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u00052\b\b\u0003\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0015J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0019\u0010\fJ \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u0005H§@¢\u0006\u0004\b\u001b\u0010\u001cJ,\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00072\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001dH§@¢\u0006\u0004\b \u0010!J*\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\"\u001a\u00020\u0005H§@¢\u0006\u0004\b$\u0010%J \u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0004\b'\u0010\fJ \u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0004\b)\u0010\fJ*\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00072\b\b\u0001\u0010+\u001a\u00020*2\b\b\u0003\u0010,\u001a\u00020\u0002H§@¢\u0006\u0004\b.\u0010/J4\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00072\b\b\u0001\u00100\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0004\b3\u00104J \u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b5\u0010\fJF\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b:\u0010;J,\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010<\u001a\u00020\u0002H§@¢\u0006\u0004\b=\u0010>J:\u0010B\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0001\u0010?\u001a\u00020\u00022\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\bB\u0010CJJ\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00072\b\b\u0003\u0010D\u001a\u00020\u00022\b\b\u0003\u0010E\u001a\u00020\u00052\b\b\u0003\u0010F\u001a\u00020\u00052\b\b\u0003\u0010G\u001a\u00020\u00052\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bJ\u0010KJ*\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u00072\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0003\u0010L\u001a\u00020\u0005H§@¢\u0006\u0004\bN\u0010%J*\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00072\b\b\u0001\u0010O\u001a\u00020\u00052\b\b\u0001\u0010P\u001a\u00020\u0002H§@¢\u0006\u0004\bR\u0010SJ>\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010T\u001a\u00020\u00052\b\b\u0003\u0010U\u001a\u00020\u00052\b\b\u0003\u0010V\u001a\u00020\u0005H§@¢\u0006\u0004\bX\u0010YJ\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H§@¢\u0006\u0004\bZ\u0010[J*\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\b\b\u0003\u0010^\u001a\u00020]H§@¢\u0006\u0004\b_\u0010`JR\u0010e\u001a\u00020d2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\n\b\u0003\u0010a\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010V\u001a\u00020\u00022\b\b\u0003\u00100\u001a\u00020\u00052\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010c\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\be\u0010fJ\u0016\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u0007H§@¢\u0006\u0004\bh\u0010[J \u0010j\u001a\b\u0012\u0004\u0012\u00020g0\u00072\b\b\u0001\u0010i\u001a\u00020\u0002H§@¢\u0006\u0004\bj\u0010\fJ\"\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\n\b\u0003\u0010k\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bl\u0010\fJ*\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u00072\b\b\u0001\u0010+\u001a\u00020*2\b\b\u0001\u0010m\u001a\u00020\u0002H§@¢\u0006\u0004\bo\u0010/J4\u0010r\u001a\b\u0012\u0004\u0012\u00020q0\u00072\b\b\u0001\u0010+\u001a\u00020*2\b\b\u0001\u0010m\u001a\u00020\u00022\b\b\u0001\u0010p\u001a\u00020\u0005H§@¢\u0006\u0004\br\u0010sJ*\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010+\u001a\u00020*2\b\b\u0001\u0010m\u001a\u00020\u0002H§@¢\u0006\u0004\bt\u0010/J \u0010v\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010u\u001a\u00020\u0002H§@¢\u0006\u0004\bv\u0010\fJ*\u0010y\u001a\b\u0012\u0004\u0012\u00020x0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010w\u001a\u00020\u0005H§@¢\u0006\u0004\by\u0010%J*\u0010|\u001a\b\u0012\u0004\u0012\u00020{0\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010z\u001a\u00020\u0005H§@¢\u0006\u0004\b|\u0010%J\u0016\u0010~\u001a\b\u0012\u0004\u0012\u00020}0\u0007H§@¢\u0006\u0004\b~\u0010[J5\u0010\u0083\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u00010\u00072\b\b\u0001\u0010\u007f\u001a\u00020\u00052\t\b\u0001\u0010\u0080\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0083\u0001\u0010SJ9\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u00072\t\b\u0001\u0010\u0084\u0001\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J#\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u00072\b\b\u0003\u00100\u001a\u00020\u0005H§@¢\u0006\u0005\b\u0089\u0001\u0010\u001cJ;\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00022\t\b\u0001\u0010\u008c\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J.\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010\u00072\t\b\u0001\u0010\u0090\u0001\u001a\u00020\u00022\b\b\u0003\u0010V\u001a\u00020\u0005H§@¢\u0006\u0005\b\u0092\u0001\u0010%J\u0019\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u0007H§@¢\u0006\u0005\b\u0094\u0001\u0010[J/\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u00072\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001dH§@¢\u0006\u0005\b\u0096\u0001\u0010!JT\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0003\u0010\u0097\u0001\u001a\u00020\u00052\t\b\u0003\u0010\u0098\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J9\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010\u00072\t\b\u0001\u0010\u009e\u0001\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\b \u0001\u0010\u0087\u0001J:\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0003\u0010\u0097\u0001\u001a\u00020\u00052\t\b\u0003\u0010\u0098\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b¢\u0001\u0010\u0087\u0001J#\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0005\b¤\u0001\u0010\fJP\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010¥\u0001\u001a\u00020\u00022\t\b\u0001\u0010¦\u0001\u001a\u00020\u00022\t\b\u0001\u0010§\u0001\u001a\u00020\u00052\t\b\u0003\u0010¨\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\bª\u0001\u0010«\u0001J^\u0010¯\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010¥\u0001\u001a\u00020\u00022\t\b\u0001\u0010¦\u0001\u001a\u00020\u00022\t\b\u0001\u0010¬\u0001\u001a\u00020\u00052\t\b\u0001\u0010\u00ad\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010®\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\b¯\u0001\u0010°\u0001J=\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000b\b\u0001\u0010±\u0001\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0005\b²\u0001\u0010\nJ9\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030´\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010E\u001a\u00020\u00052\t\b\u0003\u0010³\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\bµ\u0001\u0010\u0087\u0001JÃ\u0001\u0010Ä\u0001\u001a\t\u0012\u0005\u0012\u00030Ã\u00010\u00072\u000b\b\u0003\u0010¶\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010·\u0001\u001a\u00020\u00052\t\b\u0001\u0010¸\u0001\u001a\u00020\u00052\t\b\u0001\u0010¹\u0001\u001a\u00020\u00052\t\b\u0001\u0010º\u0001\u001a\u00020\u00052\t\b\u0001\u0010»\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010¼\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010½\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010¾\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010¿\u0001\u001a\u00020\u00052\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010À\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010Á\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bÄ\u0001\u0010Å\u0001Jm\u0010Ë\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00010\u00072\t\b\u0001\u0010Æ\u0001\u001a\u00020\u00022\t\b\u0001\u0010Ç\u0001\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u00052\u000b\b\u0003\u0010È\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010É\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J|\u0010Ð\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00010\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00052\u000b\b\u0003\u0010È\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Í\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Î\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001Ji\u0010Ò\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00010\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00052\t\b\u0001\u0010È\u0001\u001a\u00020\u00022\t\b\u0001\u0010¸\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010Î\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0019\u0010Õ\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010\u0007H§@¢\u0006\u0005\bÕ\u0001\u0010[J9\u0010Ù\u0001\u001a\u0014\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ø\u00010\u0007\u0018\u00010×\u00012\t\b\u0001\u0010Ö\u0001\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0005H'¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0019\u0010Ü\u0001\u001a\t\u0012\u0005\u0012\u00030Û\u00010\u0007H§@¢\u0006\u0005\bÜ\u0001\u0010[J&\u0010ß\u0001\u001a\t\u0012\u0005\u0012\u00030Þ\u00010\u00072\u000b\b\u0003\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\bß\u0001\u0010\fJ\u0019\u0010á\u0001\u001a\t\u0012\u0005\u0012\u00030à\u00010\u0007H§@¢\u0006\u0005\bá\u0001\u0010[J\u0019\u0010ã\u0001\u001a\t\u0012\u0005\u0012\u00030â\u00010\u0007H§@¢\u0006\u0005\bã\u0001\u0010[J\u0019\u0010å\u0001\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u0007H§@¢\u0006\u0005\bå\u0001\u0010[J\u0083\u0001\u0010ë\u0001\u001a\t\u0012\u0005\u0012\u00030ê\u00010\u00072\b\b\u0001\u00101\u001a\u00020\u00052\t\b\u0001\u0010æ\u0001\u001a\u00020\u00052\t\b\u0001\u0010Ç\u0001\u001a\u00020\u00052\t\b\u0003\u0010ç\u0001\u001a\u00020\u00052\t\b\u0003\u0010è\u0001\u001a\u00020\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010È\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010é\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bë\u0001\u0010ì\u0001J<\u0010ð\u0001\u001a\t\u0012\u0005\u0012\u00030ï\u00010\u00072\b\b\u0001\u0010E\u001a\u00020\u00052\t\b\u0003\u0010í\u0001\u001a\u00020\u00022\u000b\b\u0003\u0010î\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bð\u0001\u0010ñ\u0001J2\u0010õ\u0001\u001a\t\u0012\u0005\u0012\u00030ô\u00010\u00072\t\b\u0001\u0010ò\u0001\u001a\u00020\u00022\u000b\b\u0003\u0010ó\u0001\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0006\bõ\u0001\u0010ö\u0001J$\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030÷\u00010\u00072\t\b\u0001\u0010ò\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\bø\u0001\u0010\fJa\u0010ü\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010û\u00010\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00052\u000b\b\u0001\u0010ù\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010ú\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bü\u0001\u0010ý\u0001Js\u0010\u0082\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00052\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\t\b\u0001\u0010þ\u0001\u001a\u00020\u00052\t\b\u0001\u0010ÿ\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010\u0080\u0002\u001a\u00020\u00052\b\b\u0003\u00100\u001a\u00020\u0005H§@¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J1\u0010\u0086\u0002\u001a\t\u0012\u0005\u0012\u00030\u0085\u00020\u00072\t\b\u0001\u0010\u0084\u0002\u001a\u00020*2\u000b\b\u0003\u0010ò\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b\u0086\u0002\u0010/JC\u0010\u008a\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00020\u0081\u00010\u00072\t\b\u0001\u0010\u0087\u0002\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00022\u000b\b\u0001\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J.\u0010\u008d\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010¥\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b\u008d\u0002\u0010>J,\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u0005H§@¢\u0006\u0005\b\u008e\u0002\u0010%J9\u0010\u0091\u0002\u001a\t\u0012\u0005\u0012\u00030\u0090\u00020\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\t\b\u0001\u0010\u008f\u0002\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u0002H§@¢\u0006\u0006\b\u0091\u0002\u0010\u008b\u0002J-\u0010\u0093\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\t\b\u0001\u0010\u0092\u0002\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0093\u0002\u0010>J9\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\t\b\u0001\u0010\u008f\u0002\u001a\u00020\u00022\t\b\u0001\u0010\u0092\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\b\u0094\u0002\u0010\u008b\u0002J9\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\t\b\u0001\u0010\u008f\u0002\u001a\u00020\u00022\t\b\u0001\u0010\u0092\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\b\u0095\u0002\u0010\u008b\u0002J:\u0010\u0096\u0002\u001a\t\u0012\u0005\u0012\u00030\u0090\u00020\u00072\b\b\u0001\u0010\\\u001a\u00020\u00022\t\b\u0001\u0010\u008f\u0002\u001a\u00020\u00022\t\b\u0001\u0010\u0092\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\b\u0096\u0002\u0010\u008b\u0002J0\u0010\u0099\u0002\u001a\t\u0012\u0005\u0012\u00030\u0098\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\u000b\b\u0001\u0010\u0097\u0002\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b\u0099\u0002\u0010>JJ\u0010\u009b\u0002\u001a\t\u0012\u0005\u0012\u00030\u009a\u00020\u00072\b\b\u0001\u0010V\u001a\u00020\u00052\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010¥\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010î\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J2\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030\u009d\u00020\u00072\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010¥\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b\u009e\u0002\u0010>J\u0019\u0010 \u0002\u001a\t\u0012\u0005\u0012\u00030\u009f\u00020\u0007H§@¢\u0006\u0005\b \u0002\u0010[J0\u0010¢\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00020\u00072\t\b\u0003\u0010Ç\u0001\u001a\u00020\u00052\t\b\u0003\u0010\u008a\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u0082\u0001\u0010¨\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020\u00072\t\b\u0003\u0010¤\u0002\u001a\u00020\u00052\t\b\u0003\u0010¥\u0002\u001a\u00020\u00052\b\b\u0003\u0010L\u001a\u00020\u00052\u000b\b\u0003\u0010È\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010Ç\u0001\u001a\u00020\u00052\t\b\u0003\u0010\u008a\u0001\u001a\u00020\u00052\u000b\b\u0003\u0010¦\u0002\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010¿\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b¨\u0002\u0010©\u0002J\u0086\u0001\u0010ª\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020\u00072\t\b\u0003\u0010¤\u0002\u001a\u00020\u00052\t\b\u0003\u0010¥\u0002\u001a\u00020\u00052\b\b\u0003\u0010L\u001a\u00020\u00052\u000b\b\u0003\u0010È\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Â\u0001\u001a\u0004\u0018\u00010\u00022\u000b\b\u0003\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0003\u0010¦\u0002\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010¿\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\bª\u0002\u0010«\u0002J.\u0010\u00ad\u0002\u001a\t\u0012\u0005\u0012\u00030¬\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\b\u00ad\u0002\u0010£\u0002J#\u0010¯\u0002\u001a\t\u0012\u0005\u0012\u00030®\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0005\b¯\u0002\u0010\fJ\u0019\u0010±\u0002\u001a\t\u0012\u0005\u0012\u00030°\u00020\u0007H§@¢\u0006\u0005\b±\u0002\u0010[J\u0019\u0010³\u0002\u001a\t\u0012\u0005\u0012\u00030²\u00020\u0007H§@¢\u0006\u0005\b³\u0002\u0010[J=\u0010´\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010i\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u00100\u001a\u00020\u0002H§@¢\u0006\u0006\b´\u0002\u0010\u008b\u0002J/\u0010µ\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010¥\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\bµ\u0002\u0010>J&\u0010¸\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010·\u00020\u00072\t\b\u0003\u0010¶\u0002\u001a\u00020\u0005H§@¢\u0006\u0005\b¸\u0002\u0010\u001cJ5\u0010»\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010û\u00010\u00072\u000b\b\u0001\u0010¹\u0002\u001a\u0004\u0018\u00010\u00022\u000b\b\u0001\u0010º\u0002\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b»\u0002\u0010>J;\u0010À\u0002\u001a\t\u0012\u0005\u0012\u00030¿\u00020\u00072\t\b\u0001\u0010¼\u0002\u001a\u00020\u00022\t\b\u0001\u0010½\u0002\u001a\u00020\u00022\t\b\u0003\u0010¾\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\bÀ\u0002\u0010\u008b\u0002J;\u0010Á\u0002\u001a\t\u0012\u0005\u0012\u00030¿\u00020\u00072\t\b\u0001\u0010¼\u0002\u001a\u00020\u00022\t\b\u0001\u0010½\u0002\u001a\u00020\u00022\t\b\u0003\u0010¾\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\bÁ\u0002\u0010\u008b\u0002J&\u0010Ã\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010´\u00010\u00072\t\b\u0003\u0010Â\u0002\u001a\u00020\u0005H§@¢\u0006\u0005\bÃ\u0002\u0010\u001cJ-\u0010Å\u0002\u001a\t\u0012\u0005\u0012\u00030Ä\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u0002H§@¢\u0006\u0005\bÅ\u0002\u0010SJ\u0019\u0010Ç\u0002\u001a\t\u0012\u0005\u0012\u00030Æ\u00020\u0007H§@¢\u0006\u0005\bÇ\u0002\u0010[J.\u0010É\u0002\u001a\t\u0012\u0005\u0012\u00030È\u00020\u00072\b\b\u0003\u00101\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\bÉ\u0002\u0010£\u0002J8\u0010Ì\u0002\u001a\t\u0012\u0005\u0012\u00030Ë\u00020\u00072\t\b\u0001\u0010Ê\u0002\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0005\bÌ\u0002\u00104J;\u0010Ï\u0002\u001a\t\u0012\u0005\u0012\u00030Î\u00020\u00072\t\b\u0001\u0010Ê\u0002\u001a\u00020\u00052\t\b\u0001\u0010Í\u0001\u001a\u00020\u00022\t\b\u0001\u0010Í\u0002\u001a\u00020\u0005H§@¢\u0006\u0006\bÏ\u0002\u0010\u008f\u0001J\u0019\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030Ð\u00020\u0007H§@¢\u0006\u0005\bÑ\u0002\u0010[J$\u0010Ô\u0002\u001a\t\u0012\u0005\u0012\u00030Ó\u00020\u00072\t\b\u0001\u0010Ò\u0002\u001a\u00020\u0005H§@¢\u0006\u0005\bÔ\u0002\u0010\u001cJ$\u0010Õ\u0002\u001a\t\u0012\u0005\u0012\u00030Ó\u00020\u00072\t\b\u0001\u0010Ò\u0002\u001a\u00020\u0005H§@¢\u0006\u0005\bÕ\u0002\u0010\u001cJ<\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030×\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0003\u0010¥\u0001\u001a\u00020\u00022\u000b\b\u0003\u0010Ö\u0002\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bØ\u0002\u0010\u008b\u0002J.\u0010Ú\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\bÚ\u0002\u0010£\u0002J.\u0010Ü\u0002\u001a\t\u0012\u0005\u0012\u00030Û\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\bÜ\u0002\u0010£\u0002J.\u0010Þ\u0002\u001a\t\u0012\u0005\u0012\u00030Ý\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\bÞ\u0002\u0010£\u0002J:\u0010â\u0002\u001a\t\u0012\u0005\u0012\u00030á\u00020\u00072\t\b\u0003\u0010ß\u0002\u001a\u00020\u00052\t\b\u0003\u0010à\u0002\u001a\u00020\u00052\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0006\bâ\u0002\u0010ã\u0002J.\u0010å\u0002\u001a\t\u0012\u0005\u0012\u00030ä\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010¥\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\bå\u0002\u0010>J\u0019\u0010ç\u0002\u001a\t\u0012\u0005\u0012\u00030æ\u00020\u0007H§@¢\u0006\u0005\bç\u0002\u0010[J0\u0010é\u0002\u001a\t\u0012\u0005\u0012\u00030æ\u00020\u00072\t\b\u0001\u0010è\u0002\u001a\u00020\u00052\t\b\u0001\u0010à\u0002\u001a\u00020\u0005H§@¢\u0006\u0006\bé\u0002\u0010£\u0002J.\u0010ì\u0002\u001a\t\u0012\u0005\u0012\u00030ë\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010ê\u0002\u001a\u00020\u0002H§@¢\u0006\u0005\bì\u0002\u0010>J:\u0010ï\u0002\u001a\t\u0012\u0005\u0012\u00030î\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010ê\u0002\u001a\u00020\u00022\t\b\u0001\u0010í\u0002\u001a\u00020\u0005H§@¢\u0006\u0006\bï\u0002\u0010ð\u0002J:\u0010ò\u0002\u001a\t\u0012\u0005\u0012\u00030î\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010ê\u0002\u001a\u00020\u00022\t\b\u0001\u0010ñ\u0002\u001a\u00020\u0002H§@¢\u0006\u0006\bò\u0002\u0010\u008b\u0002J\u0019\u0010ô\u0002\u001a\t\u0012\u0005\u0012\u00030ó\u00020\u0007H§@¢\u0006\u0005\bô\u0002\u0010[J=\u0010ù\u0002\u001a\n\u0012\u0005\u0012\u00030ø\u00020÷\u00022\t\b\u0001\u0010õ\u0002\u001a\u00020\u00022\u0015\b\u0001\u0010ö\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001dH§@¢\u0006\u0006\bù\u0002\u0010ú\u0002J\u001d\u0010ü\u0002\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010û\u0002\u0018\u00010\u0007H§@¢\u0006\u0005\bü\u0002\u0010[J2\u0010þ\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\b\b\u0001\u00100\u001a\u00020\u00052\t\b\u0001\u0010ý\u0002\u001a\u00020\u0005H§@¢\u0006\u0006\bþ\u0002\u0010£\u0002J=\u0010\u0080\u0003\u001a\n\u0012\u0005\u0012\u00030ø\u00020÷\u00022\t\b\u0001\u0010õ\u0002\u001a\u00020\u00022\u0015\b\u0001\u0010ÿ\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001dH§@¢\u0006\u0006\b\u0080\u0003\u0010ú\u0002J.\u0010\u0082\u0003\u001a\t\u0012\u0005\u0012\u00030\u0081\u00030\u00072\b\b\u0003\u0010\u0017\u001a\u00020\u00022\t\b\u0003\u0010¥\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0082\u0003\u0010>JE\u0010\u0086\u0003\u001a\t\u0012\u0005\u0012\u00030\u0085\u00030\u00072\t\b\u0001\u0010ê\u0002\u001a\u00020\u00022\t\b\u0001\u0010\u0083\u0003\u001a\u00020\u00052\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010\u0084\u0003\u001a\u00020\u0005H§@¢\u0006\u0006\b\u0086\u0003\u0010\u0087\u0003J$\u0010\u0089\u0003\u001a\t\u0012\u0005\u0012\u00030\u0088\u00030\u00072\t\b\u0001\u0010ê\u0002\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0089\u0003\u0010\fJ$\u0010\u008b\u0003\u001a\t\u0012\u0005\u0012\u00030\u008a\u00030\u00072\t\b\u0001\u0010ê\u0002\u001a\u00020\u0002H§@¢\u0006\u0005\b\u008b\u0003\u0010\fJ0\u0010\u008e\u0003\u001a\t\u0012\u0005\u0012\u00030\u008d\u00030\u00072\u000b\b\u0001\u0010\u008c\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u00100\u001a\u00020\u0005H§@¢\u0006\u0005\b\u008e\u0003\u0010%J4\u0010\u0090\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u008f\u0003\u0018\u00010\u00072\u000b\b\u0001\u0010\u008c\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u00100\u001a\u00020\u0005H§@¢\u0006\u0005\b\u0090\u0003\u0010%J\u001d\u0010\u0092\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\b\u0092\u0003\u0010[J'\u0010\u0094\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\t\b\u0001\u0010\u0093\u0003\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0094\u0003\u0010\fJ3\u0010\u0096\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u0003\u0018\u00010\u00072\t\b\u0001\u0010¥\u0002\u001a\u00020\u00052\b\b\u0001\u0010L\u001a\u00020\u0005H§@¢\u0006\u0006\b\u0096\u0003\u0010£\u0002J0\u0010\u0098\u0003\u001a\t\u0012\u0005\u0012\u00030\u0097\u00030\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\t\b\u0001\u0010Ç\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b\u0098\u0003\u0010£\u0002J0\u0010\u009a\u0003\u001a\t\u0012\u0005\u0012\u00030\u0099\u00030\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\t\b\u0001\u0010Ç\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b\u009a\u0003\u0010£\u0002J2\u0010\u009c\u0003\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00030\u00072\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00052\t\b\u0001\u0010Ç\u0001\u001a\u00020\u0005H§@¢\u0006\u0006\b\u009c\u0003\u0010£\u0002J$\u0010\u009e\u0003\u001a\t\u0012\u0005\u0012\u00030\u009d\u00030\u00072\t\b\u0001\u0010\u0092\u0002\u001a\u00020\u0002H§@¢\u0006\u0005\b\u009e\u0003\u0010\fJ:\u0010¢\u0003\u001a\u0014\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010¡\u00030\u0007\u0018\u00010×\u00012\t\b\u0001\u0010\u009f\u0003\u001a\u00020\u00022\t\b\u0001\u0010 \u0003\u001a\u00020\u0002H'¢\u0006\u0006\b¢\u0003\u0010£\u0003JP\u0010§\u0003\u001a\u0014\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010¦\u00030\u0007\u0018\u00010×\u00012\t\b\u0001\u0010\u009f\u0003\u001a\u00020\u00022\t\b\u0001\u0010 \u0003\u001a\u00020\u00022\t\b\u0001\u0010¤\u0003\u001a\u00020\u00022\t\b\u0001\u0010¥\u0003\u001a\u00020\u0002H'¢\u0006\u0006\b§\u0003\u0010¨\u0003J<\u0010ª\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010©\u0003\u0018\u00010\u00072\t\b\u0001\u0010æ\u0001\u001a\u00020\u00052\b\b\u0001\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0005\bª\u0003\u00104J'\u0010«\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\t\b\u0001\u0010æ\u0001\u001a\u00020\u0005H§@¢\u0006\u0005\b«\u0003\u0010\u001cJ\u001c\u0010¬\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H§@¢\u0006\u0005\b¬\u0003\u0010[J\"\u0010\u00ad\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\\\u001a\u00020\u0002H§@¢\u0006\u0005\b\u00ad\u0003\u0010\fJ1\u0010¯\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\t\b\u0001\u0010®\u0003\u001a\u00020\u00022\b\b\u0001\u0010V\u001a\u00020\u0005H§@¢\u0006\u0005\b¯\u0003\u0010%J3\u0010²\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010±\u0003\u0018\u00010\u00072\t\b\u0001\u0010®\u0003\u001a\u00020\u00022\t\b\u0001\u0010°\u0003\u001a\u00020\u0002H§@¢\u0006\u0005\b²\u0003\u0010>J'\u0010´\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010³\u0003\u0018\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0005\b´\u0003\u0010\fJ@\u0010·\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010¶\u0003\u0018\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010µ\u0003\u001a\u00020\u00022\u000b\b\u0003\u0010¥\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\b·\u0003\u0010\u008b\u0002J2\u0010¹\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010¸\u0003\u0018\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010µ\u0003\u001a\u00020\u0002H§@¢\u0006\u0005\b¹\u0003\u0010>J\u001d\u0010»\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010º\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\b»\u0003\u0010[J\u001d\u0010¼\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010º\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\b¼\u0003\u0010[J'\u0010¾\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010½\u0003\u0018\u00010\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0005\b¾\u0003\u0010\fJ\u001d\u0010À\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010¿\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\bÀ\u0003\u0010[J3\u0010Ã\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Â\u0003\u0018\u00010\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00052\t\b\u0001\u0010Á\u0003\u001a\u00020\u0005H§@¢\u0006\u0006\bÃ\u0003\u0010£\u0002Jm\u0010Ç\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u000b\b\u0001\u0010¥\u0001\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010Ä\u0003\u001a\u00020\u00052\u000b\b\u0001\u0010Å\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\\\u001a\u0004\u0018\u00010\u00022\t\b\u0003\u0010Æ\u0003\u001a\u00020\u00052\n\b\u0003\u0010a\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0006\bÇ\u0003\u0010È\u0003J'\u0010Ê\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010É\u0003\u0018\u00010\u00072\b\b\u0001\u0010a\u001a\u00020\u0002H§@¢\u0006\u0005\bÊ\u0003\u0010\fJ(\u0010Í\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ì\u0003\u0018\u00010\u00072\t\b\u0001\u0010Ë\u0003\u001a\u00020\u0002H§@¢\u0006\u0005\bÍ\u0003\u0010\fJ(\u0010Ï\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Î\u0003\u0018\u00010\u00072\t\b\u0001\u0010Ë\u0003\u001a\u00020\u0002H§@¢\u0006\u0005\bÏ\u0003\u0010\fJ\u001d\u0010Ð\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Î\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\bÐ\u0003\u0010[J\u0018\u0010Ñ\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0005\bÑ\u0003\u0010[J\u001d\u0010Ó\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ò\u0003\u0018\u00010\u0007H§@¢\u0006\u0005\bÓ\u0003\u0010[JA\u0010Ö\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Õ\u0003\u0018\u00010\u00072\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00022\u000b\b\u0001\u0010Ô\u0003\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010Í\u0001\u001a\u00020\u0002H§@¢\u0006\u0006\bÖ\u0003\u0010\u008b\u0002JJ\u0010×\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Õ\u0003\u0018\u00010\u00072\b\b\u0001\u0010a\u001a\u00020\u00022\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00022\u000b\b\u0001\u0010Ô\u0003\u001a\u0004\u0018\u00010\u00022\t\b\u0001\u0010Í\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b×\u0003\u0010;J'\u0010Ù\u0003\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ø\u0003\u0018\u00010\u00072\b\b\u0001\u0010a\u001a\u00020\u0002H§@¢\u0006\u0005\bÙ\u0003\u0010\fJ.\u0010Û\u0003\u001a\t\u0012\u0005\u0012\u00030Ú\u00030\u00072\b\b\u0003\u00101\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u0005H§@¢\u0006\u0006\bÛ\u0003\u0010£\u0002J.\u0010Þ\u0003\u001a\t\u0012\u0005\u0012\u00030Ý\u00030\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00022\t\b\u0001\u0010Ü\u0003\u001a\u00020\u0005H§@¢\u0006\u0005\bÞ\u0003\u0010%J\u0019\u0010ß\u0003\u001a\t\u0012\u0005\u0012\u00030Ý\u00030\u0007H§@¢\u0006\u0005\bß\u0003\u0010[¨\u0006à\u0003À\u0006\u0003"}, d2 = {"Ln3b;", "", "", "book_id", "chapter_id", "", "bookType", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/hall/bean/StatusBean;", "x0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "V1", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p1", "l1", "limit", "offset", "fromPlaylist", "playlistId", "Lcom/newleaf/app/android/victor/library/bean/LibraryResp;", "s0", "(ILjava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "bookId", "Lcom/newleaf/app/android/victor/library/bean/DelHistoryResp;", "F1", "deleteAll", "i1", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "map", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "q0", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromLink", "Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "U1", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/player/bean/CatalogList;", "K0", "Lcom/newleaf/app/android/victor/player/bean/CatalogPropsResponse;", "c2", "", "uid", "hasVipPoints", "Lcom/newleaf/app/android/victor/bean/UserInfo;", "k0", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "page", "Lcom/newleaf/app/android/victor/profile/record/TransactionLog;", "j1", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "readRecord", "comicReadRecord", "novelReadRecord", "Lcom/newleaf/app/android/victor/bean/HeartBeatBean;", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chapterIds", "z1", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "advId", "adPlayTime", "adType", "G0", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "popType", "disable", "homePageV2", "canShowReturnGiftPopup", "recallParams", "Lcom/newleaf/app/android/victor/hall/bean/HallCheckDialogBean;", "Y1", "(Ljava/lang/String;IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageSize", "Lcom/newleaf/app/android/victor/library/bean/CouponList;", "w1", "stars", "advice", "Lcom/newleaf/app/android/victor/bean/RateConfigJumpInfo;", "D", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actType", "receiveCoupons", "scene", "Lcom/newleaf/app/android/victor/notice/bean/TrailerSubscribeResp;", "C0", "(Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "email", "", "isNew", "T1", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playListId", "nextBookIds", "sceneId", "Lcom/newleaf/app/android/victor/player/bean/PlayerRecommendResp;", "M0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAd;", "S", "adId", "b0", "reasons", "r0", "appId", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", "f", "taskId", "Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse;", "W", "(JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "noticeId", "T0", "addRemind", "Lcom/newleaf/app/android/victor/notice/bean/GetTrailerCouponResp;", "P", "feedType", "Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean;", "e0", "Lcom/newleaf/app/android/victor/search/SearchDefaultData;", "U0", "tagType", "tagName", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "j", "word", "Lcom/newleaf/app/android/victor/search/SearchListBody;", "R", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/ad/TapjoyBonusInfo;", "N1", "bsId", "title", "time", "Lcom/newleaf/app/android/victor/hall/bean/HallRankInfo;", "t1", "(ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redemptionCode", "Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeResponse;", "z0", "Lcom/newleaf/app/android/victor/hall/bean/LandingPageInfo;", "k1", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "a2", "from", "playDetails", "fromPlaylistId", "currentChapter", "Lcom/newleaf/app/android/victor/player/bean/BookDetailV2Bean;", "Y", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesPage;", "Y0", "Lcom/newleaf/app/android/victor/player/bean/InteractBookDetailV2Bean;", "n", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;", "w", "chapterId", "clipId", "price", "card", "Lcom/newleaf/app/android/victor/interackPlayer/bean/UnlockClipOptionBean;", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "progress", "serialNumber", "isFinish", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLike", "r1", "isShowPopup", "Lcom/newleaf/app/android/victor/player/bean/UnlockModelBean;", "F0", "abTest", "isFirstReq", "widescreen", "noContinueWatch", "currentLevel1TabId", "currentLevel2TabId", "currentTagId", "totalMd5", "firstChannelMd5", "actionType", "lastShelfId", "shelfOrderMd5", "showSessionId", "Lcom/newleaf/app/android/victor/hall/bean/HallResponse;", "v1", "(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cfgId", "tabId", "lastBookId", "lastPlaylistId", "Lcom/newleaf/app/android/victor/hall/bean/StaggeredPageList;", "E", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookIds", "batchId", "lastPlayListId", "c1", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g1", "(IIILjava/lang/String;ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/profile/about/AboutUsResponse;", "K1", "names", "Lretrofit2/Call;", "Lcom/newleaf/app/android/victor/notification/PushBooksResult;", "h0", "(Ljava/lang/String;I)Lretrofit2/Call;", "Lcom/newleaf/app/android/victor/webReward/QueryWebRewardData;", "N", "merchantOrderId", "Lcom/newleaf/app/android/victor/bean/OwnedUserInfo;", "s", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/DeleteAccountInfo;", "H0", "Lcom/newleaf/app/android/victor/upload/StsBean;", "A1", "Lcom/newleaf/app/android/victor/hall/foryou/bean/ForYouChannelResp;", "o0", "tabType", "firstStart", "videoJson", "pushBookId", "Lcom/newleaf/app/android/victor/hall/bean/ForYouResp;", "b2", "(IIIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasVipPoint", "recallParam", "Lcom/newleaf/app/android/victor/vip/VipMainInfoResp;", "I", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderId", "withResumePauseCoupon", "Lcom/newleaf/app/android/victor/bean/ResumeSubscriptionPauseResponse;", "n1", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/CheckResponse;", "J0", "tag", "sort", "Lcom/newleaf/app/android/victor/hall/bean/ItemPageList;", "Q0", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rankingPeriod", "rankingRule", "rankId", "Lcom/newleaf/app/android/victor/hall/bean/RankingPageResponse;", "l", "(IIIIILjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oldUid", "Lcom/newleaf/app/android/victor/bean/VipInterestTransferResp;", "y1", "actor_list", "currentActorId", "Lcom/newleaf/app/android/victor/player/bean/Cast;", "o1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/player/bean/RewardTaskStatus;", "u", "e1", "password", "Lcom/newleaf/app/android/victor/login/email/BindEmailResp;", "n0", "code", "V", "D0", "t", "C", "jumpParam", "Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$Shelves;", "w0", "Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountPopup;", "e2", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/CancelRetainPopupResp;", "P0", "Lcom/newleaf/app/android/victor/marketing/bean/PopupBundle;", "x1", "Lcom/newleaf/app/android/victor/hall/bean/DiscoverCategoryResponse;", "s1", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sortType", "pageNo", "conditions", "Lcom/newleaf/app/android/victor/hall/bean/QueryBooksByTagResponse;", "z", "(IIILjava/lang/String;Ljava/lang/String;IILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W0", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/profile/record/VipPointsHistory;", "H1", "Lcom/newleaf/app/android/victor/bean/SimpleBookInfo;", "m0", "Lcom/newleaf/app/android/victor/player/bean/UpgradeVipBean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/newleaf/app/android/victor/ad/backup/AdBackupResponse;", "i0", "Q1", "L", "userType", "Lcom/newleaf/app/android/victor/dialog/bean/ComebackInfo;", "m", "tagId", "excludeBooks", "t0", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adValue", "channelType", "Lcom/newleaf/app/android/victor/bean/PopupInfo;", "Z1", "g", "disableDiscount", "o", "Lcom/newleaf/app/android/victor/library/bean/UserHistoryAndListResp;", "R1", "Lcom/newleaf/app/android/victor/library/bean/NewMyListTabsResp;", "j0", "Lcom/newleaf/app/android/victor/library/bean/NewMyListPlaylistsResp;", "g2", "listType", "Lcom/newleaf/app/android/victor/library/bean/MyListBooksResp;", "r", "isAll", "Lcom/newleaf/app/android/victor/library/bean/MyListBooksRemoveResp;", "d2", "Lcom/newleaf/app/android/victor/hall/bean/LandingPageRecBook;", "B1", "gid", "Lcom/newleaf/app/android/victor/player/bean/IAPGiftActiveInfo;", "b1", "K", "exitRetain", "Lcom/newleaf/app/android/victor/player/bean/PlayRetainBean;", "Z", "Lcom/newleaf/app/android/victor/profile/myprops/MyPropsListResp;", "f2", "Lcom/newleaf/app/android/victor/profile/myprops/UsePropsHistoryResp;", CampaignEx.JSON_KEY_AD_K, "Lcom/newleaf/app/android/victor/profile/myprops/InteractiveListResp;", "p0", "isWeb", "frequency", "Lcom/newleaf/app/android/victor/player/bean/CompletePlayRewardResp;", "l0", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/player/bean/HdExperience;", "J", "Lcom/newleaf/app/android/victor/dialog/bean/PopConfig;", "V0", "popId", "R0", "voteId", "Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "S0", "vote", "Lcom/newleaf/app/android/victor/common/vote/VoteBean;", "c", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "d1", "Lcom/newleaf/app/android/victor/notification/ForegroundServiceConfig;", "d0", "url", TJAdUnitConstants.String.BEACON_PARAMS, "Lretrofit2/Response;", "Lcom/google/gson/JsonObject;", "v0", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/profile/setting/privacy/PrivacySettingsDetailViewData;", "a1", "value", RequestConfiguration.MAX_AD_CONTENT_RATING_T, TtmlNode.TAG_BODY, "b", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "C1", "votePage", "pageType", "Lcom/newleaf/app/android/victor/common/vote/VoteRankPageResp;", "q1", "(Ljava/lang/String;ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/common/vote/PreviousWinsRankResp;", "u1", "Lcom/newleaf/app/android/victor/common/vote/VoteWinsRemindResp;", "g0", "actorId", "Lcom/newleaf/app/android/victor/actor/bean/FollowResult;", "W1", "Lcom/newleaf/app/android/victor/actor/bean/ActorDetailEntity;", "G1", "Lcom/newleaf/app/android/victor/common/VictorNoticeData;", "S1", "remindId", "y0", "Lcom/newleaf/app/android/victor/profile/actor/MyFollowedActorData;", "a0", "Lcom/newleaf/app/android/victor/hall/bean/HallReadHistoryBookInfo;", INetworkDiagnosis.DNS_TYPE_IPv4, "Lcom/newleaf/app/android/victor/hall/bean/HallTodayUpdateInfo;", "m1", "Lcom/newleaf/app/android/victor/hall/bean/HallBookShelf;", "M1", "Lcom/newleaf/app/android/victor/rewards/bean/EmailVerifyCodeResp;", "X0", "traceId", "timezoneOffset", "Lcom/newleaf/app/android/victor/notification/CachePushIndexRsp;", "L0", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "ids", "hasCacheBook", "Lcom/newleaf/app/android/victor/notification/PushResponses;", "Z0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "Lcom/newleaf/app/android/victor/profile/message/common/MessageCenterBean;", "U", "M", "f1", "a", "phone", "h1", "smsCode", "Lcom/newleaf/app/android/victor/login/phone/bean/BindPhoneResp;", "L1", "Lcom/newleaf/app/android/victor/player/ad/VideoCardConfig;", "I1", "cardId", "Lcom/newleaf/app/android/victor/player/ad/VideoCardData;", "P1", "Lcom/newleaf/app/android/victor/player/ad/VoteAvailableResp;", "X", "Lcom/newleaf/app/android/victor/profile/preference/PreferenceDetailInfo;", "J1", "I0", "Lcom/newleaf/app/android/victor/profile/preference/PreferenceSaveResp;", "N0", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountInfoResp;", "B0", "isActor", "Lcom/newleaf/app/android/victor/profile/report/ReportDataResp;", "v", "reportId", "content", "reportType", "F", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/hall/plantgrass/PlantGrassSeriesDetailInfo;", "D1", "playListIds", "Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListCollectResp;", "E0", "Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListUncollectResp;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "x", "X1", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcPlaylistPrecheckResp;", "O0", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcPlaylistSubmitResp;", "A0", "c0", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/DeletePlaylistResp;", "E1", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/CreatorStudioResp;", "y", "seconds", "Lcom/newleaf/app/android/victor/player/statistics/DoubleRewardReportResp;", "O1", "O", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface n3b {
    static /* synthetic */ Object B(n3b n3bVar, String str, String str2, String str3, String str4, SuspendLambda suspendLambda, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return n3bVar.p(str, str2, str3, str4, suspendLambda);
    }

    static /* synthetic */ Object u0(n3b n3bVar, int i2, int i3, int i4, String str, String str2, String str3, Integer num, String str4, SuspendLambda suspendLambda, int i5) {
        if ((i5 & 8) != 0) {
            str = "";
        }
        if ((i5 & 16) != 0) {
            str2 = "";
        }
        if ((i5 & 128) != 0) {
            str4 = "";
        }
        return n3bVar.c1(i2, i3, i4, str, str2, str3, num, str4, suspendLambda);
    }

    @FormUrlEncoded
    @POST("api/ms/hall/GetReadHistoryBookshelf")
    @Nullable
    Object A(@Field("bs_id") int i2, @Field("tab_id") int i3, @NotNull Continuation<? super BaseResp<HallReadHistoryBookInfo>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/create")
    @Nullable
    Object A0(@Field("title") @NotNull String str, @Field(NotificationCompat.CATEGORY_RECOMMENDATION) @Nullable String str2, @Field("book_ids") @NotNull String str3, @NotNull Continuation<? super BaseResp<UgcPlaylistSubmitResp>> continuation);

    @POST("/api/video/ali/getUploadLogStsToken")
    @Nullable
    Object A1(@NotNull Continuation<? super BaseResp<StsBean>> continuation);

    @POST("/api/video/user/getDeleteAccountInfo")
    @Nullable
    Object B0(@NotNull Continuation<? super BaseResp<DeleteAccountInfoResp>> continuation);

    @POST("api/video/hall/getPlayerRecBook")
    @Nullable
    Object B1(@NotNull Continuation<? super BaseResp<LandingPageRecBook>> continuation);

    @FormUrlEncoded
    @POST("/api/video/user/bindEmailV2")
    @Nullable
    Object C(@Field("email") @NotNull String str, @Field("password") @NotNull String str2, @Field("code") @NotNull String str3, @NotNull Continuation<? super BaseResp<BindEmailResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/setPreviewRemindMeV2")
    @Nullable
    Object C0(@Field("book_id") @NotNull String str, @Field("act_type") int i2, @Field("no_add_watch_coupons") int i3, @Field("scene") int i4, @NotNull Continuation<? super BaseResp<TrailerSubscribeResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/startPlay")
    @Nullable
    Object C1(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<StartPlay>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/submitStoreScore")
    @Nullable
    Object D(@Field("stars") int i2, @Field("advice") @NotNull String str, @NotNull Continuation<? super BaseResp<RateConfigJumpInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/changeEmailPassword")
    @Nullable
    Object D0(@Field("email") @NotNull String str, @Field("password") @NotNull String str2, @Field("code") @NotNull String str3, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/detail")
    @Nullable
    Object D1(@Field("playlist_id") @NotNull String str, @NotNull Continuation<? super BaseResp<PlantGrassSeriesDetailInfo>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/forYouPlaylistPage")
    @Nullable
    Object E(@Field("cfg_id") @NotNull String str, @Field("tab_id") int i2, @Field("page") int i3, @Field("limit") int i4, @Field("last_book_id") @Nullable String str2, @Field("last_playlist_id") @Nullable String str3, @Field("show_session_id") @Nullable String str4, @NotNull Continuation<? super BaseResp<StaggeredPageList>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/collect")
    @Nullable
    Object E0(@Field("playlist_ids") @NotNull String str, @NotNull Continuation<? super BaseResp<PlayListCollectResp>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/delete")
    @Nullable
    Object E1(@Field("playlist_id") @NotNull String str, @NotNull Continuation<? super BaseResp<DeletePlaylistResp>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/report")
    @Nullable
    Object F(@Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @Field("reportId") int i2, @Field("content") @Nullable String str3, @Field("email") @Nullable String str4, @Field("report_type") int i3, @Field("playlist_id") @Nullable String str5, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getPayModeV2")
    @Nullable
    Object F0(@Field("book_id") @NotNull String str, @Field("disable_discount") int i2, @Field("is_show_popup") int i3, @NotNull Continuation<? super BaseResp<UnlockModelBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/delHistory")
    @Nullable
    Object F1(@Field("book_id") @Nullable String str, @NotNull Continuation<? super BaseResp<DelHistoryResp>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/uncollect")
    @Nullable
    Object G(@Field("playlist_ids") @NotNull String str, @NotNull Continuation<? super BaseResp<PlayListUncollectResp>> continuation);

    @FormUrlEncoded
    @POST("/api/video/video-ad/apiFinish")
    @Nullable
    Object G0(@Field("advId") @NotNull String str, @Field("adPlayTime") @Nullable Integer num, @Field("adType") @Nullable Integer num2, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/hall/actor/qry")
    @Nullable
    Object G1(@Field("actor_id") @Nullable String str, @Field("book_sort_type") int i2, @NotNull Continuation<? super BaseResp<ActorDetailEntity>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/myHistory")
    @Nullable
    Object H(@Field("limit") int i2, @Field("offset") @Nullable String str, @Field("from_playlist") int i3, @Field("playlist_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<LibraryResp>> continuation);

    @POST("api/video/user/deleteUserConfirm")
    @Nullable
    Object H0(@NotNull Continuation<? super BaseResp<DeleteAccountInfo>> continuation);

    @FormUrlEncoded
    @POST("api/ms/v1/usercenter/vip_points_log")
    @Nullable
    Object H1(@Field("page") int i2, @Field("page_size") int i3, @NotNull Continuation<? super BaseResp<VipPointsHistory>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getMyVipV2")
    @Nullable
    Object I(@Field("disable_discount") int i2, @Field("has_vip_point") @NotNull String str, @Field("recall_param") @Nullable String str2, @NotNull Continuation<? super BaseResp<VipMainInfoResp>> continuation);

    @POST("/api/ms/contentPreference/reset")
    @Nullable
    Object I0(@NotNull Continuation<? super BaseResp<PreferenceDetailInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/informationCard/getCfg")
    @Nullable
    Object I1(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<VideoCardConfig>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/hdExperience")
    @Nullable
    Object J(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<HdExperience>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getResumePauseOrderStatus")
    @Nullable
    Object J0(@Field(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID) @NotNull String str, @NotNull Continuation<? super BaseResp<CheckResponse>> continuation);

    @POST("/api/ms/contentPreference/card")
    @Nullable
    Object J1(@NotNull Continuation<? super BaseResp<PreferenceDetailInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/iap_gift/query_sign_info")
    @Nullable
    Object K(@Field("gid") int i2, @NotNull Continuation<? super BaseResp<IAPGiftActiveInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getChapterList")
    @Nullable
    Object K0(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<CatalogList>> continuation);

    @POST("api/video/sys/aboutUs")
    @Nullable
    Object K1(@NotNull Continuation<? super BaseResp<AboutUsResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/requestAdvUnlock")
    @Nullable
    Object L(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/ms/v1/cache-push/index")
    @Nullable
    Call<BaseResp<CachePushIndexRsp>> L0(@Field("trace_id") @NotNull String traceId, @Field("timezoneoffset") @NotNull String timezoneOffset);

    @FormUrlEncoded
    @POST("/api/video/user/phoneBind")
    @Nullable
    Object L1(@Field("phone") @NotNull String str, @Field("sms_code") @NotNull String str2, @NotNull Continuation<? super BaseResp<BindPhoneResp>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/remind/message_center/tab_read")
    @Nullable
    Object M(@Field("tab_type") int i2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getPlayerRecommendV2")
    @Nullable
    Object M0(@Field("book_id") @NotNull String str, @Field("playlist_id") @Nullable String str2, @Field("scene") @NotNull String str3, @Field("s_type") int i2, @Field("next_book_ids") @Nullable String str4, @Field("scene_id") @Nullable Integer num, @NotNull Continuation<? super PlayerRecommendResp> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/refreshSeriesBookshelf")
    @Nullable
    Object M1(@Field("bs_id") int i2, @Field("tab_id") int i3, @NotNull Continuation<? super BaseResp<HallBookShelf>> continuation);

    @POST("api/video/activity/staticSource")
    @Nullable
    Object N(@NotNull Continuation<? super BaseResp<QueryWebRewardData>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/contentPreference/save")
    @Nullable
    Object N0(@Field("taste_profile") @NotNull String str, @NotNull Continuation<? super BaseResp<PreferenceSaveResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/tapjoy/exchange")
    @Nullable
    Object N1(@Field("type") int i2, @NotNull Continuation<? super BaseResp<TapjoyBonusInfo>> continuation);

    @GET("/api/ms/reward/watch_reward/my_progress")
    @Nullable
    Object O(@NotNull Continuation<? super BaseResp<DoubleRewardReportResp>> continuation);

    @POST("/api/ms/playlist/precheck")
    @Nullable
    Object O0(@NotNull Continuation<? super BaseResp<UgcPlaylistPrecheckResp>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/reward/watch_reward/report")
    @Nullable
    Object O1(@Field("book_id") @NotNull String str, @Field("play_seconds") int i2, @NotNull Continuation<? super BaseResp<DoubleRewardReportResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/hall/getPreviewRemindCouponsV2")
    @Nullable
    Object P(@Field("book_id") @NotNull String str, @Field("add_remind") int i2, @NotNull Continuation<? super BaseResp<GetTrailerCouponResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getRetainInfo")
    @Nullable
    Object P0(@Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @NotNull Continuation<? super BaseResp<CancelRetainPopupResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/informationCard/getData")
    @Nullable
    Object P1(@Field("book_id") @NotNull String str, @Field("card_id") @NotNull String str2, @Field("chapter_id") @Nullable String str3, @NotNull Continuation<? super BaseResp<VideoCardData>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/startRead")
    @Nullable
    Object Q(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/hall/bookShelfPageByTag")
    @Nullable
    Object Q0(@Field("page") int i2, @Field("limit") int i3, @Field("tag") @Nullable String str, @Field("sort") int i4, @Field("show_session_id") @Nullable String str2, @Field("book_type") @Nullable String str3, @NotNull Continuation<? super BaseResp<ItemPageList>> continuation);

    @FormUrlEncoded
    @POST("api/video/advert/incentiveFillExposure")
    @Nullable
    Object Q1(@Field("book_id") @Nullable String str, @Field("ad_id") @Nullable String str2, @Field("type") @NotNull String str3, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/search/search")
    @Nullable
    Object R(@Field("word") @NotNull String str, @Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<SearchListBody>> continuation);

    @FormUrlEncoded
    @POST("/api/video/sys/popupCallback")
    @Nullable
    Object R0(@Field("notice_id") int i2, @Field("frequency") int i3, @NotNull Continuation<? super BaseResp<PopConfig>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getUserHistoryAndList")
    @Nullable
    Object R1(@Field("limit") int i2, @Field("offset") @NotNull String str, @NotNull Continuation<? super BaseResp<UserHistoryAndListResp>> continuation);

    @POST("api/video/advert/incentiveList")
    @Nullable
    Object S(@NotNull Continuation<? super BaseResp<MapleAd>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/votePage")
    @Nullable
    Object S0(@Field("book_id") @NotNull String str, @Field("vote_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<BookVoteBean>> continuation);

    @POST("/api/ms/remind/qry")
    @Nullable
    Object S1(@NotNull Continuation<? super BaseResp<VictorNoticeData>> continuation);

    @FormUrlEncoded
    @POST("/api/video/user/setPrivacySettings")
    @Nullable
    Object T(@Field("type") int i2, @Field("value") int i3, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/sys/receiveNoticeRewards")
    @Nullable
    Object T0(@Field("notice_id") @NotNull String str, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/daily-task/email_task/sendMail")
    @Nullable
    Object T1(@Field("email") @NotNull String str, @Field("is_new") boolean z, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/remind/message_center/list")
    @Nullable
    Object U(@Field("tab_type") int i2, @Field("page") int i3, @Field("limit") int i4, @NotNull Continuation<? super BaseResp<MessageCenterBean>> continuation);

    @POST("api/video/search/getSearchDefault")
    @Nullable
    Object U0(@NotNull Continuation<? super BaseResp<SearchDefaultData>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getBookDetail")
    @Nullable
    Object U1(@Field("book_id") @NotNull String str, @Field("from") int i2, @NotNull Continuation<? super BaseResp<PlayletEntity>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/checkEmailCode")
    @Nullable
    Object V(@Field("email") @NotNull String str, @Field("code") @NotNull String str2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @POST("/api/video/sys/getCommonPopupApi")
    @Nullable
    Object V0(@NotNull Continuation<? super BaseResp<PopConfig>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/addBookCollect")
    @Nullable
    Object V1(@Field("book_id") @Nullable String str, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/trafficGuidance/receive")
    @Nullable
    Object W(@Field("uid") long j, @Field(MBridgeConstans.APP_ID) @NotNull String str, @Field("task_id") int i2, @NotNull Continuation<? super BaseResp<TaskClaimResponse>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/getBooksBySearchBar")
    @Nullable
    Object W0(@Field("sort_type") int i2, @Field("page_no") int i3, @Field("page_size") int i4, @Field("last_book_id") @Nullable String str, @Field("show_session_id") @Nullable String str2, @Field("tab_id") @Nullable Integer num, @Field("bs_id") @Nullable Integer num2, @Field("conditions") @Nullable String str3, @Field("action_type") int i5, @NotNull Continuation<? super BaseResp<QueryBooksByTagResponse>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/hall/actor/follow")
    @Nullable
    Object W1(@Field("actor_id") @Nullable String str, @Field("op_type") int i2, @NotNull Continuation<? super BaseResp<FollowResult>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/voteAvailable")
    @Nullable
    Object X(@Field("book_id") @NotNull String str, @Field("vote_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<VoteAvailableResp>> continuation);

    @FormUrlEncoded
    @POST("/api/video/earn-reward/daily-task/email_task/emailVerifyCode")
    @Nullable
    Object X0(@Field("code") @NotNull String str, @NotNull Continuation<? super BaseResp<EmailVerifyCodeResp>> continuation);

    @POST("api/video/book/delBookCollect")
    @Nullable
    Object X1(@NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getBookDetailV2")
    @Nullable
    Object Y(@Field("book_id") @NotNull String str, @Field("from") int i2, @Field("play_details") int i3, @Field("from_playlist_id") @Nullable String str2, @Field("current_chapter") @Nullable String str3, @NotNull Continuation<? super BaseResp<BookDetailV2Bean>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/series")
    @Nullable
    Object Y0(@Field("id") @NotNull String str, @Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<BookDetailSeriesPage>> continuation);

    @FormUrlEncoded
    @POST("/api/video/hall/checkPop")
    @Nullable
    Object Y1(@Field("popType") @NotNull String str, @Field("disableVipDiscountPopup") int i2, @Field("homePageV2") int i3, @Field("canShowReturnGiftPopup") int i4, @Field("recall_param") @Nullable String str2, @NotNull Continuation<? super BaseResp<HallCheckDialogBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getExitRetain")
    @Nullable
    Object Z(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @Field("exit_retain") @Nullable String str3, @NotNull Continuation<? super BaseResp<PlayRetainBean>> continuation);

    @FormUrlEncoded
    @POST("api/ms/v1/cache-push/content")
    @Nullable
    Call<BaseResp<PushResponses>> Z0(@Field("trace_id") @NotNull String traceId, @Field("timezoneoffset") @NotNull String timezoneOffset, @Field("config_ids") @NotNull String ids, @Field("client_config_book_map") @NotNull String hasCacheBook);

    @FormUrlEncoded
    @POST("api/video/user/ecpmAdvIdReport")
    @Nullable
    Object Z1(@Field("adv_id") @NotNull String str, @Field("ecpm") @NotNull String str2, @Field("channel_type") @NotNull String str3, @NotNull Continuation<? super BaseResp<PopupInfo>> continuation);

    @FormUrlEncoded
    @POST("/api/video/user/checkEmail")
    @Nullable
    Object a(@Field("email") @NotNull String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/hall/actor/qry_follow_list")
    @Nullable
    Object a0(@Field("page_no") int i2, @Field("page_size") int i3, @NotNull Continuation<? super BaseResp<MyFollowedActorData>> continuation);

    @POST("/api/video/user/getPrivacySettings")
    @Nullable
    Object a1(@NotNull Continuation<? super BaseResp<PrivacySettingsDetailViewData>> continuation);

    @FormUrlEncoded
    @POST("api/video/interactiveBook/getChapterContent")
    @Nullable
    Object a2(@FieldMap @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResp<InteractEntity>> continuation);

    @FormUrlEncoded
    @POST
    @Nullable
    Object b(@Url @NotNull String str, @FieldMap @NotNull Map<String, Object> map, @NotNull Continuation<? super Response<JsonObject>> continuation);

    @FormUrlEncoded
    @POST("api/video/advert/incentiveExposure")
    @Nullable
    Object b0(@Field("ad_id") @NotNull String str, @NotNull Continuation<? super BaseResp<MapleAd>> continuation);

    @FormUrlEncoded
    @POST("api/video/iap_gift/active_gift")
    @Nullable
    Object b1(@Field("gid") int i2, @NotNull Continuation<? super BaseResp<IAPGiftActiveInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/hall/forYouV4")
    @Nullable
    Object b2(@Field("page") int i2, @Field("tab_type") int i3, @Field("tab_id") int i4, @Field("first_start") int i5, @Field("video_exposure") @NotNull String str, @Field("limit") @Nullable Integer num, @Field("last_book_id") @Nullable String str2, @Field("show_session_id") @Nullable String str3, @Field("push_book_id") @Nullable String str4, @NotNull Continuation<? super BaseResp<ForYouResp>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/vote")
    @Nullable
    Object c(@Field("book_id") @NotNull String str, @Field("vote_id") @NotNull String str2, @Field("vote") int i2, @NotNull Continuation<? super BaseResp<VoteBean>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/update")
    @Nullable
    Object c0(@Field("playlist_id") @NotNull String str, @Field("title") @NotNull String str2, @Field(NotificationCompat.CATEGORY_RECOMMENDATION) @Nullable String str3, @Field("book_ids") @NotNull String str4, @NotNull Continuation<? super BaseResp<UgcPlaylistSubmitResp>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/bookShelfPageV4")
    @Nullable
    Object c1(@Field("bs_id") int i2, @Field("page") int i3, @Field("limit") int i4, @Field("last_book_id") @Nullable String str, @Field("book_ids") @Nullable String str2, @Field("show_session_id") @Nullable String str3, @Field("batch_id") @Nullable Integer num, @Field("last_playlist_id") @Nullable String str4, @NotNull Continuation<? super BaseResp<StaggeredPageList>> continuation);

    @FormUrlEncoded
    @POST("api/video/lottery-incentive/props")
    @Nullable
    Object c2(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<CatalogPropsResponse>> continuation);

    @POST("api/video/store/vipUpgradeList")
    @Nullable
    Object d(@NotNull Continuation<? super BaseResp<UpgradeVipBean>> continuation);

    @POST("/api/ms/v1/push/getKeepActiveConf")
    @Nullable
    Object d0(@NotNull Continuation<? super BaseResp<ForegroundServiceConfig>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/voteRecommend")
    @Nullable
    Object d1(@Field("book_id") @NotNull String str, @Field("vote_id") @NotNull String str2, @Field("recommend") @NotNull String str3, @NotNull Continuation<? super BaseResp<VoteBean>> continuation);

    @FormUrlEncoded
    @POST("api/ms/mylist/books/remove")
    @Nullable
    Object d2(@Field("list_type") int i2, @Field("book_ids") @NotNull String str, @Field("is_all") int i3, @NotNull Continuation<? super BaseResp<MyListBooksRemoveResp>> continuation);

    @POST("api/video/user/resetFeedBackReplyCount")
    @Nullable
    Object e(@NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/playCompletedFeedback")
    @Nullable
    Object e0(@Field("book_id") @NotNull String str, @Field("feed_type") int i2, @NotNull Continuation<? super BaseResp<PlayCompletedFeedbackCouponsBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/sendEmailCode")
    @Nullable
    Object e1(@Field("email") @NotNull String str, @Field("codeType") int i2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getVipPopupInfo")
    @Nullable
    Object e2(@Field("trigger_scene") int i2, @Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @Field("recall_param") @Nullable String str3, @NotNull Continuation<? super BaseResp<VipLimitTimeDiscountPopup>> continuation);

    @FormUrlEncoded
    @POST("api/video/trafficGuidance/index")
    @Nullable
    Object f(@Field("uid") long j, @Field(MBridgeConstans.APP_ID) @NotNull String str, @NotNull Continuation<? super BaseResp<AppInfoBean>> continuation);

    @POST("/api/ms/hall/actor/qry_new_remind")
    @Nullable
    Object f1(@NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/getProsList")
    @Nullable
    Object f2(@Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<MyPropsListResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/preloadEcpmReport")
    @Nullable
    Object g(@Field("adv_id") @NotNull String str, @Field("ecpm") @NotNull String str2, @Field("channel_type") @NotNull String str3, @NotNull Continuation<? super BaseResp<PopupInfo>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/voteWinsRemind")
    @Nullable
    Object g0(@Field("vote_id") @NotNull String str, @NotNull Continuation<? super BaseResp<VoteWinsRemindResp>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/hallWaterfallPagesV4")
    @Nullable
    Object g1(@Field("bs_id") int i2, @Field("page") int i3, @Field("limit") int i4, @Field("last_book_id") @NotNull String str, @Field("widescreen") int i5, @Field("show_session_id") @Nullable String str2, @Field("batch_id") int i6, @NotNull Continuation<? super BaseResp<StaggeredPageList>> continuation);

    @FormUrlEncoded
    @POST("api/ms/playlists")
    @Nullable
    Object g2(@Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<NewMyListPlaylistsResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/interactiveBook/paidOption")
    @Nullable
    Object h(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @Field("clip_id") @NotNull String str3, @Field("price") int i2, @Field("option_card") int i3, @NotNull Continuation<? super BaseResp<UnlockClipOptionBean>> continuation);

    @FormUrlEncoded
    @POST("api/ms/rec/v1/book/feeds")
    @Nullable
    Call<BaseResp<PushBooksResult>> h0(@Field("names") @NotNull String names, @Field("limit") int limit);

    @FormUrlEncoded
    @POST("/api/video/user/sendSmsCode")
    @Nullable
    Object h1(@Field("phone") @NotNull String str, @Field("scene") int i2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/trafficGuidance/begin")
    @Nullable
    Object i(@Field("uid") long j, @Field(MBridgeConstans.APP_ID) @NotNull String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @POST("api/video/advert/incentiveFill")
    @Nullable
    Object i0(@NotNull Continuation<? super BaseResp<AdBackupResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/delHistory")
    @Nullable
    Object i1(@Field("delete_all") int i2, @NotNull Continuation<? super BaseResp<DelHistoryResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/search/searchByTagTheme")
    @Nullable
    Object j(@Field("tag_type") int i2, @Field("tag_name") @NotNull String str, @NotNull Continuation<? super BaseResp<List<HallBookBean>>> continuation);

    @POST("api/ms/mylist/tabs")
    @Nullable
    Object j0(@NotNull Continuation<? super BaseResp<NewMyListTabsResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/accountLogs")
    @Nullable
    Object j1(@Field("type") int i2, @Field("page") int i3, @Field("limit") int i4, @NotNull Continuation<? super BaseResp<TransactionLog>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/getProsUseHistory")
    @Nullable
    Object k(@Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<UsePropsHistoryResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/getUserInfo")
    @Nullable
    Object k0(@Field("target_uid") long j, @Field("has_vip_point") @NotNull String str, @NotNull Continuation<? super BaseResp<UserInfo>> continuation);

    @POST("api/video/hall/landingPage")
    @Nullable
    Object k1(@NotNull Continuation<? super BaseResp<LandingPageInfo>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/getLeaderboardPageV4")
    @Nullable
    Object l(@Field("page") int i2, @Field("limit") int i3, @Field("bs_id") int i4, @Field("ranking_period") int i5, @Field("ranking_rule") int i6, @Field("show_session_id") @Nullable String str, @Field("uniq_id") int i7, @Field("type") int i8, @NotNull Continuation<? super BaseResp<RankingPageResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/daily-task/finish-read/receive")
    @Nullable
    Object l0(@Field("is_web") int i2, @Field("frequency") int i3, @Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<CompletePlayRewardResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/chapter/unlike")
    @Nullable
    Object l1(@Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @Field("book_type") @Nullable Integer num, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getComebackPop")
    @Nullable
    Object m(@Field("user_type") int i2, @NotNull Continuation<? super BaseResp<ComebackInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/simpleInfo")
    @Nullable
    Object m0(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<SimpleBookInfo>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/refreshTodayUpdateBookshelf")
    @Nullable
    Object m1(@Field("bs_id") int i2, @Field("tab_id") int i3, @NotNull Continuation<? super BaseResp<HallTodayUpdateInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getBookDetailV2")
    @Nullable
    Object n(@Field("book_id") @NotNull String str, @Field("from") int i2, @Field("play_details") int i3, @NotNull Continuation<? super BaseResp<InteractBookDetailV2Bean>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/emailRegister")
    @Nullable
    Object n0(@Field("email") @NotNull String str, @Field("password") @NotNull String str2, @Field("code") @NotNull String str3, @NotNull Continuation<? super BaseResp<BindEmailResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/resumeSubscriptionPause")
    @Nullable
    Object n1(@Field(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID) @NotNull String str, @Field("with_resume_pause_coupon") @Nullable Integer num, @NotNull Continuation<? super BaseResp<ResumeSubscriptionPauseResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getVipGoods")
    @Nullable
    Object o(@Field("disable_discount") int i2, @NotNull Continuation<? super BaseResp<UnlockModelBean>> continuation);

    @POST("api/video/hall/getForYouTabList")
    @Nullable
    Object o0(@NotNull Continuation<? super BaseResp<ForYouChannelResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getActorRelated")
    @Nullable
    Object o1(@Field("actor_list") @NotNull String str, @Field("book_id") @NotNull String str2, @Field("current_actor_id") @Nullable String str3, @NotNull Continuation<? super BaseResp<List<Cast>>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/heartBeat")
    @Nullable
    Object p(@Field("book_id") @NotNull String str, @Field("read_record") @Nullable String str2, @Field("comic_read_record") @Nullable String str3, @Field("novel_read_record") @Nullable String str4, @NotNull Continuation<? super BaseResp<HeartBeatBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/getInteractiveList")
    @Nullable
    Object p0(@Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<InteractiveListResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/delBookCollect")
    @Nullable
    Object p1(@Field("book_id") @Nullable String str, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/interactiveBook/syncProgress")
    @Nullable
    Object q(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @Field("clip_id") @NotNull String str3, @Field("second_progress") int i2, @Field("serial_number") int i3, @Field("is_finish") @Nullable String str4, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/getChapterContent")
    @Nullable
    Object q0(@FieldMap @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResp<EpisodeEntity>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/rankPageV2")
    @Nullable
    Object q1(@Field("vote_id") @NotNull String str, @Field("vote_page") int i2, @Field("book_id") @NotNull String str2, @Field("page_type") int i3, @NotNull Continuation<? super BaseResp<VoteRankPageResp>> continuation);

    @FormUrlEncoded
    @POST("api/ms/mylist/books")
    @Nullable
    Object r(@Field("list_type") int i2, @Field("page") int i3, @Field("limit") int i4, @NotNull Continuation<? super BaseResp<MyListBooksResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/deleteAccount")
    @Nullable
    Object r0(@Field("select_reasons") @Nullable String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/interactiveBook/chapterLike")
    @Nullable
    Object r1(@Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @Field("is_like") @Nullable Integer num, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/deviceSubscribedUser")
    @Nullable
    Object s(@Field("merchant_order_id") @Nullable String str, @NotNull Continuation<? super BaseResp<OwnedUserInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/myList")
    @Nullable
    Object s0(@Field("limit") int i2, @Field("offset") @Nullable String str, @Field("from_playlist") int i3, @Field("playlist_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<LibraryResp>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/getCategoryInfoV4")
    @Nullable
    Object s1(@Field("tab_id") int i2, @Field("bs_id") int i3, @NotNull Continuation<? super BaseResp<DiscoverCategoryResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/bindEmail")
    @Nullable
    Object t(@Field("email") @NotNull String str, @Field("password") @NotNull String str2, @Field("code") @NotNull String str3, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/hall/BooksByTagForRecommend")
    @Nullable
    Object t0(@Field("tag_id") @Nullable String str, @Field("exclude_books") @Nullable String str2, @NotNull Continuation<? super BaseResp<ItemPageList>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/getRankV4")
    @Nullable
    Object t1(@Field("bs_id") int i2, @Field("title") @NotNull String str, @Field("time") int i3, @NotNull Continuation<? super BaseResp<HallRankInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/earnRewardGuideStatus")
    @Nullable
    Object u(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<RewardTaskStatus>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/voteRankList")
    @Nullable
    Object u1(@Field("vote_id") @NotNull String str, @NotNull Continuation<? super BaseResp<PreviousWinsRankResp>> continuation);

    @FormUrlEncoded
    @POST("/api/video/book/reportTypes")
    @Nullable
    Object v(@Field("book_type") int i2, @Field("is_actor") int i3, @NotNull Continuation<? super BaseResp<ReportDataResp>> continuation);

    @GET
    @Nullable
    Object v0(@Url @NotNull String str, @QueryMap @NotNull Map<String, String> map, @NotNull Continuation<? super Response<JsonObject>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/infoV4")
    @Nullable
    Object v1(@Field("abtest_group") @Nullable String str, @Field("is_first_req") int i2, @Field("widescreen") int i3, @Field("no_continue_watch") int i4, @Field("current_level1_tab_id") int i5, @Field("current_level2_tab_id") int i6, @Field("current_tag_id") @Nullable String str2, @Field("tabs_md5") @Nullable String str3, @Field("tab_md5") @Nullable String str4, @Field("action_type") int i7, @Field("page") @Nullable Integer num, @Field("last_bs_id") @Nullable Integer num2, @Field("shelf_order_md5") @Nullable String str5, @Field("show_session_id") @Nullable String str6, @NotNull Continuation<? super BaseResp<HallResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/interactiveBook/getChapterList")
    @Nullable
    Object w(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<InteractCatalogList>> continuation);

    @FormUrlEncoded
    @POST("api/video/book/isOnShelves")
    @Nullable
    Object w0(@Field("book_id") @NotNull String str, @Field("jump_param") @Nullable String str2, @NotNull Continuation<? super BaseResp<PlayStoreBookShelvesHandler$Shelves>> continuation);

    @FormUrlEncoded
    @POST("/api/video/user/myWatchCouponList")
    @Nullable
    Object w1(@Field("offset") @NotNull String str, @Field("page_size") int i2, @NotNull Continuation<? super BaseResp<CouponList>> continuation);

    @POST("/api/ms/playlist/uncollect/all")
    @Nullable
    Object x(@NotNull Continuation<? super BaseResp<PlayListUncollectResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/chapter/like")
    @Nullable
    Object x0(@Field("book_id") @Nullable String str, @Field("chapter_id") @Nullable String str2, @Field("book_type") @Nullable Integer num, @NotNull Continuation<? super BaseResp<StatusBean>> continuation);

    @POST("api/video/store/popupBundle")
    @Nullable
    Object x1(@NotNull Continuation<? super BaseResp<PopupBundle>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/playlist/list")
    @Nullable
    Object y(@Field("page") int i2, @Field("limit") int i3, @NotNull Continuation<? super BaseResp<CreatorStudioResp>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/remind/qry_ack")
    @Nullable
    Object y0(@Field("remind_id") @NotNull String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/vipTransfer")
    @Nullable
    Object y1(@Field("old_uid") long j, @Field("merchant_order_id") @Nullable String str, @NotNull Continuation<? super BaseResp<VipInterestTransferResp>> continuation);

    @FormUrlEncoded
    @POST("api/ms/hall/getBooksByTagV4")
    @Nullable
    Object z(@Field("sort_type") int i2, @Field("page_no") int i3, @Field("page_size") int i4, @Field("last_book_id") @Nullable String str, @Field("show_session_id") @Nullable String str2, @Field("tab_id") int i5, @Field("bs_id") int i6, @Field("conditions") @Nullable String str3, @Field("action_type") int i7, @NotNull Continuation<? super BaseResp<QueryBooksByTagResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/exchange")
    @Nullable
    Object z0(@Field("redemption_code") @NotNull String str, @Field("scene") int i2, @NotNull Continuation<? super BaseResp<ExchangeCodeResponse>> continuation);

    @FormUrlEncoded
    @POST("api/ms/video/book/userRead")
    @Nullable
    Object z1(@Field("book_id") @NotNull String str, @Field("chapter_ids") @NotNull String str2, @NotNull Continuation<? super BaseResp<Object>> continuation);
}
