package com.newleaf.app.android.victor.player.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.player.AliPlayer;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.crazymaple.apm.ApmScene;
import com.crazymaple.apm.SpanResult;
import com.crazymaple.common.base.AppConfig;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdInfo;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.foryou.view.ForYouGuideView;
import com.newleaf.app.android.victor.manager.PipManager$Status;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.PlayBackReport$CommonParameter;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.ad.VideoInsertCardManager$ResetScene;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.CoinsExperience;
import com.newleaf.app.android.victor.player.bean.DrainageBook;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.LotteryChapterProp;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.PlaylistRecommendBook;
import com.newleaf.app.android.victor.player.bean.PlaylistRecommendData;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.bean.TagRecommendBean;
import com.newleaf.app.android.victor.player.bean.VoteEntrance;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.ContinueToWatchTopHintDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.player.widgetView.PreviewLayout;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.util.interpolator.CubicBezierInterpolator$Type;
import com.newleaf.app.android.victor.util.p;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.newleaf.app.android.victor.webReward.b;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a86;
import defpackage.aa4;
import defpackage.ab6;
import defpackage.ah6;
import defpackage.aw7;
import defpackage.bh7;
import defpackage.bt1;
import defpackage.bw7;
import defpackage.cp3;
import defpackage.ct1;
import defpackage.cw7;
import defpackage.d96;
import defpackage.dd1;
import defpackage.do4;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.dy7;
import defpackage.dz7;
import defpackage.ei1;
import defpackage.ex0;
import defpackage.f6c;
import defpackage.fea;
import defpackage.fo8;
import defpackage.fr7;
import defpackage.ft6;
import defpackage.fw7;
import defpackage.gd7;
import defpackage.gf7;
import defpackage.gf8;
import defpackage.go4;
import defpackage.goa;
import defpackage.gw7;
import defpackage.hv7;
import defpackage.hw7;
import defpackage.i2b;
import defpackage.itb;
import defpackage.iw7;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jo4;
import defpackage.js1;
import defpackage.jta;
import defpackage.jw7;
import defpackage.jz7;
import defpackage.k5b;
import defpackage.ki;
import defpackage.ki1;
import defpackage.ks6;
import defpackage.ktb;
import defpackage.kw7;
import defpackage.l2c;
import defpackage.l5b;
import defpackage.lb0;
import defpackage.lk6;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.lw7;
import defpackage.m03;
import defpackage.mb1;
import defpackage.mf9;
import defpackage.mr6;
import defpackage.mtb;
import defpackage.n39;
import defpackage.ntb;
import defpackage.nw7;
import defpackage.ofa;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.os6;
import defpackage.ox7;
import defpackage.oya;
import defpackage.p57;
import defpackage.ph6;
import defpackage.pq1;
import defpackage.ps6;
import defpackage.ps7;
import defpackage.pw4;
import defpackage.px8;
import defpackage.qc4;
import defpackage.qc9;
import defpackage.qf;
import defpackage.qj1;
import defpackage.qp9;
import defpackage.qr5;
import defpackage.qub;
import defpackage.qv7;
import defpackage.qy9;
import defpackage.r97;
import defpackage.rea;
import defpackage.rp4;
import defpackage.rq8;
import defpackage.rv;
import defpackage.s4b;
import defpackage.s5;
import defpackage.si;
import defpackage.slb;
import defpackage.sv7;
import defpackage.t97;
import defpackage.te6;
import defpackage.to4;
import defpackage.tp4;
import defpackage.tq0;
import defpackage.tt8;
import defpackage.tv;
import defpackage.tv7;
import defpackage.u8b;
import defpackage.ub1;
import defpackage.uv7;
import defpackage.v10;
import defpackage.va3;
import defpackage.vb;
import defpackage.vv7;
import defpackage.wc;
import defpackage.wg;
import defpackage.wi;
import defpackage.wo4;
import defpackage.wu7;
import defpackage.wv7;
import defpackage.wy4;
import defpackage.x20;
import defpackage.x94;
import defpackage.xa;
import defpackage.xc;
import defpackage.xr2;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.y02;
import defpackage.y94;
import defpackage.yt9;
import defpackage.yv7;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zv7;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0004¥\u0001\u0082\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\bE\u00104J\u0017\u0010G\u001a\u00020\u00192\u0006\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u00104J\u000f\u0010H\u001a\u00020\u0019H\u0002¢\u0006\u0004\bH\u0010IR\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\"\u0010T\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010\u001d\"\u0004\bS\u0010\u001bR\"\u0010Y\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010\u001f\"\u0004\bX\u00104R\"\u0010^\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\u0016\"\u0004\b]\u0010#R$\u0010f\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010j\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR$\u0010n\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010a\u001a\u0004\bl\u0010c\"\u0004\bm\u0010eR\u001b\u0010r\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u00108R#\u0010x\u001a\n t*\u0004\u0018\u00010s0s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010p\u001a\u0004\bv\u0010wR\"\u0010z\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010[\u001a\u0004\bz\u0010\u0016\"\u0004\b{\u0010#R\"\u0010}\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010[\u001a\u0004\b}\u0010\u0016\"\u0004\b~\u0010#R%\u0010\u0080\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010[\u001a\u0005\b\u0080\u0001\u0010\u0016\"\u0005\b\u0081\u0001\u0010#R.\u0010\u0089\u0001\u001a\u00070\u0082\u0001R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010p\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0090\u0001\u0010p\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R(\u0010\u0097\u0001\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010a\u001a\u0005\b\u0095\u0001\u0010c\"\u0005\b\u0096\u0001\u0010eR(\u0010\u009b\u0001\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010a\u001a\u0005\b\u0099\u0001\u0010c\"\u0005\b\u009a\u0001\u0010eR \u0010 \u0001\u001a\u00030\u009c\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0001\u0010p\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0013\u0010¢\u0001\u001a\u00020\u00148F¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0016R\u0016\u0010¤\u0001\u001a\u00020<8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010>¨\u0006¦\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/PlayerContainerView2;", "Landroid/widget/FrameLayout;", "Lrp4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getReportVideoRealQuality", "()Ljava/lang/String;", "Lkotlin/Pair;", "getVideoDimensions", "()Lkotlin/Pair;", "Landroidx/recyclerview/widget/RecyclerView;", "getPlayerListView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "getInitDataStatus", "()Z", "Lcom/newleaf/app/android/victor/player/view/h;", "model", "", "setViewModel", "(Lcom/newleaf/app/android/victor/player/view/h;)V", "getViewModel", "()Lcom/newleaf/app/android/victor/player/view/h;", "getCurrentPosition", "()I", "getUserPauseStatus", "value", "setUserPauseStatus", "(Z)V", "Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "getRecommendFragment", "()Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "Lfea;", "getEarnRewardDialog", "()Lfea;", "Lcom/newleaf/app/android/victor/common/vote/EpisodeVoteDialog;", "getVoteDialog", "()Lcom/newleaf/app/android/victor/common/vote/EpisodeVoteDialog;", "getVipSubscribeDialogStatus", "()Ljava/lang/Boolean;", "Lgo4;", "getImaManager", "()Lgo4;", "strategy", "setViewStrategy", "(I)V", "getViewStrategy", "Lcom/newleaf/app/android/victor/notice/c;", "getNSubscribeManager", "()Lcom/newleaf/app/android/victor/notice/c;", "Lcom/facebook/v;", "getFacebookLoginCallback", "()Lcom/facebook/v;", "", "getPlayerPositionTime", "()J", "Loq8;", "getPlayProperty", "()Loq8;", "Ltp4;", "getPlayControl", "()Ltp4;", "setSwitchQualityType", TJAdUnitConstants.String.ORIENTATION, "setScreenOrientation", "getHdExperienceRight", "()V", "Lcom/newleaf/app/android/victor/player/view/PagerLayoutWithCacheManager;", "e", "Lcom/newleaf/app/android/victor/player/view/PagerLayoutWithCacheManager;", "getPlayerLayoutManager", "()Lcom/newleaf/app/android/victor/player/view/PagerLayoutWithCacheManager;", "playerLayoutManager", "f", "Lcom/newleaf/app/android/victor/player/view/h;", "getMViewModel", "setMViewModel", "mViewModel", "l", "I", "getMCurrentPosition", "setMCurrentPosition", "mCurrentPosition", "m", "Z", "getNeedShowCatalogDialog", "setNeedShowCatalogDialog", "needShowCatalogDialog", "Landroid/view/View;", "n", "Landroid/view/View;", "getSpeedPlayerLayout", "()Landroid/view/View;", "setSpeedPlayerLayout", "(Landroid/view/View;)V", "speedPlayerLayout", "o", "getRecommendBookLayout", "setRecommendBookLayout", "recommendBookLayout", "p", "getRemindLayout", "setRemindLayout", "remindLayout", "v", "Lkotlin/Lazy;", "getNoticeSubscribeManager", "noticeSubscribeManager", "Ldy7;", "kotlin.jvm.PlatformType", "w", "getMBinding", "()Ldy7;", "mBinding", "x", "isUserPause", "setUserPause", "y", "isCompletionState", "setCompletionState", "z", "isUserAlreadyExecutorStart", "setUserAlreadyExecutorStart", "Lfw7;", "E", "Lfw7;", "getActionHandler", "()Lfw7;", "setActionHandler", "(Lfw7;)V", "actionHandler", "Lcom/newleaf/app/android/victor/hall/foryou/manage/c;", "F", "getPromotionHelper", "()Lcom/newleaf/app/android/victor/hall/foryou/manage/c;", "promotionHelper", "Lcom/newleaf/app/android/victor/player/opening/h;", "H", "getOpeningAnimInterceptor", "()Lcom/newleaf/app/android/victor/player/opening/h;", "openingAnimInterceptor", "L", "getHdExperienceIDLayout", "setHdExperienceIDLayout", "hdExperienceIDLayout", "M", "getImaPlayLayout", "setImaPlayLayout", "imaPlayLayout", "Lcom/newleaf/app/android/victor/player/view/d;", "f0", "getPlayerContainerHelper", "()Lcom/newleaf/app/android/victor/player/view/d;", "playerContainerHelper", "getVoteEntranceLongShow", "voteEntranceLongShow", "getVideoPositionTime", "videoPositionTime", "gw7", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerContainerView2 extends FrameLayout implements rp4 {
    public static final /* synthetic */ int m0 = 0;
    public boolean A;
    public boolean B;
    public CatalogDialog2 C;
    public final long D;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public fw7 actionHandler;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Lazy promotionHelper;
    public View G;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Lazy openingAnimInterceptor;
    public volatile int I;
    public int J;
    public boolean K;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public View hdExperienceIDLayout;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public View imaPlayLayout;
    public go4 N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public tp4 R;
    public tp4 S;
    public oq8 T;
    public ContinueToWatchTopHintDialog U;
    public yt9 V;
    public long W;
    public boolean a;
    public String a0;
    public com.newleaf.app.android.victor.player.statistics.c b;
    public long b0;
    public boolean c;
    public boolean c0;
    public l d;
    public final LinkedHashMap d0;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PagerLayoutWithCacheManager playerLayoutManager;
    public final LinkedHashSet e0;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public h mViewModel;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public final Lazy playerContainerHelper;
    public ExitRecommendV3Dialog g;
    public xw5 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ExitRecommendDialog f2247h;
    public boolean h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.newleaf.app.android.victor.player.dialog.a f2248i;
    public final AtomicBoolean i0;
    public BeforeCompleteRecommendDialog j;
    public final g j0;
    public int k;
    public final ph6 k0;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int mCurrentPosition;
    public final zv7 l0;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean needShowCatalogDialog;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public View speedPlayerLayout;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public View recommendBookLayout;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View remindLayout;
    public SerialBeforeCompleteView q;
    public boolean r;
    public String s;
    public fea t;
    public EpisodeVoteDialog u;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy noticeSubscribeManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean isUserPause;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean isCompletionState;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean isUserAlreadyExecutorStart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.playerLayoutManager = new PagerLayoutWithCacheManager(context);
        this.k = -1;
        this.noticeSubscribeManager = kotlin.a.b(new r97(11));
        this.mBinding = kotlin.a.b(new nw7(this, 0));
        this.D = 800L;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.actionHandler = new fw7(this, looperMyLooper);
        this.promotionHelper = kotlin.a.b(new r97(12));
        this.openingAnimInterceptor = kotlin.a.b(new tv7(this, 24));
        this.I = -1;
        this.a0 = "";
        this.d0 = new LinkedHashMap();
        this.e0 = new LinkedHashSet();
        this.playerContainerHelper = kotlin.a.b(new tv7(this, 29));
        this.i0 = new AtomicBoolean(false);
        PlayerMultipleControlView2 playerMultipleControlView2 = getMBinding().t;
        playerMultipleControlView2.getClass();
        this.R = playerMultipleControlView2;
        PreviewLayout previewLayout = getMBinding().K;
        previewLayout.getClass();
        goa.b(goa.e(180.0f), previewLayout);
        FrameLayout frameLayout = getMBinding().v;
        frameLayout.getClass();
        goa.b(goa.e(80.0f), frameLayout);
        FrameLayout frameLayout2 = getMBinding().v;
        frameLayout2.getClass();
        u8b.a(frameLayout2, -1, -2);
        this.R.setContainerView(this);
        this.j0 = new g(this);
        this.k0 = new ph6(this, 10);
        this.l0 = new zv7(this, 5);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        if (r5 == r7) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(com.newleaf.app.android.victor.player.view.PlayerContainerView2 r5, java.lang.String r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof com.newleaf.app.android.victor.player.view.PlayerContainerView2$hasInterstitialAd$1
            if (r0 == 0) goto L16
            r0 = r7
            com.newleaf.app.android.victor.player.view.PlayerContainerView2$hasInterstitialAd$1 r0 = (com.newleaf.app.android.victor.player.view.PlayerContainerView2$hasInterstitialAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.newleaf.app.android.victor.player.view.PlayerContainerView2$hasInterstitialAd$1 r0 = new com.newleaf.app.android.victor.player.view.PlayerContainerView2$hasInterstitialAd$1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L43
            if (r1 == r4) goto L3b
            if (r1 != r2) goto L34
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r5)
            goto L7c
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L3b:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r5)
            goto L69
        L43:
            kotlin.b.b(r5)
            com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel r5 = com.newleaf.app.android.victor.ad.cmsAd.c.a
            boolean r5 = com.newleaf.app.android.victor.ad.cmsAd.c.i()
            if (r5 == 0) goto L88
            if (r6 != 0) goto L58
            java.lang.String r5 = "PlayCommon"
            java.lang.String r6 = "RsAdManager hasInterstitialAd subDisplayPointId is Null"
            defpackage.rv.C(r5, r6)
            goto La7
        L58:
            com.cms.ad.sdk.api.CmsAdSdk$Companion r5 = com.cms.ad.sdk.api.CmsAdSdk.INSTANCE
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r1
            r0.label = r4
            java.lang.Object r5 = r5.getInterstitialInstance(r6, r0)
            if (r5 != r7) goto L69
            goto L7b
        L69:
            com.cms.ad.sdk.api.interstitial.InterstitialAd r5 = (com.cms.ad.sdk.api.interstitial.InterstitialAd) r5
            if (r5 == 0) goto L83
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.label = r2
            java.lang.Object r5 = r5.isReady(r0)
            if (r5 != r7) goto L7c
        L7b:
            return r7
        L7c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L84
        L83:
            r5 = r3
        L84:
            if (r5 == 0) goto La7
        L86:
            r3 = r4
            goto La7
        L88:
            kotlin.Lazy r5 = com.newleaf.app.android.victor.ad.g.u
            com.newleaf.app.android.victor.ad.g r5 = defpackage.n39.o()
            c55 r6 = r5.c()
            java.lang.String r6 = r6.a
            boolean r6 = com.google.android.gms.ads.interstitial.InterstitialAdPreloader.isAdAvailable(r6)
            if (r6 != 0) goto L86
            c55 r5 = r5.f()
            java.lang.String r5 = r5.a
            boolean r5 = com.google.android.gms.ads.interstitial.InterstitialAdPreloader.isAdAvailable(r5)
            if (r5 == 0) goto La7
            goto L86
        La7:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerContainerView2.C(com.newleaf.app.android.victor.player.view.PlayerContainerView2, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void D(PlayerContainerView2 playerContainerView2) {
        go4 go4Var;
        to4 to4Var;
        View viewFindViewById;
        View viewFindViewById2;
        com.newleaf.app.android.victor.player.dialog.a aVar = playerContainerView2.f2248i;
        if (aVar != null) {
            aVar.f();
        }
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = playerContainerView2.j;
        if (beforeCompleteRecommendDialog != null) {
            beforeCompleteRecommendDialog.dismissAllowingStateLoss();
        }
        CompletePlayRewardView completePlayRewardView = playerContainerView2.getMBinding().B;
        completePlayRewardView.getClass();
        completePlayRewardView.setVisibility(8);
        boolean vip_iaa_show = com.newleaf.app.android.victor.manager.k.k.r().getVip_iaa_show();
        View view = playerContainerView2.imaPlayLayout;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.vip_subscribe)) != null) {
            viewFindViewById2.setVisibility(vip_iaa_show ? 0 : 8);
        }
        View view2 = playerContainerView2.imaPlayLayout;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.bottom_layout)) != null) {
            viewFindViewById.setVisibility(vip_iaa_show ? 0 : 8);
        }
        View view3 = playerContainerView2.imaPlayLayout;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        com.newleaf.app.android.victor.player.statistics.c cVar = playerContainerView2.b;
        if (cVar != null) {
            cVar.d();
        }
        Context context = playerContainerView2.getContext();
        context.getClass();
        if (!((CommonActivity) context).x) {
            oq7 oq7Var = playerContainerView2.getMViewModel().w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (!oq7Var.e(null) && (go4Var = playerContainerView2.N) != null && (to4Var = go4Var.k) != null) {
                to4Var.a();
            }
        }
        lt8.a.j1("appEntry_show", "in_stream_ad", null);
    }

    public static final void E(PlayerContainerView2 playerContainerView2, View view) {
        if (view.getVisibility() == 0 && view.getAlpha() == 1.0f) {
            return;
        }
        view.animate().cancel();
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(500L).setInterpolator(CubicBezierInterpolator$Type.EASE_IN_OUT.create()).start();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    public static final void F(PlayerContainerView2 playerContainerView2, fo8 fo8Var) {
        EpisodeEntity episodeEntityK;
        String book_id;
        String chapter_id;
        to4 to4Var;
        playerContainerView2.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - playerContainerView2.W >= 1000 && (episodeEntityK = playerContainerView2.getMViewModel().K()) != null) {
            String str = fo8Var != null ? fo8Var.a : null;
            if (str != null && str.length() != 0) {
                if (!Intrinsics.b(fo8Var != null ? fo8Var.a : null, episodeEntityK.getBook_id())) {
                    return;
                }
            }
            if (fo8Var != null) {
                book_id = fo8Var.a;
                if (book_id.length() <= 0) {
                    book_id = null;
                }
                if (book_id == null) {
                    book_id = episodeEntityK.getBook_id();
                }
            } else {
                book_id = episodeEntityK.getBook_id();
            }
            if (fo8Var != null) {
                String str2 = fo8Var.b;
                chapter_id = str2.length() > 0 ? str2 : null;
                if (chapter_id == null) {
                    chapter_id = episodeEntityK.getChapter_id();
                }
            } else {
                chapter_id = episodeEntityK.getChapter_id();
            }
            playerContainerView2.W = jElapsedRealtime;
            if (fo8Var == null || fo8Var.e) {
                PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                if (playletEntity != null) {
                    playletEntity.setVip_status(1);
                }
                Lazy lazy = wo4.r;
                if (te6.h0().q.z) {
                    if (xxa.a.p0()) {
                        te6.h0().d();
                    } else {
                        to4 to4Var2 = te6.h0().j;
                        if (to4Var2 != null) {
                            to4Var2.d();
                        }
                    }
                }
                go4 go4Var = playerContainerView2.N;
                if (go4Var != null && go4Var.l.z) {
                    boolean zP0 = xxa.a.p0();
                    go4 go4Var2 = playerContainerView2.N;
                    if (zP0) {
                        if (go4Var2 != null) {
                            go4Var2.d.x(0.0f, go4Var2.l.A);
                            go4Var2.a();
                        }
                    } else if (go4Var2 != null && (to4Var = go4Var2.k) != null) {
                        to4Var.d();
                    }
                }
                EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                if (episodeEntity == null || episodeEntity.getViewType() != 2) {
                    h mViewModel = playerContainerView2.getMViewModel();
                    Integer num = (Integer) playerContainerView2.getMViewModel().x.getValue();
                    mViewModel.s0(num != null ? num.intValue() : 0, book_id, chapter_id, true);
                } else {
                    playerContainerView2.getMViewModel().r0(book_id);
                }
                playerContainerView2.getMViewModel().z();
            }
        }
    }

    public static final void G(PlayerContainerView2 playerContainerView2) {
        RecommendData middleRecommend;
        List<RecommendBook> books;
        RecommendBook recommendBook;
        ArrayList arrayList = null;
        SerialBeforeCompleteView serialBeforeCompleteView = null;
        playerContainerView2.getMViewModel().G = null;
        playerContainerView2.getMBinding().v.setVisibility(8);
        View view = playerContainerView2.recommendBookLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        RecommendBean recommendBean = playerContainerView2.getMViewModel().G0;
        if (recommendBean == null || (middleRecommend = recommendBean.getMiddleRecommend()) == null || (books = middleRecommend.getBooks()) == null) {
            return;
        }
        playerContainerView2.getMViewModel().L0 = true;
        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        if (lVar.i0() && playletEntity != null && playletEntity.getSerial_status() == 1 && episodeEntity != null) {
            SerialBeforeCompleteView serialBeforeCompleteView2 = playerContainerView2.q;
            if (serialBeforeCompleteView2 == null) {
                ViewStub viewStub = (ViewStub) playerContainerView2.getMBinding().N.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                SerialBeforeCompleteView serialBeforeCompleteView3 = viewInflate instanceof SerialBeforeCompleteView ? (SerialBeforeCompleteView) viewInflate : null;
                if (serialBeforeCompleteView3 != null) {
                    playerContainerView2.q = serialBeforeCompleteView3;
                    serialBeforeCompleteView = serialBeforeCompleteView3;
                }
                if (serialBeforeCompleteView == null) {
                    return;
                } else {
                    serialBeforeCompleteView2 = serialBeforeCompleteView;
                }
            }
            serialBeforeCompleteView2.setOnReminderDialogStateChanged(new PlayerContainerView2$showRecommendLayout$1$1(playerContainerView2));
            serialBeforeCompleteView2.f(playletEntity, episodeEntity);
            if (z69.c) {
                u8b.a(serialBeforeCompleteView2, Integer.valueOf(goa.e(480.0f)), Integer.valueOf(goa.e(207.0f)));
                return;
            }
            return;
        }
        String strT = lVar.t();
        int iHashCode = strT.hashCode();
        if (iHashCode != -902265784) {
            if (iHashCode == 110119) {
                if (strT.equals("old")) {
                    playerContainerView2.getMBinding().u.setVisibility(0);
                    playerContainerView2.getMBinding().u.b(books, playerContainerView2.getMViewModel().F, playerContainerView2.getMViewModel().R0);
                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                    if (episodeEntity2 == null || (recommendBook = (RecommendBook) CollectionsKt.R(0, books)) == null) {
                        return;
                    }
                    com.newleaf.app.android.victor.report.kissreport.c.X0(lt8.a, "show", recommendBook.getBook_id(), episodeEntity2.getBook_id(), episodeEntity2.getChapter_id(), episodeEntity2.getSerial_number(), 2, 1, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), recommendBook.isManual(), playerContainerView2.getMViewModel().R0, recommendBook.getReport(), null, 4096);
                    return;
                }
                return;
            }
            if (iHashCode != 114586 || !strT.equals("tag")) {
                return;
            }
        } else if (!strT.equals("single")) {
            return;
        }
        RecommendBook recommendBook2 = (RecommendBook) CollectionsKt.R(0, books);
        if (recommendBook2 == null) {
            return;
        }
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = new BeforeCompleteRecommendDialog();
        Bundle bundle = new Bundle();
        List<TagRecommendBean> tag_list = recommendBook2.getTag_list();
        if (tag_list != null) {
            List<TagRecommendBean> list = tag_list;
            arrayList = new ArrayList(dd1.o(list, 10));
            for (TagRecommendBean tagRecommendBean : list) {
                arrayList.add(new TagRecommendBean(tagRecommendBean.getTagId(), tagRecommendBean.getTagName(), EmptyList.INSTANCE));
            }
        }
        bundle.putSerializable("book", RecommendBook.copy$default(recommendBook2, null, null, null, null, 0, null, null, 0, 0, null, 0, null, 0, null, null, null, null, null, null, 0L, arrayList, 0L, 0, null, null, null, 66060287, null));
        EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
        episodeEntity3.getClass();
        bundle.putSerializable("episodeEntity", episodeEntity3);
        int i2 = 2;
        bundle.putInt("dialogType", xxa.a.t().equals("single") ? 1 : 2);
        bundle.putString("playTraceId", playerContainerView2.getMViewModel().R0);
        beforeCompleteRecommendDialog.setArguments(bundle);
        beforeCompleteRecommendDialog.f2201h = new uv7(playerContainerView2, 3);
        beforeCompleteRecommendDialog.j = new wv7(playerContainerView2, i2);
        beforeCompleteRecommendDialog.f2202i = new tv7(playerContainerView2, 11);
        playerContainerView2.j = beforeCompleteRecommendDialog;
        Context context = playerContainerView2.getContext();
        context.getClass();
        beforeCompleteRecommendDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "beforeCompleteRecommendDialog");
    }

    public static final void H(final PlayerContainerView2 playerContainerView2) {
        PlayletEntity playletEntity;
        Object objM806constructorimpl;
        final TextView textView;
        final View view;
        final PlayletEntity playletEntity2;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        try {
            if (playerContainerView2.remindLayout == null && (playletEntity = playerContainerView2.getMViewModel().E) != null) {
                if (playerContainerView2.remindLayout == null) {
                    ViewStub viewStub = (ViewStub) playerContainerView2.getMBinding().M.a;
                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                    playerContainerView2.remindLayout = viewInflate;
                    viewInflate.getClass();
                    viewInflate.setVisibility(8);
                    playerContainerView2.actionHandler.sendEmptyMessageDelayed(1024, 1000L);
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    String book_id = playletEntity.getBook_id();
                    com.newleaf.app.android.victor.notice.c noticeSubscribeManager = playerContainerView2.getNoticeSubscribeManager();
                    String book_id2 = playletEntity.getBook_id();
                    noticeSubscribeManager.getClass();
                    cVar.i("chap_play_scene", "player", "show", "player", book_id, com.newleaf.app.android.victor.notice.c.i(book_id2));
                }
                View view2 = playerContainerView2.remindLayout;
                ImageView imageView = view2 != null ? (ImageView) view2.findViewById(R.id.iv_close) : null;
                View view3 = playerContainerView2.remindLayout;
                ImageView imageView2 = view3 != null ? (ImageView) view3.findViewById(R.id.iv_recommend_poster) : null;
                View view4 = playerContainerView2.remindLayout;
                TextView textView2 = view4 != null ? (TextView) view4.findViewById(R.id.tv_remind) : null;
                View view5 = playerContainerView2.remindLayout;
                View viewFindViewById = view5 != null ? view5.findViewById(R.id.ll_remind) : null;
                View view6 = playerContainerView2.remindLayout;
                AppCompatTextView appCompatTextView = view6 != null ? (AppCompatTextView) view6.findViewById(R.id.tv_title) : null;
                View view7 = playerContainerView2.remindLayout;
                TextView textView3 = view7 != null ? (TextView) view7.findViewById(R.id.tv_book_name) : null;
                View view8 = playerContainerView2.remindLayout;
                TextView textView4 = view8 != null ? (TextView) view8.findViewById(R.id.tv_coming_date) : null;
                Set set = x94.a;
                String book_pic = playletEntity.getBook_pic();
                imageView2.getClass();
                AppCompatTextView appCompatTextView2 = appCompatTextView;
                TextView textView5 = textView3;
                TextView textView6 = textView4;
                ImageView imageView3 = imageView;
                x94.g(book_pic, imageView2, numValueOf, numValueOf, new lw7(playerContainerView2, 1), new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(148.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(111.0f)), null, null, 6, null), 4032);
                View view9 = playerContainerView2.remindLayout;
                CardView cardView = view9 instanceof CardView ? (CardView) view9 : null;
                if (cardView != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(playletEntity.getTrailer_remind_view_color())));
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                    }
                    Integer numValueOf2 = Integer.valueOf(Color.parseColor("#363636"));
                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                        objM806constructorimpl = numValueOf2;
                    }
                    cardView.setCardBackgroundColor(((Number) objM806constructorimpl).intValue());
                }
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(playletEntity.getBook_reserve_name());
                }
                if (appCompatTextView2 != null) {
                    lb0.d(appCompatTextView2, 16.0f, 5.0f, 2);
                }
                if (textView5 != null) {
                    textView5.setText(playletEntity.getBook_title());
                }
                if (xxa.a.T()) {
                    String online_at_text = playletEntity.getOnline_at_text();
                    if (online_at_text != null && online_at_text.length() != 0) {
                        if (textView6 != null) {
                            textView6.setVisibility(0);
                        }
                        if (textView6 != null) {
                            textView6.setText(playerContainerView2.getContext().getString(R.string.book_detail_coming_soon) + " " + online_at_text);
                        }
                    } else if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                } else if (playletEntity.getOnline_at() > 0) {
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    Context context = playerContainerView2.getContext();
                    context.getClass();
                    String strR = bh7.r(context, "yMMMd", playletEntity.getOnline_at() * 1000);
                    if (textView6 != null) {
                        textView6.setText(playerContainerView2.getContext().getString(R.string.book_detail_coming_soon) + " " + strR);
                    }
                } else if (textView6 != null) {
                    textView6.setVisibility(8);
                }
                ds5 ds5VarD = xz8.D(playerContainerView2);
                if (ds5VarD != null) {
                    textView = textView2;
                    view = viewFindViewById;
                    playletEntity2 = playletEntity;
                    ki1.C(androidx.lifecycle.b.a(ds5VarD), null, null, new PlayerContainerView2$showRemindLayout$1$1$3(playerContainerView2, playletEntity2, view, textView, null), 3);
                } else {
                    textView = textView2;
                    view = viewFindViewById;
                    playletEntity2 = playletEntity;
                }
                goa.n(new r97(16), playerContainerView2.remindLayout);
                goa.n(new qv7(4, playerContainerView2, playletEntity2), imageView3);
                goa.n(new Function0() { // from class: com.newleaf.app.android.victor.player.view.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i2 = PlayerContainerView2.m0;
                        PlayerContainerView2 playerContainerView3 = this.a;
                        rp4.a(playerContainerView3, "PlayerContainerView2.noticeSubscribe.remindClick", 6);
                        playerContainerView3.R.show();
                        if (playerContainerView3.g0 == null) {
                            Context context2 = playerContainerView3.getContext();
                            context2.getClass();
                            xw5 xw5Var = new xw5(context2);
                            playerContainerView3.g0 = xw5Var;
                            xw5Var.show();
                        }
                        ds5 ds5VarD2 = xz8.D(playerContainerView3);
                        if (ds5VarD2 == null) {
                            playerContainerView3.Z();
                            return Unit.a;
                        }
                        ki1.C(androidx.lifecycle.b.a(ds5VarD2), null, null, new PlayerContainerView2$showRemindLayout$1$1$6$1(playerContainerView3, playletEntity2, view, textView, null), 3);
                        return Unit.a;
                    }
                }, view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x028c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0294  */
    /* JADX WARN: Code duplicated, block: B:125:0x0296  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:293:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:335:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:385:0x09ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x09af  */
    /* JADX WARN: Code duplicated, block: B:387:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:389:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:390:0x09be  */
    /* JADX WARN: Code duplicated, block: B:392:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:394:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:400:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:403:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:417:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:420:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:421:0x0aaf  */
    /* JADX WARN: Code duplicated, block: B:427:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:436:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:440:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:442:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:495:0x09de A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v88, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [int] */
    /* JADX WARN: Type inference failed for: r7v80 */
    public static void d(EpisodeEntity episodeEntity, PlayerContainerView2 playerContainerView2) {
        long j;
        Integer num;
        Integer num2;
        Integer num3;
        EpisodeEntity episodeEntity2;
        int i2;
        EpisodeEntity episodeEntity3;
        boolean z;
        PlayletEntity playletEntity;
        ArrayList arrayList;
        PlayInfo playInfo;
        PlayInfo playInfo2;
        EpisodeEntity episodeEntity4;
        ?? r7;
        List<String> vtt_lang;
        EpisodeEntity episodeEntity5;
        boolean z2;
        int size;
        int i3;
        Object obj;
        PlayInfo playInfo3;
        Object obj2;
        Integer multiBit;
        String str;
        Boolean boolValueOf;
        String str2;
        com.newleaf.app.android.victor.player.dialog.a aVar;
        tp4 r;
        String str3;
        EpisodeEntity episodeEntity6;
        boolean z3;
        com.newleaf.app.android.victor.player.dialog.a aVar2;
        com.newleaf.app.android.victor.player.dialog.a aVar3;
        int i4;
        String str4;
        boolean z4;
        boolean z5;
        long remaining_seconds;
        String str5;
        PlayletEntity playletEntity2;
        if (playerContainerView2.getMViewModel().w || episodeEntity == null) {
            return;
        }
        if (episodeEntity.getStatus() == 2) {
            rea.l(R.string.book_offline_tips);
            Observable<Object> observable = LiveEventBus.get("book_offline");
            PlayletEntity playletEntity3 = playerContainerView2.getMViewModel().E;
            observable.post(playletEntity3 != null ? playletEntity3.getBook_id() : null);
            playerContainerView2.getMViewModel().w = true;
            String str6 = ex0.a;
            long jZ = xxa.a.z();
            PlayletEntity playletEntity4 = playerContainerView2.getMViewModel().E;
            playletEntity4.getClass();
            ex0.c(str6 + "/" + jZ + "/" + playletEntity4.getBook_id() + ".text");
            Context context = playerContainerView2.getContext();
            context.getClass();
            ((AppCompatActivity) context).finish();
            return;
        }
        LotteryChapterProp lottery_prop = episodeEntity.getLottery_prop();
        Integer num4 = (lottery_prop != null && lottery_prop.getType() == 2 && lottery_prop.getConsume_quantity() == 1) ? 7 : (lottery_prop != null && lottery_prop.getType() == 1 && lottery_prop.getStatus() == 2) ? 8 : null;
        playerContainerView2.I0(episodeEntity.getBook_id());
        LotteryChapterProp lottery_prop2 = episodeEntity.getLottery_prop();
        if (lottery_prop2 == null) {
            j = 0;
        } else if (lottery_prop2.getType() != 1) {
            j = 0;
            if (lottery_prop2.getType() == 2 && lottery_prop2.getConsume_quantity() == 1) {
                Pair pair = new Pair(episodeEntity.getBook_id(), episodeEntity.getChapter_id());
                if (!playerContainerView2.e0.contains(pair)) {
                    playerContainerView2.d0.put(pair, new gw7(lottery_prop2.getScope(), lottery_prop2.getRemaining_quantity()));
                }
            }
            playerContainerView2.S0(episodeEntity);
        } else if (playerContainerView2.c0) {
            j = 0;
        } else {
            Context context2 = playerContainerView2.getContext();
            context2.getClass();
            AppCompatActivity appCompatActivityC = com.newleaf.app.android.victor.common.a.c(context2);
            if (appCompatActivityC == null) {
                j = 0;
            } else {
                w supportFragmentManager = appCompatActivityC.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (appCompatActivityC.isFinishing() || appCompatActivityC.isDestroyed() || supportFragmentManager.N() || supportFragmentManager.J) {
                    j = 0;
                } else {
                    boolean z6 = lottery_prop2.getScope() == 1;
                    j = 0;
                    oq7 oq7Var = playerContainerView2.getMViewModel().w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (!oq7Var.e(null)) {
                        w supportFragmentManager2 = appCompatActivityC.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        int i5 = z6 ? R.string.lottery_current_title_time_pass_used : R.string.lottery_all_titles_time_pass_used;
                        long remaining_seconds2 = lottery_prop2.getRemaining_seconds();
                        if (remaining_seconds2 < 0) {
                            remaining_seconds2 = 0;
                        }
                        String string = appCompatActivityC.getString(i5, String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(remaining_seconds2 / 3600), Long.valueOf((remaining_seconds2 % 3600) / 60), Long.valueOf(remaining_seconds2 % 60)}, 3)));
                        string.getClass();
                        mf9.t(supportFragmentManager2, string, z6 ? R.drawable.icon_catalog_time_pass : R.drawable.icon_catalog_all_time_pass, 120);
                    }
                    playerContainerView2.c0 = true;
                }
            }
        }
        if (episodeEntity.getIs_collect() == 1 && (playletEntity2 = playerContainerView2.getMViewModel().E) != null && playletEntity2.is_collect() == 0) {
            PlayletEntity playletEntity5 = playerContainerView2.getMViewModel().E;
            if (playletEntity5 != null) {
                playletEntity5.set_collect(episodeEntity.getIs_collect());
            }
            playerContainerView2.R.g();
        }
        int iN = playerContainerView2.getMViewModel().N(episodeEntity.getChapter_id());
        if (iN == -1) {
            iN = 0;
        }
        String str7 = "";
        if (num4 != null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String book_id = episodeEntity.getBook_id();
            String chapter_id = episodeEntity.getChapter_id();
            int serial_number = episodeEntity.getSerial_number();
            int cost_coins = episodeEntity.getCost_coins();
            int iIs_auto = episodeEntity.is_auto();
            int iIntValue = num4.intValue();
            PlayletEntity playletEntity6 = playerContainerView2.getMViewModel().E;
            com.newleaf.app.android.victor.report.kissreport.c.e1(cVar, book_id, chapter_id, serial_number, cost_coins, iIs_auto, iIntValue, playletEntity6 != null ? playletEntity6.getT_book_id() : null, 0, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 384);
            LotteryChapterProp lottery_prop3 = episodeEntity.getLottery_prop();
            if (lottery_prop3 == null) {
                iN = iN;
                num = 0;
                num2 = 1;
            } else {
                if (lottery_prop3.getType() == 2 && lottery_prop3.getScope() == 1) {
                    str4 = "current_title_unlock_pass";
                } else if (lottery_prop3.getType() == 2 && lottery_prop3.getScope() == 2) {
                    str4 = "all_title_unlock_pass";
                } else {
                    if (lottery_prop3.getType() == 1 && lottery_prop3.getScope() == 1) {
                        str4 = "current_book_watch_pass";
                    } else {
                        if (lottery_prop3.getType() == 1) {
                            i4 = 2;
                            if (lottery_prop3.getScope() == 2) {
                                str4 = "all_titles_watch_pass";
                            }
                        } else {
                            i4 = 2;
                        }
                        str4 = null;
                    }
                    if (str4 == null) {
                        iN = iN;
                        num = 0;
                        num2 = 1;
                    } else {
                        num = 0;
                        if (lottery_prop3.getType() == i4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        String book_id2 = episodeEntity.getBook_id();
                        z5 = z4;
                        String chapter_id2 = episodeEntity.getChapter_id();
                        int serial_number2 = episodeEntity.getSerial_number();
                        if (z5) {
                            remaining_seconds = lottery_prop3.getRemaining_quantity();
                        } else {
                            remaining_seconds = lottery_prop3.getRemaining_seconds();
                        }
                        if (z5) {
                            str5 = "unlock_exp";
                        } else {
                            str5 = "watch_episode_exp";
                        }
                        long j2 = remaining_seconds;
                        LinkedHashMap linkedHashMapP = dv9.p(book_id2, chapter_id2, "_scene_name", "chap_play_scene");
                        linkedHashMapP.put("_page_name", "player");
                        linkedHashMapP.put("_story_id", book_id2);
                        yz0.t(linkedHashMapP, "_chap_id", chapter_id2, serial_number2, "_chap_order_id");
                        linkedHashMapP.put("prop_name", str4);
                        num2 = 1;
                        linkedHashMapP.put("_change_amount", 1);
                        linkedHashMapP.put("_latter_amount", Long.valueOf(j2));
                        linkedHashMapP.put("_change_reason", str5);
                        cVar.I("m_prop_change", "", linkedHashMapP);
                    }
                }
                i4 = 2;
                if (str4 == null) {
                    iN = iN;
                    num = 0;
                    num2 = 1;
                } else {
                    num = 0;
                    if (lottery_prop3.getType() == i4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    String book_id3 = episodeEntity.getBook_id();
                    z5 = z4;
                    String chapter_id3 = episodeEntity.getChapter_id();
                    int serial_number3 = episodeEntity.getSerial_number();
                    if (z5) {
                        remaining_seconds = lottery_prop3.getRemaining_quantity();
                    } else {
                        remaining_seconds = lottery_prop3.getRemaining_seconds();
                    }
                    if (z5) {
                        str5 = "unlock_exp";
                    } else {
                        str5 = "watch_episode_exp";
                    }
                    long j3 = remaining_seconds;
                    LinkedHashMap linkedHashMapP2 = dv9.p(book_id3, chapter_id3, "_scene_name", "chap_play_scene");
                    linkedHashMapP2.put("_page_name", "player");
                    linkedHashMapP2.put("_story_id", book_id3);
                    yz0.t(linkedHashMapP2, "_chap_id", chapter_id3, serial_number3, "_chap_order_id");
                    linkedHashMapP2.put("prop_name", str4);
                    num2 = 1;
                    linkedHashMapP2.put("_change_amount", 1);
                    linkedHashMapP2.put("_latter_amount", Long.valueOf(j3));
                    linkedHashMapP2.put("_change_reason", str5);
                    cVar.I("m_prop_change", "", linkedHashMapP2);
                }
            }
        } else {
            iN = iN;
            num = 0;
            num2 = 1;
            if (episodeEntity.getCost_coins() > 0) {
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String book_id4 = episodeEntity.getBook_id();
                String chapter_id4 = episodeEntity.getChapter_id();
                Integer numValueOf = Integer.valueOf(episodeEntity.getSerial_number());
                Integer numValueOf2 = Integer.valueOf(episodeEntity.getCost_coins());
                Integer numValueOf3 = Integer.valueOf(episodeEntity.getBonus() + episodeEntity.getCoins());
                String str8 = Intrinsics.b(playerContainerView2.getMViewModel().H, episodeEntity.getChapter_id()) ? "manual_unlock_exp" : "auto_unlock_exp";
                PlayletEntity playletEntity7 = playerContainerView2.getMViewModel().E;
                cVar2.O("chap_play_scene", "player", book_id4, chapter_id4, numValueOf, "vc_01", numValueOf2, numValueOf3, str8, playletEntity7 != null ? playletEntity7.getT_book_id() : null, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : playerContainerView2.getMViewModel().R0, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : playerContainerView2.getMViewModel().x1);
                String book_id5 = episodeEntity.getBook_id();
                String chapter_id5 = episodeEntity.getChapter_id();
                int serial_number4 = episodeEntity.getSerial_number();
                int cost_coins2 = episodeEntity.getCost_coins();
                int i6 = !Intrinsics.b(playerContainerView2.getMViewModel().H, episodeEntity.getChapter_id()) ? 1 : 0;
                PlayletEntity playletEntity8 = playerContainerView2.getMViewModel().E;
                com.newleaf.app.android.victor.report.kissreport.c.e1(cVar2, book_id5, chapter_id5, serial_number4, cost_coins2, i6, 1, playletEntity8 != null ? playletEntity8.getT_book_id() : null, 0, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 384);
            } else if (episodeEntity.is_adv_unlock() == 1) {
                com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                String book_id6 = episodeEntity.getBook_id();
                String chapter_id6 = episodeEntity.getChapter_id();
                int serial_number5 = episodeEntity.getSerial_number();
                int cost_coins3 = episodeEntity.getCost_coins();
                PlayletEntity playletEntity9 = playerContainerView2.getMViewModel().E;
                String t_book_id = playletEntity9 != null ? playletEntity9.getT_book_id() : null;
                List<String> advUnlockChapters = episodeEntity.getAdvUnlockChapters();
                com.newleaf.app.android.victor.report.kissreport.c.e1(cVar3, book_id6, chapter_id6, serial_number5, cost_coins3, 0, 3, t_book_id, advUnlockChapters != null ? advUnlockChapters.size() : 1, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 256);
            } else if (episodeEntity.isVipFreeAdvUnlock() == 1) {
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String book_id7 = episodeEntity.getBook_id();
                String chapter_id7 = episodeEntity.getChapter_id();
                int serial_number6 = episodeEntity.getSerial_number();
                int cost_coins4 = episodeEntity.getCost_coins();
                int iIs_auto2 = episodeEntity.is_auto();
                PlayletEntity playletEntity10 = playerContainerView2.getMViewModel().E;
                com.newleaf.app.android.victor.report.kissreport.c.e1(cVar4, book_id7, chapter_id7, serial_number6, cost_coins4, iIs_auto2, 4, playletEntity10 != null ? playletEntity10.getT_book_id() : null, 0, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 384);
            } else if (episodeEntity.getAccount_bind_unlock() == 1) {
                com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                String book_id8 = episodeEntity.getBook_id();
                String chapter_id8 = episodeEntity.getChapter_id();
                int serial_number7 = episodeEntity.getSerial_number();
                int cost_coins5 = episodeEntity.getCost_coins();
                int iIs_auto3 = episodeEntity.is_auto();
                PlayletEntity playletEntity11 = playerContainerView2.getMViewModel().E;
                com.newleaf.app.android.victor.report.kissreport.c.e1(cVar5, book_id8, chapter_id8, serial_number7, cost_coins5, iIs_auto3, 5, playletEntity11 != null ? playletEntity11.getT_book_id() : null, 0, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 384);
            } else if (episodeEntity.getWatch_coupon_status() > 0) {
                com.newleaf.app.android.victor.report.kissreport.c cVar6 = lt8.a;
                com.newleaf.app.android.victor.report.kissreport.c.W(cVar6, "chap_play_scene", "player", episodeEntity.getBook_id(), episodeEntity.getChapter_id(), Integer.valueOf(episodeEntity.getSerial_number()), "movie_ticket", 0, 1, "unlock_exp", null, null, null, 0, null, 0, 32256);
                String book_id9 = episodeEntity.getBook_id();
                String chapter_id9 = episodeEntity.getChapter_id();
                int serial_number8 = episodeEntity.getSerial_number();
                int cost_coins6 = episodeEntity.getCost_coins();
                int iIs_auto4 = episodeEntity.is_auto();
                PlayletEntity playletEntity12 = playerContainerView2.getMViewModel().E;
                com.newleaf.app.android.victor.report.kissreport.c.e1(cVar6, book_id9, chapter_id9, serial_number8, cost_coins6, iIs_auto4, 6, playletEntity12 != null ? playletEntity12.getT_book_id() : null, 0, playerContainerView2.getMViewModel().R0, playerContainerView2.getMViewModel().x1, 384);
            }
        }
        if (playerContainerView2.getMViewModel().a1.isEmpty()) {
            playerContainerView2.getMViewModel().z0(episodeEntity, "getChapterContent");
        }
        episodeEntity.setSubtitleLanguage(playerContainerView2.getMViewModel().Z0);
        int i7 = iN;
        playerContainerView2.J(episodeEntity, i7, 1);
        playerContainerView2.z0(episodeEntity.getPreLoad());
        MapleAdInfo advert = episodeEntity.getAdvert();
        if (advert != null) {
            CatalogBean catalogBean = (CatalogBean) gf8.z(i7 + 1, playerContainerView2.getMViewModel().t);
            if (catalogBean != null && catalogBean.is_lock() == 1 && advert.getPlay_url() != null) {
                com.newleaf.app.android.victor.ad.mapleAd.a aVar4 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                Context context3 = playerContainerView2.getContext();
                context3.getClass();
                com.newleaf.app.android.victor.ad.mapleAd.a.g(context3, MapleAdInfo.copy$default(advert, null, null, null, null, 0, null, null, 0, 0L, 0, 2, null, 3071, null));
            }
        }
        if (episodeEntity.getAccount_bind_unlock() == 1) {
            num3 = num;
            playerContainerView2.getMViewModel().b.setValue(num3);
        } else {
            num3 = num;
        }
        if (episodeEntity.isFirstLoad()) {
            LandingPageRecBook landingPageRecBook = playerContainerView2.getMViewModel().S1;
            if (!TextUtils.isEmpty(landingPageRecBook != null ? landingPageRecBook.getTitle() : null)) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(playerContainerView2.getContext(), R.anim.landing_toast_enter);
                playerContainerView2.getMBinding().y.setVisibility(0);
                AppCompatTextView appCompatTextView = playerContainerView2.getMBinding().y;
                LandingPageRecBook landingPageRecBook2 = playerContainerView2.getMViewModel().S1;
                appCompatTextView.setText(landingPageRecBook2 != null ? landingPageRecBook2.getTitle() : null);
                playerContainerView2.getMBinding().y.startAnimation(animationLoadAnimation);
                com.newleaf.app.android.victor.report.kissreport.c cVar7 = lt8.a;
                EpisodeEntity episodeEntity7 = playerContainerView2.getMViewModel().F;
                String book_id10 = episodeEntity7 != null ? episodeEntity7.getBook_id() : null;
                EpisodeEntity episodeEntity8 = playerContainerView2.getMViewModel().F;
                String chapter_id10 = episodeEntity8 != null ? episodeEntity8.getChapter_id() : null;
                EpisodeEntity episodeEntity9 = playerContainerView2.getMViewModel().F;
                Integer numValueOf4 = episodeEntity9 != null ? Integer.valueOf(episodeEntity9.getSerial_number()) : null;
                cVar7.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_action", "show");
                linkedHashMap.put("_scene_name", "chap_play_scene");
                linkedHashMap.put("_page_name", "player");
                linkedHashMap.put("_story_id", book_id10);
                linkedHashMap.put("_chap_id", chapter_id10);
                linkedHashMap.put("_chap_order_id", numValueOf4);
                cVar7.I("m_custom_event", "story_rec_guide_click", linkedHashMap);
                fw7 fw7Var = playerContainerView2.actionHandler;
                LandingPageRecBook landingPageRecBook3 = playerContainerView2.getMViewModel().S1;
                fw7Var.sendEmptyMessageDelayed(1026, landingPageRecBook3 != null ? ((long) landingPageRecBook3.getPopupDisplayDuration()) * 1000 : j);
            }
            com.newleaf.app.android.victor.player.dialog.a aVar5 = playerContainerView2.f2248i;
            if (aVar5 != null) {
                z3 = true;
                aVar5.n(true);
            } else {
                z3 = true;
            }
            if (playerContainerView2.getMBinding().r.q.getVisibility() == 8 && (aVar3 = playerContainerView2.f2248i) != null) {
                aVar3.m(z3);
            }
            if (playerContainerView2.getMBinding().r.q.getVisibility() == 8) {
                KoLevelTagView koLevelTagView = playerContainerView2.getMBinding().C;
                koLevelTagView.getClass();
                if (koLevelTagView.getVisibility() != 0 && (aVar2 = playerContainerView2.f2248i) != null) {
                    aVar2.j(true, false);
                }
            }
        } else {
            num2 = num2;
            num3 = num3;
            str7 = "";
        }
        EpisodeEntity episodeEntity10 = playerContainerView2.getMViewModel().F;
        playerContainerView2.getMViewModel().y0((EpisodeEntity) playerContainerView2.getMViewModel().P().get(playerContainerView2.mCurrentPosition));
        if (playerContainerView2.mCurrentPosition == i7) {
            EpisodeEntity episodeEntity11 = playerContainerView2.getMViewModel().F;
            rv.S("PlayCommon", "LOAD_NEXT_EPISODE_SUCCESS screen_mode = " + (episodeEntity11 != null ? Integer.valueOf(episodeEntity11.getScreen_mode()) : null) + " chapterId= " + episodeEntity.getChapter_id() + ", lock_state =" + episodeEntity.getIs_lock());
            if (playerContainerView2.getMViewModel().k0()) {
                rv.S("PlayCommon", "resetPlayletEntity form LOAD_NEXT_EPISODE_SUCCESS");
                playerContainerView2.J0(null);
                return;
            }
            playerContainerView2.D0();
            EpisodeEntity episodeEntity12 = playerContainerView2.getMViewModel().F;
            int iX = episodeEntity12 != null ? playerContainerView2.R.x(episodeEntity12, false) : -1;
            if (iX == 5) {
                playerContainerView2.getMViewModel().W().n(new tv7(playerContainerView2, 13));
            }
            h mViewModel = playerContainerView2.getMViewModel();
            Context context4 = playerContainerView2.getContext();
            context4.getClass();
            mViewModel.A(context4);
            if (episodeEntity.getWatch_coupon_status() <= 0 || (episodeEntity6 = playerContainerView2.getMViewModel().F) == null) {
                i2 = 1;
            } else {
                i2 = 1;
                episodeEntity6.setWatch_coupon_hasShowed(true);
            }
            int watch_coupon_status = episodeEntity.getWatch_coupon_status();
            if (watch_coupon_status == i2) {
                rea.g(R.string.gift_coupons_used);
            } else if (watch_coupon_status == 2) {
                rea.g(R.string.coupons_over_with_coins);
            }
            RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
            recyclerViewAtPlayer.getClass();
            k5b k5bVarM = tv.m(recyclerViewAtPlayer, i7);
            if (k5bVarM != null) {
                k5bVarM.l.C.f();
            }
            if (playerContainerView2.R.n()) {
                String chapter_id11 = episodeEntity10 != null ? episodeEntity10.getChapter_id() : null;
                EpisodeEntity episodeEntity13 = playerContainerView2.getMViewModel().F;
                if (!Intrinsics.b(chapter_id11, episodeEntity13 != null ? episodeEntity13.getChapter_id() : null)) {
                    if (!playerContainerView2.isUserPause) {
                        episodeEntity2 = episodeEntity;
                        episodeEntity3 = playerContainerView2.getMViewModel().F;
                        if (episodeEntity3 == null) {
                            if (playerContainerView2.getMViewModel().Y()) {
                                ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new PlayerContainerView2$playByAdjudge$1(playerContainerView2, playerContainerView2.mCurrentPosition, episodeEntity2.isFirstLoad(), null), 3);
                                z = false;
                                playerContainerView2.M(false);
                            } else {
                                z = false;
                            }
                            playerContainerView2.getMViewModel().p1 = z;
                            playerContainerView2.getMBinding().K.a();
                            if (playerContainerView2.getMViewModel().m0()) {
                                rea.g(R.string.free_start);
                                playerContainerView2.getMViewModel().Q0 = true;
                                playletEntity = playerContainerView2.getMViewModel().E;
                                if (playletEntity != null) {
                                    playletEntity.setHasShowFreeToast(true);
                                }
                            }
                            playerContainerView2.c1(playerContainerView2.getMViewModel().F);
                            if (playerContainerView2.q0()) {
                                playerContainerView2.getMBinding().A.n();
                            }
                            playerContainerView2.r0();
                        } else {
                            if (playerContainerView2.getMViewModel().Y()) {
                                ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new PlayerContainerView2$playByAdjudge$1(playerContainerView2, playerContainerView2.mCurrentPosition, episodeEntity2.isFirstLoad(), null), 3);
                                z = false;
                                playerContainerView2.M(false);
                            } else {
                                z = false;
                            }
                            playerContainerView2.getMViewModel().p1 = z;
                            playerContainerView2.getMBinding().K.a();
                            if (playerContainerView2.getMViewModel().m0()) {
                                rea.g(R.string.free_start);
                                playerContainerView2.getMViewModel().Q0 = true;
                                playletEntity = playerContainerView2.getMViewModel().E;
                                if (playletEntity != null) {
                                    playletEntity.setHasShowFreeToast(true);
                                }
                            }
                            playerContainerView2.c1(playerContainerView2.getMViewModel().F);
                            if (playerContainerView2.q0()) {
                                playerContainerView2.getMBinding().A.n();
                            }
                            playerContainerView2.r0();
                        }
                        playerContainerView2.getMViewModel().Q();
                    }
                }
            } else if (!playerContainerView2.isUserPause) {
                episodeEntity2 = episodeEntity;
                episodeEntity3 = playerContainerView2.getMViewModel().F;
                if (!(episodeEntity3 == null && episodeEntity3.getIs_lock() == 1) && Intrinsics.b(playerContainerView2.getMViewModel().b0.getValue(), Boolean.TRUE)) {
                    if (playerContainerView2.getMViewModel().Y()) {
                        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new PlayerContainerView2$playByAdjudge$1(playerContainerView2, playerContainerView2.mCurrentPosition, episodeEntity2.isFirstLoad(), null), 3);
                        z = false;
                        playerContainerView2.M(false);
                    } else {
                        z = false;
                    }
                    playerContainerView2.getMViewModel().p1 = z;
                    playerContainerView2.getMBinding().K.a();
                    if (playerContainerView2.getMViewModel().m0()) {
                        rea.g(R.string.free_start);
                        playerContainerView2.getMViewModel().Q0 = true;
                        playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null) {
                            playletEntity.setHasShowFreeToast(true);
                        }
                    }
                    playerContainerView2.c1(playerContainerView2.getMViewModel().F);
                    if (playerContainerView2.q0()) {
                        playerContainerView2.getMBinding().A.n();
                    }
                    playerContainerView2.r0();
                } else {
                    playerContainerView2.actionHandler.removeMessages(1021);
                    if (playerContainerView2.getMViewModel().w(null)) {
                        playerContainerView2.A0();
                        if (playerContainerView2.getMViewModel().Y()) {
                            playerContainerView2.getMViewModel().p1 = true;
                            playerContainerView2.P = false;
                            playerContainerView2.d1(episodeEntity2.isFirstLoad());
                            return;
                        }
                        return;
                    }
                    playerContainerView2.actionHandler.removeMessages(1020);
                    playerContainerView2.getMViewModel().W().a();
                    playerContainerView2.b1(false);
                    playerContainerView2.f1(false, true);
                    playerContainerView2.R.s("PlayerContainerView2.unlockPanelObserver");
                    if (playerContainerView2.getMViewModel().l1.getUnlock_flow() != 3 || playerContainerView2.getMViewModel().l1.getPay_mode() == 4 || playerContainerView2.getMViewModel().l1.getPay_mode() == 5) {
                        playerContainerView2.R.show();
                    } else {
                        playerContainerView2.R.hide();
                    }
                    if (playerContainerView2.getMViewModel().Y()) {
                        v layoutManager = playerContainerView2.getMBinding().w.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager != null ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() : -1;
                        if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindFirstCompletelyVisibleItemPosition == i7) {
                            playerContainerView2.a1();
                        }
                    }
                }
                playerContainerView2.getMViewModel().Q();
            }
            EpisodeEntity episodeEntity14 = playerContainerView2.getMViewModel().F;
            rv.S("PlayCommon", "load episode success but is playing now=" + (episodeEntity14 != null ? episodeEntity14.getChapter_id() : null));
            if (episodeEntity.getIs_lock() != 1) {
                playerContainerView2.r0();
                playerContainerView2.getMViewModel().p1 = false;
                playerContainerView2.getMBinding().K.a();
                if (playerContainerView2.q0()) {
                    playerContainerView2.getMBinding().A.n();
                }
                playerContainerView2.k0(false);
            } else if (!playerContainerView2.getMViewModel().w(null)) {
                playerContainerView2.C0(0);
                return;
            } else {
                playerContainerView2.P = false;
                if (iX == 5) {
                    playerContainerView2.getMViewModel().p1 = true;
                }
            }
            EpisodeEntity episodeEntity15 = playerContainerView2.getMViewModel().F;
            List<String> vtt_lang2 = episodeEntity10 != null ? episodeEntity10.getVtt_lang() : null;
            List<String> vtt_lang3 = episodeEntity15 != null ? episodeEntity15.getVtt_lang() : null;
            rv.S("PlayCommon", "oldVttLang=" + vtt_lang2 + ",nowVttLang=" + vtt_lang3);
            if (vtt_lang3 != null) {
                List<String> list = vtt_lang3;
                if (!list.isEmpty()) {
                    playerContainerView2.getMViewModel().a1.clear();
                    playerContainerView2.getMViewModel().a1.addAll(list);
                    RecyclerViewAtPlayer recyclerViewAtPlayer2 = playerContainerView2.getMBinding().w;
                    recyclerViewAtPlayer2.getClass();
                    k5b k5bVarM2 = tv.m(recyclerViewAtPlayer2, playerContainerView2.mCurrentPosition);
                    if (k5bVarM2 == null) {
                        str = str7;
                    } else {
                        wi wiVar = k5bVarM2.c;
                        if (wiVar != null) {
                            boolean z7 = wiVar.D;
                            oq8 oq8Var = wiVar.m;
                            str3 = z7 ? oq8Var.q : oq8Var.f3833h;
                        } else {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str = str7;
                        } else {
                            str = str3;
                        }
                    }
                    if (str.equals("off") || playerContainerView2.getMViewModel().a1.contains(str)) {
                        rv.S("PlayCommon", "updatePlayVttLang sample ".concat(str));
                    } else {
                        if (k5bVarM2 != null) {
                            wi wiVar2 = k5bVarM2.c;
                            boolValueOf = Boolean.valueOf(wiVar2 != null ? wiVar2.D : false);
                        } else {
                            boolValueOf = null;
                        }
                        playerContainerView2.getMViewModel().Z0 = (String) CollectionsKt.R(0, playerContainerView2.getMViewModel().a1);
                        StringBuilder sbO = dv9.o("updatePlayVttLang different playerSubtitle=", str, ",expect=", playerContainerView2.getMViewModel().Z0, ",");
                        sbO.append(boolValueOf);
                        rv.S("PlayCommon", sbO.toString());
                        if (Intrinsics.b(boolValueOf, Boolean.TRUE) && (str2 = playerContainerView2.getMViewModel().Z0) != null && (aVar = playerContainerView2.f2248i) != null && (r = aVar.d.getR()) != null) {
                            r.setExtSubtitleUrl(str2);
                        }
                    }
                }
            }
            if (!playerContainerView2.p0(playerContainerView2.getMViewModel().F)) {
                rv.C("PlayCommon", "load episode success, need update url");
                playerContainerView2.f1(false, true);
                Map map = rq8.a;
                List listA = rq8.a(episodeEntity.getPlay_info());
                if (listA != null) {
                    arrayList = new ArrayList();
                    for (Object obj3 : listA) {
                        String playURL = ((PlayInfo) obj3).getPlayURL();
                        if (playURL != null && !StringsKt.V(playURL)) {
                            arrayList.add(obj3);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    int i8 = 0;
                    do {
                        if (i8 >= size2) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = arrayList.get(i8);
                            i8++;
                            multiBit = ((PlayInfo) obj2).getMultiBit();
                        }
                    } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
                    playInfo2 = (PlayInfo) obj2;
                    if (playInfo2 == null) {
                        if (arrayList != null) {
                            playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                        } else {
                            playInfo = null;
                        }
                        if (playInfo == null) {
                            episodeEntity4 = episodeEntity;
                            r7 = 0;
                        } else {
                            playInfo2 = playInfo;
                            if (arrayList != null) {
                                size = arrayList.size();
                                i3 = 0;
                                do {
                                    if (i3 >= size) {
                                        obj = null;
                                        break;
                                    } else {
                                        obj = arrayList.get(i3);
                                        i3++;
                                    }
                                } while (!Intrinsics.b(((PlayInfo) obj).getEncode(), "H264"));
                                playInfo3 = (PlayInfo) obj;
                                if (playInfo3 != null) {
                                    playInfo2.setBackupInfo(new BackupInfo(playInfo3.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo2), f6c.w(playInfo3)}));
                                }
                            }
                            f6c.P(playInfo2, playerContainerView2.getMViewModel().U());
                            playerContainerView2.getMViewModel().H1.b(episodeEntity.getChapter_id(), playInfo2);
                            playerContainerView2.getMViewModel().C();
                            if (playerContainerView2.getMViewModel().V0.isEmpty() && !playerContainerView2.getMViewModel().j1) {
                                playerContainerView2.getMViewModel().v(playInfo2);
                                if (!playerContainerView2.getMViewModel().V0.isEmpty()) {
                                    tp4.b(playerContainerView2.R, null, num3, 1);
                                }
                            }
                            vtt_lang = episodeEntity.getVtt_lang();
                            if (vtt_lang != null || vtt_lang.isEmpty()) {
                                playerContainerView2.getMViewModel().a1.clear();
                                episodeEntity5 = null;
                                playerContainerView2.getMViewModel().Z0 = null;
                            } else {
                                playerContainerView2.getMViewModel().a1.clear();
                                List<String> vtt_lang4 = episodeEntity.getVtt_lang();
                                if (vtt_lang4 != null) {
                                    playerContainerView2.getMViewModel().a1.addAll(vtt_lang4);
                                }
                                playerContainerView2.getMViewModel().Z0 = (String) CollectionsKt.firstOrNull(playerContainerView2.getMViewModel().a1);
                                episodeEntity5 = null;
                            }
                            if (playerContainerView2.getMViewModel().w(episodeEntity5)) {
                                playerContainerView2.A0();
                                playerContainerView2.getMViewModel().p1 = true;
                                z2 = false;
                                playerContainerView2.P = false;
                            } else {
                                z2 = false;
                            }
                            rv.C("PlayCommon", "updateContent do play");
                            episodeEntity4 = episodeEntity;
                            playerContainerView2.R.w(episodeEntity4);
                            playerContainerView2.getMViewModel().v1.l();
                            playerContainerView2.d1(z2);
                            playerContainerView2.z0(episodeEntity4.getPreLoad());
                            r7 = z2;
                        }
                    } else {
                        if (arrayList != null) {
                            size = arrayList.size();
                            i3 = 0;
                            do {
                                if (i3 >= size) {
                                    obj = null;
                                    break;
                                } else {
                                    obj = arrayList.get(i3);
                                    i3++;
                                }
                            } while (!Intrinsics.b(((PlayInfo) obj).getEncode(), "H264"));
                            playInfo3 = (PlayInfo) obj;
                            if (playInfo3 != null) {
                                playInfo2.setBackupInfo(new BackupInfo(playInfo3.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo2), f6c.w(playInfo3)}));
                            }
                        }
                        f6c.P(playInfo2, playerContainerView2.getMViewModel().U());
                        playerContainerView2.getMViewModel().H1.b(episodeEntity.getChapter_id(), playInfo2);
                        playerContainerView2.getMViewModel().C();
                        if (playerContainerView2.getMViewModel().V0.isEmpty()) {
                            playerContainerView2.getMViewModel().v(playInfo2);
                            if (!playerContainerView2.getMViewModel().V0.isEmpty()) {
                                tp4.b(playerContainerView2.R, null, num3, 1);
                            }
                        }
                        vtt_lang = episodeEntity.getVtt_lang();
                        if (vtt_lang != null) {
                            playerContainerView2.getMViewModel().a1.clear();
                            episodeEntity5 = null;
                            playerContainerView2.getMViewModel().Z0 = null;
                        } else {
                            playerContainerView2.getMViewModel().a1.clear();
                            episodeEntity5 = null;
                            playerContainerView2.getMViewModel().Z0 = null;
                        }
                        if (playerContainerView2.getMViewModel().w(episodeEntity5)) {
                            playerContainerView2.A0();
                            playerContainerView2.getMViewModel().p1 = true;
                            z2 = false;
                            playerContainerView2.P = false;
                        } else {
                            z2 = false;
                        }
                        rv.C("PlayCommon", "updateContent do play");
                        episodeEntity4 = episodeEntity;
                        playerContainerView2.R.w(episodeEntity4);
                        playerContainerView2.getMViewModel().v1.l();
                        playerContainerView2.d1(z2);
                        playerContainerView2.z0(episodeEntity4.getPreLoad());
                        r7 = z2;
                    }
                } else {
                    if (arrayList != null) {
                        playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                    } else {
                        playInfo = null;
                    }
                    if (playInfo == null) {
                        episodeEntity4 = episodeEntity;
                        r7 = 0;
                    } else {
                        playInfo2 = playInfo;
                        if (arrayList != null) {
                            size = arrayList.size();
                            i3 = 0;
                            do {
                                if (i3 >= size) {
                                    obj = null;
                                    break;
                                } else {
                                    obj = arrayList.get(i3);
                                    i3++;
                                }
                            } while (!Intrinsics.b(((PlayInfo) obj).getEncode(), "H264"));
                            playInfo3 = (PlayInfo) obj;
                            if (playInfo3 != null) {
                                playInfo2.setBackupInfo(new BackupInfo(playInfo3.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo2), f6c.w(playInfo3)}));
                            }
                        }
                        f6c.P(playInfo2, playerContainerView2.getMViewModel().U());
                        playerContainerView2.getMViewModel().H1.b(episodeEntity.getChapter_id(), playInfo2);
                        playerContainerView2.getMViewModel().C();
                        if (playerContainerView2.getMViewModel().V0.isEmpty()) {
                            playerContainerView2.getMViewModel().v(playInfo2);
                            if (!playerContainerView2.getMViewModel().V0.isEmpty()) {
                                tp4.b(playerContainerView2.R, null, num3, 1);
                            }
                        }
                        vtt_lang = episodeEntity.getVtt_lang();
                        if (vtt_lang != null) {
                            playerContainerView2.getMViewModel().a1.clear();
                            episodeEntity5 = null;
                            playerContainerView2.getMViewModel().Z0 = null;
                        } else {
                            playerContainerView2.getMViewModel().a1.clear();
                            episodeEntity5 = null;
                            playerContainerView2.getMViewModel().Z0 = null;
                        }
                        if (playerContainerView2.getMViewModel().w(episodeEntity5)) {
                            playerContainerView2.A0();
                            playerContainerView2.getMViewModel().p1 = true;
                            z2 = false;
                            playerContainerView2.P = false;
                        } else {
                            z2 = false;
                        }
                        rv.C("PlayCommon", "updateContent do play");
                        episodeEntity4 = episodeEntity;
                        playerContainerView2.R.w(episodeEntity4);
                        playerContainerView2.getMViewModel().v1.l();
                        playerContainerView2.d1(z2);
                        playerContainerView2.z0(episodeEntity4.getPreLoad());
                        r7 = z2;
                    }
                }
                if (k5bVarM != null) {
                    episodeEntity4.getVideo_pic().getClass();
                    k5bVarM.l.w.setVisibility(r7);
                    playerContainerView2.actionHandler.sendEmptyMessageDelayed(1020, playerContainerView2.D);
                }
            }
            playerContainerView2.S(playerContainerView2.getMViewModel().F);
            playerContainerView2.T();
            return;
        }
        episodeEntity2 = episodeEntity;
        if (playerContainerView2.getMViewModel().I1.get(episodeEntity2.getChapter_id()) == null) {
            if (episodeEntity2.getCost_coins() > 0) {
                playerContainerView2.getMViewModel().I1.put(episodeEntity2.getChapter_id(), num2);
            }
            if (episodeEntity2.getVip_status() == 1) {
                playerContainerView2.getMViewModel().I1.put(episodeEntity2.getChapter_id(), 2);
            }
        }
    }

    public static void e(PlayerContainerView2 playerContainerView2, Object obj) {
        String chapter_id;
        CoinsExperience coins;
        com.newleaf.app.android.victor.player.dialog.a aVar;
        playerContainerView2.getMViewModel().J1 = 0L;
        playerContainerView2.removeCallbacks(playerContainerView2.l0);
        rv.S("PlayCommon", "CATALOGUE_DATA_UPDATE " + obj);
        if (Intrinsics.b(obj, 1)) {
            playerContainerView2.f1(false, true);
            playerContainerView2.mCurrentPosition = 0;
            playerContainerView2.getMViewModel().H1.f();
            l lVar = playerContainerView2.d;
            if (lVar != null) {
                lVar.notifyDataSetChanged();
            }
            playerContainerView2.C0(playerContainerView2.mCurrentPosition);
        } else if (Intrinsics.b(obj, 0)) {
            playerContainerView2.R.F();
            h mViewModel = playerContainerView2.getMViewModel();
            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
            if (episodeEntityL == null || (chapter_id = episodeEntityL.getChapter_id()) == null) {
                chapter_id = "";
            }
            int iN = mViewModel.N(chapter_id);
            playerContainerView2.mCurrentPosition = iN;
            js1.q(iN, "CATALOGUE_DATA_UPDATE 0, update position ", "PlayCommon");
            if (playerContainerView2.mCurrentPosition == -1) {
                playerContainerView2.f1(false, true);
                playerContainerView2.getMViewModel().H1.f();
                l lVar2 = playerContainerView2.d;
                if (lVar2 != null) {
                    lVar2.notifyDataSetChanged();
                }
                playerContainerView2.mCurrentPosition = 0;
                playerContainerView2.C0(0);
            } else {
                playerContainerView2.getMBinding().w.scrollToPosition(playerContainerView2.mCurrentPosition);
            }
        }
        CatalogDialog2 catalogDialog2 = playerContainerView2.C;
        if (catalogDialog2 != null && catalogDialog2.d) {
            EpisodeEntity episodeEntityL2 = playerContainerView2.getMViewModel().L();
            catalogDialog2.B(episodeEntityL2 != null ? episodeEntityL2.getChapter_id() : null, playerContainerView2.getMViewModel().t);
        }
        if (playerContainerView2.mCurrentPosition > playerContainerView2.getMViewModel().P().size()) {
            l lVar3 = playerContainerView2.d;
            if (lVar3 != null) {
                lVar3.notifyDataSetChanged();
            }
            playerContainerView2.C0(0);
        } else {
            EpisodeEntity episodeEntity = (EpisodeEntity) gf8.z(playerContainerView2.mCurrentPosition, playerContainerView2.getMViewModel().P());
            if (episodeEntity != null && episodeEntity.getIs_lock() == 1 && playerContainerView2.R.isPlaying() && !playerContainerView2.getMViewModel().w(null)) {
                l lVar4 = playerContainerView2.d;
                if (lVar4 != null) {
                    lVar4.notifyDataSetChanged();
                }
                playerContainerView2.C0(0);
            }
        }
        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
        if (playletEntity == null || (coins = playletEntity.getCoins()) == null) {
            return;
        }
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        if ((episodeEntity2 != null ? episodeEntity2.getLottery_prop() : null) == null) {
            Integer index = coins.getIndex();
            EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
            int serial_number = (episodeEntity3 != null ? episodeEntity3.getSerial_number() : Integer.MIN_VALUE) + 1;
            if (index != null && index.intValue() == serial_number && playerContainerView2.R.getAlreadyBusinessCallBack() && (aVar = playerContainerView2.f2248i) != null) {
                aVar.k(coins);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0347  */
    public static void e1(PlayerContainerView2 playerContainerView2, long j, int i2) {
        Integer numValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        EpisodeVoteDialog u;
        long j2 = (i2 & 1) != 0 ? 0L : j;
        boolean z4 = (i2 & 2) == 0;
        if (playerContainerView2.r) {
            return;
        }
        Context context = playerContainerView2.getContext();
        context.getClass();
        if (!((CommonActivity) context).x || (((u = playerContainerView2.getU()) != null && u.c) || playerContainerView2.B)) {
            oq7 oq7Var = playerContainerView2.getMViewModel().w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (!oq7Var.e(null)) {
                rv.C("PlayCommon", "startPlay: no resume returned");
                return;
            }
        }
        if (playerContainerView2.V()) {
            return;
        }
        playerContainerView2.isUserAlreadyExecutorStart = true;
        if (playerContainerView2.R.n()) {
            int playState = playerContainerView2.R.getPlayState();
            if (playState >= 2) {
                playerContainerView2.actionHandler.removeMessages(1021);
                playerContainerView2.g0();
                rv.S("PlayCommon", "remove and hide itemLoading " + playState);
            }
            rv.S("PlayCommon", "startPlay b prepared sessionId=" + playerContainerView2.getMViewModel().u1 + " " + playState);
            if (playState != 6 && playState != 7 && playState != 8) {
                playerContainerView2.R.f(playerContainerView2.mCurrentPosition, j2, false);
                playerContainerView2.R.L();
                playerContainerView2.R.hide();
                rv.S("PlayCommon", "startPlay end ");
                return;
            }
            Context context2 = playerContainerView2.getContext();
            context2.getClass();
            if (!((CommonActivity) context2).x || z4) {
                return;
            }
            rv.S("PlayCommon", "startPlay  trigger resumePlay");
            rp4.c(playerContainerView2, playState == 8, "play_start", false, 4);
            return;
        }
        playerContainerView2.isCompletionState = false;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (episodeEntity != null) {
            episodeEntity.setComplete(false);
        }
        playerContainerView2.getMViewModel().o.setValue(Long.valueOf(j2));
        if (playerContainerView2.getMViewModel().X != playerContainerView2.mCurrentPosition || playerContainerView2.getMViewModel().O || playerContainerView2.O) {
            playerContainerView2.actionHandler.removeMessages(1021);
            playerContainerView2.g0();
            playerContainerView2.actionHandler.sendEmptyMessageDelayed(1020, playerContainerView2.D);
        }
        playerContainerView2.R.L();
        playerContainerView2.R.hide();
        playerContainerView2.getMViewModel().v1.d("");
        playerContainerView2.getMViewModel().v1.v = Intrinsics.b(playerContainerView2.R.getPrepareState(), Boolean.TRUE) ? 3 : -1;
        int i3 = playerContainerView2.getMViewModel().X;
        int i4 = playerContainerView2.mCurrentPosition;
        boolean z5 = playerContainerView2.getMViewModel().O;
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
        EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
        Integer numValueOf2 = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
        String t_book_id = playletEntity != null ? playletEntity.getT_book_id() : null;
        EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
        Integer numValueOf3 = episodeEntity4 != null ? Integer.valueOf(episodeEntity4.getIs_lock()) : null;
        int i5 = playerContainerView2.getMViewModel().v1.v;
        EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
        String subtitleLanguage = episodeEntity5 != null ? episodeEntity5.getSubtitleLanguage() : null;
        StringBuilder sbM = jl5.m(i3, i4, "startPlay b lastPos=", ",curPos=", ",cache=");
        sbM.append(z5);
        sbM.append(",chapterId=");
        sbM.append(chapter_id);
        sbM.append(",orderId=");
        sbM.append(numValueOf2);
        sbM.append(",tbId=");
        sbM.append(t_book_id);
        sbM.append(",isLock=");
        sbM.append(numValueOf3);
        sbM.append(",state=");
        sbM.append(i5);
        sbM.append(",subLang= ");
        sbM.append(subtitleLanguage);
        rv.S("PlayCommon", sbM.toString());
        playerContainerView2.T = playerContainerView2.R.f(playerContainerView2.mCurrentPosition, j2, true);
        playerContainerView2.getMViewModel().v1.o = j2;
        playerContainerView2.getMViewModel().v1.j();
        playerContainerView2.getMViewModel().v1.o(playerContainerView2.getMViewModel().X, playerContainerView2.mCurrentPosition);
        if (!playerContainerView2.getMViewModel().p1) {
            playerContainerView2.getMViewModel().X = playerContainerView2.mCurrentPosition;
        }
        h mViewModel = playerContainerView2.getMViewModel();
        oq8 oq8Var = playerContainerView2.T;
        mViewModel.u1 = oq8Var != null ? oq8Var.a : 1000000002L;
        if (playerContainerView2.getMViewModel().u1 < 0) {
            rv.C("PlayCommon", "startPlayer getChapSessionId() returned invalid value " + playerContainerView2.mCurrentPosition + " " + playerContainerView2.getMViewModel().u1);
            return;
        }
        playerContainerView2.F0("begin", false);
        EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
        if (episodeEntity6 != null) {
            oq8 oq8Var2 = playerContainerView2.T;
            rv.S("PlayCommon", "startPlay end " + (oq8Var2 != null ? Long.valueOf(oq8Var2.a) : null));
            if (playerContainerView2.getMViewModel().v1.x) {
                return;
            }
            String t_book_id2 = episodeEntity6.getT_book_id();
            if (t_book_id2.length() == 0) {
                PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                t_book_id2 = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
            }
            String str2 = t_book_id2;
            String chapter_id2 = episodeEntity6.getChapter_id();
            int serial_number = episodeEntity6.getSerial_number();
            long j3 = playerContainerView2.getMViewModel().u1;
            ps7 ps7Var = playerContainerView2.getMViewModel().v1;
            oq8 oq8Var3 = playerContainerView2.T;
            if (oq8Var3 != null) {
                int i6 = oq8Var3.k;
                Integer numValueOf4 = Integer.valueOf(i6);
                if (i6 == 0) {
                    numValueOf4 = null;
                }
                numValueOf = Integer.valueOf(numValueOf4 != null ? numValueOf4.intValue() : oq8Var3.l);
            } else {
                numValueOf = null;
            }
            int screen_mode = episodeEntity6.getScreen_mode();
            oq8 oq8Var4 = playerContainerView2.T;
            Integer numValueOf5 = oq8Var4 != null ? Integer.valueOf(oq8Var4.f3834i) : null;
            oq8 oq8Var5 = playerContainerView2.T;
            String str3 = (oq8Var5 == null || (str = oq8Var5.f3833h) == null) ? "" : str;
            Boolean boolValueOf = oq8Var5 != null ? Boolean.valueOf(oq8Var5.j) : null;
            oq8 oq8Var6 = playerContainerView2.T;
            if (oq8Var6 != null) {
                z = true;
                if (oq8Var6.y) {
                    z2 = true;
                }
                if (oq8Var6 == null && oq8Var6.z == z) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                p57.s(str2, chapter_id2, serial_number, j3, 3, numValueOf, screen_mode, ps7Var, numValueOf5, str3, boolValueOf, z2, z3, null, null, 24576);
                playerContainerView2.getMViewModel().v1.x = z;
            }
            z = true;
            z2 = false;
            if (oq8Var6 == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            p57.s(str2, chapter_id2, serial_number, j3, 3, numValueOf, screen_mode, ps7Var, numValueOf5, str3, boolValueOf, z2, z3, null, null, 24576);
            playerContainerView2.getMViewModel().v1.x = z;
        }
    }

    public static Unit f(PlayerContainerView2 playerContainerView2, boolean z) {
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (episodeEntity != null && playerContainerView2.getMViewModel().G != null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            AdvertPopBean advertPopBean = playerContainerView2.getMViewModel().G;
            advertPopBean.getClass();
            String strD = ji1.D(advertPopBean);
            String book_id = episodeEntity.getBook_id();
            String chapter_id = episodeEntity.getChapter_id();
            int serial_number = episodeEntity.getSerial_number();
            String video_id = episodeEntity.getVideo_id();
            int video_type = episodeEntity.getVideo_type();
            AdvertPopBean advertPopBean2 = playerContainerView2.getMViewModel().G;
            advertPopBean2.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.w(cVar, "close", "chap_play_scene", "player", strD, book_id, chapter_id, serial_number, video_id, video_type, advertPopBean2.getPop_up_second(), z ? 2 : 1, 0, null, null, null, null, null, null, null, 522240);
        }
        playerContainerView2.getMViewModel().G = null;
        playerContainerView2.getMBinding().v.setVisibility(8);
        return Unit.a;
    }

    public static void g(PlayerContainerView2 playerContainerView2) {
        dy7 mBinding = playerContainerView2.getMBinding();
        if (mBinding != null) {
            UnlockControlHelpView unlockControlHelpView = mBinding.A;
        }
        RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
        recyclerViewAtPlayer.getClass();
        tv.m(recyclerViewAtPlayer, playerContainerView2.mCurrentPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getHdExperienceRight() {
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity == null || episodeEntity.getHdExperienceWarmUpSec() == null || episodeEntity.getHdExperienceStatus() != 0 || ofa.w()) {
            return;
        }
        long videoPositionTime = getVideoPositionTime() / 1000;
        Integer hdExperienceWarmUpSec = episodeEntity.getHdExperienceWarmUpSec();
        hdExperienceWarmUpSec.getClass();
        if (videoPositionTime >= hdExperienceWarmUpSec.intValue()) {
            episodeEntity.setHdExperienceStatus(1);
            h mViewModel = getMViewModel();
            gd7 gd7Var = new gd7(10);
            yv7 yv7Var = new yv7(this, 1);
            mViewModel.getClass();
            mViewModel.h("api/video/book/hdExperience", new ks6(gd7Var, 28), new PlayerViewModel$getHdExperienceReport$2(mViewModel, yv7Var, gd7Var, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dy7 getMBinding() {
        return (dy7) this.mBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.newleaf.app.android.victor.notice.c getNoticeSubscribeManager() {
        return (com.newleaf.app.android.victor.notice.c) this.noticeSubscribeManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.newleaf.app.android.victor.player.opening.h getOpeningAnimInterceptor() {
        return (com.newleaf.app.android.victor.player.opening.h) this.openingAnimInterceptor.getValue();
    }

    private final com.newleaf.app.android.victor.hall.foryou.manage.c getPromotionHelper() {
        return (com.newleaf.app.android.victor.hall.foryou.manage.c) this.promotionHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getVideoPositionTime() {
        Long l = (Long) getMViewModel().o.getValue();
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static void h(PlayerContainerView2 playerContainerView2, Pair pair) {
        playerContainerView2.Z();
        int iN = playerContainerView2.getMViewModel().N(String.valueOf(pair.getFirst()));
        if (iN == -1) {
            iN = 0;
        }
        RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, iN);
        if (playerContainerView2.q0()) {
            playerContainerView2.getMBinding().A.n();
        }
        playerContainerView2.R.hide();
        playerContainerView2.getMBinding().K.a();
        if (k5bVarM != null && playerContainerView2.R.getPlayState() != 5 && !playerContainerView2.U(playerContainerView2.mCurrentPosition, PipManager$Status.ERROR_IN_RECYCLE_VIEW, "")) {
            playerContainerView2.actionHandler.removeMessages(1021);
            playerContainerView2.actionHandler.removeMessages(1020);
            dz7 dz7Var = k5bVarM.l;
            dz7Var.C.i();
            dz7Var.w.setVisibility(8);
        }
        playerContainerView2.R.J(true, false, true);
        rv.C("PlayCommon", "deal LOAD_EPISODE_CONTENT_FAIL " + playerContainerView2.R.getPlayState() + " ");
    }

    public static Unit i(PlayerContainerView2 playerContainerView2, PlayletEntity playletEntity) {
        playerContainerView2.getMViewModel().H0 = true;
        View view = playerContainerView2.remindLayout;
        if (view != null && view.getVisibility() == 0) {
            view.animate().cancel();
            view.animate().alpha(0.0f).setDuration(200L).setInterpolator(CubicBezierInterpolator$Type.EASE_IN_OUT.create()).withEndAction(new tq0(2, view)).start();
        }
        playerContainerView2.actionHandler.removeMessages(1024);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String book_id = playletEntity.getBook_id();
        com.newleaf.app.android.victor.notice.c noticeSubscribeManager = playerContainerView2.getNoticeSubscribeManager();
        String book_id2 = playletEntity.getBook_id();
        noticeSubscribeManager.getClass();
        cVar.i("chap_play_scene", "player", "close", "player", book_id, com.newleaf.app.android.victor.notice.c.i(book_id2));
        return Unit.a;
    }

    public static void j(PlayerContainerView2 playerContainerView2) {
        RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, playerContainerView2.mCurrentPosition);
        if (k5bVarM == null) {
            k5bVarM = null;
        }
        boolean z = k5bVarM != null && k5bVarM.R();
        if (k5bVarM != null) {
            h mViewModel = playerContainerView2.getMViewModel();
            dz7 dz7Var = k5bVarM.l;
            mViewModel.getClass();
            if (k5bVarM.o == null) {
                ViewStub viewStub = (ViewStub) dz7Var.X.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                NewPlayerPanelView newPlayerPanelView = viewInflate instanceof NewPlayerPanelView ? (NewPlayerPanelView) viewInflate : null;
                k5bVarM.o = newPlayerPanelView;
                if (newPlayerPanelView != null) {
                    View view = newPlayerPanelView.w.v;
                    view.getClass();
                    u8b.a(view, -1, Integer.valueOf(z69.b));
                }
            }
            NewPlayerPanelView newPlayerPanelView2 = k5bVarM.o;
            if (newPlayerPanelView2 != null) {
                newPlayerPanelView2.setVisibility(0);
            }
            NewPlayerPanelView newPlayerPanelView3 = k5bVarM.o;
            if (newPlayerPanelView3 != null) {
                newPlayerPanelView3.z(mViewModel);
            }
            View view2 = dz7Var.r.d;
            view2.getClass();
            view2.setVisibility(8);
            TextView textView = dz7Var.L;
            textView.getClass();
            textView.setVisibility(8);
        }
        if (!z && k5bVarM != null && k5bVarM.R()) {
            a86.b();
        }
        playerContainerView2.R.hide();
    }

    public static View l(PlayerContainerView2 playerContainerView2) {
        View viewFindViewById;
        if (playerContainerView2.G == null) {
            ViewStub viewStub = (ViewStub) playerContainerView2.getMBinding().J.a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            playerContainerView2.G = viewInflate;
            int i2 = 0;
            if (viewInflate != null) {
                viewInflate.setOnTouchListener(new bw7(playerContainerView2, 0));
            }
            View view = playerContainerView2.G;
            if (view != null && (viewFindViewById = view.findViewById(R.id.fl_opening_anim_back)) != null) {
                goa.u(z69.b, viewFindViewById);
                goa.n(new cw7(playerContainerView2, i2), viewFindViewById);
            }
        }
        return playerContainerView2.G;
    }

    public static Unit m(PlayerContainerView2 playerContainerView2) {
        synchronized (playerContainerView2) {
            try {
                playerContainerView2.getMBinding().K.a();
                playerContainerView2.getMBinding().v.setVisibility(8);
                View view = playerContainerView2.recommendBookLayout;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (!playerContainerView2.q0()) {
                    playerContainerView2.getMBinding().A.m(playerContainerView2.getMViewModel());
                }
                playerContainerView2.getMViewModel().v1.n(PlayBackStatistics$PopupTypes.POPUP_LOCK);
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.a;
    }

    public static Unit n(PlayerContainerView2 playerContainerView2, boolean z) {
        if (z) {
            playerContainerView2.getMBinding().A.d(playerContainerView2.getMViewModel());
        } else {
            playerContainerView2.getMBinding().w.smoothScrollToPosition(playerContainerView2.mCurrentPosition + 1);
        }
        return Unit.a;
    }

    public static Unit o(PlayerContainerView2 playerContainerView2) {
        playerContainerView2.getMBinding().A.d(playerContainerView2.getMViewModel());
        return Unit.a;
    }

    public static boolean p(PlayerContainerView2 playerContainerView2) {
        VipUpgradeDialog vipUpgradeDialog = playerContainerView2.getMBinding().A.k;
        return vipUpgradeDialog != null && vipUpgradeDialog.d;
    }

    public static Unit q(PlayerContainerView2 playerContainerView2, Boolean bool) {
        zy5 zy5Var = zy5.a;
        zy5Var.f("PlayCommon", "updateCanStatisticsWatchTask, result===>" + bool);
        if (bool.booleanValue()) {
            Lazy lazy = q.a;
            zy5Var.f("PlayCommon", "initWatchTaskFloat, has task==>" + q.g());
            if (q.g()) {
                WatchTaskFloatContainer watchTaskFloatContainer = playerContainerView2.getMBinding().H;
                Context context = playerContainerView2.getContext();
                context.getClass();
                h mViewModel = playerContainerView2.getMViewModel();
                mViewModel.getClass();
                slb slbVar = new slb();
                slbVar.a = mViewModel;
                watchTaskFloatContainer.q((AppCompatActivity) context, slbVar);
            }
        }
        return Unit.a;
    }

    public static void r(PlayerContainerView2 playerContainerView2) {
        RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, playerContainerView2.mCurrentPosition);
        if (k5bVarM == null) {
            k5bVarM = null;
        }
        if (k5bVarM != null) {
            NewPlayerPanelView newPlayerPanelView = k5bVarM.o;
            if (newPlayerPanelView != null) {
                newPlayerPanelView.setVisibility(8);
            }
            EpisodeEntity episodeEntity = k5bVarM.m;
            if (episodeEntity == null || episodeEntity.getScreen_mode() != 0) {
                return;
            }
            h hVar = k5bVarM.n;
            if (hVar == null || !hVar.b0()) {
                k5bVarM.U();
            }
        }
    }

    public static Unit s(PlayerContainerView2 playerContainerView2) {
        if (playerContainerView2.R.getPlayState() == 10) {
            return Unit.a;
        }
        if (playerContainerView2.getMViewModel().q1 && playerContainerView2.getMViewModel().X() && !playerContainerView2.isUserPause) {
            rp4.c(playerContainerView2, false, null, false, 7);
        }
        if (playerContainerView2.getMViewModel().w(null)) {
            playerContainerView2.Y0(playerContainerView2.getVideoPositionTime(), false, false);
        }
        playerContainerView2.getMViewModel().q1 = false;
        return Unit.a;
    }

    private final void setScreenOrientation(int orientation) {
        getMViewModel().F1 = orientation;
        O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setScreenOrientationForResume$lambda$0(PlayerContainerView2 playerContainerView2) {
        int i2 = playerContainerView2.getMViewModel().F1;
        Context context = playerContainerView2.getContext();
        context.getClass();
        if (i2 == u8b.e((Activity) context)) {
            return;
        }
        h mViewModel = playerContainerView2.getMViewModel();
        Context context2 = playerContainerView2.getContext();
        context2.getClass();
        mViewModel.F1 = u8b.e((Activity) context2);
        playerContainerView2.O();
    }

    public static Unit t(PlayerContainerView2 playerContainerView2, Integer num) {
        int iJ;
        if (num != null && num.intValue() == 101) {
            if (playerContainerView2.q0()) {
                Context context = playerContainerView2.getContext();
                context.getClass();
                xw5 xw5Var = new xw5(context);
                playerContainerView2.g0 = xw5Var;
                xw5Var.show();
            } else {
                RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
                recyclerViewAtPlayer.getClass();
                k5b k5bVarM = tv.m(recyclerViewAtPlayer, playerContainerView2.mCurrentPosition);
                if (k5bVarM != null && ((iJ = k5bVarM.j()) <= 1 || iJ >= 8)) {
                    k5bVarM.l.C.k();
                }
            }
        } else if (num != null && num.intValue() == 0) {
            playerContainerView2.Z();
        }
        return Unit.a;
    }

    public static void u(PlayerContainerView2 playerContainerView2) {
        int popupBundleSwitch;
        UnlockControlHelpView unlockControlHelpView = playerContainerView2.getMBinding().A;
        h mViewModel = playerContainerView2.getMViewModel();
        unlockControlHelpView.getClass();
        mViewModel.getClass();
        unlockControlHelpView.setVisibility(0);
        unlockControlHelpView.r();
        unlockControlHelpView.d = mViewModel;
        EpisodeEntity episodeEntity = mViewModel.F;
        if (episodeEntity == null) {
            return;
        }
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        if (popupBundleSwitch != 1) {
            unlockControlHelpView.h(new ft6(episodeEntity, 21, unlockControlHelpView, mViewModel));
        } else {
            boolean z = xxa.a.y() >= episodeEntity.getUnlock_cost();
            unlockControlHelpView.x(102, true, !z, ((mViewModel.l1.getUnlock_process() != 2 || unlockControlHelpView.o) && !(mViewModel.l1.getUnlock_process() == 1 && unlockControlHelpView.o)) ? new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL} : new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, null, new jta(z, unlockControlHelpView, episodeEntity));
        }
    }

    public static void v(PlayerContainerView2 playerContainerView2) {
        playerContainerView2.getMBinding().A.m(playerContainerView2.getMViewModel());
    }

    public static final void w(PlayerContainerView2 playerContainerView2, CatalogBean catalogBean, int i2) {
        EpisodeEntity episodeEntity;
        LotteryChapterProp lottery_prop;
        int iF = playerContainerView2.getMViewModel().W().f(playerContainerView2.mCurrentPosition);
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        boolean z = Intrinsics.b(episodeEntity2 != null ? episodeEntity2.getChapter_id() : null, catalogBean.getChapter_id()) && (episodeEntity = playerContainerView2.getMViewModel().F) != null && (lottery_prop = episodeEntity.getLottery_prop()) != null && lottery_prop.getType() == 1;
        if (catalogBean.is_lock() == 1 && !z && i2 == iF) {
            if (playerContainerView2.getMViewModel().X() || playerContainerView2.getMViewModel().p1) {
                return;
            }
            playerContainerView2.a1();
            return;
        }
        playerContainerView2.f1(false, false);
        if (playerContainerView2.getMViewModel().W().h().size() <= 0) {
            playerContainerView2.getMViewModel().c1 = true;
            playerContainerView2.mCurrentPosition = i2;
            playerContainerView2.C0(i2);
            return;
        }
        com.newleaf.app.android.victor.player.ad.e eVarW = playerContainerView2.getMViewModel().W();
        ArrayList arrayListP = eVarW.h().isEmpty() ? null : eVarW.p(i2 - 1);
        if (arrayListP == null) {
            playerContainerView2.getMViewModel().c1 = true;
            playerContainerView2.mCurrentPosition = i2;
            playerContainerView2.C0(i2);
        } else {
            l lVar = playerContainerView2.d;
            if (lVar != null) {
                lVar.b(arrayListP, new vv7(playerContainerView2, i2, 0));
            }
        }
    }

    public final void A0() {
        getMBinding().v.setVisibility(8);
        View view = this.recommendBookLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        if (q0()) {
            getMBinding().A.n();
        }
    }

    public final void B0() {
        rv.S("PlayCommon", "[changeEpisode] delay showLoading " + ji1.v());
        this.actionHandler.sendEmptyMessageDelayed(1021, this.D);
    }

    public final void C0(int i2) {
        js1.q(i2, "recycleViewScrollToPosition position = ", "PlayCommon");
        getMBinding().w.scrollToPosition(i2);
        getMBinding().w.post(new vv7(this, i2, 1));
    }

    public final void D0() {
        String book_id;
        EpisodeEntity episodeEntity = (EpisodeEntity) gf8.z(this.mCurrentPosition, getMViewModel().P());
        if (episodeEntity == null || episodeEntity.getViewType() != 0) {
            return;
        }
        com.newleaf.app.android.victor.manager.k kVar = com.newleaf.app.android.victor.manager.k.k;
        synchronized (kVar.f2144i) {
            int i2 = kVar.g;
            if (i2 == -1) {
                return;
            }
            int iS = kVar.s();
            int i3 = iS == -1 ? 0 : iS;
            if (iS != i2) {
                kVar.f2143h = i2;
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                com.newleaf.app.android.victor.util.g.v0(i2);
            }
            if (i3 == i2) {
                return;
            }
            Unit unit = Unit.a;
            rv.S("PlayCommon", "免费用户 uacFree state change, refresh catalog");
            H0(false);
            getMViewModel().O = true;
            if (kVar.q()) {
                post(new zv7(this, 3));
            } else {
                h mViewModel = getMViewModel();
                mViewModel.getClass();
                mViewModel.J1 = SystemClock.elapsedRealtime();
                zv7 zv7Var = this.l0;
                removeCallbacks(zv7Var);
                postDelayed(zv7Var, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            PlayletEntity playletEntity = getMViewModel().E;
            if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                return;
            }
            h.h0(getMViewModel(), book_id, false, false, 0, 8);
        }
    }

    public final void E0(EpisodeEntity episodeEntity) {
        PlayletEntity playletEntity;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str = getMViewModel().B1;
        String book_id = episodeEntity.getBook_id();
        if (book_id.length() == 0 && ((playletEntity = getMViewModel().E) == null || (book_id = playletEntity.getBook_id()) == null)) {
            book_id = "";
        }
        String str2 = book_id;
        String chapter_id = episodeEntity.getChapter_id();
        int serial_number = episodeEntity.getSerial_number();
        int i2 = episodeEntity.getIs_lock() == 0 ? 1 : 0;
        long duration = episodeEntity.getDuration();
        String video_id = episodeEntity.getVideo_id();
        int i3 = getMViewModel().I;
        int video_type = episodeEntity.getVideo_type();
        PlayletEntity playletEntity2 = getMViewModel().E;
        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
        String str3 = getMViewModel().R0;
        oq8 oq8Var = this.T;
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_enter", "chap_play_scene", "player", str, str2, chapter_id, serial_number, 0L, i2, duration, video_id, "", 0, i3, video_type, t_book_id, 0, 0, null, null, str3, String.valueOf(oq8Var != null ? Float.valueOf(oq8Var.b) : null), getReportVideoRealQuality(), null, false, null, 0L, null, null, null, null, null, getMViewModel().s1, 0, null, null, null, null, MBridgeConstans.ENDCARD_URL_TYPE_PL, getMViewModel().x1, null, null, 0, 0L, getMViewModel().F1, getMViewModel().O1, getMViewModel().P1, getMViewModel().Q1, 0, null, -14745600, 396925);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0125 A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:3:0x0006, B:6:0x000f, B:9:0x0027, B:11:0x002f, B:14:0x0036, B:19:0x004e, B:20:0x0057, B:22:0x0072, B:24:0x007a, B:27:0x0081, B:31:0x0094, B:33:0x00c3, B:35:0x00c9, B:37:0x00d1, B:40:0x00dc, B:42:0x00e8, B:44:0x00f0, B:46:0x0100, B:49:0x0107, B:54:0x0118, B:56:0x0125, B:58:0x012d, B:60:0x015b, B:62:0x015f, B:66:0x016c, B:69:0x0174, B:71:0x0185, B:70:0x017f, B:17:0x0046), top: B:76:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x015b A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:3:0x0006, B:6:0x000f, B:9:0x0027, B:11:0x002f, B:14:0x0036, B:19:0x004e, B:20:0x0057, B:22:0x0072, B:24:0x007a, B:27:0x0081, B:31:0x0094, B:33:0x00c3, B:35:0x00c9, B:37:0x00d1, B:40:0x00dc, B:42:0x00e8, B:44:0x00f0, B:46:0x0100, B:49:0x0107, B:54:0x0118, B:56:0x0125, B:58:0x012d, B:60:0x015b, B:62:0x015f, B:66:0x016c, B:69:0x0174, B:71:0x0185, B:70:0x017f, B:17:0x0046), top: B:76:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015f A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:3:0x0006, B:6:0x000f, B:9:0x0027, B:11:0x002f, B:14:0x0036, B:19:0x004e, B:20:0x0057, B:22:0x0072, B:24:0x007a, B:27:0x0081, B:31:0x0094, B:33:0x00c3, B:35:0x00c9, B:37:0x00d1, B:40:0x00dc, B:42:0x00e8, B:44:0x00f0, B:46:0x0100, B:49:0x0107, B:54:0x0118, B:56:0x0125, B:58:0x012d, B:60:0x015b, B:62:0x015f, B:66:0x016c, B:69:0x0174, B:71:0x0185, B:70:0x017f, B:17:0x0046), top: B:76:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:3:0x0006, B:6:0x000f, B:9:0x0027, B:11:0x002f, B:14:0x0036, B:19:0x004e, B:20:0x0057, B:22:0x0072, B:24:0x007a, B:27:0x0081, B:31:0x0094, B:33:0x00c3, B:35:0x00c9, B:37:0x00d1, B:40:0x00dc, B:42:0x00e8, B:44:0x00f0, B:46:0x0100, B:49:0x0107, B:54:0x0118, B:56:0x0125, B:58:0x012d, B:60:0x015b, B:62:0x015f, B:66:0x016c, B:69:0x0174, B:71:0x0185, B:70:0x017f, B:17:0x0046), top: B:76:0x0006 }] */
    public final void F0(String str, boolean z) {
        String str2;
        String str3;
        oq8 oq8Var;
        Integer numValueOf;
        int iX0;
        long videoPositionTime;
        go4 go4Var;
        PlayletEntity playletEntity;
        PlayletEntity playletEntity2;
        try {
            EpisodeEntity episodeEntity = getMViewModel().F;
            if (episodeEntity == null) {
                return;
            }
            ki kiVarE = getMViewModel().W().e();
            String book_id = episodeEntity.getBook_id();
            if (book_id.length() == 0 && ((playletEntity2 = getMViewModel().E) == null || (book_id = playletEntity2.getBook_id()) == null)) {
                book_id = "";
            }
            Map mapD = kiVarE.d(book_id, episodeEntity.getAd_strategy_report_info());
            if ((Intrinsics.b(str, "begin") && z) || Intrinsics.b(str, "pause_off")) {
                getMViewModel().v1.m();
            }
            int i2 = 1;
            getMViewModel().v1.w = true;
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String str4 = getMViewModel().B1;
            String book_id2 = episodeEntity.getBook_id();
            if (book_id2.length() == 0 && ((playletEntity = getMViewModel().E) == null || (book_id2 = playletEntity.getBook_id()) == null)) {
                book_id2 = "";
            }
            String chapter_id = episodeEntity.getChapter_id();
            String str5 = book_id2;
            int serial_number = episodeEntity.getSerial_number();
            if (episodeEntity.getIs_lock() != 0) {
                i2 = 0;
            }
            long duration = episodeEntity.getDuration();
            String video_id = episodeEntity.getVideo_id();
            int videoPositionTime2 = (int) (((getVideoPositionTime() / 1000) * 100) / episodeEntity.getDuration());
            int i3 = getMViewModel().I;
            int video_type = episodeEntity.getVideo_type();
            PlayletEntity playletEntity3 = getMViewModel().E;
            String t_book_id = playletEntity3 != null ? playletEntity3.getT_book_id() : null;
            String str6 = getMViewModel().A ? getMViewModel().K : "";
            String str7 = getMViewModel().R0;
            oq8 oq8Var2 = this.T;
            String strValueOf = String.valueOf(oq8Var2 != null ? Float.valueOf(oq8Var2.b) : null);
            String reportVideoRealQuality = getReportVideoRealQuality();
            String str8 = getMViewModel().Z0;
            if (str8 != null && str8.length() != 0) {
                str2 = getMViewModel().Z0;
                if (str2 == null) {
                    str3 = "";
                }
                boolean zW = getMViewModel().w(null);
                oq8Var = this.T;
                if (oq8Var != null) {
                    numValueOf = Integer.valueOf(oq8Var.g);
                } else {
                    numValueOf = null;
                }
                String strValueOf2 = String.valueOf(numValueOf);
                String string = getReportVideoRealQuality().toString();
                String str9 = getMViewModel().s1;
                String strValueOf3 = String.valueOf(getMViewModel().u1);
                String str10 = getMViewModel().x1;
                if (Intrinsics.b(str, "iaa")) {
                    go4Var = this.N;
                    if (go4Var != null) {
                        iX0 = go4Var.l.x0();
                    } else {
                        iX0 = -2;
                    }
                } else {
                    iX0 = -3;
                }
                int i4 = iX0;
                if (Intrinsics.b(str, "begin") || z) {
                    videoPositionTime = getVideoPositionTime() / 1000;
                } else {
                    videoPositionTime = getMViewModel().v1.o / 1000;
                }
                com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_start", "chap_play_scene", "player", str4, str5, chapter_id, serial_number, 0L, i2, duration, video_id, str, videoPositionTime2, i3, video_type, t_book_id, 0, 0, str6, null, str7, strValueOf, reportVideoRealQuality, str3, false, null, 0L, null, null, null, null, null, str9, zW ? 1 : 0, strValueOf2, string, null, null, strValueOf3, str10, null, null, i4, Long.valueOf(videoPositionTime), getMViewModel().F1, getMViewModel().O1, getMViewModel().P1, getMViewModel().Q1, 0, mapD, -31784960, 132705);
                getMViewModel().A = false;
            }
            str2 = "no_res";
            str3 = str2;
            boolean zW2 = getMViewModel().w(null);
            oq8Var = this.T;
            if (oq8Var != null) {
                numValueOf = Integer.valueOf(oq8Var.g);
            } else {
                numValueOf = null;
            }
            String strValueOf4 = String.valueOf(numValueOf);
            String string2 = getReportVideoRealQuality().toString();
            String str11 = getMViewModel().s1;
            String strValueOf5 = String.valueOf(getMViewModel().u1);
            String str12 = getMViewModel().x1;
            if (Intrinsics.b(str, "iaa")) {
                go4Var = this.N;
                if (go4Var != null) {
                    iX0 = go4Var.l.x0();
                } else {
                    iX0 = -2;
                }
            } else {
                iX0 = -3;
            }
            int i5 = iX0;
            if (Intrinsics.b(str, "begin")) {
                videoPositionTime = getVideoPositionTime() / 1000;
            } else {
                videoPositionTime = getVideoPositionTime() / 1000;
            }
            com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_start", "chap_play_scene", "player", str4, str5, chapter_id, serial_number, 0L, i2, duration, video_id, str, videoPositionTime2, i3, video_type, t_book_id, 0, 0, str6, null, str7, strValueOf, reportVideoRealQuality, str3, false, null, 0L, null, null, null, null, null, str11, zW2 ? 1 : 0, strValueOf4, string2, null, null, strValueOf5, str12, null, null, i5, Long.valueOf(videoPositionTime), getMViewModel().F1, getMViewModel().O1, getMViewModel().P1, getMViewModel().Q1, 0, mapD, -31784960, 132705);
            getMViewModel().A = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void G0(EpisodeEntity episodeEntity, String str) {
        int iX0;
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
        if (episodeEntity != null) {
            try {
                if (getMViewModel().v1.w) {
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    String str2 = getMViewModel().B1;
                    String book_id = episodeEntity.getBook_id();
                    String chapter_id = episodeEntity.getChapter_id();
                    int serial_number = episodeEntity.getSerial_number();
                    long jH = getMViewModel().v1.h(getVideoPositionTime());
                    int i2 = episodeEntity.getIs_lock() == 0 ? 1 : 0;
                    long duration = episodeEntity.getDuration();
                    String video_id = episodeEntity.getVideo_id();
                    int videoPositionTime = episodeEntity.getDuration() > 0 ? (int) (((getVideoPositionTime() / 1000) * 100) / episodeEntity.getDuration()) : 0;
                    int i3 = getMViewModel().I;
                    int video_type = episodeEntity.getVideo_type();
                    String t_book_id = episodeEntity.getT_book_id();
                    String str3 = getMViewModel().R0;
                    oq8 oq8Var = this.T;
                    String strValueOf = String.valueOf(oq8Var != null ? Float.valueOf(oq8Var.b) : null);
                    String reportVideoRealQuality = getReportVideoRealQuality();
                    oq8 oq8Var2 = this.T;
                    String strValueOf2 = String.valueOf(oq8Var2 != null ? Integer.valueOf(oq8Var2.g) : null);
                    String reportVideoRealQuality2 = getReportVideoRealQuality();
                    String str4 = getMViewModel().Z0;
                    if (str4 == null) {
                        str4 = "no_res";
                    }
                    String str5 = str4;
                    boolean zW = getMViewModel().w(null);
                    String str6 = getMViewModel().s1;
                    String strValueOf3 = String.valueOf(getMViewModel().u1);
                    String str7 = getMViewModel().x1;
                    if (str.equals("iaa")) {
                        go4 go4Var = this.N;
                        iX0 = go4Var != null ? go4Var.l.x0() : -2;
                    } else {
                        iX0 = -3;
                    }
                    int i4 = iX0;
                    long videoPositionTime2 = getVideoPositionTime() / 1000;
                    com.newleaf.app.android.victor.report.kissreport.c.B0(cVar2, "play_end", "chap_play_scene", "player", str2, book_id, chapter_id, serial_number, jH, i2, duration, video_id, str, videoPositionTime, i3, video_type, t_book_id, 0, 0, null, null, str3, strValueOf, reportVideoRealQuality, str5, false, null, 0L, null, null, null, null, null, str6, zW ? 1 : 0, strValueOf2, reportVideoRealQuality2, null, null, strValueOf3, str7, null, null, i4, Long.valueOf(videoPositionTime2), getMViewModel().F1, getMViewModel().O1, getMViewModel().P1, getMViewModel().Q1, 0, null, -31522816, 394849);
                    getMViewModel().v1.w = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Lazy lazy = q.a;
        if (q.g()) {
            getMBinding().H.r();
        }
    }

    public final void H0(boolean z) {
        SameCastDialog sameCastDialog;
        Y();
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            aVar.f();
        }
        this.playerLayoutManager.e = true;
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = this.j;
        if (beforeCompleteRecommendDialog != null) {
            beforeCompleteRecommendDialog.dismissAllowingStateLoss();
        }
        CompletePlayRewardView completePlayRewardView = getMBinding().B;
        completePlayRewardView.getClass();
        completePlayRewardView.setVisibility(8);
        getMBinding().v.setVisibility(8);
        getMBinding().u.setVisibility(8);
        SerialBeforeCompleteView serialBeforeCompleteView = this.q;
        if (serialBeforeCompleteView != null) {
            serialBeforeCompleteView.setVisibility(8);
        }
        View view = this.imaPlayLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
        getMBinding().K.a();
        View view2 = this.recommendBookLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ExitRecommendV3Dialog exitRecommendV3Dialog = this.g;
        if (exitRecommendV3Dialog != null && exitRecommendV3Dialog.d) {
            exitRecommendV3Dialog.dismissAllowingStateLoss();
        }
        ExitRecommendDialog exitRecommendDialog = this.f2247h;
        if (exitRecommendDialog != null && exitRecommendDialog.d) {
            exitRecommendDialog.dismissAllowingStateLoss();
        }
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (k5bVarM != null && (sameCastDialog = k5bVarM.r) != null && sameCastDialog.isAdded()) {
            SameCastDialog sameCastDialog2 = k5bVarM.r;
            if (sameCastDialog2 != null) {
                sameCastDialog2.dismissAllowingStateLoss();
            }
            k5bVarM.r = null;
        }
        if (z) {
            this.R.z();
            UnlockControlHelpView unlockControlHelpView = getMBinding().A;
            unlockControlHelpView.n = true;
            unlockControlHelpView.n();
        } else {
            getMBinding().A.n();
        }
        this.R.setEnableHide(false);
        this.R.hide();
        View view3 = this.remindLayout;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        ContinueToWatchTopHintDialog continueToWatchTopHintDialog = this.U;
        if (continueToWatchTopHintDialog != null) {
            continueToWatchTopHintDialog.dismissAllowingStateLoss();
        }
    }

    public final void I() {
        NewPlayerPanelView newPlayerPanelView;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo2;
        AdReportInfo adReportInfoConvertToAdReportInfo3;
        UnlockControlHelpView unlockControlHelpView = getMBinding().A;
        NewWatchAdDialog newWatchAdDialog = unlockControlHelpView.g;
        if (newWatchAdDialog != null) {
            Lazy lazy = newWatchAdDialog.j;
            if (((xc) lazy.getValue()).a()) {
                Lazy lazy2 = com.newleaf.app.android.victor.ad.g.u;
                com.newleaf.app.android.victor.ad.g gVarO = n39.o();
                EpisodeEntity episodeEntity = newWatchAdDialog.F().F;
                if (episodeEntity == null || (adReportInfoConvertToAdReportInfo3 = episodeEntity.convertToAdReportInfo()) == null) {
                    adReportInfoConvertToAdReportInfo3 = null;
                } else {
                    adReportInfoConvertToAdReportInfo3.setLocation(20002);
                    adReportInfoConvertToAdReportInfo3.setPlayTraceId(newWatchAdDialog.F().R0);
                    PlayletEntity playletEntity = newWatchAdDialog.F().E;
                    adReportInfoConvertToAdReportInfo3.setConvertFree(playletEntity != null ? playletEntity.getConvert_free() : 0);
                }
                gVarO.r(adReportInfoConvertToAdReportInfo3, true);
            }
            ((xc) lazy.getValue()).c();
        }
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = unlockControlHelpView.f2256i;
        if (newAdAndSubUnlockDialog != null) {
            Lazy lazy3 = newAdAndSubUnlockDialog.s;
            if (((xc) lazy3.getValue()).a()) {
                xw5 xw5Var = newAdAndSubUnlockDialog.l;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                Lazy lazy4 = com.newleaf.app.android.victor.ad.g.u;
                com.newleaf.app.android.victor.ad.g gVarO2 = n39.o();
                EpisodeEntity episodeEntity2 = newAdAndSubUnlockDialog.y().F;
                if (episodeEntity2 == null || (adReportInfoConvertToAdReportInfo2 = episodeEntity2.convertToAdReportInfo()) == null) {
                    adReportInfoConvertToAdReportInfo2 = null;
                } else {
                    adReportInfoConvertToAdReportInfo2.setLocation(20002);
                    adReportInfoConvertToAdReportInfo2.setPlayTraceId(newAdAndSubUnlockDialog.y().R0);
                    PlayletEntity playletEntity2 = newAdAndSubUnlockDialog.y().E;
                    adReportInfoConvertToAdReportInfo2.setConvertFree(playletEntity2 != null ? playletEntity2.getConvert_free() : 0);
                }
                gVarO2.r(adReportInfoConvertToAdReportInfo2, true);
            }
            ((xc) lazy3.getValue()).c();
        }
        NewRechargeDialog newRechargeDialog = unlockControlHelpView.f;
        if (newRechargeDialog != null) {
            Lazy lazy5 = newRechargeDialog.t;
            if (((xc) lazy5.getValue()).a()) {
                Lazy lazy6 = com.newleaf.app.android.victor.ad.g.u;
                com.newleaf.app.android.victor.ad.g gVarO3 = n39.o();
                EpisodeEntity episodeEntity3 = newRechargeDialog.A().F;
                if (episodeEntity3 == null || (adReportInfoConvertToAdReportInfo = episodeEntity3.convertToAdReportInfo()) == null) {
                    adReportInfoConvertToAdReportInfo = null;
                } else {
                    adReportInfoConvertToAdReportInfo.setLocation(20002);
                    adReportInfoConvertToAdReportInfo.setPlayTraceId(newRechargeDialog.A().R0);
                    PlayletEntity playletEntity3 = newRechargeDialog.A().E;
                    adReportInfoConvertToAdReportInfo.setConvertFree(playletEntity3 != null ? playletEntity3.getConvert_free() : 0);
                }
                gVarO3.r(adReportInfoConvertToAdReportInfo, true);
            }
            ((xc) lazy5.getValue()).c();
        }
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        k5b k5bVar = k5bVarM != null ? k5bVarM : null;
        if (k5bVar == null || (newPlayerPanelView = k5bVar.o) == null) {
            return;
        }
        newPlayerPanelView.s();
    }

    public final void I0(String str) {
        long jZ = xxa.a.z();
        if (Intrinsics.b(this.a0, str) && this.b0 == jZ) {
            return;
        }
        this.a0 = str;
        this.b0 = jZ;
        this.c0 = false;
        this.d0.clear();
        this.e0.clear();
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0262  */
    public final void J(EpisodeEntity episodeEntity, int i2, int i3) {
        int i4;
        l5b l5bVar;
        k5b k5bVarA;
        Integer multiBit;
        String str;
        com.newleaf.app.android.victor.player.dialog.a aVar;
        tp4 r;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        String str2;
        if (episodeEntity != null) {
            getMViewModel().u(i2, episodeEntity, i3 == 1);
            PlayInfo playInfoH = getMViewModel().H1.h(episodeEntity.getChapter_id());
            if (playInfoH == null || (multiBit = playInfoH.getMultiBit()) == null || multiBit.intValue() != 2 || !(getMViewModel().a1.isEmpty() || (str2 = getMViewModel().Z0) == null || str2.length() == 0)) {
                i4 = 0;
            } else {
                getMViewModel().z0(episodeEntity, "getChapterContent2");
                if (getMViewModel().a1.isEmpty()) {
                    String strValueOf = String.valueOf(i3);
                    String chapter_id = episodeEntity.getChapter_id();
                    long j = getMViewModel().u1;
                    String str3 = getMViewModel().Z0;
                    i4 = 0;
                    StringBuilder sbO = dv9.o("subtitle_error errorId=-2002,errorMsg=", strValueOf, ",chapterId=", chapter_id, ",sessionId=");
                    sbO.append(j);
                    sbO.append(",subtitle=");
                    sbO.append(str3);
                    rv.C("PlayCommon", sbO.toString());
                    String t_book_id = episodeEntity.getT_book_id();
                    Lazy lazy = qy9.a;
                    String str4 = t_book_id == null ? "" : t_book_id;
                    String chapter_id2 = episodeEntity.getChapter_id();
                    int serial_number = episodeEntity.getSerial_number();
                    long j2 = getMViewModel().u1 <= 0 ? C.NANOS_PER_SECOND : getMViewModel().u1;
                    ps7 ps7Var = getMViewModel().v1;
                    oq8 oq8Var = this.T;
                    int screen_mode = episodeEntity.getScreen_mode();
                    String str5 = getMViewModel().Z0;
                    String str6 = str5 == null ? "" : str5;
                    List<String> vtt_lang = episodeEntity.getVtt_lang();
                    long j3 = 0L;
                    if (oq8Var == null || oq8Var.k != 0) {
                        i5 = oq8Var != null ? oq8Var.k : 720;
                    } else {
                        i5 = oq8Var.l;
                    }
                    if (i5 != 360) {
                        i6 = 540;
                        if (i5 != 480) {
                            if (i5 == 540) {
                                i6 = 960;
                            } else if (i5 == 720) {
                                i6 = 1280;
                            } else if (i5 == 1080) {
                                i6 = 1920;
                            } else if (i5 != 1440) {
                                i6 = i5 != 2160 ? 0 : 3840;
                            } else {
                                i6 = 2560;
                            }
                        }
                    } else {
                        i6 = 640;
                    }
                    int i7 = screen_mode == 1 ? i5 : i6;
                    if (screen_mode == 1) {
                        i5 = i6;
                    }
                    long j4 = ps7Var != null ? ps7Var.o / 1000 : 0L;
                    String str7 = ps7Var != null ? ps7Var.s : null;
                    String str8 = "";
                    String str9 = str7 == null ? "" : str7;
                    int i8 = (ps7Var == null || !ps7Var.l) ? 0 : 1;
                    int i9 = ps7Var != null ? ps7Var.m : -1;
                    String str10 = ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR;
                    int i10 = ps7Var != null ? ps7Var.p : 1;
                    Integer numValueOf = (ps7Var == null || (playBackStatistics$PopupTypes = ps7Var.r) == null) ? null : Integer.valueOf(playBackStatistics$PopupTypes.ordinal());
                    Integer numValueOf2 = oq8Var != null ? Integer.valueOf(oq8Var.f3834i) : null;
                    if (oq8Var != null) {
                        z = true;
                        if (oq8Var.y) {
                            z2 = true;
                        }
                        if (oq8Var == null && oq8Var.z == z) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        LinkedHashMap linkedHashMapF = p57.f(new PlayBackReport$CommonParameter(str4, chapter_id2, serial_number, Long.valueOf(j2), i7, i5, j4, 3, i8, i9, str8, j3, str10, i10, numValueOf, numValueOf2, str6, null, str9, null, 0, null, z2, z3, 3801088, null));
                        linkedHashMapF.put("_action", "subtitle_error");
                        linkedHashMapF.put("error_id", "-2002");
                        linkedHashMapF.put("error_msg", strValueOf);
                        linkedHashMapF.put("vttLang", vtt_lang != null ? CollectionsKt.U(vtt_lang, ",", null, null, null, 62) : "");
                        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
                    } else {
                        z = true;
                    }
                    z2 = false;
                    if (oq8Var == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    LinkedHashMap linkedHashMapF2 = p57.f(new PlayBackReport$CommonParameter(str4, chapter_id2, serial_number, Long.valueOf(j2), i7, i5, j4, 3, i8, i9, str8, j3, str10, i10, numValueOf, numValueOf2, str6, null, str9, null, 0, null, z2, z3, 3801088, null));
                    linkedHashMapF2.put("_action", "subtitle_error");
                    linkedHashMapF2.put("error_id", "-2002");
                    linkedHashMapF2.put("error_msg", strValueOf);
                    linkedHashMapF2.put("vttLang", vtt_lang != null ? CollectionsKt.U(vtt_lang, ",", null, null, null, 62) : "");
                    tt8.a.m("m_performance_event", "play_stat", linkedHashMapF2);
                } else {
                    i4 = 0;
                }
                if (this.R.getAlreadyBusinessCallBack() && (str = getMViewModel().Z0) != null && (aVar = this.f2248i) != null && (r = aVar.d.getR()) != null) {
                    r.setExtSubtitleUrl(str);
                }
            }
            if (!getMViewModel().V0.isEmpty() || getMViewModel().j1) {
                l5bVar = null;
            } else {
                getMViewModel().v(playInfoH);
                if (getMViewModel().V0.isEmpty()) {
                    l5bVar = null;
                } else {
                    l5bVar = null;
                    tp4.b(this.R, null, Integer.valueOf(i4), 1);
                }
            }
            boolean Z = getMViewModel().Z(episodeEntity.getChapter_id());
            String chapter_id3 = episodeEntity.getChapter_id();
            int i11 = getMViewModel().z;
            StringBuilder sb = new StringBuilder("AddUrl and prepare pre=");
            sb.append(Z);
            sb.append(" ");
            sb.append(i2);
            sb.append(" source=");
            y02.p(i3, ",", chapter_id3, ",state=", sb);
            sb.append(i11);
            rv.S("PlayCommon", sb.toString());
            if (Z) {
                c0 c0VarFindViewHolderForAdapterPosition = getMBinding().w.findViewHolderForAdapterPosition(i2);
                if (c0VarFindViewHolderForAdapterPosition instanceof l5b) {
                    l5bVar = (l5b) c0VarFindViewHolderForAdapterPosition;
                }
                if (l5bVar == null || (k5bVarA = l5bVar.a()) == null) {
                    return;
                }
                k5bVarA.c("setUrl.needPrepare", getMViewModel().G1, playInfoH, getMViewModel().Z0, getMViewModel().W0, getMViewModel().j1);
            }
        }
    }

    public final void J0(Integer num) {
        getMViewModel().W().q(VideoInsertCardManager$ResetScene.DATA_REFRESH);
        f1(false, true);
        h mViewModel = getMViewModel();
        PlayletEntity playletEntity = getMViewModel().E;
        playletEntity.getClass();
        h.h0(mViewModel, playletEntity.getBook_id(), true, true, 0, 8);
        if (num != null) {
            rea.g(num.intValue() == 2 ? R.string.lottery_all_titles_time_pass_expired : R.string.lottery_current_title_time_pass_expired);
            return;
        }
        if (getMViewModel().c0()) {
            rv.S("PlayCommon", "resetPlayletEntity free_expired");
            rea.g(R.string.free_expired);
            return;
        }
        if (getMViewModel().e0()) {
            rv.S("PlayCommon", "resetPlayletEntity rent_over");
            rea.g(R.string.rent_over_toast);
            return;
        }
        if (!getMViewModel().f0()) {
            rea.g(R.string.episode_offline_tips);
            return;
        }
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        if (com.newleaf.app.android.victor.util.g.K()) {
            return;
        }
        oq7 oq7Var = getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        rv.S("PlayCommon", "resetPlayletEntity vip_expired");
        com.newleaf.app.android.victor.util.g.s0(true);
        rea.g(R.string.vip_expired);
    }

    public final void K() {
        EpisodeEntity episodeEntity;
        String chapter_id;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        if (episodeEntity2 == null || episodeEntity2.getViewType() != 0 || (episodeEntity = getMViewModel().F) == null || episodeEntity.getIs_lock() != 1) {
            return;
        }
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        int i2 = 0;
        if (episodeEntity3 != null && episodeEntity3.is_auto() == 1) {
            int iY = xxa.a.y();
            EpisodeEntity episodeEntity4 = getMViewModel().F;
            if (iY >= (episodeEntity4 != null ? episodeEntity4.getUnlock_cost() : 0)) {
                h mViewModel = getMViewModel();
                EpisodeEntity episodeEntity5 = getMViewModel().F;
                if (episodeEntity5 == null || (chapter_id = episodeEntity5.getChapter_id()) == null) {
                    chapter_id = "";
                }
                String str = chapter_id;
                Integer num = (Integer) getMViewModel().x.getValue();
                h.i0(mViewModel, null, str, 0, num != null ? num.intValue() : 0, null, 497);
                return;
            }
        }
        h mViewModel2 = getMViewModel();
        mViewModel2.b.setValue(1);
        mViewModel2.h("api/video/book/earnRewardGuideStatus", new jz7(mViewModel2, i2), new PlayerViewModel$refreshRewardTaskStatus$2(mViewModel2, null));
        if (getMViewModel().l1.getUnlock_flow() != 3 || getMViewModel().X() || q0()) {
            return;
        }
        UnlockControlHelpView unlockControlHelpView = getMBinding().A;
        h mViewModel3 = getMViewModel();
        unlockControlHelpView.getClass();
        mViewModel3.getClass();
        unlockControlHelpView.setVisibility(0);
        unlockControlHelpView.r();
        unlockControlHelpView.d = mViewModel3;
        unlockControlHelpView.C();
        this.R.hide();
    }

    public final void K0() {
        SerialBeforeCompleteView serialBeforeCompleteView = this.q;
        if (serialBeforeCompleteView != null && serialBeforeCompleteView.f && serialBeforeCompleteView.b != null) {
            serialBeforeCompleteView.h();
        }
        getMBinding().d.postDelayed(new zv7(this, 2), 100L);
        v0();
    }

    public final void L() {
        bt1 bt1Var;
        com.newleaf.app.android.victor.player.ad.e eVarW = getMViewModel().W();
        Context context = getContext();
        context.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        uv7 uv7Var = new uv7(this, 4);
        int i2 = 6;
        uv7 uv7Var2 = new uv7(this, i2);
        tv7 tv7Var = new tv7(this, 15);
        tv7 tv7Var2 = new tv7(this, 16);
        tv7 tv7Var3 = new tv7(this, 17);
        eVarW.getClass();
        Lazy lazy = eVarW.m;
        eVarW.e = uv7Var;
        eVarW.g = tv7Var3;
        com.newleaf.app.android.victor.player.ad.c cVarI = eVarW.i();
        cVarI.getClass();
        if (!cVarI.g()) {
            h hVar = cVarI.a;
            AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) hVar.I().getValue();
            if (adChapterFreeConfig == null) {
                adChapterFreeConfig = (AdChapterFreeConfig) hVar.H().getValue();
            }
            if (adChapterFreeConfig != null) {
                Lazy lazy2 = com.newleaf.app.android.victor.ad.g.u;
                if (n39.o().g == n39.o().f && ((adChapterFreeConfig.getAd_type() == 3 || adChapterFreeConfig.getReplace_ad_type() == 3) && !n39.o().f1907i)) {
                    n39.o().k(true);
                }
                if (adChapterFreeConfig.getAd_type() == 2 || adChapterFreeConfig.getReplace_ad_type() == 2) {
                    cVarI.f = uv7Var2;
                    cVarI.g = tv7Var;
                    cVarI.f2165h = tv7Var2;
                    if (!cVarI.b) {
                        appCompatActivity.getLifecycle().a(new wc(cVarI, i2));
                        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                        if (!com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                            Iterator it = cVarI.e().keySet().iterator();
                            while (it.hasNext()) {
                                try {
                                    cVarI.a((String) it.next(), appCompatActivity);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            cVarI.n = new xa(cVarI, 29);
                            ab6 ab6Var = ct1.a;
                            if (ab6Var.B().containsKey(1000)) {
                                bt1Var = (bt1) js1.g(1000, ab6Var.B());
                            } else {
                                bt1Var = new bt1(1000);
                                ab6Var.B().put(1000, bt1Var);
                            }
                            xa xaVar = cVarI.n;
                            xaVar.getClass();
                            bt1Var.b(appCompatActivity, 0L, xaVar);
                        }
                    }
                    cVarI.f();
                    cVarI.b = true;
                }
            }
        }
        com.newleaf.app.android.victor.player.ad.d dVarJ = eVarW.j();
        dVarJ.getClass();
        dVarJ.g = appCompatActivity;
        dVarJ.k = uv7Var2;
        if (dVarJ.k() != null && !dVarJ.f2167h) {
            dVarJ.f2167h = true;
            dVarJ.j();
        }
        recyclerViewAtPlayer.removeOnScrollListener((s4b) lazy.getValue());
        recyclerViewAtPlayer.addOnScrollListener((s4b) lazy.getValue());
    }

    public final void L0(String str, boolean z, boolean z2) {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        int iJ;
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog;
        str.getClass();
        if (this.r || (episodeEntity = getMViewModel().F) == null || episodeEntity.getViewType() != 0) {
            return;
        }
        if (xxa.a.t().equals("tag") && (beforeCompleteRecommendDialog = this.j) != null) {
            BottomSheetBehavior bottomSheetBehavior = beforeCompleteRecommendDialog.d;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.L : beforeCompleteRecommendDialog.n()) == 3) {
                return;
            }
        }
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        if ((episodeEntity3 != null && episodeEntity3.getIs_lock() == 1 && !getMViewModel().X()) || !Intrinsics.b(getMViewModel().b0.getValue(), Boolean.TRUE) || getMViewModel().E == null || (episodeEntity2 = getMViewModel().F) == null || !episodeEntity2.isRealServiceData() || this.B || V()) {
            return;
        }
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (k5bVarM == null) {
            iJ = -1;
        } else {
            if (k5bVarM.l.C.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.FAIL) {
                rv.C("PlayCommon", "resumePlay LoadFailView.Status.FAIL sessionId=" + getMViewModel().u1);
                return;
            }
            iJ = k5bVarM.j();
        }
        EpisodeEntity episodeEntity4 = getMViewModel().F;
        if (episodeEntity4 != null && episodeEntity4.getIs_lock() == 1 && getMViewModel().X()) {
            getMViewModel().p1 = true;
        }
        this.isCompletionState = false;
        EpisodeEntity episodeEntity5 = getMViewModel().F;
        if (episodeEntity5 != null) {
            episodeEntity5.setComplete(false);
        }
        rv.S("PlayCommon", "resumePlay state = " + iJ + "," + str);
        if (k5bVarM != null) {
            wi wiVar = k5bVarM.c;
            if ((wiVar != null ? wiVar.z : false) && iJ > 4 && iJ != 10) {
                if (z) {
                    this.R.d();
                    F0("begin", true);
                    rv.C("PlayCommon", "resumePlay trigger Replay sessionId=" + getMViewModel().u1);
                } else {
                    if ((iJ == 6 || iJ == 7) && z2) {
                        F0(str, false);
                    }
                    rv.S("PlayCommon", "resumePlay su sessionId=" + getMViewModel().u1 + ",t=" + str);
                }
                this.R.i();
                this.R.L();
                this.R.hide();
                return;
            }
        }
        rv.C("PlayCommon", "resumePlay trigger not start sessionId=" + getMViewModel().u1);
        M0(new tv7(this, 22));
    }

    /* JADX WARN: Type inference failed for: r14v5, types: [T, com.newleaf.app.android.victor.player.bean.PlayletEntity] */
    public final void M(boolean z) {
        String str;
        String cacheJson;
        List<CatalogBean> catalogList;
        List<CatalogBean> catalogList2;
        try {
            EpisodeEntity episodeEntityK = getMViewModel().K();
            if (!Intrinsics.b(getMViewModel().b0.getValue(), Boolean.TRUE) || getMViewModel().E == null || episodeEntityK == null || getMViewModel().t.isEmpty()) {
                return;
            }
            CacheBookEntity cacheBookEntity = new CacheBookEntity();
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            cacheBookEntity.userId = lVar.A();
            PlayletEntity playletEntity = getMViewModel().E;
            playletEntity.getClass();
            cacheBookEntity.playletId = playletEntity.getBook_id();
            StringBuilder sb = new StringBuilder(lVar.A());
            PlayletEntity playletEntity2 = getMViewModel().E;
            playletEntity2.getClass();
            sb.append(playletEntity2.getBook_id());
            sb.append(episodeEntityK.getChapter_id());
            cacheBookEntity.uniqueId = sb.toString();
            long videoPositionTime = 0;
            if (episodeEntityK.getIs_lock() != 1) {
                cacheBookEntity.chapterId = episodeEntityK.getChapter_id();
                cacheBookEntity.isLock = episodeEntityK.getIs_lock();
                cacheBookEntity.lockCoin = episodeEntityK.getUnlock_cost();
                if (episodeEntityK.getDuration() - (getVideoPositionTime() / 1000) >= 5) {
                    videoPositionTime = getVideoPositionTime();
                }
                cacheBookEntity.playedTime = videoPositionTime;
                cacheBookEntity.isCompleted = false;
                cacheBookEntity.subtitleLang = getMViewModel().Z0;
                cacheBookEntity.updateTime = System.currentTimeMillis();
            } else {
                EpisodeEntity episodeEntity = getMViewModel().X == -1 ? (EpisodeEntity) getMViewModel().P().get(0) : (EpisodeEntity) getMViewModel().P().get(getMViewModel().X);
                cacheBookEntity.chapterId = episodeEntity.getChapter_id();
                cacheBookEntity.isLock = episodeEntity.getIs_lock();
                cacheBookEntity.lockCoin = episodeEntity.getUnlock_cost();
                cacheBookEntity.playedTime = 0L;
                cacheBookEntity.isCompleted = false;
                cacheBookEntity.subtitleLang = getMViewModel().Z0;
                cacheBookEntity.updateTime = System.currentTimeMillis();
            }
            PlayletEntity playletEntity3 = getMViewModel().E;
            String book_id = playletEntity3 != null ? playletEntity3.getBook_id() : null;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            if (z) {
                PlayletEntity playletEntity4 = getMViewModel().E;
                if (playletEntity4 != null && (catalogList2 = playletEntity4.getCatalogList()) != null) {
                    catalogList2.clear();
                }
                PlayletEntity playletEntity5 = getMViewModel().E;
                if (playletEntity5 != null) {
                    playletEntity5.setCatalogList(new ArrayList());
                }
                PlayletEntity playletEntity6 = getMViewModel().E;
                if (playletEntity6 != null && (catalogList = playletEntity6.getCatalogList()) != null) {
                    catalogList.addAll(getMViewModel().t);
                }
                PlayletEntity playletEntity7 = getMViewModel().E;
                if (playletEntity7 != null) {
                    if (episodeEntityK.getIs_lock() == 1) {
                        EpisodeEntity episodeEntity2 = (EpisodeEntity) gf8.z(getMViewModel().X == -1 ? 0 : getMViewModel().X, getMViewModel().P());
                        episodeEntityK = episodeEntity2 != null ? episodeEntity2.copyEntity() : null;
                        if (episodeEntityK != null && episodeEntityK.getIs_lock() == 1) {
                            episodeEntityK.setRealServiceData(false);
                        }
                    }
                    playletEntity7.setCurEpisodeEntity(episodeEntityK);
                }
                try {
                    PlayletEntity playletEntity8 = getMViewModel().E;
                    cacheJson = playletEntity8 != null ? playletEntity8.toCacheJson() : null;
                } catch (Exception e) {
                    e.printStackTrace();
                    ref$ObjectRef.element = getMViewModel().E;
                }
                str = cacheJson;
            } else {
                str = null;
            }
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new PlayerContainerView2$cacheBook$1$1(cacheBookEntity, str, ref$ObjectRef, book_id, null));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void M0(Function0 function0) {
        String chapter_id;
        String book_id;
        EpisodeEntity episodeEntity = getMViewModel().F;
        String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        com.newleaf.app.android.victor.player.opening.h openingAnimInterceptor = getOpeningAnimInterceptor();
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        int serial_number = episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0;
        int i2 = getMViewModel().I;
        qv7 qv7Var = new qv7(1, this, function0);
        openingAnimInterceptor.getClass();
        if (!openingAnimInterceptor.k(str, str2, serial_number, i2, qv7Var)) {
            function0.invoke();
        } else {
            this.actionHandler.removeMessages(1021);
            g0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:278:0x0670  */
    public final void N(int i2) {
        Integer numValueOf;
        String chapter_id;
        String book_id;
        String chapter_id2;
        View view;
        Object next;
        PlayletEntity playletEntity;
        LotteryChapterProp lottery_prop;
        String str = "";
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
        this.c = false;
        StartPlay startPlay = null;
        if (i2 == -1) {
            numValueOf = null;
        } else {
            this.mCurrentPosition = i2;
            numValueOf = Integer.valueOf(i2);
        }
        if (numValueOf == null) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        ps7 ps7Var = getMViewModel().v1;
        ps7Var.getClass();
        ps7Var.f = System.currentTimeMillis();
        getMViewModel().v1.n(PlayBackStatistics$PopupTypes.POPUP_UNKNOWN);
        this.Q = false;
        this.P = false;
        Lazy lazy = wo4.r;
        te6.h0().g();
        go4 go4Var = this.N;
        if (go4Var != null) {
            go4Var.b();
        }
        View view2 = this.imaPlayLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.newleaf.app.android.victor.player.statistics.c cVar2 = this.b;
        if (cVar2 != null) {
            cVar2.d();
        }
        if (!getMViewModel().Y()) {
            rv.D("PlayCommon", "changeEpisode position = " + i2 + " is 18+ return");
            return;
        }
        Y();
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            aVar.f();
        }
        CompletePlayRewardView completePlayRewardView = getMBinding().B;
        completePlayRewardView.getClass();
        completePlayRewardView.setVisibility(8);
        this.I = -1;
        M(false);
        getMViewModel().v1.l();
        EpisodeEntity episodeEntity = getMViewModel().F;
        EpisodeEntity episodeEntity2 = (EpisodeEntity) gf8.z(iIntValue, getMViewModel().P());
        if (!Intrinsics.b(episodeEntity != null ? episodeEntity.getChapter_id() : null, episodeEntity2 != null ? episodeEntity2.getChapter_id() : null) && episodeEntity != null && (lottery_prop = episodeEntity.getLottery_prop()) != null && lottery_prop.getType() == 1) {
            episodeEntity.setRealServiceData(false);
        }
        h mViewModel = getMViewModel();
        String chapter_id3 = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        String play_info = episodeEntity != null ? episodeEntity.getPlay_info() : null;
        mViewModel.getClass();
        if (chapter_id3 != null && play_info != null && (playletEntity = mViewModel.E) != null) {
            playletEntity.setLastChapterId(chapter_id3);
            playletEntity.setLastPlayInfo(play_info);
        }
        D0();
        int i3 = 7;
        try {
            getMViewModel().y0(episodeEntity2);
            int i4 = this.mCurrentPosition;
            EpisodeEntity episodeEntity3 = getMViewModel().F;
            String chapter_id4 = episodeEntity3 != null ? episodeEntity3.getChapter_id() : null;
            EpisodeEntity episodeEntity4 = getMViewModel().F;
            rv.S("PlayCommon", "[changeEpisode] curposition=" + i4 + ",chapterId=" + chapter_id4 + ",isServiceData=" + (episodeEntity4 != null ? Boolean.valueOf(episodeEntity4.isRealServiceData()) : null));
            EpisodeEntity episodeEntity5 = getMViewModel().F;
            if (episodeEntity5 == null) {
                return;
            }
            if (episodeEntity5.getViewType() != 0) {
                PipManager$Status pipManager$Status = PipManager$Status.UNLOCK;
                String strO = ji1.o(R.string.v_pip_play_end);
                strO.getClass();
                if (U(i2, pipManager$Status, strO)) {
                    rv.C("PlayCommon", "[changeEpisode] position=" + i2 + " is pip mode return");
                    return;
                }
                getMViewModel().W().a();
                Context context = getContext();
                AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                if (appCompatActivity != null) {
                    wg.c.h().a(appCompatActivity, "main_scene", "player", false, new ft6(this, i3, episodeEntity5, appCompatActivity), null);
                    getMViewModel().v1.n(PlayBackStatistics$PopupTypes.POPUP_NATIVE_AD);
                    rv.C("PlayCommon", "[changeEpisode] position=" + i2 + " is ad return");
                    return;
                }
                return;
            }
            EpisodeEntity episodeEntity6 = getMViewModel().F;
            if (episodeEntity6 != null) {
                episodeEntity6.setHasShowedADPob(false);
            }
            this.R.x(episodeEntity5, true);
            h mViewModel2 = getMViewModel();
            Context context2 = getContext();
            context2.getClass();
            mViewModel2.A(context2);
            if (!episodeEntity5.getWatch_coupon_hasShowed()) {
                episodeEntity5.setWatch_coupon_hasShowed(true);
                int watch_coupon_status = episodeEntity5.getWatch_coupon_status();
                if (watch_coupon_status == 1) {
                    rea.g(R.string.gift_coupons_used);
                } else if (watch_coupon_status == 2) {
                    rea.g(R.string.coupons_over_with_coins);
                }
            }
            E0(episodeEntity5);
            oq7 oq7Var = getMViewModel().w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (oq7Var.e(null)) {
                com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                EpisodeEntity episodeEntity7 = getMViewModel().F;
                String book_id2 = episodeEntity7 != null ? episodeEntity7.getBook_id() : null;
                Lazy lazy2 = qy9.a;
                String str2 = book_id2 == null ? "" : book_id2;
                EpisodeEntity episodeEntity8 = getMViewModel().F;
                cVar3.z0(episodeEntity8 != null ? episodeEntity8.getSerial_number() : 0, (int) (getVideoPositionTime() / 1000.0f), "chap_play", str2, String.valueOf(getMViewModel().u1));
                rv.S("PlayCommon", "[changeEpisode] position=" + i2 + " is pip mode");
            }
            b1(false);
            B0();
            if (i2 < getMViewModel().t.size()) {
                Iterator it = getMViewModel().t.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((CatalogBean) next).is_Playing());
                CatalogBean catalogBean = (CatalogBean) next;
                if (catalogBean != null) {
                    catalogBean.set_Playing(false);
                }
                CatalogBean catalogBean2 = (CatalogBean) gf8.z(i2, getMViewModel().t);
                if (catalogBean2 != null) {
                    catalogBean2.set_Playing(true);
                }
            }
            EpisodeEntity episodeEntity9 = getMViewModel().F;
            if (episodeEntity9 != null && episodeEntity9.getIs_lock() == 1) {
                getMViewModel().I0 = true;
                com.newleaf.app.android.victor.player.dialog.a aVar2 = this.f2248i;
                if (aVar2 != null) {
                    aVar2.n(false);
                }
            }
            RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
            recyclerViewAtPlayer.getClass();
            k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
            if (k5bVarM != null) {
                if (this.J == 1) {
                    oq7 oq7Var2 = getMViewModel().w1;
                    AtomicBoolean atomicBoolean2 = oq7.o;
                    if (oq7Var2.e(null)) {
                        k5bVarM.D();
                    } else {
                        k5bVarM.B();
                    }
                }
                oq7 oq7Var3 = getMViewModel().w1;
                AtomicBoolean atomicBoolean3 = oq7.o;
                if (oq7Var3.e(null)) {
                    k5bVarM.G();
                } else {
                    k5bVarM.H();
                }
                k5bVarM.l.C.f();
                k5bVarM.v();
            }
            EpisodeEntity episodeEntity10 = getMViewModel().F;
            String chapter_id5 = episodeEntity10 != null ? episodeEntity10.getChapter_id() : null;
            CatalogBean catalogBean3 = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(getMViewModel().t));
            if (Intrinsics.b(chapter_id5, catalogBean3 != null ? catalogBean3.getChapter_id() : null) || this.mCurrentPosition == 0) {
                d playerContainerHelper = getPlayerContainerHelper();
                if (playerContainerHelper.c == null) {
                    sv7 sv7Var = new sv7(playerContainerHelper);
                    playerContainerHelper.a.getPlayerListView().addOnItemTouchListener(sv7Var);
                    playerContainerHelper.c = sv7Var;
                }
            } else {
                d playerContainerHelper2 = getPlayerContainerHelper();
                sv7 sv7Var2 = playerContainerHelper2.c;
                if (sv7Var2 != null) {
                    playerContainerHelper2.a.getPlayerListView().removeOnItemTouchListener(sv7Var2);
                }
                playerContainerHelper2.c = null;
            }
            EpisodeEntity episodeEntity11 = getMViewModel().F;
            if (episodeEntity11 != null ? episodeEntity11.isRealServiceData() : false) {
                if (getMViewModel().k0()) {
                    rv.S("PlayCommon", "[changeEpisode] resetPlayletEntity form changeEpisode return");
                    J0(null);
                    return;
                }
                J(getMViewModel().F, i2, 2);
                EpisodeEntity episodeEntity12 = getMViewModel().F;
                if (episodeEntity12 == null || episodeEntity12.getIs_lock() != 1) {
                    if (q0()) {
                        getMBinding().A.n();
                    }
                    rv.S("PlayCommon", "[changeEpisode] startPlay_service  curP=" + this.mCurrentPosition);
                    ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new PlayerContainerView2$playByAdjudge$1(this, i2, getMViewModel().y, null), 3);
                    EpisodeEntity episodeEntity13 = getMViewModel().F;
                    if (episodeEntity13 != null) {
                        S0(episodeEntity13);
                    }
                    getMViewModel().p1 = false;
                    getMBinding().K.a();
                    if (getMViewModel().m0()) {
                        PlayletEntity playletEntity2 = getMViewModel().E;
                        playletEntity2.getClass();
                        playletEntity2.setLimit_free_status(1);
                        h mViewModel3 = getMViewModel();
                        PlayletEntity playletEntity3 = getMViewModel().E;
                        playletEntity3.getClass();
                        mViewModel3.s0(0, playletEntity3.getBook_id(), "", false);
                        rea.g(R.string.free_start);
                        getMViewModel().Q0 = true;
                        PlayletEntity playletEntity4 = getMViewModel().E;
                        if (playletEntity4 != null) {
                            playletEntity4.setHasShowFreeToast(true);
                        }
                    }
                    r0();
                    c1(getMViewModel().F);
                } else {
                    this.actionHandler.removeMessages(1021);
                    PipManager$Status pipManager$Status2 = PipManager$Status.UNLOCK;
                    String strO2 = ji1.o(R.string.v_pip_play_end);
                    strO2.getClass();
                    boolean zU = U(i2, pipManager$Status2, strO2);
                    boolean zW = getMViewModel().w(null);
                    if (zU || !zW) {
                        getMViewModel().W().a();
                    }
                    if (zU) {
                        this.isUserAlreadyExecutorStart = false;
                        rv.C("PlayCommon", "[changeEpisode] isPipMode return");
                        return;
                    }
                    if (zW) {
                        rv.S("PlayCommon", "[changeEpisode] changeEpisode do preview play return");
                        A0();
                        getMViewModel().p1 = true;
                        this.P = false;
                        M0(new cw7(this, 6));
                        return;
                    }
                    a1();
                    Y();
                    this.R.s("PlayerContainerView2.showUnlockPanel");
                    if (getMViewModel().l1.getUnlock_flow() != 3 || getMViewModel().l1.getPay_mode() == 4 || getMViewModel().l1.getPay_mode() == 5) {
                        this.R.show();
                    } else {
                        this.R.hide();
                    }
                    f1(false, false);
                    rv.C("PlayCommon", "[changeEpisode] pausePlay_lockState  curP = " + this.mCurrentPosition);
                    View view3 = this.recommendBookLayout;
                    if (view3 != null && view3.getVisibility() == 0 && (view = this.recommendBookLayout) != null) {
                        view.setVisibility(8);
                    }
                }
                getMViewModel().Q();
            } else if (getMViewModel().W) {
                EpisodeEntity episodeEntity14 = getMViewModel().F;
                if (episodeEntity14 != null) {
                    J(episodeEntity14, i2, 3);
                }
                EpisodeEntity episodeEntity15 = getMViewModel().F;
                if (episodeEntity15 == null || !episodeEntity15.getShowPreRoll()) {
                    rv.S("PlayCommon", "[changeEpisode]  startPlay_isDirectPlay normal ");
                    M0(new cw7(this, 8));
                } else {
                    rv.S("PlayCommon", "[changeEpisode]  startPlay_isDirectPlay IMA ");
                    M0(new cw7(this, i3));
                }
                this.actionHandler.removeMessages(1021);
                c1(getMViewModel().F);
            } else {
                if (q0()) {
                    getMBinding().A.n();
                }
                EpisodeEntity episodeEntity16 = getMViewModel().F;
                if (episodeEntity16 == null || (chapter_id = episodeEntity16.getChapter_id()) == null) {
                    chapter_id = "";
                }
                PlayInfo playInfoH = getMViewModel().H1.h(chapter_id);
                LinkedHashMap linkedHashMap = getMViewModel().c2;
                if (chapter_id.length() != 0 && !linkedHashMap.isEmpty()) {
                    startPlay = (StartPlay) linkedHashMap.get(chapter_id);
                }
                if (playInfoH != null) {
                    J(getMViewModel().F, i2, 4);
                } else if (startPlay != null && !TextUtils.isEmpty(startPlay.getPlay_info())) {
                    EpisodeEntity episodeEntity17 = getMViewModel().F;
                    if (episodeEntity17 != null) {
                        episodeEntity17.setPlay_info(startPlay.getPlay_info());
                    }
                    J(getMViewModel().F, i2, 4);
                }
                getMViewModel().j0(i2, false);
                js1.q(this.mCurrentPosition, "[changeEpisode] no StartPlay_loadEpisodeData curPosition = ", "PlayCommon");
            }
            PlayletEntity playletEntity5 = getMViewModel().E;
            if (playletEntity5 != null) {
                if (!getMViewModel().l1.isServiceData()) {
                    h.V(getMViewModel(), playletEntity5.getBook_id(), false, null, null, 0, 62);
                    return;
                }
                String refreshPayWallChapterId = playletEntity5.getRefreshPayWallChapterId();
                if (refreshPayWallChapterId == null || refreshPayWallChapterId.length() == 0) {
                    return;
                }
                rv.S("PlayCommon", "refreshPayWallChapterId = " + playletEntity5.getRefreshPayWallChapterId());
                h mViewModel4 = getMViewModel();
                String refreshPayWallChapterId2 = playletEntity5.getRefreshPayWallChapterId();
                if (refreshPayWallChapterId2 == null) {
                    refreshPayWallChapterId2 = "";
                }
                if (this.mCurrentPosition >= mViewModel4.N(refreshPayWallChapterId2)) {
                    EpisodeEntity episodeEntity18 = getMViewModel().F;
                    if (episodeEntity18 == null || (book_id = episodeEntity18.getBook_id()) == null) {
                        book_id = playletEntity5.getBook_id();
                    } else {
                        if (book_id.length() == 0) {
                            book_id = playletEntity5.getBook_id();
                        }
                        if (book_id == null) {
                            book_id = playletEntity5.getBook_id();
                        }
                    }
                    EpisodeEntity episodeEntity19 = getMViewModel().F;
                    if (episodeEntity19 != null && (chapter_id2 = episodeEntity19.getChapter_id()) != null) {
                        str = chapter_id2;
                    }
                    EpisodeEntity episodeEntity20 = getMViewModel().F;
                    int serial_number = episodeEntity20 != null ? episodeEntity20.getSerial_number() : 0;
                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                    linkedHashMapN.put("_action", "request");
                    linkedHashMapN.put("_story_id", book_id);
                    yz0.t(linkedHashMapN, "_chap_id", str, serial_number, "_chap_order_id");
                    lt8.a.I("m_custom_event", "paymode_stat", linkedHashMapN);
                    h.V(getMViewModel(), playletEntity5.getBook_id(), false, null, new cw7(this, 9), 0, 44);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void N0() {
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
        long videoPositionTime = getVideoPositionTime() - 10000;
        tp4 tp4Var = this.R;
        if (videoPositionTime < 0) {
            videoPositionTime = 0;
        }
        tp4Var.seekTo(videoPositionTime);
    }

    public final void O() {
        l lVar;
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
        boolean z = getMViewModel().F1 == 2;
        l lVar2 = this.d;
        if (lVar2 != null) {
            lVar2.A = z;
        }
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = this.playerLayoutManager;
        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1 && (lVar = this.d) != null) {
            int i2 = iFindFirstVisibleItemPosition - 1;
            lVar.notifyItemRangeChanged(i2 >= 0 ? i2 : 0, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "orientation_update_ui");
        }
        if (getMViewModel().F1 == 1) {
            R();
        } else {
            Q();
        }
    }

    public final void O0() {
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
        long videoPositionTime = getVideoPositionTime() + 10000;
        EpisodeEntity episodeEntity = getMViewModel().F;
        long duration = (episodeEntity != null ? episodeEntity.getDuration() : 0L) * 1000;
        tp4 tp4Var = this.R;
        if (videoPositionTime > duration) {
            videoPositionTime = duration;
        }
        tp4Var.seekTo(videoPositionTime);
    }

    public final void P(boolean z) {
        AppCompatActivity appCompatActivity;
        Window window;
        Window window2;
        rv mtbVar;
        if (this.J != 0) {
            try {
                if (getContext() != null) {
                    if (!z) {
                        Context context = getContext();
                        appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                        if (appCompatActivity == null || (window = appCompatActivity.getWindow()) == null) {
                            return;
                        }
                        u8b.l(window);
                        return;
                    }
                    Context context2 = getContext();
                    appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                    if (appCompatActivity == null || (window2 = appCompatActivity.getWindow()) == null) {
                        return;
                    }
                    Lazy lazy = u8b.a;
                    qp9 qp9Var = new qp9(window2.getDecorView());
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30) {
                        mtbVar = new ntb(window2, qp9Var);
                    } else {
                        mtbVar = i2 >= 26 ? new mtb(window2, qp9Var) : new ltb(window2, qp9Var);
                    }
                    mtbVar.n0(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final boolean P0() {
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (k5bVarM == null) {
            k5bVarM = null;
        }
        return k5bVarM != null && k5bVarM.R();
    }

    public final void Q() {
        View viewFindViewById;
        Window window;
        tp4 tp4Var;
        PlayerMultipleControlView2 playerMultipleControlView2 = getMBinding().t;
        playerMultipleControlView2.getClass();
        playerMultipleControlView2.setVisibility(8);
        int i2 = 1;
        if (this.S == null) {
            ViewStub viewStub = (ViewStub) getMBinding().G.a;
            viewStub.getClass();
            KeyEvent.Callback callbackInflate = viewStub.inflate();
            callbackInflate.getClass();
            tp4 tp4Var2 = (tp4) callbackInflate;
            this.S = tp4Var2;
            tp4Var2.setContainerView(this);
            tp4 tp4Var3 = this.S;
            if (tp4Var3 != null) {
                tp4Var3.A();
            }
            EpisodeEntity episodeEntity = getMViewModel().F;
            if (episodeEntity != null && (tp4Var = this.S) != null) {
                tp4Var.x(episodeEntity, true);
            }
        } else {
            EpisodeEntity episodeEntity2 = getMViewModel().F;
            if (episodeEntity2 != null) {
                tp4 tp4Var4 = this.S;
                if (tp4Var4 != null) {
                    tp4Var4.x(episodeEntity2, false);
                }
                tp4 tp4Var5 = this.S;
                if (tp4Var5 != null) {
                    Long l = (Long) getMViewModel().o.getValue();
                    tp4Var5.M(l != null ? l.longValue() : 0L);
                }
            }
        }
        tp4.b(this.R, Float.valueOf(getMViewModel().Y0), null, 2);
        tp4 tp4Var6 = this.S;
        tp4Var6.getClass();
        this.R = tp4Var6;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            u8b.j(window, true);
        }
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        if (episodeEntity3 != null && episodeEntity3.getScreen_mode() == 1) {
            com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
            if (aVar != null) {
                aVar.n(false);
            }
            com.newleaf.app.android.victor.player.dialog.a aVar2 = this.f2248i;
            if (aVar2 != null) {
                aVar2.m(false);
            }
        }
        com.newleaf.app.android.victor.player.dialog.a aVar3 = this.f2248i;
        if (aVar3 != null) {
            aVar3.j(false, false);
        }
        View view = this.recommendBookLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = getMBinding().v;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        View view2 = this.remindLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        RecommendView recommendView = getMBinding().u;
        recommendView.getClass();
        recommendView.setVisibility(8);
        SerialBeforeCompleteView serialBeforeCompleteView = this.q;
        if (serialBeforeCompleteView != null) {
            serialBeforeCompleteView.setVisibility(8);
        }
        UnlockControlHelpView unlockControlHelpView = getMBinding().A;
        unlockControlHelpView.n = true;
        unlockControlHelpView.n();
        PreviewLayout previewLayout = getMBinding().K;
        previewLayout.getClass();
        goa.b(goa.e(85.0f), previewLayout);
        PreviewLayout previewLayout2 = getMBinding().K;
        previewLayout2.getClass();
        goa.m(goa.e(60.0f), previewLayout2);
        View view3 = this.imaPlayLayout;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.vip_subscribe)) != null) {
            u8b.a(viewFindViewById, Integer.valueOf(goa.e(343.0f)), Integer.valueOf(goa.e(40.0f)));
        }
        postDelayed(new zv7(this, i2), 100L);
        com.newleaf.app.android.victor.player.dialog.a aVar4 = this.f2248i;
        if (aVar4 != null) {
            aVar4.c();
        }
    }

    public final void Q0() {
        String chapter_id;
        getMBinding().v.setVisibility(0);
        View view = this.recommendBookLayout;
        int i2 = 8;
        if (view != null) {
            view.setVisibility(8);
        }
        this.actionHandler.removeMessages(1023);
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity != null) {
            episodeEntity.setHasShowedADPob(true);
        }
        h mViewModel = getMViewModel();
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        mViewModel.G = episodeEntity2 != null ? episodeEntity2.getAdPobBean() : null;
        com.newleaf.app.android.victor.hall.foryou.manage.c promotionHelper = getPromotionHelper();
        FrameLayout frameLayout = getMBinding().v;
        frameLayout.getClass();
        AdvertPopBean advertPopBean = getMViewModel().G;
        advertPopBean.getClass();
        promotionHelper.b(frameLayout, advertPopBean, goa.e(64.0f) + goa.e(40.0f) + this.R.getViewAdMeasurementHeight(), new uv7(this, i2), new uv7(this, 9));
        com.newleaf.app.android.victor.hall.foryou.manage.c promotionHelper2 = getPromotionHelper();
        AdvertPopBean advertPopBean2 = getMViewModel().G;
        advertPopBean2.getClass();
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        if (episodeEntity3 == null || (chapter_id = episodeEntity3.getChapter_id()) == null) {
            chapter_id = "";
        }
        promotionHelper2.c(advertPopBean2, chapter_id, new uv7(this, 10));
    }

    public final void R() {
        View viewFindViewById;
        Window window;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            Context context2 = getContext();
            context2.getClass();
            if (u8b.o(context2)) {
                u8b.j(window, true);
            } else {
                u8b.x(window);
            }
        }
        tp4 tp4Var = this.S;
        if (tp4Var != null) {
            tp4Var.hide();
        }
        PlayerMultipleControlView2 playerMultipleControlView2 = getMBinding().t;
        playerMultipleControlView2.getClass();
        playerMultipleControlView2.setVisibility(0);
        PlayerMultipleControlView2 playerMultipleControlView3 = getMBinding().t;
        playerMultipleControlView3.getClass();
        this.R = playerMultipleControlView3;
        playerMultipleControlView3.A();
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity != null) {
            this.R.x(episodeEntity, false);
            tp4 tp4Var2 = this.R;
            Long l = (Long) getMViewModel().o.getValue();
            tp4Var2.M(l != null ? l.longValue() : 0L);
        }
        PreviewLayout previewLayout = getMBinding().K;
        previewLayout.getClass();
        goa.b(goa.e(180.0f), previewLayout);
        PreviewLayout previewLayout2 = getMBinding().K;
        previewLayout2.getClass();
        goa.m(goa.e(16.0f), previewLayout2);
        View view = this.imaPlayLayout;
        if (view != null && (viewFindViewById = view.findViewById(R.id.vip_subscribe)) != null) {
            u8b.a(viewFindViewById, 0, Integer.valueOf(goa.e(40.0f)));
        }
        T0();
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void R0() {
        if (getMViewModel().F == null || getMViewModel().E == null) {
            return;
        }
        PlayletEntity playletEntity = getMViewModel().E;
        if (playletEntity == null || !playletEntity.getIsInstanceEntity()) {
            CatalogDialog2 catalogDialog2 = this.C;
            if (catalogDialog2 == null || !catalogDialog2.d) {
                CatalogDialog2 catalogDialog3 = new CatalogDialog2();
                this.C = catalogDialog3;
                Context context = getContext();
                context.getClass();
                w supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                supportFragmentManager.getClass();
                catalogDialog3.x(supportFragmentManager);
            }
        }
    }

    public final void S(EpisodeEntity episodeEntity) {
        PlayletEntity playletEntity;
        if (episodeEntity == null || (playletEntity = getMViewModel().E) == null || playletEntity.getIsInstanceEntity() || playletEntity.is_collect() != 0) {
            return;
        }
        Context context = getContext();
        context.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        String str = getMViewModel().R0;
        PlayletEntity playletEntity2 = getMViewModel().E;
        String book_title = playletEntity2 != null ? playletEntity2.getBook_title() : null;
        PlayletEntity playletEntity3 = getMViewModel().E;
        net.a.d(episodeEntity, appCompatActivity, str, book_title, playletEntity3 != null ? playletEntity3.getBook_pic() : null, getMViewModel().x1, new uv7(this, 7));
    }

    public final void S0(EpisodeEntity episodeEntity) {
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        if (Intrinsics.b(episodeEntity2 != null ? episodeEntity2.getBook_id() : null, episodeEntity.getBook_id())) {
            EpisodeEntity episodeEntity3 = getMViewModel().F;
            if (Intrinsics.b(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null, episodeEntity.getChapter_id())) {
                Pair pair = new Pair(episodeEntity.getBook_id(), episodeEntity.getChapter_id());
                LinkedHashMap linkedHashMap = this.d0;
                gw7 gw7Var = (gw7) linkedHashMap.get(pair);
                if (gw7Var == null) {
                    return;
                }
                Context context = getContext();
                context.getClass();
                AppCompatActivity appCompatActivityC = com.newleaf.app.android.victor.common.a.c(context);
                if (appCompatActivityC == null) {
                    return;
                }
                w supportFragmentManager = appCompatActivityC.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (appCompatActivityC.isFinishing() || appCompatActivityC.isDestroyed() || supportFragmentManager.N() || supportFragmentManager.J) {
                    return;
                }
                boolean z = gw7Var.a == 1;
                linkedHashMap.remove(pair);
                this.e0.add(pair);
                oq7 oq7Var = getMViewModel().w1;
                AtomicBoolean atomicBoolean = oq7.o;
                if (oq7Var.e(null)) {
                    return;
                }
                w supportFragmentManager2 = appCompatActivityC.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                String string = appCompatActivityC.getString(z ? R.string.lottery_current_title_unlock_pass_used : R.string.lottery_all_titles_unlock_pass_used, Integer.valueOf(gw7Var.b));
                string.getClass();
                mf9.t(supportFragmentManager2, string, z ? R.drawable.icon_catalog_chapter_pass : R.drawable.icon_catalog_all_chapter_pass, 120);
            }
        }
    }

    public final void T() {
        Pair pair;
        EpisodeEntity episodeEntity;
        PlayletEntity playletEntity = getMViewModel().E;
        if ((playletEntity == null || !playletEntity.getIsInstanceEntity()) && (pair = getMViewModel().D1) != null && (episodeEntity = getMViewModel().F) != null && episodeEntity.getViewType() == 0) {
            ContinueToWatchTopHintDialog continueToWatchTopHintDialog = null;
            getMViewModel().D1 = null;
            if (Intrinsics.b(episodeEntity.getChapter_id(), pair.getFirst())) {
                return;
            }
            int iM = getMViewModel().M((String) pair.getFirst());
            CatalogBean catalogBean = (CatalogBean) gf8.z(iM, getMViewModel().t);
            if (catalogBean != null && Intrinsics.b(catalogBean.getChapter_id(), pair.getFirst())) {
                PlayletEntity playletEntity2 = getMViewModel().E;
                if (playletEntity2 != null && playletEntity2.getVip_status() == 2 && catalogBean.is_lock() == 1) {
                    return;
                }
                String strO = catalogBean.getVideo_type() == 2 ? ji1.o(R.string.last_readed_trailer) : ji1.p(R.string.last_readed, pair.getSecond());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_story_id", episodeEntity.getBook_id());
                linkedHashMap.put("_chap_id", episodeEntity.getChapter_id());
                linkedHashMap.put("_chap_order_id", Integer.valueOf(episodeEntity.getSerial_number()));
                linkedHashMap.put("clicked_chap_id", pair.getFirst());
                linkedHashMap.put("clicked_chap_order_id", pair.getSecond());
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String json = qc4.a.toJson(linkedHashMap);
                Context context = getContext();
                context.getClass();
                cVar.h0(u8b.e((Activity) context), "show", "history_toast", "chap_play_scene", "player", json);
                Context context2 = getContext();
                context2.getClass();
                AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                strO.getClass();
                vb vbVar = new vb(linkedHashMap, this, iM, 11);
                t97 t97Var = new t97(12, linkedHashMap, this);
                if (appCompatActivity.getLifecycle().b() == Lifecycle$State.RESUMED) {
                    continueToWatchTopHintDialog = new ContinueToWatchTopHintDialog();
                    continueToWatchTopHintDialog.g = strO;
                    continueToWatchTopHintDialog.f2179h = vbVar;
                    continueToWatchTopHintDialog.f2180i = t97Var;
                    w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    continueToWatchTopHintDialog.D(supportFragmentManager);
                }
                this.U = continueToWatchTopHintDialog;
            }
        }
    }

    public final void T0() {
        EpisodeEntity episodeEntity;
        if (this.R.getPlayState() >= 6 || this.R.getPlayState() == -1 || !((episodeEntity = getMViewModel().F) == null || episodeEntity.getIs_lock() != 1 || this.R.isPlaying() || this.R.getPlayState() == 4)) {
            boolean zQ0 = q0();
            tp4 tp4Var = this.R;
            if (zQ0) {
                tp4Var.hide();
            } else {
                tp4Var.show();
            }
        }
    }

    public final boolean U(int i2, PipManager$Status pipManager$Status, String str) {
        pipManager$Status.getClass();
        str.getClass();
        oq7 oq7Var = getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (!oq7Var.e(null)) {
            return false;
        }
        getMViewModel().w1.f(pipManager$Status);
        getMViewModel().w1.m = i2;
        X0(str, true);
        return true;
    }

    public final void U0(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        String t_book_id;
        String chapter_id;
        String book_id;
        xxa.a.getClass();
        if (!com.newleaf.app.android.victor.manager.l.e0() || getMViewModel().d1) {
            return;
        }
        if (this.speedPlayerLayout == null) {
            ViewStub viewStub = (ViewStub) getMBinding().O.a;
            this.speedPlayerLayout = viewStub != null ? viewStub.inflate() : null;
        }
        View view = this.speedPlayerLayout;
        LottieAnimationView lottieAnimationView = view != null ? (LottieAnimationView) view.findViewById(R.id.lottie_speed_loading) : null;
        if (!z) {
            rv.C("PlayCommon", "showFastPlayLoading close");
            this.playerLayoutManager.e = true;
            getMViewModel().k1 = 0;
            View view2 = this.speedPlayerLayout;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
            recyclerViewAtPlayer.getClass();
            k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
            Context context = getContext();
            context.getClass();
            Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
            if (activityB == null || !u8b.m(activityB)) {
                if (k5bVarM == null) {
                    k5bVarM = null;
                }
                if (k5bVarM != null) {
                    k5bVarM.S();
                }
            }
            tp4.b(this.R, Float.valueOf(getMViewModel().Y0), null, 2);
            if (lottieAnimationView != null) {
                lottieAnimationView.d();
                return;
            }
            return;
        }
        if (this.R.isPlaying()) {
            this.playerLayoutManager.e = false;
            i2b.b();
            View view3 = this.speedPlayerLayout;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            RecyclerViewAtPlayer recyclerViewAtPlayer2 = getMBinding().w;
            recyclerViewAtPlayer2.getClass();
            k5b k5bVarM2 = tv.m(recyclerViewAtPlayer2, this.mCurrentPosition);
            tp4.b(this.R, Float.valueOf(2.0f), null, 2);
            W0(false);
            Context context2 = getContext();
            context2.getClass();
            Activity activityB2 = com.newleaf.app.android.victor.common.a.b(context2);
            if (activityB2 == null || !u8b.m(activityB2)) {
                getMViewModel().k1 = 2;
                if (k5bVarM2 == null) {
                    k5bVarM2 = null;
                }
                if (k5bVarM2 != null) {
                    k5bVarM2.x();
                    k5bVarM2.u = true;
                    dz7 dz7Var = k5bVarM2.l;
                    ConstraintLayout constraintLayout = dz7Var.A;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(8);
                    ConstraintLayout constraintLayout2 = dz7Var.y;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(8);
                    TextView textView = dz7Var.L;
                    textView.getClass();
                    if (textView.getVisibility() == 0) {
                        textView.setTag("gone");
                        textView.setVisibility(8);
                    }
                }
                View view4 = this.speedPlayerLayout;
                layoutParams = view4 != null ? view4.getLayoutParams() : null;
                layoutParams.getClass();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.bottomMargin = goa.e(15.0f);
                layoutParams2.removeRule(10);
                layoutParams2.addRule(12);
                layoutParams2.addRule(14);
                View view5 = this.speedPlayerLayout;
                if (view5 != null) {
                    view5.setLayoutParams(layoutParams2);
                }
                View view6 = this.speedPlayerLayout;
                if (view6 != null) {
                    view6.setBackgroundColor(pq1.getColor(getContext(), R.color.color_black));
                }
            } else {
                getMViewModel().k1 = 1;
                View view7 = this.speedPlayerLayout;
                layoutParams = view7 != null ? view7.getLayoutParams() : null;
                layoutParams.getClass();
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.topMargin = goa.e(24.0f);
                layoutParams3.removeRule(12);
                layoutParams3.addRule(10);
                layoutParams3.addRule(14);
                View view8 = this.speedPlayerLayout;
                if (view8 != null) {
                    view8.setLayoutParams(layoutParams3);
                }
                View view9 = this.speedPlayerLayout;
                if (view9 != null) {
                    ConcurrentHashMap concurrentHashMap = m03.a;
                    Context context3 = getContext();
                    context3.getClass();
                    view9.setBackground(m03.b(context3, R.drawable.bg_4d000000_corner6));
                }
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.i();
            }
            View view10 = this.speedPlayerLayout;
            if (view10 != null) {
                goa.n(new r97(15), view10);
            }
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            EpisodeEntity episodeEntity = getMViewModel().F;
            String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
            EpisodeEntity episodeEntity2 = getMViewModel().F;
            String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
            EpisodeEntity episodeEntity3 = getMViewModel().F;
            int serial_number = episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0;
            EpisodeEntity episodeEntity4 = getMViewModel().F;
            cVar.G0(serial_number, "press_switch_speed", "chap_play_scene", "player", str, str2, (episodeEntity4 == null || (t_book_id = episodeEntity4.getT_book_id()) == null) ? "" : t_book_id, MBridgeConstans.NATIVE_VIDEO_VERSION);
        }
    }

    public final boolean V() {
        String str = this.s;
        if (str == null) {
            return false;
        }
        if (!this.r && !this.B) {
            Context context = getContext();
            CommonActivity commonActivity = context instanceof CommonActivity ? (CommonActivity) context : null;
            if (commonActivity != null && commonActivity.x) {
                this.s = null;
                EpisodeEntity episodeEntity = getMViewModel().F;
                if (!str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
                    return false;
                }
                this.j0.u(str);
            }
        }
        return true;
    }

    public final void V0() {
        String chapter_id;
        String book_id;
        if (getMViewModel().b0()) {
            return;
        }
        oq7 oq7Var = getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        H0(false);
        float fI = z69.i();
        ViewStub viewStub = (ViewStub) getMBinding().F.a;
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            viewInflate.setVisibility(0);
        }
        if (viewInflate != null) {
            if (!viewInflate.isLaidOut() || viewInflate.isLayoutRequested()) {
                viewInflate.addOnLayoutChangeListener(new jw7(viewInflate, fI, this));
            } else {
                viewInflate.bringToFront();
                float f = -fI;
                viewInflate.setTranslationX(f);
                viewInflate.setAlpha(0.0f);
                if (getHdExperienceIDLayout() == null) {
                    ViewStub viewStub2 = (ViewStub) getMBinding().E.a;
                    setHdExperienceIDLayout(viewStub2 != null ? viewStub2.inflate() : null);
                }
                View hdExperienceIDLayout = getHdExperienceIDLayout();
                TextView textView = hdExperienceIDLayout != null ? (TextView) hdExperienceIDLayout.findViewById(R.id.hd_experience) : null;
                View hdExperienceIDLayout2 = getHdExperienceIDLayout();
                TextView textView2 = hdExperienceIDLayout2 != null ? (TextView) hdExperienceIDLayout2.findViewById(R.id.hd_experience_su) : null;
                View hdExperienceIDLayout3 = getHdExperienceIDLayout();
                if (hdExperienceIDLayout3 != null) {
                    hdExperienceIDLayout3.setVisibility(4);
                }
                if (ji1.x()) {
                    if (textView2 != null) {
                        textView2.setText("1080P HD");
                    }
                    if (textView2 != null) {
                        textView2.setTextSize(2, 36.0f);
                    }
                    if (textView != null) {
                        textView.setText(ji1.o(R.string.hd_switch_su));
                    }
                    if (textView != null) {
                        textView.setTextSize(2, 18.0f);
                    }
                }
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewInflate, "translationX", f, 0.0f);
                objectAnimatorOfFloat.setDuration(667L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewInflate, "alpha", 0.0f, 0.4f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat.addUpdateListener(new kw7(fI, ref$BooleanRef, this));
                Map map = y94.a;
                if (y94.b()) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.addListener(new d96(1, viewInflate));
                    gf8.f(animatorSet, null, 3);
                } else {
                    p pVar = new p();
                    pVar.a(objectAnimatorOfFloat);
                    pVar.a(objectAnimatorOfFloat2);
                    pVar.f2330i = new xr2(viewInflate, 29);
                    pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
                    pVar.g();
                }
            }
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        EpisodeEntity episodeEntity = getMViewModel().F;
        String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        cVar.C0("switch_success", "", str, episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0, str2, getReportVideoRealQuality(), getMViewModel().R0);
    }

    public final void W(fo8 fo8Var) {
        if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe")) {
            if (!Intrinsics.b(fo8Var != null ? fo8Var.f : null, "interact")) {
                yt9 yt9Var = this.V;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                Context context = getContext();
                context.getClass();
                AppCompatActivity appCompatActivityC = com.newleaf.app.android.victor.common.a.c(context);
                if (appCompatActivityC != null) {
                    this.V = ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$refreshDataByVip$$inlined$withOnResumed$1(appCompatActivityC, null, this, fo8Var), 3);
                }
            }
        }
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.post(new zv7(this, 0));
        }
        PlayletEntity playletEntity = getMViewModel().E;
        if (playletEntity != null) {
            h.V(getMViewModel(), playletEntity.getBook_id(), false, null, null, 0, 60);
        }
    }

    public final void W0(boolean z) {
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (k5bVarM != null) {
            if (k5bVarM.l.C.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.FAIL) {
                this.R.J(z, false, true);
                return;
            } else if (!q0() && k5bVarM.j() == 5) {
                tp4.D(this.R, z, false, 4);
            }
        }
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity == null || episodeEntity.getIs_lock() != 1 || getMViewModel().X() || q0()) {
            return;
        }
        a1();
    }

    public final void X() {
        ArrayList arrayList;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        SerialBeforeCompleteView serialBeforeCompleteView = this.q;
        if (serialBeforeCompleteView != null) {
            serialBeforeCompleteView.a();
        }
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.e();
        }
        this.b = null;
        yt9 yt9Var = this.V;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.V = null;
        removeCallbacks(this.l0);
        getOpeningAnimInterceptor().c();
        if (this.K) {
            this.R.y();
            getMViewModel().G1.a();
            getMViewModel().H1.f();
            this.actionHandler.removeCallbacksAndMessages(null);
            return;
        }
        this.K = true;
        this.f2248i = null;
        f1(false, true);
        go4 go4Var = this.N;
        if (go4Var != null) {
            go4Var.a();
        }
        ps6 ps6Var = os6.a;
        synchronized (ps6Var.b) {
            try {
                if (ji1.s(ps6Var.b)) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Activity activity : ps6Var.b) {
                        if ("EpisodePlayerActivity".equals(activity.getClass().getSimpleName())) {
                            arrayList.add(activity);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.size() == 1) {
            Lazy lazy = wo4.r;
            te6.h0().g();
        }
        ExitRecommendV3Dialog exitRecommendV3Dialog = this.g;
        if (exitRecommendV3Dialog != null) {
            exitRecommendV3Dialog.y();
        }
        ExitRecommendDialog exitRecommendDialog = this.f2247h;
        if (exitRecommendDialog != null) {
            exitRecommendDialog.y();
        }
        EpisodeEntity episodeEntityK = getMViewModel().K();
        if (episodeEntityK != null) {
            try {
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String str = getMViewModel().B1;
                String book_id = episodeEntityK.getBook_id();
                String chapter_id = episodeEntityK.getChapter_id();
                int serial_number = episodeEntityK.getSerial_number();
                int i2 = episodeEntityK.getIs_lock() == 0 ? 1 : 0;
                long duration = episodeEntityK.getDuration();
                String video_id = episodeEntityK.getVideo_id();
                int videoPositionTime = (int) (((getVideoPositionTime() / 1000) * 100) / episodeEntityK.getDuration());
                int i3 = getMViewModel().I;
                int video_type = episodeEntityK.getVideo_type();
                String t_book_id = episodeEntityK.getT_book_id();
                String str2 = getMViewModel().R0;
                oq8 oq8Var = this.T;
                com.newleaf.app.android.victor.report.kissreport.c.B0(cVar2, "play_exit", "chap_play_scene", "player", str, book_id, chapter_id, serial_number, 0L, i2, duration, video_id, "other", videoPositionTime, i3, video_type, t_book_id, 0, 0, null, null, str2, String.valueOf(oq8Var != null ? Float.valueOf(oq8Var.b) : null), getReportVideoRealQuality(), null, false, null, 0L, null, null, null, null, null, getMViewModel().s1, getMViewModel().w(null) ? 1 : 0, null, null, null, null, MBridgeConstans.ENDCARD_URL_TYPE_PL, getMViewModel().x1, null, null, 0, Long.valueOf(getVideoPositionTime() / 1000), getMViewModel().F1, getMViewModel().O1, getMViewModel().P1, getMViewModel().Q1, 0, null, -14745600, 396921);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        getMViewModel().W().q(VideoInsertCardManager$ResetScene.EXIT);
        this.R.y();
        getMViewModel().G1.a();
        getMViewModel().H1.f();
        this.actionHandler.removeCallbacksAndMessages(null);
        getMBinding().y.clearAnimation();
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            yt9 yt9Var2 = aVar.q;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            aVar.q = null;
            View view = aVar.r;
            if (view != null) {
                view.clearAnimation();
            }
            View view2 = aVar.r;
            if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            View view3 = aVar.r;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
    }

    public final void X0(String str, boolean z) {
        boolean z2 = false;
        if (!z || str.length() <= 0) {
            getMBinding().z.setText("");
            TextView textView = getMBinding().z;
            textView.getClass();
            textView.setVisibility(8);
        } else {
            getMBinding().z.setText(str);
            TextView textView2 = getMBinding().z;
            textView2.getClass();
            textView2.setVisibility(0);
        }
        TextView textView3 = getMBinding().z;
        textView3.getClass();
        gf7.a(textView3, new s5(textView3, 22, this, z2));
    }

    public final void Y() {
        qr5 lifecycle;
        CatalogDialog2 catalogDialog2 = this.C;
        if (catalogDialog2 != null && catalogDialog2.d) {
            try {
                ds5 ds5VarD = xz8.D(this);
                if (ds5VarD == null || (lifecycle = ds5VarD.getLifecycle()) == null) {
                    Context context = getContext();
                    FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
                    if (fragmentActivity == null) {
                        return;
                    } else {
                        lifecycle = fragmentActivity.getLifecycle();
                    }
                }
                if (!lifecycle.b().isAtLeast(Lifecycle$State.STARTED) || !catalogDialog2.isAdded() || catalogDialog2.getLifecycle().b() == Lifecycle$State.DESTROYED || catalogDialog2.getParentFragmentManager().N()) {
                    return;
                }
                catalogDialog2.dismissAllowingStateLoss();
            } catch (Exception unused) {
            }
        }
    }

    public final void Y0(long j, boolean z, boolean z2) {
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity == null) {
            getMBinding().K.a();
            return;
        }
        PreviewLayout previewLayout = getMBinding().K;
        previewLayout.getClass();
        if (previewLayout.getVisibility() == 8) {
            PreviewLayout previewLayout2 = getMBinding().K;
            qv7 qv7Var = new qv7(3, episodeEntity, this);
            previewLayout2.getClass();
            if (previewLayout2.getVisibility() == 8) {
                previewLayout2.setVisibility(0);
                previewLayout2.c = qv7Var;
            }
            if (z2) {
                lt8.a.p1("chap_play_scene", "player", "preview_unlock_bar", episodeEntity.getBook_id(), episodeEntity.getSerial_number(), getMViewModel().I, episodeEntity.getChapter_id(), getMViewModel().F1);
            }
        }
        long previewTimeSec = ((long) episodeEntity.getPreviewTimeSec()) - (j / 1000);
        if (previewTimeSec > 0) {
            getMBinding().K.b(previewTimeSec);
            return;
        }
        getMBinding().K.b(0L);
        if (z) {
            w0();
        }
    }

    public final void Z() {
        xw5 xw5Var = this.g0;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        this.g0 = null;
    }

    public final void Z0(final DrainageBook drainageBook) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        if (getMBinding().v.getVisibility() == 0 || getMBinding().u.getVisibility() == 0) {
            return;
        }
        View view = this.recommendBookLayout;
        if (view == null || view.getVisibility() != 0) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            PlayletEntity playletEntity = getMViewModel().E;
            String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
            EpisodeEntity episodeEntity = getMViewModel().F;
            String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
            h mViewModel = getMViewModel();
            EpisodeEntity episodeEntity2 = getMViewModel().F;
            Integer numValueOf2 = Integer.valueOf(mViewModel.T(episodeEntity2 != null ? episodeEntity2.getChapter_id() : null));
            PlayletEntity playletEntity2 = getMViewModel().E;
            cVar.b1("show", book_id, chapter_id, numValueOf2, playletEntity2 != null ? playletEntity2.getT_book_id() : null, drainageBook.getBook_id(), drainageBook.getBook_title());
            if (this.recommendBookLayout == null) {
                ViewStub viewStub = (ViewStub) getMBinding().L.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                this.recommendBookLayout = viewInflate;
                viewInflate.getClass();
                viewInflate.setVisibility(8);
                this.actionHandler.sendEmptyMessageDelayed(1023, 1000L);
            }
            View view2 = this.recommendBookLayout;
            ImageView imageView = view2 != null ? (ImageView) view2.findViewById(R.id.iv_close) : null;
            View view3 = this.recommendBookLayout;
            ImageView imageView2 = view3 != null ? (ImageView) view3.findViewById(R.id.iv_recommend_poster) : null;
            Set set = x94.a;
            String book_pic = drainageBook.getBook_pic();
            imageView2.getClass();
            final int i2 = 0;
            x94.g(book_pic, imageView2, numValueOf, numValueOf, new lw7(this, i2), new Pair(Integer.valueOf(z69.a(58.0f)), Integer.valueOf(z69.a(77.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(58.0f)), null, null, 6, null), 4032);
            View view4 = this.recommendBookLayout;
            TextView textView = view4 != null ? (TextView) view4.findViewById(R.id.tv_book_name) : null;
            if (textView != null) {
                textView.setText(drainageBook.getBook_title());
            }
            View view5 = this.recommendBookLayout;
            TextView textView2 = view5 != null ? (TextView) view5.findViewById(R.id.tv_book_desc) : null;
            if (textView2 != null) {
                textView2.setText(drainageBook.getBook_desc());
            }
            goa.n(new Function0(this) { // from class: dw7
                public final /* synthetic */ PlayerContainerView2 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    DrainageBook drainageBook2 = drainageBook;
                    PlayerContainerView2 playerContainerView2 = this.b;
                    switch (i3) {
                        case 0:
                            View view6 = playerContainerView2.recommendBookLayout;
                            if (view6 != null) {
                                view6.setVisibility(8);
                            }
                            playerContainerView2.actionHandler.removeMessages(1023);
                            c cVar2 = lt8.a;
                            PlayletEntity playletEntity3 = playerContainerView2.getMViewModel().E;
                            String book_id2 = playletEntity3 != null ? playletEntity3.getBook_id() : null;
                            EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
                            String chapter_id2 = episodeEntity3 != null ? episodeEntity3.getChapter_id() : null;
                            h mViewModel2 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
                            Integer numValueOf3 = Integer.valueOf(mViewModel2.T(episodeEntity4 != null ? episodeEntity4.getChapter_id() : null));
                            PlayletEntity playletEntity4 = playerContainerView2.getMViewModel().E;
                            cVar2.b1("close", book_id2, chapter_id2, numValueOf3, playletEntity4 != null ? playletEntity4.getT_book_id() : null, drainageBook2.getBook_id(), drainageBook2.getBook_title());
                            break;
                        default:
                            int i4 = PlayerContainerView2.m0;
                            c cVar3 = lt8.a;
                            PlayletEntity playletEntity5 = playerContainerView2.getMViewModel().E;
                            String book_id3 = playletEntity5 != null ? playletEntity5.getBook_id() : null;
                            EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
                            String chapter_id3 = episodeEntity5 != null ? episodeEntity5.getChapter_id() : null;
                            h mViewModel3 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
                            Integer numValueOf4 = Integer.valueOf(mViewModel3.T(episodeEntity6 != null ? episodeEntity6.getChapter_id() : null));
                            PlayletEntity playletEntity6 = playerContainerView2.getMViewModel().E;
                            cVar3.b1("read_now", book_id3, chapter_id3, numValueOf4, playletEntity6 != null ? playletEntity6.getT_book_id() : null, drainageBook2.getBook_id(), drainageBook2.getBook_title());
                            Lazy lazy = b.d;
                            String strL = b.l(v57.p(), drainageBook2.getDrainage_url(), null, 24);
                            int i5 = RewardWebActivity.H;
                            Context context = playerContainerView2.getContext();
                            context.getClass();
                            w34.A(context, new d0(strL, 9));
                            break;
                    }
                    return Unit.a;
                }
            }, imageView);
            final int i3 = 1;
            goa.n(new Function0(this) { // from class: dw7
                public final /* synthetic */ PlayerContainerView2 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    DrainageBook drainageBook2 = drainageBook;
                    PlayerContainerView2 playerContainerView2 = this.b;
                    switch (i4) {
                        case 0:
                            View view6 = playerContainerView2.recommendBookLayout;
                            if (view6 != null) {
                                view6.setVisibility(8);
                            }
                            playerContainerView2.actionHandler.removeMessages(1023);
                            c cVar2 = lt8.a;
                            PlayletEntity playletEntity3 = playerContainerView2.getMViewModel().E;
                            String book_id2 = playletEntity3 != null ? playletEntity3.getBook_id() : null;
                            EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
                            String chapter_id2 = episodeEntity3 != null ? episodeEntity3.getChapter_id() : null;
                            h mViewModel2 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
                            Integer numValueOf3 = Integer.valueOf(mViewModel2.T(episodeEntity4 != null ? episodeEntity4.getChapter_id() : null));
                            PlayletEntity playletEntity4 = playerContainerView2.getMViewModel().E;
                            cVar2.b1("close", book_id2, chapter_id2, numValueOf3, playletEntity4 != null ? playletEntity4.getT_book_id() : null, drainageBook2.getBook_id(), drainageBook2.getBook_title());
                            break;
                        default:
                            int i5 = PlayerContainerView2.m0;
                            c cVar3 = lt8.a;
                            PlayletEntity playletEntity5 = playerContainerView2.getMViewModel().E;
                            String book_id3 = playletEntity5 != null ? playletEntity5.getBook_id() : null;
                            EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
                            String chapter_id3 = episodeEntity5 != null ? episodeEntity5.getChapter_id() : null;
                            h mViewModel3 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
                            Integer numValueOf4 = Integer.valueOf(mViewModel3.T(episodeEntity6 != null ? episodeEntity6.getChapter_id() : null));
                            PlayletEntity playletEntity6 = playerContainerView2.getMViewModel().E;
                            cVar3.b1("read_now", book_id3, chapter_id3, numValueOf4, playletEntity6 != null ? playletEntity6.getT_book_id() : null, drainageBook2.getBook_id(), drainageBook2.getBook_title());
                            Lazy lazy = b.d;
                            String strL = b.l(v57.p(), drainageBook2.getDrainage_url(), null, 24);
                            int i6 = RewardWebActivity.H;
                            Context context = playerContainerView2.getContext();
                            context.getClass();
                            w34.A(context, new d0(strL, 9));
                            break;
                    }
                    return Unit.a;
                }
            }, this.recommendBookLayout);
        }
    }

    public final void a0(boolean z) {
        RecommendBook curBook;
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog;
        RecommendData finishRecommendNoStyle;
        List<RecommendBook> books;
        RecommendData finishRecommendNoStyle2;
        RecommendData middleRecommend;
        List<RecommendBook> books2;
        RecommendData middleRecommend2;
        RecommendData finishRecommend;
        PlaylistRecommendData playlistRecommend;
        List<PlaylistRecommendBook> books3;
        if (this.r) {
            if (z) {
                EpisodeEntity episodeEntity = getMViewModel().F;
                this.s = episodeEntity != null ? episodeEntity.getEntityUUID() : null;
                return;
            }
            return;
        }
        RecommendBean recommendBean = getMViewModel().G0;
        PlaylistRecommendBook playlistRecommendBook = (recommendBean == null || (playlistRecommend = recommendBean.getPlaylistRecommend()) == null || (books3 = playlistRecommend.getBooks()) == null) ? null : (PlaylistRecommendBook) CollectionsKt.firstOrNull(books3);
        int i2 = Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE;
        if (playlistRecommendBook != null) {
            if (!z) {
                i2 = 30003;
            }
            getMViewModel().getClass();
            getMViewModel().F0 = true;
            String strJ = ji1.j(1, i2, 1);
            f1(false, true);
            h mViewModel = getMViewModel();
            PlayletEntity playletEntity = getMViewModel().E;
            mViewModel.V1 = playletEntity != null ? playletEntity.getBook_id() : null;
            h mViewModel2 = getMViewModel();
            mViewModel2.getClass();
            mViewModel2.R0 = strJ;
            getMViewModel().x1 = null;
            getMViewModel().I = i2;
            rp4.b(this, playlistRecommendBook.getBook_id(), playlistRecommendBook.getStart_play(), 8);
            getMViewModel().v1.m = getMViewModel().I;
            rea.k(ji1.o(R.string.playing_next_from_your_watchlist));
            getMBinding().u.setVisibility(8);
            BeforeCompleteRecommendDialog beforeCompleteRecommendDialog2 = this.j;
            if (beforeCompleteRecommendDialog2 != null) {
                beforeCompleteRecommendDialog2.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (getMBinding().u.getVisibility() == 0 || ((beforeCompleteRecommendDialog = this.j) != null && beforeCompleteRecommendDialog.isAdded())) {
            getMViewModel().getClass();
            if (getMBinding().u.getVisibility() == 0) {
                curBook = getMBinding().u.getCurBook();
            } else {
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog3 = this.j;
                curBook = beforeCompleteRecommendDialog3 != null ? ((qj1) beforeCompleteRecommendDialog3.p()).f3973i : null;
            }
            rea.k(ji1.o(R.string.recommend_toast));
            if (curBook != null) {
                String strJ2 = ji1.j(1, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, getMBinding().u.getCurPosition() + 1);
                RecommendBean recommendBean2 = getMViewModel().G0;
                e0(curBook, strJ2, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, recommendBean2 != null ? recommendBean2.getFinishRecommend() : null);
            }
            getMViewModel().F0 = true;
            getMBinding().u.setVisibility(8);
            BeforeCompleteRecommendDialog beforeCompleteRecommendDialog4 = this.j;
            if (beforeCompleteRecommendDialog4 != null) {
                beforeCompleteRecommendDialog4.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        RecommendBean recommendBean3 = getMViewModel().G0;
        List<RecommendBook> books4 = (recommendBean3 == null || (finishRecommend = recommendBean3.getFinishRecommend()) == null) ? null : finishRecommend.getBooks();
        List<RecommendBook> list = books4;
        if (list != null && !list.isEmpty()) {
            getMViewModel().getClass();
            h mViewModel3 = getMViewModel();
            String strJ3 = ji1.j(1, Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, 1);
            mViewModel3.getClass();
            mViewModel3.R0 = strJ3;
            getMViewModel().F0 = true;
            RecommendBook recommendBook = books4.get(0);
            String strJ4 = ji1.j(1, Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, 1);
            RecommendBean recommendBean4 = getMViewModel().G0;
            e0(recommendBook, strJ4, Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, recommendBean4 != null ? recommendBean4.getFinishRecommend() : null);
            rea.k(ji1.o(R.string.recommend_toast));
            return;
        }
        RecommendBean recommendBean5 = getMViewModel().G0;
        if (!ji1.s((recommendBean5 == null || (middleRecommend2 = recommendBean5.getMiddleRecommend()) == null) ? null : middleRecommend2.getBooks())) {
            getMViewModel().getClass();
            getMViewModel().F0 = true;
            RecommendBean recommendBean6 = getMViewModel().G0;
            RecommendBook recommendBook2 = (recommendBean6 == null || (middleRecommend = recommendBean6.getMiddleRecommend()) == null || (books2 = middleRecommend.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.R(0, books2);
            if (recommendBook2 != null) {
                e0(recommendBook2, ji1.j(1, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, 1), Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, null);
            }
            rea.k(ji1.o(R.string.recommend_toast));
            return;
        }
        RecommendBean recommendBean7 = getMViewModel().G0;
        if (ji1.s((recommendBean7 == null || (finishRecommendNoStyle2 = recommendBean7.getFinishRecommendNoStyle()) == null) ? null : finishRecommendNoStyle2.getBooks())) {
            if (z) {
                this.isCompletionState = true;
                this.R.l();
                return;
            }
            return;
        }
        getMViewModel().getClass();
        getMViewModel().F0 = true;
        RecommendBean recommendBean8 = getMViewModel().G0;
        RecommendBook recommendBook3 = (recommendBean8 == null || (finishRecommendNoStyle = recommendBean8.getFinishRecommendNoStyle()) == null || (books = finishRecommendNoStyle.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.R(0, books);
        if (recommendBook3 != null) {
            e0(recommendBook3, ji1.j(1, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, 1), Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, null);
        }
        rea.k(ji1.o(R.string.recommend_toast));
    }

    public final void a1() {
        ki kiVarE = getMViewModel().W().e();
        EpisodeEntity episodeEntity = getMViewModel().F;
        kiVarE.f3497i = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        h mViewModel = getMViewModel();
        long j = mViewModel.J1;
        if (j != 0) {
            if (SystemClock.elapsedRealtime() - j <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                rv.S("PlayCommon", "showUnlockPanel skipped: uac recovery refreshing");
                b1(true);
                return;
            }
            mViewModel.J1 = 0L;
        }
        getOpeningAnimInterceptor().l(new tv7(this, 21));
    }

    public final void b0(int i2) {
        EpisodeEntity episodeEntity = getMViewModel().F;
        if (episodeEntity != null && !getMViewModel().w(null)) {
            episodeEntity.setStartPlayDuration(episodeEntity.getDuration() - (getVideoPositionTime() / 1000) < 5 ? 0 : (int) getVideoPositionTime());
        }
        int i3 = this.mCurrentPosition;
        long videoPositionTime = getVideoPositionTime();
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
        EpisodeEntity episodeEntity3 = getMViewModel().F;
        Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getStartPlayDuration()) : null;
        StringBuilder sbM = jl5.m(i3, i2, "doOnPageSelected curPosition = ", ", position =", ", ");
        qub.w(sbM, videoPositionTime, ",", chapter_id);
        sbM.append(",");
        sbM.append(numValueOf);
        rv.S("PlayCommon", sbM.toString());
        ContinueToWatchTopHintDialog continueToWatchTopHintDialog = this.U;
        if (continueToWatchTopHintDialog != null) {
            continueToWatchTopHintDialog.dismissAllowingStateLoss();
        }
        N(i2);
        getMViewModel().o.setValue(0L);
    }

    public final void b1(boolean z) {
        this.R.u(z);
    }

    public final void c0() {
        ForYouGuideView forYouGuideView;
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.j = true;
            cVar.d();
        }
        ConstraintLayout constraintLayout = getMBinding().r.q;
        constraintLayout.getClass();
        constraintLayout.setVisibility(8);
        this.R.K();
        WatchTaskFloatContainer watchTaskFloatContainer = getMBinding().H;
        watchTaskFloatContainer.getClass();
        watchTaskFloatContainer.setVisibility(8);
        H0(false);
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (forYouGuideView = (ForYouGuideView) activity.findViewById(R.id.for_you_guide_view)) != null) {
            forYouGuideView.t();
        }
        if (this.J == 1) {
            RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
            recyclerViewAtPlayer.getClass();
            k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
            if (k5bVarM != null) {
                k5bVarM.D();
            }
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        EpisodeEntity episodeEntity = getMViewModel().F;
        String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        String str = book_id;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        cVar2.z0(episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0, (int) (getVideoPositionTime() / 1000.0f), "show", str, String.valueOf(getMViewModel().u1));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e A[Catch: all -> 0x00f9, TryCatch #0 {all -> 0x00f9, blocks: (B:6:0x0012, B:9:0x0020, B:10:0x0034, B:12:0x003a, B:16:0x004d, B:18:0x0057, B:21:0x0062, B:23:0x0068, B:33:0x008e, B:35:0x0098, B:37:0x00a0, B:39:0x00a6, B:42:0x00b7, B:44:0x00d1, B:46:0x00de, B:45:0x00d8, B:41:0x00b1, B:26:0x0070, B:28:0x0076, B:30:0x0084, B:31:0x0088, B:47:0x00f6), top: B:52:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[Catch: all -> 0x00f9, TryCatch #0 {all -> 0x00f9, blocks: (B:6:0x0012, B:9:0x0020, B:10:0x0034, B:12:0x003a, B:16:0x004d, B:18:0x0057, B:21:0x0062, B:23:0x0068, B:33:0x008e, B:35:0x0098, B:37:0x00a0, B:39:0x00a6, B:42:0x00b7, B:44:0x00d1, B:46:0x00de, B:45:0x00d8, B:41:0x00b1, B:26:0x0070, B:28:0x0076, B:30:0x0084, B:31:0x0088, B:47:0x00f6), top: B:52:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[Catch: all -> 0x00f9, TryCatch #0 {all -> 0x00f9, blocks: (B:6:0x0012, B:9:0x0020, B:10:0x0034, B:12:0x003a, B:16:0x004d, B:18:0x0057, B:21:0x0062, B:23:0x0068, B:33:0x008e, B:35:0x0098, B:37:0x00a0, B:39:0x00a6, B:42:0x00b7, B:44:0x00d1, B:46:0x00de, B:45:0x00d8, B:41:0x00b1, B:26:0x0070, B:28:0x0076, B:30:0x0084, B:31:0x0088, B:47:0x00f6), top: B:52:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1 A[Catch: all -> 0x00f9, TryCatch #0 {all -> 0x00f9, blocks: (B:6:0x0012, B:9:0x0020, B:10:0x0034, B:12:0x003a, B:16:0x004d, B:18:0x0057, B:21:0x0062, B:23:0x0068, B:33:0x008e, B:35:0x0098, B:37:0x00a0, B:39:0x00a6, B:42:0x00b7, B:44:0x00d1, B:46:0x00de, B:45:0x00d8, B:41:0x00b1, B:26:0x0070, B:28:0x0076, B:30:0x0084, B:31:0x0088, B:47:0x00f6), top: B:52:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8 A[Catch: all -> 0x00f9, TryCatch #0 {all -> 0x00f9, blocks: (B:6:0x0012, B:9:0x0020, B:10:0x0034, B:12:0x003a, B:16:0x004d, B:18:0x0057, B:21:0x0062, B:23:0x0068, B:33:0x008e, B:35:0x0098, B:37:0x00a0, B:39:0x00a6, B:42:0x00b7, B:44:0x00d1, B:46:0x00de, B:45:0x00d8, B:41:0x00b1, B:26:0x0070, B:28:0x0076, B:30:0x0084, B:31:0x0088, B:47:0x00f6), top: B:52:0x0012 }] */
    public final void c1(EpisodeEntity episodeEntity) {
        Object next;
        int i2;
        int iA;
        PlayletEntity playletEntity;
        String book_id;
        oq7 oq7Var = getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        if (episodeEntity != null) {
            try {
                if (com.newleaf.app.android.victor.manager.k.k.r().getSubscribed_toast_switch()) {
                    h mViewModel = getMViewModel();
                    String chapter_id = episodeEntity.getChapter_id();
                    mViewModel.getClass();
                    chapter_id.getClass();
                    Iterator it = mViewModel.t.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.b(((CatalogBean) next).getChapter_id(), chapter_id));
                    CatalogBean catalogBean = (CatalogBean) next;
                    if (xxa.a.p0()) {
                        AppConfig appConfig = AppConfig.INSTANCE;
                        if (!appConfig.isShowVipFreeToast() && catalogBean != null && catalogBean.getVip_free() == 1 && catalogBean.getVip_early_access() != 1) {
                            Context context = getContext();
                            if (catalogBean.getVip_early_access() == 1) {
                                playletEntity = getMViewModel().E;
                                if (playletEntity != null) {
                                    appConfig.getHasShowedVipToastBookList().add(book_id);
                                }
                                i2 = R.string.vip_sneak_peek_toast;
                            } else {
                                appConfig.setShowVipFreeToast(true);
                                i2 = R.string.vipwatching_toast;
                            }
                            String string = context.getString(i2);
                            string.getClass();
                            Context context2 = getContext();
                            context2.getClass();
                            Activity activity = (Activity) context2;
                            if (getMViewModel().b0()) {
                                iA = z69.a(60.0f);
                            } else {
                                iA = z69.a(104.0f);
                            }
                            rea.e(activity, R.layout.toast_vip_free_watch_layout, 48, iA, new qf(string, 11));
                            lt8.a.c1("chap_play_scene", "player", string);
                        } else if (catalogBean != null && catalogBean.getVip_early_access() == 1) {
                            List<String> hasShowedVipToastBookList = appConfig.getHasShowedVipToastBookList();
                            PlayletEntity playletEntity2 = getMViewModel().E;
                            if (!CollectionsKt.H(hasShowedVipToastBookList, playletEntity2 != null ? playletEntity2.getBook_id() : null)) {
                                Context context3 = getContext();
                                if (catalogBean.getVip_early_access() == 1) {
                                    playletEntity = getMViewModel().E;
                                    if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                                        appConfig.getHasShowedVipToastBookList().add(book_id);
                                    }
                                    i2 = R.string.vip_sneak_peek_toast;
                                } else {
                                    appConfig.setShowVipFreeToast(true);
                                    i2 = R.string.vipwatching_toast;
                                }
                                String string2 = context3.getString(i2);
                                string2.getClass();
                                Context context4 = getContext();
                                context4.getClass();
                                Activity activity2 = (Activity) context4;
                                if (getMViewModel().b0()) {
                                    iA = z69.a(60.0f);
                                } else {
                                    iA = z69.a(104.0f);
                                }
                                rea.e(activity2, R.layout.toast_vip_free_watch_layout, 48, iA, new qf(string2, 11));
                                lt8.a.c1("chap_play_scene", "player", string2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                Unit unit = Unit.a;
                return;
            }
        }
        Unit unit2 = Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.j = false;
            cVar.d();
        }
        Object tag = getMBinding().z.getTag(R.id.pip_listen_layout_change);
        if (tag instanceof View.OnLayoutChangeListener) {
            getMBinding().z.removeOnLayoutChangeListener((View.OnLayoutChangeListener) tag);
            getMBinding().z.setTag(R.id.pip_listen_layout_change, null);
        }
        X0("", false);
        this.R.k();
        int i2 = hw7.$EnumSwitchMapping$0[getMViewModel().w1.l.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                Context context = getContext();
                if (context instanceof EpisodePlayerActivity) {
                    ki1.C(androidx.lifecycle.b.a((ds5) context), null, null, new PlayerContainerView2$exitPictureInPictureMode$1(context, this, null), 3);
                }
            } else if (i2 == 4) {
                RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
                recyclerViewAtPlayer.getClass();
                k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
                if (k5bVarM != null) {
                    dz7 dz7Var = k5bVarM.l;
                    dz7Var.C.i();
                    dz7Var.w.setVisibility(8);
                }
            } else if (i2 != 5) {
                l2c.g();
                return;
            } else {
                Context context2 = getContext();
                if (context2 instanceof EpisodePlayerActivity) {
                    ((wu7) ((EpisodePlayerActivity) context2).C()).q.i();
                }
            }
        }
        getMViewModel().w1.f(PipManager$Status.NONE);
        if (this.isUserPause) {
            tp4.D(this.R, false, true, 4);
        }
        if (this.J == 1) {
            RecyclerViewAtPlayer recyclerViewAtPlayer2 = getMBinding().w;
            recyclerViewAtPlayer2.getClass();
            k5b k5bVarM2 = tv.m(recyclerViewAtPlayer2, this.mCurrentPosition);
            if (k5bVarM2 != null) {
                k5bVarM2.B();
            }
        }
        if (getMViewModel().g1 == 0) {
            this.actionHandler.sendEmptyMessageDelayed(1027, 1000L);
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        EpisodeEntity episodeEntity = getMViewModel().F;
        String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
        Lazy lazy = qy9.a;
        String str = book_id == null ? "" : book_id;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        cVar2.z0(episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0, (int) (getVideoPositionTime() / 1000.0f), "full_screen", str, String.valueOf(getMViewModel().u1));
    }

    public final void d1(boolean z) {
        if (z) {
            e1(this, getMViewModel().D, 2);
        } else {
            EpisodeEntity episodeEntity = getMViewModel().F;
            e1(this, episodeEntity != null ? episodeEntity.getStartPlayDuration() : 0L, 2);
            getMViewModel().D = 0L;
        }
        getMViewModel().y = false;
    }

    public final void e0(RecommendBook recommendBook, String str, int i2, RecommendData recommendData) {
        f1(false, true);
        if (recommendBook.getBook_type() == 2) {
            Context context = getContext();
            context.getClass();
            com.newleaf.app.android.victor.common.a.f(context, recommendBook.getBook_id(), recommendBook.getBook_type(), null, Long.valueOf(recommendBook.getStartSeekPosition()), "player", false, i2, str, recommendBook.getStart_play(), null, recommendData, recommendBook.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536844608);
            Context context2 = getContext();
            context2.getClass();
            ((Activity) context2).finish();
            return;
        }
        h mViewModel = getMViewModel();
        PlayletEntity playletEntity = getMViewModel().E;
        mViewModel.V1 = playletEntity != null ? playletEntity.getBook_id() : null;
        h mViewModel2 = getMViewModel();
        mViewModel2.getClass();
        str.getClass();
        mViewModel2.R0 = str;
        LiveEventBus.get("book_select").post(recommendBook);
        getMViewModel().I = i2;
        getMViewModel().v1.m = getMViewModel().I;
    }

    public final void f0() {
        if (xxa.a.p0()) {
            return;
        }
        getMViewModel().e1 = 2;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        com.newleaf.app.android.victor.util.g.q0(getMViewModel().e1);
        Integer num = getMViewModel().W0;
        if (num != null && num.intValue() == 1080) {
            this.I = 2;
            h1(getMViewModel().O());
            getMViewModel().W0 = 0;
        }
    }

    public final void f1(boolean z, boolean z2) {
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
        long j = getMViewModel().u1;
        PlayletEntity playletEntity = getMViewModel().E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        EpisodeEntity episodeEntity = getMViewModel().F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        rv.S("PlayCommon", "stopPlay b sessionId=" + j + ",bId=" + book_id + ",oId=" + chapter_id + ",playState=" + getMViewModel().z);
        getMViewModel().b1 = false;
        if (getMViewModel().z == 10 || getMViewModel().z == 9) {
            rv.C("PlayCommon", "stopPlay trigger already stop sessionId=" + getMViewModel().u1);
            return;
        }
        if (getMViewModel().z != -1) {
            if (this.R.c() != 0) {
                ei1 ei1Var = getMViewModel().G1;
                EpisodeEntity episodeEntity2 = getMViewModel().F;
                String entityUUID = episodeEntity2 != null ? episodeEntity2.getEntityUUID() : null;
                synchronized (ei1Var.a) {
                    try {
                        AliPlayer aliPlayer = (AliPlayer) ei1Var.a.get(entityUUID);
                        if (aliPlayer != null) {
                            aliPlayer.setUserData(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            rv.S("PlayCommon", "stopPlay su");
        }
        try {
            if (z2) {
                if (z) {
                    G0(getMViewModel().F, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                } else {
                    G0(getMViewModel().F, "other");
                }
            }
            if (getMViewModel().F == null) {
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.isUserAlreadyExecutorStart = false;
        this.isUserPause = false;
        getMViewModel().p1 = false;
    }

    public final void g0() {
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (k5bVarM != null) {
            k5bVarM.l.C.f();
        }
    }

    public final void g1() {
        if (this.J == 0) {
            rv.S("PlayCommon", "use older strategy");
            this.R.getClass();
        } else {
            rv.S("PlayCommon", "use new strategy");
            this.R.getClass();
        }
    }

    @NotNull
    public final fw7 getActionHandler() {
        return this.actionHandler;
    }

    @Override // defpackage.rp4
    /* JADX INFO: renamed from: getCurrentPosition, reason: from getter */
    public int getMCurrentPosition() {
        return this.mCurrentPosition;
    }

    @Override // defpackage.rp4
    @Nullable
    /* JADX INFO: renamed from: getEarnRewardDialog, reason: from getter */
    public fea getT() {
        return this.t;
    }

    @Override // defpackage.rp4
    @Nullable
    public com.facebook.v getFacebookLoginCallback() {
        return null;
    }

    @Nullable
    public final View getHdExperienceIDLayout() {
        return this.hdExperienceIDLayout;
    }

    @Override // defpackage.rp4
    @Nullable
    /* JADX INFO: renamed from: getImaManager, reason: from getter */
    public go4 getN() {
        return this.N;
    }

    @Nullable
    public final View getImaPlayLayout() {
        return this.imaPlayLayout;
    }

    @Override // defpackage.rp4
    /* JADX INFO: renamed from: getInitDataStatus, reason: from getter */
    public boolean getA() {
        return this.a;
    }

    public final int getMCurrentPosition() {
        return this.mCurrentPosition;
    }

    @NotNull
    public final h getMViewModel() {
        h hVar = this.mViewModel;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.h("mViewModel");
        throw null;
    }

    @NotNull
    public com.newleaf.app.android.victor.notice.c getNSubscribeManager() {
        return getNoticeSubscribeManager();
    }

    public final boolean getNeedShowCatalogDialog() {
        return this.needShowCatalogDialog;
    }

    @Override // defpackage.rp4
    @NotNull
    /* JADX INFO: renamed from: getPlayControl, reason: from getter */
    public tp4 getR() {
        return this.R;
    }

    @Override // defpackage.rp4
    @Nullable
    /* JADX INFO: renamed from: getPlayProperty, reason: from getter */
    public oq8 getT() {
        return this.T;
    }

    @NotNull
    public final d getPlayerContainerHelper() {
        return (d) this.playerContainerHelper.getValue();
    }

    @NotNull
    public final PagerLayoutWithCacheManager getPlayerLayoutManager() {
        return this.playerLayoutManager;
    }

    @Override // defpackage.rp4
    @NotNull
    public RecyclerView getPlayerListView() {
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        return recyclerViewAtPlayer;
    }

    @Override // defpackage.rp4
    public long getPlayerPositionTime() {
        Long l = (Long) getMViewModel().o.getValue();
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Nullable
    public final View getRecommendBookLayout() {
        return this.recommendBookLayout;
    }

    @Override // defpackage.rp4
    @Nullable
    public ExitRecommendDialog<?> getRecommendFragment() {
        return this.g;
    }

    @Nullable
    public final View getRemindLayout() {
        return this.remindLayout;
    }

    @Override // defpackage.rp4
    @NotNull
    public String getReportVideoRealQuality() {
        oq8 oq8Var = this.T;
        Integer numValueOf = oq8Var != null ? Integer.valueOf(oq8Var.k) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            return String.valueOf(numValueOf);
        }
        oq8 oq8Var2 = this.T;
        return String.valueOf(oq8Var2 != null ? Integer.valueOf(oq8Var2.l) : null);
    }

    @Nullable
    public final View getSpeedPlayerLayout() {
        return this.speedPlayerLayout;
    }

    @Override // defpackage.rp4
    /* JADX INFO: renamed from: getUserPauseStatus, reason: from getter */
    public boolean getIsUserPause() {
        return this.isUserPause;
    }

    @Override // defpackage.rp4
    @NotNull
    public Pair<Integer, Integer> getVideoDimensions() {
        oq8 oq8Var = this.T;
        Integer numValueOf = Integer.valueOf(oq8Var != null ? oq8Var.c : 0);
        oq8 oq8Var2 = this.T;
        return new Pair<>(numValueOf, Integer.valueOf(oq8Var2 != null ? oq8Var2.d : 0));
    }

    @Override // defpackage.rp4
    @NotNull
    public h getViewModel() {
        return getMViewModel();
    }

    @Override // defpackage.rp4
    /* JADX INFO: renamed from: getViewStrategy, reason: from getter */
    public int getJ() {
        return this.J;
    }

    @Override // defpackage.rp4
    @NotNull
    public Boolean getVipSubscribeDialogStatus() {
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        boolean z = false;
        if (aVar != null) {
            SubscribeVipDialog subscribeVipDialog = aVar.f2200i;
            if (subscribeVipDialog == null) {
                subscribeVipDialog = null;
            }
            if ((subscribeVipDialog != null && subscribeVipDialog.d) || aVar.f2199h) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.rp4
    @Nullable
    /* JADX INFO: renamed from: getVoteDialog, reason: from getter */
    public EpisodeVoteDialog getU() {
        return this.u;
    }

    public final boolean getVoteEntranceLongShow() {
        if (xxa.a.s() != 1 || this.mViewModel == null) {
            return false;
        }
        PlayletEntity playletEntity = getMViewModel().E;
        return (playletEntity != null ? playletEntity.getVote_entrance() : null) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(h hVar, int i2) {
        lk6 lk6VarD = mb1.d("player_container_init", new ub1("PlayerContainerView2", 0 == true ? 1 : 0, "initData", ApmScene.PLAYER));
        try {
            this.a = true;
            setMViewModel(hVar);
            this.mCurrentPosition = i2;
            if (i2 >= hVar.P().size()) {
                this.mCurrentPosition = 0;
            }
            getMViewModel().y0((EpisodeEntity) getMViewModel().P().get(this.mCurrentPosition));
            getOpeningAnimInterceptor().g();
            h mViewModel = getMViewModel();
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            int iK = com.newleaf.app.android.victor.util.g.k();
            mViewModel.e1 = iK;
            mViewModel.f1 = iK == 0;
            int i3 = 2;
            mViewModel.g1 = iK == 2 ? 1 : -1;
            getMViewModel().u(this.mCurrentPosition, getMViewModel().F, true);
            n0();
            this.R.F();
            l0();
            Context context = getContext();
            context.getClass();
            Context context2 = getContext();
            context2.getClass();
            x20.I(context, ((AppCompatActivity) context2).getLifecycle(), new cw7(this, i3));
            getMViewModel().v1.getClass();
            getMViewModel().v1.l = true;
            getMViewModel().v1.m = getMViewModel().I;
            rv.S("PlayCommon", "InitData");
            Unit unit = Unit.a;
        } finally {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        }
    }

    public final void h1(int i2) {
        Object next;
        Iterator it = getMViewModel().U0.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Number) ((Map.Entry) next).getValue()).intValue() != i2);
        Map.Entry entry = (Map.Entry) next;
        Integer num = entry != null ? (Integer) entry.getKey() : null;
        if (num == null) {
            rv.C("PlayCommon", "User select resolution fail");
            return;
        }
        oq8 oq8Var = this.T;
        rv.S("PlayCommon", "switchVideoQualityDeal wanted changeTo=" + i2 + "," + num + "," + (oq8Var != null ? Integer.valueOf(oq8Var.c) : null));
        this.R.H(num.intValue());
    }

    public final void i0(boolean z) {
        ViewGroup linearLayout;
        if (xxa.a.p0()) {
            d1(z);
            return;
        }
        if (this.P) {
            if (this.Q) {
                return;
            }
            k0(z);
            return;
        }
        int i2 = 1;
        this.P = true;
        if (getMViewModel().o0()) {
            oq7 oq7Var = getMViewModel().w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (!oq7Var.e(null)) {
                j0();
                Lazy lazy = wo4.r;
                wo4 wo4VarH0 = te6.h0();
                Context context = getMBinding().d.getContext();
                context.getClass();
                View view = this.imaPlayLayout;
                if (view == null || (linearLayout = (ViewGroup) view.findViewById(R.id.ima_player_container)) == null) {
                    linearLayout = new LinearLayout(getMBinding().d.getContext());
                }
                EpisodeEntity episodeEntity = getMViewModel().F;
                String str = getMViewModel().R0;
                iw7 iw7Var = new iw7(this, z);
                jo4 jo4Var = wo4VarH0.q;
                ph6 ph6Var = this.k0;
                ph6Var.getClass();
                str.getClass();
                wo4VarH0.e = linearLayout;
                wo4VarH0.f = ph6Var;
                wo4VarH0.g = iw7Var;
                wo4VarH0.m = episodeEntity;
                wo4VarH0.n = str;
                ConstraintLayout constraintLayout = wo4VarH0.d;
                if ((constraintLayout != null ? constraintLayout.getParent() : null) != null) {
                    ConstraintLayout constraintLayout2 = wo4VarH0.d;
                    ViewParent parent = constraintLayout2 != null ? constraintLayout2.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(wo4VarH0.d);
                    }
                }
                ConstraintLayout constraintLayout3 = wo4VarH0.d;
                if (constraintLayout3 != null) {
                    if (constraintLayout3.getContext() instanceof MutableContextWrapper) {
                        Context context2 = constraintLayout3.getContext();
                        context2.getClass();
                        ((MutableContextWrapper) context2).setBaseContext(context);
                    }
                    ViewGroup viewGroup2 = wo4VarH0.e;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(constraintLayout3, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
                MediaPlayer mediaPlayer = new MediaPlayer();
                TextureView textureView = new TextureView(context);
                wo4VarH0.f4506h = textureView;
                textureView.setSurfaceTextureListener(new si(wo4VarH0, 4));
                mediaPlayer.setOnVideoSizeChangedListener(new do4(wo4VarH0, i2));
                jo4Var.f3738h = mediaPlayer;
                jo4Var.j = linearLayout;
                jo4Var.z0();
                wo4VarH0.f4507i = mediaPlayer;
                jo4Var.B = episodeEntity;
                to4 to4Var = wo4VarH0.j;
                if (to4Var != null) {
                    to4Var.m = episodeEntity;
                }
                jo4Var.C = str;
                if (to4Var != null) {
                    to4Var.n = str;
                }
                if (to4Var != null) {
                    to4Var.a = ph6Var;
                    AdsRequest adsRequest = to4Var.j;
                    if (adsRequest != null) {
                        adsRequest.setContentProgressProvider(ph6Var);
                    }
                }
                oya oyaVar = wg.c;
                xw5 xw5Var = oyaVar.h().b;
                if (xw5Var == null || !xw5Var.isShowing()) {
                    this.actionHandler.removeMessages(1021);
                    wg wgVarH = oyaVar.h();
                    Context context3 = getContext();
                    context3.getClass();
                    wgVarH.a((Activity) context3, "chap_play_scene", "player", true, new r97(13), new r97(14));
                    getMViewModel().v1.n(PlayBackStatistics$PopupTypes.POPUP_PRE_IMA_AD);
                    return;
                }
                return;
            }
        }
        k0(z);
        Lazy lazy2 = wo4.r;
        wo4 wo4VarH1 = te6.h0();
        Context context4 = getMBinding().d.getContext();
        context4.getClass();
        wo4.h(wo4VarH1, context4, getMViewModel().F, getMViewModel().R0, 2);
    }

    public final void i1(String str, boolean z) {
        String book_id;
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = EmptyList.INSTANCE;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            qc9.a.g((String) it.next(), z);
        }
        PlayletEntity playletEntity = getMViewModel().E;
        if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null || book_id.length() == 0 || listSplit$default.isEmpty()) {
            return;
        }
        List list = listSplit$default;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.b((String) it2.next(), book_id)) {
                SerialBeforeCompleteView serialBeforeCompleteView = this.q;
                if (serialBeforeCompleteView != null && serialBeforeCompleteView.d != z) {
                    serialBeforeCompleteView.d = z;
                    serialBeforeCompleteView.g(true);
                }
                if (playletEntity.is_collect() == z) {
                    this.R.g();
                    return;
                }
                playletEntity.set_collect(z ? 1 : 0);
                int collect_count = playletEntity.getCollect_count() + (z ? 1 : -1);
                playletEntity.setCollect_count(collect_count >= 0 ? collect_count : 0);
                this.R.g();
                return;
            }
        }
    }

    public final void j0() {
        ViewGroup viewGroup;
        View view;
        View viewFindViewById;
        if (this.imaPlayLayout == null) {
            ViewStub viewStub = (ViewStub) getMBinding().q.a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.imaPlayLayout = viewInflate;
            if (viewInflate != null) {
                viewInflate.setVisibility(8);
            }
            com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
            if (cVar != null) {
                cVar.d();
            }
            View view2 = this.imaPlayLayout;
            int i2 = 1;
            if (view2 != null) {
                view2.setOnTouchListener(new bw7(this, 1));
            }
            View view3 = this.imaPlayLayout;
            goa.n(new cw7(this, i2), view3 != null ? view3.findViewById(R.id.vip_subscribe) : null);
            if (getMViewModel().F1 == 2 && (view = this.imaPlayLayout) != null && (viewFindViewById = view.findViewById(R.id.vip_subscribe)) != null) {
                u8b.a(viewFindViewById, Integer.valueOf(goa.e(343.0f)), Integer.valueOf(goa.e(40.0f)));
            }
        }
        View view4 = this.imaPlayLayout;
        if (view4 == null || (viewGroup = (ViewGroup) view4.findViewById(R.id.ima_player_container)) == null) {
            return;
        }
        viewGroup.removeAllViews();
    }

    public final void j1() {
        String chapter_id;
        try {
            h mViewModel = getMViewModel();
            EpisodeEntity episodeEntity = getMViewModel().F;
            if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
                chapter_id = "";
            }
            String str = chapter_id;
            Integer num = (Integer) getMViewModel().x.getValue();
            h.i0(mViewModel, null, str, 1, num != null ? num.intValue() : 0, null, 497);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void k0(boolean z) {
        ViewGroup linearLayout;
        Context context = getContext();
        context.getClass();
        if (!((CommonActivity) context).x) {
            oq7 oq7Var = getMViewModel().w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (oq7Var.e(null)) {
                if (!this.isUserPause) {
                    d1(z);
                }
            }
        } else if (!this.isUserPause) {
            d1(z);
        }
        this.O = false;
        if (xxa.a.p0()) {
            go4 go4Var = this.N;
            if (go4Var != null) {
                go4Var.a();
                return;
            }
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        EpisodeEntity episodeEntity = getMViewModel().F;
        ?? midRollUrl = episodeEntity != null ? episodeEntity.getMidRollUrl() : 0;
        ref$ObjectRef.element = midRollUrl;
        if (midRollUrl == 0 || midRollUrl.length() == 0) {
            return;
        }
        Lazy lazy = wo4.r;
        wo4 wo4VarH0 = te6.h0();
        String str = (String) ref$ObjectRef.element;
        EpisodeEntity episodeEntity2 = getMViewModel().F;
        long duration = episodeEntity2 != null ? episodeEntity2.getDuration() : 3600L;
        wo4VarH0.getClass();
        ref$ObjectRef.element = wo4.e(duration, str);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        if (this.N == null && ((CharSequence) ref$ObjectRef.element).length() > 0) {
            j0();
            Context context2 = getMBinding().d.getContext();
            context2.getClass();
            View view = this.imaPlayLayout;
            if (view == null || (linearLayout = (ViewGroup) view.findViewById(R.id.ima_player_container)) == null) {
                linearLayout = new LinearLayout(getMBinding().d.getContext());
            }
            this.N = new go4(context2, linearLayout, this.k0, new ah6(6, this, ref$BooleanRef));
        }
        if (this.Q) {
            return;
        }
        this.Q = true;
        j0();
        oya oyaVar = wg.c;
        xw5 xw5Var = oyaVar.h().b;
        if (xw5Var == null || !xw5Var.isShowing()) {
            wg wgVarH = oyaVar.h();
            Context context3 = getContext();
            context3.getClass();
            wgVarH.a((Activity) context3, "chap_play_scene", "player", true, new qv7(2, this, ref$ObjectRef), new tv7(this, 28));
        }
    }

    public final void l0() {
        final int i2 = 5;
        final int i3 = 4;
        if (this.b == null) {
            Context context = getContext();
            context.getClass();
            h mViewModel = getMViewModel();
            PlayStatisticsFloatContainer playStatisticsFloatContainer = getMBinding().D;
            playStatisticsFloatContainer.getClass();
            WatchTaskFloatContainer watchTaskFloatContainer = getMBinding().H;
            watchTaskFloatContainer.getClass();
            this.b = new com.newleaf.app.android.victor.player.statistics.c((AppCompatActivity) context, mViewModel, playStatisticsFloatContainer, watchTaskFloatContainer, new cw7(this, i3), new cw7(this, i2));
        }
        mr6 mr6Var = getMViewModel().U1;
        Context context2 = getContext();
        context2.getClass();
        final int i4 = 15;
        final int i5 = 19;
        mr6Var.observe((AppCompatActivity) context2, new va3(i5, new uv7(this, i4)));
        mr6 mr6Var2 = getMViewModel().t1;
        Context context3 = getContext();
        context3.getClass();
        final int i6 = 18;
        mr6Var2.observe((AppCompatActivity) context3, new va3(i5, new uv7(this, i6)));
        mr6 mr6Var3 = getMViewModel().g;
        Context context4 = getContext();
        context4.getClass();
        mr6Var3.observe((AppCompatActivity) context4, new va3(i5, new uv7(this, 21)));
        mr6 mr6Var4 = getMViewModel().f2257h;
        Context context5 = getContext();
        context5.getClass();
        mr6Var4.observe((AppCompatActivity) context5, new va3(i5, new uv7(this, 22)));
        cp3 cp3Var = getMViewModel().f2258i;
        Context context6 = getContext();
        context6.getClass();
        cp3Var.observe((AppCompatActivity) context6, new va3(i5, new uv7(this, 23)));
        mr6 mr6Var5 = getMViewModel().j;
        Context context7 = getContext();
        context7.getClass();
        mr6Var5.observe((AppCompatActivity) context7, new va3(i5, new uv7(this, 24)));
        mr6 mr6Var6 = getMViewModel().s;
        Context context8 = getContext();
        context8.getClass();
        mr6Var6.observe((AppCompatActivity) context8, new va3(i5, new uv7(this, 25)));
        mr6 mr6Var7 = getMViewModel().j0;
        Context context9 = getContext();
        context9.getClass();
        mr6Var7.observe((AppCompatActivity) context9, new va3(i5, new uv7(this, 26)));
        cp3 cp3Var2 = getMViewModel().l0;
        Context context10 = getContext();
        context10.getClass();
        final int i7 = 11;
        cp3Var2.observe((AppCompatActivity) context10, new va3(i5, new uv7(this, i7)));
        mr6 mr6Var8 = getMViewModel().n0;
        Context context11 = getContext();
        context11.getClass();
        final int i8 = 12;
        mr6Var8.observe((AppCompatActivity) context11, new va3(i5, new uv7(this, i8)));
        mr6 mr6Var9 = getMViewModel().b0;
        Context context12 = getContext();
        context12.getClass();
        final int i9 = 13;
        mr6Var9.observe((AppCompatActivity) context12, new va3(i5, new uv7(this, i9)));
        mr6 mr6Var10 = getMViewModel().b;
        Context context13 = getContext();
        context13.getClass();
        final int i10 = 14;
        mr6Var10.observe((AppCompatActivity) context13, new va3(i5, new uv7(this, i10)));
        Observable observable = LiveEventBus.get("load_next_episode_success", EpisodeEntity.class);
        Context context14 = getContext();
        context14.getClass();
        final int i11 = 0;
        observable.observe((AppCompatActivity) context14, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i12 = i11;
                String str = "";
                Unit unit = null;
                int i13 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i12) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i14 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i15 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i16 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context15 = playerContainerView2.getContext();
                                context15.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context15);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i17 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i18 = PlayerContainerView2.m0;
                        Context context16 = playerContainerView2.getContext();
                        context16.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context16);
                        Context context17 = playerContainerView2.getContext();
                        context17.getClass();
                        xl0.b(xl0Var, context17, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i13), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i19 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context18 = playerContainerView2.getContext();
                        context18.getClass();
                        if (((AppCompatActivity) context18).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i13 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i13, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i13 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i13, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i13 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i13, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Class cls = Integer.TYPE;
        Observable observable2 = LiveEventBus.get("catalogue_select", cls);
        Context context15 = getContext();
        context15.getClass();
        observable2.observe((AppCompatActivity) context15, new f(this, i11));
        Observable<Object> observable3 = LiveEventBus.get("catalogue_data_update");
        Context context16 = getContext();
        context16.getClass();
        final int i12 = 1;
        observable3.observe((AppCompatActivity) context16, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i13 = i12;
                String str = "";
                Unit unit = null;
                int i14 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i13) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i15 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i16 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i17 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context17 = playerContainerView2.getContext();
                                context17.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context17);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i18 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i19 = PlayerContainerView2.m0;
                        Context context18 = playerContainerView2.getContext();
                        context18.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context18);
                        Context context19 = playerContainerView2.getContext();
                        context19.getClass();
                        xl0.b(xl0Var, context19, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i14), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i110 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context110 = playerContainerView2.getContext();
                        context110.getClass();
                        if (((AppCompatActivity) context110).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i14 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i14, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i14 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i14, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i14 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i14, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable4 = LiveEventBus.get("book_select", RecommendBook.class);
        Context context17 = getContext();
        context17.getClass();
        final int i13 = 2;
        observable4.observe((AppCompatActivity) context17, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i14 = i13;
                String str = "";
                Unit unit = null;
                int i15 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i14) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i16 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i17 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i18 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context18 = playerContainerView2.getContext();
                                context18.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context18);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i19 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i110 = PlayerContainerView2.m0;
                        Context context19 = playerContainerView2.getContext();
                        context19.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context19);
                        Context context110 = playerContainerView2.getContext();
                        context110.getClass();
                        xl0.b(xl0Var, context110, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i15), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i111 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        if (((AppCompatActivity) context111).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i15 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i15, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i15 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i15, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i15 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i15, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable5 = LiveEventBus.get("book_switch", SwitchBookBean.class);
        Context context18 = getContext();
        context18.getClass();
        final int i14 = 3;
        observable5.observe((AppCompatActivity) context18, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i15 = i14;
                String str = "";
                Unit unit = null;
                int i16 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i15) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i17 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i18 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i19 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context19 = playerContainerView2.getContext();
                                context19.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context19);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i110 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i111 = PlayerContainerView2.m0;
                        Context context110 = playerContainerView2.getContext();
                        context110.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context110);
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0.b(xl0Var, context111, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i16), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i112 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        if (((AppCompatActivity) context112).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i16 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i16 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i16 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable6 = LiveEventBus.get("load_episode_content_fail", Pair.class);
        Context context19 = getContext();
        context19.getClass();
        observable6.observe((AppCompatActivity) context19, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i15 = i3;
                String str = "";
                Unit unit = null;
                int i16 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i15) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i17 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i18 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i19 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i110 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i111 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i16), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i112 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i16 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i16 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i16 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable7 = LiveEventBus.get("recharge_success");
        Context context20 = getContext();
        context20.getClass();
        observable7.observe((AppCompatActivity) context20, new f(this, i12));
        Observable observable8 = LiveEventBus.get(EventBusConfigKt.EVENT_AD_FREE_STATUS_CHANGED, Boolean.TYPE);
        Context context21 = getContext();
        context21.getClass();
        observable8.observe((AppCompatActivity) context21, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i15 = i2;
                String str = "";
                Unit unit = null;
                int i16 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i15) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i17 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i18 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i19 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i110 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i111 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i16), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i112 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i16 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i16 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i16 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i16, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable9 = LiveEventBus.get("lose_audio_focus");
        Context context22 = getContext();
        context22.getClass();
        final int i15 = 6;
        observable9.observe((AppCompatActivity) context22, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i16 = i15;
                String str = "";
                Unit unit = null;
                int i17 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i16) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i18 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i19 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i110 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i111 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i112 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i17), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i113 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i17 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i17, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i17 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i17, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i17 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i17, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable10 = LiveEventBus.get("close_unlock_ui", cls);
        Context context23 = getContext();
        context23.getClass();
        final int i16 = 7;
        observable10.observe((AppCompatActivity) context23, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i17 = i16;
                String str = "";
                Unit unit = null;
                int i18 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i17) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i19 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i110 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i111 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i112 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i113 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i18), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i114 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i18 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i18, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i18 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i18, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i18 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i18, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable11 = LiveEventBus.get("show_fast_pay_panel");
        Context context24 = getContext();
        context24.getClass();
        final int i17 = 8;
        observable11.observe((AppCompatActivity) context24, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i18 = i17;
                String str = "";
                Unit unit = null;
                int i19 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i18) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i110 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i111 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i112 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i113 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i114 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i19), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i115 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i19 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i19, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i19 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i19, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i19 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i19, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable12 = LiveEventBus.get("show_new_unlock");
        Context context25 = getContext();
        context25.getClass();
        final int i18 = 9;
        observable12.observe((AppCompatActivity) context25, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i19 = i18;
                String str = "";
                Unit unit = null;
                int i110 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i19) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i111 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i113 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i114 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i115 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i110), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i116 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i110 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i110, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i110 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i110, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i110 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i110, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable13 = LiveEventBus.get("hide_new_unlock");
        Context context26 = getContext();
        context26.getClass();
        final int i19 = 10;
        observable13.observe((AppCompatActivity) context26, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i19;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable14 = LiveEventBus.get("unlock_mode_change");
        Context context27 = getContext();
        context27.getClass();
        observable14.observe((AppCompatActivity) context27, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i7;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable15 = LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS_NOT_CALLBACK, android.util.Pair.class);
        Context context28 = getContext();
        context28.getClass();
        observable15.observe((AppCompatActivity) context28, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i8;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable16 = LiveEventBus.get("ad_watch_finish");
        Context context29 = getContext();
        context29.getClass();
        observable16.observe((AppCompatActivity) context29, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i9;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable17 = LiveEventBus.get(EventBusConfigKt.EVENT_SKU_COUNT_DOWN_INVALID, cls);
        Context context30 = getContext();
        context30.getClass();
        observable17.observe((AppCompatActivity) context30, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i10;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable18 = LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class);
        Context context31 = getContext();
        context31.getClass();
        observable18.observe((AppCompatActivity) context31, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i4;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i20 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i22 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i25 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i26 = iFindFirstVisibleItemPosition - 1;
                                    if (i26 >= 0) {
                                        i111 = i26;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i27 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i29 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable19 = LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class);
        Context context32 = getContext();
        context32.getClass();
        final int i20 = 16;
        observable19.observe((AppCompatActivity) context32, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i20;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i21 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i22 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i23 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i26 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i27 = iFindFirstVisibleItemPosition - 1;
                                    if (i27 >= 0) {
                                        i111 = i27;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i28 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i28 >= 0) {
                                        i111 = i28;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i29 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i210 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i210 >= 0) {
                                        i111 = i210;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable20 = LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY, cls);
        Context context33 = getContext();
        context33.getClass();
        final int i21 = 17;
        observable20.observe((AppCompatActivity) context33, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i21;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i22 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i24 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i26 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i27 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i28 = iFindFirstVisibleItemPosition - 1;
                                    if (i28 >= 0) {
                                        i111 = i28;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i29 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i210 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i211 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i211 >= 0) {
                                        i111 = i211;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        mr6 mr6Var11 = getMViewModel().E1;
        Context context34 = getContext();
        context34.getClass();
        mr6Var11.observe((AppCompatActivity) context34, new va3(i5, new uv7(this, i20)));
        Observable<Object> observable21 = LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS);
        Context context35 = getContext();
        context35.getClass();
        observable21.observe((AppCompatActivity) context35, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i6;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i22 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i24 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i26 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i27 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i28 = iFindFirstVisibleItemPosition - 1;
                                    if (i28 >= 0) {
                                        i111 = i28;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i29 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i210 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i211 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i211 >= 0) {
                                        i111 = i211;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable22 = LiveEventBus.get(EventBusConfigKt.EVENT_LOTTERY_DURATION_CARD_PAUSE_SUCCESS);
        Context context36 = getContext();
        context36.getClass();
        observable22.observe((AppCompatActivity) context36, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i5;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i22 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i24 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i26 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i27 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i28 = iFindFirstVisibleItemPosition - 1;
                                    if (i28 >= 0) {
                                        i111 = i28;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i29 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i210 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i211 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i211 >= 0) {
                                        i111 = i211;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        mr6 mr6Var12 = getMViewModel().N1;
        Context context37 = getContext();
        context37.getClass();
        mr6Var12.observe((AppCompatActivity) context37, new va3(i5, new uv7(this, i21)));
        Observable<Object> observable23 = LiveEventBus.get(EventBusConfigKt.EVENT_HIDE_BOOK_VOTE_ENTRANCE);
        Context context38 = getContext();
        context38.getClass();
        final int i22 = 20;
        observable23.observe((AppCompatActivity) context38, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i22;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i23 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i25 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i26 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i27 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i28 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i29 = iFindFirstVisibleItemPosition - 1;
                                    if (i29 >= 0) {
                                        i111 = i29;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i210 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i210 >= 0) {
                                        i111 = i210;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i211 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i212 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i212 >= 0) {
                                        i111 = i212;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable24 = LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_BOOK_VOTE_ENTRANCE, VoteEntrance.class);
        Context context39 = getContext();
        context39.getClass();
        final int i23 = 21;
        observable24.observe((AppCompatActivity) context39, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i23;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i24 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i26 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i27 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i28 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i29 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i210 = iFindFirstVisibleItemPosition - 1;
                                    if (i210 >= 0) {
                                        i111 = i210;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i211 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i211 >= 0) {
                                        i111 = i211;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i212 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i213 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i213 >= 0) {
                                        i111 = i213;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        Observable observable25 = LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_SUCCESS_REFRESH_DATA, cls);
        Context context40 = getContext();
        context40.getClass();
        final int i24 = 22;
        observable25.observe((AppCompatActivity) context40, new jc7(this) { // from class: ew7
            public final /* synthetic */ PlayerContainerView2 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String book_id2;
                boolean z;
                VoteEntrance vote_entrance;
                int i110 = i24;
                String str = "";
                Unit unit = null;
                int i111 = 0;
                PlayerContainerView2 playerContainerView2 = this.b;
                switch (i110) {
                    case 0:
                        PlayerContainerView2.d((EpisodeEntity) obj, playerContainerView2);
                        break;
                    case 1:
                        l lVar = playerContainerView2.d;
                        if (lVar != null) {
                            lVar.b(playerContainerView2.getMViewModel().P(), new fr7(5, playerContainerView2, obj));
                        }
                        break;
                    case 2:
                        RecommendBook recommendBook = (RecommendBook) obj;
                        int i112 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                            str = book_id;
                        }
                        mViewModel2.getClass();
                        mViewModel2.s1 = str;
                        playerContainerView2.getMViewModel().x1 = recommendBook.getReport();
                        rp4.b(playerContainerView2, recommendBook.getBook_id(), recommendBook.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = recommendBook.getStartSeekPosition();
                        break;
                    case 3:
                        SwitchBookBean switchBookBean = (SwitchBookBean) obj;
                        int i113 = PlayerContainerView2.m0;
                        playerContainerView2.M(true);
                        playerContainerView2.f1(false, true);
                        playerContainerView2.getMViewModel().I = switchBookBean.getShelfId();
                        h mViewModel3 = playerContainerView2.getMViewModel();
                        String playTraceId = switchBookBean.getPlayTraceId();
                        mViewModel3.getClass();
                        playTraceId.getClass();
                        mViewModel3.R0 = playTraceId;
                        if (switchBookBean.getShelfId() == 95100) {
                            h mViewModel4 = playerContainerView2.getMViewModel();
                            String book_id3 = switchBookBean.getBook_id();
                            mViewModel4.getClass();
                            book_id3.getClass();
                            mViewModel4.s1 = book_id3;
                        } else {
                            h mViewModel5 = playerContainerView2.getMViewModel();
                            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                            if (episodeEntity != null && (book_id2 = episodeEntity.getBook_id()) != null) {
                                str = book_id2;
                            }
                            mViewModel5.getClass();
                            mViewModel5.s1 = str;
                        }
                        playerContainerView2.getMViewModel().x1 = switchBookBean.getReportInfo();
                        rp4.b(playerContainerView2, switchBookBean.getBook_id(), switchBookBean.getStart_play(), 8);
                        playerContainerView2.getMViewModel().A1 = switchBookBean.getStartSeekPosition();
                        break;
                    case 4:
                        PlayerContainerView2.h(playerContainerView2, (Pair) obj);
                        break;
                    case 5:
                        Boolean bool = (Boolean) obj;
                        int i114 = PlayerContainerView2.m0;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "handleAdFreeBenefitChanged(), isAdFree==>" + zBooleanValue);
                        if (!zBooleanValue) {
                            playerContainerView2.getMViewModel().q0();
                            playerContainerView2.L();
                            break;
                        } else {
                            playerContainerView2.getMViewModel().W().o("ad_free_enabled", false);
                            EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                            if (episodeEntityL != null) {
                                Context context110 = playerContainerView2.getContext();
                                context110.getClass();
                                AppCompatActivity appCompatActivityC = a.c(context110);
                                if (appCompatActivityC != null) {
                                    ki1.C(androidx.lifecycle.b.a(appCompatActivityC), null, null, new PlayerContainerView2$handleAdFreeBenefitChanged$$inlined$withOnResumed$1(appCompatActivityC, null, episodeEntityL, playerContainerView2), 3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        int i115 = PlayerContainerView2.m0;
                        rv.C("PlayCommon", "lose audio focus, pause play");
                        rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.pause", 6);
                        playerContainerView2.R.show();
                        break;
                    case 7:
                        playerContainerView2.R.show();
                        playerContainerView2.R.setEnableHide(false);
                        break;
                    case 8:
                        PlayerContainerView2.u(playerContainerView2);
                        break;
                    case 9:
                        PlayerContainerView2.j(playerContainerView2);
                        break;
                    case 10:
                        PlayerContainerView2.r(playerContainerView2);
                        break;
                    case 11:
                        PlayerContainerView2.v(playerContainerView2);
                        break;
                    case 12:
                        PlayerContainerView2.g(playerContainerView2);
                        break;
                    case 13:
                        int i116 = PlayerContainerView2.m0;
                        Context context111 = playerContainerView2.getContext();
                        context111.getClass();
                        xl0 xl0Var = new xl0((AppCompatActivity) context111);
                        Context context112 = playerContainerView2.getContext();
                        context112.getClass();
                        xl0.b(xl0Var, context112, "play_scene_", playerContainerView2.getMViewModel().l1.getUnlock_flow(), !playerContainerView2.getMViewModel().b0(), null, new yv7(playerContainerView2, i111), 168);
                        break;
                    case 14:
                        Integer num = (Integer) obj;
                        int i117 = PlayerContainerView2.m0;
                        PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                        if (playletEntity2 != null) {
                            h.V(playerContainerView2.getMViewModel(), playletEntity2.getBook_id(), num == null || num.intValue() != -1, null, null, 0, 60);
                        }
                        break;
                    case 15:
                        int i25 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, true);
                        break;
                    case 16:
                        int i26 = PlayerContainerView2.m0;
                        playerContainerView2.i1((String) obj, false);
                        break;
                    case 17:
                        Integer num2 = (Integer) obj;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int i27 = PlayerContainerView2.m0;
                            if (num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        playerContainerView2.B = z;
                        Context context113 = playerContainerView2.getContext();
                        context113.getClass();
                        if (((AppCompatActivity) context113).getLifecycle().b() == Lifecycle$State.RESUMED) {
                            if (num2 == null || num2.intValue() != 1) {
                                if (playerContainerView2.A && !playerContainerView2.isUserPause) {
                                    rp4.c(playerContainerView2, false, null, false, 7);
                                } else if (!playerContainerView2.isUserPause) {
                                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                                    if (episodeEntity2 == null || episodeEntity2.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                                        playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                                    }
                                }
                            } else if (!playerContainerView2.R.isPlaying()) {
                                playerContainerView2.A = false;
                            } else {
                                rp4.a(playerContainerView2, "PlayerContainerView2.resumePausePlayEvent.dialogShow", 6);
                                playerContainerView2.A = true;
                            }
                        }
                        break;
                    case 18:
                        int i28 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().D0();
                        playerContainerView2.getMViewModel().e1 = 0;
                        g gVar = g.a;
                        g.q0(playerContainerView2.getMViewModel().e1);
                        break;
                    case 19:
                        int i29 = PlayerContainerView2.m0;
                        playerContainerView2.getMViewModel().t0();
                        break;
                    case 20:
                        int i210 = PlayerContainerView2.m0;
                        h mViewModel6 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity3 = mViewModel6.E;
                        if (playletEntity3 != null) {
                            playletEntity3.setVote_entrance(null);
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            try {
                                px8 px8Var = Result.Companion;
                                l lVar2 = playerContainerView2.d;
                                if (lVar2 != null) {
                                    int i211 = iFindFirstVisibleItemPosition - 1;
                                    if (i211 >= 0) {
                                        i111 = i211;
                                    }
                                    lVar2.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th);
                                return;
                            }
                            break;
                        }
                        break;
                    case 21:
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = playerContainerView2.playerLayoutManager;
                        int iFindFirstVisibleItemPosition2 = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition2 = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                            try {
                                px8 px8Var3 = Result.Companion;
                                l lVar3 = playerContainerView2.d;
                                if (lVar3 != null) {
                                    int i212 = iFindFirstVisibleItemPosition2 - 1;
                                    if (i212 >= 0) {
                                        i111 = i212;
                                    }
                                    lVar3.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition2 - iFindFirstVisibleItemPosition2) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                js1.u(th2);
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num3 = (Integer) obj;
                        int i213 = PlayerContainerView2.m0;
                        h mViewModel7 = playerContainerView2.getMViewModel();
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = playerContainerView2.playerLayoutManager;
                        PlayletEntity playletEntity4 = mViewModel7.E;
                        if (playletEntity4 != null && (vote_entrance = playletEntity4.getVote_entrance()) != null) {
                            int vote_number = vote_entrance.getVote_number();
                            num3.getClass();
                            vote_entrance.setVote_number(num3.intValue() + vote_number);
                        }
                        int iFindFirstVisibleItemPosition3 = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition3 = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 != -1 && iFindLastVisibleItemPosition3 != -1) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                l lVar4 = playerContainerView2.d;
                                if (lVar4 != null) {
                                    int i214 = iFindFirstVisibleItemPosition3 - 1;
                                    if (i214 >= 0) {
                                        i111 = i214;
                                    }
                                    lVar4.notifyItemRangeChanged(i111, (iFindLastVisibleItemPosition3 - iFindFirstVisibleItemPosition3) + 3, "vote_entrance_is_show");
                                    unit = Unit.a;
                                }
                                Result.m806constructorimpl(unit);
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                js1.u(th3);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        mr6 mr6VarH = getMViewModel().H();
        Context context41 = getContext();
        context41.getClass();
        mr6VarH.observe((AppCompatActivity) context41, new va3(i5, new uv7(this, i5)));
        mr6 mr6VarI = getMViewModel().I();
        Context context42 = getContext();
        context42.getClass();
        mr6VarI.observe((AppCompatActivity) context42, new va3(i5, new uv7(this, i22)));
    }

    public final void m0(int i2) {
        boolean zN;
        Context context = getContext();
        context.getClass();
        int i3 = 0;
        this.d = new l(context, getMViewModel(), this.J, this.j0, i2, new tv7(this, i3), new tv7(this, 3), new tv7(this, 4), new tv7(this, 5), new tv7(this, 6), new tv7(this, 7), new tv7(this, 8), new uv7(this, i3), new tv7(this, 9), new tv7(this, 10), new tv7(this, 1), new tv7(this, 2));
        getMBinding().w.setAdapter(this.d);
        Context context2 = getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity != null) {
            zN = u8b.n(activity);
        } else {
            zN = getMViewModel().F1 == 2;
        }
        l lVar = this.d;
        if (lVar != null) {
            lVar.A = zN;
        }
        if (zN) {
            Q();
        } else {
            R();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.recyclerview.widget.RecyclerView, com.newleaf.app.android.victor.view.RecyclerViewAtPlayer] */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.recyclerview.widget.v, com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager] */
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
    public final void n0() {
        h mViewModel = getMViewModel();
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        mViewModel.F1 = (activity == null || !u8b.n(activity)) ? getContext().getResources().getConfiguration().orientation : 2;
        this.R.setContainerView(this);
        getMBinding().u.setPlayClickListener(new wv7(this, 4));
        this.R.A();
        getMBinding().A.setCloseCallback(new cw7(this, 3));
        getMBinding().w.setHasFixedSize(true);
        getMBinding().w.setItemAnimator(null);
        boolean zB = ox7.b();
        ?? r1 = !zB;
        ?? r3 = this.playerLayoutManager;
        r3.setItemPrefetchEnabled(r1);
        ?? r2 = r1;
        if (r1 < 0) {
            r2 = 0;
        }
        r3.f = r2;
        getMBinding().w.setDrawingCacheEnabled(true);
        getMBinding().w.setDrawingCacheQuality(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        getMBinding().w.setItemViewCacheSize(zB ? 0 : 2);
        if (zB) {
            getMBinding().w.getRecycledViewPool().c(0, 0);
        }
        if (r3.b == null) {
            r3.b = new iw7(this, zB);
        }
        getMBinding().w.setLayoutManager(r3);
        m0(this.mCurrentPosition);
        C0(this.mCurrentPosition);
        g1();
        this.f2248i = new com.newleaf.app.android.victor.player.dialog.a(getContext(), getMViewModel(), getMBinding(), this);
    }

    public final boolean o0() {
        if (getMBinding().u.getVisibility() == 0) {
            return true;
        }
        SerialBeforeCompleteView serialBeforeCompleteView = this.q;
        return serialBeforeCompleteView != null && serialBeforeCompleteView.getVisibility() == 0;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z;
        View view;
        windowInsets.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            windowInsetsOnApplyWindowInsets.getClass();
            dy7 dy7Var = aVar.c;
            if (dy7Var != null) {
                KoLevelTagView koLevelTagView = dy7Var.C;
                pw4 pw4Var = dy7Var.r;
                RelativeLayout relativeLayout = dy7Var.s;
                h hVar = aVar.b;
                if (hVar != null && ((z = aVar.t) || aVar.u || aVar.v)) {
                    if (hVar.F1 != 1) {
                        aVar.t = false;
                        aVar.u = false;
                        aVar.v = false;
                    } else {
                        if (z && pw4Var.q.getVisibility() == 8) {
                            aVar.t = false;
                        }
                        if (aVar.u && koLevelTagView.getVisibility() == 8) {
                            aVar.u = false;
                        }
                        if (aVar.v && (view = aVar.r) != null && view.getVisibility() == 8) {
                            aVar.v = false;
                        }
                        if (aVar.t || aVar.u || aVar.v) {
                            itb itbVar = ktb.h(windowInsetsOnApplyWindowInsets, dy7Var.d).a;
                            int i2 = 2;
                            wy4 wy4VarF = itbVar.f(2);
                            wy4VarF.getClass();
                            if (itbVar.p(2) && wy4VarF.d > 0) {
                                aVar.t = false;
                                aVar.u = false;
                                aVar.v = false;
                                if (pw4Var.q.getVisibility() != 8) {
                                    relativeLayout.post(new hv7(aVar, i2));
                                }
                                if (koLevelTagView.getVisibility() != 8) {
                                    relativeLayout.post(new hv7(aVar, 4));
                                }
                                View view2 = aVar.r;
                                if (view2 != null && view2.getVisibility() != 8) {
                                    relativeLayout.post(new fr7(i2, aVar, view2));
                                }
                            }
                        }
                    }
                }
            }
        }
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Integer numValueOf;
        PlayletEntity playletEntity;
        int screen_mode;
        EpisodeEntity episodeEntity;
        Integer numValueOf2;
        PlayletEntity playletEntity2;
        int screen_mode2;
        boolean z;
        EpisodeEntity episodeEntity2;
        PlayletEntity playletEntity3;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        l lVar;
        int i2;
        super.onConfigurationChanged(configuration);
        int i3 = 0;
        if (configuration == null || configuration.orientation != getMViewModel().F1) {
            oq7 oq7Var = getMViewModel().w1;
            Context context = getContext();
            context.getClass();
            if (oq7Var.e((Activity) context)) {
                PagerLayoutWithCacheManager pagerLayoutWithCacheManager = this.playerLayoutManager;
                iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = pagerLayoutWithCacheManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition != -1) {
                    i2 = iFindFirstVisibleItemPosition - 1;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    lVar.notifyItemRangeChanged(i2, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "orientation_update_ui");
                }
            } else {
                Context context2 = getContext();
                context2.getClass();
                if (!((CommonActivity) context2).x && !getMViewModel().w1.e(null)) {
                    PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = this.playerLayoutManager;
                    iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager2.findFirstVisibleItemPosition();
                    iFindLastVisibleItemPosition = pagerLayoutWithCacheManager2.findLastVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1 && (lVar = this.d) != null) {
                        i2 = iFindFirstVisibleItemPosition - 1;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        lVar.notifyItemRangeChanged(i2, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "orientation_update_ui");
                    }
                } else if (configuration != null) {
                    setScreenOrientation(configuration.orientation);
                }
            }
        } else {
            PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = this.playerLayoutManager;
            iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager3.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = pagerLayoutWithCacheManager3.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1) {
                i2 = iFindFirstVisibleItemPosition - 1;
                if (i2 < 0) {
                    i2 = 0;
                }
                lVar.notifyItemRangeChanged(i2, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 3, "orientation_update_ui");
            }
        }
        getMBinding().A.dispatchConfigurationChanged(configuration);
        this.R.h();
        AppCompatTextView appCompatTextView = getMBinding().y;
        appCompatTextView.getClass();
        if (appCompatTextView.getVisibility() == 0) {
            AppCompatTextView appCompatTextView2 = getMBinding().y;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
            this.actionHandler.removeMessages(1026);
        }
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            dy7 dy7Var = aVar.c;
            h hVar = aVar.b;
            if (dy7Var != null) {
                KoLevelTagView koLevelTagView = dy7Var.C;
                ConstraintLayout constraintLayout = dy7Var.r.q;
                int i4 = 1;
                if (constraintLayout.getVisibility() == 8) {
                    rv.S("PlayView", "[LevelTag] handleNormalLevelTagChanged skip, tag already gone");
                    aVar.t = false;
                } else if (aVar.i()) {
                    Integer numValueOf3 = hVar != null ? Integer.valueOf(hVar.F1) : null;
                    if (hVar == null || (episodeEntity2 = hVar.F) == null) {
                        if (hVar == null || (playletEntity2 = hVar.E) == null) {
                            numValueOf2 = null;
                        } else {
                            screen_mode2 = playletEntity2.getScreen_mode();
                        }
                        rv.S("PlayView", "[LevelTag] handleNormalLevelTagChanged prepare anchor, orientation=" + numValueOf3 + ", screenMode=" + numValueOf2);
                        if (hVar == null && hVar.F1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        aVar.t = z;
                        constraintLayout.setVisibility(4);
                        if (dy7Var != null) {
                            dy7Var.s.post(new hv7(aVar, i3));
                        }
                    } else {
                        screen_mode2 = episodeEntity2.getScreen_mode();
                    }
                    numValueOf2 = Integer.valueOf(screen_mode2);
                    rv.S("PlayView", "[LevelTag] handleNormalLevelTagChanged prepare anchor, orientation=" + numValueOf3 + ", screenMode=" + numValueOf2);
                    if (hVar == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    aVar.t = z;
                    constraintLayout.setVisibility(4);
                    if (dy7Var != null) {
                        dy7Var.s.post(new hv7(aVar, i3));
                    }
                } else {
                    Integer numValueOf4 = hVar != null ? Integer.valueOf(hVar.F1) : null;
                    if (hVar == null || (episodeEntity = hVar.F) == null) {
                        if (hVar == null || (playletEntity = hVar.E) == null) {
                            numValueOf = null;
                        } else {
                            screen_mode = playletEntity.getScreen_mode();
                        }
                        rv.S("PlayView", "[LevelTag] handleNormalLevelTagChanged fallback default, orientation=" + numValueOf4 + ", screenMode=" + numValueOf);
                        aVar.t = false;
                        aVar.g();
                        constraintLayout.setVisibility(0);
                    } else {
                        screen_mode = episodeEntity.getScreen_mode();
                    }
                    numValueOf = Integer.valueOf(screen_mode);
                    rv.S("PlayView", "[LevelTag] handleNormalLevelTagChanged fallback default, orientation=" + numValueOf4 + ", screenMode=" + numValueOf);
                    aVar.t = false;
                    aVar.g();
                    constraintLayout.setVisibility(0);
                }
                if (koLevelTagView.getVisibility() != 8) {
                    aVar.u = configuration != null && configuration.orientation == 1;
                    koLevelTagView.setVisibility(4);
                    if (dy7Var != null) {
                        dy7Var.s.post(new hv7(aVar, 3));
                    }
                } else {
                    aVar.u = false;
                }
                View view = aVar.r;
                if (view == null || view.getVisibility() == 8) {
                    aVar.v = false;
                } else {
                    aVar.v = configuration != null && configuration.orientation == 1;
                    view.setVisibility(4);
                    if (hVar != null && (playletEntity3 = hVar.E) != null && playletEntity3.getScreen_mode() == 1) {
                        aVar.e();
                        view.setVisibility(0);
                    } else if (dy7Var != null) {
                        dy7Var.s.post(new hv7(aVar, i4));
                    }
                }
            }
        }
        com.newleaf.app.android.victor.player.statistics.c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[Catch: Exception -> 0x000b, TryCatch #0 {Exception -> 0x000b, blocks: (B:3:0x0001, B:5:0x0006, B:9:0x000f, B:11:0x0024, B:13:0x0028, B:17:0x002f, B:18:0x0036, B:20:0x003c, B:22:0x0049, B:27:0x0053, B:33:0x0064, B:38:0x006e, B:42:0x0078, B:44:0x007e, B:46:0x0084, B:48:0x009e, B:50:0x00a4, B:54:0x00ab, B:56:0x00b8, B:60:0x00c0, B:62:0x00dd, B:64:0x00e3, B:66:0x00f0, B:68:0x00f4, B:70:0x0104, B:72:0x010a, B:73:0x010e, B:76:0x0123, B:30:0x0059), top: B:80:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    public final boolean p0(EpisodeEntity episodeEntity) {
        PlayInfo playInfo;
        Integer multiBit;
        Object next;
        Integer multiBit2;
        wi wiVar;
        try {
            Map map = rq8.a;
            List listA = rq8.a(episodeEntity != null ? episodeEntity.getPlay_info() : null);
            RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
            recyclerViewAtPlayer.getClass();
            k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
            String str = (k5bVarM == null || (wiVar = k5bVarM.c) == null) ? null : wiVar.f;
            if (listA != null) {
                Iterator it = listA.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    multiBit2 = ((PlayInfo) next).getMultiBit();
                } while ((multiBit2 != null ? multiBit2.intValue() : 0) < 1);
                playInfo = (PlayInfo) next;
                if (playInfo == null) {
                    if (listA != null) {
                        playInfo = (PlayInfo) CollectionsKt.R(0, listA);
                    } else {
                        playInfo = null;
                    }
                }
            } else if (listA != null) {
                playInfo = (PlayInfo) CollectionsKt.R(0, listA);
            } else {
                playInfo = null;
            }
            String playURL = playInfo != null ? playInfo.getPlayURL() : null;
            if (playURL != null && !StringsKt.V(playURL)) {
                String playURL2 = playInfo != null ? playInfo.getPlayURL() : null;
                if (Intrinsics.b(str, playURL2)) {
                    return true;
                }
                rv.C("PlayCommon", "Attention Trigger the source switch");
                aa4 aa4Var = tt8.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                EpisodeEntity episodeEntity2 = getMViewModel().F;
                String t_book_id = episodeEntity2 != null ? episodeEntity2.getT_book_id() : null;
                Lazy lazy = qy9.a;
                String str2 = "";
                if (t_book_id == null) {
                    t_book_id = "";
                }
                linkedHashMap.put("story_id", t_book_id);
                EpisodeEntity episodeEntity3 = getMViewModel().F;
                String chapter_id = episodeEntity3 != null ? episodeEntity3.getChapter_id() : null;
                if (chapter_id != null) {
                    str2 = chapter_id;
                }
                linkedHashMap.put("chapter_id", str2);
                linkedHashMap.put("session_id", Long.valueOf(getMViewModel().u1));
                linkedHashMap.put("old", str);
                int iIntValue = -99;
                linkedHashMap.put("state", Integer.valueOf(k5bVarM != null ? k5bVarM.j() : -99));
                oq8 oq8Var = this.T;
                linkedHashMap.put("ot", Integer.valueOf(oq8Var != null ? oq8Var.f3834i : -99));
                linkedHashMap.put("new", playURL2);
                if (playInfo != null && (multiBit = playInfo.getMultiBit()) != null) {
                    iIntValue = multiBit.intValue();
                }
                linkedHashMap.put("nt", Integer.valueOf(iIntValue));
                linkedHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, "updateContent");
                Unit unit = Unit.a;
                aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
                return false;
            }
            rv.C("PlayCommon", "Attention Trigger the source url is null or blank. " + str);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public final boolean q0() {
        NewPlayerPanelView newPlayerPanelView;
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
        if (getMBinding().A.getVisibility() != 0) {
            if (k5bVarM == null) {
                k5bVarM = null;
            }
            if (k5bVarM == null || (newPlayerPanelView = k5bVarM.o) == null || !goa.k(newPlayerPanelView)) {
                return false;
            }
        }
        return true;
    }

    public final void r0() {
        int iNextIndex;
        List listP = getMViewModel().P();
        ListIterator listIterator = listP.listIterator(listP.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (((EpisodeEntity) listIterator.previous()).getViewType() == 0) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int i2 = this.mCurrentPosition;
        if (i2 != iNextIndex) {
            getMViewModel().j0((i2 - this.k != 1 || i2 <= 0) ? i2 + 1 : i2 - 1, false);
            return;
        }
        int iF = getMViewModel().W().f(this.mCurrentPosition);
        if (iF >= getMViewModel().t.size() - 1) {
            rv.C("PlayCommon", "loadNextEpisode failed in tail catalogSize = " + getMViewModel().t.size() + " position=" + this.mCurrentPosition);
            return;
        }
        CatalogBean catalogBean = (CatalogBean) gf8.z(iF + 1, getMViewModel().t);
        if (catalogBean != null) {
            if (getMBinding().w.getScrollState() != 0 || getMBinding().w.isComputingLayout()) {
                getMBinding().w.post(new fr7(6, this, catalogBean));
            } else {
                getMViewModel().p0(catalogBean, this.mCurrentPosition + 1);
            }
        }
    }

    public final void s0() {
        k5b k5bVarA;
        rv.S("PlayCommon", "nextPreLoadAndPrepare po=" + this.mCurrentPosition + ",ne=" + this.k);
        int i2 = this.k;
        if (i2 != this.mCurrentPosition && i2 != -1) {
            js1.q(i2, "prepare next=", "PlayCommon");
            c0 c0VarFindViewHolderForAdapterPosition = getMBinding().w.findViewHolderForAdapterPosition(this.k);
            l5b l5bVar = c0VarFindViewHolderForAdapterPosition instanceof l5b ? (l5b) c0VarFindViewHolderForAdapterPosition : null;
            if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                ei1 ei1Var = getMViewModel().G1;
                com.newleaf.app.android.victor.player.realPlayer.b bVar = getMViewModel().H1;
                String strH = k5bVarA.h();
                if (strH == null) {
                    strH = "";
                }
                k5bVarA.c("nextHolder.needPrepare", ei1Var, bVar.h(strH), getMViewModel().Z0, getMViewModel().W0, getMViewModel().j1);
            }
        }
        getMViewModel().H1.j(this.mCurrentPosition);
    }

    public final void setActionHandler(@NotNull fw7 fw7Var) {
        fw7Var.getClass();
        this.actionHandler = fw7Var;
    }

    public final void setCompletionState(boolean z) {
        this.isCompletionState = z;
    }

    public final void setHdExperienceIDLayout(@Nullable View view) {
        this.hdExperienceIDLayout = view;
    }

    public final void setImaPlayLayout(@Nullable View view) {
        this.imaPlayLayout = view;
    }

    public final void setMCurrentPosition(int i2) {
        this.mCurrentPosition = i2;
    }

    public final void setMViewModel(@NotNull h hVar) {
        hVar.getClass();
        this.mViewModel = hVar;
    }

    public final void setNeedShowCatalogDialog(boolean z) {
        this.needShowCatalogDialog = z;
    }

    public final void setRecommendBookLayout(@Nullable View view) {
        this.recommendBookLayout = view;
    }

    public final void setRemindLayout(@Nullable View view) {
        this.remindLayout = view;
    }

    public final void setSpeedPlayerLayout(@Nullable View view) {
        this.speedPlayerLayout = view;
    }

    @Override // defpackage.rp4
    public void setSwitchQualityType(int value) {
        this.I = value;
    }

    public final void setUserAlreadyExecutorStart(boolean z) {
        this.isUserAlreadyExecutorStart = z;
    }

    public final void setUserPause(boolean z) {
        this.isUserPause = z;
    }

    @Override // defpackage.rp4
    public void setUserPauseStatus(boolean value) {
        this.isUserPause = value;
    }

    @Override // defpackage.rp4
    public void setViewModel(@NotNull h model) {
        model.getClass();
        setMViewModel(model);
        L();
    }

    @Override // defpackage.rp4
    public void setViewStrategy(int strategy) {
        this.J = strategy;
    }

    public final void t0() {
        getOpeningAnimInterceptor().d();
    }

    public final void u0() {
        getOpeningAnimInterceptor().e();
    }

    public final void v0() {
        getMBinding().A.getClass();
        RecyclerViewAtPlayer recyclerViewAtPlayer = getMBinding().w;
        recyclerViewAtPlayer.getClass();
        tv.m(recyclerViewAtPlayer, this.mCurrentPosition);
    }

    public final void w0() {
        getMViewModel().p1 = false;
        getMBinding().K.a();
        rp4.a(this, "PlayerContainerView2.pausePreviewAndShowUnlock", 4);
        this.R.show();
        Y();
        com.newleaf.app.android.victor.player.dialog.a aVar = this.f2248i;
        if (aVar != null) {
            aVar.f();
        }
        a1();
    }

    public final void x0() {
        if (getMBinding().z.getTag(R.id.pip_listen_layout_change) == null) {
            aw7 aw7Var = new aw7();
            getMBinding().z.addOnLayoutChangeListener(aw7Var);
            getMBinding().z.setTag(R.id.pip_listen_layout_change, aw7Var);
        }
    }

    public final void y0() {
        int i2 = z69.i();
        if (Build.VERSION.SDK_INT <= 35 || i2 < goa.e(600.0f)) {
            this.R.y();
            getMViewModel().G1.a();
            getMViewModel().C();
            getMViewModel().H1.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b A[SYNTHETIC] */
    public final void z0(List list) {
        ArrayList arrayList;
        PlayInfo playInfo;
        Object obj;
        Integer multiBit;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Preload preload = (Preload) it.next();
            int iM = getMViewModel().M(preload.getChapter_id());
            if (iM != -1) {
                PlayInfo playInfoH = getMViewModel().H1.h(preload.getChapter_id());
                PlayInfo playInfoG = getMViewModel().H1.g(iM);
                if (playInfoG != null) {
                    f6c.P(playInfoG, getMViewModel().U());
                    if (playInfoH == null) {
                        getMViewModel().H1.b(preload.getChapter_id(), playInfoG);
                    }
                } else if (playInfoH != null) {
                    f6c.P(playInfoH, getMViewModel().U());
                    getMViewModel().H1.a(iM, playInfoH);
                } else {
                    Map map = rq8.a;
                    List listA = rq8.a(preload.getPlay_info());
                    Object obj2 = null;
                    if (listA != null) {
                        arrayList = new ArrayList();
                        for (Object obj3 : listA) {
                            String playURL = ((PlayInfo) obj3).getPlayURL();
                            if (playURL != null && !StringsKt.V(playURL)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    int i2 = 0;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        do {
                            if (i3 >= size) {
                                obj = null;
                                break;
                            } else {
                                obj = arrayList.get(i3);
                                i3++;
                                multiBit = ((PlayInfo) obj).getMultiBit();
                            }
                        } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
                        playInfo = (PlayInfo) obj;
                        if (playInfo == null) {
                            if (arrayList != null) {
                                playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                            } else {
                                playInfo = null;
                            }
                            if (playInfo == null) {
                                return;
                            }
                        }
                    } else {
                        if (arrayList != null) {
                            playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                        } else {
                            playInfo = null;
                        }
                        if (playInfo == null) {
                            return;
                        }
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        while (i2 < size2) {
                            Object obj4 = arrayList.get(i2);
                            i2++;
                            if (Intrinsics.b(((PlayInfo) obj4).getEncode(), "H264")) {
                                obj2 = obj4;
                                break;
                            }
                        }
                        PlayInfo playInfo2 = (PlayInfo) obj2;
                        if (playInfo2 != null) {
                            playInfo.setBackupInfo(new BackupInfo(playInfo2.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo), f6c.w(playInfo2)}));
                        }
                    }
                    f6c.P(playInfo, getMViewModel().U());
                    getMViewModel().H1.a(iM, playInfo);
                    getMViewModel().H1.b(preload.getChapter_id(), playInfo);
                }
            }
        }
        if (this.R.getAlreadyBusinessCallBack()) {
            getMViewModel().H1.j(this.mCurrentPosition);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PlayerContainerView2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
