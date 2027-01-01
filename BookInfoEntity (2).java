package com.crazymaple.reelshort.common.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EarlyAccessDescBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.ji1;
import defpackage.nn4;
import defpackage.sp4;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0000\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BÇ\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b\u0012\b\b\u0002\u0010\"\u001a\u00020\u0006\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0003¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u00020(2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b2\u0010-J\u0011\u00103\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b3\u0010-J\u0011\u00104\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b4\u0010-J\u0011\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b8\u0010-J\u0017\u00109\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010:J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010?J\u0017\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010;H\u0016¢\u0006\u0004\bB\u0010:J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010?J\u0011\u0010D\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bD\u0010-J\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010?J\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010?J\u0017\u0010K\u001a\u00020G2\u0006\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010IJ\u000f\u0010L\u001a\u00020\u000eH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000eH\u0016¢\u0006\u0004\bN\u0010MJ\u0011\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bP\u0010QJ\u0011\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bX\u0010-J\u0012\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bY\u0010-J\u0010\u0010Z\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bZ\u0010?J\u0012\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b[\u0010-J\u0012\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\\\u0010-J\u0012\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b]\u0010-J\u0018\u0010^\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b^\u0010:J\u0010\u0010_\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b_\u0010MJ\u0010\u0010`\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b`\u0010MJ\u0010\u0010a\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\ba\u0010MJ\u0012\u0010b\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bb\u0010cJ\u0012\u0010d\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bd\u0010cJ\u0018\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\be\u0010:J\u0012\u0010f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bh\u0010-J\u0010\u0010i\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bi\u0010?J\u0012\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bj\u0010-J\u0012\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bk\u0010-J\u0010\u0010l\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bl\u0010?J\u0018\u0010m\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bm\u0010:J\u0010\u0010n\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bn\u0010?J\u0018\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bo\u0010:J\u0018\u0010p\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bp\u0010:J\u0010\u0010q\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bq\u0010?J\u0010\u0010r\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\br\u0010?J\u0010\u0010s\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bs\u0010?J\u0012\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bt\u0010-J\u0012\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bu\u0010-J\u0012\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bv\u0010-J\u0010\u0010w\u001a\u00020(HÆ\u0003¢\u0006\u0004\bw\u0010xJþ\u0002\u0010y\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00062\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\b\b\u0002\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010)\u001a\u00020(HÆ\u0001¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b{\u0010-J\u0010\u0010|\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b|\u0010?J\u001b\u0010\u007f\u001a\u00020(2\b\u0010~\u001a\u0004\u0018\u00010}HÖ\u0003¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010-R\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010\u0081\u0001\u001a\u0005\b\u0083\u0001\u0010-R\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010?R\u001b\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u0081\u0001\u001a\u0005\b\u0086\u0001\u0010-R\u001b\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\t\u0010\u0081\u0001\u001a\u0005\b\u0087\u0001\u0010-R\u001b\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\n\u0010\u0081\u0001\u001a\u0005\b\u0088\u0001\u0010-R!\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\r\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u0010:R\u0019\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010MR&\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u008b\u0001\u001a\u0005\b\u008d\u0001\u0010M\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u008b\u0001\u001a\u0005\b\u0090\u0001\u0010M\"\u0006\b\u0091\u0001\u0010\u008f\u0001R\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\u000e\n\u0005\b\u0012\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010cR\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\u000e\n\u0005\b\u0013\u0010\u0092\u0001\u001a\u0005\b\u0094\u0001\u0010cR!\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010\u0089\u0001\u001a\u0005\b\u0095\u0001\u0010:R\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010gR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0016\u0010\u0081\u0001\u001a\u0005\b\u0098\u0001\u0010-R\u0019\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010\u0084\u0001\u001a\u0005\b\u0099\u0001\u0010?R\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010\u0081\u0001\u001a\u0005\b\u009a\u0001\u0010-R\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010\u0081\u0001\u001a\u0005\b\u009b\u0001\u0010-R\u0019\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u0084\u0001\u001a\u0005\b\u009c\u0001\u0010?R!\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010\u0089\u0001\u001a\u0005\b\u009d\u0001\u0010:R$\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u001d\u0010\u0084\u0001\u001a\u0004\b\u001d\u0010?\"\u0005\b\u009e\u0001\u0010IR$\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010\u0089\u0001\u001a\u0005\b\u009f\u0001\u0010:R!\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b!\u0010\u0089\u0001\u001a\u0005\b \u0001\u0010:R%\u0010\"\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\"\u0010\u0084\u0001\u001a\u0005\b¡\u0001\u0010?\"\u0005\b¢\u0001\u0010IR\u001c\u0010#\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0084\u0001\u001a\u0005\b£\u0001\u0010?R\u001c\u0010$\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010\u0084\u0001\u001a\u0005\b¤\u0001\u0010?R\u001b\u0010%\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b%\u0010\u0081\u0001\u001a\u0005\b¥\u0001\u0010-R\u001e\u0010&\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0081\u0001\u001a\u0005\b¦\u0001\u0010-R\u001e\u0010'\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0081\u0001\u001a\u0005\b§\u0001\u0010-R\u0019\u0010)\u001a\u00020(8\u0006¢\u0006\u000e\n\u0005\b)\u0010¨\u0001\u001a\u0005\b©\u0001\u0010x¨\u0006ª\u0001"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lsp4;", "", "book_id", "t_book_id", "", "book_type", "book_title", "book_pic", "special_desc", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "tag_list", "", "read_num", "collect_num", "total_words", "update_chapters", "update_time", "update_week", "update_status", "updateScheduleText", NotificationCompat.CATEGORY_STATUS, "book_share_url", "last_read_chapter_id", "chapter_count", "Lcom/crazymaple/reelshort/common/bean/BookCatalog;", "chapter_list", "is_collect", "Lcom/crazymaple/reelshort/common/bean/BookVolumeEntity;", "volumeList", "Lcom/crazymaple/reelshort/novel/manager/ThemeColor;", "reader_color_settings", "currentPage", "totalPages", "menuVersion", "publisher", "vipOffDiscountText", "iconPic", "", "iap_open_switch", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJJLjava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/util/List;ILjava/util/List;Ljava/util/List;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getUpdateStatusDesc", "()Ljava/lang/String;", "curPage", "pageSize", "isLoadFinished", "(II)Z", "getBookId", "getBookPic", "getBookTitle", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRankTag", "()Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getSpecialDesc", "getTagList", "()Ljava/util/List;", "", "Lcom/newleaf/app/android/victor/player/bean/Cast;", "getICast", "getChapterCount", "()I", "getBookType", "Lnn4;", "getICatalogList", "isPreview", "getTBookId", "isCollect", "value", "", "setCollect", "(I)V", "getCollectCount", "setCollectCount", "getReadCount", "()J", "getHotCount", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "getCurBaseEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "getSneakPeekDescription", "()Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKoreanRating", "()Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/lang/Long;", "component12", "component13", "component14", "()Ljava/lang/Integer;", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJJLjava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/util/List;ILjava/util/List;Ljava/util/List;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "getT_book_id", "I", "getBook_type", "getBook_title", "getBook_pic", "getSpecial_desc", "Ljava/util/List;", "getTag_list", "J", "getRead_num", "getCollect_num", "setCollect_num", "(J)V", "getTotal_words", "setTotal_words", "Ljava/lang/Long;", "getUpdate_chapters", "getUpdate_time", "getUpdate_week", "Ljava/lang/Integer;", "getUpdate_status", "getUpdateScheduleText", "getStatus", "getBook_share_url", "getLast_read_chapter_id", "getChapter_count", "getChapter_list", "set_collect", "getVolumeList", "getReader_color_settings", "getCurrentPage", "setCurrentPage", "getTotalPages", "getMenuVersion", "getPublisher", "getVipOffDiscountText", "getIconPic", "Z", "getIap_open_switch", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookInfoEntity extends BaseBean implements sp4 {

    @NotNull
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_share_url;

    @Nullable
    private final String book_title;
    private final int book_type;
    private final int chapter_count;

    @Nullable
    private final List<BookCatalog> chapter_list;
    private long collect_num;

    @SerializedName("current_page")
    private int currentPage;
    private final boolean iap_open_switch;

    @SerializedName("icon_pic")
    @Nullable
    private final String iconPic;
    private int is_collect;

    @Nullable
    private final String last_read_chapter_id;

    @SerializedName("menu_version")
    private final int menuVersion;

    @Nullable
    private final String publisher;
    private final long read_num;

    @Nullable
    private final List<ThemeColor> reader_color_settings;

    @Nullable
    private final String special_desc;
    private final int status;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final List<TagBean> tag_list;

    @SerializedName("total_pages")
    private final int totalPages;
    private long total_words;

    @SerializedName("update_schedule_text")
    @Nullable
    private final String updateScheduleText;

    @Nullable
    private final Long update_chapters;

    @Nullable
    private final Integer update_status;

    @Nullable
    private final Long update_time;

    @Nullable
    private final List<Integer> update_week;

    @SerializedName("vip_off_discount_text")
    @Nullable
    private final String vipOffDiscountText;

    @SerializedName("volume_list")
    @Nullable
    private final List<BookVolumeEntity> volumeList;

    public /* synthetic */ BookInfoEntity(String str, String str2, int i2, String str3, String str4, String str5, List list, long j, long j2, long j3, Long l, Long l2, List list2, Integer num, String str6, int i3, String str7, String str8, int i4, List list3, int i5, List list4, List list5, int i6, int i7, int i8, String str9, String str10, String str11, boolean z, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i2, str3, str4, str5, list, j, j2, j3, l, l2, list2, num, str6, i3, str7, str8, i4, list3, (i9 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? 0 : i5, list4, list5, (i9 & 8388608) != 0 ? 0 : i6, (i9 & 16777216) != 0 ? 0 : i7, (i9 & 33554432) != 0 ? 0 : i8, (i9 & 67108864) != 0 ? null : str9, (i9 & 134217728) != 0 ? null : str10, (i9 & 268435456) != 0 ? null : str11, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookInfoEntity copy$default(BookInfoEntity bookInfoEntity, String str, String str2, int i2, String str3, String str4, String str5, List list, long j, long j2, long j3, Long l, Long l2, List list2, Integer num, String str6, int i3, String str7, String str8, int i4, List list3, int i5, List list4, List list5, int i6, int i7, int i8, String str9, String str10, String str11, boolean z, int i9, Object obj) {
        boolean z2;
        String str12;
        String str13 = (i9 & 1) != 0 ? bookInfoEntity.book_id : str;
        String str14 = (i9 & 2) != 0 ? bookInfoEntity.t_book_id : str2;
        int i10 = (i9 & 4) != 0 ? bookInfoEntity.book_type : i2;
        String str15 = (i9 & 8) != 0 ? bookInfoEntity.book_title : str3;
        String str16 = (i9 & 16) != 0 ? bookInfoEntity.book_pic : str4;
        String str17 = (i9 & 32) != 0 ? bookInfoEntity.special_desc : str5;
        List list6 = (i9 & 64) != 0 ? bookInfoEntity.tag_list : list;
        long j4 = (i9 & 128) != 0 ? bookInfoEntity.read_num : j;
        long j5 = (i9 & 256) != 0 ? bookInfoEntity.collect_num : j2;
        long j6 = (i9 & 512) != 0 ? bookInfoEntity.total_words : j3;
        Long l3 = (i9 & 1024) != 0 ? bookInfoEntity.update_chapters : l;
        String str18 = str13;
        Long l4 = (i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookInfoEntity.update_time : l2;
        List list7 = (i9 & 4096) != 0 ? bookInfoEntity.update_week : list2;
        Integer num2 = (i9 & 8192) != 0 ? bookInfoEntity.update_status : num;
        String str19 = (i9 & 16384) != 0 ? bookInfoEntity.updateScheduleText : str6;
        int i11 = (i9 & 32768) != 0 ? bookInfoEntity.status : i3;
        String str20 = (i9 & 65536) != 0 ? bookInfoEntity.book_share_url : str7;
        String str21 = (i9 & 131072) != 0 ? bookInfoEntity.last_read_chapter_id : str8;
        int i12 = (i9 & 262144) != 0 ? bookInfoEntity.chapter_count : i4;
        List list8 = (i9 & 524288) != 0 ? bookInfoEntity.chapter_list : list3;
        int i13 = (i9 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? bookInfoEntity.is_collect : i5;
        List list9 = (i9 & 2097152) != 0 ? bookInfoEntity.volumeList : list4;
        List list10 = (i9 & 4194304) != 0 ? bookInfoEntity.reader_color_settings : list5;
        int i14 = (i9 & 8388608) != 0 ? bookInfoEntity.currentPage : i6;
        int i15 = (i9 & 16777216) != 0 ? bookInfoEntity.totalPages : i7;
        int i16 = (i9 & 33554432) != 0 ? bookInfoEntity.menuVersion : i8;
        String str22 = (i9 & 67108864) != 0 ? bookInfoEntity.publisher : str9;
        String str23 = (i9 & 134217728) != 0 ? bookInfoEntity.vipOffDiscountText : str10;
        String str24 = (i9 & 268435456) != 0 ? bookInfoEntity.iconPic : str11;
        if ((i9 & 536870912) != 0) {
            str12 = str24;
            z2 = bookInfoEntity.iap_open_switch;
        } else {
            z2 = z;
            str12 = str24;
        }
        return bookInfoEntity.copy(str18, str14, i10, str15, str16, str17, list6, j4, j5, j6, l3, l4, list7, num2, str19, i11, str20, str21, i12, list8, i13, list9, list10, i14, i15, i16, str22, str23, str12, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getTotal_words() {
        return this.total_words;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getUpdate_chapters() {
        return this.update_chapters;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getUpdate_time() {
        return this.update_time;
    }

    @Nullable
    public final List<Integer> component13() {
        return this.update_week;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getUpdate_status() {
        return this.update_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUpdateScheduleText() {
        return this.updateScheduleText;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBook_share_url() {
        return this.book_share_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getLast_read_chapter_id() {
        return this.last_read_chapter_id;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<BookCatalog> component20() {
        return this.chapter_list;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    @Nullable
    public final List<BookVolumeEntity> component22() {
        return this.volumeList;
    }

    @Nullable
    public final List<ThemeColor> component23() {
        return this.reader_color_settings;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getTotalPages() {
        return this.totalPages;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getMenuVersion() {
        return this.menuVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPublisher() {
        return this.publisher;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getVipOffDiscountText() {
        return this.vipOffDiscountText;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getIconPic() {
        return this.iconPic;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getIap_open_switch() {
        return this.iap_open_switch;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    public final List<TagBean> component7() {
        return this.tag_list;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getRead_num() {
        return this.read_num;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCollect_num() {
        return this.collect_num;
    }

    @NotNull
    public final BookInfoEntity copy(@NotNull String book_id, @Nullable String t_book_id, int book_type, @Nullable String book_title, @Nullable String book_pic, @Nullable String special_desc, @Nullable List<TagBean> tag_list, long read_num, long collect_num, long total_words, @Nullable Long update_chapters, @Nullable Long update_time, @Nullable List<Integer> update_week, @Nullable Integer update_status, @Nullable String updateScheduleText, int status, @Nullable String book_share_url, @Nullable String last_read_chapter_id, int chapter_count, @Nullable List<BookCatalog> chapter_list, int is_collect, @Nullable List<BookVolumeEntity> volumeList, @Nullable List<ThemeColor> reader_color_settings, int currentPage, int totalPages, int menuVersion, @Nullable String publisher, @Nullable String vipOffDiscountText, @Nullable String iconPic, boolean iap_open_switch) {
        book_id.getClass();
        return new BookInfoEntity(book_id, t_book_id, book_type, book_title, book_pic, special_desc, tag_list, read_num, collect_num, total_words, update_chapters, update_time, update_week, update_status, updateScheduleText, status, book_share_url, last_read_chapter_id, chapter_count, chapter_list, is_collect, volumeList, reader_color_settings, currentPage, totalPages, menuVersion, publisher, vipOffDiscountText, iconPic, iap_open_switch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookInfoEntity)) {
            return false;
        }
        BookInfoEntity bookInfoEntity = (BookInfoEntity) other;
        return Intrinsics.b(this.book_id, bookInfoEntity.book_id) && Intrinsics.b(this.t_book_id, bookInfoEntity.t_book_id) && this.book_type == bookInfoEntity.book_type && Intrinsics.b(this.book_title, bookInfoEntity.book_title) && Intrinsics.b(this.book_pic, bookInfoEntity.book_pic) && Intrinsics.b(this.special_desc, bookInfoEntity.special_desc) && Intrinsics.b(this.tag_list, bookInfoEntity.tag_list) && this.read_num == bookInfoEntity.read_num && this.collect_num == bookInfoEntity.collect_num && this.total_words == bookInfoEntity.total_words && Intrinsics.b(this.update_chapters, bookInfoEntity.update_chapters) && Intrinsics.b(this.update_time, bookInfoEntity.update_time) && Intrinsics.b(this.update_week, bookInfoEntity.update_week) && Intrinsics.b(this.update_status, bookInfoEntity.update_status) && Intrinsics.b(this.updateScheduleText, bookInfoEntity.updateScheduleText) && this.status == bookInfoEntity.status && Intrinsics.b(this.book_share_url, bookInfoEntity.book_share_url) && Intrinsics.b(this.last_read_chapter_id, bookInfoEntity.last_read_chapter_id) && this.chapter_count == bookInfoEntity.chapter_count && Intrinsics.b(this.chapter_list, bookInfoEntity.chapter_list) && this.is_collect == bookInfoEntity.is_collect && Intrinsics.b(this.volumeList, bookInfoEntity.volumeList) && Intrinsics.b(this.reader_color_settings, bookInfoEntity.reader_color_settings) && this.currentPage == bookInfoEntity.currentPage && this.totalPages == bookInfoEntity.totalPages && this.menuVersion == bookInfoEntity.menuVersion && Intrinsics.b(this.publisher, bookInfoEntity.publisher) && Intrinsics.b(this.vipOffDiscountText, bookInfoEntity.vipOffDiscountText) && Intrinsics.b(this.iconPic, bookInfoEntity.iconPic) && this.iap_open_switch == bookInfoEntity.iap_open_switch;
    }

    @Override // defpackage.sp4
    @Nullable
    public String getBookId() {
        return this.book_id;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getBookPic */
    public String getBook_pic() {
        return this.book_pic;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getBookTitle */
    public String getBook_title() {
        return this.book_title;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getBookType */
    public int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBook_share_url() {
        return this.book_share_url;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public int getChapterCount() {
        return this.chapter_count;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final List<BookCatalog> getChapter_list() {
        return this.chapter_list;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getCollectCount */
    public int getCollect_count() {
        return (int) this.collect_num;
    }

    public final long getCollect_num() {
        return this.collect_num;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getCurBaseEpisodeEntity */
    public BaseEpisodeEntity getCurEpisodeEntity() {
        return null;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public long getHotCount() {
        return 0L;
    }

    @Override // defpackage.sp4
    @Nullable
    public List<Cast> getICast() {
        return null;
    }

    @Nullable
    public List<nn4> getICatalogList() {
        return null;
    }

    public final boolean getIap_open_switch() {
        return this.iap_open_switch;
    }

    @Nullable
    public final String getIconPic() {
        return this.iconPic;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getKoreanRating */
    public KoreanRating getKorean_rating() {
        return null;
    }

    @Nullable
    public final String getLast_read_chapter_id() {
        return this.last_read_chapter_id;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getLatestEpisode */
    public /* bridge */ int getLatest_episode() {
        return 0;
    }

    public final int getMenuVersion() {
        return this.menuVersion;
    }

    @Nullable
    public final String getPublisher() {
        return this.publisher;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getRankTag */
    public RankTag getRank_tag() {
        return null;
    }

    public long getReadCount() {
        return this.read_num;
    }

    public final long getRead_num() {
        return this.read_num;
    }

    @Nullable
    public final List<ThemeColor> getReader_color_settings() {
        return this.reader_color_settings;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getScheduleText */
    public /* bridge */ String getSchedule_text() {
        return null;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getSerialStatus */
    public /* bridge */ int getSerial_status() {
        return 0;
    }

    @Nullable
    public EarlyAccessDescBean getSneakPeekDescription() {
        return null;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getSpecialDesc */
    public String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getTBookId */
    public String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Override // defpackage.sp4
    @Nullable
    public List<TagBean> getTagList() {
        return this.tag_list;
    }

    @Nullable
    public final List<TagBean> getTag_list() {
        return this.tag_list;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public final long getTotal_words() {
        return this.total_words;
    }

    @Nullable
    public final String getUpdateScheduleText() {
        return this.updateScheduleText;
    }

    @NotNull
    public final String getUpdateStatusDesc() {
        Integer num = this.update_status;
        if (num != null && num.intValue() == 1) {
            String strO = ji1.o(R.string.completed);
            strO.getClass();
            return strO;
        }
        String strO2 = ji1.o(R.string.ongoing);
        strO2.getClass();
        return strO2;
    }

    @Nullable
    public final Long getUpdate_chapters() {
        return this.update_chapters;
    }

    @Nullable
    public final Integer getUpdate_status() {
        return this.update_status;
    }

    @Nullable
    public final Long getUpdate_time() {
        return this.update_time;
    }

    @Nullable
    public final List<Integer> getUpdate_week() {
        return this.update_week;
    }

    @Nullable
    public final String getVipOffDiscountText() {
        return this.vipOffDiscountText;
    }

    @Nullable
    public final List<BookVolumeEntity> getVolumeList() {
        return this.volumeList;
    }

    public int hashCode() {
        int iHashCode = this.book_id.hashCode() * 31;
        String str = this.t_book_id;
        int iD = ij6.d(this.book_type, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.book_title;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.special_desc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<TagBean> list = this.tag_list;
        int iC = y02.c(y02.c(y02.c((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31, 31, this.read_num), 31, this.collect_num), 31, this.total_words);
        Long l = this.update_chapters;
        int iHashCode5 = (iC + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.update_time;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<Integer> list2 = this.update_week;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.update_status;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.updateScheduleText;
        int iD2 = ij6.d(this.status, (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.book_share_url;
        int iHashCode9 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.last_read_chapter_id;
        int iD3 = ij6.d(this.chapter_count, (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        List<BookCatalog> list3 = this.chapter_list;
        int iD4 = ij6.d(this.is_collect, (iD3 + (list3 == null ? 0 : list3.hashCode())) * 31, 31);
        List<BookVolumeEntity> list4 = this.volumeList;
        int iHashCode10 = (iD4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<ThemeColor> list5 = this.reader_color_settings;
        int iD5 = ij6.d(this.menuVersion, ij6.d(this.totalPages, ij6.d(this.currentPage, (iHashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31, 31), 31), 31);
        String str8 = this.publisher;
        int iHashCode11 = (iD5 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vipOffDiscountText;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.iconPic;
        return Boolean.hashCode(this.iap_open_switch) + ((iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31);
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: isCollect */
    public int getIs_collect() {
        return this.is_collect;
    }

    public final boolean isLoadFinished(int curPage, int pageSize) {
        return curPage * pageSize >= this.chapter_count;
    }

    public int isPreview() {
        return 0;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    @Override // defpackage.sp4
    public void setCollect(int value) {
        this.is_collect = value;
    }

    @Override // defpackage.sp4
    public void setCollectCount(int value) {
        this.collect_num = value;
    }

    public final void setCollect_num(long j) {
        this.collect_num = j;
    }

    public final void setCurrentPage(int i2) {
        this.currentPage = i2;
    }

    public final void setTotal_words(long j) {
        this.total_words = j;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.t_book_id;
        int i2 = this.book_type;
        String str3 = this.book_title;
        String str4 = this.book_pic;
        String str5 = this.special_desc;
        List<TagBean> list = this.tag_list;
        long j = this.read_num;
        long j2 = this.collect_num;
        long j3 = this.total_words;
        Long l = this.update_chapters;
        Long l2 = this.update_time;
        List<Integer> list2 = this.update_week;
        Integer num = this.update_status;
        String str6 = this.updateScheduleText;
        int i3 = this.status;
        String str7 = this.book_share_url;
        String str8 = this.last_read_chapter_id;
        int i4 = this.chapter_count;
        List<BookCatalog> list3 = this.chapter_list;
        int i5 = this.is_collect;
        List<BookVolumeEntity> list4 = this.volumeList;
        List<ThemeColor> list5 = this.reader_color_settings;
        int i6 = this.currentPage;
        int i7 = this.totalPages;
        int i8 = this.menuVersion;
        String str9 = this.publisher;
        String str10 = this.vipOffDiscountText;
        String str11 = this.iconPic;
        boolean z = this.iap_open_switch;
        StringBuilder sbO = dv9.o("BookInfoEntity(book_id=", str, ", t_book_id=", str2, ", book_type=");
        y02.p(i2, ", book_title=", str3, ", book_pic=", sbO);
        dv9.x(sbO, str4, ", special_desc=", str5, ", tag_list=");
        sbO.append(list);
        sbO.append(", read_num=");
        sbO.append(j);
        ij6.y(sbO, j2, ", collect_num=", ", total_words=");
        sbO.append(j3);
        sbO.append(", update_chapters=");
        sbO.append(l);
        sbO.append(", update_time=");
        sbO.append(l2);
        sbO.append(", update_week=");
        sbO.append(list2);
        sbO.append(", update_status=");
        sbO.append(num);
        sbO.append(", updateScheduleText=");
        sbO.append(str6);
        v10.r(i3, ", status=", ", book_share_url=", str7, sbO);
        do3.p(i4, ", last_read_chapter_id=", str8, ", chapter_count=", sbO);
        sbO.append(", chapter_list=");
        sbO.append(list3);
        sbO.append(", is_collect=");
        sbO.append(i5);
        sbO.append(", volumeList=");
        sbO.append(list4);
        sbO.append(", reader_color_settings=");
        sbO.append(list5);
        v10.p(i6, i7, ", currentPage=", ", totalPages=", sbO);
        v10.r(i8, ", menuVersion=", ", publisher=", str9, sbO);
        dv9.x(sbO, ", vipOffDiscountText=", str10, ", iconPic=", str11);
        sbO.append(", iap_open_switch=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }

    public BookInfoEntity(@NotNull String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<TagBean> list, long j, long j2, long j3, @Nullable Long l, @Nullable Long l2, @Nullable List<Integer> list2, @Nullable Integer num, @Nullable String str6, int i3, @Nullable String str7, @Nullable String str8, int i4, @Nullable List<BookCatalog> list3, int i5, @Nullable List<BookVolumeEntity> list4, @Nullable List<ThemeColor> list5, int i6, int i7, int i8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z) {
        str.getClass();
        this.book_id = str;
        this.t_book_id = str2;
        this.book_type = i2;
        this.book_title = str3;
        this.book_pic = str4;
        this.special_desc = str5;
        this.tag_list = list;
        this.read_num = j;
        this.collect_num = j2;
        this.total_words = j3;
        this.update_chapters = l;
        this.update_time = l2;
        this.update_week = list2;
        this.update_status = num;
        this.updateScheduleText = str6;
        this.status = i3;
        this.book_share_url = str7;
        this.last_read_chapter_id = str8;
        this.chapter_count = i4;
        this.chapter_list = list3;
        this.is_collect = i5;
        this.volumeList = list4;
        this.reader_color_settings = list5;
        this.currentPage = i6;
        this.totalPages = i7;
        this.menuVersion = i8;
        this.publisher = str9;
        this.vipOffDiscountText = str10;
        this.iconPic = str11;
        this.iap_open_switch = z;
    }
}
