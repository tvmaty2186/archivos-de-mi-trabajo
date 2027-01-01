package com.newleaf.app.android.victor.notification;

import com.applovin.sdk.AppLovinEventTypes;
import com.appsflyer.AppsFlyerProperties;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.database.PushConfigRepository;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.cd1;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.qc4;
import defpackage.rv;
import defpackage.v10;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yz0;
import defpackage.zc8;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u0000\n\u0002\bP\b\u0086\b\u0018\u0000 å\u00012\u00020\u0001:\u0002æ\u0001BÏ\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\u0006\u0010\u001f\u001a\u00020\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010(\u001a\u00020\u0006\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010,\u001a\u00020\u0006\u0012\u0006\u0010-\u001a\u00020\u0006\u0012\u0006\u0010.\u001a\u00020\u0006\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0002\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002\u0012\b\u00102\u001a\u0004\u0018\u00010\u0002\u0012\b\u00103\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u00104\u001a\u00020\u0006\u0012\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016\u0012\u0006\u00106\u001a\u00020\u0006\u0012\u0006\u00107\u001a\u00020\u0006\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bA\u0010BJ\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bH\u0010GJ\r\u0010J\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020I¢\u0006\u0004\bL\u0010KJ\r\u0010M\u001a\u00020I¢\u0006\u0004\bM\u0010KJ\r\u0010N\u001a\u00020I¢\u0006\u0004\bN\u0010KJ\r\u0010O\u001a\u00020I¢\u0006\u0004\bO\u0010KJ)\u0010R\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020Q\u0018\u00010\u00162\u0006\u0010P\u001a\u000208¢\u0006\u0004\bR\u0010SJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u0010GJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u0010GJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010GJ\u0010\u0010W\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bY\u0010GJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010GJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b[\u0010GJ\u0010\u0010\\\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\\\u0010XJ\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010GJ\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010GJ\u0010\u0010_\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b_\u0010XJ\u0012\u0010`\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b`\u0010GJ\u0012\u0010a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bc\u0010GJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bd\u0010GJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\be\u0010GJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bf\u0010GJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bg\u0010GJ\u0018\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bh\u0010iJ\u0018\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bj\u0010iJ\u0010\u0010k\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bk\u0010XJ\u0010\u0010l\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bl\u0010XJ\u0012\u0010m\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bo\u0010XJ\u0010\u0010p\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bp\u0010XJ\u0010\u0010q\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bq\u0010XJ\u0012\u0010r\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\br\u0010bJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bs\u0010bJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bt\u0010GJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bu\u0010bJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bv\u0010bJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bw\u0010bJ\u0012\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bx\u0010bJ\u0012\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\by\u0010bJ\u0010\u0010z\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bz\u0010XJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b{\u0010GJ\u0012\u0010|\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b|\u0010GJ\u0012\u0010}\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b}\u0010GJ\u0010\u0010~\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b~\u0010XJ\u0010\u0010\u007f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u007f\u0010XJ\u0012\u0010\u0080\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010XJ\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010GJ\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010GJ\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010GJ\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010GJ\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010GJ\u0012\u0010\u0086\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010XJ\u001a\u0010\u0087\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010iJ\u0012\u0010\u0088\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010XJ\u0012\u0010\u0089\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010XJ\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008c\u0001\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J\u0014\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008d\u0001\u0010GJ\u0014\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008e\u0001\u0010GJ\u0014\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008f\u0001\u0010GJ\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0090\u0001\u0010GJ\u0014\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0091\u0001\u0010GJ\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010GJ¿\u0005\u0010\u0093\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010,\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020\u00062\b\b\u0002\u0010.\u001a\u00020\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u00104\u001a\u00020\u00062\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00162\b\b\u0002\u00106\u001a\u00020\u00062\b\b\u0002\u00107\u001a\u00020\u00062\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\n\b\u0002\u0010:\u001a\u0004\u0018\u0001082\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020\u0002HÖ\u0001¢\u0006\u0005\b\u0095\u0001\u0010GJ\u0012\u0010\u0096\u0001\u001a\u00020\u0006HÖ\u0001¢\u0006\u0005\b\u0096\u0001\u0010XJ\u001f\u0010\u0099\u0001\u001a\u00020I2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001HÖ\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020IH\u0002¢\u0006\u0005\b\u009b\u0001\u0010KJ\u0011\u0010\u009c\u0001\u001a\u00020IH\u0002¢\u0006\u0005\b\u009c\u0001\u0010KJ\u0011\u0010\u009d\u0001\u001a\u00020IH\u0002¢\u0006\u0005\b\u009d\u0001\u0010KR\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010GR\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010\u009e\u0001\u001a\u0005\b \u0001\u0010GR\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010\u009e\u0001\u001a\u0005\b¡\u0001\u0010GR\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010¢\u0001\u001a\u0005\b£\u0001\u0010XR\u001b\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u009e\u0001\u001a\u0005\b¤\u0001\u0010GR\u001b\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\t\u0010\u009e\u0001\u001a\u0005\b¥\u0001\u0010GR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\n\u0010\u009e\u0001\u001a\u0005\b¦\u0001\u0010GR\u001c\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000b\u0010¢\u0001\u001a\u0005\b§\u0001\u0010XR\u001e\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\f\u0010\u009e\u0001\u001a\u0005\b¨\u0001\u0010GR\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\r\u0010\u009e\u0001\u001a\u0005\b©\u0001\u0010GR\u001c\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000e\u0010¢\u0001\u001a\u0005\bª\u0001\u0010XR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000f\u0010\u009e\u0001\u001a\u0005\b«\u0001\u0010GR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0010\u0010¬\u0001\u001a\u0005\b\u00ad\u0001\u0010bR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0011\u0010\u009e\u0001\u001a\u0005\b®\u0001\u0010GR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u009e\u0001\u001a\u0005\b¯\u0001\u0010GR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0013\u0010\u009e\u0001\u001a\u0005\b°\u0001\u0010GR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u009e\u0001\u001a\u0005\b±\u0001\u0010GR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0015\u0010\u009e\u0001\u001a\u0005\b²\u0001\u0010GR$\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0017\u0010³\u0001\u001a\u0005\b´\u0001\u0010iR$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0018\u0010³\u0001\u001a\u0005\bµ\u0001\u0010iR\u001c\u0010\u0019\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0019\u0010¢\u0001\u001a\u0005\b¶\u0001\u0010XR\u001b\u0010\u001a\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u001a\u0010¢\u0001\u001a\u0004\b\u001a\u0010XR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001c\u0010·\u0001\u001a\u0005\b¸\u0001\u0010nR\u001b\u0010\u001d\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u001d\u0010¢\u0001\u001a\u0004\b\u001d\u0010XR\u001c\u0010\u001e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001e\u0010¢\u0001\u001a\u0005\b¹\u0001\u0010XR\u001c\u0010\u001f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010¢\u0001\u001a\u0005\bº\u0001\u0010XR\u001e\u0010 \u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b \u0010¬\u0001\u001a\u0005\b»\u0001\u0010bR\u001e\u0010!\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b!\u0010¬\u0001\u001a\u0005\b¼\u0001\u0010bR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u009e\u0001\u001a\u0005\b½\u0001\u0010GR\u001e\u0010#\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010¬\u0001\u001a\u0005\b¾\u0001\u0010bR\u001e\u0010$\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010¬\u0001\u001a\u0005\b¿\u0001\u0010bR\u001e\u0010%\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b%\u0010¬\u0001\u001a\u0005\bÀ\u0001\u0010bR\u001d\u0010&\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0005\b&\u0010¬\u0001\u001a\u0004\b&\u0010bR\u001e\u0010'\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010¬\u0001\u001a\u0005\bÁ\u0001\u0010bR\u001c\u0010(\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010¢\u0001\u001a\u0005\bÂ\u0001\u0010XR\u001e\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u009e\u0001\u001a\u0005\bÃ\u0001\u0010GR\u001e\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b*\u0010\u009e\u0001\u001a\u0005\bÄ\u0001\u0010GR\u001b\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b+\u0010\u009e\u0001\u001a\u0005\bÅ\u0001\u0010GR\u0019\u0010,\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b,\u0010¢\u0001\u001a\u0005\bÆ\u0001\u0010XR\u0019\u0010-\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b-\u0010¢\u0001\u001a\u0005\bÇ\u0001\u0010XR\u0019\u0010.\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b.\u0010¢\u0001\u001a\u0005\bÈ\u0001\u0010XR\u001e\u0010/\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b/\u0010\u009e\u0001\u001a\u0005\bÉ\u0001\u0010GR\u001e\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b0\u0010\u009e\u0001\u001a\u0005\bÊ\u0001\u0010GR\u001e\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b1\u0010\u009e\u0001\u001a\u0005\bË\u0001\u0010GR\u001e\u00102\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b2\u0010\u009e\u0001\u001a\u0005\bÌ\u0001\u0010GR\u001e\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010\u009e\u0001\u001a\u0005\bÍ\u0001\u0010GR\u001c\u00104\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010¢\u0001\u001a\u0005\bÎ\u0001\u0010XR$\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010³\u0001\u001a\u0005\bÏ\u0001\u0010iR\u001c\u00106\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b6\u0010¢\u0001\u001a\u0005\bÐ\u0001\u0010XR\u001c\u00107\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010¢\u0001\u001a\u0005\bÑ\u0001\u0010XR\u001f\u00109\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b9\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010\u008b\u0001R\u001f\u0010:\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b:\u0010Ò\u0001\u001a\u0006\bÔ\u0001\u0010\u008b\u0001R\u001e\u0010;\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b;\u0010\u009e\u0001\u001a\u0005\bÕ\u0001\u0010GR\u001e\u0010<\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b<\u0010\u009e\u0001\u001a\u0005\bÖ\u0001\u0010GR\u001e\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b=\u0010\u009e\u0001\u001a\u0005\b×\u0001\u0010GR\u001e\u0010>\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b>\u0010\u009e\u0001\u001a\u0005\bØ\u0001\u0010GR\u001e\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b?\u0010\u009e\u0001\u001a\u0005\bÙ\u0001\u0010GR\u001e\u0010@\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b@\u0010\u009e\u0001\u001a\u0005\bÚ\u0001\u0010GR+\u0010Û\u0001\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R(\u0010á\u0001\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010¢\u0001\u001a\u0005\bâ\u0001\u0010X\"\u0006\bã\u0001\u0010ä\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/notification/PushItemBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "id", "title", "content", "", "type", "image", AppsFlyerProperties.CHANNEL, "voiceName", "uiType", "btnContent", "btnContent2", "jumpType", "bookId", "bookType", "chapterId", "url", "activityUrl", "activityVersion", "activityId", "", "effectHours", "effectDay", "maxCount", "isResident", "Lcom/newleaf/app/android/victor/notification/ExtraInfo;", "extraInfo", "isCallType", "intentTheme", "btnNum", "shelfId", "rankingPeriod", "shelfName", "ruleStyle", "rankingRule", "hallChannelId", "isSilent", "backPage", "backChannelId", "hallChannelId2", "backChannelId2", "bookShelfType", AppLovinEventTypes.USER_COMPLETED_LEVEL, "interval", "tag", "reportInfo", "pushFlag", "cacheVersion", "deliveryIntervalStartTime", "deliveryIntervalEndTime", "messageValidityPeriod", "effectMonthDay", "pushTimeType", "deliveryTimingType", "", "pushIndex", "pushTimestamp", "oneTimeDeliveryTime", "traceId", "messageHash", "voteId", "rankId", "playlistId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILcom/newleaf/app/android/victor/notification/ExtraInfo;IIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;IILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "toGzipData", "()[B", "getMessageId", "()Ljava/lang/String;", "getGroupId", "", "checkPushOnlyDate", "()Z", "checkPushTime", "checkCustom", "checkPushExpired", "isV2", "firstLaunchTime", "Lkotlin/Pair;", "startTimeAndTime", "(J)Ljava/util/List;", "component1", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Integer;", "component14", "component15", "component16", "component17", "component18", "component19", "()Ljava/util/List;", "component20", "component21", "component22", "component23", "()Lcom/newleaf/app/android/victor/notification/ExtraInfo;", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "()Ljava/lang/Long;", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILcom/newleaf/app/android/victor/notification/ExtraInfo;IIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;IILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/notification/PushItemBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "checkWatchBook", "isOneTimePush", "isOffLineEnable", "Ljava/lang/String;", "getId", "getTitle", "getContent", "I", "getType", "getImage", "getChannel", "getVoiceName", "getUiType", "getBtnContent", "getBtnContent2", "getJumpType", "getBookId", "Ljava/lang/Integer;", "getBookType", "getChapterId", "getUrl", "getActivityUrl", "getActivityVersion", "getActivityId", "Ljava/util/List;", "getEffectHours", "getEffectDay", "getMaxCount", "Lcom/newleaf/app/android/victor/notification/ExtraInfo;", "getExtraInfo", "getIntentTheme", "getBtnNum", "getShelfId", "getRankingPeriod", "getShelfName", "getRuleStyle", "getRankingRule", "getHallChannelId", "getBackPage", "getBackChannelId", "getHallChannelId2", "getBackChannelId2", "getBookShelfType", "getLevel", "getInterval", "getTag", "getReportInfo", "getPushFlag", "getCacheVersion", "getDeliveryIntervalStartTime", "getDeliveryIntervalEndTime", "getMessageValidityPeriod", "getEffectMonthDay", "getPushTimeType", "getDeliveryTimingType", "Ljava/lang/Long;", "getPushIndex", "getPushTimestamp", "getOneTimeDeliveryTime", "getTraceId", "getMessageHash", "getVoteId", "getRankId", "getPlaylistId", "watchPushBean", "Lcom/newleaf/app/android/victor/notification/PushItemBean;", "getWatchPushBean", "()Lcom/newleaf/app/android/victor/notification/PushItemBean;", "setWatchPushBean", "(Lcom/newleaf/app/android/victor/notification/PushItemBean;)V", "progressValue", "getProgressValue", "setProgressValue", "(I)V", "Companion", "zc8", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PushItemBean extends BaseBean {

    @NotNull
    public static final zc8 Companion = new zc8();
    private static final int ONE_TIME_TYPE = 2;

    @SerializedName("activity_id")
    @Nullable
    private final String activityId;

    @SerializedName("activity_url")
    @Nullable
    private final String activityUrl;

    @SerializedName("version")
    @Nullable
    private final String activityVersion;

    @SerializedName("back_tab_id")
    private final int backChannelId;

    @SerializedName("back_tab_id_2")
    @Nullable
    private final String backChannelId2;

    @SerializedName("back_page")
    @Nullable
    private final Integer backPage;

    @SerializedName("book_id")
    @Nullable
    private final String bookId;

    @Nullable
    private final String bookShelfType;

    @SerializedName("book_type")
    @Nullable
    private final Integer bookType;

    @SerializedName("btn_content")
    @Nullable
    private final String btnContent;

    @SerializedName("btn_content_2")
    @Nullable
    private final String btnContent2;

    @SerializedName("btn_num")
    private final int btnNum;

    @SerializedName("cache_version")
    @Nullable
    private final String cacheVersion;

    @Nullable
    private final String channel;

    @SerializedName("chapter_id")
    @Nullable
    private final String chapterId;

    @Nullable
    private final String content;

    @SerializedName("delivery_interval_end_time")
    @Nullable
    private final String deliveryIntervalEndTime;

    @SerializedName("delivery_interval_start_time")
    @Nullable
    private final String deliveryIntervalStartTime;

    @SerializedName("delivery_timing_type")
    private final int deliveryTimingType;

    @SerializedName("effect_day")
    @Nullable
    private final List<Integer> effectDay;

    @SerializedName("effect_hour")
    @Nullable
    private final List<Integer> effectHours;

    @SerializedName("effect_month_day")
    @Nullable
    private final List<Integer> effectMonthDay;

    @SerializedName("extra_info")
    @Nullable
    private final ExtraInfo extraInfo;

    @SerializedName("tab_id")
    @Nullable
    private final Integer hallChannelId;

    @SerializedName("tab_id_2")
    @Nullable
    private final String hallChannelId2;

    @Nullable
    private final String id;

    @Nullable
    private final String image;

    @SerializedName("intent_theme")
    private final int intentTheme;
    private final int interval;

    @SerializedName("is_call_type")
    private final int isCallType;

    @SerializedName("is_resident")
    private final int isResident;

    @SerializedName("is_silent")
    @Nullable
    private final Integer isSilent;

    @SerializedName("jump_type")
    private final int jumpType;
    private final int level;

    @SerializedName("day_times")
    private final int maxCount;

    @SerializedName("message_hash")
    @Nullable
    private final String messageHash;

    @SerializedName("message_validity_period")
    private final int messageValidityPeriod;

    @SerializedName("one_time_delivery_time")
    @Nullable
    private final String oneTimeDeliveryTime;

    @SerializedName("playlist_id")
    @Nullable
    private final String playlistId;

    @Expose(deserialize = false, serialize = false)
    private int progressValue;

    @SerializedName("push_flag")
    @Nullable
    private final String pushFlag;

    @SerializedName("push_index")
    @Nullable
    private final Long pushIndex;

    @SerializedName("push_time_type")
    private final int pushTimeType;

    @SerializedName("push_timestamp")
    @Nullable
    private final Long pushTimestamp;

    @SerializedName("rank_id")
    @Nullable
    private final String rankId;

    @SerializedName("ranking_period")
    @Nullable
    private final Integer rankingPeriod;

    @SerializedName("ranking_rule")
    @Nullable
    private final Integer rankingRule;

    @SerializedName("report_info")
    @Nullable
    private final String reportInfo;

    @SerializedName("rule_style")
    @Nullable
    private final Integer ruleStyle;

    @SerializedName("bs_id")
    @Nullable
    private final Integer shelfId;

    @SerializedName("bs_name")
    @Nullable
    private final String shelfName;
    private final int tag;

    @Nullable
    private final String title;

    @SerializedName("trace_id")
    @Nullable
    private final String traceId;
    private final int type;

    @SerializedName("ui_type")
    private final int uiType;

    @SerializedName("url")
    @Nullable
    private final String url;

    @SerializedName("voice_name")
    @Nullable
    private final String voiceName;

    @SerializedName("vote_id")
    @Nullable
    private final String voteId;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private PushItemBean watchPushBean;

    public PushItemBean(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i3, @Nullable String str7, @Nullable String str8, int i4, @Nullable String str9, @Nullable Integer num, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable List<Integer> list, @Nullable List<Integer> list2, int i5, int i6, @Nullable ExtraInfo extraInfo, int i7, int i8, int i9, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str15, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8, int i10, @Nullable String str16, @Nullable String str17, @Nullable String str18, int i11, int i12, int i13, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, int i14, @Nullable List<Integer> list3, int i15, int i16, @Nullable Long l, @Nullable Long l2, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29) {
        this.id = str;
        this.title = str2;
        this.content = str3;
        this.type = i2;
        this.image = str4;
        this.channel = str5;
        this.voiceName = str6;
        this.uiType = i3;
        this.btnContent = str7;
        this.btnContent2 = str8;
        this.jumpType = i4;
        this.bookId = str9;
        this.bookType = num;
        this.chapterId = str10;
        this.url = str11;
        this.activityUrl = str12;
        this.activityVersion = str13;
        this.activityId = str14;
        this.effectHours = list;
        this.effectDay = list2;
        this.maxCount = i5;
        this.isResident = i6;
        this.extraInfo = extraInfo;
        this.isCallType = i7;
        this.intentTheme = i8;
        this.btnNum = i9;
        this.shelfId = num2;
        this.rankingPeriod = num3;
        this.shelfName = str15;
        this.ruleStyle = num4;
        this.rankingRule = num5;
        this.hallChannelId = num6;
        this.isSilent = num7;
        this.backPage = num8;
        this.backChannelId = i10;
        this.hallChannelId2 = str16;
        this.backChannelId2 = str17;
        this.bookShelfType = str18;
        this.level = i11;
        this.interval = i12;
        this.tag = i13;
        this.reportInfo = str19;
        this.pushFlag = str20;
        this.cacheVersion = str21;
        this.deliveryIntervalStartTime = str22;
        this.deliveryIntervalEndTime = str23;
        this.messageValidityPeriod = i14;
        this.effectMonthDay = list3;
        this.pushTimeType = i15;
        this.deliveryTimingType = i16;
        this.pushIndex = l;
        this.pushTimestamp = l2;
        this.oneTimeDeliveryTime = str24;
        this.traceId = str25;
        this.messageHash = str26;
        this.voteId = str27;
        this.rankId = str28;
        this.playlistId = str29;
    }

    private final boolean checkWatchBook() {
        boolean z;
        PlayletEntity playletEntity;
        try {
            this.watchPushBean = null;
            List<HistoryBookEntity> historyList = HistoryRepository.INSTANCE.getInstance().getHistoryList();
            List<HistoryBookEntity> list = historyList;
            if (list != null && !list.isEmpty()) {
                HistoryBookEntity historyBookEntity = null;
                int iIntValue = 0;
                for (HistoryBookEntity historyBookEntity2 : historyList) {
                    String chapterIndex = historyBookEntity2.getChapterIndex();
                    chapterIndex.getClass();
                    Integer intOrNull = StringsKt.toIntOrNull(chapterIndex);
                    int chapterCount = historyBookEntity2.getChapterCount();
                    if (intOrNull == null || intOrNull.intValue() != chapterCount || historyBookEntity2.getChapterCount() == 1) {
                        CacheBookRepository companion = CacheBookRepository.INSTANCE.getInstance();
                        String bookId = historyBookEntity2.getBookId();
                        bookId.getClass();
                        if (companion.queryByBookIdCount(bookId) > 0) {
                            String strH = ex0.h(ex0.a + "/" + xxa.a.z() + "/" + historyBookEntity2.getBookId() + ".text");
                            if (strH != null && strH.length() != 0) {
                                try {
                                    playletEntity = (PlayletEntity) qc4.a.fromJson(strH, PlayletEntity.class);
                                } catch (Exception unused) {
                                    playletEntity = null;
                                }
                                if (playletEntity == null) {
                                    continue;
                                } else if (playletEntity.is_preview() != 1) {
                                    if (historyBookEntity2.getChapterCount() == 1) {
                                        if (playletEntity.getCurEpisodeEntity() != null) {
                                            EpisodeEntity curEpisodeEntity = playletEntity.getCurEpisodeEntity();
                                            curEpisodeEntity.getClass();
                                            if (curEpisodeEntity.isComplete()) {
                                                continue;
                                            } else {
                                                CacheBookRepository companion2 = CacheBookRepository.INSTANCE.getInstance();
                                                String bookId2 = historyBookEntity2.getBookId();
                                                bookId2.getClass();
                                                CacheBookEntity cacheBookEntity = (CacheBookEntity) CollectionsKt.firstOrNull(companion2.queryByBookId(bookId2));
                                                if (cacheBookEntity != null) {
                                                    EpisodeEntity curEpisodeEntity2 = playletEntity.getCurEpisodeEntity();
                                                    curEpisodeEntity2.getClass();
                                                    if (curEpisodeEntity2.getDuration() != 0) {
                                                        float f = cacheBookEntity.playedTime / 1000.0f;
                                                        EpisodeEntity curEpisodeEntity3 = playletEntity.getCurEpisodeEntity();
                                                        curEpisodeEntity3.getClass();
                                                        iIntValue = (int) ((f / curEpisodeEntity3.getDuration()) * 100.0f);
                                                        if (iIntValue <= 90) {
                                                            historyBookEntity = historyBookEntity2;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else if (historyBookEntity2.getChapterCount() != 0) {
                                        String chapterIndex2 = historyBookEntity2.getChapterIndex();
                                        chapterIndex2.getClass();
                                        Integer intOrNull2 = StringsKt.toIntOrNull(chapterIndex2);
                                        iIntValue = (int) (((intOrNull2 != null ? intOrNull2.intValue() : 0) / historyBookEntity2.getChapterCount()) * 100.0f);
                                        historyBookEntity = historyBookEntity2;
                                    }
                                }
                            }
                        }
                    }
                    if (historyBookEntity != null) {
                        break;
                    }
                }
                int i2 = iIntValue;
                if (historyBookEntity != null) {
                    String str = this.title;
                    String bookPic = this.image;
                    if (str != null && StringsKt.M(str, "%s", false)) {
                        str = String.format(str, Arrays.copyOf(new Object[]{historyBookEntity.getBookTitle()}, 1));
                    }
                    String str2 = this.image;
                    if (str2 == null || str2.length() == 0) {
                        bookPic = historyBookEntity.getBookPic();
                    }
                    String str3 = bookPic;
                    String str4 = str;
                    z = false;
                    try {
                        PushItemBean pushItemBeanCopy$default = copy$default(this, null, str4, null, 0, str3, null, null, 0, null, null, 1, historyBookEntity.getBookId(), Integer.valueOf(historyBookEntity.getBookType()), null, null, null, null, null, null, null, 0, 0, null, 0, 0, 0, null, null, null, null, null, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, null, null, 0, null, 0, 0, null, null, null, null, null, null, null, null, -7187, 67108863, null);
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        if (i2 > 100) {
                            i2 = 100;
                        }
                        pushItemBeanCopy$default.progressValue = i2;
                        this.watchPushBean = pushItemBeanCopy$default;
                        return true;
                    } catch (Exception e) {
                        e = e;
                    }
                }
                jl5.t("checkWatchBook error e:", e.getMessage(), "PushManager");
                return z;
            }
            return false;
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushItemBean copy$default(PushItemBean pushItemBean, String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, String str7, String str8, int i4, String str9, Integer num, String str10, String str11, String str12, String str13, String str14, List list, List list2, int i5, int i6, ExtraInfo extraInfo, int i7, int i8, int i9, Integer num2, Integer num3, String str15, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i10, String str16, String str17, String str18, int i11, int i12, int i13, String str19, String str20, String str21, String str22, String str23, int i14, List list3, int i15, int i16, Long l, Long l2, String str24, String str25, String str26, String str27, String str28, String str29, int i17, int i18, Object obj) {
        return pushItemBean.copy((i17 & 1) != 0 ? pushItemBean.id : str, (i17 & 2) != 0 ? pushItemBean.title : str2, (i17 & 4) != 0 ? pushItemBean.content : str3, (i17 & 8) != 0 ? pushItemBean.type : i2, (i17 & 16) != 0 ? pushItemBean.image : str4, (i17 & 32) != 0 ? pushItemBean.channel : str5, (i17 & 64) != 0 ? pushItemBean.voiceName : str6, (i17 & 128) != 0 ? pushItemBean.uiType : i3, (i17 & 256) != 0 ? pushItemBean.btnContent : str7, (i17 & 512) != 0 ? pushItemBean.btnContent2 : str8, (i17 & 1024) != 0 ? pushItemBean.jumpType : i4, (i17 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? pushItemBean.bookId : str9, (i17 & 4096) != 0 ? pushItemBean.bookType : num, (i17 & 8192) != 0 ? pushItemBean.chapterId : str10, (i17 & 16384) != 0 ? pushItemBean.url : str11, (i17 & 32768) != 0 ? pushItemBean.activityUrl : str12, (i17 & 65536) != 0 ? pushItemBean.activityVersion : str13, (i17 & 131072) != 0 ? pushItemBean.activityId : str14, (i17 & 262144) != 0 ? pushItemBean.effectHours : list, (i17 & 524288) != 0 ? pushItemBean.effectDay : list2, (i17 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? pushItemBean.maxCount : i5, (i17 & 2097152) != 0 ? pushItemBean.isResident : i6, (i17 & 4194304) != 0 ? pushItemBean.extraInfo : extraInfo, (i17 & 8388608) != 0 ? pushItemBean.isCallType : i7, (i17 & 16777216) != 0 ? pushItemBean.intentTheme : i8, (i17 & 33554432) != 0 ? pushItemBean.btnNum : i9, (i17 & 67108864) != 0 ? pushItemBean.shelfId : num2, (i17 & 134217728) != 0 ? pushItemBean.rankingPeriod : num3, (i17 & 268435456) != 0 ? pushItemBean.shelfName : str15, (i17 & 536870912) != 0 ? pushItemBean.ruleStyle : num4, (i17 & 1073741824) != 0 ? pushItemBean.rankingRule : num5, (i17 & Integer.MIN_VALUE) != 0 ? pushItemBean.hallChannelId : num6, (i18 & 1) != 0 ? pushItemBean.isSilent : num7, (i18 & 2) != 0 ? pushItemBean.backPage : num8, (i18 & 4) != 0 ? pushItemBean.backChannelId : i10, (i18 & 8) != 0 ? pushItemBean.hallChannelId2 : str16, (i18 & 16) != 0 ? pushItemBean.backChannelId2 : str17, (i18 & 32) != 0 ? pushItemBean.bookShelfType : str18, (i18 & 64) != 0 ? pushItemBean.level : i11, (i18 & 128) != 0 ? pushItemBean.interval : i12, (i18 & 256) != 0 ? pushItemBean.tag : i13, (i18 & 512) != 0 ? pushItemBean.reportInfo : str19, (i18 & 1024) != 0 ? pushItemBean.pushFlag : str20, (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? pushItemBean.cacheVersion : str21, (i18 & 4096) != 0 ? pushItemBean.deliveryIntervalStartTime : str22, (i18 & 8192) != 0 ? pushItemBean.deliveryIntervalEndTime : str23, (i18 & 16384) != 0 ? pushItemBean.messageValidityPeriod : i14, (i18 & 32768) != 0 ? pushItemBean.effectMonthDay : list3, (i18 & 65536) != 0 ? pushItemBean.pushTimeType : i15, (i18 & 131072) != 0 ? pushItemBean.deliveryTimingType : i16, (i18 & 262144) != 0 ? pushItemBean.pushIndex : l, (i18 & 524288) != 0 ? pushItemBean.pushTimestamp : l2, (i18 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? pushItemBean.oneTimeDeliveryTime : str24, (i18 & 2097152) != 0 ? pushItemBean.traceId : str25, (i18 & 4194304) != 0 ? pushItemBean.messageHash : str26, (i18 & 8388608) != 0 ? pushItemBean.voteId : str27, (i18 & 16777216) != 0 ? pushItemBean.rankId : str28, (i18 & 33554432) != 0 ? pushItemBean.playlistId : str29);
    }

    private final boolean isOffLineEnable() {
        int i2 = this.messageValidityPeriod;
        return i2 > 0 && i2 < Integer.MAX_VALUE;
    }

    private final boolean isOneTimePush() {
        return this.deliveryTimingType == 2;
    }

    public final boolean checkCustom() {
        int i2 = this.type;
        if (i2 == 3) {
            ExtraInfo extraInfo = this.extraInfo;
            return extraInfo == null || extraInfo.isSign() != 1;
        }
        if (i2 != 21) {
            return true;
        }
        return checkWatchBook();
    }

    public final boolean checkPushExpired() {
        Date date;
        String str = this.deliveryIntervalStartTime;
        if (str == null || str.length() == 0) {
            return true;
        }
        PushConfigRepository pushConfigRepository = PushConfigRepository.INSTANCE;
        SimpleDateFormat dateFormat = pushConfigRepository.getDateFormat(this.pushTimeType);
        Calendar calendar = pushConfigRepository.getCalendar(this.pushTimeType);
        calendar.setTime(new Date());
        Date date2 = null;
        try {
            date = dateFormat.parse(this.deliveryIntervalStartTime);
        } catch (Exception unused) {
            date = null;
        }
        if (date == null) {
            jl5.t("checkPushExpired error deliveryIntervalStartTime: ", this.deliveryIntervalStartTime, "PushManager");
            return false;
        }
        String str2 = this.deliveryIntervalEndTime;
        if (str2 == null || str2.length() == 0) {
            return true;
        }
        try {
            date2 = dateFormat.parse(this.deliveryIntervalEndTime);
        } catch (Exception unused2) {
        }
        if (date2 != null) {
            return (calendar.getTime().before(date) || calendar.getTime().after(date2)) ? false : true;
        }
        jl5.t("checkPushExpired error deliveryIntervalEndTime: ", this.deliveryIntervalEndTime, "PushManager");
        return false;
    }

    public final boolean checkPushOnlyDate() {
        Date date;
        if (this.type == 20) {
            return true;
        }
        PushConfigRepository pushConfigRepository = PushConfigRepository.INSTANCE;
        Calendar calendar = pushConfigRepository.getCalendar(this.pushTimeType);
        calendar.setTime(new Date());
        if (this.deliveryTimingType == 2) {
            String str = this.oneTimeDeliveryTime;
            if (str != null && str.length() != 0) {
                try {
                    date = pushConfigRepository.getDateFormat(this.pushTimeType).parse(this.oneTimeDeliveryTime);
                } catch (Exception unused) {
                    date = null;
                }
                if (date == null) {
                    return false;
                }
                Calendar calendar2 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
                calendar2.setTime(date);
                calendar2.add(10, 1);
                if (!calendar.getTime().before(date) && !calendar.after(calendar2)) {
                    return true;
                }
            }
            return false;
        }
        List<Integer> list = this.effectMonthDay;
        if (list == null || list.isEmpty()) {
            int i2 = calendar.get(7);
            List<Integer> list2 = this.effectDay;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() + 1 == i2) {
                    }
                }
            }
            return false;
        }
        int i3 = calendar.get(5);
        int maximum = calendar.getMaximum(5);
        List<Integer> list3 = this.effectMonthDay;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (iIntValue == i3 || iIntValue > maximum) {
                }
            }
        }
        return false;
        int i4 = calendar.get(11);
        List<Integer> list4 = this.effectHours;
        if (list4 == null) {
            break;
        }
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            if (i4 == ((Number) it3.next()).intValue()) {
                return true;
            }
        }
        break;
        return false;
    }

    public final boolean checkPushTime() {
        if (checkPushExpired() && checkPushOnlyDate()) {
            return checkCustom();
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBtnContent2() {
        return this.btnContent2;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getActivityUrl() {
        return this.activityUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getActivityVersion() {
        return this.activityVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @Nullable
    public final List<Integer> component19() {
        return this.effectHours;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<Integer> component20() {
        return this.effectDay;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getIsResident() {
        return this.isResident;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getIsCallType() {
        return this.isCallType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getIntentTheme() {
        return this.intentTheme;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getBtnNum() {
        return this.btnNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Integer getShelfId() {
        return this.shelfId;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Integer getRankingPeriod() {
        return this.rankingPeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getShelfName() {
        return this.shelfName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getRuleStyle() {
        return this.ruleStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Integer getRankingRule() {
        return this.rankingRule;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Integer getHallChannelId() {
        return this.hallChannelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Integer getIsSilent() {
        return this.isSilent;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Integer getBackPage() {
        return this.backPage;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getBackChannelId() {
        return this.backChannelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getHallChannelId2() {
        return this.hallChannelId2;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getBackChannelId2() {
        return this.backChannelId2;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getBookShelfType() {
        return this.bookShelfType;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final int getTag() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getPushFlag() {
        return this.pushFlag;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getCacheVersion() {
        return this.cacheVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getDeliveryIntervalStartTime() {
        return this.deliveryIntervalStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getDeliveryIntervalEndTime() {
        return this.deliveryIntervalEndTime;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final int getMessageValidityPeriod() {
        return this.messageValidityPeriod;
    }

    @Nullable
    public final List<Integer> component48() {
        return this.effectMonthDay;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final int getPushTimeType() {
        return this.pushTimeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final int getDeliveryTimingType() {
        return this.deliveryTimingType;
    }

    @Nullable
    /* JADX INFO: renamed from: component51, reason: from getter */
    public final Long getPushIndex() {
        return this.pushIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: component52, reason: from getter */
    public final Long getPushTimestamp() {
        return this.pushTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getOneTimeDeliveryTime() {
        return this.oneTimeDeliveryTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getMessageHash() {
        return this.messageHash;
    }

    @Nullable
    /* JADX INFO: renamed from: component56, reason: from getter */
    public final String getVoteId() {
        return this.voteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component57, reason: from getter */
    public final String getRankId() {
        return this.rankId;
    }

    @Nullable
    /* JADX INFO: renamed from: component58, reason: from getter */
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVoiceName() {
        return this.voiceName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUiType() {
        return this.uiType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBtnContent() {
        return this.btnContent;
    }

    @NotNull
    public final PushItemBean copy(@Nullable String id, @Nullable String title, @Nullable String content, int type, @Nullable String image, @Nullable String channel, @Nullable String voiceName, int uiType, @Nullable String btnContent, @Nullable String btnContent2, int jumpType, @Nullable String bookId, @Nullable Integer bookType, @Nullable String chapterId, @Nullable String url, @Nullable String activityUrl, @Nullable String activityVersion, @Nullable String activityId, @Nullable List<Integer> effectHours, @Nullable List<Integer> effectDay, int maxCount, int isResident, @Nullable ExtraInfo extraInfo, int isCallType, int intentTheme, int btnNum, @Nullable Integer shelfId, @Nullable Integer rankingPeriod, @Nullable String shelfName, @Nullable Integer ruleStyle, @Nullable Integer rankingRule, @Nullable Integer hallChannelId, @Nullable Integer isSilent, @Nullable Integer backPage, int backChannelId, @Nullable String hallChannelId2, @Nullable String backChannelId2, @Nullable String bookShelfType, int level, int interval, int tag, @Nullable String reportInfo, @Nullable String pushFlag, @Nullable String cacheVersion, @Nullable String deliveryIntervalStartTime, @Nullable String deliveryIntervalEndTime, int messageValidityPeriod, @Nullable List<Integer> effectMonthDay, int pushTimeType, int deliveryTimingType, @Nullable Long pushIndex, @Nullable Long pushTimestamp, @Nullable String oneTimeDeliveryTime, @Nullable String traceId, @Nullable String messageHash, @Nullable String voteId, @Nullable String rankId, @Nullable String playlistId) {
        return new PushItemBean(id, title, content, type, image, channel, voiceName, uiType, btnContent, btnContent2, jumpType, bookId, bookType, chapterId, url, activityUrl, activityVersion, activityId, effectHours, effectDay, maxCount, isResident, extraInfo, isCallType, intentTheme, btnNum, shelfId, rankingPeriod, shelfName, ruleStyle, rankingRule, hallChannelId, isSilent, backPage, backChannelId, hallChannelId2, backChannelId2, bookShelfType, level, interval, tag, reportInfo, pushFlag, cacheVersion, deliveryIntervalStartTime, deliveryIntervalEndTime, messageValidityPeriod, effectMonthDay, pushTimeType, deliveryTimingType, pushIndex, pushTimestamp, oneTimeDeliveryTime, traceId, messageHash, voteId, rankId, playlistId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushItemBean)) {
            return false;
        }
        PushItemBean pushItemBean = (PushItemBean) other;
        return Intrinsics.b(this.id, pushItemBean.id) && Intrinsics.b(this.title, pushItemBean.title) && Intrinsics.b(this.content, pushItemBean.content) && this.type == pushItemBean.type && Intrinsics.b(this.image, pushItemBean.image) && Intrinsics.b(this.channel, pushItemBean.channel) && Intrinsics.b(this.voiceName, pushItemBean.voiceName) && this.uiType == pushItemBean.uiType && Intrinsics.b(this.btnContent, pushItemBean.btnContent) && Intrinsics.b(this.btnContent2, pushItemBean.btnContent2) && this.jumpType == pushItemBean.jumpType && Intrinsics.b(this.bookId, pushItemBean.bookId) && Intrinsics.b(this.bookType, pushItemBean.bookType) && Intrinsics.b(this.chapterId, pushItemBean.chapterId) && Intrinsics.b(this.url, pushItemBean.url) && Intrinsics.b(this.activityUrl, pushItemBean.activityUrl) && Intrinsics.b(this.activityVersion, pushItemBean.activityVersion) && Intrinsics.b(this.activityId, pushItemBean.activityId) && Intrinsics.b(this.effectHours, pushItemBean.effectHours) && Intrinsics.b(this.effectDay, pushItemBean.effectDay) && this.maxCount == pushItemBean.maxCount && this.isResident == pushItemBean.isResident && Intrinsics.b(this.extraInfo, pushItemBean.extraInfo) && this.isCallType == pushItemBean.isCallType && this.intentTheme == pushItemBean.intentTheme && this.btnNum == pushItemBean.btnNum && Intrinsics.b(this.shelfId, pushItemBean.shelfId) && Intrinsics.b(this.rankingPeriod, pushItemBean.rankingPeriod) && Intrinsics.b(this.shelfName, pushItemBean.shelfName) && Intrinsics.b(this.ruleStyle, pushItemBean.ruleStyle) && Intrinsics.b(this.rankingRule, pushItemBean.rankingRule) && Intrinsics.b(this.hallChannelId, pushItemBean.hallChannelId) && Intrinsics.b(this.isSilent, pushItemBean.isSilent) && Intrinsics.b(this.backPage, pushItemBean.backPage) && this.backChannelId == pushItemBean.backChannelId && Intrinsics.b(this.hallChannelId2, pushItemBean.hallChannelId2) && Intrinsics.b(this.backChannelId2, pushItemBean.backChannelId2) && Intrinsics.b(this.bookShelfType, pushItemBean.bookShelfType) && this.level == pushItemBean.level && this.interval == pushItemBean.interval && this.tag == pushItemBean.tag && Intrinsics.b(this.reportInfo, pushItemBean.reportInfo) && Intrinsics.b(this.pushFlag, pushItemBean.pushFlag) && Intrinsics.b(this.cacheVersion, pushItemBean.cacheVersion) && Intrinsics.b(this.deliveryIntervalStartTime, pushItemBean.deliveryIntervalStartTime) && Intrinsics.b(this.deliveryIntervalEndTime, pushItemBean.deliveryIntervalEndTime) && this.messageValidityPeriod == pushItemBean.messageValidityPeriod && Intrinsics.b(this.effectMonthDay, pushItemBean.effectMonthDay) && this.pushTimeType == pushItemBean.pushTimeType && this.deliveryTimingType == pushItemBean.deliveryTimingType && Intrinsics.b(this.pushIndex, pushItemBean.pushIndex) && Intrinsics.b(this.pushTimestamp, pushItemBean.pushTimestamp) && Intrinsics.b(this.oneTimeDeliveryTime, pushItemBean.oneTimeDeliveryTime) && Intrinsics.b(this.traceId, pushItemBean.traceId) && Intrinsics.b(this.messageHash, pushItemBean.messageHash) && Intrinsics.b(this.voteId, pushItemBean.voteId) && Intrinsics.b(this.rankId, pushItemBean.rankId) && Intrinsics.b(this.playlistId, pushItemBean.playlistId);
    }

    @Nullable
    public final String getActivityId() {
        return this.activityId;
    }

    @Nullable
    public final String getActivityUrl() {
        return this.activityUrl;
    }

    @Nullable
    public final String getActivityVersion() {
        return this.activityVersion;
    }

    public final int getBackChannelId() {
        return this.backChannelId;
    }

    @Nullable
    public final String getBackChannelId2() {
        return this.backChannelId2;
    }

    @Nullable
    public final Integer getBackPage() {
        return this.backPage;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getBookShelfType() {
        return this.bookShelfType;
    }

    @Nullable
    public final Integer getBookType() {
        return this.bookType;
    }

    @Nullable
    public final String getBtnContent() {
        return this.btnContent;
    }

    @Nullable
    public final String getBtnContent2() {
        return this.btnContent2;
    }

    public final int getBtnNum() {
        return this.btnNum;
    }

    @Nullable
    public final String getCacheVersion() {
        return this.cacheVersion;
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getDeliveryIntervalEndTime() {
        return this.deliveryIntervalEndTime;
    }

    @Nullable
    public final String getDeliveryIntervalStartTime() {
        return this.deliveryIntervalStartTime;
    }

    public final int getDeliveryTimingType() {
        return this.deliveryTimingType;
    }

    @Nullable
    public final List<Integer> getEffectDay() {
        return this.effectDay;
    }

    @Nullable
    public final List<Integer> getEffectHours() {
        return this.effectHours;
    }

    @Nullable
    public final List<Integer> getEffectMonthDay() {
        return this.effectMonthDay;
    }

    @Nullable
    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    @Nullable
    public final String getGroupId() {
        String str = this.voiceName;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return new JSONObject(str).optString("group_id");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final Integer getHallChannelId() {
        return this.hallChannelId;
    }

    @Nullable
    public final String getHallChannelId2() {
        return this.hallChannelId2;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    public final int getIntentTheme() {
        return this.intentTheme;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    @Nullable
    public final String getMessageHash() {
        return this.messageHash;
    }

    @NotNull
    public final String getMessageId() {
        Long l = this.pushIndex;
        String str = this.id;
        if (l == null) {
            return str == null ? "" : str;
        }
        if (str == null) {
            str = "";
        }
        return str + SubSlotAdStatusManager.SPLIT_S + l;
    }

    public final int getMessageValidityPeriod() {
        return this.messageValidityPeriod;
    }

    @Nullable
    public final String getOneTimeDeliveryTime() {
        return this.oneTimeDeliveryTime;
    }

    @Nullable
    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final int getProgressValue() {
        return this.progressValue;
    }

    @Nullable
    public final String getPushFlag() {
        return this.pushFlag;
    }

    @Nullable
    public final Long getPushIndex() {
        return this.pushIndex;
    }

    public final int getPushTimeType() {
        return this.pushTimeType;
    }

    @Nullable
    public final Long getPushTimestamp() {
        return this.pushTimestamp;
    }

    @Nullable
    public final String getRankId() {
        return this.rankId;
    }

    @Nullable
    public final Integer getRankingPeriod() {
        return this.rankingPeriod;
    }

    @Nullable
    public final Integer getRankingRule() {
        return this.rankingRule;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    public final Integer getRuleStyle() {
        return this.ruleStyle;
    }

    @Nullable
    public final Integer getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final String getShelfName() {
        return this.shelfName;
    }

    public final int getTag() {
        return this.tag;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUiType() {
        return this.uiType;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVoiceName() {
        return this.voiceName;
    }

    @Nullable
    public final String getVoteId() {
        return this.voteId;
    }

    @Nullable
    public final PushItemBean getWatchPushBean() {
        return this.watchPushBean;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iD = ij6.d(this.type, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.image;
        int iHashCode3 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.channel;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.voiceName;
        int iD2 = ij6.d(this.uiType, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.btnContent;
        int iHashCode5 = (iD2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.btnContent2;
        int iD3 = ij6.d(this.jumpType, (iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31, 31);
        String str9 = this.bookId;
        int iHashCode6 = (iD3 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.bookType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.chapterId;
        int iHashCode8 = (iHashCode7 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.url;
        int iHashCode9 = (iHashCode8 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.activityUrl;
        int iHashCode10 = (iHashCode9 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.activityVersion;
        int iHashCode11 = (iHashCode10 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.activityId;
        int iHashCode12 = (iHashCode11 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<Integer> list = this.effectHours;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.effectDay;
        int iD4 = ij6.d(this.isResident, ij6.d(this.maxCount, (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31);
        ExtraInfo extraInfo = this.extraInfo;
        int iD5 = ij6.d(this.btnNum, ij6.d(this.intentTheme, ij6.d(this.isCallType, (iD4 + (extraInfo == null ? 0 : extraInfo.hashCode())) * 31, 31), 31), 31);
        Integer num2 = this.shelfId;
        int iHashCode14 = (iD5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rankingPeriod;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str15 = this.shelfName;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num4 = this.ruleStyle;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.rankingRule;
        int iHashCode18 = (iHashCode17 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.hallChannelId;
        int iHashCode19 = (iHashCode18 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.isSilent;
        int iHashCode20 = (iHashCode19 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.backPage;
        int iD6 = ij6.d(this.backChannelId, (iHashCode20 + (num8 == null ? 0 : num8.hashCode())) * 31, 31);
        String str16 = this.hallChannelId2;
        int iHashCode21 = (iD6 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.backChannelId2;
        int iHashCode22 = (iHashCode21 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.bookShelfType;
        int iD7 = ij6.d(this.tag, ij6.d(this.interval, ij6.d(this.level, (iHashCode22 + (str18 == null ? 0 : str18.hashCode())) * 31, 31), 31), 31);
        String str19 = this.reportInfo;
        int iHashCode23 = (iD7 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.pushFlag;
        int iHashCode24 = (iHashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.cacheVersion;
        int iHashCode25 = (iHashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.deliveryIntervalStartTime;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.deliveryIntervalEndTime;
        int iD8 = ij6.d(this.messageValidityPeriod, (iHashCode26 + (str23 == null ? 0 : str23.hashCode())) * 31, 31);
        List<Integer> list3 = this.effectMonthDay;
        int iD9 = ij6.d(this.deliveryTimingType, ij6.d(this.pushTimeType, (iD8 + (list3 == null ? 0 : list3.hashCode())) * 31, 31), 31);
        Long l = this.pushIndex;
        int iHashCode27 = (iD9 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.pushTimestamp;
        int iHashCode28 = (iHashCode27 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str24 = this.oneTimeDeliveryTime;
        int iHashCode29 = (iHashCode28 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.traceId;
        int iHashCode30 = (iHashCode29 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.messageHash;
        int iHashCode31 = (iHashCode30 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.voteId;
        int iHashCode32 = (iHashCode31 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.rankId;
        int iHashCode33 = (iHashCode32 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.playlistId;
        return iHashCode33 + (str29 != null ? str29.hashCode() : 0);
    }

    public final int isCallType() {
        return this.isCallType;
    }

    public final int isResident() {
        return this.isResident;
    }

    @Nullable
    public final Integer isSilent() {
        return this.isSilent;
    }

    public final boolean isV2() {
        return isOneTimePush() || isOffLineEnable();
    }

    public final void setProgressValue(int i2) {
        this.progressValue = i2;
    }

    public final void setWatchPushBean(@Nullable PushItemBean pushItemBean) {
        this.watchPushBean = pushItemBean;
    }

    @Nullable
    public final List<Pair<String, String>> startTimeAndTime(long firstLaunchTime) {
        Calendar calendar;
        List<Integer> list;
        Object obj;
        List<Integer> list2;
        Object obj2;
        String str;
        Date date;
        PushConfigRepository pushConfigRepository = PushConfigRepository.INSTANCE;
        SimpleDateFormat dateFormat = pushConfigRepository.getDateFormat(this.pushTimeType);
        Calendar calendar2 = pushConfigRepository.getCalendar(this.pushTimeType);
        Object obj3 = null;
        if (firstLaunchTime > 0) {
            calendar = pushConfigRepository.getCalendar(this.pushTimeType);
            calendar.setTime(new Date(firstLaunchTime));
        } else {
            calendar = null;
        }
        int i2 = 12;
        int i3 = 11;
        int i4 = 0;
        if (!isV2()) {
            Calendar calendar3 = pushConfigRepository.getCalendar(this.pushTimeType);
            calendar3.set(11, 0);
            calendar3.set(12, 0);
            calendar3.set(13, 0);
            String str2 = dateFormat.format(calendar3.getTime());
            calendar3.set(11, 23);
            calendar3.set(12, 59);
            calendar3.set(13, 59);
            return cd1.k(new Pair(str2, dateFormat.format(calendar3.getTime())));
        }
        if (isOneTimePush() && (str = this.oneTimeDeliveryTime) != null && str.length() != 0) {
            try {
                date = dateFormat.parse(this.oneTimeDeliveryTime);
            } catch (Exception unused) {
                date = null;
            }
            if (date != null) {
                Calendar calendar4 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
                calendar4.setTime(date);
                if (isOffLineEnable()) {
                    calendar4.add(13, this.messageValidityPeriod);
                } else {
                    calendar4.add(10, 1);
                }
                if ((calendar == null || !calendar.after(date)) && !calendar2.after(calendar4)) {
                    return cd1.k(new Pair(this.oneTimeDeliveryTime, dateFormat.format(calendar4.getTime())));
                }
            }
            return null;
        }
        List<Integer> list3 = this.effectMonthDay;
        int i5 = -1;
        if (list3 != null && !list3.isEmpty() && (list2 = this.effectHours) != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            while (i5 < 1) {
                Calendar calendar5 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
                calendar5.add(13, this.messageValidityPeriod * i5);
                int iIntValue = ((Number) CollectionsKt.P(this.effectHours)).intValue();
                Iterator<Integer> it = this.effectMonthDay.iterator();
                while (it.hasNext()) {
                    obj3 = obj3;
                    calendar5.set(5, it.next().intValue());
                    calendar5.set(i3, iIntValue);
                    calendar5.set(i2, i4);
                    calendar5.set(13, i4);
                    Calendar calendar6 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
                    calendar6.setTime(calendar5.getTime());
                    if (isOffLineEnable()) {
                        calendar6.add(13, this.messageValidityPeriod);
                    } else {
                        calendar6.add(10, 1);
                    }
                    if (calendar == null || !calendar.after(calendar5)) {
                        if (!calendar2.after(calendar6) && !calendar2.before(calendar5)) {
                            String str3 = dateFormat.format(calendar5.getTime());
                            String str4 = dateFormat.format(calendar6.getTime());
                            int size = arrayList.size();
                            while (true) {
                                if (i4 >= size) {
                                    obj2 = obj3;
                                    break;
                                }
                                obj2 = arrayList.get(i4);
                                i4++;
                                Pair pair = (Pair) obj2;
                                if (Intrinsics.b(pair.getFirst(), str3) && Intrinsics.b(pair.getSecond(), str4)) {
                                    break;
                                }
                            }
                            if (obj2 == null) {
                                arrayList.add(new Pair(str3, str4));
                            }
                        }
                        i2 = 12;
                        i3 = 11;
                        i4 = 0;
                    }
                }
                i5++;
                i2 = 12;
                i3 = 11;
                i4 = 0;
            }
            return arrayList;
        }
        List<Integer> list4 = this.effectDay;
        if (list4 == null || list4.isEmpty() || (list = this.effectHours) == null || list.isEmpty()) {
            jl5.t("pushConfig error: ", qc4.a.toJson(this), "PushManager");
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i5 < 1) {
            Calendar calendar7 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
            calendar7.add(13, this.messageValidityPeriod * i5);
            int iIntValue2 = ((Number) CollectionsKt.P(this.effectHours)).intValue();
            Iterator<Integer> it2 = this.effectDay.iterator();
            while (it2.hasNext()) {
                calendar7.set(7, it2.next().intValue() + 1);
                calendar7.set(11, iIntValue2);
                calendar7.set(12, 0);
                calendar7.set(13, 0);
                Calendar calendar8 = PushConfigRepository.INSTANCE.getCalendar(this.pushTimeType);
                calendar8.setTime(calendar7.getTime());
                if (isOffLineEnable()) {
                    calendar8.add(13, this.messageValidityPeriod);
                } else {
                    calendar8.add(10, 1);
                }
                if (calendar == null || !calendar.after(calendar7)) {
                    if (!calendar2.after(calendar8) && !calendar2.before(calendar7)) {
                        String str5 = dateFormat.format(calendar7.getTime());
                        String str6 = dateFormat.format(calendar8.getTime());
                        int size2 = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                obj = null;
                                break;
                            }
                            obj = arrayList2.get(i6);
                            i6++;
                            Pair pair2 = (Pair) obj;
                            if (Intrinsics.b(pair2.getFirst(), str5) && Intrinsics.b(pair2.getSecond(), str6)) {
                                break;
                            }
                        }
                        if (obj == null) {
                            arrayList2.add(new Pair(str5, str6));
                        }
                    }
                }
            }
            i5++;
        }
        return arrayList2;
    }

    @NotNull
    public final byte[] toGzipData() throws IOException {
        byte[] bArrQ = rv.q(qc4.a.toJson(this));
        bArrQ.getClass();
        return bArrQ;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.content;
        int i2 = this.type;
        String str4 = this.image;
        String str5 = this.channel;
        String str6 = this.voiceName;
        int i3 = this.uiType;
        String str7 = this.btnContent;
        String str8 = this.btnContent2;
        int i4 = this.jumpType;
        String str9 = this.bookId;
        Integer num = this.bookType;
        String str10 = this.chapterId;
        String str11 = this.url;
        String str12 = this.activityUrl;
        String str13 = this.activityVersion;
        String str14 = this.activityId;
        List<Integer> list = this.effectHours;
        List<Integer> list2 = this.effectDay;
        int i5 = this.maxCount;
        int i6 = this.isResident;
        ExtraInfo extraInfo = this.extraInfo;
        int i7 = this.isCallType;
        int i8 = this.intentTheme;
        int i9 = this.btnNum;
        Integer num2 = this.shelfId;
        Integer num3 = this.rankingPeriod;
        String str15 = this.shelfName;
        Integer num4 = this.ruleStyle;
        Integer num5 = this.rankingRule;
        Integer num6 = this.hallChannelId;
        Integer num7 = this.isSilent;
        Integer num8 = this.backPage;
        int i10 = this.backChannelId;
        String str16 = this.hallChannelId2;
        String str17 = this.backChannelId2;
        String str18 = this.bookShelfType;
        int i11 = this.level;
        int i12 = this.interval;
        int i13 = this.tag;
        String str19 = this.reportInfo;
        String str20 = this.pushFlag;
        String str21 = this.cacheVersion;
        String str22 = this.deliveryIntervalStartTime;
        String str23 = this.deliveryIntervalEndTime;
        int i14 = this.messageValidityPeriod;
        List<Integer> list3 = this.effectMonthDay;
        int i15 = this.pushTimeType;
        int i16 = this.deliveryTimingType;
        Long l = this.pushIndex;
        Long l2 = this.pushTimestamp;
        String str24 = this.oneTimeDeliveryTime;
        String str25 = this.traceId;
        String str26 = this.messageHash;
        String str27 = this.voteId;
        String str28 = this.rankId;
        String str29 = this.playlistId;
        StringBuilder sbO = dv9.o("PushItemBean(id=", str, ", title=", str2, ", content=");
        yz0.l(i2, str3, ", type=", ", image=", sbO);
        dv9.x(sbO, str4, ", channel=", str5, ", voiceName=");
        yz0.l(i3, str6, ", uiType=", ", btnContent=", sbO);
        dv9.x(sbO, str7, ", btnContent2=", str8, ", jumpType=");
        y02.p(i4, ", bookId=", str9, ", bookType=", sbO);
        sbO.append(num);
        sbO.append(", chapterId=");
        sbO.append(str10);
        sbO.append(", url=");
        dv9.x(sbO, str11, ", activityUrl=", str12, ", activityVersion=");
        dv9.x(sbO, str13, ", activityId=", str14, ", effectHours=");
        sbO.append(list);
        sbO.append(", effectDay=");
        sbO.append(list2);
        sbO.append(", maxCount=");
        dv9.r(i5, i6, ", isResident=", ", extraInfo=", sbO);
        sbO.append(extraInfo);
        sbO.append(", isCallType=");
        sbO.append(i7);
        sbO.append(", intentTheme=");
        dv9.r(i8, i9, ", btnNum=", ", shelfId=", sbO);
        k5c.u(sbO, num2, ", rankingPeriod=", num3, ", shelfName=");
        sbO.append(str15);
        sbO.append(", ruleStyle=");
        sbO.append(num4);
        sbO.append(", rankingRule=");
        k5c.u(sbO, num5, ", hallChannelId=", num6, ", isSilent=");
        k5c.u(sbO, num7, ", backPage=", num8, ", backChannelId=");
        y02.p(i10, ", hallChannelId2=", str16, ", backChannelId2=", sbO);
        dv9.x(sbO, str17, ", bookShelfType=", str18, ", level=");
        dv9.r(i11, i12, ", interval=", ", tag=", sbO);
        y02.p(i13, ", reportInfo=", str19, ", pushFlag=", sbO);
        dv9.x(sbO, str20, ", cacheVersion=", str21, ", deliveryIntervalStartTime=");
        dv9.x(sbO, str22, ", deliveryIntervalEndTime=", str23, ", messageValidityPeriod=");
        sbO.append(i14);
        sbO.append(", effectMonthDay=");
        sbO.append(list3);
        sbO.append(", pushTimeType=");
        dv9.r(i15, i16, ", deliveryTimingType=", ", pushIndex=", sbO);
        sbO.append(l);
        sbO.append(", pushTimestamp=");
        sbO.append(l2);
        sbO.append(", oneTimeDeliveryTime=");
        dv9.x(sbO, str24, ", traceId=", str25, ", messageHash=");
        dv9.x(sbO, str26, ", voteId=", str27, ", rankId=");
        return v10.j(sbO, str28, ", playlistId=", str29, ")");
    }

    public /* synthetic */ PushItemBean(String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, String str7, String str8, int i4, String str9, Integer num, String str10, String str11, String str12, String str13, String str14, List list, List list2, int i5, int i6, ExtraInfo extraInfo, int i7, int i8, int i9, Integer num2, Integer num3, String str15, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i10, String str16, String str17, String str18, int i11, int i12, int i13, String str19, String str20, String str21, String str22, String str23, int i14, List list3, int i15, int i16, Long l, Long l2, String str24, String str25, String str26, String str27, String str28, String str29, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, str4, str5, str6, i3, str7, str8, i4, str9, num, str10, str11, str12, str13, str14, list, list2, i5, i6, extraInfo, i7, i8, i9, num2, num3, str15, num4, num5, num6, num7, num8, i10, str16, str17, str18, i11, i12, i13, str19, str20, str21, str22, str23, i14, list3, i15, i16, (i18 & 262144) != 0 ? null : l, (i18 & 524288) != 0 ? null : l2, (i18 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str24, (i18 & 2097152) != 0 ? null : str25, (i18 & 4194304) != 0 ? null : str26, (i18 & 8388608) != 0 ? null : str27, (i18 & 16777216) != 0 ? null : str28, (i18 & 33554432) != 0 ? null : str29);
    }
}
