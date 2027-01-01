package defpackage;

import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.applovin.sdk.AppLovinEventParameters;
import com.crazymaple.eventtracking.OkHttpEventUploader;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.AutoUnlockResp;
import com.newleaf.app.android.victor.bean.BillRecordEntity;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.bean.CreateOrderResponse;
import com.newleaf.app.android.victor.bean.CustomLinkData;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import com.newleaf.app.android.victor.bean.GoogleUacRespInfo;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.bean.NegativeFeedBackBean;
import com.newleaf.app.android.victor.bean.NoticeResp;
import com.newleaf.app.android.victor.bean.OrderResponse;
import com.newleaf.app.android.victor.bean.QueryTokenResponse;
import com.newleaf.app.android.victor.bean.QueryUserInfoResponse;
import com.newleaf.app.android.victor.bean.ReportPlayDurationResp;
import com.newleaf.app.android.victor.bean.RewardCoinsEntity;
import com.newleaf.app.android.victor.bean.SdkTypeResponseBean;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.SysConfigInfo;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.bean.VipEntryInfoResp;
import com.newleaf.app.android.victor.fcm.UpdateUserTokenResponse;
import com.newleaf.app.android.victor.report.entity.ReportRespon;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\f2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH§@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\b\b\u0003\u0010\u0015\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0098\u0001\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00112\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010 \u001a\u00020\u001c2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b)\u0010*J\u0094\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00112\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010!\u001a\u00020\u001c2\b\b\u0003\u0010\"\u001a\u00020\u00022\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b.\u0010/J \u0001\u00102\u001a\b\u0012\u0004\u0012\u00020-0\u00112\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010!\u001a\u00020\u001c2\b\b\u0003\u0010\"\u001a\u00020\u00022\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b2\u00103J.\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00112\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH§@¢\u0006\u0004\b5\u0010\u0014J*\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00112\b\b\u0001\u00106\u001a\u00020\u001c2\b\b\u0001\u00107\u001a\u00020\u001cH§@¢\u0006\u0004\b9\u0010:J \u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00112\b\b\u0001\u0010;\u001a\u00020\u0002H§@¢\u0006\u0004\b=\u0010\u0018J8\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00112\b\b\u0003\u0010>\u001a\u00020\u00022\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u001cH§@¢\u0006\u0004\bB\u0010CJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0011H§@¢\u0006\u0004\bE\u0010\u001aJ\u0018\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0004\bF\u0010\u001aJ*\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00112\b\b\u0001\u0010G\u001a\u00020\u001c2\b\b\u0003\u0010H\u001a\u00020\u001cH§@¢\u0006\u0004\bJ\u0010:J4\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u00112\b\b\u0001\u0010K\u001a\u00020\u00022\b\b\u0001\u0010L\u001a\u00020\u00022\b\b\u0001\u0010M\u001a\u00020\u001cH§@¢\u0006\u0004\bO\u0010PJ(\u0010R\u001a\u00020Q2\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH§@¢\u0006\u0004\bR\u0010\u0014J$\u0010U\u001a\u00020T2\b\b\u0001\u0010;\u001a\u00020\u00022\b\b\u0003\u0010S\u001a\u00020\u0002H§@¢\u0006\u0004\bU\u0010VJ4\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u00112\b\b\u0001\u0010G\u001a\u00020\u001c2\b\b\u0003\u0010H\u001a\u00020\u001c2\b\b\u0003\u0010>\u001a\u00020\u0002H§@¢\u0006\u0004\bX\u0010YJ \u0010[\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0001\u0010Z\u001a\u00020\u0002H§@¢\u0006\u0004\b[\u0010\u0018J\\\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u00022\b\b\u0001\u0010\\\u001a\u00020\u00022\b\b\u0001\u0010]\u001a\u00020\u00022\b\b\u0001\u0010^\u001a\u00020\u00022\b\b\u0001\u0010_\u001a\u00020\u00022\b\b\u0001\u0010`\u001a\u00020\u00022\b\b\u0001\u0010a\u001a\u00020\u0002H§@¢\u0006\u0004\bb\u0010cJ\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u0011H§@¢\u0006\u0004\be\u0010\u001aJ \u0010g\u001a\b\u0012\u0004\u0012\u00020f0\u00112\b\b\u0001\u0010Z\u001a\u00020\u0002H§@¢\u0006\u0004\bg\u0010\u0018J*\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0001\u0010h\u001a\u00020\u00022\b\b\u0001\u0010i\u001a\u00020\u0002H§@¢\u0006\u0004\bj\u0010VJ\u0018\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0\u0011H§@¢\u0006\u0004\bl\u0010\u001aJ\u0016\u0010n\u001a\b\u0012\u0004\u0012\u00020m0\u0011H§@¢\u0006\u0004\bn\u0010\u001aJ6\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0\u00112\b\b\u0001\u0010o\u001a\u00020\u001c2\b\b\u0001\u0010h\u001a\u00020\u00022\b\b\u0001\u0010i\u001a\u00020\u0002H§@¢\u0006\u0004\bq\u0010rJ*\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\u00112\b\b\u0001\u0010s\u001a\u00020\u001c2\b\b\u0001\u0010t\u001a\u00020\u0002H§@¢\u0006\u0004\bv\u0010wJ\u0016\u0010x\u001a\b\u0012\u0004\u0012\u00020m0\u0011H§@¢\u0006\u0004\bx\u0010\u001aJ\u001a\u0010z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010y\u0018\u00010\u0011H§@¢\u0006\u0004\bz\u0010\u001aJ>\u0010~\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00112\n\b\u0003\u0010{\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010|\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010}\u001a\u0004\u0018\u00010\u001cH§@¢\u0006\u0004\b~\u0010\u007fJ@\u0010\u0084\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u0001\u0018\u00010\u00112\t\b\u0001\u0010\u0080\u0001\u001a\u00020\u001c2\t\b\u0001\u0010\u0081\u0001\u001a\u00020\u001c2\u000b\b\u0003\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b\u0084\u0001\u0010YJ\u001d\u0010\u0086\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u0001\u0018\u00010\u0011H§@¢\u0006\u0005\b\u0086\u0001\u0010\u001aJ#\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u0002040\u00112\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b\u0088\u0001\u0010\u0018J#\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020f0\u00112\t\b\u0001\u0010\u0089\u0001\u001a\u00020\u0002H§@¢\u0006\u0005\b\u008a\u0001\u0010\u0018J#\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010\u00112\b\b\u0001\u0010h\u001a\u00020\u0002H§@¢\u0006\u0005\b\u008c\u0001\u0010\u0018J/\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u00112\b\b\u0001\u0010h\u001a\u00020\u00022\t\b\u0001\u0010\u008d\u0001\u001a\u00020\u001cH§@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J1\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00112\t\b\u0001\u0010\u0091\u0001\u001a\u00020\u001c2\u000b\b\u0001\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0005\b\u0094\u0001\u0010w¨\u0006\u0095\u0001À\u0006\u0003"}, d2 = {"Lgi1;", "", "", "URL", "Ltu8;", "message", "Lcom/newleaf/app/android/victor/report/entity/ReportRespon;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ltu8;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "base64Tag", "b", "(Ljava/lang/String;Ltu8;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/Call;", "f", "(Ltu8;Ljava/lang/String;)Lretrofit2/Call;", "", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/bean/UserInfo;", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceBrand", "Lcom/newleaf/app/android/victor/bean/SysConfigInfo;", "C", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "", "gid", AppLovinEventParameters.PRODUCT_IDENTIFIER, "sku2", "isPaypal", "isQuickBuy", "orderSrc", "playTraceId", "identifier", "hisSubOrder", "basePlanId", "createOrderReport", "Lcom/newleaf/app/android/victor/bean/CreateOrderResponse;", "y", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ifCompliance", "reportChannel", "Lcom/newleaf/app/android/victor/bean/OrderResponse;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payType", "ifRenewal", "m", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/CheckResponse;", "p", "drbProcess", "disable", "Lcom/newleaf/app/android/victor/bean/StoreSkuInfo;", "F", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", BidResponsed.KEY_TOKEN, "Lcom/newleaf/app/android/victor/fcm/UpdateUserTokenResponse;", "B", "hasVipPoint", "recallParam", "onlyRecall", "Lcom/newleaf/app/android/victor/bean/NoticeResp;", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/LotteryPopupConfig;", "n", "u", "isWeb", "isNewEarnReward", "Lcom/newleaf/app/android/victor/bean/UserSysConfigInfo;", "D", "appUa", "did", "coldstart", "Lcom/newleaf/app/android/victor/bean/CustomLinkData;", "J", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/QueryTokenResponse;", "L", "fields", "Lcom/newleaf/app/android/victor/bean/QueryUserInfoResponse;", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/MsgRedPointBean;", "H", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callbackData", "r", "deviceModel", "osName", "osVersion", "adId", "androidId", "fingerprint", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/newleaf/app/android/victor/bean/SplashConfigBean;", "w", "Lcom/newleaf/app/android/victor/bean/GoogleUacRespInfo;", "c", "bookId", "chapterId", "j", "Lcom/newleaf/app/android/victor/bean/VipEntryInfoResp;", "K", "", "M", "playSecond", "Lcom/newleaf/app/android/victor/bean/ReportPlayDurationResp;", "s", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sid", "openId", "Lcom/newleaf/app/android/victor/bean/UpdateUidPopupInfo;", "I", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Lcom/newleaf/app/android/victor/bean/AutoUnlockResp;", "E", "episode", "novel", "comic", "l", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "page", "pageSize", "filter", "Lcom/newleaf/app/android/victor/bean/BillRecordEntity;", "z", "Lcom/newleaf/app/android/victor/bean/RewardCoinsEntity;", "v", "orderId", "N", "googleUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/newleaf/app/android/victor/bean/DeeplinkRecommendJumpInfo;", INetworkDiagnosis.DNS_TYPE_IPv4, "reasonType", "Lcom/newleaf/app/android/victor/bean/NegativeFeedBackBean;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "strategy", "Lcom/newleaf/app/android/victor/bean/SdkTypeResponseBean;", "t", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface gi1 {
    @FormUrlEncoded
    @POST("api/ms/hall/getRecommendHallByType")
    @Nullable
    Object A(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<DeeplinkRecommendJumpInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/updateUserToken")
    @Nullable
    Object B(@Field(BidResponsed.KEY_TOKEN) @NotNull String str, @NotNull Continuation<? super BaseResp<UpdateUserTokenResponse>> continuation);

    @Nullable
    @FormUrlEncoded
    @Headers({"requestType:static"})
    @POST("api/video/sys/getSysCfg")
    Object C(@Field("dev_brand") @NotNull String str, @NotNull Continuation<? super BaseResp<SysConfigInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/sys/getUserCfg")
    @Nullable
    Object D(@Field("is_web") int i2, @Field("is_new_reward_cfg") int i3, @NotNull Continuation<? super BaseResp<UserSysConfigInfo>> continuation);

    @POST("api/comm/profile/getAutoUnlock")
    @Nullable
    Object E(@NotNull Continuation<? super BaseResp<AutoUnlockResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getStoreListV4")
    @Nullable
    Object F(@Field("drb_process") int i2, @Field("disable_discount") int i3, @NotNull Continuation<? super BaseResp<StoreSkuInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/createOrder")
    @Nullable
    Object G(@Field("gid") int i2, @Field("source") @Nullable String str, @Field(AppLovinEventParameters.PRODUCT_IDENTIFIER) @Nullable String str2, @Field("is_quick_buy") int i3, @Field("order_source") @NotNull String str3, @Field("play_trace_id") @Nullable String str4, @Field("identifier") @Nullable String str5, @Field("base_plan_id") @Nullable String str6, @Field("if_compliance") @Nullable Integer num, @Field("report_channel") @Nullable Integer num2, @Field("create_order_report") @Nullable String str7, @NotNull Continuation<? super BaseResp<OrderResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/earn-reward/redPoint")
    @Nullable
    Object H(@Field("is_web") int i2, @Field("is_new_reward_cfg") int i3, @Field("has_vip_point") @NotNull String str, @NotNull Continuation<? super BaseResp<MsgRedPointBean>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/thirdLoginPopup")
    @Nullable
    Object I(@Field("sid") int i2, @Field(Scopes.OPEN_ID) @NotNull String str, @NotNull Continuation<? super BaseResp<UpdateUidPopupInfo>> continuation);

    @FormUrlEncoded
    @POST("api/comm/apLink/receive")
    @Nullable
    Object J(@Field("appUa") @NotNull String str, @Field("did") @NotNull String str2, @Field("coldstart") int i2, @NotNull Continuation<? super BaseResp<CustomLinkData>> continuation);

    @POST("api/video/hall/getVipBanner")
    @Nullable
    Object K(@NotNull Continuation<? super BaseResp<VipEntryInfoResp>> continuation);

    @FormUrlEncoded
    @POST("https://open.tiktokapis.com/v2/oauth/token/")
    @Nullable
    Object L(@FieldMap @NotNull Map<String, String> map, @NotNull Continuation<? super QueryTokenResponse> continuation);

    @POST("api/video/earn-reward/finishShare")
    @Nullable
    Object M(@NotNull Continuation<? super BaseResp<Boolean>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/getOrderStatus")
    @Nullable
    Object N(@Field(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID) @NotNull String str, @NotNull Continuation<? super BaseResp<CheckResponse>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/userLogin")
    @Nullable
    Object a(@FieldMap @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResp<UserInfo>> continuation);

    @POST
    @Nullable
    Object b(@Url @Nullable String str, @Body @Nullable tu8 tu8Var, @Tag @NotNull String str2, @NotNull Continuation<? super ReportRespon> continuation);

    @FormUrlEncoded
    @POST("api/video/user/googleUACDDL")
    @Nullable
    Object c(@Field("callback_data") @NotNull String str, @NotNull Continuation<? super BaseResp<GoogleUacRespInfo>> continuation);

    @FormUrlEncoded
    @POST("api/video/sys/decryptReferrer")
    @Nullable
    Object d(@Field("cipher") @NotNull String str, @NotNull Continuation<? super BaseResp<GoogleUacRespInfo>> continuation);

    @Headers({"requestType:static"})
    @POST("https://d1k8g7qaebqd28.cloudfront.net/api/video/sys/domainSpeedTest")
    @Nullable
    Object e(@NotNull Continuation<? super BaseResp<Object>> continuation);

    @POST(OkHttpEventUploader.PERFORMANCE_EVENT_LOG_PATH)
    @Nullable
    Call<ReportRespon> f(@Body @Nullable tu8 message, @Tag @NotNull String base64Tag);

    @POST("/api/video/user/getChecusAttribution")
    @Nullable
    Object g(@NotNull Continuation<? super BaseResp<Boolean>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/updateDevFp")
    @Nullable
    Object h(@Field(TtmlNode.TAG_BR) @NotNull String str, @Field("md") @NotNull String str2, @Field("pl") @NotNull String str3, @Field("ov") @NotNull String str4, @Field("aid") @NotNull String str5, @Field("oid") @NotNull String str6, @Field("fp") @NotNull String str7, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @GET("https://open.tiktokapis.com/v2/user/info/")
    @Nullable
    Object i(@Header("Authorization") @NotNull String str, @NotNull @Query("fields") String str2, @NotNull Continuation<? super QueryUserInfoResponse> continuation);

    @FormUrlEncoded
    @POST("api/video/chapter/share")
    @Nullable
    Object j(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/addFeedbackRecords")
    @Nullable
    Object k(@Field("book_id") @NotNull String str, @Field("reason_type") int i2, @NotNull Continuation<? super BaseResp<NegativeFeedBackBean>> continuation);

    @FormUrlEncoded
    @POST("api/comm/profile/autoUnlockSetting")
    @Nullable
    Object l(@Field("episode") @Nullable Integer num, @Field("novel") @Nullable Integer num2, @Field("comic") @Nullable Integer num3, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/createThirdPayOrder")
    @Nullable
    Object m(@Field("gid") int i2, @Field("source") @Nullable String str, @Field(AppLovinEventParameters.PRODUCT_IDENTIFIER) @Nullable String str2, @Field("is_quick_buy") int i3, @Field("order_source") @NotNull String str3, @Field("play_trace_id") @Nullable String str4, @Field("identifier") @Nullable String str5, @Field("base_plan_id") @Nullable String str6, @Field("payType") @Nullable Integer num, @Field("if_renewal") @Nullable Integer num2, @Field("report_channel") @Nullable Integer num3, @Field("create_order_report") @Nullable String str7, @NotNull Continuation<? super BaseResp<OrderResponse>> continuation);

    @POST("api/video/lottery-incentive/popup-config")
    @Nullable
    Object n(@NotNull Continuation<? super BaseResp<LotteryPopupConfig>> continuation);

    @FormUrlEncoded
    @POST("api/video/sys/getNotice")
    @Nullable
    Object o(@Field("dev28_has_vip_point") @NotNull String str, @Field("recall_param") @Nullable String str2, @Field("only_recall") @Nullable Integer num, @NotNull Continuation<? super BaseResp<NoticeResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/checkOrder")
    @Nullable
    Object p(@FieldMap @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResp<CheckResponse>> continuation);

    @POST
    @Nullable
    Object q(@Url @Nullable String str, @Body @Nullable tu8 tu8Var, @NotNull Continuation<? super ReportRespon> continuation);

    @FormUrlEncoded
    @POST("api/video/user/reportAAA")
    @Nullable
    Object r(@Field("callback_data") @NotNull String str, @NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/reportPlaybackDuration")
    @Nullable
    Object s(@Field("play_seconds") int i2, @Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @NotNull Continuation<? super BaseResp<ReportPlayDurationResp>> continuation);

    @FormUrlEncoded
    @POST("api/video/user/deviceAdSdkType")
    @Nullable
    Object t(@Field("type") int i2, @Field("strategy") @Nullable String str, @NotNull Continuation<? super BaseResp<SdkTypeResponseBean>> continuation);

    @POST("api/video/lottery-incentive/duration-card/pause")
    @Nullable
    Object u(@NotNull Continuation<? super BaseResp<Object>> continuation);

    @POST("api/comm/profile/rewardCoins")
    @Nullable
    Object v(@NotNull Continuation<? super BaseResp<RewardCoinsEntity>> continuation);

    @POST("api/video/app/getSplashScreenConfig")
    @Nullable
    Object w(@NotNull Continuation<? super BaseResp<SplashConfigBean>> continuation);

    @Headers({"requestType:static"})
    @POST("api/video/sys/domainSpeedTest")
    @Nullable
    Object x(@NotNull Continuation<? super BaseResp<Object>> continuation);

    @FormUrlEncoded
    @POST("api/video/store/createOrder")
    @Nullable
    Object y(@Field("gid") @Nullable Integer num, @Field("source") @Nullable String str, @Field(AppLovinEventParameters.PRODUCT_IDENTIFIER) @Nullable String str2, @Field("payType") int i2, @Field("is_quick_buy") @Nullable Integer num2, @Field("order_source") @Nullable String str3, @Field("play_trace_id") @Nullable String str4, @Field("identifier") @Nullable String str5, @Field("his_sub_orders") @Nullable String str6, @Field("base_plan_id") @Nullable String str7, @Field("create_order_report") @Nullable String str8, @NotNull Continuation<? super BaseResp<CreateOrderResponse>> continuation);

    @FormUrlEncoded
    @POST("api/comm/profile/coinsHistory")
    @Nullable
    Object z(@Field("page") int i2, @Field("page_size") int i3, @Field("filter") @Nullable String str, @NotNull Continuation<? super BaseResp<BillRecordEntity>> continuation);
}
