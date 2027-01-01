package com.newleaf.app.android.victor.hall.bean;

import android.graphics.drawable.Drawable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.ji1;
import defpackage.jn4;
import defpackage.js1;
import defpackage.mq5;
import defpackage.qub;
import defpackage.qy9;
import defpackage.v10;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yz0;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@JsonAdapter(HallBookBean_GsonTypeAdapterFactory.class)
@Metadata(d1 = {"\u0000Ï\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bk\n\u0002\u0010\u0000\n\u0003\b\u0081\u0001\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bó\u0006\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010!\u001a\u00020\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\t\u0012\b\b\u0002\u0010,\u001a\u00020\u000b\u0012\b\b\u0002\u0010-\u001a\u00020\t\u0012\b\b\u0002\u0010.\u001a\u00020\t\u0012\b\b\u0002\u0010/\u001a\u00020\u000b\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u0007\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007\u0012\b\b\u0002\u00105\u001a\u00020\t\u0012\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0007\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\t\u0012\b\b\u0002\u0010=\u001a\u00020\t\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010H\u001a\u00020\t\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010J\u001a\u00020\t\u0012\b\b\u0002\u0010K\u001a\u00020\u000b\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O\u0012\b\b\u0002\u0010Q\u001a\u00020\t\u0012\b\b\u0002\u0010R\u001a\u00020\t\u0012\b\b\u0002\u0010S\u001a\u00020\t\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010V\u001a\u00020\t\u0012\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\u0007\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y\u0012\b\b\u0002\u0010[\u001a\u00020\t\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u00010]\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\u0003¢\u0006\u0004\bf\u0010gJ\r\u0010i\u001a\u00020h¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020h¢\u0006\u0004\bk\u0010jJ\r\u0010l\u001a\u00020\u0003¢\u0006\u0004\bl\u0010gJ\u0015\u0010o\u001a\u00020n2\u0006\u0010m\u001a\u00020\u0019¢\u0006\u0004\bo\u0010pJ\r\u0010r\u001a\u00020q¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\u0019¢\u0006\u0004\bt\u0010uJ\u0011\u0010v\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bv\u0010gJ\u0011\u0010w\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bw\u0010gJ\u0011\u0010x\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bx\u0010gJ\u000f\u0010y\u001a\u00020\u0003H\u0016¢\u0006\u0004\by\u0010gJ\u0011\u0010z\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020\tH\u0016¢\u0006\u0004\b~\u0010}J\u000f\u0010\u007f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u007f\u0010uJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010gJ\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010gJ\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010gJ\u001b\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0012\u0010\u0085\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010}J\u0013\u0010\u0086\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010gJ\u0013\u0010\u0089\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u0087\u0001J\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u008a\u0001\u0010gJ\u0014\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u008b\u0001\u0010gJ\u0012\u0010\u008c\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u008c\u0001\u0010}J\u0012\u0010\u008d\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u008d\u0001\u0010}J\u0013\u0010\u008e\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u0087\u0001J\u0012\u0010\u008f\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u008f\u0001\u0010}J\u0015\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0012\u0010\u0092\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010}J\u0014\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0093\u0001\u0010gJ\u0012\u0010\u0094\u0001\u001a\u00020\u0019HÆ\u0003¢\u0006\u0005\b\u0094\u0001\u0010uJ\u0012\u0010\u0095\u0001\u001a\u00020\u0019HÆ\u0003¢\u0006\u0005\b\u0095\u0001\u0010uJ\u0012\u0010\u0096\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u0096\u0001\u0010}J\u0014\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0097\u0001\u0010gJ\u0012\u0010\u0098\u0001\u001a\u00020\u0019HÆ\u0003¢\u0006\u0005\b\u0098\u0001\u0010uJ\u0013\u0010\u0099\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u0087\u0001J\u0012\u0010\u009a\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u009a\u0001\u0010}J\u0012\u0010\u009b\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u009b\u0001\u0010}J\u0015\u0010\u009c\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0012\u0010\u009e\u0001\u001a\u00020\u0019HÆ\u0003¢\u0006\u0005\b\u009e\u0001\u0010uJ\u0012\u0010\u009f\u0001\u001a\u00020\u0019HÆ\u0003¢\u0006\u0005\b\u009f\u0001\u0010uJ\u0014\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b \u0001\u0010gJ\u0014\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b¡\u0001\u0010gJ\u0014\u0010¢\u0001\u001a\u0004\u0018\u00010(HÆ\u0003¢\u0006\u0005\b¢\u0001\u0010{J\u0012\u0010£\u0001\u001a\u00020\u0003HÆ\u0003¢\u0006\u0005\b£\u0001\u0010gJ\u0012\u0010¤\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b¤\u0001\u0010}J\u0013\u0010¥\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b¥\u0001\u0010\u0087\u0001J\u0012\u0010¦\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b¦\u0001\u0010}J\u0012\u0010§\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b§\u0001\u0010}J\u0013\u0010¨\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\b¨\u0001\u0010\u0087\u0001J\u0014\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b©\u0001\u0010gJ\u0014\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bª\u0001\u0010gJ\u001b\u0010«\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\b«\u0001\u0010\u0084\u0001J\u001b\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\b¬\u0001\u0010\u0084\u0001J\u0012\u0010\u00ad\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u00ad\u0001\u0010}J\u001b\u0010®\u0001\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\b®\u0001\u0010\u0084\u0001J\u0014\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b¯\u0001\u0010gJ\u0014\u0010°\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b°\u0001\u0010gJ\u0015\u0010±\u0001\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0012\u0010³\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b³\u0001\u0010}J\u0012\u0010´\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b´\u0001\u0010}J\u0015\u0010µ\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0015\u0010·\u0001\u001a\u0004\u0018\u00010?HÆ\u0003¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001b\u0010¹\u0001\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010AHÆ\u0003¢\u0006\u0006\b¹\u0001\u0010\u0084\u0001J\u0014\u0010º\u0001\u001a\u0004\u0018\u00010(HÆ\u0003¢\u0006\u0005\bº\u0001\u0010{J\u0014\u0010»\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b»\u0001\u0010gJ\u001b\u0010¼\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\b¼\u0001\u0010\u0084\u0001J\u0014\u0010½\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b½\u0001\u0010gJ\u0012\u0010¾\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b¾\u0001\u0010}J\u0014\u0010¿\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b¿\u0001\u0010gJ\u0012\u0010À\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÀ\u0001\u0010}J\u0013\u0010Á\u0001\u001a\u00020\u000bHÆ\u0003¢\u0006\u0006\bÁ\u0001\u0010\u0087\u0001J\u0015\u0010Â\u0001\u001a\u0004\u0018\u00010LHÆ\u0003¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0014\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bÄ\u0001\u0010gJ\u0015\u0010Å\u0001\u001a\u0004\u0018\u00010OHÆ\u0003¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0012\u0010Ç\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÇ\u0001\u0010}J\u0012\u0010È\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÈ\u0001\u0010}J\u0012\u0010É\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÉ\u0001\u0010}J\u0014\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bÊ\u0001\u0010gJ\u0014\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bË\u0001\u0010gJ\u0012\u0010Ì\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÌ\u0001\u0010}J\u001b\u0010Í\u0001\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\u0007HÆ\u0003¢\u0006\u0006\bÍ\u0001\u0010\u0084\u0001J\u0015\u0010Î\u0001\u001a\u0004\u0018\u00010YHÆ\u0003¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0012\u0010Ð\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\bÐ\u0001\u0010}J\u0014\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bÑ\u0001\u0010gJ\u0015\u0010Ò\u0001\u001a\u0004\u0018\u00010]HÆ\u0003¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0015\u0010Ô\u0001\u001a\u0004\u0018\u00010_HÆ\u0003¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0014\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bÖ\u0001\u0010gJ\u0014\u0010×\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b×\u0001\u0010gJ\u0014\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\bØ\u0001\u0010gJ\u0095\u0007\u0010Ù\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\u00192\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\u000b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u00072\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00072\b\b\u0002\u00105\u001a\u00020\t2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u00072\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010<\u001a\u00020\t2\b\b\u0002\u0010=\u001a\u00020\t2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010H\u001a\u00020\t2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\u000b2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\b\b\u0002\u0010Q\u001a\u00020\t2\b\b\u0002\u0010R\u001a\u00020\t2\b\b\u0002\u0010S\u001a\u00020\t2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010V\u001a\u00020\t2\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\u00072\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y2\b\b\u0002\u0010[\u001a\u00020\t2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010^\u001a\u0004\u0018\u00010]2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0012\u0010Û\u0001\u001a\u00020\u0003HÖ\u0001¢\u0006\u0005\bÛ\u0001\u0010gJ\u0012\u0010Ü\u0001\u001a\u00020\tHÖ\u0001¢\u0006\u0005\bÜ\u0001\u0010}J\u001f\u0010ß\u0001\u001a\u00020\u00192\n\u0010Þ\u0001\u001a\u0005\u0018\u00010Ý\u0001HÖ\u0003¢\u0006\u0006\bß\u0001\u0010à\u0001R(\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0004\u0010á\u0001\u001a\u0005\bâ\u0001\u0010g\"\u0006\bã\u0001\u0010ä\u0001R(\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010á\u0001\u001a\u0005\bå\u0001\u0010g\"\u0006\bæ\u0001\u0010ä\u0001R\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010á\u0001\u001a\u0005\bç\u0001\u0010gR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006¢\u0006\u000f\n\u0005\b\b\u0010è\u0001\u001a\u0006\bé\u0001\u0010\u0084\u0001R\u0019\u0010\n\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\n\u0010ê\u0001\u001a\u0005\bë\u0001\u0010}R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\f\u0010ì\u0001\u001a\u0006\bí\u0001\u0010\u0087\u0001R\u001b\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\r\u0010á\u0001\u001a\u0005\bî\u0001\u0010gR\u001a\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\u000e\u0010ì\u0001\u001a\u0006\bï\u0001\u0010\u0087\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010á\u0001\u001a\u0005\bð\u0001\u0010g\"\u0006\bñ\u0001\u0010ä\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010á\u0001\u001a\u0005\bò\u0001\u0010g\"\u0006\bó\u0001\u0010ä\u0001R&\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010ê\u0001\u001a\u0005\bô\u0001\u0010}\"\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\r\n\u0005\b\u0012\u0010ê\u0001\u001a\u0004\b\u0012\u0010}R'\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010ì\u0001\u001a\u0006\b÷\u0001\u0010\u0087\u0001\"\u0006\bø\u0001\u0010ù\u0001R&\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010ê\u0001\u001a\u0005\bú\u0001\u0010}\"\u0006\bû\u0001\u0010ö\u0001R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\u000f\n\u0005\b\u0016\u0010ü\u0001\u001a\u0006\bý\u0001\u0010\u0091\u0001R\u0019\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010ê\u0001\u001a\u0005\bþ\u0001\u0010}R\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010á\u0001\u001a\u0005\bÿ\u0001\u0010gR\u0019\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u0080\u0002\u001a\u0005\b\u0081\u0002\u0010uR&\u0010\u001b\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u0080\u0002\u001a\u0005\b\u0082\u0002\u0010u\"\u0006\b\u0083\u0002\u0010\u0084\u0002R&\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010ê\u0001\u001a\u0005\b\u0085\u0002\u0010}\"\u0006\b\u0086\u0002\u0010ö\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010á\u0001\u001a\u0005\b\u0087\u0002\u0010g\"\u0006\b\u0088\u0002\u0010ä\u0001R%\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001e\u0010\u0080\u0002\u001a\u0004\b\u001e\u0010u\"\u0006\b\u0089\u0002\u0010\u0084\u0002R'\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001f\u0010ì\u0001\u001a\u0006\b\u008a\u0002\u0010\u0087\u0001\"\u0006\b\u008b\u0002\u0010ù\u0001R&\u0010 \u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b \u0010ê\u0001\u001a\u0005\b\u008c\u0002\u0010}\"\u0006\b\u008d\u0002\u0010ö\u0001R\u0019\u0010!\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b!\u0010ê\u0001\u001a\u0005\b\u008e\u0002\u0010}R)\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b#\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u009d\u0001\"\u0006\b\u0091\u0002\u0010\u0092\u0002R&\u0010$\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b$\u0010\u0080\u0002\u001a\u0005\b\u0093\u0002\u0010u\"\u0006\b\u0094\u0002\u0010\u0084\u0002R&\u0010%\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0080\u0002\u001a\u0005\b\u0095\u0002\u0010u\"\u0006\b\u0096\u0002\u0010\u0084\u0002R\u001b\u0010&\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b&\u0010á\u0001\u001a\u0005\b\u0097\u0002\u0010gR\u001b\u0010'\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b'\u0010á\u0001\u001a\u0005\b\u0098\u0002\u0010gR(\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b)\u0010\u0099\u0002\u001a\u0005\b\u009a\u0002\u0010{\"\u0006\b\u009b\u0002\u0010\u009c\u0002R&\u0010*\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b*\u0010á\u0001\u001a\u0005\b\u009d\u0002\u0010g\"\u0006\b\u009e\u0002\u0010ä\u0001R&\u0010+\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b+\u0010ê\u0001\u001a\u0005\b\u009f\u0002\u0010}\"\u0006\b \u0002\u0010ö\u0001R\u001a\u0010,\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b,\u0010ì\u0001\u001a\u0006\b¡\u0002\u0010\u0087\u0001R&\u0010-\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b-\u0010ê\u0001\u001a\u0005\b¢\u0002\u0010}\"\u0006\b£\u0002\u0010ö\u0001R\u0019\u0010.\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b.\u0010ê\u0001\u001a\u0005\b¤\u0002\u0010}R\u001a\u0010/\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b/\u0010ì\u0001\u001a\u0006\b¥\u0002\u0010\u0087\u0001R\u001b\u00100\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b0\u0010á\u0001\u001a\u0005\b¦\u0002\u0010gR\u001b\u00101\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b1\u0010á\u0001\u001a\u0005\b§\u0002\u0010gR\"\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u00078\u0006¢\u0006\u000f\n\u0005\b3\u0010è\u0001\u001a\u0006\b¨\u0002\u0010\u0084\u0001R\"\u00104\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00078\u0006¢\u0006\u000f\n\u0005\b4\u0010è\u0001\u001a\u0006\b©\u0002\u0010\u0084\u0001R\u0019\u00105\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b5\u0010ê\u0001\u001a\u0005\bª\u0002\u0010}R\"\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u00078\u0006¢\u0006\u000f\n\u0005\b7\u0010è\u0001\u001a\u0006\b«\u0002\u0010\u0084\u0001R\u001b\u00108\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b8\u0010á\u0001\u001a\u0005\b¬\u0002\u0010gR\u001b\u00109\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b9\u0010á\u0001\u001a\u0005\b\u00ad\u0002\u0010gR\u001c\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\u000f\n\u0005\b;\u0010®\u0002\u001a\u0006\b¯\u0002\u0010²\u0001R\u0019\u0010<\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b<\u0010ê\u0001\u001a\u0005\b°\u0002\u0010}R\u0019\u0010=\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b=\u0010ê\u0001\u001a\u0005\b±\u0002\u0010}R\u001c\u0010>\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000f\n\u0005\b>\u0010²\u0002\u001a\u0006\b³\u0002\u0010¶\u0001R\u001c\u0010@\u001a\u0004\u0018\u00010?8\u0006¢\u0006\u000f\n\u0005\b@\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¸\u0001R/\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bC\u0010è\u0001\u001a\u0006\b¶\u0002\u0010\u0084\u0001\"\u0006\b·\u0002\u0010¸\u0002R\u001b\u0010D\u001a\u0004\u0018\u00010(8\u0006¢\u0006\u000e\n\u0005\bD\u0010\u0099\u0002\u001a\u0005\b¹\u0002\u0010{R\u001b\u0010E\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\bE\u0010á\u0001\u001a\u0005\bº\u0002\u0010gR/\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bF\u0010è\u0001\u001a\u0006\b»\u0002\u0010\u0084\u0001\"\u0006\b¼\u0002\u0010¸\u0002R\u001e\u0010G\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bG\u0010á\u0001\u001a\u0005\b½\u0002\u0010gR&\u0010H\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bH\u0010ê\u0001\u001a\u0005\b¾\u0002\u0010}\"\u0006\b¿\u0002\u0010ö\u0001R\u001e\u0010I\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bI\u0010á\u0001\u001a\u0005\bÀ\u0002\u0010gR&\u0010J\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bJ\u0010ê\u0001\u001a\u0005\bÁ\u0002\u0010}\"\u0006\bÂ\u0002\u0010ö\u0001R\u001d\u0010K\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bK\u0010ì\u0001\u001a\u0006\bÃ\u0002\u0010\u0087\u0001R\u001f\u0010M\u001a\u0004\u0018\u00010L8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bM\u0010Ä\u0002\u001a\u0006\bÅ\u0002\u0010Ã\u0001R\u001e\u0010N\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bN\u0010á\u0001\u001a\u0005\bÆ\u0002\u0010gR\u001f\u0010P\u001a\u0004\u0018\u00010O8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bP\u0010Ç\u0002\u001a\u0006\bÈ\u0002\u0010Æ\u0001R\u001c\u0010Q\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bQ\u0010ê\u0001\u001a\u0005\bÉ\u0002\u0010}R&\u0010R\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bR\u0010ê\u0001\u001a\u0005\bÊ\u0002\u0010}\"\u0006\bË\u0002\u0010ö\u0001R&\u0010S\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bS\u0010ê\u0001\u001a\u0005\bÌ\u0002\u0010}\"\u0006\bÍ\u0002\u0010ö\u0001R\u001e\u0010T\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bT\u0010á\u0001\u001a\u0005\bÎ\u0002\u0010gR\u001e\u0010U\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bU\u0010á\u0001\u001a\u0005\bÏ\u0002\u0010gR\u0019\u0010V\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\bV\u0010ê\u0001\u001a\u0005\bÐ\u0002\u0010}R\"\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\u00078\u0006¢\u0006\u000f\n\u0005\bX\u0010è\u0001\u001a\u0006\bÑ\u0002\u0010\u0084\u0001R\u001c\u0010Z\u001a\u0004\u0018\u00010Y8\u0006¢\u0006\u000f\n\u0005\bZ\u0010Ò\u0002\u001a\u0006\bÓ\u0002\u0010Ï\u0001R\u001c\u0010[\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b[\u0010ê\u0001\u001a\u0005\bÔ\u0002\u0010}R\u001e\u0010\\\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\\\u0010á\u0001\u001a\u0005\bÕ\u0002\u0010gR\u001f\u0010^\u001a\u0004\u0018\u00010]8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b^\u0010Ö\u0002\u001a\u0006\b×\u0002\u0010Ó\u0001R\u001f\u0010`\u001a\u0004\u0018\u00010_8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b`\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Õ\u0001R(\u0010a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\ba\u0010á\u0001\u001a\u0005\bÚ\u0002\u0010g\"\u0006\bÛ\u0002\u0010ä\u0001R(\u0010b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bb\u0010á\u0001\u001a\u0005\bÜ\u0002\u0010g\"\u0006\bÝ\u0002\u0010ä\u0001R\u001e\u0010c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bc\u0010á\u0001\u001a\u0005\bÞ\u0002\u0010gR,\u0010à\u0002\u001a\u0005\u0018\u00010ß\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bà\u0002\u0010á\u0002\u001a\u0006\bâ\u0002\u0010ã\u0002\"\u0006\bä\u0002\u0010å\u0002R)\u0010æ\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bæ\u0002\u0010ì\u0001\u001a\u0006\bç\u0002\u0010\u0087\u0001\"\u0006\bè\u0002\u0010ù\u0001R(\u0010é\u0002\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bé\u0002\u0010\u0080\u0002\u001a\u0005\bé\u0002\u0010u\"\u0006\bê\u0002\u0010\u0084\u0002R0\u0010ì\u0002\u001a\t\u0012\u0005\u0012\u00030ë\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bì\u0002\u0010è\u0001\u001a\u0006\bí\u0002\u0010\u0084\u0001\"\u0006\bî\u0002\u0010¸\u0002R(\u0010ï\u0002\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bï\u0002\u0010ê\u0001\u001a\u0005\bð\u0002\u0010}\"\u0006\bñ\u0002\u0010ö\u0001R(\u0010ò\u0002\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bò\u0002\u0010ê\u0001\u001a\u0005\bó\u0002\u0010}\"\u0006\bô\u0002\u0010ö\u0001R*\u0010õ\u0002\u001a\u0004\u0018\u00010\u00038F@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bõ\u0002\u0010á\u0001\u001a\u0005\bö\u0002\u0010g\"\u0006\b÷\u0002\u0010ä\u0001¨\u0006ø\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "Ljn4;", "", "book_title", "book_pic", "special_desc", "", "theme", "", "chapter_count", "", "read_count", "video_id", "duration", "share_text", "book_share_url", "chapter_index", "is_preview", "online_at", "set_remind", "Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "advert_pop", "video_level", "trailer_bookshelf_color", "", "have_trailer", "dramaBtnShowed", "free_status", "free_date", "isShowDrama", "playedTime", "get_coupon_status", "today_received_coupons", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "start_play", "watch_recommend", "next_chapter_locked", "recall_level", "rank_level", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "book_mark", "mark", "read_progress", "read_sec", "display_type", "item_type", "score", "title", "copywriting", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "tag_list", "rank_list", TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, "Lcom/newleaf/app/android/victor/hall/bean/HallActorRankBean;", "actor_rank_list", "gif_pic", "static_pic", "Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "hallPic", "ranking_rule", "display_continue", "ranking_period", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "rank_tag", "", "Lcom/newleaf/app/android/victor/player/bean/Cast;", "cast", "continue_watch", "thumbnail_url", "vtt_lang", "hitFields", "newBookMark", "jumpTextKey", "leftDays", "continueWatchSec", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "koreanRating", "bookSubTitle", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "aiTag", "readEpisode", "bookGenre", "bookSource", "seriesTitle", "seriesId", "count", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesItem;", "list", "Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;", "series", "sortType", "rankListConditions", "Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;", "userPreference", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "playList", "online_at_timeline_text", "online_at_text", "seasonName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IJLjava/lang/String;JLjava/lang/String;Ljava/lang/String;IIJILcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;ILjava/lang/String;ZZILjava/lang/String;ZJIILcom/newleaf/app/android/victor/bean/StartPlay;ZZLjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;IJIIJLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;IILjava/lang/Integer;Lcom/newleaf/app/android/victor/hall/bean/RankTag;Ljava/util/List;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IJLcom/newleaf/app/android/victor/hall/bean/KoreanRating;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;IIILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;ILjava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "themeName", "()Ljava/lang/String;", "Landroid/graphics/drawable/Drawable;", "collectDrawable", "()Landroid/graphics/drawable/Drawable;", "likeDrawable", "readCountText", "isSyncNetwork", "Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "convertCollectDataBase", "(Z)Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "Lcom/newleaf/app/android/victor/database/HistoryBookEntity;", "convertHistoryDataBase", "()Lcom/newleaf/app/android/victor/database/HistoryBookEntity;", "needLoadImageForARGB8888", "()Z", "bookCoverUrl", "bookTitle", "bookTag", "bookPlayCount", "bookMarkInfo", "()Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "bookCurrentEpisode", "()I", "bookTotalEpisode", "loadCoverWithArgb8888", "component1", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()J", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "()Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "component47", "component48", "component49", "()Ljava/lang/Integer;", "component50", "()Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component60", "()Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "component61", "component62", "()Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component70", "()Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;", "component71", "component72", "component73", "()Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;", "component74", "()Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "component75", "component76", "component77", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IJLjava/lang/String;JLjava/lang/String;Ljava/lang/String;IIJILcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;ILjava/lang/String;ZZILjava/lang/String;ZJIILcom/newleaf/app/android/victor/bean/StartPlay;ZZLjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;IJIIJLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;IILjava/lang/Integer;Lcom/newleaf/app/android/victor/hall/bean/RankTag;Ljava/util/List;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IJLcom/newleaf/app/android/victor/hall/bean/KoreanRating;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;IIILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;ILjava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_title", "setBook_title", "(Ljava/lang/String;)V", "getBook_pic", "setBook_pic", "getSpecial_desc", "Ljava/util/List;", "getTheme", "I", "getChapter_count", "J", "getRead_count", "getVideo_id", "getDuration", "getShare_text", "setShare_text", "getBook_share_url", "setBook_share_url", "getChapter_index", "setChapter_index", "(I)V", "getOnline_at", "setOnline_at", "(J)V", "getSet_remind", "setSet_remind", "Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "getAdvert_pop", "getVideo_level", "getTrailer_bookshelf_color", "Z", "getHave_trailer", "getDramaBtnShowed", "setDramaBtnShowed", "(Z)V", "getFree_status", "setFree_status", "getFree_date", "setFree_date", "setShowDrama", "getPlayedTime", "setPlayedTime", "getGet_coupon_status", "setGet_coupon_status", "getToday_received_coupons", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getWatch_recommend", "setWatch_recommend", "getNext_chapter_locked", "setNext_chapter_locked", "getRecall_level", "getRank_level", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "getBook_mark", "setBook_mark", "(Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;)V", "getMark", "setMark", "getRead_progress", "setRead_progress", "getRead_sec", "getDisplay_type", "setDisplay_type", "getItem_type", "getScore", "getTitle", "getCopywriting", "getTag_list", "getRank_list", "getContent_type", "getActor_rank_list", "getGif_pic", "getStatic_pic", "Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "getHallPic", "getRanking_rule", "getDisplay_continue", "Ljava/lang/Integer;", "getRanking_period", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRank_tag", "getCast", "setCast", "(Ljava/util/List;)V", "getContinue_watch", "getThumbnail_url", "getVtt_lang", "setVtt_lang", "getHitFields", "getNewBookMark", "setNewBookMark", "getJumpTextKey", "getLeftDays", "setLeftDays", "getContinueWatchSec", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKoreanRating", "getBookSubTitle", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "getAiTag", "getReadEpisode", "getBookGenre", "setBookGenre", "getBookSource", "setBookSource", "getSeriesTitle", "getSeriesId", "getCount", "getList", "Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;", "getSeries", "getSortType", "getRankListConditions", "Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;", "getUserPreference", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "getPlayList", "getOnline_at_timeline_text", "setOnline_at_timeline_text", "getOnline_at_text", "setOnline_at_text", "getSeasonName", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "playInfo", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "getPlayInfo", "()Lcom/newleaf/app/android/victor/bean/PlayInfo;", "setPlayInfo", "(Lcom/newleaf/app/android/victor/bean/PlayInfo;)V", "startPlayPosition", "getStartPlayPosition", "setStartPlayPosition", "isForYouPlayListCardCandidate", "setForYouPlayListCardCandidate", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineBookInfo;", "playListDisplayItems", "getPlayListDisplayItems", "setPlayListDisplayItems", "playListSelectedIndex", "getPlayListSelectedIndex", "setPlayListSelectedIndex", "forYouPlayReportShelfId", "getForYouPlayReportShelfId", "setForYouPlayReportShelfId", "jumpText", "getJumpText", "setJumpText", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallBookBean extends BaseEpisodeEntity implements jn4 {

    @Nullable
    private final List<HallActorRankBean> actor_rank_list;

    @Nullable
    private final AdvertPopBean advert_pop;

    @SerializedName("ai_tag")
    @Nullable
    private final AiContentTag aiTag;

    @SerializedName("book_genre")
    private int bookGenre;

    @SerializedName("book_source")
    private int bookSource;

    @SerializedName("book_sub_title")
    @Nullable
    private final String bookSubTitle;

    @Nullable
    private BookMarkInfo book_mark;

    @Nullable
    private String book_pic;

    @Nullable
    private String book_share_url;

    @Nullable
    private String book_title;

    @Nullable
    private List<Cast> cast;
    private final int chapter_count;
    private int chapter_index;
    private final int content_type;

    @SerializedName(CampaignEx.JSON_AD_IMP_KEY)
    private final long continueWatchSec;

    @Nullable
    private final BookMarkInfo continue_watch;

    @Nullable
    private final String copywriting;
    private final int count;
    private final int display_continue;
    private int display_type;
    private boolean dramaBtnShowed;
    private final long duration;

    @Expose(deserialize = false, serialize = false)
    private int forYouPlayReportShelfId;

    @Nullable
    private String free_date;
    private int free_status;
    private int get_coupon_status;

    @Nullable
    private final String gif_pic;

    @Nullable
    private final HallBannerInfo hallPic;
    private final boolean have_trailer;

    @SerializedName("hit_fields")
    @Nullable
    private final String hitFields;

    @Expose(deserialize = false, serialize = false)
    private boolean isForYouPlayListCardCandidate;
    private boolean isShowDrama;
    private final int is_preview;
    private final int item_type;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private String jumpText;

    @SerializedName("jump_text")
    @Nullable
    private final String jumpTextKey;

    @SerializedName("korean_rating")
    @Nullable
    private final KoreanRating koreanRating;

    @SerializedName("left_days")
    private int leftDays;

    @Nullable
    private final List<BookDetailSeriesItem> list;

    @NotNull
    private String mark;

    @SerializedName("is_new")
    private int newBookMark;
    private boolean next_chapter_locked;
    private long online_at;

    @Nullable
    private String online_at_text;

    @Nullable
    private String online_at_timeline_text;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private PlayInfo playInfo;

    @SerializedName("play_list")
    @Nullable
    private final SeriesCombineInfo playList;

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private List<SeriesCombineBookInfo> playListDisplayItems;

    @Expose(deserialize = false, serialize = false)
    private int playListSelectedIndex;
    private long playedTime;

    @SerializedName("rank_list_conditions")
    @Nullable
    private final String rankListConditions;

    @Nullable
    private final String rank_level;

    @Nullable
    private final List<HallBookBean> rank_list;

    @Nullable
    private final RankTag rank_tag;

    @Nullable
    private final Integer ranking_period;
    private final int ranking_rule;

    @SerializedName("read_episode")
    private final int readEpisode;
    private final long read_count;
    private int read_progress;
    private final long read_sec;

    @Nullable
    private final String recall_level;
    private final long score;

    @SerializedName("season_name")
    @Nullable
    private final String seasonName;

    @Nullable
    private final HallBookSeries series;

    @SerializedName("series_id")
    @Nullable
    private final String seriesId;

    @SerializedName("series_title")
    @Nullable
    private final String seriesTitle;
    private int set_remind;

    @Nullable
    private String share_text;

    @SerializedName("sort_type")
    private final int sortType;

    @Nullable
    private final String special_desc;

    @Expose(deserialize = false, serialize = false)
    private long startPlayPosition;

    @Nullable
    private StartPlay start_play;

    @Nullable
    private final String static_pic;

    @Nullable
    private final List<TagBean> tag_list;

    @Nullable
    private final List<String> theme;

    @Nullable
    private final String thumbnail_url;

    @Nullable
    private final String title;
    private final int today_received_coupons;

    @Nullable
    private final String trailer_bookshelf_color;

    @SerializedName("user_preference")
    @Nullable
    private final PreferenceEntryInfo userPreference;

    @Nullable
    private final String video_id;
    private final int video_level;

    @Nullable
    private List<String> vtt_lang;
    private boolean watch_recommend;

    public /* synthetic */ HallBookBean(String str, String str2, String str3, List list, int i2, long j, String str4, long j2, String str5, String str6, int i3, int i4, long j3, int i5, AdvertPopBean advertPopBean, int i6, String str7, boolean z, boolean z2, int i7, String str8, boolean z3, long j4, int i8, int i9, StartPlay startPlay, boolean z4, boolean z5, String str9, String str10, BookMarkInfo bookMarkInfo, String str11, int i10, long j5, int i11, int i12, long j6, String str12, String str13, List list2, List list3, int i13, List list4, String str14, String str15, HallBannerInfo hallBannerInfo, int i14, int i15, Integer num, RankTag rankTag, List list5, BookMarkInfo bookMarkInfo2, String str16, List list6, String str17, int i16, String str18, int i17, long j7, KoreanRating koreanRating, String str19, AiContentTag aiContentTag, int i18, int i19, int i20, String str20, String str21, int i21, List list7, HallBookSeries hallBookSeries, int i22, String str22, PreferenceEntryInfo preferenceEntryInfo, SeriesCombineInfo seriesCombineInfo, String str23, String str24, String str25, int i23, int i24, int i25, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, i2, j, str4, j2, str5, str6, i3, (i23 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i4, (i23 & 4096) != 0 ? 0L : j3, (i23 & 8192) != 0 ? 0 : i5, (i23 & 16384) != 0 ? null : advertPopBean, (i23 & 32768) != 0 ? 0 : i6, (i23 & 65536) != 0 ? null : str7, (i23 & 131072) != 0 ? true : z, (i23 & 262144) != 0 ? false : z2, (i23 & 524288) != 0 ? 0 : i7, (i23 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str8, (i23 & 2097152) != 0 ? false : z3, (i23 & 4194304) != 0 ? -1L : j4, (i23 & 8388608) != 0 ? 0 : i8, (i23 & 16777216) != 0 ? 0 : i9, (i23 & 33554432) != 0 ? null : startPlay, (i23 & 67108864) != 0 ? false : z4, (i23 & 134217728) != 0 ? false : z5, (i23 & 268435456) != 0 ? null : str9, (i23 & 536870912) != 0 ? null : str10, (i23 & 1073741824) != 0 ? null : bookMarkInfo, (i23 & Integer.MIN_VALUE) != 0 ? "" : str11, (i24 & 1) != 0 ? 0 : i10, (i24 & 2) != 0 ? 0L : j5, (i24 & 4) != 0 ? 0 : i11, (i24 & 8) != 0 ? 0 : i12, (i24 & 16) != 0 ? 0L : j6, (i24 & 32) != 0 ? null : str12, (i24 & 64) != 0 ? null : str13, (i24 & 128) != 0 ? null : list2, (i24 & 256) != 0 ? null : list3, (i24 & 512) == 0 ? i13 : 1, (i24 & 1024) != 0 ? null : list4, (i24 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str14, (i24 & 4096) != 0 ? null : str15, (i24 & 8192) != 0 ? null : hallBannerInfo, (i24 & 16384) != 0 ? 0 : i14, (i24 & 32768) != 0 ? 0 : i15, (i24 & 65536) != 0 ? null : num, (i24 & 131072) != 0 ? null : rankTag, (i24 & 262144) != 0 ? null : list5, (i24 & 524288) != 0 ? null : bookMarkInfo2, (i24 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str16, (i24 & 2097152) != 0 ? null : list6, (i24 & 4194304) != 0 ? null : str17, (i24 & 8388608) != 0 ? 0 : i16, (i24 & 16777216) != 0 ? null : str18, (i24 & 33554432) != 0 ? 0 : i17, (i24 & 67108864) != 0 ? 0L : j7, (i24 & 134217728) != 0 ? null : koreanRating, (i24 & 268435456) != 0 ? null : str19, (536870912 & i24) != 0 ? null : aiContentTag, (1073741824 & i24) != 0 ? 0 : i18, (i24 & Integer.MIN_VALUE) != 0 ? 0 : i19, (i25 & 1) != 0 ? 0 : i20, (i25 & 2) != 0 ? null : str20, (i25 & 4) != 0 ? null : str21, (i25 & 8) != 0 ? 0 : i21, (i25 & 16) != 0 ? null : list7, (i25 & 32) != 0 ? null : hallBookSeries, (i25 & 64) != 0 ? 0 : i22, (i25 & 128) != 0 ? null : str22, (i25 & 256) != 0 ? null : preferenceEntryInfo, (i25 & 512) != 0 ? null : seriesCombineInfo, (i25 & 1024) != 0 ? null : str23, (i25 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str24, (i25 & 4096) != 0 ? null : str25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallBookBean copy$default(HallBookBean hallBookBean, String str, String str2, String str3, List list, int i2, long j, String str4, long j2, String str5, String str6, int i3, int i4, long j3, int i5, AdvertPopBean advertPopBean, int i6, String str7, boolean z, boolean z2, int i7, String str8, boolean z3, long j4, int i8, int i9, StartPlay startPlay, boolean z4, boolean z5, String str9, String str10, BookMarkInfo bookMarkInfo, String str11, int i10, long j5, int i11, int i12, long j6, String str12, String str13, List list2, List list3, int i13, List list4, String str14, String str15, HallBannerInfo hallBannerInfo, int i14, int i15, Integer num, RankTag rankTag, List list5, BookMarkInfo bookMarkInfo2, String str16, List list6, String str17, int i16, String str18, int i17, long j7, KoreanRating koreanRating, String str19, AiContentTag aiContentTag, int i18, int i19, int i20, String str20, String str21, int i21, List list7, HallBookSeries hallBookSeries, int i22, String str22, PreferenceEntryInfo preferenceEntryInfo, SeriesCombineInfo seriesCombineInfo, String str23, String str24, String str25, int i23, int i24, int i25, Object obj) {
        String str26 = (i23 & 1) != 0 ? hallBookBean.book_title : str;
        String str27 = (i23 & 2) != 0 ? hallBookBean.book_pic : str2;
        String str28 = (i23 & 4) != 0 ? hallBookBean.special_desc : str3;
        List list8 = (i23 & 8) != 0 ? hallBookBean.theme : list;
        int i26 = (i23 & 16) != 0 ? hallBookBean.chapter_count : i2;
        long j8 = (i23 & 32) != 0 ? hallBookBean.read_count : j;
        String str29 = (i23 & 64) != 0 ? hallBookBean.video_id : str4;
        long j9 = (i23 & 128) != 0 ? hallBookBean.duration : j2;
        String str30 = (i23 & 256) != 0 ? hallBookBean.share_text : str5;
        String str31 = (i23 & 512) != 0 ? hallBookBean.book_share_url : str6;
        String str32 = str26;
        int i27 = (i23 & 1024) != 0 ? hallBookBean.chapter_index : i3;
        int i28 = (i23 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? hallBookBean.is_preview : i4;
        String str33 = str27;
        long j10 = (i23 & 4096) != 0 ? hallBookBean.online_at : j3;
        int i29 = (i23 & 8192) != 0 ? hallBookBean.set_remind : i5;
        AdvertPopBean advertPopBean2 = (i23 & 16384) != 0 ? hallBookBean.advert_pop : advertPopBean;
        int i30 = (i23 & 32768) != 0 ? hallBookBean.video_level : i6;
        String str34 = (i23 & 65536) != 0 ? hallBookBean.trailer_bookshelf_color : str7;
        boolean z6 = (i23 & 131072) != 0 ? hallBookBean.have_trailer : z;
        boolean z7 = (i23 & 262144) != 0 ? hallBookBean.dramaBtnShowed : z2;
        int i31 = (i23 & 524288) != 0 ? hallBookBean.free_status : i7;
        String str35 = (i23 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? hallBookBean.free_date : str8;
        boolean z8 = (i23 & 2097152) != 0 ? hallBookBean.isShowDrama : z3;
        int i32 = i29;
        AdvertPopBean advertPopBean3 = advertPopBean2;
        long j11 = (i23 & 4194304) != 0 ? hallBookBean.playedTime : j4;
        boolean z9 = z8;
        int i33 = (i23 & 8388608) != 0 ? hallBookBean.get_coupon_status : i8;
        int i34 = (i23 & 16777216) != 0 ? hallBookBean.today_received_coupons : i9;
        StartPlay startPlay2 = (i23 & 33554432) != 0 ? hallBookBean.start_play : startPlay;
        boolean z10 = (i23 & 67108864) != 0 ? hallBookBean.watch_recommend : z4;
        boolean z11 = (i23 & 134217728) != 0 ? hallBookBean.next_chapter_locked : z5;
        String str36 = (i23 & 268435456) != 0 ? hallBookBean.recall_level : str9;
        String str37 = (i23 & 536870912) != 0 ? hallBookBean.rank_level : str10;
        BookMarkInfo bookMarkInfo3 = (i23 & 1073741824) != 0 ? hallBookBean.book_mark : bookMarkInfo;
        String str38 = (i23 & Integer.MIN_VALUE) != 0 ? hallBookBean.mark : str11;
        int i35 = (i24 & 1) != 0 ? hallBookBean.read_progress : i10;
        long j12 = j11;
        long j13 = (i24 & 2) != 0 ? hallBookBean.read_sec : j5;
        int i36 = i35;
        int i37 = (i24 & 4) != 0 ? hallBookBean.display_type : i11;
        int i38 = (i24 & 8) != 0 ? hallBookBean.item_type : i12;
        return hallBookBean.copy(str32, str33, str28, list8, i26, j8, str29, j9, str30, str31, i27, i28, j10, i32, advertPopBean3, i30, str34, z6, z7, i31, str35, z9, j12, i33, i34, startPlay2, z10, z11, str36, str37, bookMarkInfo3, str38, i36, j13, i37, i38, (i24 & 16) != 0 ? hallBookBean.score : j6, (i24 & 32) != 0 ? hallBookBean.title : str12, (i24 & 64) != 0 ? hallBookBean.copywriting : str13, (i24 & 128) != 0 ? hallBookBean.tag_list : list2, (i24 & 256) != 0 ? hallBookBean.rank_list : list3, (i24 & 512) != 0 ? hallBookBean.content_type : i13, (i24 & 1024) != 0 ? hallBookBean.actor_rank_list : list4, (i24 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? hallBookBean.gif_pic : str14, (i24 & 4096) != 0 ? hallBookBean.static_pic : str15, (i24 & 8192) != 0 ? hallBookBean.hallPic : hallBannerInfo, (i24 & 16384) != 0 ? hallBookBean.ranking_rule : i14, (i24 & 32768) != 0 ? hallBookBean.display_continue : i15, (i24 & 65536) != 0 ? hallBookBean.ranking_period : num, (i24 & 131072) != 0 ? hallBookBean.rank_tag : rankTag, (i24 & 262144) != 0 ? hallBookBean.cast : list5, (i24 & 524288) != 0 ? hallBookBean.continue_watch : bookMarkInfo2, (i24 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? hallBookBean.thumbnail_url : str16, (i24 & 2097152) != 0 ? hallBookBean.vtt_lang : list6, (i24 & 4194304) != 0 ? hallBookBean.hitFields : str17, (i24 & 8388608) != 0 ? hallBookBean.newBookMark : i16, (i24 & 16777216) != 0 ? hallBookBean.jumpTextKey : str18, (i24 & 33554432) != 0 ? hallBookBean.leftDays : i17, (i24 & 67108864) != 0 ? hallBookBean.continueWatchSec : j7, (i24 & 134217728) != 0 ? hallBookBean.koreanRating : koreanRating, (i24 & 268435456) != 0 ? hallBookBean.bookSubTitle : str19, (i24 & 536870912) != 0 ? hallBookBean.aiTag : aiContentTag, (i24 & 1073741824) != 0 ? hallBookBean.readEpisode : i18, (i24 & Integer.MIN_VALUE) != 0 ? hallBookBean.bookGenre : i19, (i25 & 1) != 0 ? hallBookBean.bookSource : i20, (i25 & 2) != 0 ? hallBookBean.seriesTitle : str20, (i25 & 4) != 0 ? hallBookBean.seriesId : str21, (i25 & 8) != 0 ? hallBookBean.count : i21, (i25 & 16) != 0 ? hallBookBean.list : list7, (i25 & 32) != 0 ? hallBookBean.series : hallBookSeries, (i25 & 64) != 0 ? hallBookBean.sortType : i22, (i25 & 128) != 0 ? hallBookBean.rankListConditions : str22, (i25 & 256) != 0 ? hallBookBean.userPreference : preferenceEntryInfo, (i25 & 512) != 0 ? hallBookBean.playList : seriesCombineInfo, (i25 & 1024) != 0 ? hallBookBean.online_at_timeline_text : str23, (i25 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? hallBookBean.online_at_text : str24, (i25 & 4096) != 0 ? hallBookBean.seasonName : str25);
    }

    @Override // defpackage.jn4
    @Nullable
    /* JADX INFO: renamed from: bookCoverUrl, reason: from getter */
    public String getBook_pic() {
        return this.book_pic;
    }

    @Override // defpackage.jn4
    /* JADX INFO: renamed from: bookCurrentEpisode, reason: from getter */
    public int getRead_episode() {
        return this.readEpisode;
    }

    @Override // defpackage.jn4
    @Nullable
    /* JADX INFO: renamed from: bookMarkInfo, reason: from getter */
    public BookMarkInfo getBook_mark() {
        return this.book_mark;
    }

    @Override // defpackage.jn4
    @NotNull
    public String bookPlayCount() {
        return readCountText();
    }

    @Override // defpackage.jn4
    @Nullable
    public String bookTag() {
        TagBean tagBean;
        List<TagBean> list = this.tag_list;
        if (list == null || (tagBean = (TagBean) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return tagBean.getTagName();
    }

    @Override // defpackage.jn4
    @Nullable
    /* JADX INFO: renamed from: bookTitle, reason: from getter */
    public String getBook_title() {
        return this.book_title;
    }

    @Override // defpackage.jn4
    /* JADX INFO: renamed from: bookTotalEpisode, reason: from getter */
    public int getChapter_count() {
        return this.chapter_count;
    }

    @NotNull
    public final Drawable collectDrawable() {
        Drawable drawableH = ji1.h(getIs_collect() == 1 ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_none);
        drawableH.getClass();
        return drawableH;
    }

    @Nullable
    public final String component1() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBook_share_url() {
        return this.book_share_url;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getChapter_index() {
        return this.chapter_index;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getIs_preview() {
        return this.is_preview;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getOnline_at() {
        return this.online_at;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getSet_remind() {
        return this.set_remind;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final AdvertPopBean getAdvert_pop() {
        return this.advert_pop;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getVideo_level() {
        return this.video_level;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTrailer_bookshelf_color() {
        return this.trailer_bookshelf_color;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getDramaBtnShowed() {
        return this.dramaBtnShowed;
    }

    @Nullable
    public final String component2() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getFree_status() {
        return this.free_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getFree_date() {
        return this.free_date;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsShowDrama() {
        return this.isShowDrama;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final long getPlayedTime() {
        return this.playedTime;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getGet_coupon_status() {
        return this.get_coupon_status;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getToday_received_coupons() {
        return this.today_received_coupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getWatch_recommend() {
        return this.watch_recommend;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getNext_chapter_locked() {
        return this.next_chapter_locked;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getRecall_level() {
        return this.recall_level;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getRank_level() {
        return this.rank_level;
    }

    @Nullable
    public final BookMarkInfo component31() {
        return this.book_mark;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getMark() {
        return this.mark;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getRead_progress() {
        return this.read_progress;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final long getRead_sec() {
        return this.read_sec;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getDisplay_type() {
        return this.display_type;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final int getItem_type() {
        return this.item_type;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getCopywriting() {
        return this.copywriting;
    }

    @Nullable
    public final List<String> component4() {
        return this.theme;
    }

    @Nullable
    public final List<TagBean> component40() {
        return this.tag_list;
    }

    @Nullable
    public final List<HallBookBean> component41() {
        return this.rank_list;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final int getContent_type() {
        return this.content_type;
    }

    @Nullable
    public final List<HallActorRankBean> component43() {
        return this.actor_rank_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getGif_pic() {
        return this.gif_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getStatic_pic() {
        return this.static_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final HallBannerInfo getHallPic() {
        return this.hallPic;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final int getRanking_rule() {
        return this.ranking_rule;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final int getDisplay_continue() {
        return this.display_continue;
    }

    @Nullable
    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Integer getRanking_period() {
        return this.ranking_period;
    }

    public final int component5() {
        return this.chapter_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component50, reason: from getter */
    public final RankTag getRank_tag() {
        return this.rank_tag;
    }

    @Nullable
    public final List<Cast> component51() {
        return this.cast;
    }

    @Nullable
    /* JADX INFO: renamed from: component52, reason: from getter */
    public final BookMarkInfo getContinue_watch() {
        return this.continue_watch;
    }

    @Nullable
    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    @Nullable
    public final List<String> component54() {
        return this.vtt_lang;
    }

    @Nullable
    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getHitFields() {
        return this.hitFields;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final int getNewBookMark() {
        return this.newBookMark;
    }

    @Nullable
    /* JADX INFO: renamed from: component57, reason: from getter */
    public final String getJumpTextKey() {
        return this.jumpTextKey;
    }

    /* JADX INFO: renamed from: component58, reason: from getter */
    public final int getLeftDays() {
        return this.leftDays;
    }

    /* JADX INFO: renamed from: component59, reason: from getter */
    public final long getContinueWatchSec() {
        return this.continueWatchSec;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRead_count() {
        return this.read_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component60, reason: from getter */
    public final KoreanRating getKoreanRating() {
        return this.koreanRating;
    }

    @Nullable
    /* JADX INFO: renamed from: component61, reason: from getter */
    public final String getBookSubTitle() {
        return this.bookSubTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component62, reason: from getter */
    public final AiContentTag getAiTag() {
        return this.aiTag;
    }

    public final int component63() {
        return this.readEpisode;
    }

    /* JADX INFO: renamed from: component64, reason: from getter */
    public final int getBookGenre() {
        return this.bookGenre;
    }

    /* JADX INFO: renamed from: component65, reason: from getter */
    public final int getBookSource() {
        return this.bookSource;
    }

    @Nullable
    /* JADX INFO: renamed from: component66, reason: from getter */
    public final String getSeriesTitle() {
        return this.seriesTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component67, reason: from getter */
    public final String getSeriesId() {
        return this.seriesId;
    }

    /* JADX INFO: renamed from: component68, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<BookDetailSeriesItem> component69() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVideo_id() {
        return this.video_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component70, reason: from getter */
    public final HallBookSeries getSeries() {
        return this.series;
    }

    /* JADX INFO: renamed from: component71, reason: from getter */
    public final int getSortType() {
        return this.sortType;
    }

    @Nullable
    /* JADX INFO: renamed from: component72, reason: from getter */
    public final String getRankListConditions() {
        return this.rankListConditions;
    }

    @Nullable
    /* JADX INFO: renamed from: component73, reason: from getter */
    public final PreferenceEntryInfo getUserPreference() {
        return this.userPreference;
    }

    @Nullable
    /* JADX INFO: renamed from: component74, reason: from getter */
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    @Nullable
    /* JADX INFO: renamed from: component75, reason: from getter */
    public final String getOnline_at_timeline_text() {
        return this.online_at_timeline_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component76, reason: from getter */
    public final String getOnline_at_text() {
        return this.online_at_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component77, reason: from getter */
    public final String getSeasonName() {
        return this.seasonName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShare_text() {
        return this.share_text;
    }

    @NotNull
    public final CollectBookEntity convertCollectDataBase(boolean isSyncNetwork) {
        CollectBookEntity collectBookEntity = new CollectBookEntity();
        CollectRepository companion = CollectRepository.INSTANCE.getInstance();
        String book_id = getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        collectBookEntity.setKey(companion.getKey(book_id));
        collectBookEntity.setBookId(getBook_id());
        collectBookEntity.setBookType(getBook_type());
        collectBookEntity.setTBookId(getT_book_id());
        collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
        collectBookEntity.setBookTitle(this.book_title);
        collectBookEntity.setBookPic(this.book_pic);
        collectBookEntity.setReadProgress(0);
        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        collectBookEntity.setIsSyncNetwork(isSyncNetwork);
        return collectBookEntity;
    }

    @NotNull
    public final HistoryBookEntity convertHistoryDataBase() {
        HistoryBookEntity historyBookEntity = new HistoryBookEntity();
        HistoryRepository companion = HistoryRepository.INSTANCE.getInstance();
        String book_id = getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        historyBookEntity.setKey(companion.getKey(book_id));
        historyBookEntity.setBookId(getBook_id());
        historyBookEntity.setTBookId(getT_book_id());
        historyBookEntity.setUserId(String.valueOf(xxa.a.z()));
        historyBookEntity.setBookTitle(this.book_title);
        historyBookEntity.setBookPic(this.book_pic);
        historyBookEntity.setReadProgress(0);
        historyBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        historyBookEntity.setChapterIndex(String.valueOf(getSerial_number()));
        historyBookEntity.setChapterCount(this.chapter_count);
        historyBookEntity.setIsCollect(getIs_collect() == 1);
        return historyBookEntity;
    }

    @NotNull
    public final HallBookBean copy(@Nullable String book_title, @Nullable String book_pic, @Nullable String special_desc, @Nullable List<String> theme, int chapter_count, long read_count, @Nullable String video_id, long duration, @Nullable String share_text, @Nullable String book_share_url, int chapter_index, int is_preview, long online_at, int set_remind, @Nullable AdvertPopBean advert_pop, int video_level, @Nullable String trailer_bookshelf_color, boolean have_trailer, boolean dramaBtnShowed, int free_status, @Nullable String free_date, boolean isShowDrama, long playedTime, int get_coupon_status, int today_received_coupons, @Nullable StartPlay start_play, boolean watch_recommend, boolean next_chapter_locked, @Nullable String recall_level, @Nullable String rank_level, @Nullable BookMarkInfo book_mark, @NotNull String mark, int read_progress, long read_sec, int display_type, int item_type, long score, @Nullable String title, @Nullable String copywriting, @Nullable List<TagBean> tag_list, @Nullable List<HallBookBean> rank_list, int content_type, @Nullable List<HallActorRankBean> actor_rank_list, @Nullable String gif_pic, @Nullable String static_pic, @Nullable HallBannerInfo hallPic, int ranking_rule, int display_continue, @Nullable Integer ranking_period, @Nullable RankTag rank_tag, @Nullable List<Cast> cast, @Nullable BookMarkInfo continue_watch, @Nullable String thumbnail_url, @Nullable List<String> vtt_lang, @Nullable String hitFields, int newBookMark, @Nullable String jumpTextKey, int leftDays, long continueWatchSec, @Nullable KoreanRating koreanRating, @Nullable String bookSubTitle, @Nullable AiContentTag aiTag, int readEpisode, int bookGenre, int bookSource, @Nullable String seriesTitle, @Nullable String seriesId, int count, @Nullable List<BookDetailSeriesItem> list, @Nullable HallBookSeries series, int sortType, @Nullable String rankListConditions, @Nullable PreferenceEntryInfo userPreference, @Nullable SeriesCombineInfo playList, @Nullable String online_at_timeline_text, @Nullable String online_at_text, @Nullable String seasonName) {
        mark.getClass();
        return new HallBookBean(book_title, book_pic, special_desc, theme, chapter_count, read_count, video_id, duration, share_text, book_share_url, chapter_index, is_preview, online_at, set_remind, advert_pop, video_level, trailer_bookshelf_color, have_trailer, dramaBtnShowed, free_status, free_date, isShowDrama, playedTime, get_coupon_status, today_received_coupons, start_play, watch_recommend, next_chapter_locked, recall_level, rank_level, book_mark, mark, read_progress, read_sec, display_type, item_type, score, title, copywriting, tag_list, rank_list, content_type, actor_rank_list, gif_pic, static_pic, hallPic, ranking_rule, display_continue, ranking_period, rank_tag, cast, continue_watch, thumbnail_url, vtt_lang, hitFields, newBookMark, jumpTextKey, leftDays, continueWatchSec, koreanRating, bookSubTitle, aiTag, readEpisode, bookGenre, bookSource, seriesTitle, seriesId, count, list, series, sortType, rankListConditions, userPreference, playList, online_at_timeline_text, online_at_text, seasonName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallBookBean)) {
            return false;
        }
        HallBookBean hallBookBean = (HallBookBean) other;
        return Intrinsics.b(this.book_title, hallBookBean.book_title) && Intrinsics.b(this.book_pic, hallBookBean.book_pic) && Intrinsics.b(this.special_desc, hallBookBean.special_desc) && Intrinsics.b(this.theme, hallBookBean.theme) && this.chapter_count == hallBookBean.chapter_count && this.read_count == hallBookBean.read_count && Intrinsics.b(this.video_id, hallBookBean.video_id) && this.duration == hallBookBean.duration && Intrinsics.b(this.share_text, hallBookBean.share_text) && Intrinsics.b(this.book_share_url, hallBookBean.book_share_url) && this.chapter_index == hallBookBean.chapter_index && this.is_preview == hallBookBean.is_preview && this.online_at == hallBookBean.online_at && this.set_remind == hallBookBean.set_remind && Intrinsics.b(this.advert_pop, hallBookBean.advert_pop) && this.video_level == hallBookBean.video_level && Intrinsics.b(this.trailer_bookshelf_color, hallBookBean.trailer_bookshelf_color) && this.have_trailer == hallBookBean.have_trailer && this.dramaBtnShowed == hallBookBean.dramaBtnShowed && this.free_status == hallBookBean.free_status && Intrinsics.b(this.free_date, hallBookBean.free_date) && this.isShowDrama == hallBookBean.isShowDrama && this.playedTime == hallBookBean.playedTime && this.get_coupon_status == hallBookBean.get_coupon_status && this.today_received_coupons == hallBookBean.today_received_coupons && Intrinsics.b(this.start_play, hallBookBean.start_play) && this.watch_recommend == hallBookBean.watch_recommend && this.next_chapter_locked == hallBookBean.next_chapter_locked && Intrinsics.b(this.recall_level, hallBookBean.recall_level) && Intrinsics.b(this.rank_level, hallBookBean.rank_level) && Intrinsics.b(this.book_mark, hallBookBean.book_mark) && Intrinsics.b(this.mark, hallBookBean.mark) && this.read_progress == hallBookBean.read_progress && this.read_sec == hallBookBean.read_sec && this.display_type == hallBookBean.display_type && this.item_type == hallBookBean.item_type && this.score == hallBookBean.score && Intrinsics.b(this.title, hallBookBean.title) && Intrinsics.b(this.copywriting, hallBookBean.copywriting) && Intrinsics.b(this.tag_list, hallBookBean.tag_list) && Intrinsics.b(this.rank_list, hallBookBean.rank_list) && this.content_type == hallBookBean.content_type && Intrinsics.b(this.actor_rank_list, hallBookBean.actor_rank_list) && Intrinsics.b(this.gif_pic, hallBookBean.gif_pic) && Intrinsics.b(this.static_pic, hallBookBean.static_pic) && Intrinsics.b(this.hallPic, hallBookBean.hallPic) && this.ranking_rule == hallBookBean.ranking_rule && this.display_continue == hallBookBean.display_continue && Intrinsics.b(this.ranking_period, hallBookBean.ranking_period) && Intrinsics.b(this.rank_tag, hallBookBean.rank_tag) && Intrinsics.b(this.cast, hallBookBean.cast) && Intrinsics.b(this.continue_watch, hallBookBean.continue_watch) && Intrinsics.b(this.thumbnail_url, hallBookBean.thumbnail_url) && Intrinsics.b(this.vtt_lang, hallBookBean.vtt_lang) && Intrinsics.b(this.hitFields, hallBookBean.hitFields) && this.newBookMark == hallBookBean.newBookMark && Intrinsics.b(this.jumpTextKey, hallBookBean.jumpTextKey) && this.leftDays == hallBookBean.leftDays && this.continueWatchSec == hallBookBean.continueWatchSec && Intrinsics.b(this.koreanRating, hallBookBean.koreanRating) && Intrinsics.b(this.bookSubTitle, hallBookBean.bookSubTitle) && Intrinsics.b(this.aiTag, hallBookBean.aiTag) && this.readEpisode == hallBookBean.readEpisode && this.bookGenre == hallBookBean.bookGenre && this.bookSource == hallBookBean.bookSource && Intrinsics.b(this.seriesTitle, hallBookBean.seriesTitle) && Intrinsics.b(this.seriesId, hallBookBean.seriesId) && this.count == hallBookBean.count && Intrinsics.b(this.list, hallBookBean.list) && Intrinsics.b(this.series, hallBookBean.series) && this.sortType == hallBookBean.sortType && Intrinsics.b(this.rankListConditions, hallBookBean.rankListConditions) && Intrinsics.b(this.userPreference, hallBookBean.userPreference) && Intrinsics.b(this.playList, hallBookBean.playList) && Intrinsics.b(this.online_at_timeline_text, hallBookBean.online_at_timeline_text) && Intrinsics.b(this.online_at_text, hallBookBean.online_at_text) && Intrinsics.b(this.seasonName, hallBookBean.seasonName);
    }

    @Nullable
    public final List<HallActorRankBean> getActor_rank_list() {
        return this.actor_rank_list;
    }

    @Nullable
    public final AdvertPopBean getAdvert_pop() {
        return this.advert_pop;
    }

    @Nullable
    public final AiContentTag getAiTag() {
        return this.aiTag;
    }

    public final int getBookGenre() {
        return this.bookGenre;
    }

    public final int getBookSource() {
        return this.bookSource;
    }

    @Nullable
    public final String getBookSubTitle() {
        return this.bookSubTitle;
    }

    @Nullable
    public final BookMarkInfo getBook_mark() {
        return this.book_mark;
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

    @Nullable
    public final List<Cast> getCast() {
        return this.cast;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    public final int getChapter_index() {
        return this.chapter_index;
    }

    public final int getContent_type() {
        return this.content_type;
    }

    public final long getContinueWatchSec() {
        return this.continueWatchSec;
    }

    @Nullable
    public final BookMarkInfo getContinue_watch() {
        return this.continue_watch;
    }

    @Nullable
    public final String getCopywriting() {
        return this.copywriting;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getDisplay_continue() {
        return this.display_continue;
    }

    public final int getDisplay_type() {
        return this.display_type;
    }

    public final boolean getDramaBtnShowed() {
        return this.dramaBtnShowed;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getForYouPlayReportShelfId() {
        return this.forYouPlayReportShelfId;
    }

    @Nullable
    public final String getFree_date() {
        return this.free_date;
    }

    public final int getFree_status() {
        return this.free_status;
    }

    public final int getGet_coupon_status() {
        return this.get_coupon_status;
    }

    @Nullable
    public final String getGif_pic() {
        return this.gif_pic;
    }

    @Nullable
    public final HallBannerInfo getHallPic() {
        return this.hallPic;
    }

    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    @Nullable
    public final String getHitFields() {
        return this.hitFields;
    }

    public final int getItem_type() {
        return this.item_type;
    }

    @Nullable
    public final String getJumpText() {
        String str = this.jumpText;
        return (str == null || str.length() == 0) ? ji1.o(R.string.watch_full_drama) : this.jumpText;
    }

    @Nullable
    public final String getJumpTextKey() {
        return this.jumpTextKey;
    }

    @Nullable
    public final KoreanRating getKoreanRating() {
        return this.koreanRating;
    }

    public final int getLeftDays() {
        return this.leftDays;
    }

    @Nullable
    public final List<BookDetailSeriesItem> getList() {
        return this.list;
    }

    @NotNull
    public final String getMark() {
        return this.mark;
    }

    public final int getNewBookMark() {
        return this.newBookMark;
    }

    public final boolean getNext_chapter_locked() {
        return this.next_chapter_locked;
    }

    public final long getOnline_at() {
        return this.online_at;
    }

    @Nullable
    public final String getOnline_at_text() {
        return this.online_at_text;
    }

    @Nullable
    public final String getOnline_at_timeline_text() {
        return this.online_at_timeline_text;
    }

    @Nullable
    public final PlayInfo getPlayInfo() {
        return this.playInfo;
    }

    @Nullable
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    @NotNull
    public final List<SeriesCombineBookInfo> getPlayListDisplayItems() {
        return this.playListDisplayItems;
    }

    public final int getPlayListSelectedIndex() {
        return this.playListSelectedIndex;
    }

    public final long getPlayedTime() {
        return this.playedTime;
    }

    @Nullable
    public final String getRankListConditions() {
        return this.rankListConditions;
    }

    @Nullable
    public final String getRank_level() {
        return this.rank_level;
    }

    @Nullable
    public final List<HallBookBean> getRank_list() {
        return this.rank_list;
    }

    @Nullable
    public final RankTag getRank_tag() {
        return this.rank_tag;
    }

    @Nullable
    public final Integer getRanking_period() {
        return this.ranking_period;
    }

    public final int getRanking_rule() {
        return this.ranking_rule;
    }

    public final int getReadEpisode() {
        return this.readEpisode;
    }

    public final long getRead_count() {
        return this.read_count;
    }

    public final int getRead_progress() {
        return this.read_progress;
    }

    public final long getRead_sec() {
        return this.read_sec;
    }

    @Nullable
    public final String getRecall_level() {
        return this.recall_level;
    }

    public final long getScore() {
        return this.score;
    }

    @Nullable
    public final String getSeasonName() {
        return this.seasonName;
    }

    @Nullable
    public final HallBookSeries getSeries() {
        return this.series;
    }

    @Nullable
    public final String getSeriesId() {
        return this.seriesId;
    }

    @Nullable
    public final String getSeriesTitle() {
        return this.seriesTitle;
    }

    public final int getSet_remind() {
        return this.set_remind;
    }

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    public final int getSortType() {
        return this.sortType;
    }

    @Nullable
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    public final long getStartPlayPosition() {
        return this.startPlayPosition;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getStatic_pic() {
        return this.static_pic;
    }

    @Nullable
    public final List<TagBean> getTag_list() {
        return this.tag_list;
    }

    @Nullable
    public final List<String> getTheme() {
        return this.theme;
    }

    @Nullable
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getToday_received_coupons() {
        return this.today_received_coupons;
    }

    @Nullable
    public final String getTrailer_bookshelf_color() {
        return this.trailer_bookshelf_color;
    }

    @Nullable
    public final PreferenceEntryInfo getUserPreference() {
        return this.userPreference;
    }

    @Nullable
    public final String getVideo_id() {
        return this.video_id;
    }

    public final int getVideo_level() {
        return this.video_level;
    }

    @Nullable
    public final List<String> getVtt_lang() {
        return this.vtt_lang;
    }

    public final boolean getWatch_recommend() {
        return this.watch_recommend;
    }

    public int hashCode() {
        String str = this.book_title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.book_pic;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.special_desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.theme;
        int iC = y02.c(ij6.d(this.chapter_count, (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31), 31, this.read_count);
        String str4 = this.video_id;
        int iC2 = y02.c((iC + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.duration);
        String str5 = this.share_text;
        int iHashCode4 = (iC2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.book_share_url;
        int iD = ij6.d(this.set_remind, y02.c(ij6.d(this.is_preview, ij6.d(this.chapter_index, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31), 31, this.online_at), 31);
        AdvertPopBean advertPopBean = this.advert_pop;
        int iD2 = ij6.d(this.video_level, (iD + (advertPopBean == null ? 0 : advertPopBean.hashCode())) * 31, 31);
        String str7 = this.trailer_bookshelf_color;
        int iD3 = ij6.d(this.free_status, qub.a(qub.a((iD2 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.have_trailer), 31, this.dramaBtnShowed), 31);
        String str8 = this.free_date;
        int iD4 = ij6.d(this.today_received_coupons, ij6.d(this.get_coupon_status, y02.c(qub.a((iD3 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.isShowDrama), 31, this.playedTime), 31), 31);
        StartPlay startPlay = this.start_play;
        int iA = qub.a(qub.a((iD4 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31, this.watch_recommend), 31, this.next_chapter_locked);
        String str9 = this.recall_level;
        int iHashCode5 = (iA + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.rank_level;
        int iHashCode6 = (iHashCode5 + (str10 == null ? 0 : str10.hashCode())) * 31;
        BookMarkInfo bookMarkInfo = this.book_mark;
        int iC3 = y02.c(ij6.d(this.item_type, ij6.d(this.display_type, y02.c(ij6.d(this.read_progress, y02.d((iHashCode6 + (bookMarkInfo == null ? 0 : bookMarkInfo.hashCode())) * 31, 31, this.mark), 31), 31, this.read_sec), 31), 31), 31, this.score);
        String str11 = this.title;
        int iHashCode7 = (iC3 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.copywriting;
        int iHashCode8 = (iHashCode7 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<TagBean> list2 = this.tag_list;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<HallBookBean> list3 = this.rank_list;
        int iD5 = ij6.d(this.content_type, (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31, 31);
        List<HallActorRankBean> list4 = this.actor_rank_list;
        int iHashCode10 = (iD5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str13 = this.gif_pic;
        int iHashCode11 = (iHashCode10 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.static_pic;
        int iHashCode12 = (iHashCode11 + (str14 == null ? 0 : str14.hashCode())) * 31;
        HallBannerInfo hallBannerInfo = this.hallPic;
        int iD6 = ij6.d(this.display_continue, ij6.d(this.ranking_rule, (iHashCode12 + (hallBannerInfo == null ? 0 : hallBannerInfo.hashCode())) * 31, 31), 31);
        Integer num = this.ranking_period;
        int iHashCode13 = (iD6 + (num == null ? 0 : num.hashCode())) * 31;
        RankTag rankTag = this.rank_tag;
        int iHashCode14 = (iHashCode13 + (rankTag == null ? 0 : rankTag.hashCode())) * 31;
        List<Cast> list5 = this.cast;
        int iHashCode15 = (iHashCode14 + (list5 == null ? 0 : list5.hashCode())) * 31;
        BookMarkInfo bookMarkInfo2 = this.continue_watch;
        int iHashCode16 = (iHashCode15 + (bookMarkInfo2 == null ? 0 : bookMarkInfo2.hashCode())) * 31;
        String str15 = this.thumbnail_url;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<String> list6 = this.vtt_lang;
        int iHashCode18 = (iHashCode17 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str16 = this.hitFields;
        int iD7 = ij6.d(this.newBookMark, (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31, 31);
        String str17 = this.jumpTextKey;
        int iC4 = y02.c(ij6.d(this.leftDays, (iD7 + (str17 == null ? 0 : str17.hashCode())) * 31, 31), 31, this.continueWatchSec);
        KoreanRating koreanRating = this.koreanRating;
        int iHashCode19 = (iC4 + (koreanRating == null ? 0 : koreanRating.hashCode())) * 31;
        String str18 = this.bookSubTitle;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        AiContentTag aiContentTag = this.aiTag;
        int iD8 = ij6.d(this.bookSource, ij6.d(this.bookGenre, ij6.d(this.readEpisode, (iHashCode20 + (aiContentTag == null ? 0 : aiContentTag.hashCode())) * 31, 31), 31), 31);
        String str19 = this.seriesTitle;
        int iHashCode21 = (iD8 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.seriesId;
        int iD9 = ij6.d(this.count, (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31, 31);
        List<BookDetailSeriesItem> list7 = this.list;
        int iHashCode22 = (iD9 + (list7 == null ? 0 : list7.hashCode())) * 31;
        HallBookSeries hallBookSeries = this.series;
        int iD10 = ij6.d(this.sortType, (iHashCode22 + (hallBookSeries == null ? 0 : hallBookSeries.hashCode())) * 31, 31);
        String str21 = this.rankListConditions;
        int iHashCode23 = (iD10 + (str21 == null ? 0 : str21.hashCode())) * 31;
        PreferenceEntryInfo preferenceEntryInfo = this.userPreference;
        int iHashCode24 = (iHashCode23 + (preferenceEntryInfo == null ? 0 : preferenceEntryInfo.hashCode())) * 31;
        SeriesCombineInfo seriesCombineInfo = this.playList;
        int iHashCode25 = (iHashCode24 + (seriesCombineInfo == null ? 0 : seriesCombineInfo.hashCode())) * 31;
        String str22 = this.online_at_timeline_text;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.online_at_text;
        int iHashCode27 = (iHashCode26 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.seasonName;
        return iHashCode27 + (str24 != null ? str24.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isForYouPlayListCardCandidate, reason: from getter */
    public final boolean getIsForYouPlayListCardCandidate() {
        return this.isForYouPlayListCardCandidate;
    }

    public final boolean isShowDrama() {
        return this.isShowDrama;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    @NotNull
    public final Drawable likeDrawable() {
        Drawable drawableH = ji1.h(getIs_like() == 1 ? R.drawable.icon_item_video_like : R.drawable.icon_item_video_like_none);
        drawableH.getClass();
        return drawableH;
    }

    @Override // defpackage.jn4
    public boolean loadCoverWithArgb8888() {
        return needLoadImageForARGB8888();
    }

    public final boolean needLoadImageForARGB8888() {
        return getBook_type() == 3;
    }

    @NotNull
    public final String readCountText() {
        String strR = mq5.R(this.read_count);
        strR.getClass();
        return strR;
    }

    public final void setBookGenre(int i2) {
        this.bookGenre = i2;
    }

    public final void setBookSource(int i2) {
        this.bookSource = i2;
    }

    public final void setBook_mark(@Nullable BookMarkInfo bookMarkInfo) {
        this.book_mark = bookMarkInfo;
    }

    public final void setBook_pic(@Nullable String str) {
        this.book_pic = str;
    }

    public final void setBook_share_url(@Nullable String str) {
        this.book_share_url = str;
    }

    public final void setBook_title(@Nullable String str) {
        this.book_title = str;
    }

    public final void setCast(@Nullable List<Cast> list) {
        this.cast = list;
    }

    public final void setChapter_index(int i2) {
        this.chapter_index = i2;
    }

    public final void setDisplay_type(int i2) {
        this.display_type = i2;
    }

    public final void setDramaBtnShowed(boolean z) {
        this.dramaBtnShowed = z;
    }

    public final void setForYouPlayListCardCandidate(boolean z) {
        this.isForYouPlayListCardCandidate = z;
    }

    public final void setForYouPlayReportShelfId(int i2) {
        this.forYouPlayReportShelfId = i2;
    }

    public final void setFree_date(@Nullable String str) {
        this.free_date = str;
    }

    public final void setFree_status(int i2) {
        this.free_status = i2;
    }

    public final void setGet_coupon_status(int i2) {
        this.get_coupon_status = i2;
    }

    public final void setJumpText(@Nullable String str) {
        this.jumpText = str;
    }

    public final void setLeftDays(int i2) {
        this.leftDays = i2;
    }

    public final void setMark(@NotNull String str) {
        str.getClass();
        this.mark = str;
    }

    public final void setNewBookMark(int i2) {
        this.newBookMark = i2;
    }

    public final void setNext_chapter_locked(boolean z) {
        this.next_chapter_locked = z;
    }

    public final void setOnline_at(long j) {
        this.online_at = j;
    }

    public final void setOnline_at_text(@Nullable String str) {
        this.online_at_text = str;
    }

    public final void setOnline_at_timeline_text(@Nullable String str) {
        this.online_at_timeline_text = str;
    }

    public final void setPlayInfo(@Nullable PlayInfo playInfo) {
        this.playInfo = playInfo;
    }

    public final void setPlayListDisplayItems(@NotNull List<SeriesCombineBookInfo> list) {
        list.getClass();
        this.playListDisplayItems = list;
    }

    public final void setPlayListSelectedIndex(int i2) {
        this.playListSelectedIndex = i2;
    }

    public final void setPlayedTime(long j) {
        this.playedTime = j;
    }

    public final void setRead_progress(int i2) {
        this.read_progress = i2;
    }

    public final void setSet_remind(int i2) {
        this.set_remind = i2;
    }

    public final void setShare_text(@Nullable String str) {
        this.share_text = str;
    }

    public final void setShowDrama(boolean z) {
        this.isShowDrama = z;
    }

    public final void setStartPlayPosition(long j) {
        this.startPlayPosition = j;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void setVtt_lang(@Nullable List<String> list) {
        this.vtt_lang = list;
    }

    public final void setWatch_recommend(boolean z) {
        this.watch_recommend = z;
    }

    @NotNull
    public final String themeName() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.theme;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    @NotNull
    public String toString() {
        String str = this.book_title;
        String str2 = this.book_pic;
        String str3 = this.special_desc;
        List<String> list = this.theme;
        int i2 = this.chapter_count;
        long j = this.read_count;
        String str4 = this.video_id;
        long j2 = this.duration;
        String str5 = this.share_text;
        String str6 = this.book_share_url;
        int i3 = this.chapter_index;
        int i4 = this.is_preview;
        long j3 = this.online_at;
        int i5 = this.set_remind;
        AdvertPopBean advertPopBean = this.advert_pop;
        int i6 = this.video_level;
        String str7 = this.trailer_bookshelf_color;
        boolean z = this.have_trailer;
        boolean z2 = this.dramaBtnShowed;
        int i7 = this.free_status;
        String str8 = this.free_date;
        boolean z3 = this.isShowDrama;
        long j4 = this.playedTime;
        int i8 = this.get_coupon_status;
        int i9 = this.today_received_coupons;
        StartPlay startPlay = this.start_play;
        boolean z4 = this.watch_recommend;
        boolean z5 = this.next_chapter_locked;
        String str9 = this.recall_level;
        String str10 = this.rank_level;
        BookMarkInfo bookMarkInfo = this.book_mark;
        String str11 = this.mark;
        int i10 = this.read_progress;
        long j5 = this.read_sec;
        int i11 = this.display_type;
        int i12 = this.item_type;
        long j6 = this.score;
        String str12 = this.title;
        String str13 = this.copywriting;
        List<TagBean> list2 = this.tag_list;
        List<HallBookBean> list3 = this.rank_list;
        int i13 = this.content_type;
        List<HallActorRankBean> list4 = this.actor_rank_list;
        String str14 = this.gif_pic;
        String str15 = this.static_pic;
        HallBannerInfo hallBannerInfo = this.hallPic;
        int i14 = this.ranking_rule;
        int i15 = this.display_continue;
        Integer num = this.ranking_period;
        RankTag rankTag = this.rank_tag;
        List<Cast> list5 = this.cast;
        BookMarkInfo bookMarkInfo2 = this.continue_watch;
        String str16 = this.thumbnail_url;
        List<String> list6 = this.vtt_lang;
        String str17 = this.hitFields;
        int i16 = this.newBookMark;
        String str18 = this.jumpTextKey;
        int i17 = this.leftDays;
        long j7 = this.continueWatchSec;
        KoreanRating koreanRating = this.koreanRating;
        String str19 = this.bookSubTitle;
        AiContentTag aiContentTag = this.aiTag;
        int i18 = this.readEpisode;
        int i19 = this.bookGenre;
        int i20 = this.bookSource;
        String str20 = this.seriesTitle;
        String str21 = this.seriesId;
        int i21 = this.count;
        List<BookDetailSeriesItem> list7 = this.list;
        HallBookSeries hallBookSeries = this.series;
        int i22 = this.sortType;
        String str22 = this.rankListConditions;
        PreferenceEntryInfo preferenceEntryInfo = this.userPreference;
        SeriesCombineInfo seriesCombineInfo = this.playList;
        String str23 = this.online_at_timeline_text;
        String str24 = this.online_at_text;
        String str25 = this.seasonName;
        StringBuilder sbO = dv9.o("HallBookBean(book_title=", str, ", book_pic=", str2, ", special_desc=");
        js1.t(sbO, str3, ", theme=", list, ", chapter_count=");
        sbO.append(i2);
        sbO.append(", read_count=");
        sbO.append(j);
        js1.s(sbO, ", video_id=", str4, ", duration=");
        qub.w(sbO, j2, ", share_text=", str5);
        do3.p(i3, ", book_share_url=", str6, ", chapter_index=", sbO);
        sbO.append(", is_preview=");
        sbO.append(i4);
        sbO.append(", online_at=");
        yz0.r(sbO, j3, ", set_remind=", i5);
        sbO.append(", advert_pop=");
        sbO.append(advertPopBean);
        sbO.append(", video_level=");
        sbO.append(i6);
        sbO.append(", trailer_bookshelf_color=");
        sbO.append(str7);
        sbO.append(", have_trailer=");
        sbO.append(z);
        sbO.append(", dramaBtnShowed=");
        sbO.append(z2);
        sbO.append(", free_status=");
        sbO.append(i7);
        sbO.append(", free_date=");
        sbO.append(str8);
        sbO.append(", isShowDrama=");
        sbO.append(z3);
        ij6.y(sbO, j4, ", playedTime=", ", get_coupon_status=");
        dv9.r(i8, i9, ", today_received_coupons=", ", start_play=", sbO);
        sbO.append(startPlay);
        sbO.append(", watch_recommend=");
        sbO.append(z4);
        sbO.append(", next_chapter_locked=");
        sbO.append(z5);
        sbO.append(", recall_level=");
        sbO.append(str9);
        sbO.append(", rank_level=");
        sbO.append(str10);
        sbO.append(", book_mark=");
        sbO.append(bookMarkInfo);
        sbO.append(", mark=");
        yz0.l(i10, str11, ", read_progress=", ", read_sec=", sbO);
        yz0.r(sbO, j5, ", display_type=", i11);
        sbO.append(", item_type=");
        sbO.append(i12);
        sbO.append(", score=");
        qub.w(sbO, j6, ", title=", str12);
        sbO.append(", copywriting=");
        sbO.append(str13);
        sbO.append(", tag_list=");
        sbO.append(list2);
        sbO.append(", rank_list=");
        sbO.append(list3);
        sbO.append(", content_type=");
        sbO.append(i13);
        sbO.append(", actor_rank_list=");
        sbO.append(list4);
        sbO.append(", gif_pic=");
        sbO.append(str14);
        sbO.append(", static_pic=");
        sbO.append(str15);
        sbO.append(", hallPic=");
        sbO.append(hallBannerInfo);
        v10.p(i14, i15, ", ranking_rule=", ", display_continue=", sbO);
        sbO.append(", ranking_period=");
        sbO.append(num);
        sbO.append(", rank_tag=");
        sbO.append(rankTag);
        sbO.append(", cast=");
        sbO.append(list5);
        sbO.append(", continue_watch=");
        sbO.append(bookMarkInfo2);
        sbO.append(", thumbnail_url=");
        sbO.append(str16);
        sbO.append(", vtt_lang=");
        sbO.append(list6);
        do3.p(i16, ", hitFields=", str17, ", newBookMark=", sbO);
        do3.p(i17, ", jumpTextKey=", str18, ", leftDays=", sbO);
        ij6.y(sbO, j7, ", continueWatchSec=", ", koreanRating=");
        sbO.append(koreanRating);
        sbO.append(", bookSubTitle=");
        sbO.append(str19);
        sbO.append(", aiTag=");
        sbO.append(aiContentTag);
        sbO.append(", readEpisode=");
        sbO.append(i18);
        sbO.append(", bookGenre=");
        dv9.r(i19, i20, ", bookSource=", ", seriesTitle=", sbO);
        dv9.x(sbO, str20, ", seriesId=", str21, ", count=");
        sbO.append(i21);
        sbO.append(", list=");
        sbO.append(list7);
        sbO.append(", series=");
        sbO.append(hallBookSeries);
        sbO.append(", sortType=");
        sbO.append(i22);
        sbO.append(", rankListConditions=");
        sbO.append(str22);
        sbO.append(", userPreference=");
        sbO.append(preferenceEntryInfo);
        sbO.append(", playList=");
        sbO.append(seriesCombineInfo);
        sbO.append(", online_at_timeline_text=");
        sbO.append(str23);
        sbO.append(", online_at_text=");
        return v10.j(sbO, str24, ", seasonName=", str25, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallBookBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, int i2, long j, @Nullable String str4, long j2, @Nullable String str5, @Nullable String str6, int i3, int i4, long j3, int i5, @Nullable AdvertPopBean advertPopBean, int i6, @Nullable String str7, boolean z, boolean z2, int i7, @Nullable String str8, boolean z3, long j4, int i8, int i9, @Nullable StartPlay startPlay, boolean z4, boolean z5, @Nullable String str9, @Nullable String str10, @Nullable BookMarkInfo bookMarkInfo, @NotNull String str11, int i10, long j5, int i11, int i12, long j6, @Nullable String str12, @Nullable String str13, @Nullable List<TagBean> list2, @Nullable List<HallBookBean> list3, int i13, @Nullable List<HallActorRankBean> list4, @Nullable String str14, @Nullable String str15, @Nullable HallBannerInfo hallBannerInfo, int i14, int i15, @Nullable Integer num, @Nullable RankTag rankTag, @Nullable List<Cast> list5, @Nullable BookMarkInfo bookMarkInfo2, @Nullable String str16, @Nullable List<String> list6, @Nullable String str17, int i16, @Nullable String str18, int i17, long j7, @Nullable KoreanRating koreanRating, @Nullable String str19, @Nullable AiContentTag aiContentTag, int i18, int i19, int i20, @Nullable String str20, @Nullable String str21, int i21, @Nullable List<BookDetailSeriesItem> list7, @Nullable HallBookSeries hallBookSeries, int i22, @Nullable String str22, @Nullable PreferenceEntryInfo preferenceEntryInfo, @Nullable SeriesCombineInfo seriesCombineInfo, @Nullable String str23, @Nullable String str24, @Nullable String str25) {
        super(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, false, 0, 0L, null, false, 0, 0.0f, 0, null, false, 0, 0, null, null, null, -1, 3, null);
        str11.getClass();
        this.book_title = str;
        this.book_pic = str2;
        this.special_desc = str3;
        this.theme = list;
        this.chapter_count = i2;
        this.read_count = j;
        this.video_id = str4;
        this.duration = j2;
        this.share_text = str5;
        this.book_share_url = str6;
        this.chapter_index = i3;
        this.is_preview = i4;
        this.online_at = j3;
        this.set_remind = i5;
        this.advert_pop = advertPopBean;
        this.video_level = i6;
        this.trailer_bookshelf_color = str7;
        this.have_trailer = z;
        this.dramaBtnShowed = z2;
        this.free_status = i7;
        this.free_date = str8;
        this.isShowDrama = z3;
        this.playedTime = j4;
        this.get_coupon_status = i8;
        this.today_received_coupons = i9;
        this.start_play = startPlay;
        this.watch_recommend = z4;
        this.next_chapter_locked = z5;
        this.recall_level = str9;
        this.rank_level = str10;
        this.book_mark = bookMarkInfo;
        this.mark = str11;
        this.read_progress = i10;
        this.read_sec = j5;
        this.display_type = i11;
        this.item_type = i12;
        this.score = j6;
        this.title = str12;
        this.copywriting = str13;
        this.tag_list = list2;
        this.rank_list = list3;
        this.content_type = i13;
        this.actor_rank_list = list4;
        this.gif_pic = str14;
        this.static_pic = str15;
        this.hallPic = hallBannerInfo;
        this.ranking_rule = i14;
        this.display_continue = i15;
        this.ranking_period = num;
        this.rank_tag = rankTag;
        this.cast = list5;
        this.continue_watch = bookMarkInfo2;
        this.thumbnail_url = str16;
        this.vtt_lang = list6;
        this.hitFields = str17;
        this.newBookMark = i16;
        this.jumpTextKey = str18;
        this.leftDays = i17;
        this.continueWatchSec = j7;
        this.koreanRating = koreanRating;
        this.bookSubTitle = str19;
        this.aiTag = aiContentTag;
        this.readEpisode = i18;
        this.bookGenre = i19;
        this.bookSource = i20;
        this.seriesTitle = str20;
        this.seriesId = str21;
        this.count = i21;
        this.list = list7;
        this.series = hallBookSeries;
        this.sortType = i22;
        this.rankListConditions = str22;
        this.userPreference = preferenceEntryInfo;
        this.playList = seriesCombineInfo;
        this.online_at_timeline_text = str23;
        this.online_at_text = str24;
        this.seasonName = str25;
        this.playListDisplayItems = EmptyList.INSTANCE;
    }
}
