package com.newleaf.app.android.victor.hall.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000e\u0012\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000e\u0012\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000e\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010'\u001a\u00020\u0018\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)¢\u0006\u0004\b-\u0010.J\f\u0010`\u001a\b\u0012\u0004\u0012\u00020a0)J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\u001d\u0010i\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eHÆ\u0003J\u001d\u0010j\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000eHÆ\u0003J\u001d\u0010k\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000eHÆ\u0003J\u001d\u0010l\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u000eHÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0018HÆ\u0003J\t\u0010p\u001a\u00020\u0018HÆ\u0003J\t\u0010q\u001a\u00020\u0018HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010 HÆ\u0003J\u001d\u0010v\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000eHÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010|\u001a\u00020\u0018HÆ\u0003J\u0011\u0010}\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)HÆ\u0003J\u0011\u0010~\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)HÆ\u0003J¯\u0003\u0010\u007f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000e2\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000e2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000e2\b\b\u0002\u0010\"\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010'\u001a\u00020\u00182\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)HÆ\u0001J\u0016\u0010\u0080\u0001\u001a\u00020\u00182\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010aHÖ\u0083\u0004J\u000b\u0010\u0082\u0001\u001a\u00020\u0003HÖ\u0081\u0004J\u000b\u0010\u0083\u0001\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00100\"\u0004\b:\u00102R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00100\"\u0004\b<\u00102R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00100\"\u0004\b@\u00102R.\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR.\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010B\"\u0004\bH\u0010DR.\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010DR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010\u0019\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bO\u0010NR\u0011\u0010\u001a\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bP\u0010NR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bQ\u00106R\u0016\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u00100R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0018\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR*\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010BR\u0016\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u00100R\u0018\u0010#\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u00106R\u0018\u0010$\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u00106R\u0018\u0010%\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00106R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u00106R\u0016\u0010'\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010NR\u0019\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010^¨\u0006\u0084\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallBookShelf;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bs_id", "", "tabId", "bookshelf_name", "", "type", "ui_style", "rule_style", "sort", "rank_list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallRankDetail;", "Lkotlin/collections/ArrayList;", "books", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "banners", "Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "app_list", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", "get_free_coupon_days_before", "openSeeAll", "display_play_num", "", "display_episode_num", "display_theme", "banner_md5", "batchId", "rankInfo", "Lcom/newleaf/app/android/victor/hall/bean/HallRankChannelInfo;", "webInfo", "Lcom/newleaf/app/android/victor/hall/bean/HallWebInfo;", "recBooks", "isFinished", "lastBookId", "lastPlayListId", "itemColor", "iconPic", "showWatchProgress", "actor_rank_list", "", "Lcom/newleaf/app/android/victor/hall/bean/HallActorRankBean;", "tagList", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "<init>", "(IILjava/lang/String;IIIILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;IIZZZLjava/lang/String;ILcom/newleaf/app/android/victor/hall/bean/HallRankChannelInfo;Lcom/newleaf/app/android/victor/hall/bean/HallWebInfo;Ljava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getBs_id", "()I", "setBs_id", "(I)V", "getTabId", "setTabId", "getBookshelf_name", "()Ljava/lang/String;", "setBookshelf_name", "(Ljava/lang/String;)V", "getType", "setType", "getUi_style", "setUi_style", "getRule_style", "setRule_style", "getSort", "setSort", "getRank_list", "()Ljava/util/ArrayList;", "setRank_list", "(Ljava/util/ArrayList;)V", "getBooks", "setBooks", "getBanners", "setBanners", "getApp_list", "setApp_list", "getGet_free_coupon_days_before", "getOpenSeeAll", "getDisplay_play_num", "()Z", "getDisplay_episode_num", "getDisplay_theme", "getBanner_md5", "getBatchId", "getRankInfo", "()Lcom/newleaf/app/android/victor/hall/bean/HallRankChannelInfo;", "getWebInfo", "()Lcom/newleaf/app/android/victor/hall/bean/HallWebInfo;", "getRecBooks", "getLastBookId", "getLastPlayListId", "getItemColor", "getIconPic", "getShowWatchProgress", "getActor_rank_list", "()Ljava/util/List;", "getTagList", "rankingItems", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallBookShelf extends BaseBean {

    @Nullable
    private final List<HallActorRankBean> actor_rank_list;

    @Nullable
    private ArrayList<AppInfoBean> app_list;

    @Nullable
    private final String banner_md5;

    @Nullable
    private ArrayList<HallBannerInfo> banners;

    @SerializedName("batch_id")
    private final int batchId;

    @Nullable
    private ArrayList<HallBookBean> books;

    @Nullable
    private String bookshelf_name;
    private int bs_id;
    private final boolean display_episode_num;
    private final boolean display_play_num;
    private final boolean display_theme;
    private final int get_free_coupon_days_before;

    @SerializedName("icon_pic")
    @Nullable
    private final String iconPic;

    @SerializedName("is_finished")
    private final int isFinished;

    @SerializedName("item_color")
    @Nullable
    private final String itemColor;

    @SerializedName("last_book_id")
    @Nullable
    private final String lastBookId;

    @SerializedName("last_playlist_id")
    @Nullable
    private final String lastPlayListId;

    @SerializedName("see_all")
    private final int openSeeAll;

    @SerializedName("double_two_rank_info")
    @Nullable
    private final HallRankChannelInfo rankInfo;

    @Nullable
    private ArrayList<HallRankDetail> rank_list;

    @SerializedName("category_default_rec_books")
    @Nullable
    private final ArrayList<HallBookBean> recBooks;
    private int rule_style;

    @SerializedName("show_watch_progress")
    private final boolean showWatchProgress;
    private int sort;

    @SerializedName("tab_id")
    private int tabId;

    @SerializedName("tag_list")
    @Nullable
    private final List<TagBean> tagList;
    private int type;
    private int ui_style;

    @SerializedName("custom_module_info")
    @Nullable
    private final HallWebInfo webInfo;

    public /* synthetic */ HallBookShelf(int i2, int i3, String str, int i4, int i5, int i6, int i7, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i8, int i9, boolean z, boolean z2, boolean z3, String str2, int i10, HallRankChannelInfo hallRankChannelInfo, HallWebInfo hallWebInfo, ArrayList arrayList5, int i11, String str3, String str4, String str5, String str6, boolean z4, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i12 & 4) != 0 ? "" : str, i4, i5, i6, i7, (i12 & 128) != 0 ? null : arrayList, (i12 & 256) != 0 ? null : arrayList2, (i12 & 512) != 0 ? null : arrayList3, (i12 & 1024) != 0 ? null : arrayList4, (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i8, i9, z, z2, z3, (65536 & i12) != 0 ? "" : str2, (131072 & i12) != 0 ? 0 : i10, (262144 & i12) != 0 ? null : hallRankChannelInfo, (524288 & i12) != 0 ? null : hallWebInfo, (1048576 & i12) != 0 ? null : arrayList5, (2097152 & i12) != 0 ? 0 : i11, (4194304 & i12) != 0 ? "" : str3, (8388608 & i12) != 0 ? "" : str4, (16777216 & i12) != 0 ? "" : str5, (33554432 & i12) != 0 ? "" : str6, (67108864 & i12) != 0 ? false : z4, (134217728 & i12) != 0 ? null : list, (i12 & 268435456) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallBookShelf copy$default(HallBookShelf hallBookShelf, int i2, int i3, String str, int i4, int i5, int i6, int i7, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i8, int i9, boolean z, boolean z2, boolean z3, String str2, int i10, HallRankChannelInfo hallRankChannelInfo, HallWebInfo hallWebInfo, ArrayList arrayList5, int i11, String str3, String str4, String str5, String str6, boolean z4, List list, List list2, int i12, Object obj) {
        List list3;
        List list4;
        int i13 = (i12 & 1) != 0 ? hallBookShelf.bs_id : i2;
        int i14 = (i12 & 2) != 0 ? hallBookShelf.tabId : i3;
        String str7 = (i12 & 4) != 0 ? hallBookShelf.bookshelf_name : str;
        int i15 = (i12 & 8) != 0 ? hallBookShelf.type : i4;
        int i16 = (i12 & 16) != 0 ? hallBookShelf.ui_style : i5;
        int i17 = (i12 & 32) != 0 ? hallBookShelf.rule_style : i6;
        int i18 = (i12 & 64) != 0 ? hallBookShelf.sort : i7;
        ArrayList arrayList6 = (i12 & 128) != 0 ? hallBookShelf.rank_list : arrayList;
        ArrayList arrayList7 = (i12 & 256) != 0 ? hallBookShelf.books : arrayList2;
        ArrayList arrayList8 = (i12 & 512) != 0 ? hallBookShelf.banners : arrayList3;
        ArrayList arrayList9 = (i12 & 1024) != 0 ? hallBookShelf.app_list : arrayList4;
        int i19 = (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? hallBookShelf.get_free_coupon_days_before : i8;
        int i20 = (i12 & 4096) != 0 ? hallBookShelf.openSeeAll : i9;
        boolean z5 = (i12 & 8192) != 0 ? hallBookShelf.display_play_num : z;
        int i21 = i13;
        boolean z6 = (i12 & 16384) != 0 ? hallBookShelf.display_episode_num : z2;
        boolean z7 = (i12 & 32768) != 0 ? hallBookShelf.display_theme : z3;
        String str8 = (i12 & 65536) != 0 ? hallBookShelf.banner_md5 : str2;
        int i22 = (i12 & 131072) != 0 ? hallBookShelf.batchId : i10;
        HallRankChannelInfo hallRankChannelInfo2 = (i12 & 262144) != 0 ? hallBookShelf.rankInfo : hallRankChannelInfo;
        HallWebInfo hallWebInfo2 = (i12 & 524288) != 0 ? hallBookShelf.webInfo : hallWebInfo;
        ArrayList arrayList10 = (i12 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? hallBookShelf.recBooks : arrayList5;
        int i23 = (i12 & 2097152) != 0 ? hallBookShelf.isFinished : i11;
        String str9 = (i12 & 4194304) != 0 ? hallBookShelf.lastBookId : str3;
        String str10 = (i12 & 8388608) != 0 ? hallBookShelf.lastPlayListId : str4;
        String str11 = (i12 & 16777216) != 0 ? hallBookShelf.itemColor : str5;
        String str12 = (i12 & 33554432) != 0 ? hallBookShelf.iconPic : str6;
        boolean z8 = (i12 & 67108864) != 0 ? hallBookShelf.showWatchProgress : z4;
        List list5 = (i12 & 134217728) != 0 ? hallBookShelf.actor_rank_list : list;
        if ((i12 & 268435456) != 0) {
            list4 = list5;
            list3 = hallBookShelf.tagList;
        } else {
            list3 = list2;
            list4 = list5;
        }
        return hallBookShelf.copy(i21, i14, str7, i15, i16, i17, i18, arrayList6, arrayList7, arrayList8, arrayList9, i19, i20, z5, z6, z7, str8, i22, hallRankChannelInfo2, hallWebInfo2, arrayList10, i23, str9, str10, str11, str12, z8, list4, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBs_id() {
        return this.bs_id;
    }

    @Nullable
    public final ArrayList<HallBannerInfo> component10() {
        return this.banners;
    }

    @Nullable
    public final ArrayList<AppInfoBean> component11() {
        return this.app_list;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getGet_free_coupon_days_before() {
        return this.get_free_coupon_days_before;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getOpenSeeAll() {
        return this.openSeeAll;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getDisplay_play_num() {
        return this.display_play_num;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getDisplay_episode_num() {
        return this.display_episode_num;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getDisplay_theme() {
        return this.display_theme;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBanner_md5() {
        return this.banner_md5;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getBatchId() {
        return this.batchId;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final HallRankChannelInfo getRankInfo() {
        return this.rankInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTabId() {
        return this.tabId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final HallWebInfo getWebInfo() {
        return this.webInfo;
    }

    @Nullable
    public final ArrayList<HallBookBean> component21() {
        return this.recBooks;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getLastPlayListId() {
        return this.lastPlayListId;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getItemColor() {
        return this.itemColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getIconPic() {
        return this.iconPic;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getShowWatchProgress() {
        return this.showWatchProgress;
    }

    @Nullable
    public final List<HallActorRankBean> component28() {
        return this.actor_rank_list;
    }

    @Nullable
    public final List<TagBean> component29() {
        return this.tagList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookshelf_name() {
        return this.bookshelf_name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUi_style() {
        return this.ui_style;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRule_style() {
        return this.rule_style;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    @Nullable
    public final ArrayList<HallRankDetail> component8() {
        return this.rank_list;
    }

    @Nullable
    public final ArrayList<HallBookBean> component9() {
        return this.books;
    }

    @NotNull
    public final HallBookShelf copy(int bs_id, int tabId, @Nullable String bookshelf_name, int type, int ui_style, int rule_style, int sort, @Nullable ArrayList<HallRankDetail> rank_list, @Nullable ArrayList<HallBookBean> books, @Nullable ArrayList<HallBannerInfo> banners, @Nullable ArrayList<AppInfoBean> app_list, int get_free_coupon_days_before, int openSeeAll, boolean display_play_num, boolean display_episode_num, boolean display_theme, @Nullable String banner_md5, int batchId, @Nullable HallRankChannelInfo rankInfo, @Nullable HallWebInfo webInfo, @Nullable ArrayList<HallBookBean> recBooks, int isFinished, @Nullable String lastBookId, @Nullable String lastPlayListId, @Nullable String itemColor, @Nullable String iconPic, boolean showWatchProgress, @Nullable List<HallActorRankBean> actor_rank_list, @Nullable List<TagBean> tagList) {
        return new HallBookShelf(bs_id, tabId, bookshelf_name, type, ui_style, rule_style, sort, rank_list, books, banners, app_list, get_free_coupon_days_before, openSeeAll, display_play_num, display_episode_num, display_theme, banner_md5, batchId, rankInfo, webInfo, recBooks, isFinished, lastBookId, lastPlayListId, itemColor, iconPic, showWatchProgress, actor_rank_list, tagList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallBookShelf)) {
            return false;
        }
        HallBookShelf hallBookShelf = (HallBookShelf) other;
        return this.bs_id == hallBookShelf.bs_id && this.tabId == hallBookShelf.tabId && Intrinsics.b(this.bookshelf_name, hallBookShelf.bookshelf_name) && this.type == hallBookShelf.type && this.ui_style == hallBookShelf.ui_style && this.rule_style == hallBookShelf.rule_style && this.sort == hallBookShelf.sort && Intrinsics.b(this.rank_list, hallBookShelf.rank_list) && Intrinsics.b(this.books, hallBookShelf.books) && Intrinsics.b(this.banners, hallBookShelf.banners) && Intrinsics.b(this.app_list, hallBookShelf.app_list) && this.get_free_coupon_days_before == hallBookShelf.get_free_coupon_days_before && this.openSeeAll == hallBookShelf.openSeeAll && this.display_play_num == hallBookShelf.display_play_num && this.display_episode_num == hallBookShelf.display_episode_num && this.display_theme == hallBookShelf.display_theme && Intrinsics.b(this.banner_md5, hallBookShelf.banner_md5) && this.batchId == hallBookShelf.batchId && Intrinsics.b(this.rankInfo, hallBookShelf.rankInfo) && Intrinsics.b(this.webInfo, hallBookShelf.webInfo) && Intrinsics.b(this.recBooks, hallBookShelf.recBooks) && this.isFinished == hallBookShelf.isFinished && Intrinsics.b(this.lastBookId, hallBookShelf.lastBookId) && Intrinsics.b(this.lastPlayListId, hallBookShelf.lastPlayListId) && Intrinsics.b(this.itemColor, hallBookShelf.itemColor) && Intrinsics.b(this.iconPic, hallBookShelf.iconPic) && this.showWatchProgress == hallBookShelf.showWatchProgress && Intrinsics.b(this.actor_rank_list, hallBookShelf.actor_rank_list) && Intrinsics.b(this.tagList, hallBookShelf.tagList);
    }

    @Nullable
    public final List<HallActorRankBean> getActor_rank_list() {
        return this.actor_rank_list;
    }

    @Nullable
    public final ArrayList<AppInfoBean> getApp_list() {
        return this.app_list;
    }

    @Nullable
    public final String getBanner_md5() {
        return this.banner_md5;
    }

    @Nullable
    public final ArrayList<HallBannerInfo> getBanners() {
        return this.banners;
    }

    public final int getBatchId() {
        return this.batchId;
    }

    @Nullable
    public final ArrayList<HallBookBean> getBooks() {
        return this.books;
    }

    @Nullable
    public final String getBookshelf_name() {
        return this.bookshelf_name;
    }

    public final int getBs_id() {
        return this.bs_id;
    }

    public final boolean getDisplay_episode_num() {
        return this.display_episode_num;
    }

    public final boolean getDisplay_play_num() {
        return this.display_play_num;
    }

    public final boolean getDisplay_theme() {
        return this.display_theme;
    }

    public final int getGet_free_coupon_days_before() {
        return this.get_free_coupon_days_before;
    }

    @Nullable
    public final String getIconPic() {
        return this.iconPic;
    }

    @Nullable
    public final String getItemColor() {
        return this.itemColor;
    }

    @Nullable
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    public final String getLastPlayListId() {
        return this.lastPlayListId;
    }

    public final int getOpenSeeAll() {
        return this.openSeeAll;
    }

    @Nullable
    public final HallRankChannelInfo getRankInfo() {
        return this.rankInfo;
    }

    @Nullable
    public final ArrayList<HallRankDetail> getRank_list() {
        return this.rank_list;
    }

    @Nullable
    public final ArrayList<HallBookBean> getRecBooks() {
        return this.recBooks;
    }

    public final int getRule_style() {
        return this.rule_style;
    }

    public final boolean getShowWatchProgress() {
        return this.showWatchProgress;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getTabId() {
        return this.tabId;
    }

    @Nullable
    public final List<TagBean> getTagList() {
        return this.tagList;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUi_style() {
        return this.ui_style;
    }

    @Nullable
    public final HallWebInfo getWebInfo() {
        return this.webInfo;
    }

    public int hashCode() {
        int iD = ij6.d(this.tabId, Integer.hashCode(this.bs_id) * 31, 31);
        String str = this.bookshelf_name;
        int iD2 = ij6.d(this.sort, ij6.d(this.rule_style, ij6.d(this.ui_style, ij6.d(this.type, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
        ArrayList<HallRankDetail> arrayList = this.rank_list;
        int iHashCode = (iD2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<HallBookBean> arrayList2 = this.books;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<HallBannerInfo> arrayList3 = this.banners;
        int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList<AppInfoBean> arrayList4 = this.app_list;
        int iA = qub.a(qub.a(qub.a(ij6.d(this.openSeeAll, ij6.d(this.get_free_coupon_days_before, (iHashCode3 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31, 31), 31), 31, this.display_play_num), 31, this.display_episode_num), 31, this.display_theme);
        String str2 = this.banner_md5;
        int iD3 = ij6.d(this.batchId, (iA + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        HallRankChannelInfo hallRankChannelInfo = this.rankInfo;
        int iHashCode4 = (iD3 + (hallRankChannelInfo == null ? 0 : hallRankChannelInfo.hashCode())) * 31;
        HallWebInfo hallWebInfo = this.webInfo;
        int iHashCode5 = (iHashCode4 + (hallWebInfo == null ? 0 : hallWebInfo.hashCode())) * 31;
        ArrayList<HallBookBean> arrayList5 = this.recBooks;
        int iD4 = ij6.d(this.isFinished, (iHashCode5 + (arrayList5 == null ? 0 : arrayList5.hashCode())) * 31, 31);
        String str3 = this.lastBookId;
        int iHashCode6 = (iD4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastPlayListId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemColor;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconPic;
        int iA2 = qub.a((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.showWatchProgress);
        List<HallActorRankBean> list = this.actor_rank_list;
        int iHashCode9 = (iA2 + (list == null ? 0 : list.hashCode())) * 31;
        List<TagBean> list2 = this.tagList;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public final List<Object> rankingItems() {
        List<HallActorRankBean> list = this.actor_rank_list;
        if (list != null) {
            return list;
        }
        ArrayList<HallBookBean> arrayList = this.books;
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    public final void setApp_list(@Nullable ArrayList<AppInfoBean> arrayList) {
        this.app_list = arrayList;
    }

    public final void setBanners(@Nullable ArrayList<HallBannerInfo> arrayList) {
        this.banners = arrayList;
    }

    public final void setBooks(@Nullable ArrayList<HallBookBean> arrayList) {
        this.books = arrayList;
    }

    public final void setBookshelf_name(@Nullable String str) {
        this.bookshelf_name = str;
    }

    public final void setBs_id(int i2) {
        this.bs_id = i2;
    }

    public final void setRank_list(@Nullable ArrayList<HallRankDetail> arrayList) {
        this.rank_list = arrayList;
    }

    public final void setRule_style(int i2) {
        this.rule_style = i2;
    }

    public final void setSort(int i2) {
        this.sort = i2;
    }

    public final void setTabId(int i2) {
        this.tabId = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setUi_style(int i2) {
        this.ui_style = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.bs_id;
        int i3 = this.tabId;
        String str = this.bookshelf_name;
        int i4 = this.type;
        int i5 = this.ui_style;
        int i6 = this.rule_style;
        int i7 = this.sort;
        ArrayList<HallRankDetail> arrayList = this.rank_list;
        ArrayList<HallBookBean> arrayList2 = this.books;
        ArrayList<HallBannerInfo> arrayList3 = this.banners;
        ArrayList<AppInfoBean> arrayList4 = this.app_list;
        int i8 = this.get_free_coupon_days_before;
        int i9 = this.openSeeAll;
        boolean z = this.display_play_num;
        boolean z2 = this.display_episode_num;
        boolean z3 = this.display_theme;
        String str2 = this.banner_md5;
        int i10 = this.batchId;
        HallRankChannelInfo hallRankChannelInfo = this.rankInfo;
        HallWebInfo hallWebInfo = this.webInfo;
        ArrayList<HallBookBean> arrayList5 = this.recBooks;
        int i11 = this.isFinished;
        String str3 = this.lastBookId;
        String str4 = this.lastPlayListId;
        String str5 = this.itemColor;
        String str6 = this.iconPic;
        boolean z4 = this.showWatchProgress;
        List<HallActorRankBean> list = this.actor_rank_list;
        List<TagBean> list2 = this.tagList;
        StringBuilder sbM = jl5.m(i2, i3, "HallBookShelf(bs_id=", ", tabId=", ", bookshelf_name=");
        yz0.l(i4, str, ", type=", ", ui_style=", sbM);
        dv9.r(i5, i6, ", rule_style=", ", sort=", sbM);
        sbM.append(i7);
        sbM.append(", rank_list=");
        sbM.append(arrayList);
        sbM.append(", books=");
        sbM.append(arrayList2);
        sbM.append(", banners=");
        sbM.append(arrayList3);
        sbM.append(", app_list=");
        sbM.append(arrayList4);
        sbM.append(", get_free_coupon_days_before=");
        sbM.append(i8);
        sbM.append(", openSeeAll=");
        sbM.append(i9);
        sbM.append(", display_play_num=");
        sbM.append(z);
        sbM.append(", display_episode_num=");
        sbM.append(z2);
        sbM.append(", display_theme=");
        sbM.append(z3);
        sbM.append(", banner_md5=");
        yz0.l(i10, str2, ", batchId=", ", rankInfo=", sbM);
        sbM.append(hallRankChannelInfo);
        sbM.append(", webInfo=");
        sbM.append(hallWebInfo);
        sbM.append(", recBooks=");
        sbM.append(arrayList5);
        sbM.append(", isFinished=");
        sbM.append(i11);
        sbM.append(", lastBookId=");
        dv9.x(sbM, str3, ", lastPlayListId=", str4, ", itemColor=");
        dv9.x(sbM, str5, ", iconPic=", str6, ", showWatchProgress=");
        sbM.append(z4);
        sbM.append(", actor_rank_list=");
        sbM.append(list);
        sbM.append(", tagList=");
        return dv9.m(sbM, list2, ")");
    }

    public HallBookShelf(int i2, int i3, @Nullable String str, int i4, int i5, int i6, int i7, @Nullable ArrayList<HallRankDetail> arrayList, @Nullable ArrayList<HallBookBean> arrayList2, @Nullable ArrayList<HallBannerInfo> arrayList3, @Nullable ArrayList<AppInfoBean> arrayList4, int i8, int i9, boolean z, boolean z2, boolean z3, @Nullable String str2, int i10, @Nullable HallRankChannelInfo hallRankChannelInfo, @Nullable HallWebInfo hallWebInfo, @Nullable ArrayList<HallBookBean> arrayList5, int i11, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z4, @Nullable List<HallActorRankBean> list, @Nullable List<TagBean> list2) {
        this.bs_id = i2;
        this.tabId = i3;
        this.bookshelf_name = str;
        this.type = i4;
        this.ui_style = i5;
        this.rule_style = i6;
        this.sort = i7;
        this.rank_list = arrayList;
        this.books = arrayList2;
        this.banners = arrayList3;
        this.app_list = arrayList4;
        this.get_free_coupon_days_before = i8;
        this.openSeeAll = i9;
        this.display_play_num = z;
        this.display_episode_num = z2;
        this.display_theme = z3;
        this.banner_md5 = str2;
        this.batchId = i10;
        this.rankInfo = hallRankChannelInfo;
        this.webInfo = hallWebInfo;
        this.recBooks = arrayList5;
        this.isFinished = i11;
        this.lastBookId = str3;
        this.lastPlayListId = str4;
        this.itemColor = str5;
        this.iconPic = str6;
        this.showWatchProgress = z4;
        this.actor_rank_list = list;
        this.tagList = list2;
    }
}
