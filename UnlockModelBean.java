package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import defpackage.y02;
import defpackage.zta;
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
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u0000\n\u0002\bW\b\u0086\b\u0018\u0000 Û\u00012\u00020\u0001:\u0002Ü\u0001Bã\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010*\u001a\u00020\u0005\u0012\b\b\u0002\u0010+\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00101\u001a\u00020\u0005\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0005\u0012\b\b\u0002\u00105\u001a\u00020\u0005\u0012\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\u0002\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u0015\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bG\u0010FJ\u0010\u0010H\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0010\u0010K\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bK\u0010FJ\u0010\u0010L\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bL\u0010IJ\u0010\u0010M\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bM\u0010IJ\u0012\u0010N\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bP\u0010OJ\u0018\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0018\u0010S\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bS\u0010RJ\u0010\u0010T\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bT\u0010IJ\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eHÆ\u0003¢\u0006\u0004\bU\u0010RJ\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015HÆ\u0003¢\u0006\u0004\bV\u0010RJ\u0010\u0010W\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bW\u0010FJ\u0010\u0010X\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bX\u0010FJ\u0018\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bY\u0010RJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bZ\u0010OJ\u0012\u0010[\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b[\u0010OJ\u0012\u0010\\\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\\\u0010OJ\u0012\u0010]\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\b]\u0010^J\u0010\u0010_\u001a\u00020 HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\ba\u0010OJ\u0012\u0010b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bb\u0010OJ\u0012\u0010c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bc\u0010OJ\u0012\u0010d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bd\u0010OJ\u0012\u0010e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\be\u0010OJ\u0012\u0010f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bf\u0010OJ\u0012\u0010g\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bg\u0010OJ\u0012\u0010h\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bh\u0010OJ\u0010\u0010i\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bi\u0010IJ\u0010\u0010j\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bj\u0010IJ\u0018\u0010k\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bk\u0010RJ\u0018\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bl\u0010RJ\u0012\u0010m\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bm\u0010OJ\u0012\u0010n\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bn\u0010oJ\u0010\u0010p\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bp\u0010IJ\u0012\u0010q\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bs\u0010IJ\u0010\u0010t\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bt\u0010IJ\u0018\u0010u\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bu\u0010RJ\u0012\u0010v\u001a\u0004\u0018\u000107HÆ\u0003¢\u0006\u0004\bv\u0010wJ\u0012\u0010x\u001a\u0004\u0018\u000107HÆ\u0003¢\u0006\u0004\bx\u0010wJ\u0012\u0010y\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b{\u0010FJ\u0012\u0010|\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b|\u0010OJ\u0012\u0010}\u001a\u0004\u0018\u00010>HÆ\u0003¢\u0006\u0004\b}\u0010~J\u0018\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b\u007f\u0010RJ\u0015\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001Jï\u0004\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010*\u001a\u00020\u00052\b\b\u0002\u0010+\u001a\u00020\u00052\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00152\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00101\u001a\u00020\u00052\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u00104\u001a\u00020\u00052\b\b\u0002\u00105\u001a\u00020\u00052\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u00109\u001a\u0004\u0018\u0001072\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010<\u001a\u00020\u00022\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u00152\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\u000bHÖ\u0001¢\u0006\u0005\b\u0084\u0001\u0010OJ\u0012\u0010\u0085\u0001\u001a\u00020\u0005HÖ\u0001¢\u0006\u0005\b\u0085\u0001\u0010IJ\u001f\u0010\u0088\u0001\u001a\u00020\u00022\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001HÖ\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R%\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0003\u0010\u008a\u0001\u001a\u0004\b\u0003\u0010F\"\u0006\b\u008b\u0001\u0010\u008c\u0001R%\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0004\u0010\u008a\u0001\u001a\u0004\b\u0004\u0010F\"\u0006\b\u008d\u0001\u0010\u008c\u0001R\u0019\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010IR&\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u008e\u0001\u001a\u0005\b\u0090\u0001\u0010I\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u008a\u0001\u001a\u0005\b\u0093\u0001\u0010FR\u0019\u0010\t\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\t\u0010\u008e\u0001\u001a\u0005\b\u0094\u0001\u0010IR\u0019\u0010\n\u001a\u00020\u00058\u0006¢\u0006\u000e\n\u0005\b\n\u0010\u008e\u0001\u001a\u0005\b\u0095\u0001\u0010IR(\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010O\"\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u0096\u0001\u001a\u0005\b\u009a\u0001\u0010O\"\u0006\b\u009b\u0001\u0010\u0099\u0001R.\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010R\"\u0006\b\u009e\u0001\u0010\u009f\u0001R.\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u009c\u0001\u001a\u0005\b \u0001\u0010R\"\u0006\b¡\u0001\u0010\u009f\u0001R\u001c\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u008e\u0001\u001a\u0005\b¢\u0001\u0010IR,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010\u009c\u0001\u001a\u0005\b£\u0001\u0010R\"\u0006\b¤\u0001\u0010\u009f\u0001R,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0016\u0010\u009c\u0001\u001a\u0005\b¥\u0001\u0010R\"\u0006\b¦\u0001\u0010\u009f\u0001R&\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u008a\u0001\u001a\u0005\b§\u0001\u0010F\"\u0006\b¨\u0001\u0010\u008c\u0001R\u0019\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010\u008a\u0001\u001a\u0005\b©\u0001\u0010FR!\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00158\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u009c\u0001\u001a\u0005\bª\u0001\u0010RR\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010\u0096\u0001\u001a\u0005\b«\u0001\u0010OR\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010\u0096\u0001\u001a\u0005\b¬\u0001\u0010OR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010\u0096\u0001\u001a\u0005\b\u00ad\u0001\u0010OR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010®\u0001\u001a\u0005\b¯\u0001\u0010^R\u001c\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b!\u0010°\u0001\u001a\u0005\b±\u0001\u0010`R\u001e\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u0096\u0001\u001a\u0005\b²\u0001\u0010OR\u001e\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0096\u0001\u001a\u0005\b³\u0001\u0010OR\u001e\u0010$\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010\u0096\u0001\u001a\u0005\b´\u0001\u0010OR\u001e\u0010%\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b%\u0010\u0096\u0001\u001a\u0005\bµ\u0001\u0010OR\u001e\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0096\u0001\u001a\u0005\b¶\u0001\u0010OR\u001e\u0010'\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0096\u0001\u001a\u0005\b·\u0001\u0010OR\u001e\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0096\u0001\u001a\u0005\b¸\u0001\u0010OR\u001e\u0010)\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u0096\u0001\u001a\u0005\b¹\u0001\u0010OR\u001c\u0010*\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b*\u0010\u008e\u0001\u001a\u0005\bº\u0001\u0010IR\u001c\u0010+\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b+\u0010\u008e\u0001\u001a\u0005\b»\u0001\u0010IR.\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010\u009c\u0001\u001a\u0005\b¼\u0001\u0010R\"\u0006\b½\u0001\u0010\u009f\u0001R.\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b-\u0010\u009c\u0001\u001a\u0005\b¾\u0001\u0010R\"\u0006\b¿\u0001\u0010\u009f\u0001R(\u0010.\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b.\u0010\u0096\u0001\u001a\u0005\bÀ\u0001\u0010O\"\u0006\bÁ\u0001\u0010\u0099\u0001R(\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b0\u0010Â\u0001\u001a\u0005\bÃ\u0001\u0010o\"\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u00101\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b1\u0010\u008e\u0001\u001a\u0005\bÆ\u0001\u0010IR\u001e\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010rR\u001c\u00104\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010\u008e\u0001\u001a\u0005\bÉ\u0001\u0010IR\u001c\u00105\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010\u008e\u0001\u001a\u0005\bÊ\u0001\u0010IR!\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00158\u0006¢\u0006\u000e\n\u0005\b6\u0010\u009c\u0001\u001a\u0005\bË\u0001\u0010RR\u001b\u00108\u001a\u0004\u0018\u0001078\u0006¢\u0006\u000e\n\u0005\b8\u0010Ì\u0001\u001a\u0005\bÍ\u0001\u0010wR\u001b\u00109\u001a\u0004\u0018\u0001078\u0006¢\u0006\u000e\n\u0005\b9\u0010Ì\u0001\u001a\u0005\bÎ\u0001\u0010wR\u001e\u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b;\u0010Ï\u0001\u001a\u0005\bÐ\u0001\u0010zR\u001c\u0010<\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b<\u0010\u008a\u0001\u001a\u0005\bÑ\u0001\u0010FR\u001e\u0010=\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b=\u0010\u0096\u0001\u001a\u0005\bÒ\u0001\u0010OR(\u0010?\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b?\u0010Ó\u0001\u001a\u0005\bÔ\u0001\u0010~\"\u0006\bÕ\u0001\u0010Ö\u0001R.\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bA\u0010\u009c\u0001\u001a\u0005\b×\u0001\u0010R\"\u0006\bØ\u0001\u0010\u009f\u0001R\u001f\u0010B\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bB\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010\u0081\u0001¨\u0006Ý\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/UnlockModelBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "isServiceData", "is_third_pay_blocked", "", "unlock_flow", "pay_mode", "short_unlock_flow", "unlock_process", "unlock_panel_mode", "", "vipBenefitTitle", "adVipBenefitTitle", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "vip_list", "adVipList", "defaultTab", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "fast_pay_list", "", "fast_pay_list_paypal", "auto_unlock_panel_switch", "adv_unlock_guid_pop_switch", "Lcom/newleaf/app/android/victor/player/bean/BookInfoBean;", "vip_book_list", "store_tips", "activity_type", "activity_name", "Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;", "adUnlockPop", "Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;", "unlockPanel", "fastPayTitle", "fastPaySubTitle", "iapTitle", "iapSubTitle", "vipTitle", "vipSubTitle", "vipPromoSubTitle", "fastPayPriceTitle", "iapVipSort", "rewardsGuideLimitCount", "optionIapList", "optionIapListPaypal", "iapViewAll", "Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;", "vipSneakPeek", "uiStyle", "Lcom/newleaf/app/android/victor/player/bean/IAPGiftInfo;", "iapGiftInfo", "iapFoldLimit", "vipFoldLimit", "module_sort", "Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "adv_unlock_module", "earn_reward_module", "Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;", "vipOuterDisplay", "unlockProcessRevert", "vipOffDiscountText", "Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "third_pay_promo", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "claimable_subscription_coupons", "popupBundleSwitch", "<init>", "(ZZIIZIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;ZZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;ILcom/newleaf/app/android/victor/player/bean/IAPGiftInfo;IILjava/util/List;Lcom/newleaf/app/android/victor/player/bean/ButtonBean;Lcom/newleaf/app/android/victor/player/bean/ButtonBean;Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;ZLjava/lang/String;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Ljava/util/List;Ljava/lang/Integer;)V", "component1", "()Z", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/String;", "component9", "component10", "()Ljava/util/List;", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "()Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;", "component22", "()Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "()Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;", "component37", "component38", "()Lcom/newleaf/app/android/victor/player/bean/IAPGiftInfo;", "component39", "component40", "component41", "component42", "()Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "component43", "component44", "()Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;", "component45", "component46", "component47", "()Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "component48", "component49", "()Ljava/lang/Integer;", "copy", "(ZZIIZIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;ZZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;ILcom/newleaf/app/android/victor/player/bean/IAPGiftInfo;IILjava/util/List;Lcom/newleaf/app/android/victor/player/bean/ButtonBean;Lcom/newleaf/app/android/victor/player/bean/ButtonBean;Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;ZLjava/lang/String;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Ljava/util/List;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/player/bean/UnlockModelBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "setServiceData", "(Z)V", "set_third_pay_blocked", "I", "getUnlock_flow", "getPay_mode", "setPay_mode", "(I)V", "getShort_unlock_flow", "getUnlock_process", "getUnlock_panel_mode", "Ljava/lang/String;", "getVipBenefitTitle", "setVipBenefitTitle", "(Ljava/lang/String;)V", "getAdVipBenefitTitle", "setAdVipBenefitTitle", "Ljava/util/List;", "getVip_list", "setVip_list", "(Ljava/util/List;)V", "getAdVipList", "setAdVipList", "getDefaultTab", "getFast_pay_list", "setFast_pay_list", "getFast_pay_list_paypal", "setFast_pay_list_paypal", "getAuto_unlock_panel_switch", "setAuto_unlock_panel_switch", "getAdv_unlock_guid_pop_switch", "getVip_book_list", "getStore_tips", "getActivity_type", "getActivity_name", "Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;", "getAdUnlockPop", "Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;", "getUnlockPanel", "getFastPayTitle", "getFastPaySubTitle", "getIapTitle", "getIapSubTitle", "getVipTitle", "getVipSubTitle", "getVipPromoSubTitle", "getFastPayPriceTitle", "getIapVipSort", "getRewardsGuideLimitCount", "getOptionIapList", "setOptionIapList", "getOptionIapListPaypal", "setOptionIapListPaypal", "getIapViewAll", "setIapViewAll", "Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;", "getVipSneakPeek", "setVipSneakPeek", "(Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;)V", "getUiStyle", "Lcom/newleaf/app/android/victor/player/bean/IAPGiftInfo;", "getIapGiftInfo", "getIapFoldLimit", "getVipFoldLimit", "getModule_sort", "Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "getAdv_unlock_module", "getEarn_reward_module", "Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;", "getVipOuterDisplay", "getUnlockProcessRevert", "getVipOffDiscountText", "Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "getThird_pay_promo", "setThird_pay_promo", "(Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;)V", "getClaimable_subscription_coupons", "setClaimable_subscription_coupons", "Ljava/lang/Integer;", "getPopupBundleSwitch", "Companion", "zta", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockModelBean extends BaseBean {

    @NotNull
    public static final zta Companion = new zta();
    public static final int PAYMENT_PROCESS_PRIORITY = 2;
    public static final int PAY_MODE_IAA_SUB = 5;
    public static final int PAY_MODE_IAP = 3;
    public static final int PAY_MODE_IAP_SUB = 2;
    public static final int PAY_MODE_MIX = 1;
    public static final int PAY_MODE_SUB = 4;
    public static final int PAY_MODE_TRANSITION_FREE = 6;
    public static final int UI_STYLE_NEW = 1;
    public static final int UI_STYLE_OLD = 0;
    public static final int UI_STYLE_PAYWALL = 2;
    public static final int UI_STYLE_PAYWALL_MINIMAL = 3;
    public static final int UNLOCK_MODEL_NEW = 3;
    public static final int UNLOCK_MODEL_RS = 1;
    public static final int UNLOCK_PROCESS_PRIORITY = 1;

    @Nullable
    private final String activity_name;

    @Nullable
    private final String activity_type;

    @SerializedName("adv_unlock_guide_pop")
    @Nullable
    private final AdUnlockGuidePopBean adUnlockPop;

    @SerializedName("ad_vip_benefit_title")
    @Nullable
    private String adVipBenefitTitle;

    @SerializedName("ad_vip_list")
    @Nullable
    private List<VipSkuDetail> adVipList;
    private final boolean adv_unlock_guid_pop_switch;

    @Nullable
    private final ButtonBean adv_unlock_module;
    private boolean auto_unlock_panel_switch;

    @Nullable
    private List<SubscriptionCouponInfo> claimable_subscription_coupons;

    @SerializedName("vip_tab_location")
    private final int defaultTab;

    @Nullable
    private final ButtonBean earn_reward_module;

    @SerializedName("fast_pay_price_title")
    @Nullable
    private final String fastPayPriceTitle;

    @SerializedName("fast_pay_subtitle")
    @Nullable
    private final String fastPaySubTitle;

    @SerializedName("fast_pay_title")
    @Nullable
    private final String fastPayTitle;

    @SerializedName(alternate = {"iap_list"}, value = "fast_pay_list")
    @NotNull
    private List<SkuDetail> fast_pay_list;

    @SerializedName(alternate = {"iap_list_paypal"}, value = "fast_pay_list_paypal")
    @NotNull
    private List<? extends SkuDetail> fast_pay_list_paypal;

    @SerializedName("iap_fold_limit")
    private final int iapFoldLimit;

    @SerializedName("iap_gift_info")
    @Nullable
    private final IAPGiftInfo iapGiftInfo;

    @SerializedName("iap_subtitle")
    @Nullable
    private final String iapSubTitle;

    @SerializedName("iap_title")
    @Nullable
    private final String iapTitle;

    @SerializedName("iap_view_all")
    @Nullable
    private String iapViewAll;

    @SerializedName("iap_vip_sort")
    private final int iapVipSort;
    private boolean isServiceData;
    private boolean is_third_pay_blocked;

    @Nullable
    private final List<Integer> module_sort;

    @SerializedName("option_iap_list")
    @Nullable
    private List<? extends SkuDetail> optionIapList;

    @SerializedName("option_iap_list_paypal")
    @Nullable
    private List<? extends SkuDetail> optionIapListPaypal;
    private int pay_mode;

    @SerializedName("popup_bundle_switch")
    @Nullable
    private final Integer popupBundleSwitch;

    @SerializedName("rewards_guide_limit_count")
    private final int rewardsGuideLimitCount;
    private final boolean short_unlock_flow;

    @Nullable
    private final String store_tips;

    @Nullable
    private PayPromotionInfo third_pay_promo;

    @SerializedName("ui_style")
    private final int uiStyle;

    @SerializedName("unlock_panel")
    @NotNull
    private final UnlockPanelBean unlockPanel;

    @SerializedName("unlock_process_revert")
    private final boolean unlockProcessRevert;
    private final int unlock_flow;
    private final int unlock_panel_mode;
    private final int unlock_process;

    @SerializedName("vip_benefit_title")
    @Nullable
    private String vipBenefitTitle;

    @SerializedName("vip_fold_limit")
    private final int vipFoldLimit;

    @SerializedName("vip_off_discount_text")
    @Nullable
    private final String vipOffDiscountText;

    @SerializedName("vip_outer_display")
    @Nullable
    private final VipOuterDisplayInfo vipOuterDisplay;

    @SerializedName("vip_promo_subtitle")
    @Nullable
    private final String vipPromoSubTitle;

    @SerializedName("vip_sneak_peek")
    @Nullable
    private VipSneakPeekBean vipSneakPeek;

    @SerializedName("vip_subtitle")
    @Nullable
    private final String vipSubTitle;

    @SerializedName("vip_title")
    @Nullable
    private final String vipTitle;

    @Nullable
    private final List<BookInfoBean> vip_book_list;

    @Nullable
    private List<VipSkuDetail> vip_list;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnlockModelBean(boolean z, boolean z2, int i2, int i3, boolean z3, int i4, int i5, String str, String str2, List list, List list2, int i6, List list3, List list4, boolean z4, boolean z5, List list5, String str3, String str4, String str5, AdUnlockGuidePopBean adUnlockGuidePopBean, UnlockPanelBean unlockPanelBean, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i7, int i8, List list6, List list7, String str14, VipSneakPeekBean vipSneakPeekBean, int i9, IAPGiftInfo iAPGiftInfo, int i10, int i11, List list8, ButtonBean buttonBean, ButtonBean buttonBean2, VipOuterDisplayInfo vipOuterDisplayInfo, boolean z6, String str15, PayPromotionInfo payPromotionInfo, List list9, Integer num, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z7 = (i12 & 1) != 0 ? false : z;
        this(z7, (i12 & 2) != 0 ? false : z2, (i12 & 4) != 0 ? 3 : i2, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? false : z3, (i12 & 32) != 0 ? 1 : i4, (i12 & 64) != 0 ? 2 : i5, (i12 & 128) != 0 ? "" : str, (i12 & 256) != 0 ? "" : str2, (i12 & 512) != 0 ? null : list, (i12 & 1024) != 0 ? null : list2, (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 1 : i6, (i12 & 4096) != 0 ? new ArrayList() : list3, (i12 & 8192) != 0 ? EmptyList.INSTANCE : list4, (i12 & 16384) != 0 ? true : z4, (i12 & 32768) != 0 ? false : z5, (i12 & 65536) != 0 ? EmptyList.INSTANCE : list5, (i12 & 131072) != 0 ? "" : str3, (i12 & 262144) != 0 ? "" : str4, (i12 & 524288) != 0 ? "" : str5, (i12 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : adUnlockGuidePopBean, (i12 & 2097152) != 0 ? new UnlockPanelBean(0, null, null, null, null, null, false, null, 255, null) : unlockPanelBean, (i12 & 4194304) != 0 ? "" : str6, (i12 & 8388608) != 0 ? "" : str7, (i12 & 16777216) != 0 ? "" : str8, (i12 & 33554432) != 0 ? "" : str9, (i12 & 67108864) != 0 ? "" : str10, (i12 & 134217728) != 0 ? "" : str11, (i12 & 268435456) != 0 ? null : str12, (i12 & 536870912) == 0 ? str13 : "", (i12 & 1073741824) != 0 ? 1 : i7, (i12 & Integer.MIN_VALUE) != 0 ? 0 : i8, (i13 & 1) != 0 ? EmptyList.INSTANCE : list6, (i13 & 2) != 0 ? EmptyList.INSTANCE : list7, (i13 & 4) != 0 ? null : str14, (i13 & 8) != 0 ? null : vipSneakPeekBean, (i13 & 16) != 0 ? 0 : i9, (i13 & 32) != 0 ? null : iAPGiftInfo, (i13 & 64) != 0 ? 0 : i10, (i13 & 128) != 0 ? 0 : i11, (i13 & 256) != 0 ? null : list8, (i13 & 512) != 0 ? null : buttonBean, (i13 & 1024) != 0 ? null : buttonBean2, (i13 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : vipOuterDisplayInfo, (i13 & 4096) != 0 ? false : z6, (i13 & 8192) != 0 ? null : str15, (i13 & 16384) != 0 ? null : payPromotionInfo, (i13 & 32768) != 0 ? null : list9, (i13 & 65536) != 0 ? null : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsServiceData() {
        return this.isServiceData;
    }

    @Nullable
    public final List<VipSkuDetail> component10() {
        return this.vip_list;
    }

    @Nullable
    public final List<VipSkuDetail> component11() {
        return this.adVipList;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @NotNull
    public final List<SkuDetail> component13() {
        return this.fast_pay_list;
    }

    @NotNull
    public final List<SkuDetail> component14() {
        return this.fast_pay_list_paypal;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getAuto_unlock_panel_switch() {
        return this.auto_unlock_panel_switch;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getAdv_unlock_guid_pop_switch() {
        return this.adv_unlock_guid_pop_switch;
    }

    @Nullable
    public final List<BookInfoBean> component17() {
        return this.vip_book_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getStore_tips() {
        return this.store_tips;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getActivity_type() {
        return this.activity_type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIs_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getActivity_name() {
        return this.activity_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final AdUnlockGuidePopBean getAdUnlockPop() {
        return this.adUnlockPop;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final UnlockPanelBean getUnlockPanel() {
        return this.unlockPanel;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getFastPayTitle() {
        return this.fastPayTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getFastPaySubTitle() {
        return this.fastPaySubTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getIapTitle() {
        return this.iapTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getIapSubTitle() {
        return this.iapSubTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getVipTitle() {
        return this.vipTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getVipSubTitle() {
        return this.vipSubTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getVipPromoSubTitle() {
        return this.vipPromoSubTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUnlock_flow() {
        return this.unlock_flow;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getFastPayPriceTitle() {
        return this.fastPayPriceTitle;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getIapVipSort() {
        return this.iapVipSort;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getRewardsGuideLimitCount() {
        return this.rewardsGuideLimitCount;
    }

    @Nullable
    public final List<SkuDetail> component33() {
        return this.optionIapList;
    }

    @Nullable
    public final List<SkuDetail> component34() {
        return this.optionIapListPaypal;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getIapViewAll() {
        return this.iapViewAll;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final VipSneakPeekBean getVipSneakPeek() {
        return this.vipSneakPeek;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final IAPGiftInfo getIapGiftInfo() {
        return this.iapGiftInfo;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final int getIapFoldLimit() {
        return this.iapFoldLimit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPay_mode() {
        return this.pay_mode;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getVipFoldLimit() {
        return this.vipFoldLimit;
    }

    @Nullable
    public final List<Integer> component41() {
        return this.module_sort;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final ButtonBean getAdv_unlock_module() {
        return this.adv_unlock_module;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final ButtonBean getEarn_reward_module() {
        return this.earn_reward_module;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final VipOuterDisplayInfo getVipOuterDisplay() {
        return this.vipOuterDisplay;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final boolean getUnlockProcessRevert() {
        return this.unlockProcessRevert;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getVipOffDiscountText() {
        return this.vipOffDiscountText;
    }

    @Nullable
    /* JADX INFO: renamed from: component47, reason: from getter */
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> component48() {
        return this.claimable_subscription_coupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShort_unlock_flow() {
        return this.short_unlock_flow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUnlock_process() {
        return this.unlock_process;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnlock_panel_mode() {
        return this.unlock_panel_mode;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @NotNull
    public final UnlockModelBean copy(boolean isServiceData, boolean is_third_pay_blocked, int unlock_flow, int pay_mode, boolean short_unlock_flow, int unlock_process, int unlock_panel_mode, @Nullable String vipBenefitTitle, @Nullable String adVipBenefitTitle, @Nullable List<VipSkuDetail> vip_list, @Nullable List<VipSkuDetail> adVipList, int defaultTab, @NotNull List<SkuDetail> fast_pay_list, @NotNull List<? extends SkuDetail> fast_pay_list_paypal, boolean auto_unlock_panel_switch, boolean adv_unlock_guid_pop_switch, @Nullable List<BookInfoBean> vip_book_list, @Nullable String store_tips, @Nullable String activity_type, @Nullable String activity_name, @Nullable AdUnlockGuidePopBean adUnlockPop, @NotNull UnlockPanelBean unlockPanel, @Nullable String fastPayTitle, @Nullable String fastPaySubTitle, @Nullable String iapTitle, @Nullable String iapSubTitle, @Nullable String vipTitle, @Nullable String vipSubTitle, @Nullable String vipPromoSubTitle, @Nullable String fastPayPriceTitle, int iapVipSort, int rewardsGuideLimitCount, @Nullable List<? extends SkuDetail> optionIapList, @Nullable List<? extends SkuDetail> optionIapListPaypal, @Nullable String iapViewAll, @Nullable VipSneakPeekBean vipSneakPeek, int uiStyle, @Nullable IAPGiftInfo iapGiftInfo, int iapFoldLimit, int vipFoldLimit, @Nullable List<Integer> module_sort, @Nullable ButtonBean adv_unlock_module, @Nullable ButtonBean earn_reward_module, @Nullable VipOuterDisplayInfo vipOuterDisplay, boolean unlockProcessRevert, @Nullable String vipOffDiscountText, @Nullable PayPromotionInfo third_pay_promo, @Nullable List<SubscriptionCouponInfo> claimable_subscription_coupons, @Nullable Integer popupBundleSwitch) {
        fast_pay_list.getClass();
        fast_pay_list_paypal.getClass();
        unlockPanel.getClass();
        return new UnlockModelBean(isServiceData, is_third_pay_blocked, unlock_flow, pay_mode, short_unlock_flow, unlock_process, unlock_panel_mode, vipBenefitTitle, adVipBenefitTitle, vip_list, adVipList, defaultTab, fast_pay_list, fast_pay_list_paypal, auto_unlock_panel_switch, adv_unlock_guid_pop_switch, vip_book_list, store_tips, activity_type, activity_name, adUnlockPop, unlockPanel, fastPayTitle, fastPaySubTitle, iapTitle, iapSubTitle, vipTitle, vipSubTitle, vipPromoSubTitle, fastPayPriceTitle, iapVipSort, rewardsGuideLimitCount, optionIapList, optionIapListPaypal, iapViewAll, vipSneakPeek, uiStyle, iapGiftInfo, iapFoldLimit, vipFoldLimit, module_sort, adv_unlock_module, earn_reward_module, vipOuterDisplay, unlockProcessRevert, vipOffDiscountText, third_pay_promo, claimable_subscription_coupons, popupBundleSwitch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockModelBean)) {
            return false;
        }
        UnlockModelBean unlockModelBean = (UnlockModelBean) other;
        return this.isServiceData == unlockModelBean.isServiceData && this.is_third_pay_blocked == unlockModelBean.is_third_pay_blocked && this.unlock_flow == unlockModelBean.unlock_flow && this.pay_mode == unlockModelBean.pay_mode && this.short_unlock_flow == unlockModelBean.short_unlock_flow && this.unlock_process == unlockModelBean.unlock_process && this.unlock_panel_mode == unlockModelBean.unlock_panel_mode && Intrinsics.b(this.vipBenefitTitle, unlockModelBean.vipBenefitTitle) && Intrinsics.b(this.adVipBenefitTitle, unlockModelBean.adVipBenefitTitle) && Intrinsics.b(this.vip_list, unlockModelBean.vip_list) && Intrinsics.b(this.adVipList, unlockModelBean.adVipList) && this.defaultTab == unlockModelBean.defaultTab && Intrinsics.b(this.fast_pay_list, unlockModelBean.fast_pay_list) && Intrinsics.b(this.fast_pay_list_paypal, unlockModelBean.fast_pay_list_paypal) && this.auto_unlock_panel_switch == unlockModelBean.auto_unlock_panel_switch && this.adv_unlock_guid_pop_switch == unlockModelBean.adv_unlock_guid_pop_switch && Intrinsics.b(this.vip_book_list, unlockModelBean.vip_book_list) && Intrinsics.b(this.store_tips, unlockModelBean.store_tips) && Intrinsics.b(this.activity_type, unlockModelBean.activity_type) && Intrinsics.b(this.activity_name, unlockModelBean.activity_name) && Intrinsics.b(this.adUnlockPop, unlockModelBean.adUnlockPop) && Intrinsics.b(this.unlockPanel, unlockModelBean.unlockPanel) && Intrinsics.b(this.fastPayTitle, unlockModelBean.fastPayTitle) && Intrinsics.b(this.fastPaySubTitle, unlockModelBean.fastPaySubTitle) && Intrinsics.b(this.iapTitle, unlockModelBean.iapTitle) && Intrinsics.b(this.iapSubTitle, unlockModelBean.iapSubTitle) && Intrinsics.b(this.vipTitle, unlockModelBean.vipTitle) && Intrinsics.b(this.vipSubTitle, unlockModelBean.vipSubTitle) && Intrinsics.b(this.vipPromoSubTitle, unlockModelBean.vipPromoSubTitle) && Intrinsics.b(this.fastPayPriceTitle, unlockModelBean.fastPayPriceTitle) && this.iapVipSort == unlockModelBean.iapVipSort && this.rewardsGuideLimitCount == unlockModelBean.rewardsGuideLimitCount && Intrinsics.b(this.optionIapList, unlockModelBean.optionIapList) && Intrinsics.b(this.optionIapListPaypal, unlockModelBean.optionIapListPaypal) && Intrinsics.b(this.iapViewAll, unlockModelBean.iapViewAll) && Intrinsics.b(this.vipSneakPeek, unlockModelBean.vipSneakPeek) && this.uiStyle == unlockModelBean.uiStyle && Intrinsics.b(this.iapGiftInfo, unlockModelBean.iapGiftInfo) && this.iapFoldLimit == unlockModelBean.iapFoldLimit && this.vipFoldLimit == unlockModelBean.vipFoldLimit && Intrinsics.b(this.module_sort, unlockModelBean.module_sort) && Intrinsics.b(this.adv_unlock_module, unlockModelBean.adv_unlock_module) && Intrinsics.b(this.earn_reward_module, unlockModelBean.earn_reward_module) && Intrinsics.b(this.vipOuterDisplay, unlockModelBean.vipOuterDisplay) && this.unlockProcessRevert == unlockModelBean.unlockProcessRevert && Intrinsics.b(this.vipOffDiscountText, unlockModelBean.vipOffDiscountText) && Intrinsics.b(this.third_pay_promo, unlockModelBean.third_pay_promo) && Intrinsics.b(this.claimable_subscription_coupons, unlockModelBean.claimable_subscription_coupons) && Intrinsics.b(this.popupBundleSwitch, unlockModelBean.popupBundleSwitch);
    }

    @Nullable
    public final String getActivity_name() {
        return this.activity_name;
    }

    @Nullable
    public final String getActivity_type() {
        return this.activity_type;
    }

    @Nullable
    public final AdUnlockGuidePopBean getAdUnlockPop() {
        return this.adUnlockPop;
    }

    @Nullable
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getAdVipList() {
        return this.adVipList;
    }

    public final boolean getAdv_unlock_guid_pop_switch() {
        return this.adv_unlock_guid_pop_switch;
    }

    @Nullable
    public final ButtonBean getAdv_unlock_module() {
        return this.adv_unlock_module;
    }

    public final boolean getAuto_unlock_panel_switch() {
        return this.auto_unlock_panel_switch;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> getClaimable_subscription_coupons() {
        return this.claimable_subscription_coupons;
    }

    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    public final ButtonBean getEarn_reward_module() {
        return this.earn_reward_module;
    }

    @Nullable
    public final String getFastPayPriceTitle() {
        return this.fastPayPriceTitle;
    }

    @Nullable
    public final String getFastPaySubTitle() {
        return this.fastPaySubTitle;
    }

    @Nullable
    public final String getFastPayTitle() {
        return this.fastPayTitle;
    }

    @NotNull
    public final List<SkuDetail> getFast_pay_list() {
        return this.fast_pay_list;
    }

    @NotNull
    public final List<SkuDetail> getFast_pay_list_paypal() {
        return this.fast_pay_list_paypal;
    }

    public final int getIapFoldLimit() {
        return this.iapFoldLimit;
    }

    @Nullable
    public final IAPGiftInfo getIapGiftInfo() {
        return this.iapGiftInfo;
    }

    @Nullable
    public final String getIapSubTitle() {
        return this.iapSubTitle;
    }

    @Nullable
    public final String getIapTitle() {
        return this.iapTitle;
    }

    @Nullable
    public final String getIapViewAll() {
        return this.iapViewAll;
    }

    public final int getIapVipSort() {
        return this.iapVipSort;
    }

    @Nullable
    public final List<Integer> getModule_sort() {
        return this.module_sort;
    }

    @Nullable
    public final List<SkuDetail> getOptionIapList() {
        return this.optionIapList;
    }

    @Nullable
    public final List<SkuDetail> getOptionIapListPaypal() {
        return this.optionIapListPaypal;
    }

    public final int getPay_mode() {
        return this.pay_mode;
    }

    @Nullable
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    public final int getRewardsGuideLimitCount() {
        return this.rewardsGuideLimitCount;
    }

    public final boolean getShort_unlock_flow() {
        return this.short_unlock_flow;
    }

    @Nullable
    public final String getStore_tips() {
        return this.store_tips;
    }

    @Nullable
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    @NotNull
    public final UnlockPanelBean getUnlockPanel() {
        return this.unlockPanel;
    }

    public final boolean getUnlockProcessRevert() {
        return this.unlockProcessRevert;
    }

    public final int getUnlock_flow() {
        return this.unlock_flow;
    }

    public final int getUnlock_panel_mode() {
        return this.unlock_panel_mode;
    }

    public final int getUnlock_process() {
        return this.unlock_process;
    }

    @Nullable
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    public final int getVipFoldLimit() {
        return this.vipFoldLimit;
    }

    @Nullable
    public final String getVipOffDiscountText() {
        return this.vipOffDiscountText;
    }

    @Nullable
    public final VipOuterDisplayInfo getVipOuterDisplay() {
        return this.vipOuterDisplay;
    }

    @Nullable
    public final String getVipPromoSubTitle() {
        return this.vipPromoSubTitle;
    }

    @Nullable
    public final VipSneakPeekBean getVipSneakPeek() {
        return this.vipSneakPeek;
    }

    @Nullable
    public final String getVipSubTitle() {
        return this.vipSubTitle;
    }

    @Nullable
    public final String getVipTitle() {
        return this.vipTitle;
    }

    @Nullable
    public final List<BookInfoBean> getVip_book_list() {
        return this.vip_book_list;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    public int hashCode() {
        int iD = ij6.d(this.unlock_panel_mode, ij6.d(this.unlock_process, qub.a(ij6.d(this.pay_mode, ij6.d(this.unlock_flow, qub.a(Boolean.hashCode(this.isServiceData) * 31, 31, this.is_third_pay_blocked), 31), 31), 31, this.short_unlock_flow), 31), 31);
        String str = this.vipBenefitTitle;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adVipBenefitTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<VipSkuDetail> list = this.vip_list;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<VipSkuDetail> list2 = this.adVipList;
        int iA = qub.a(qub.a(dv9.a(dv9.a(ij6.d(this.defaultTab, (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31, this.fast_pay_list), 31, this.fast_pay_list_paypal), 31, this.auto_unlock_panel_switch), 31, this.adv_unlock_guid_pop_switch);
        List<BookInfoBean> list3 = this.vip_book_list;
        int iHashCode4 = (iA + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.store_tips;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.activity_type;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.activity_name;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AdUnlockGuidePopBean adUnlockGuidePopBean = this.adUnlockPop;
        int iHashCode8 = (this.unlockPanel.hashCode() + ((iHashCode7 + (adUnlockGuidePopBean == null ? 0 : adUnlockGuidePopBean.hashCode())) * 31)) * 31;
        String str6 = this.fastPayTitle;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.fastPaySubTitle;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.iapTitle;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.iapSubTitle;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.vipTitle;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.vipSubTitle;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.vipPromoSubTitle;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.fastPayPriceTitle;
        int iD2 = ij6.d(this.rewardsGuideLimitCount, ij6.d(this.iapVipSort, (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31, 31), 31);
        List<? extends SkuDetail> list4 = this.optionIapList;
        int iHashCode16 = (iD2 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<? extends SkuDetail> list5 = this.optionIapListPaypal;
        int iHashCode17 = (iHashCode16 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str14 = this.iapViewAll;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        VipSneakPeekBean vipSneakPeekBean = this.vipSneakPeek;
        int iD3 = ij6.d(this.uiStyle, (iHashCode18 + (vipSneakPeekBean == null ? 0 : vipSneakPeekBean.hashCode())) * 31, 31);
        IAPGiftInfo iAPGiftInfo = this.iapGiftInfo;
        int iD4 = ij6.d(this.vipFoldLimit, ij6.d(this.iapFoldLimit, (iD3 + (iAPGiftInfo == null ? 0 : iAPGiftInfo.hashCode())) * 31, 31), 31);
        List<Integer> list6 = this.module_sort;
        int iHashCode19 = (iD4 + (list6 == null ? 0 : list6.hashCode())) * 31;
        ButtonBean buttonBean = this.adv_unlock_module;
        int iHashCode20 = (iHashCode19 + (buttonBean == null ? 0 : buttonBean.hashCode())) * 31;
        ButtonBean buttonBean2 = this.earn_reward_module;
        int iHashCode21 = (iHashCode20 + (buttonBean2 == null ? 0 : buttonBean2.hashCode())) * 31;
        VipOuterDisplayInfo vipOuterDisplayInfo = this.vipOuterDisplay;
        int iA2 = qub.a((iHashCode21 + (vipOuterDisplayInfo == null ? 0 : vipOuterDisplayInfo.hashCode())) * 31, 31, this.unlockProcessRevert);
        String str15 = this.vipOffDiscountText;
        int iHashCode22 = (iA2 + (str15 == null ? 0 : str15.hashCode())) * 31;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        int iHashCode23 = (iHashCode22 + (payPromotionInfo == null ? 0 : payPromotionInfo.hashCode())) * 31;
        List<SubscriptionCouponInfo> list7 = this.claimable_subscription_coupons;
        int iHashCode24 = (iHashCode23 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Integer num = this.popupBundleSwitch;
        return iHashCode24 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isServiceData() {
        return this.isServiceData;
    }

    public final boolean is_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    public final void setAdVipBenefitTitle(@Nullable String str) {
        this.adVipBenefitTitle = str;
    }

    public final void setAdVipList(@Nullable List<VipSkuDetail> list) {
        this.adVipList = list;
    }

    public final void setAuto_unlock_panel_switch(boolean z) {
        this.auto_unlock_panel_switch = z;
    }

    public final void setClaimable_subscription_coupons(@Nullable List<SubscriptionCouponInfo> list) {
        this.claimable_subscription_coupons = list;
    }

    public final void setFast_pay_list(@NotNull List<SkuDetail> list) {
        list.getClass();
        this.fast_pay_list = list;
    }

    public final void setFast_pay_list_paypal(@NotNull List<? extends SkuDetail> list) {
        list.getClass();
        this.fast_pay_list_paypal = list;
    }

    public final void setIapViewAll(@Nullable String str) {
        this.iapViewAll = str;
    }

    public final void setOptionIapList(@Nullable List<? extends SkuDetail> list) {
        this.optionIapList = list;
    }

    public final void setOptionIapListPaypal(@Nullable List<? extends SkuDetail> list) {
        this.optionIapListPaypal = list;
    }

    public final void setPay_mode(int i2) {
        this.pay_mode = i2;
    }

    public final void setServiceData(boolean z) {
        this.isServiceData = z;
    }

    public final void setThird_pay_promo(@Nullable PayPromotionInfo payPromotionInfo) {
        this.third_pay_promo = payPromotionInfo;
    }

    public final void setVipBenefitTitle(@Nullable String str) {
        this.vipBenefitTitle = str;
    }

    public final void setVipSneakPeek(@Nullable VipSneakPeekBean vipSneakPeekBean) {
        this.vipSneakPeek = vipSneakPeekBean;
    }

    public final void setVip_list(@Nullable List<VipSkuDetail> list) {
        this.vip_list = list;
    }

    public final void set_third_pay_blocked(boolean z) {
        this.is_third_pay_blocked = z;
    }

    @NotNull
    public String toString() {
        boolean z = this.isServiceData;
        boolean z2 = this.is_third_pay_blocked;
        int i2 = this.unlock_flow;
        int i3 = this.pay_mode;
        boolean z3 = this.short_unlock_flow;
        int i4 = this.unlock_process;
        int i5 = this.unlock_panel_mode;
        String str = this.vipBenefitTitle;
        String str2 = this.adVipBenefitTitle;
        List<VipSkuDetail> list = this.vip_list;
        List<VipSkuDetail> list2 = this.adVipList;
        int i6 = this.defaultTab;
        List<SkuDetail> list3 = this.fast_pay_list;
        List<? extends SkuDetail> list4 = this.fast_pay_list_paypal;
        boolean z4 = this.auto_unlock_panel_switch;
        boolean z5 = this.adv_unlock_guid_pop_switch;
        List<BookInfoBean> list5 = this.vip_book_list;
        String str3 = this.store_tips;
        String str4 = this.activity_type;
        String str5 = this.activity_name;
        AdUnlockGuidePopBean adUnlockGuidePopBean = this.adUnlockPop;
        UnlockPanelBean unlockPanelBean = this.unlockPanel;
        String str6 = this.fastPayTitle;
        String str7 = this.fastPaySubTitle;
        String str8 = this.iapTitle;
        String str9 = this.iapSubTitle;
        String str10 = this.vipTitle;
        String str11 = this.vipSubTitle;
        String str12 = this.vipPromoSubTitle;
        String str13 = this.fastPayPriceTitle;
        int i7 = this.iapVipSort;
        int i8 = this.rewardsGuideLimitCount;
        List<? extends SkuDetail> list6 = this.optionIapList;
        List<? extends SkuDetail> list7 = this.optionIapListPaypal;
        String str14 = this.iapViewAll;
        VipSneakPeekBean vipSneakPeekBean = this.vipSneakPeek;
        int i9 = this.uiStyle;
        IAPGiftInfo iAPGiftInfo = this.iapGiftInfo;
        int i10 = this.iapFoldLimit;
        int i11 = this.vipFoldLimit;
        List<Integer> list8 = this.module_sort;
        ButtonBean buttonBean = this.adv_unlock_module;
        ButtonBean buttonBean2 = this.earn_reward_module;
        VipOuterDisplayInfo vipOuterDisplayInfo = this.vipOuterDisplay;
        boolean z6 = this.unlockProcessRevert;
        String str15 = this.vipOffDiscountText;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        List<SubscriptionCouponInfo> list9 = this.claimable_subscription_coupons;
        Integer num = this.popupBundleSwitch;
        StringBuilder sb = new StringBuilder("UnlockModelBean(isServiceData=");
        sb.append(z);
        sb.append(", is_third_pay_blocked=");
        sb.append(z2);
        sb.append(", unlock_flow=");
        dv9.r(i2, i3, ", pay_mode=", ", short_unlock_flow=", sb);
        sb.append(z3);
        sb.append(", unlock_process=");
        sb.append(i4);
        sb.append(", unlock_panel_mode=");
        y02.p(i5, ", vipBenefitTitle=", str, ", adVipBenefitTitle=", sb);
        js1.t(sb, str2, ", vip_list=", list, ", adVipList=");
        sb.append(list2);
        sb.append(", defaultTab=");
        sb.append(i6);
        sb.append(", fast_pay_list=");
        sb.append(list3);
        sb.append(", fast_pay_list_paypal=");
        sb.append(list4);
        sb.append(", auto_unlock_panel_switch=");
        sb.append(z4);
        sb.append(", adv_unlock_guid_pop_switch=");
        sb.append(z5);
        sb.append(", vip_book_list=");
        sb.append(list5);
        sb.append(", store_tips=");
        sb.append(str3);
        sb.append(", activity_type=");
        dv9.x(sb, str4, ", activity_name=", str5, ", adUnlockPop=");
        sb.append(adUnlockGuidePopBean);
        sb.append(", unlockPanel=");
        sb.append(unlockPanelBean);
        sb.append(", fastPayTitle=");
        dv9.x(sb, str6, ", fastPaySubTitle=", str7, ", iapTitle=");
        dv9.x(sb, str8, ", iapSubTitle=", str9, ", vipTitle=");
        dv9.x(sb, str10, ", vipSubTitle=", str11, ", vipPromoSubTitle=");
        dv9.x(sb, str12, ", fastPayPriceTitle=", str13, ", iapVipSort=");
        dv9.r(i7, i8, ", rewardsGuideLimitCount=", ", optionIapList=", sb);
        sb.append(list6);
        sb.append(", optionIapListPaypal=");
        sb.append(list7);
        sb.append(", iapViewAll=");
        sb.append(str14);
        sb.append(", vipSneakPeek=");
        sb.append(vipSneakPeekBean);
        sb.append(", uiStyle=");
        sb.append(i9);
        sb.append(", iapGiftInfo=");
        sb.append(iAPGiftInfo);
        sb.append(", iapFoldLimit=");
        dv9.r(i10, i11, ", vipFoldLimit=", ", module_sort=", sb);
        sb.append(list8);
        sb.append(", adv_unlock_module=");
        sb.append(buttonBean);
        sb.append(", earn_reward_module=");
        sb.append(buttonBean2);
        sb.append(", vipOuterDisplay=");
        sb.append(vipOuterDisplayInfo);
        sb.append(", unlockProcessRevert=");
        sb.append(z6);
        sb.append(", vipOffDiscountText=");
        sb.append(str15);
        sb.append(", third_pay_promo=");
        sb.append(payPromotionInfo);
        sb.append(", claimable_subscription_coupons=");
        sb.append(list9);
        sb.append(", popupBundleSwitch=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public UnlockModelBean(boolean z, boolean z2, int i2, int i3, boolean z3, int i4, int i5, @Nullable String str, @Nullable String str2, @Nullable List<VipSkuDetail> list, @Nullable List<VipSkuDetail> list2, int i6, @NotNull List<SkuDetail> list3, @NotNull List<? extends SkuDetail> list4, boolean z4, boolean z5, @Nullable List<BookInfoBean> list5, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable AdUnlockGuidePopBean adUnlockGuidePopBean, @NotNull UnlockPanelBean unlockPanelBean, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, int i7, int i8, @Nullable List<? extends SkuDetail> list6, @Nullable List<? extends SkuDetail> list7, @Nullable String str14, @Nullable VipSneakPeekBean vipSneakPeekBean, int i9, @Nullable IAPGiftInfo iAPGiftInfo, int i10, int i11, @Nullable List<Integer> list8, @Nullable ButtonBean buttonBean, @Nullable ButtonBean buttonBean2, @Nullable VipOuterDisplayInfo vipOuterDisplayInfo, boolean z6, @Nullable String str15, @Nullable PayPromotionInfo payPromotionInfo, @Nullable List<SubscriptionCouponInfo> list9, @Nullable Integer num) {
        list3.getClass();
        list4.getClass();
        unlockPanelBean.getClass();
        this.isServiceData = z;
        this.is_third_pay_blocked = z2;
        this.unlock_flow = i2;
        this.pay_mode = i3;
        this.short_unlock_flow = z3;
        this.unlock_process = i4;
        this.unlock_panel_mode = i5;
        this.vipBenefitTitle = str;
        this.adVipBenefitTitle = str2;
        this.vip_list = list;
        this.adVipList = list2;
        this.defaultTab = i6;
        this.fast_pay_list = list3;
        this.fast_pay_list_paypal = list4;
        this.auto_unlock_panel_switch = z4;
        this.adv_unlock_guid_pop_switch = z5;
        this.vip_book_list = list5;
        this.store_tips = str3;
        this.activity_type = str4;
        this.activity_name = str5;
        this.adUnlockPop = adUnlockGuidePopBean;
        this.unlockPanel = unlockPanelBean;
        this.fastPayTitle = str6;
        this.fastPaySubTitle = str7;
        this.iapTitle = str8;
        this.iapSubTitle = str9;
        this.vipTitle = str10;
        this.vipSubTitle = str11;
        this.vipPromoSubTitle = str12;
        this.fastPayPriceTitle = str13;
        this.iapVipSort = i7;
        this.rewardsGuideLimitCount = i8;
        this.optionIapList = list6;
        this.optionIapListPaypal = list7;
        this.iapViewAll = str14;
        this.vipSneakPeek = vipSneakPeekBean;
        this.uiStyle = i9;
        this.iapGiftInfo = iAPGiftInfo;
        this.iapFoldLimit = i10;
        this.vipFoldLimit = i11;
        this.module_sort = list8;
        this.adv_unlock_module = buttonBean;
        this.earn_reward_module = buttonBean2;
        this.vipOuterDisplay = vipOuterDisplayInfo;
        this.unlockProcessRevert = z6;
        this.vipOffDiscountText = str15;
        this.third_pay_promo = payPromotionInfo;
        this.claimable_subscription_coupons = list9;
        this.popupBundleSwitch = num;
    }

    public UnlockModelBean() {
        this(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
    }
}
