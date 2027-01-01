package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@JsonAdapter(SysConfigInfo_GsonTypeAdapterFactory.class)
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\b\u0091\u0001\b\u0007\u0018\u00002\u00020\u0001Bé\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u00020\"\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00103\u001a\u00020\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010<\u001a\u00020\u0003\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010@\u001a\u00020\"\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010B\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010E\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G\u0012\b\b\u0002\u0010H\u001a\u00020\u0003\u0012\b\b\u0002\u0010I\u001a\u00020\u0003\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010M\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010P\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001c\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010R\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010V\u001a\u00020\"\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010X\u001a\u00020\"\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010^\u001a\u00020\u0003\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010`\u001a\u00020\u0003¢\u0006\u0004\ba\u0010bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010d\"\u0004\bh\u0010fR.\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010j\"\u0004\bn\u0010lR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010d\"\u0004\bp\u0010fR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010d\"\u0004\br\u0010fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010d\"\u0004\bt\u0010fR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010d\"\u0004\bv\u0010fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001b\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010d\"\u0005\b\u0080\u0001\u0010fR \u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010d\"\u0005\b\u0086\u0001\u0010fR\u001c\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010d\"\u0005\b\u0088\u0001\u0010fR\u001c\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010d\"\u0005\b\u008a\u0001\u0010fR\u001c\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010d\"\u0005\b\u008c\u0001\u0010fR\u001e\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u001a\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u008e\u0001\"\u0006\b\u0092\u0001\u0010\u0090\u0001R\u001b\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c¢\u0006\n\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0012\u0010\u001e\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010dR\u0012\u0010\u001f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010dR\u0012\u0010 \u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010dR\u0013\u0010!\u001a\u00020\"¢\u0006\n\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010#\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010d\"\u0005\b\u009b\u0001\u0010fR\u0015\u0010$\u001a\u0004\u0018\u00010%¢\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\u0018\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010)\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010d\"\u0005\b¦\u0001\u0010fR\u001c\u0010*\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010d\"\u0005\b¨\u0001\u0010fR \u0010+\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b©\u0001\u0010\u008e\u0001\"\u0006\bª\u0001\u0010\u0090\u0001R\u001c\u0010,\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010d\"\u0005\b¬\u0001\u0010fR\u001b\u0010-\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b-\u0010d\"\u0005\b\u00ad\u0001\u0010fR\u0015\u0010.\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0000\u001a\u0006\b®\u0001\u0010\u008e\u0001R\u0012\u0010/\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¯\u0001\u0010dR\u0013\u00100\u001a\u00020\"¢\u0006\n\n\u0000\u001a\u0006\b°\u0001\u0010\u0099\u0001R\u0015\u00101\u001a\u0004\u0018\u000102¢\u0006\n\n\u0000\u001a\u0006\b±\u0001\u0010²\u0001R\u0012\u00103\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b³\u0001\u0010dR\u0015\u00104\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0000\u001a\u0006\b´\u0001\u0010\u008e\u0001R\u0015\u00105\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0000\u001a\u0006\bµ\u0001\u0010\u008e\u0001R\u0018\u00106\u001a\u0004\u0018\u000107¢\u0006\r\n\u0003\u0010¸\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u0012\u00108\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¹\u0001\u0010dR\u0012\u00109\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010dR\u001a\u0010:\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b»\u0001\u0010¼\u0001R\u0012\u0010<\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b½\u0001\u0010dR\u0015\u0010=\u001a\u0004\u0018\u00010>¢\u0006\n\n\u0000\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010?\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÀ\u0001\u0010£\u0001R\u0013\u0010@\u001a\u00020\"¢\u0006\n\n\u0000\u001a\u0006\bÁ\u0001\u0010\u0099\u0001R\u001a\u0010A\u001a\u0004\u0018\u00010B8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010C\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÄ\u0001\u0010£\u0001R\u001a\u0010D\u001a\u0004\u0018\u00010E8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001a\u0010F\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0012\u0010H\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bÉ\u0001\u0010dR\u0012\u0010I\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bÊ\u0001\u0010dR\u0018\u0010J\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bË\u0001\u0010£\u0001R\u001a\u0010K\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÌ\u0001\u0010\u008e\u0001R\u001a\u0010L\u001a\u0004\u0018\u00010M8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u0018\u0010N\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÏ\u0001\u0010£\u0001R\u0018\u0010O\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÐ\u0001\u0010£\u0001R \u0010P\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÑ\u0001\u0010\u0094\u0001R\u0015\u0010Q\u001a\u0004\u0018\u00010R¢\u0006\n\n\u0000\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\u0015\u0010S\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0000\u001a\u0006\bÔ\u0001\u0010\u008e\u0001R\u001d\u0010T\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÕ\u0001\u0010£\u0001R\u001d\u0010U\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÖ\u0001\u0010£\u0001R\u0018\u0010V\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b×\u0001\u0010\u0099\u0001R\u001d\u0010W\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bØ\u0001\u0010£\u0001R\u0013\u0010X\u001a\u00020\"¢\u0006\n\n\u0000\u001a\u0006\bÙ\u0001\u0010\u0099\u0001R\u001d\u0010Y\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÚ\u0001\u0010£\u0001R\u001d\u0010Z\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÛ\u0001\u0010£\u0001R\u0018\u0010[\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÜ\u0001\u0010£\u0001R\u0018\u0010\\\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÝ\u0001\u0010£\u0001R\u0018\u0010]\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bÞ\u0001\u0010£\u0001R\u0012\u0010^\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bß\u0001\u0010dR\u001d\u0010_\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¤\u0001\u001a\u0006\bà\u0001\u0010£\u0001R\u001c\u0010`\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bá\u0001\u0010d\"\u0005\bâ\u0001\u0010f¨\u0006ã\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SysConfigInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "auto_unlock_switch", "", "auto_unlock_entrance_switch", "all_product", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "subscribe_product", "become_author_switch", "ads_free_switch", "vpn_switch", "player_grade_switch", "delete_account_switch", "Lcom/newleaf/app/android/victor/bean/DeleteAccoutInfo;", "foryou_player_guide_switch", "Lcom/newleaf/app/android/victor/bean/WatchFullInfo;", "festival_skin_switch", "skin_cfg", "Lcom/newleaf/app/android/victor/bean/SkinConfig;", "autoplay_voice_switch", "advert_cmp_pop_switch", "adv_unlock_btn_retain_switch", "exchange_switch", "adult_remain_text", "scary_pop_text", "cdn_dispatch", "", "Lcom/newleaf/app/android/victor/bean/CdnInfo;", "dynamic_domain_switch", "volcengine_apm_switch", "touch_impact_switch", "rewards_guide_limit_count", "", "applovin_switch", "pip_config", "Lcom/newleaf/app/android/victor/bean/PictureInPictureConfig;", "adConf", "Lcom/newleaf/app/android/victor/bean/AdRemoteConfig;", "log_manager_switch", "subscribed_toast_switch", "vip_iaa_show", "pre_ad_url", "tiktok_login_switch", "is_emulator_switch", "country_code", "first_guid_switch", "splash_adv_interval", "auto_collection_cfg", "Lcom/newleaf/app/android/victor/bean/AutoCollectionCfg;", "email_login_switch", "third_pay_web_url", "payment_protection_url", "show_player_book_detail_time", "", "push_full_intent_switch", "horizontal_screen_switch", "ugcCreatorPermanentCfg", "Lcom/newleaf/app/android/victor/bean/UgcCreatorPermanentConfig;", "adjoe_switch", "vtt_font", "Lcom/newleaf/app/android/victor/bean/SubtitleFontsConfig;", "push_trace_question_switch", "workmanager_loop_minute", "deepLinkConfig", "Lcom/newleaf/app/android/victor/bean/DeepLinkConfig;", "play_success_opt_switch", "otpPhoneLogin", "Lcom/newleaf/app/android/victor/bean/OtpPhoneLoginConfig;", "bookFeedbackInfo", "Lcom/newleaf/app/android/victor/bean/NegativeFeedBackInfo;", "report_new_switch", "close_android_front_service", "email_bind_old_switch", "iconUrl", "logoShow", "Lcom/newleaf/app/android/victor/bean/LogoShowConfig;", "dev38_http3_enable", "ali_ipa_sdk_init", "remindPosition", "email_bind_task_cfg", "Lcom/newleaf/app/android/victor/bean/EmailBindTaskConfig;", "multifunction_card_audio_url", "imgMonitorSwitch", "imgCompressionSwitch", "personalImgRate", "dev405_network_quality", "ad_play_min_time", "dev42_5_cdn_info_report_switch", "dev425_com_switch", "need_upload_log", "report_code_execution_time", "welfare_monitor_switch", "snackbar_toast_switch", "dev_sp_work_switch", "dev43_delay_player", "<init>", "(ZZLjava/util/ArrayList;Ljava/util/ArrayList;ZZZZLcom/newleaf/app/android/victor/bean/DeleteAccoutInfo;Lcom/newleaf/app/android/victor/bean/WatchFullInfo;ZLcom/newleaf/app/android/victor/bean/SkinConfig;ZZZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZIZLcom/newleaf/app/android/victor/bean/PictureInPictureConfig;Lcom/newleaf/app/android/victor/bean/AdRemoteConfig;Ljava/lang/Boolean;ZZLjava/lang/String;ZZLjava/lang/String;ZILcom/newleaf/app/android/victor/bean/AutoCollectionCfg;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZLcom/newleaf/app/android/victor/bean/UgcCreatorPermanentConfig;ZLcom/newleaf/app/android/victor/bean/SubtitleFontsConfig;Ljava/lang/Boolean;ILcom/newleaf/app/android/victor/bean/DeepLinkConfig;Ljava/lang/Boolean;Lcom/newleaf/app/android/victor/bean/OtpPhoneLoginConfig;Lcom/newleaf/app/android/victor/bean/NegativeFeedBackInfo;ZZLjava/lang/Boolean;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/LogoShowConfig;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/EmailBindTaskConfig;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;ILjava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/Boolean;Z)V", "getAuto_unlock_switch", "()Z", "setAuto_unlock_switch", "(Z)V", "getAuto_unlock_entrance_switch", "setAuto_unlock_entrance_switch", "getAll_product", "()Ljava/util/ArrayList;", "setAll_product", "(Ljava/util/ArrayList;)V", "getSubscribe_product", "setSubscribe_product", "getBecome_author_switch", "setBecome_author_switch", "getAds_free_switch", "setAds_free_switch", "getVpn_switch", "setVpn_switch", "getPlayer_grade_switch", "setPlayer_grade_switch", "getDelete_account_switch", "()Lcom/newleaf/app/android/victor/bean/DeleteAccoutInfo;", "setDelete_account_switch", "(Lcom/newleaf/app/android/victor/bean/DeleteAccoutInfo;)V", "getForyou_player_guide_switch", "()Lcom/newleaf/app/android/victor/bean/WatchFullInfo;", "setForyou_player_guide_switch", "(Lcom/newleaf/app/android/victor/bean/WatchFullInfo;)V", "getFestival_skin_switch", "setFestival_skin_switch", "getSkin_cfg", "()Lcom/newleaf/app/android/victor/bean/SkinConfig;", "setSkin_cfg", "(Lcom/newleaf/app/android/victor/bean/SkinConfig;)V", "getAutoplay_voice_switch", "setAutoplay_voice_switch", "getAdvert_cmp_pop_switch", "setAdvert_cmp_pop_switch", "getAdv_unlock_btn_retain_switch", "setAdv_unlock_btn_retain_switch", "getExchange_switch", "setExchange_switch", "getAdult_remain_text", "()Ljava/lang/String;", "setAdult_remain_text", "(Ljava/lang/String;)V", "getScary_pop_text", "setScary_pop_text", "getCdn_dispatch", "()Ljava/util/List;", "getDynamic_domain_switch", "getVolcengine_apm_switch", "getTouch_impact_switch", "getRewards_guide_limit_count", "()I", "getApplovin_switch", "setApplovin_switch", "getPip_config", "()Lcom/newleaf/app/android/victor/bean/PictureInPictureConfig;", "getAdConf", "()Lcom/newleaf/app/android/victor/bean/AdRemoteConfig;", "setAdConf", "(Lcom/newleaf/app/android/victor/bean/AdRemoteConfig;)V", "getLog_manager_switch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSubscribed_toast_switch", "setSubscribed_toast_switch", "getVip_iaa_show", "setVip_iaa_show", "getPre_ad_url", "setPre_ad_url", "getTiktok_login_switch", "setTiktok_login_switch", "set_emulator_switch", "getCountry_code", "getFirst_guid_switch", "getSplash_adv_interval", "getAuto_collection_cfg", "()Lcom/newleaf/app/android/victor/bean/AutoCollectionCfg;", "getEmail_login_switch", "getThird_pay_web_url", "getPayment_protection_url", "getShow_player_book_detail_time", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPush_full_intent_switch", "getHorizontal_screen_switch", "getUgcCreatorPermanentCfg", "()Lcom/newleaf/app/android/victor/bean/UgcCreatorPermanentConfig;", "getAdjoe_switch", "getVtt_font", "()Lcom/newleaf/app/android/victor/bean/SubtitleFontsConfig;", "getPush_trace_question_switch", "getWorkmanager_loop_minute", "getDeepLinkConfig", "()Lcom/newleaf/app/android/victor/bean/DeepLinkConfig;", "getPlay_success_opt_switch", "getOtpPhoneLogin", "()Lcom/newleaf/app/android/victor/bean/OtpPhoneLoginConfig;", "getBookFeedbackInfo", "()Lcom/newleaf/app/android/victor/bean/NegativeFeedBackInfo;", "getReport_new_switch", "getClose_android_front_service", "getEmail_bind_old_switch", "getIconUrl", "getLogoShow", "()Lcom/newleaf/app/android/victor/bean/LogoShowConfig;", "getDev38_http3_enable", "getAli_ipa_sdk_init", "getRemindPosition", "getEmail_bind_task_cfg", "()Lcom/newleaf/app/android/victor/bean/EmailBindTaskConfig;", "getMultifunction_card_audio_url", "getImgMonitorSwitch", "getImgCompressionSwitch", "getPersonalImgRate", "getDev405_network_quality", "getAd_play_min_time", "getDev42_5_cdn_info_report_switch", "getDev425_com_switch", "getNeed_upload_log", "getReport_code_execution_time", "getWelfare_monitor_switch", "getSnackbar_toast_switch", "getDev_sp_work_switch", "getDev43_delay_player", "setDev43_delay_player", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SysConfigInfo extends BaseBean {

    @Nullable
    private AdRemoteConfig adConf;
    private final int ad_play_min_time;
    private final boolean adjoe_switch;
    private boolean ads_free_switch;

    @NotNull
    private String adult_remain_text;
    private boolean adv_unlock_btn_retain_switch;
    private boolean advert_cmp_pop_switch;

    @Nullable
    private final Boolean ali_ipa_sdk_init;

    @Nullable
    private ArrayList<String> all_product;
    private boolean applovin_switch;

    @Nullable
    private final AutoCollectionCfg auto_collection_cfg;
    private boolean auto_unlock_entrance_switch;
    private boolean auto_unlock_switch;
    private boolean autoplay_voice_switch;
    private boolean become_author_switch;

    @SerializedName("book_feedback")
    @Nullable
    private final NegativeFeedBackInfo bookFeedbackInfo;

    @Nullable
    private final List<CdnInfo> cdn_dispatch;
    private final boolean close_android_front_service;

    @Nullable
    private final String country_code;

    @SerializedName(CampaignEx.JSON_KEY_DEEP_LINK_URL)
    @Nullable
    private final DeepLinkConfig deepLinkConfig;

    @Nullable
    private DeleteAccoutInfo delete_account_switch;

    @Nullable
    private final Boolean dev38_http3_enable;

    @SerializedName("dev405_network_quality")
    @Nullable
    private final Boolean dev405_network_quality;

    @SerializedName("dev425_com_switch")
    @Nullable
    private final Boolean dev425_com_switch;

    @SerializedName("dev42_5_cdn_info_report_switch")
    @Nullable
    private final Boolean dev42_5_cdn_info_report_switch;
    private boolean dev43_delay_player;

    @SerializedName("dev_sp_work_switch")
    @Nullable
    private final Boolean dev_sp_work_switch;
    private final boolean dynamic_domain_switch;

    @Nullable
    private final Boolean email_bind_old_switch;

    @Nullable
    private final EmailBindTaskConfig email_bind_task_cfg;
    private final boolean email_login_switch;
    private boolean exchange_switch;
    private boolean festival_skin_switch;
    private final boolean first_guid_switch;

    @Nullable
    private WatchFullInfo foryou_player_guide_switch;
    private final boolean horizontal_screen_switch;

    @SerializedName(CampaignEx.JSON_KEY_ICON_URL)
    @Nullable
    private final String iconUrl;

    @SerializedName("img_compression_switch")
    @Nullable
    private final Boolean imgCompressionSwitch;

    @SerializedName("img_monitor_switch")
    @Nullable
    private final Boolean imgMonitorSwitch;
    private boolean is_emulator_switch;

    @Nullable
    private final Boolean log_manager_switch;

    @SerializedName("logo_show")
    @Nullable
    private final LogoShowConfig logoShow;

    @Nullable
    private final String multifunction_card_audio_url;

    @Nullable
    private final Boolean need_upload_log;

    @SerializedName("otp_phone_login")
    @Nullable
    private final OtpPhoneLoginConfig otpPhoneLogin;

    @Nullable
    private final String payment_protection_url;

    @SerializedName("personal_img_rate")
    private final int personalImgRate;

    @Nullable
    private final PictureInPictureConfig pip_config;

    @Nullable
    private final Boolean play_success_opt_switch;
    private boolean player_grade_switch;

    @Nullable
    private String pre_ad_url;
    private final boolean push_full_intent_switch;

    @Nullable
    private final Boolean push_trace_question_switch;

    @SerializedName("remind_position")
    @Nullable
    private final List<Integer> remindPosition;

    @Nullable
    private final Boolean report_code_execution_time;
    private final boolean report_new_switch;
    private final int rewards_guide_limit_count;

    @NotNull
    private String scary_pop_text;

    @Nullable
    private final Long show_player_book_detail_time;

    @Nullable
    private SkinConfig skin_cfg;
    private final boolean snackbar_toast_switch;
    private final int splash_adv_interval;

    @Nullable
    private ArrayList<String> subscribe_product;
    private boolean subscribed_toast_switch;

    @Nullable
    private final String third_pay_web_url;
    private boolean tiktok_login_switch;
    private final boolean touch_impact_switch;

    @SerializedName("ugc_creator_permanent_cfg")
    @Nullable
    private final UgcCreatorPermanentConfig ugcCreatorPermanentCfg;
    private boolean vip_iaa_show;
    private final boolean volcengine_apm_switch;
    private boolean vpn_switch;

    @Nullable
    private final SubtitleFontsConfig vtt_font;

    @Nullable
    private final Boolean welfare_monitor_switch;
    private final int workmanager_loop_minute;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SysConfigInfo(boolean z, boolean z2, ArrayList arrayList, ArrayList arrayList2, boolean z3, boolean z4, boolean z5, boolean z6, DeleteAccoutInfo deleteAccoutInfo, WatchFullInfo watchFullInfo, boolean z7, SkinConfig skinConfig, boolean z8, boolean z9, boolean z10, boolean z11, String str, String str2, List list, boolean z12, boolean z13, boolean z14, int i2, boolean z15, PictureInPictureConfig pictureInPictureConfig, AdRemoteConfig adRemoteConfig, Boolean bool, boolean z16, boolean z17, String str3, boolean z18, boolean z19, String str4, boolean z20, int i3, AutoCollectionCfg autoCollectionCfg, boolean z21, String str5, String str6, Long l, boolean z22, boolean z23, UgcCreatorPermanentConfig ugcCreatorPermanentConfig, boolean z24, SubtitleFontsConfig subtitleFontsConfig, Boolean bool2, int i4, DeepLinkConfig deepLinkConfig, Boolean bool3, OtpPhoneLoginConfig otpPhoneLoginConfig, NegativeFeedBackInfo negativeFeedBackInfo, boolean z25, boolean z26, Boolean bool4, String str7, LogoShowConfig logoShowConfig, Boolean bool5, Boolean bool6, List list2, EmailBindTaskConfig emailBindTaskConfig, String str8, Boolean bool7, Boolean bool8, int i5, Boolean bool9, int i6, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, boolean z27, Boolean bool15, boolean z28, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z29 = (i7 & 1) != 0 ? false : z;
        boolean z30 = (i7 & 2) != 0 ? false : z2;
        ArrayList arrayList3 = (i7 & 4) != 0 ? null : arrayList;
        ArrayList arrayList4 = (i7 & 8) != 0 ? null : arrayList2;
        boolean z31 = (i7 & 16) != 0 ? false : z3;
        boolean z32 = (i7 & 32) != 0 ? false : z4;
        boolean z33 = (i7 & 64) != 0 ? false : z5;
        boolean z34 = (i7 & 128) != 0 ? false : z6;
        DeleteAccoutInfo deleteAccoutInfo2 = (i7 & 256) != 0 ? null : deleteAccoutInfo;
        WatchFullInfo watchFullInfo2 = (i7 & 512) != 0 ? null : watchFullInfo;
        boolean z35 = (i7 & 1024) != 0 ? false : z7;
        SkinConfig skinConfig2 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : skinConfig;
        boolean z36 = (i7 & 4096) != 0 ? true : z8;
        boolean z37 = z29;
        boolean z38 = (i7 & 8192) != 0 ? false : z9;
        boolean z39 = (i7 & 16384) != 0 ? false : z10;
        boolean z40 = (i7 & 32768) != 0 ? false : z11;
        String str9 = (i7 & 65536) != 0 ? "" : str;
        String str10 = (i7 & 131072) != 0 ? "" : str2;
        List list3 = (i7 & 262144) != 0 ? null : list;
        boolean z41 = (i7 & 524288) != 0 ? false : z12;
        boolean z42 = (i7 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? false : z13;
        boolean z43 = (i7 & 2097152) != 0 ? false : z14;
        int i10 = (i7 & 4194304) != 0 ? 0 : i2;
        boolean z44 = (i7 & 8388608) != 0 ? false : z15;
        PictureInPictureConfig pictureInPictureConfig2 = (i7 & 16777216) != 0 ? null : pictureInPictureConfig;
        AdRemoteConfig adRemoteConfig2 = (i7 & 33554432) != 0 ? null : adRemoteConfig;
        Boolean bool16 = (i7 & 67108864) != 0 ? Boolean.TRUE : bool;
        boolean z45 = (i7 & 134217728) != 0 ? false : z16;
        boolean z46 = (i7 & 268435456) != 0 ? true : z17;
        String str11 = (i7 & 536870912) != 0 ? "" : str3;
        boolean z47 = (i7 & 1073741824) != 0 ? false : z18;
        boolean z48 = (i7 & Integer.MIN_VALUE) != 0 ? true : z19;
        this(z37, z30, arrayList3, arrayList4, z31, z32, z33, z34, deleteAccoutInfo2, watchFullInfo2, z35, skinConfig2, z36, z38, z39, z40, str9, str10, list3, z41, z42, z43, i10, z44, pictureInPictureConfig2, adRemoteConfig2, bool16, z45, z46, str11, z47, z48, (i8 & 1) != 0 ? "" : str4, (i8 & 2) != 0 ? false : z20, (i8 & 4) != 0 ? 60 : i3, (i8 & 8) != 0 ? null : autoCollectionCfg, (i8 & 16) != 0 ? false : z21, (i8 & 32) != 0 ? "" : str5, (i8 & 64) != 0 ? "" : str6, (i8 & 128) != 0 ? null : l, (i8 & 256) != 0 ? false : z22, (i8 & 512) != 0 ? true : z23, (i8 & 1024) != 0 ? null : ugcCreatorPermanentConfig, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0 ? z24 : true, (i8 & 4096) != 0 ? null : subtitleFontsConfig, (i8 & 8192) != 0 ? null : bool2, (i8 & 16384) != 0 ? 0 : i4, (i8 & 32768) != 0 ? null : deepLinkConfig, (i8 & 65536) != 0 ? Boolean.FALSE : bool3, (i8 & 131072) != 0 ? null : otpPhoneLoginConfig, (i8 & 262144) != 0 ? null : negativeFeedBackInfo, (i8 & 524288) != 0 ? false : z25, (i8 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? false : z26, (i8 & 2097152) != 0 ? Boolean.FALSE : bool4, (i8 & 4194304) != 0 ? "" : str7, (i8 & 8388608) != 0 ? null : logoShowConfig, (i8 & 16777216) != 0 ? Boolean.FALSE : bool5, (i8 & 33554432) != 0 ? Boolean.FALSE : bool6, (i8 & 67108864) != 0 ? null : list2, (i8 & 134217728) != 0 ? null : emailBindTaskConfig, (i8 & 268435456) == 0 ? str8 : "", (i8 & 536870912) != 0 ? Boolean.FALSE : bool7, (i8 & 1073741824) != 0 ? Boolean.FALSE : bool8, (i8 & Integer.MIN_VALUE) != 0 ? 0 : i5, (i9 & 1) != 0 ? Boolean.FALSE : bool9, (i9 & 2) == 0 ? i6 : 60, (i9 & 4) != 0 ? Boolean.FALSE : bool10, (i9 & 8) != 0 ? Boolean.FALSE : bool11, (i9 & 16) != 0 ? Boolean.FALSE : bool12, (i9 & 32) != 0 ? Boolean.FALSE : bool13, (i9 & 64) != 0 ? Boolean.FALSE : bool14, (i9 & 128) != 0 ? false : z27, (i9 & 256) != 0 ? Boolean.FALSE : bool15, (i9 & 512) != 0 ? false : z28);
    }

    @Nullable
    public final AdRemoteConfig getAdConf() {
        return this.adConf;
    }

    public final int getAd_play_min_time() {
        return this.ad_play_min_time;
    }

    public final boolean getAdjoe_switch() {
        return this.adjoe_switch;
    }

    public final boolean getAds_free_switch() {
        return this.ads_free_switch;
    }

    @NotNull
    public final String getAdult_remain_text() {
        return this.adult_remain_text;
    }

    public final boolean getAdv_unlock_btn_retain_switch() {
        return this.adv_unlock_btn_retain_switch;
    }

    public final boolean getAdvert_cmp_pop_switch() {
        return this.advert_cmp_pop_switch;
    }

    @Nullable
    public final Boolean getAli_ipa_sdk_init() {
        return this.ali_ipa_sdk_init;
    }

    @Nullable
    public final ArrayList<String> getAll_product() {
        return this.all_product;
    }

    public final boolean getApplovin_switch() {
        return this.applovin_switch;
    }

    @Nullable
    public final AutoCollectionCfg getAuto_collection_cfg() {
        return this.auto_collection_cfg;
    }

    public final boolean getAuto_unlock_entrance_switch() {
        return this.auto_unlock_entrance_switch;
    }

    public final boolean getAuto_unlock_switch() {
        return this.auto_unlock_switch;
    }

    public final boolean getAutoplay_voice_switch() {
        return this.autoplay_voice_switch;
    }

    public final boolean getBecome_author_switch() {
        return this.become_author_switch;
    }

    @Nullable
    public final NegativeFeedBackInfo getBookFeedbackInfo() {
        return this.bookFeedbackInfo;
    }

    @Nullable
    public final List<CdnInfo> getCdn_dispatch() {
        return this.cdn_dispatch;
    }

    public final boolean getClose_android_front_service() {
        return this.close_android_front_service;
    }

    @Nullable
    public final String getCountry_code() {
        return this.country_code;
    }

    @Nullable
    public final DeepLinkConfig getDeepLinkConfig() {
        return this.deepLinkConfig;
    }

    @Nullable
    public final DeleteAccoutInfo getDelete_account_switch() {
        return this.delete_account_switch;
    }

    @Nullable
    public final Boolean getDev38_http3_enable() {
        return this.dev38_http3_enable;
    }

    @Nullable
    public final Boolean getDev405_network_quality() {
        return this.dev405_network_quality;
    }

    @Nullable
    public final Boolean getDev425_com_switch() {
        return this.dev425_com_switch;
    }

    @Nullable
    public final Boolean getDev42_5_cdn_info_report_switch() {
        return this.dev42_5_cdn_info_report_switch;
    }

    public final boolean getDev43_delay_player() {
        return this.dev43_delay_player;
    }

    @Nullable
    public final Boolean getDev_sp_work_switch() {
        return this.dev_sp_work_switch;
    }

    public final boolean getDynamic_domain_switch() {
        return this.dynamic_domain_switch;
    }

    @Nullable
    public final Boolean getEmail_bind_old_switch() {
        return this.email_bind_old_switch;
    }

    @Nullable
    public final EmailBindTaskConfig getEmail_bind_task_cfg() {
        return this.email_bind_task_cfg;
    }

    public final boolean getEmail_login_switch() {
        return this.email_login_switch;
    }

    public final boolean getExchange_switch() {
        return this.exchange_switch;
    }

    public final boolean getFestival_skin_switch() {
        return this.festival_skin_switch;
    }

    public final boolean getFirst_guid_switch() {
        return this.first_guid_switch;
    }

    @Nullable
    public final WatchFullInfo getForyou_player_guide_switch() {
        return this.foryou_player_guide_switch;
    }

    public final boolean getHorizontal_screen_switch() {
        return this.horizontal_screen_switch;
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    public final Boolean getImgCompressionSwitch() {
        return this.imgCompressionSwitch;
    }

    @Nullable
    public final Boolean getImgMonitorSwitch() {
        return this.imgMonitorSwitch;
    }

    @Nullable
    public final Boolean getLog_manager_switch() {
        return this.log_manager_switch;
    }

    @Nullable
    public final LogoShowConfig getLogoShow() {
        return this.logoShow;
    }

    @Nullable
    public final String getMultifunction_card_audio_url() {
        return this.multifunction_card_audio_url;
    }

    @Nullable
    public final Boolean getNeed_upload_log() {
        return this.need_upload_log;
    }

    @Nullable
    public final OtpPhoneLoginConfig getOtpPhoneLogin() {
        return this.otpPhoneLogin;
    }

    @Nullable
    public final String getPayment_protection_url() {
        return this.payment_protection_url;
    }

    public final int getPersonalImgRate() {
        return this.personalImgRate;
    }

    @Nullable
    public final PictureInPictureConfig getPip_config() {
        return this.pip_config;
    }

    @Nullable
    public final Boolean getPlay_success_opt_switch() {
        return this.play_success_opt_switch;
    }

    public final boolean getPlayer_grade_switch() {
        return this.player_grade_switch;
    }

    @Nullable
    public final String getPre_ad_url() {
        return this.pre_ad_url;
    }

    public final boolean getPush_full_intent_switch() {
        return this.push_full_intent_switch;
    }

    @Nullable
    public final Boolean getPush_trace_question_switch() {
        return this.push_trace_question_switch;
    }

    @Nullable
    public final List<Integer> getRemindPosition() {
        return this.remindPosition;
    }

    @Nullable
    public final Boolean getReport_code_execution_time() {
        return this.report_code_execution_time;
    }

    public final boolean getReport_new_switch() {
        return this.report_new_switch;
    }

    public final int getRewards_guide_limit_count() {
        return this.rewards_guide_limit_count;
    }

    @NotNull
    public final String getScary_pop_text() {
        return this.scary_pop_text;
    }

    @Nullable
    public final Long getShow_player_book_detail_time() {
        return this.show_player_book_detail_time;
    }

    @Nullable
    public final SkinConfig getSkin_cfg() {
        return this.skin_cfg;
    }

    public final boolean getSnackbar_toast_switch() {
        return this.snackbar_toast_switch;
    }

    public final int getSplash_adv_interval() {
        return this.splash_adv_interval;
    }

    @Nullable
    public final ArrayList<String> getSubscribe_product() {
        return this.subscribe_product;
    }

    public final boolean getSubscribed_toast_switch() {
        return this.subscribed_toast_switch;
    }

    @Nullable
    public final String getThird_pay_web_url() {
        return this.third_pay_web_url;
    }

    public final boolean getTiktok_login_switch() {
        return this.tiktok_login_switch;
    }

    public final boolean getTouch_impact_switch() {
        return this.touch_impact_switch;
    }

    @Nullable
    public final UgcCreatorPermanentConfig getUgcCreatorPermanentCfg() {
        return this.ugcCreatorPermanentCfg;
    }

    public final boolean getVip_iaa_show() {
        return this.vip_iaa_show;
    }

    public final boolean getVolcengine_apm_switch() {
        return this.volcengine_apm_switch;
    }

    public final boolean getVpn_switch() {
        return this.vpn_switch;
    }

    @Nullable
    public final SubtitleFontsConfig getVtt_font() {
        return this.vtt_font;
    }

    @Nullable
    public final Boolean getWelfare_monitor_switch() {
        return this.welfare_monitor_switch;
    }

    public final int getWorkmanager_loop_minute() {
        return this.workmanager_loop_minute;
    }

    /* JADX INFO: renamed from: is_emulator_switch, reason: from getter */
    public final boolean getIs_emulator_switch() {
        return this.is_emulator_switch;
    }

    public final void setAdConf(@Nullable AdRemoteConfig adRemoteConfig) {
        this.adConf = adRemoteConfig;
    }

    public final void setAds_free_switch(boolean z) {
        this.ads_free_switch = z;
    }

    public final void setAdult_remain_text(@NotNull String str) {
        str.getClass();
        this.adult_remain_text = str;
    }

    public final void setAdv_unlock_btn_retain_switch(boolean z) {
        this.adv_unlock_btn_retain_switch = z;
    }

    public final void setAdvert_cmp_pop_switch(boolean z) {
        this.advert_cmp_pop_switch = z;
    }

    public final void setAll_product(@Nullable ArrayList<String> arrayList) {
        this.all_product = arrayList;
    }

    public final void setApplovin_switch(boolean z) {
        this.applovin_switch = z;
    }

    public final void setAuto_unlock_entrance_switch(boolean z) {
        this.auto_unlock_entrance_switch = z;
    }

    public final void setAuto_unlock_switch(boolean z) {
        this.auto_unlock_switch = z;
    }

    public final void setAutoplay_voice_switch(boolean z) {
        this.autoplay_voice_switch = z;
    }

    public final void setBecome_author_switch(boolean z) {
        this.become_author_switch = z;
    }

    public final void setDelete_account_switch(@Nullable DeleteAccoutInfo deleteAccoutInfo) {
        this.delete_account_switch = deleteAccoutInfo;
    }

    public final void setDev43_delay_player(boolean z) {
        this.dev43_delay_player = z;
    }

    public final void setExchange_switch(boolean z) {
        this.exchange_switch = z;
    }

    public final void setFestival_skin_switch(boolean z) {
        this.festival_skin_switch = z;
    }

    public final void setForyou_player_guide_switch(@Nullable WatchFullInfo watchFullInfo) {
        this.foryou_player_guide_switch = watchFullInfo;
    }

    public final void setPlayer_grade_switch(boolean z) {
        this.player_grade_switch = z;
    }

    public final void setPre_ad_url(@Nullable String str) {
        this.pre_ad_url = str;
    }

    public final void setScary_pop_text(@NotNull String str) {
        str.getClass();
        this.scary_pop_text = str;
    }

    public final void setSkin_cfg(@Nullable SkinConfig skinConfig) {
        this.skin_cfg = skinConfig;
    }

    public final void setSubscribe_product(@Nullable ArrayList<String> arrayList) {
        this.subscribe_product = arrayList;
    }

    public final void setSubscribed_toast_switch(boolean z) {
        this.subscribed_toast_switch = z;
    }

    public final void setTiktok_login_switch(boolean z) {
        this.tiktok_login_switch = z;
    }

    public final void setVip_iaa_show(boolean z) {
        this.vip_iaa_show = z;
    }

    public final void setVpn_switch(boolean z) {
        this.vpn_switch = z;
    }

    public final void set_emulator_switch(boolean z) {
        this.is_emulator_switch = z;
    }

    public SysConfigInfo(boolean z, boolean z2, @Nullable ArrayList<String> arrayList, @Nullable ArrayList<String> arrayList2, boolean z3, boolean z4, boolean z5, boolean z6, @Nullable DeleteAccoutInfo deleteAccoutInfo, @Nullable WatchFullInfo watchFullInfo, boolean z7, @Nullable SkinConfig skinConfig, boolean z8, boolean z9, boolean z10, boolean z11, @NotNull String str, @NotNull String str2, @Nullable List<CdnInfo> list, boolean z12, boolean z13, boolean z14, int i2, boolean z15, @Nullable PictureInPictureConfig pictureInPictureConfig, @Nullable AdRemoteConfig adRemoteConfig, @Nullable Boolean bool, boolean z16, boolean z17, @Nullable String str3, boolean z18, boolean z19, @Nullable String str4, boolean z20, int i3, @Nullable AutoCollectionCfg autoCollectionCfg, boolean z21, @Nullable String str5, @Nullable String str6, @Nullable Long l, boolean z22, boolean z23, @Nullable UgcCreatorPermanentConfig ugcCreatorPermanentConfig, boolean z24, @Nullable SubtitleFontsConfig subtitleFontsConfig, @Nullable Boolean bool2, int i4, @Nullable DeepLinkConfig deepLinkConfig, @Nullable Boolean bool3, @Nullable OtpPhoneLoginConfig otpPhoneLoginConfig, @Nullable NegativeFeedBackInfo negativeFeedBackInfo, boolean z25, boolean z26, @Nullable Boolean bool4, @Nullable String str7, @Nullable LogoShowConfig logoShowConfig, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable List<Integer> list2, @Nullable EmailBindTaskConfig emailBindTaskConfig, @Nullable String str8, @Nullable Boolean bool7, @Nullable Boolean bool8, int i5, @Nullable Boolean bool9, int i6, @Nullable Boolean bool10, @Nullable Boolean bool11, @Nullable Boolean bool12, @Nullable Boolean bool13, @Nullable Boolean bool14, boolean z27, @Nullable Boolean bool15, boolean z28) {
        str.getClass();
        str2.getClass();
        this.auto_unlock_switch = z;
        this.auto_unlock_entrance_switch = z2;
        this.all_product = arrayList;
        this.subscribe_product = arrayList2;
        this.become_author_switch = z3;
        this.ads_free_switch = z4;
        this.vpn_switch = z5;
        this.player_grade_switch = z6;
        this.delete_account_switch = deleteAccoutInfo;
        this.foryou_player_guide_switch = watchFullInfo;
        this.festival_skin_switch = z7;
        this.skin_cfg = skinConfig;
        this.autoplay_voice_switch = z8;
        this.advert_cmp_pop_switch = z9;
        this.adv_unlock_btn_retain_switch = z10;
        this.exchange_switch = z11;
        this.adult_remain_text = str;
        this.scary_pop_text = str2;
        this.cdn_dispatch = list;
        this.dynamic_domain_switch = z12;
        this.volcengine_apm_switch = z13;
        this.touch_impact_switch = z14;
        this.rewards_guide_limit_count = i2;
        this.applovin_switch = z15;
        this.pip_config = pictureInPictureConfig;
        this.adConf = adRemoteConfig;
        this.log_manager_switch = bool;
        this.subscribed_toast_switch = z16;
        this.vip_iaa_show = z17;
        this.pre_ad_url = str3;
        this.tiktok_login_switch = z18;
        this.is_emulator_switch = z19;
        this.country_code = str4;
        this.first_guid_switch = z20;
        this.splash_adv_interval = i3;
        this.auto_collection_cfg = autoCollectionCfg;
        this.email_login_switch = z21;
        this.third_pay_web_url = str5;
        this.payment_protection_url = str6;
        this.show_player_book_detail_time = l;
        this.push_full_intent_switch = z22;
        this.horizontal_screen_switch = z23;
        this.ugcCreatorPermanentCfg = ugcCreatorPermanentConfig;
        this.adjoe_switch = z24;
        this.vtt_font = subtitleFontsConfig;
        this.push_trace_question_switch = bool2;
        this.workmanager_loop_minute = i4;
        this.deepLinkConfig = deepLinkConfig;
        this.play_success_opt_switch = bool3;
        this.otpPhoneLogin = otpPhoneLoginConfig;
        this.bookFeedbackInfo = negativeFeedBackInfo;
        this.report_new_switch = z25;
        this.close_android_front_service = z26;
        this.email_bind_old_switch = bool4;
        this.iconUrl = str7;
        this.logoShow = logoShowConfig;
        this.dev38_http3_enable = bool5;
        this.ali_ipa_sdk_init = bool6;
        this.remindPosition = list2;
        this.email_bind_task_cfg = emailBindTaskConfig;
        this.multifunction_card_audio_url = str8;
        this.imgMonitorSwitch = bool7;
        this.imgCompressionSwitch = bool8;
        this.personalImgRate = i5;
        this.dev405_network_quality = bool9;
        this.ad_play_min_time = i6;
        this.dev42_5_cdn_info_report_switch = bool10;
        this.dev425_com_switch = bool11;
        this.need_upload_log = bool12;
        this.report_code_execution_time = bool13;
        this.welfare_monitor_switch = bool14;
        this.snackbar_toast_switch = z27;
        this.dev_sp_work_switch = bool15;
        this.dev43_delay_player = z28;
    }

    public SysConfigInfo() {
        this(false, false, null, null, false, false, false, false, null, null, false, null, false, false, false, false, null, null, null, false, false, false, 0, false, null, null, null, false, false, null, false, false, null, false, 0, null, false, null, null, null, false, false, null, false, null, null, 0, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, false, null, false, -1, -1, 1023, null);
    }
}
