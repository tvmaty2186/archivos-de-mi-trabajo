package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@JsonAdapter(UserInfo_GsonTypeAdapterFactory.class)
@Metadata(d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0003\b³\u0001\b\u0007\u0018\u00002\u00020\u0001B\u008d\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010!\u001a\u00020\f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010(\u001a\u00020\f\u0012\b\b\u0002\u0010)\u001a\u00020\f\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010.\u001a\u00020\f\u0012\b\b\u0002\u0010/\u001a\u00020\f\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010<\u001a\u00020\u0003\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010?\u001a\u00020\f\u0012\b\b\u0002\u0010@\u001a\u00020\u0003\u0012\b\b\u0002\u0010A\u001a\u00020\u0003\u0012\b\b\u0002\u0010B\u001a\u00020\f\u0012\b\b\u0002\u0010C\u001a\u00020\f\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010E\u001a\u00020\f\u0012\b\b\u0002\u0010F\u001a\u00020\f\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010I\u001a\u00020\f\u0012\b\b\u0002\u0010J\u001a\u00020\f\u0012\b\b\u0002\u0010K\u001a\u00020\f\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010N\u001a\u00020\f\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P\u0012\b\b\u0002\u0010Q\u001a\u00020\f\u0012\b\b\u0002\u0010R\u001a\u00020\f\u0012\b\b\u0002\u0010S\u001a\u00020\u0003\u0012\b\b\u0002\u0010T\u001a\u00020\u0003\u0012\b\b\u0002\u0010U\u001a\u00020\u0003\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010W\u0012\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010Y\u001a\u00020\f\u0012\b\b\u0002\u0010Z\u001a\u00020\f\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010]\u0012\b\b\u0002\u0010^\u001a\u00020\u0003\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010`\u0012\b\b\u0002\u0010a\u001a\u00020\f\u0012\b\b\u0002\u0010b\u001a\u00020\u0003\u0012\b\b\u0002\u0010c\u001a\u00020\f\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010e\u001a\u00020\f\u0012\b\b\u0002\u0010f\u001a\u00020\u0003\u0012\b\b\u0002\u0010g\u001a\u00020\u0003\u0012\b\b\u0002\u0010h\u001a\u00020i\u0012\u0010\b\u0002\u0010j\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010k¢\u0006\u0004\bm\u0010nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010o\"\u0004\bp\u0010qR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010s\"\u0004\bw\u0010uR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010{\u001a\u0004\b\u0007\u0010x\"\u0004\by\u0010zR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010{\u001a\u0004\b\b\u0010x\"\u0004\b|\u0010zR\u001d\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\r\u0010o\"\u0005\b\u0085\u0001\u0010qR\u001c\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010o\"\u0005\b\u0087\u0001\u0010qR\u001c\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010o\"\u0005\b\u0089\u0001\u0010qR2\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001d\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0014\u0010\u0082\u0001\"\u0006\b\u008e\u0001\u0010\u0084\u0001R\u001b\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u0015\u0010o\"\u0005\b\u008f\u0001\u0010qR\u001e\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0082\u0001\"\u0006\b\u0091\u0001\u0010\u0084\u0001R\u001e\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0082\u0001\"\u0006\b\u0093\u0001\u0010\u0084\u0001R\u0013\u0010\u0018\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0082\u0001R\u001e\u0010\u0019\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0095\u0001\u0010\u0082\u0001\"\u0006\b\u0096\u0001\u0010\u0084\u0001R\u001e\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0082\u0001\"\u0006\b\u0098\u0001\u0010\u0084\u0001R\u001b\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u001b\u0010o\"\u0005\b\u0099\u0001\u0010qR\u001e\u0010\u001c\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u0082\u0001\"\u0006\b\u009b\u0001\u0010\u0084\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010!\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b \u0001\u0010\u0082\u0001R\u001a\u0010\"\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010$\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010¥\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R'\u0010%\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0003\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010¤\u0001\"\u0006\b§\u0001\u0010¨\u0001R \u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R\u001e\u0010(\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u00ad\u0001\u0010\u0082\u0001\"\u0006\b®\u0001\u0010\u0084\u0001R\u0013\u0010)\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\b¯\u0001\u0010\u0082\u0001R \u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R$\u0010,\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R\"\u0010.\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¸\u0001\u0010\u0082\u0001\"\u0006\b¹\u0001\u0010\u0084\u0001R\"\u0010/\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bº\u0001\u0010\u0082\u0001\"\u0006\b»\u0001\u0010\u0084\u0001R$\u00100\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R$\u00102\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R$\u00104\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R'\u00106\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0003\u0010¥\u0001\u001a\u0006\bÈ\u0001\u0010¤\u0001\"\u0006\bÉ\u0001\u0010¨\u0001R \u00107\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010o\"\u0005\bË\u0001\u0010qR$\u00108\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R$\u0010:\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R \u0010<\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010o\"\u0005\bÕ\u0001\u0010qR \u0010=\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u0010?\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÚ\u0001\u0010\u0082\u0001R\u0017\u0010@\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÛ\u0001\u0010oR \u0010A\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÜ\u0001\u0010o\"\u0005\bÝ\u0001\u0010qR\"\u0010B\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÞ\u0001\u0010\u0082\u0001\"\u0006\bß\u0001\u0010\u0084\u0001R\"\u0010C\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bà\u0001\u0010\u0082\u0001\"\u0006\bá\u0001\u0010\u0084\u0001R\u001e\u0010D\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bâ\u0001\u0010s\"\u0005\bã\u0001\u0010uR\u0013\u0010E\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\bä\u0001\u0010\u0082\u0001R\u0013\u0010F\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\bå\u0001\u0010\u0082\u0001R\u0016\u0010G\u001a\u0004\u0018\u00010\u0003¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\bæ\u0001\u0010xR\u0016\u0010H\u001a\u0004\u0018\u00010\u0003¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\bç\u0001\u0010xR\u001e\u0010I\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bè\u0001\u0010\u0082\u0001\"\u0006\bé\u0001\u0010\u0084\u0001R\u0013\u0010J\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\bê\u0001\u0010\u0082\u0001R\u0013\u0010K\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\bë\u0001\u0010\u0082\u0001R\u0016\u0010L\u001a\u0004\u0018\u00010\u0003¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\bì\u0001\u0010xR\u0016\u0010M\u001a\u0004\u0018\u00010\u0003¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\bí\u0001\u0010xR\u001d\u0010N\u001a\u00020\fX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bN\u0010\u0082\u0001\"\u0006\bî\u0001\u0010\u0084\u0001R \u0010O\u001a\u0004\u0018\u00010PX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R\u001e\u0010Q\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bó\u0001\u0010\u0082\u0001\"\u0006\bô\u0001\u0010\u0084\u0001R\u001e\u0010R\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bõ\u0001\u0010\u0082\u0001\"\u0006\bö\u0001\u0010\u0084\u0001R\u001c\u0010S\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b÷\u0001\u0010o\"\u0005\bø\u0001\u0010qR\u001c\u0010T\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bù\u0001\u0010o\"\u0005\bú\u0001\u0010qR\u001c\u0010U\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bû\u0001\u0010o\"\u0005\bü\u0001\u0010qR$\u0010V\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R\"\u0010X\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0002\u0010s\"\u0005\b\u0082\u0002\u0010uR\u001e\u0010Y\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0083\u0002\u0010\u0082\u0001\"\u0006\b\u0084\u0002\u0010\u0084\u0001R\u001e\u0010Z\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0002\u0010\u0082\u0001\"\u0006\b\u0086\u0002\u0010\u0084\u0001R\u001e\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0002\u0010s\"\u0005\b\u0088\u0002\u0010uR\u0015\u0010\\\u001a\u0004\u0018\u00010]¢\u0006\n\n\u0000\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0012\u0010^\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0002\u0010oR\u0015\u0010_\u001a\u0004\u0018\u00010`¢\u0006\n\n\u0000\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0013\u0010a\u001a\u00020\f¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0002\u0010\u0082\u0001R\u0012\u0010b\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0002\u0010oR\u0018\u0010c\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0090\u0002\u0010\u0082\u0001R\u0019\u0010d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0002\u0010sR\u0018\u0010e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0002\u0010\u0082\u0001R\u001c\u0010f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0002\u0010o\"\u0005\b\u0094\u0002\u0010qR \u0010g\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0002\u0010o\"\u0005\b\u0096\u0002\u0010qR\"\u0010h\u001a\u00020i8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R&\u0010j\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010kX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002¨\u0006\u009f\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UserInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "is_forbid", "", "session", "", "read_record", "is_auto", "is_new_user", "user_info", "Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "paypal_switch", "", "is_prefer_pay_method", "welcome_bonus", "add_welcome_bonus_success", "test_group", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/bean/UserTestGroupInfo;", "Lkotlin/collections/ArrayList;", "is_soft_decode", "is_next_day_login", "video_player_adv_switch", "hot_splash_ad_switch", "earn_rewards_tab_switch", "account_bind_from_player_switch", "earn_rewards_player_switch", "is_48h_user", "fast_pay_default_select_switch", "notificationPermission", "Lcom/newleaf/app/android/victor/bean/PermissionSwitch;", "paymentProcessEmailBindSwitch", "Lcom/newleaf/app/android/victor/bean/PaymentProcessEmailBindSwitch;", "thirdLoginDialogGuideSwitch", "hallLoginRewardSwitch", "Lcom/newleaf/app/android/victor/bean/HallLoginRewardSwitch;", "userProtocolSwitch", "myListTabSwitch", "h5_payment_entrance", "Lcom/newleaf/app/android/victor/bean/H5PaymentEntrance;", "allow_shot", "pip_default_status_switch", "disable_pop_ups", "Lcom/newleaf/app/android/victor/bean/AccountBannedInfo;", "vipEntrance", "Lcom/newleaf/app/android/victor/bean/SubscribeInfoText;", "tkBindEmailSwitch", "tkIfAvailable", "webEarnRewardInfo", "Lcom/newleaf/app/android/victor/bean/WebEarnRewardInfo;", "vipLimitTimePopup", "Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "retainPopup", "Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;", "appThirdPaySwitch", "adModeType", "comebackPagePop", "Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;", "ecpmGrade", "Lcom/newleaf/app/android/victor/bean/EcpmGrade;", "readCountScoreSwitch", "start_ad_switch", "Lcom/newleaf/app/android/victor/bean/StartAdSwitch;", "hallBackPressOpt", "hasInsertScreenAdv", "creatorUnreadCount", "thirdLoginPopupSwitch", "renewalFailedMessageSwitch", "incentive_video_ad_unit", "sequential_switches", "lowMemoryKillApp", "backgroundKillMinutes", "adTriggerDuration", "threadShrinking", "h5_performance_monitor_switch", "checus_audit_switch", "hsprlcnt", "mlprlcnt", "is_russia_user", "third_discount", "Lcom/newleaf/app/android/victor/bean/ThirdPayDiscount;", "coins_bonus_split_switch", "vip_list_new_ui_switch", "coins_exchange", "bonus_exchange", "incentive_fill_display_sec", "subscriptionManagement", "Lcom/newleaf/app/android/victor/bean/SubscriptionManagementEntryInfo;", "adjoeSdkHash", "third_pay_compliance_switch", "otp_activating_switch", "login_country", "email_bind_task_cfg", "Lcom/newleaf/app/android/victor/bean/EmailBindDialogConfig;", "reward_coin", "vip_activated", "Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "phone_login_switch", "sms_send_count_down", "adSdkSwitch", "assetInfoPage", "imSwitch", "uac_privilege", "popupBundleSwitch", "popupBundleInterval", "", "claimable_subscription_coupons", "", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/UserInfoDetail;ZIIILjava/util/ArrayList;ZIZZZZZIZLcom/newleaf/app/android/victor/bean/PermissionSwitch;Lcom/newleaf/app/android/victor/bean/PaymentProcessEmailBindSwitch;ZLcom/newleaf/app/android/victor/bean/HallLoginRewardSwitch;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/newleaf/app/android/victor/bean/H5PaymentEntrance;ZZLcom/newleaf/app/android/victor/bean/AccountBannedInfo;Lcom/newleaf/app/android/victor/bean/SubscribeInfoText;ZZLcom/newleaf/app/android/victor/bean/WebEarnRewardInfo;Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;Ljava/lang/Boolean;ILcom/newleaf/app/android/victor/bean/ComebackPackagePop;Lcom/newleaf/app/android/victor/bean/EcpmGrade;ILcom/newleaf/app/android/victor/bean/StartAdSwitch;ZIIZZLjava/lang/String;ZZLjava/lang/Integer;Ljava/lang/Integer;ZZZLjava/lang/Integer;Ljava/lang/Integer;ZLcom/newleaf/app/android/victor/bean/ThirdPayDiscount;ZZIIILcom/newleaf/app/android/victor/bean/SubscriptionManagementEntryInfo;Ljava/lang/String;ZZLjava/lang/String;Lcom/newleaf/app/android/victor/bean/EmailBindDialogConfig;ILcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;ZIZLjava/lang/String;ZIIJLjava/util/List;)V", "()I", "set_forbid", "(I)V", "getSession", "()Ljava/lang/String;", "setSession", "(Ljava/lang/String;)V", "getRead_record", "setRead_record", "()Ljava/lang/Integer;", "set_auto", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "set_new_user", "getUser_info", "()Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "setUser_info", "(Lcom/newleaf/app/android/victor/bean/UserInfoDetail;)V", "getPaypal_switch", "()Z", "setPaypal_switch", "(Z)V", "set_prefer_pay_method", "getWelcome_bonus", "setWelcome_bonus", "getAdd_welcome_bonus_success", "setAdd_welcome_bonus_success", "getTest_group", "()Ljava/util/ArrayList;", "setTest_group", "(Ljava/util/ArrayList;)V", "set_soft_decode", "set_next_day_login", "getVideo_player_adv_switch", "setVideo_player_adv_switch", "getHot_splash_ad_switch", "setHot_splash_ad_switch", "getEarn_rewards_tab_switch", "getAccount_bind_from_player_switch", "setAccount_bind_from_player_switch", "getEarn_rewards_player_switch", "setEarn_rewards_player_switch", "set_48h_user", "getFast_pay_default_select_switch", "setFast_pay_default_select_switch", "getNotificationPermission", "()Lcom/newleaf/app/android/victor/bean/PermissionSwitch;", "getPaymentProcessEmailBindSwitch", "()Lcom/newleaf/app/android/victor/bean/PaymentProcessEmailBindSwitch;", "getThirdLoginDialogGuideSwitch", "getHallLoginRewardSwitch", "()Lcom/newleaf/app/android/victor/bean/HallLoginRewardSwitch;", "getUserProtocolSwitch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMyListTabSwitch", "setMyListTabSwitch", "(Ljava/lang/Boolean;)V", "getH5_payment_entrance", "()Lcom/newleaf/app/android/victor/bean/H5PaymentEntrance;", "setH5_payment_entrance", "(Lcom/newleaf/app/android/victor/bean/H5PaymentEntrance;)V", "getAllow_shot", "setAllow_shot", "getPip_default_status_switch", "getDisable_pop_ups", "()Lcom/newleaf/app/android/victor/bean/AccountBannedInfo;", "setDisable_pop_ups", "(Lcom/newleaf/app/android/victor/bean/AccountBannedInfo;)V", "getVipEntrance", "()Lcom/newleaf/app/android/victor/bean/SubscribeInfoText;", "setVipEntrance", "(Lcom/newleaf/app/android/victor/bean/SubscribeInfoText;)V", "getTkBindEmailSwitch", "setTkBindEmailSwitch", "getTkIfAvailable", "setTkIfAvailable", "getWebEarnRewardInfo", "()Lcom/newleaf/app/android/victor/bean/WebEarnRewardInfo;", "setWebEarnRewardInfo", "(Lcom/newleaf/app/android/victor/bean/WebEarnRewardInfo;)V", "getVipLimitTimePopup", "()Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "setVipLimitTimePopup", "(Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;)V", "getRetainPopup", "()Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;", "setRetainPopup", "(Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;)V", "getAppThirdPaySwitch", "setAppThirdPaySwitch", "getAdModeType", "setAdModeType", "getComebackPagePop", "()Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;", "setComebackPagePop", "(Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;)V", "getEcpmGrade", "()Lcom/newleaf/app/android/victor/bean/EcpmGrade;", "setEcpmGrade", "(Lcom/newleaf/app/android/victor/bean/EcpmGrade;)V", "getReadCountScoreSwitch", "setReadCountScoreSwitch", "getStart_ad_switch", "()Lcom/newleaf/app/android/victor/bean/StartAdSwitch;", "setStart_ad_switch", "(Lcom/newleaf/app/android/victor/bean/StartAdSwitch;)V", "getHallBackPressOpt", "getHasInsertScreenAdv", "getCreatorUnreadCount", "setCreatorUnreadCount", "getThirdLoginPopupSwitch", "setThirdLoginPopupSwitch", "getRenewalFailedMessageSwitch", "setRenewalFailedMessageSwitch", "getIncentive_video_ad_unit", "setIncentive_video_ad_unit", "getSequential_switches", "getLowMemoryKillApp", "getBackgroundKillMinutes", "getAdTriggerDuration", "getThreadShrinking", "setThreadShrinking", "getH5_performance_monitor_switch", "getChecus_audit_switch", "getHsprlcnt", "getMlprlcnt", "set_russia_user", "getThird_discount", "()Lcom/newleaf/app/android/victor/bean/ThirdPayDiscount;", "setThird_discount", "(Lcom/newleaf/app/android/victor/bean/ThirdPayDiscount;)V", "getCoins_bonus_split_switch", "setCoins_bonus_split_switch", "getVip_list_new_ui_switch", "setVip_list_new_ui_switch", "getCoins_exchange", "setCoins_exchange", "getBonus_exchange", "setBonus_exchange", "getIncentive_fill_display_sec", "setIncentive_fill_display_sec", "getSubscriptionManagement", "()Lcom/newleaf/app/android/victor/bean/SubscriptionManagementEntryInfo;", "setSubscriptionManagement", "(Lcom/newleaf/app/android/victor/bean/SubscriptionManagementEntryInfo;)V", "getAdjoeSdkHash", "setAdjoeSdkHash", "getThird_pay_compliance_switch", "setThird_pay_compliance_switch", "getOtp_activating_switch", "setOtp_activating_switch", "getLogin_country", "setLogin_country", "getEmail_bind_task_cfg", "()Lcom/newleaf/app/android/victor/bean/EmailBindDialogConfig;", "getReward_coin", "getVip_activated", "()Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "getPhone_login_switch", "getSms_send_count_down", "getAdSdkSwitch", "getAssetInfoPage", "getImSwitch", "getUac_privilege", "setUac_privilege", "getPopupBundleSwitch", "setPopupBundleSwitch", "getPopupBundleInterval", "()J", "setPopupBundleInterval", "(J)V", "getClaimable_subscription_coupons", "()Ljava/util/List;", "setClaimable_subscription_coupons", "(Ljava/util/List;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserInfo extends BaseBean {
    private boolean account_bind_from_player_switch;

    @SerializedName("lo_worth")
    private int adModeType;

    @SerializedName("ad_sdk_switch")
    private final boolean adSdkSwitch;

    @Nullable
    private final Integer adTriggerDuration;
    private int add_welcome_bonus_success;

    @SerializedName("adjoe_sdk_hash")
    @Nullable
    private String adjoeSdkHash;
    private boolean allow_shot;

    @SerializedName("app_third_pay_switch")
    @Nullable
    private Boolean appThirdPaySwitch;

    @SerializedName("asset_info_page")
    @Nullable
    private final String assetInfoPage;

    @Nullable
    private final Integer backgroundKillMinutes;
    private int bonus_exchange;
    private final boolean checus_audit_switch;

    @Nullable
    private List<SubscriptionCouponInfo> claimable_subscription_coupons;
    private boolean coins_bonus_split_switch;
    private int coins_exchange;

    @SerializedName("comeback_package_pop")
    @Nullable
    private ComebackPackagePop comebackPagePop;

    @SerializedName("creator_unread_count")
    private int creatorUnreadCount;

    @Nullable
    private AccountBannedInfo disable_pop_ups;
    private boolean earn_rewards_player_switch;
    private final boolean earn_rewards_tab_switch;

    @SerializedName("ecpm_grade")
    @Nullable
    private EcpmGrade ecpmGrade;

    @Nullable
    private final EmailBindDialogConfig email_bind_task_cfg;
    private boolean fast_pay_default_select_switch;

    @Nullable
    private H5PaymentEntrance h5_payment_entrance;
    private final boolean h5_performance_monitor_switch;

    @SerializedName("hall_return_optimize_switch")
    private final boolean hallBackPressOpt;

    @SerializedName("hall_login_reward_pop_switch")
    @Nullable
    private final HallLoginRewardSwitch hallLoginRewardSwitch;

    @SerializedName("has_insert_screen_adv")
    private final int hasInsertScreenAdv;
    private boolean hot_splash_ad_switch;

    @Nullable
    private final Integer hsprlcnt;

    @SerializedName("im_switch")
    private final boolean imSwitch;
    private int incentive_fill_display_sec;

    @Nullable
    private String incentive_video_ad_unit;
    private int is_48h_user;

    @Nullable
    private Integer is_auto;
    private int is_forbid;

    @Nullable
    private Integer is_new_user;
    private int is_next_day_login;
    private int is_prefer_pay_method;
    private boolean is_russia_user;
    private boolean is_soft_decode;

    @Nullable
    private String login_country;
    private final boolean lowMemoryKillApp;

    @Nullable
    private final Integer mlprlcnt;

    @SerializedName("mylist_tab_switch")
    @Nullable
    private Boolean myListTabSwitch;

    @SerializedName("notification_permission_switch")
    @Nullable
    private final PermissionSwitch notificationPermission;
    private boolean otp_activating_switch;

    @SerializedName("payment_process_email_bind_switch")
    @Nullable
    private final PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch;
    private boolean paypal_switch;
    private final boolean phone_login_switch;
    private final boolean pip_default_status_switch;

    @SerializedName("popup_bundle_interval")
    private long popupBundleInterval;

    @SerializedName("popup_bundle_switch")
    private int popupBundleSwitch;

    @SerializedName("read_count_score_switch")
    private int readCountScoreSwitch;

    @Nullable
    private String read_record;

    @SerializedName("renewal_failed_message_switch")
    private boolean renewalFailedMessageSwitch;

    @SerializedName("retain_popup")
    @Nullable
    private CancelRetainPopupConfig retainPopup;
    private final int reward_coin;
    private final boolean sequential_switches;

    @Nullable
    private String session;
    private final int sms_send_count_down;

    @Nullable
    private StartAdSwitch start_ad_switch;

    @SerializedName("subscription_management")
    @Nullable
    private SubscriptionManagementEntryInfo subscriptionManagement;

    @Nullable
    private ArrayList<UserTestGroupInfo> test_group;

    @SerializedName("third_login_guid_pop_switch")
    private final boolean thirdLoginDialogGuideSwitch;

    @SerializedName("third_login_popup_switch")
    private boolean thirdLoginPopupSwitch;

    @Nullable
    private ThirdPayDiscount third_discount;
    private boolean third_pay_compliance_switch;
    private boolean threadShrinking;

    @SerializedName("bind_email_switch")
    private boolean tkBindEmailSwitch;

    @SerializedName("tk_if_available")
    private boolean tkIfAvailable;
    private int uac_privilege;

    @SerializedName("user_protocol_switch")
    @Nullable
    private final Boolean userProtocolSwitch;

    @Nullable
    private UserInfoDetail user_info;
    private boolean video_player_adv_switch;

    @SerializedName("subscribe_entrance")
    @Nullable
    private SubscribeInfoText vipEntrance;

    @SerializedName("vip_limit_time_popup")
    @Nullable
    private VipLimitTimePopupConfig vipLimitTimePopup;

    @Nullable
    private final SubScribeSuccessPopupInfo vip_activated;
    private boolean vip_list_new_ui_switch;

    @SerializedName("web_earn_reward_info")
    @Nullable
    private WebEarnRewardInfo webEarnRewardInfo;
    private int welcome_bonus;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserInfo(int i2, String str, String str2, Integer num, Integer num2, UserInfoDetail userInfoDetail, boolean z, int i3, int i4, int i5, ArrayList arrayList, boolean z2, int i6, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i7, boolean z8, PermissionSwitch permissionSwitch, PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch, boolean z9, HallLoginRewardSwitch hallLoginRewardSwitch, Boolean bool, Boolean bool2, H5PaymentEntrance h5PaymentEntrance, boolean z10, boolean z11, AccountBannedInfo accountBannedInfo, SubscribeInfoText subscribeInfoText, boolean z12, boolean z13, WebEarnRewardInfo webEarnRewardInfo, VipLimitTimePopupConfig vipLimitTimePopupConfig, CancelRetainPopupConfig cancelRetainPopupConfig, Boolean bool3, int i8, ComebackPackagePop comebackPackagePop, EcpmGrade ecpmGrade, int i9, StartAdSwitch startAdSwitch, boolean z14, int i10, int i11, boolean z15, boolean z16, String str3, boolean z17, boolean z18, Integer num3, Integer num4, boolean z19, boolean z20, boolean z21, Integer num5, Integer num6, boolean z22, ThirdPayDiscount thirdPayDiscount, boolean z23, boolean z24, int i12, int i13, int i14, SubscriptionManagementEntryInfo subscriptionManagementEntryInfo, String str4, boolean z25, boolean z26, String str5, EmailBindDialogConfig emailBindDialogConfig, int i15, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, boolean z27, int i16, boolean z28, String str6, boolean z29, int i17, int i18, long j, List list, int i19, int i20, int i21, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num7 = 0;
        int i22 = (i19 & 1) != 0 ? 0 : i2;
        String str7 = (i19 & 2) != 0 ? null : str;
        String str8 = (i19 & 4) != 0 ? null : str2;
        Integer num8 = (i19 & 8) != 0 ? num7 : num;
        num7 = (i19 & 16) == 0 ? num2 : 0;
        UserInfoDetail userInfoDetail2 = (i19 & 32) != 0 ? null : userInfoDetail;
        boolean z30 = (i19 & 64) != 0 ? false : z;
        int i23 = (i19 & 128) != 0 ? 1 : i3;
        int i24 = (i19 & 256) != 0 ? 0 : i4;
        int i25 = (i19 & 512) != 0 ? 0 : i5;
        ArrayList arrayList2 = (i19 & 1024) != 0 ? null : arrayList;
        boolean z31 = (i19 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : z2;
        int i26 = (i19 & 4096) != 0 ? 0 : i6;
        ArrayList arrayList3 = arrayList2;
        boolean z32 = (i19 & 8192) != 0 ? false : z3;
        boolean z33 = (i19 & 16384) != 0 ? false : z4;
        boolean z34 = (i19 & 32768) != 0 ? true : z5;
        boolean z35 = (i19 & 65536) != 0 ? true : z6;
        boolean z36 = (i19 & 131072) != 0 ? true : z7;
        int i27 = (i19 & 262144) != 0 ? 0 : i7;
        boolean z37 = (i19 & 524288) != 0 ? true : z8;
        PermissionSwitch permissionSwitch2 = (i19 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : permissionSwitch;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch2 = (i19 & 2097152) != 0 ? null : paymentProcessEmailBindSwitch;
        boolean z38 = (i19 & 4194304) != 0 ? false : z9;
        HallLoginRewardSwitch hallLoginRewardSwitch2 = (i19 & 8388608) != 0 ? null : hallLoginRewardSwitch;
        Boolean bool4 = (i19 & 16777216) != 0 ? Boolean.TRUE : bool;
        Boolean bool5 = (i19 & 33554432) != 0 ? Boolean.TRUE : bool2;
        H5PaymentEntrance h5PaymentEntrance2 = (i19 & 67108864) != 0 ? null : h5PaymentEntrance;
        boolean z39 = (i19 & 134217728) != 0 ? false : z10;
        boolean z40 = (i19 & 268435456) != 0 ? true : z11;
        AccountBannedInfo accountBannedInfo2 = (i19 & 536870912) != 0 ? null : accountBannedInfo;
        SubscribeInfoText subscribeInfoText2 = (i19 & 1073741824) != 0 ? null : subscribeInfoText;
        boolean z41 = (i19 & Integer.MIN_VALUE) != 0 ? true : z12;
        this(i22, str7, str8, num8, num7, userInfoDetail2, z30, i23, i24, i25, arrayList3, z31, i26, z32, z33, z34, z35, z36, i27, z37, permissionSwitch2, paymentProcessEmailBindSwitch2, z38, hallLoginRewardSwitch2, bool4, bool5, h5PaymentEntrance2, z39, z40, accountBannedInfo2, subscribeInfoText2, z41, (i20 & 1) != 0 ? true : z13, (i20 & 2) != 0 ? null : webEarnRewardInfo, (i20 & 4) != 0 ? null : vipLimitTimePopupConfig, (i20 & 8) != 0 ? null : cancelRetainPopupConfig, (i20 & 16) != 0 ? Boolean.FALSE : bool3, (i20 & 32) != 0 ? 0 : i8, (i20 & 64) != 0 ? null : comebackPackagePop, (i20 & 128) != 0 ? null : ecpmGrade, (i20 & 256) != 0 ? 0 : i9, (i20 & 512) != 0 ? null : startAdSwitch, (i20 & 1024) != 0 ? false : z14, (i20 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i10, (i20 & 4096) != 0 ? 0 : i11, (i20 & 8192) != 0 ? false : z15, (i20 & 16384) != 0 ? false : z16, (i20 & 32768) != 0 ? null : str3, (i20 & 65536) != 0 ? false : z17, (i20 & 131072) != 0 ? false : z18, (i20 & 262144) != 0 ? 60 : num3, (i20 & 524288) != 0 ? 6 : num4, (i20 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? false : z19, (i20 & 2097152) != 0 ? false : z20, (i20 & 4194304) != 0 ? true : z21, (i20 & 8388608) != 0 ? null : num5, (i20 & 16777216) != 0 ? null : num6, (i20 & 33554432) != 0 ? false : z22, (i20 & 67108864) != 0 ? null : thirdPayDiscount, (i20 & 134217728) != 0 ? false : z23, (i20 & 268435456) != 0 ? false : z24, (i20 & 536870912) != 0 ? 1 : i12, (i20 & 1073741824) != 0 ? 1 : i13, (i20 & Integer.MIN_VALUE) != 0 ? 5 : i14, (i21 & 1) != 0 ? null : subscriptionManagementEntryInfo, (i21 & 2) != 0 ? null : str4, (i21 & 4) != 0 ? false : z25, (i21 & 8) != 0 ? false : z26, (i21 & 16) != 0 ? "" : str5, (i21 & 32) != 0 ? null : emailBindDialogConfig, (i21 & 64) != 0 ? 0 : i15, (i21 & 128) != 0 ? null : subScribeSuccessPopupInfo, (i21 & 256) != 0 ? false : z27, (i21 & 512) != 0 ? 0 : i16, (i21 & 1024) != 0 ? true : z28, (i21 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str6, (i21 & 4096) != 0 ? false : z29, (i21 & 8192) != 0 ? 0 : i17, (i21 & 16384) != 0 ? 0 : i18, (i21 & 32768) != 0 ? 3600L : j, (i21 & 65536) != 0 ? null : list);
    }

    public final boolean getAccount_bind_from_player_switch() {
        return this.account_bind_from_player_switch;
    }

    public final int getAdModeType() {
        return this.adModeType;
    }

    public final boolean getAdSdkSwitch() {
        return this.adSdkSwitch;
    }

    @Nullable
    public final Integer getAdTriggerDuration() {
        return this.adTriggerDuration;
    }

    public final int getAdd_welcome_bonus_success() {
        return this.add_welcome_bonus_success;
    }

    @Nullable
    public final String getAdjoeSdkHash() {
        return this.adjoeSdkHash;
    }

    public final boolean getAllow_shot() {
        return this.allow_shot;
    }

    @Nullable
    public final Boolean getAppThirdPaySwitch() {
        return this.appThirdPaySwitch;
    }

    @Nullable
    public final String getAssetInfoPage() {
        return this.assetInfoPage;
    }

    @Nullable
    public final Integer getBackgroundKillMinutes() {
        return this.backgroundKillMinutes;
    }

    public final int getBonus_exchange() {
        return this.bonus_exchange;
    }

    public final boolean getChecus_audit_switch() {
        return this.checus_audit_switch;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> getClaimable_subscription_coupons() {
        return this.claimable_subscription_coupons;
    }

    public final boolean getCoins_bonus_split_switch() {
        return this.coins_bonus_split_switch;
    }

    public final int getCoins_exchange() {
        return this.coins_exchange;
    }

    @Nullable
    public final ComebackPackagePop getComebackPagePop() {
        return this.comebackPagePop;
    }

    public final int getCreatorUnreadCount() {
        return this.creatorUnreadCount;
    }

    @Nullable
    public final AccountBannedInfo getDisable_pop_ups() {
        return this.disable_pop_ups;
    }

    public final boolean getEarn_rewards_player_switch() {
        return this.earn_rewards_player_switch;
    }

    public final boolean getEarn_rewards_tab_switch() {
        return this.earn_rewards_tab_switch;
    }

    @Nullable
    public final EcpmGrade getEcpmGrade() {
        return this.ecpmGrade;
    }

    @Nullable
    public final EmailBindDialogConfig getEmail_bind_task_cfg() {
        return this.email_bind_task_cfg;
    }

    public final boolean getFast_pay_default_select_switch() {
        return this.fast_pay_default_select_switch;
    }

    @Nullable
    public final H5PaymentEntrance getH5_payment_entrance() {
        return this.h5_payment_entrance;
    }

    public final boolean getH5_performance_monitor_switch() {
        return this.h5_performance_monitor_switch;
    }

    public final boolean getHallBackPressOpt() {
        return this.hallBackPressOpt;
    }

    @Nullable
    public final HallLoginRewardSwitch getHallLoginRewardSwitch() {
        return this.hallLoginRewardSwitch;
    }

    public final int getHasInsertScreenAdv() {
        return this.hasInsertScreenAdv;
    }

    public final boolean getHot_splash_ad_switch() {
        return this.hot_splash_ad_switch;
    }

    @Nullable
    public final Integer getHsprlcnt() {
        return this.hsprlcnt;
    }

    public final boolean getImSwitch() {
        return this.imSwitch;
    }

    public final int getIncentive_fill_display_sec() {
        return this.incentive_fill_display_sec;
    }

    @Nullable
    public final String getIncentive_video_ad_unit() {
        return this.incentive_video_ad_unit;
    }

    @Nullable
    public final String getLogin_country() {
        return this.login_country;
    }

    public final boolean getLowMemoryKillApp() {
        return this.lowMemoryKillApp;
    }

    @Nullable
    public final Integer getMlprlcnt() {
        return this.mlprlcnt;
    }

    @Nullable
    public final Boolean getMyListTabSwitch() {
        return this.myListTabSwitch;
    }

    @Nullable
    public final PermissionSwitch getNotificationPermission() {
        return this.notificationPermission;
    }

    public final boolean getOtp_activating_switch() {
        return this.otp_activating_switch;
    }

    @Nullable
    public final PaymentProcessEmailBindSwitch getPaymentProcessEmailBindSwitch() {
        return this.paymentProcessEmailBindSwitch;
    }

    public final boolean getPaypal_switch() {
        return this.paypal_switch;
    }

    public final boolean getPhone_login_switch() {
        return this.phone_login_switch;
    }

    public final boolean getPip_default_status_switch() {
        return this.pip_default_status_switch;
    }

    public final long getPopupBundleInterval() {
        return this.popupBundleInterval;
    }

    public final int getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    public final int getReadCountScoreSwitch() {
        return this.readCountScoreSwitch;
    }

    @Nullable
    public final String getRead_record() {
        return this.read_record;
    }

    public final boolean getRenewalFailedMessageSwitch() {
        return this.renewalFailedMessageSwitch;
    }

    @Nullable
    public final CancelRetainPopupConfig getRetainPopup() {
        return this.retainPopup;
    }

    public final int getReward_coin() {
        return this.reward_coin;
    }

    public final boolean getSequential_switches() {
        return this.sequential_switches;
    }

    @Nullable
    public final String getSession() {
        return this.session;
    }

    public final int getSms_send_count_down() {
        return this.sms_send_count_down;
    }

    @Nullable
    public final StartAdSwitch getStart_ad_switch() {
        return this.start_ad_switch;
    }

    @Nullable
    public final SubscriptionManagementEntryInfo getSubscriptionManagement() {
        return this.subscriptionManagement;
    }

    @Nullable
    public final ArrayList<UserTestGroupInfo> getTest_group() {
        return this.test_group;
    }

    public final boolean getThirdLoginDialogGuideSwitch() {
        return this.thirdLoginDialogGuideSwitch;
    }

    public final boolean getThirdLoginPopupSwitch() {
        return this.thirdLoginPopupSwitch;
    }

    @Nullable
    public final ThirdPayDiscount getThird_discount() {
        return this.third_discount;
    }

    public final boolean getThird_pay_compliance_switch() {
        return this.third_pay_compliance_switch;
    }

    public final boolean getThreadShrinking() {
        return this.threadShrinking;
    }

    public final boolean getTkBindEmailSwitch() {
        return this.tkBindEmailSwitch;
    }

    public final boolean getTkIfAvailable() {
        return this.tkIfAvailable;
    }

    public final int getUac_privilege() {
        return this.uac_privilege;
    }

    @Nullable
    public final Boolean getUserProtocolSwitch() {
        return this.userProtocolSwitch;
    }

    @Nullable
    public final UserInfoDetail getUser_info() {
        return this.user_info;
    }

    public final boolean getVideo_player_adv_switch() {
        return this.video_player_adv_switch;
    }

    @Nullable
    public final SubscribeInfoText getVipEntrance() {
        return this.vipEntrance;
    }

    @Nullable
    public final VipLimitTimePopupConfig getVipLimitTimePopup() {
        return this.vipLimitTimePopup;
    }

    @Nullable
    public final SubScribeSuccessPopupInfo getVip_activated() {
        return this.vip_activated;
    }

    public final boolean getVip_list_new_ui_switch() {
        return this.vip_list_new_ui_switch;
    }

    @Nullable
    public final WebEarnRewardInfo getWebEarnRewardInfo() {
        return this.webEarnRewardInfo;
    }

    public final int getWelcome_bonus() {
        return this.welcome_bonus;
    }

    /* JADX INFO: renamed from: is_48h_user, reason: from getter */
    public final int getIs_48h_user() {
        return this.is_48h_user;
    }

    @Nullable
    /* JADX INFO: renamed from: is_auto, reason: from getter */
    public final Integer getIs_auto() {
        return this.is_auto;
    }

    /* JADX INFO: renamed from: is_forbid, reason: from getter */
    public final int getIs_forbid() {
        return this.is_forbid;
    }

    @Nullable
    /* JADX INFO: renamed from: is_new_user, reason: from getter */
    public final Integer getIs_new_user() {
        return this.is_new_user;
    }

    /* JADX INFO: renamed from: is_next_day_login, reason: from getter */
    public final int getIs_next_day_login() {
        return this.is_next_day_login;
    }

    /* JADX INFO: renamed from: is_prefer_pay_method, reason: from getter */
    public final int getIs_prefer_pay_method() {
        return this.is_prefer_pay_method;
    }

    /* JADX INFO: renamed from: is_russia_user, reason: from getter */
    public final boolean getIs_russia_user() {
        return this.is_russia_user;
    }

    /* JADX INFO: renamed from: is_soft_decode, reason: from getter */
    public final boolean getIs_soft_decode() {
        return this.is_soft_decode;
    }

    public final void setAccount_bind_from_player_switch(boolean z) {
        this.account_bind_from_player_switch = z;
    }

    public final void setAdModeType(int i2) {
        this.adModeType = i2;
    }

    public final void setAdd_welcome_bonus_success(int i2) {
        this.add_welcome_bonus_success = i2;
    }

    public final void setAdjoeSdkHash(@Nullable String str) {
        this.adjoeSdkHash = str;
    }

    public final void setAllow_shot(boolean z) {
        this.allow_shot = z;
    }

    public final void setAppThirdPaySwitch(@Nullable Boolean bool) {
        this.appThirdPaySwitch = bool;
    }

    public final void setBonus_exchange(int i2) {
        this.bonus_exchange = i2;
    }

    public final void setClaimable_subscription_coupons(@Nullable List<SubscriptionCouponInfo> list) {
        this.claimable_subscription_coupons = list;
    }

    public final void setCoins_bonus_split_switch(boolean z) {
        this.coins_bonus_split_switch = z;
    }

    public final void setCoins_exchange(int i2) {
        this.coins_exchange = i2;
    }

    public final void setComebackPagePop(@Nullable ComebackPackagePop comebackPackagePop) {
        this.comebackPagePop = comebackPackagePop;
    }

    public final void setCreatorUnreadCount(int i2) {
        this.creatorUnreadCount = i2;
    }

    public final void setDisable_pop_ups(@Nullable AccountBannedInfo accountBannedInfo) {
        this.disable_pop_ups = accountBannedInfo;
    }

    public final void setEarn_rewards_player_switch(boolean z) {
        this.earn_rewards_player_switch = z;
    }

    public final void setEcpmGrade(@Nullable EcpmGrade ecpmGrade) {
        this.ecpmGrade = ecpmGrade;
    }

    public final void setFast_pay_default_select_switch(boolean z) {
        this.fast_pay_default_select_switch = z;
    }

    public final void setH5_payment_entrance(@Nullable H5PaymentEntrance h5PaymentEntrance) {
        this.h5_payment_entrance = h5PaymentEntrance;
    }

    public final void setHot_splash_ad_switch(boolean z) {
        this.hot_splash_ad_switch = z;
    }

    public final void setIncentive_fill_display_sec(int i2) {
        this.incentive_fill_display_sec = i2;
    }

    public final void setIncentive_video_ad_unit(@Nullable String str) {
        this.incentive_video_ad_unit = str;
    }

    public final void setLogin_country(@Nullable String str) {
        this.login_country = str;
    }

    public final void setMyListTabSwitch(@Nullable Boolean bool) {
        this.myListTabSwitch = bool;
    }

    public final void setOtp_activating_switch(boolean z) {
        this.otp_activating_switch = z;
    }

    public final void setPaypal_switch(boolean z) {
        this.paypal_switch = z;
    }

    public final void setPopupBundleInterval(long j) {
        this.popupBundleInterval = j;
    }

    public final void setPopupBundleSwitch(int i2) {
        this.popupBundleSwitch = i2;
    }

    public final void setReadCountScoreSwitch(int i2) {
        this.readCountScoreSwitch = i2;
    }

    public final void setRead_record(@Nullable String str) {
        this.read_record = str;
    }

    public final void setRenewalFailedMessageSwitch(boolean z) {
        this.renewalFailedMessageSwitch = z;
    }

    public final void setRetainPopup(@Nullable CancelRetainPopupConfig cancelRetainPopupConfig) {
        this.retainPopup = cancelRetainPopupConfig;
    }

    public final void setSession(@Nullable String str) {
        this.session = str;
    }

    public final void setStart_ad_switch(@Nullable StartAdSwitch startAdSwitch) {
        this.start_ad_switch = startAdSwitch;
    }

    public final void setSubscriptionManagement(@Nullable SubscriptionManagementEntryInfo subscriptionManagementEntryInfo) {
        this.subscriptionManagement = subscriptionManagementEntryInfo;
    }

    public final void setTest_group(@Nullable ArrayList<UserTestGroupInfo> arrayList) {
        this.test_group = arrayList;
    }

    public final void setThirdLoginPopupSwitch(boolean z) {
        this.thirdLoginPopupSwitch = z;
    }

    public final void setThird_discount(@Nullable ThirdPayDiscount thirdPayDiscount) {
        this.third_discount = thirdPayDiscount;
    }

    public final void setThird_pay_compliance_switch(boolean z) {
        this.third_pay_compliance_switch = z;
    }

    public final void setThreadShrinking(boolean z) {
        this.threadShrinking = z;
    }

    public final void setTkBindEmailSwitch(boolean z) {
        this.tkBindEmailSwitch = z;
    }

    public final void setTkIfAvailable(boolean z) {
        this.tkIfAvailable = z;
    }

    public final void setUac_privilege(int i2) {
        this.uac_privilege = i2;
    }

    public final void setUser_info(@Nullable UserInfoDetail userInfoDetail) {
        this.user_info = userInfoDetail;
    }

    public final void setVideo_player_adv_switch(boolean z) {
        this.video_player_adv_switch = z;
    }

    public final void setVipEntrance(@Nullable SubscribeInfoText subscribeInfoText) {
        this.vipEntrance = subscribeInfoText;
    }

    public final void setVipLimitTimePopup(@Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig) {
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
    }

    public final void setVip_list_new_ui_switch(boolean z) {
        this.vip_list_new_ui_switch = z;
    }

    public final void setWebEarnRewardInfo(@Nullable WebEarnRewardInfo webEarnRewardInfo) {
        this.webEarnRewardInfo = webEarnRewardInfo;
    }

    public final void setWelcome_bonus(int i2) {
        this.welcome_bonus = i2;
    }

    public final void set_48h_user(int i2) {
        this.is_48h_user = i2;
    }

    public final void set_auto(@Nullable Integer num) {
        this.is_auto = num;
    }

    public final void set_forbid(int i2) {
        this.is_forbid = i2;
    }

    public final void set_new_user(@Nullable Integer num) {
        this.is_new_user = num;
    }

    public final void set_next_day_login(int i2) {
        this.is_next_day_login = i2;
    }

    public final void set_prefer_pay_method(int i2) {
        this.is_prefer_pay_method = i2;
    }

    public final void set_russia_user(boolean z) {
        this.is_russia_user = z;
    }

    public final void set_soft_decode(boolean z) {
        this.is_soft_decode = z;
    }

    public UserInfo(int i2, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable UserInfoDetail userInfoDetail, boolean z, int i3, int i4, int i5, @Nullable ArrayList<UserTestGroupInfo> arrayList, boolean z2, int i6, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i7, boolean z8, @Nullable PermissionSwitch permissionSwitch, @Nullable PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch, boolean z9, @Nullable HallLoginRewardSwitch hallLoginRewardSwitch, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable H5PaymentEntrance h5PaymentEntrance, boolean z10, boolean z11, @Nullable AccountBannedInfo accountBannedInfo, @Nullable SubscribeInfoText subscribeInfoText, boolean z12, boolean z13, @Nullable WebEarnRewardInfo webEarnRewardInfo, @Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig, @Nullable CancelRetainPopupConfig cancelRetainPopupConfig, @Nullable Boolean bool3, int i8, @Nullable ComebackPackagePop comebackPackagePop, @Nullable EcpmGrade ecpmGrade, int i9, @Nullable StartAdSwitch startAdSwitch, boolean z14, int i10, int i11, boolean z15, boolean z16, @Nullable String str3, boolean z17, boolean z18, @Nullable Integer num3, @Nullable Integer num4, boolean z19, boolean z20, boolean z21, @Nullable Integer num5, @Nullable Integer num6, boolean z22, @Nullable ThirdPayDiscount thirdPayDiscount, boolean z23, boolean z24, int i12, int i13, int i14, @Nullable SubscriptionManagementEntryInfo subscriptionManagementEntryInfo, @Nullable String str4, boolean z25, boolean z26, @Nullable String str5, @Nullable EmailBindDialogConfig emailBindDialogConfig, int i15, @Nullable SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, boolean z27, int i16, boolean z28, @Nullable String str6, boolean z29, int i17, int i18, long j, @Nullable List<SubscriptionCouponInfo> list) {
        this.is_forbid = i2;
        this.session = str;
        this.read_record = str2;
        this.is_auto = num;
        this.is_new_user = num2;
        this.user_info = userInfoDetail;
        this.paypal_switch = z;
        this.is_prefer_pay_method = i3;
        this.welcome_bonus = i4;
        this.add_welcome_bonus_success = i5;
        this.test_group = arrayList;
        this.is_soft_decode = z2;
        this.is_next_day_login = i6;
        this.video_player_adv_switch = z3;
        this.hot_splash_ad_switch = z4;
        this.earn_rewards_tab_switch = z5;
        this.account_bind_from_player_switch = z6;
        this.earn_rewards_player_switch = z7;
        this.is_48h_user = i7;
        this.fast_pay_default_select_switch = z8;
        this.notificationPermission = permissionSwitch;
        this.paymentProcessEmailBindSwitch = paymentProcessEmailBindSwitch;
        this.thirdLoginDialogGuideSwitch = z9;
        this.hallLoginRewardSwitch = hallLoginRewardSwitch;
        this.userProtocolSwitch = bool;
        this.myListTabSwitch = bool2;
        this.h5_payment_entrance = h5PaymentEntrance;
        this.allow_shot = z10;
        this.pip_default_status_switch = z11;
        this.disable_pop_ups = accountBannedInfo;
        this.vipEntrance = subscribeInfoText;
        this.tkBindEmailSwitch = z12;
        this.tkIfAvailable = z13;
        this.webEarnRewardInfo = webEarnRewardInfo;
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
        this.retainPopup = cancelRetainPopupConfig;
        this.appThirdPaySwitch = bool3;
        this.adModeType = i8;
        this.comebackPagePop = comebackPackagePop;
        this.ecpmGrade = ecpmGrade;
        this.readCountScoreSwitch = i9;
        this.start_ad_switch = startAdSwitch;
        this.hallBackPressOpt = z14;
        this.hasInsertScreenAdv = i10;
        this.creatorUnreadCount = i11;
        this.thirdLoginPopupSwitch = z15;
        this.renewalFailedMessageSwitch = z16;
        this.incentive_video_ad_unit = str3;
        this.sequential_switches = z17;
        this.lowMemoryKillApp = z18;
        this.backgroundKillMinutes = num3;
        this.adTriggerDuration = num4;
        this.threadShrinking = z19;
        this.h5_performance_monitor_switch = z20;
        this.checus_audit_switch = z21;
        this.hsprlcnt = num5;
        this.mlprlcnt = num6;
        this.is_russia_user = z22;
        this.third_discount = thirdPayDiscount;
        this.coins_bonus_split_switch = z23;
        this.vip_list_new_ui_switch = z24;
        this.coins_exchange = i12;
        this.bonus_exchange = i13;
        this.incentive_fill_display_sec = i14;
        this.subscriptionManagement = subscriptionManagementEntryInfo;
        this.adjoeSdkHash = str4;
        this.third_pay_compliance_switch = z25;
        this.otp_activating_switch = z26;
        this.login_country = str5;
        this.email_bind_task_cfg = emailBindDialogConfig;
        this.reward_coin = i15;
        this.vip_activated = subScribeSuccessPopupInfo;
        this.phone_login_switch = z27;
        this.sms_send_count_down = i16;
        this.adSdkSwitch = z28;
        this.assetInfoPage = str6;
        this.imSwitch = z29;
        this.uac_privilege = i17;
        this.popupBundleSwitch = i18;
        this.popupBundleInterval = j;
        this.claimable_subscription_coupons = list;
    }

    public UserInfo() {
        this(0, null, null, null, null, null, false, 0, 0, 0, null, false, 0, false, false, false, false, false, 0, false, null, null, false, null, null, null, null, false, false, null, null, false, false, null, null, null, null, 0, null, null, 0, null, false, 0, 0, false, false, null, false, false, null, null, false, false, false, null, null, false, null, false, false, 0, 0, 0, null, null, false, false, null, null, 0, null, false, 0, false, null, false, 0, 0, 0L, null, -1, -1, 131071, null);
    }
}
