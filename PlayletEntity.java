package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.BookDetailActorBean;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.c94;
import defpackage.ij6;
import defpackage.nn4;
import defpackage.qc4;
import defpackage.qy9;
import defpackage.sp4;
import defpackage.v10;
import defpackage.xla;
import defpackage.xxa;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\bW\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010$H\u0016¢\u0006\u0004\b+\u0010#J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010(J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\rJ\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010(J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010(J\u0017\u00104\u001a\u0002002\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u00102J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000205H\u0016¢\u0006\u0004\b8\u00107J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010(J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010(J\u000f\u0010A\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\rJ\u0010\u0010B\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bB\u0010\rJ\u0010\u0010C\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bC\u0010(J\u0012\u0010D\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bD\u0010\rJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bE\u0010\rJ<\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bH\u0010\rJ\u0010\u0010I\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bI\u0010(J\u001a\u0010L\u001a\u00020\u00102\b\u0010K\u001a\u0004\u0018\u00010JHÖ\u0003¢\u0006\u0004\bL\u0010MR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010N\u001a\u0004\bO\u0010\r\"\u0004\bP\u0010QR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010R\u001a\u0004\bS\u0010(\"\u0004\bT\u00102R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010N\u001a\u0004\bU\u0010\r\"\u0004\bV\u0010QR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010N\u001a\u0004\bW\u0010\r\"\u0004\bX\u0010QR\"\u0010Y\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010R\u001a\u0004\bZ\u0010(\"\u0004\b[\u00102R\"\u0010\\\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010N\u001a\u0004\b]\u0010\r\"\u0004\b^\u0010QR\"\u0010_\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010N\u001a\u0004\b`\u0010\r\"\u0004\ba\u0010QR\"\u0010b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010N\u001a\u0004\bc\u0010\r\"\u0004\bd\u0010QR\u001a\u0010e\u001a\u0002058\u0006X\u0086D¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u00107R\"\u0010h\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010f\u001a\u0004\bi\u00107\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010R\u001a\u0004\bm\u0010(\"\u0004\bn\u00102R\"\u0010o\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010R\u001a\u0004\bo\u0010(\"\u0004\bp\u00102R\"\u0010q\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010R\u001a\u0004\br\u0010(\"\u0004\bs\u00102R\"\u0010t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010N\u001a\u0004\bu\u0010\r\"\u0004\bv\u0010QR\"\u0010w\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010R\u001a\u0004\bx\u0010(\"\u0004\by\u00102R*\u0010z\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010#\"\u0004\b}\u0010~R,\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010#\"\u0005\b\u0081\u0001\u0010~R.\u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010{\u001a\u0005\b\u0083\u0001\u0010#\"\u0005\b\u0084\u0001\u0010~R&\u0010\u0085\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010R\u001a\u0005\b\u0085\u0001\u0010(\"\u0005\b\u0086\u0001\u00102R&\u0010\u0087\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010R\u001a\u0005\b\u0088\u0001\u0010(\"\u0005\b\u0089\u0001\u00102R&\u0010\u008a\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010R\u001a\u0005\b\u008b\u0001\u0010(\"\u0005\b\u008c\u0001\u00102R(\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010N\u001a\u0005\b\u008e\u0001\u0010\r\"\u0005\b\u008f\u0001\u0010QR&\u0010\u0090\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010R\u001a\u0005\b\u0091\u0001\u0010(\"\u0005\b\u0092\u0001\u00102R&\u0010\u0093\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010R\u001a\u0005\b\u0094\u0001\u0010(\"\u0005\b\u0095\u0001\u00102R&\u0010\u0096\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010N\u001a\u0005\b\u0097\u0001\u0010\r\"\u0005\b\u0098\u0001\u0010QR&\u0010\u0099\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010N\u001a\u0005\b\u009a\u0001\u0010\r\"\u0005\b\u009b\u0001\u0010QR(\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010N\u001a\u0005\b\u009d\u0001\u0010\r\"\u0005\b\u009e\u0001\u0010QR(\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010N\u001a\u0005\b \u0001\u0010\r\"\u0005\b¡\u0001\u0010QR*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R,\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R&\u0010°\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010R\u001a\u0005\b±\u0001\u0010(\"\u0005\b²\u0001\u00102R,\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R&\u0010º\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bº\u0001\u0010R\u001a\u0005\bº\u0001\u0010(\"\u0005\b»\u0001\u00102R&\u0010¼\u0001\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¼\u0001\u0010f\u001a\u0005\b½\u0001\u00107\"\u0005\b¾\u0001\u0010kR(\u0010¿\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010N\u001a\u0005\bÀ\u0001\u0010\r\"\u0005\bÁ\u0001\u0010QR&\u0010Â\u0001\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÂ\u0001\u0010f\u001a\u0005\bÃ\u0001\u00107\"\u0005\bÄ\u0001\u0010kR&\u0010Å\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÅ\u0001\u0010R\u001a\u0005\bÆ\u0001\u0010(\"\u0005\bÇ\u0001\u00102R&\u0010È\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÈ\u0001\u0010N\u001a\u0005\bÉ\u0001\u0010\r\"\u0005\bÊ\u0001\u0010QR&\u0010Ë\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0001\u0010N\u001a\u0005\bÌ\u0001\u0010\r\"\u0005\bÍ\u0001\u0010QR)\u0010Î\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R-\u0010Õ\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010{\u001a\u0005\bÖ\u0001\u0010#\"\u0005\b×\u0001\u0010~R,\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010{\u001a\u0005\bÙ\u0001\u0010#\"\u0005\bÚ\u0001\u0010~R&\u0010Û\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010N\u001a\u0005\bÜ\u0001\u0010\r\"\u0005\bÝ\u0001\u0010QR-\u0010ß\u0001\u001a\t\u0012\u0005\u0012\u00030Þ\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bß\u0001\u0010{\u001a\u0005\bà\u0001\u0010#\"\u0005\bá\u0001\u0010~R&\u0010â\u0001\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bâ\u0001\u0010f\u001a\u0005\bã\u0001\u00107\"\u0005\bä\u0001\u0010kR&\u0010å\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010R\u001a\u0005\bæ\u0001\u0010(\"\u0005\bç\u0001\u00102R)\u0010è\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bè\u0001\u0010Ï\u0001\u001a\u0006\bé\u0001\u0010Ñ\u0001\"\u0006\bê\u0001\u0010Ó\u0001R&\u0010ë\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010R\u001a\u0005\bì\u0001\u0010(\"\u0005\bí\u0001\u00102R,\u0010ï\u0001\u001a\u0005\u0018\u00010î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0006\bó\u0001\u0010ô\u0001R)\u0010õ\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bõ\u0001\u0010Ï\u0001\u001a\u0006\bö\u0001\u0010Ñ\u0001\"\u0006\b÷\u0001\u0010Ó\u0001R&\u0010ø\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bø\u0001\u0010R\u001a\u0005\bù\u0001\u0010(\"\u0005\bú\u0001\u00102R&\u0010û\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bû\u0001\u0010R\u001a\u0005\bü\u0001\u0010(\"\u0005\bý\u0001\u00102R,\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R&\u0010\u0085\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0002\u0010R\u001a\u0005\b\u0086\u0002\u0010(\"\u0005\b\u0087\u0002\u00102R*\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u001a\u0005\b\u008a\u0002\u0010\u001e\"\u0006\b\u008b\u0002\u0010\u008c\u0002R*\u0010\u008d\u0002\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008d\u0002\u0010\u008e\u0002\u001a\u0005\b\u008f\u0002\u0010\u0019\"\u0006\b\u0090\u0002\u0010\u0091\u0002R.\u0010\u0092\u0002\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0002\u0010{\u001a\u0005\b\u0093\u0002\u0010#\"\u0005\b\u0094\u0002\u0010~R/\u0010\u0096\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0095\u0002\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0002\u0010{\u001a\u0005\b\u0097\u0002\u0010#\"\u0005\b\u0098\u0002\u0010~R,\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0099\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R,\u0010 \u0002\u001a\u0005\u0018\u00010\u0099\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0002\u0010\u009b\u0002\u001a\u0006\b¡\u0002\u0010\u009d\u0002\"\u0006\b¢\u0002\u0010\u009f\u0002R,\u0010¤\u0002\u001a\u0005\u0018\u00010£\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002\"\u0006\b¨\u0002\u0010©\u0002R)\u0010ª\u0002\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bª\u0002\u0010Ï\u0001\u001a\u0006\bª\u0002\u0010Ñ\u0001\"\u0006\b«\u0002\u0010Ó\u0001R*\u0010¬\u0002\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¬\u0002\u0010\u00ad\u0002\u001a\u0005\b®\u0002\u0010;\"\u0006\b¯\u0002\u0010°\u0002R*\u0010±\u0002\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b±\u0002\u0010²\u0002\u001a\u0005\b³\u0002\u0010>\"\u0006\b´\u0002\u0010µ\u0002R,\u0010·\u0002\u001a\u0005\u0018\u00010¶\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R,\u0010¾\u0002\u001a\u0005\u0018\u00010½\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0002\u0010¿\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002\"\u0006\bÂ\u0002\u0010Ã\u0002R,\u0010Å\u0002\u001a\u0005\u0018\u00010Ä\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0002\u0010Æ\u0002\u001a\u0006\bÇ\u0002\u0010È\u0002\"\u0006\bÉ\u0002\u0010Ê\u0002R(\u0010Ë\u0002\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0002\u0010N\u001a\u0005\bÌ\u0002\u0010\r\"\u0005\bÍ\u0002\u0010QR(\u0010Î\u0002\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÎ\u0002\u0010N\u001a\u0005\bÏ\u0002\u0010\r\"\u0005\bÐ\u0002\u0010QR&\u0010Ñ\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÑ\u0002\u0010R\u001a\u0005\bÒ\u0002\u0010(\"\u0005\bÓ\u0002\u00102R+\u0010Ô\u0002\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0002\u0010Õ\u0002\u001a\u0006\bÖ\u0002\u0010×\u0002\"\u0006\bØ\u0002\u0010Ù\u0002R\u001e\u0010Ú\u0002\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u0010\n\u0006\bÚ\u0002\u0010Õ\u0002\u001a\u0006\bÛ\u0002\u0010×\u0002¨\u0006Ü\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lsp4;", "", "", "book_id", "", "adult_content_remind", "adult_content_remind_text", "refreshPayWallChapterId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toCacheJson", "()Ljava/lang/String;", "copyEntity", "()Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "", "isSyncNetwork", "Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "convertCollectDataBase", "(Z)Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "getPreloadUrl", "getBookId", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getCurBaseEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getBookPic", "getBookTitle", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRankTag", "()Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getSpecialDesc", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "getTagList", "()Ljava/util/List;", "", "Lcom/newleaf/app/android/victor/player/bean/Cast;", "getICast", "getChapterCount", "()I", "getBookType", "Lnn4;", "getICatalogList", "isPreview", "getTBookId", "isCollect", "value", "", "setCollect", "(I)V", "getCollectCount", "setCollectCount", "", "getReadCount", "()J", "getHotCount", "Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "getSneakPeekDescription", "()Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKoreanRating", "()Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getSerialStatus", "getLatestEpisode", "getScheduleText", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "setBook_id", "(Ljava/lang/String;)V", "I", "getAdult_content_remind", "setAdult_content_remind", "getAdult_content_remind_text", "setAdult_content_remind_text", "getRefreshPayWallChapterId", "setRefreshPayWallChapterId", "book_type", "getBook_type", "setBook_type", "t_book_id", "getT_book_id", "setT_book_id", "book_pic", "getBook_pic", "setBook_pic", "book_title", "getBook_title", "setBook_title", "read_count", "J", "getRead_count", "score", "getScore", "setScore", "(J)V", "chapter_count", "getChapter_count", "setChapter_count", "is_paid", "set_paid", "paid_start", "getPaid_start", "setPaid_start", "special_desc", "getSpecial_desc", "setSpecial_desc", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "tag", "Ljava/util/List;", "getTag", "setTag", "(Ljava/util/List;)V", "tag_list", "getTag_list", "setTag_list", "theme", "getTheme", "setTheme", "is_collect", "set_collect", "collect_count", "getCollect_count", "setCollect_count", "update_status", "getUpdate_status", "setUpdate_status", "update_time_text", "getUpdate_time_text", "setUpdate_time_text", "serial_status", "getSerial_status", "setSerial_status", "latest_episode", "getLatest_episode", "setLatest_episode", "schedule_text", "getSchedule_text", "setSchedule_text", "update_schedule", "getUpdate_schedule", "setUpdate_schedule", "share_text", "getShare_text", "setShare_text", "book_share_url", "getBook_share_url", "setBook_share_url", "Lcom/newleaf/app/android/victor/player/bean/WaitFreeEntity;", "waitFree", "Lcom/newleaf/app/android/victor/player/bean/WaitFreeEntity;", "getWaitFree", "()Lcom/newleaf/app/android/victor/player/bean/WaitFreeEntity;", "setWaitFree", "(Lcom/newleaf/app/android/victor/player/bean/WaitFreeEntity;)V", "Lcom/newleaf/app/android/victor/bean/Preload;", "preLoad", "Lcom/newleaf/app/android/victor/bean/Preload;", "getPreLoad", "()Lcom/newleaf/app/android/victor/bean/Preload;", "setPreLoad", "(Lcom/newleaf/app/android/victor/bean/Preload;)V", "discountOff", "getDiscountOff", "setDiscountOff", "Lcom/newleaf/app/android/victor/player/bean/DrainageBean;", "drainage", "Lcom/newleaf/app/android/victor/player/bean/DrainageBean;", "getDrainage", "()Lcom/newleaf/app/android/victor/player/bean/DrainageBean;", "setDrainage", "(Lcom/newleaf/app/android/victor/player/bean/DrainageBean;)V", "is_preview", "set_preview", "online_at", "getOnline_at", "setOnline_at", "online_at_text", "getOnline_at_text", "setOnline_at_text", "online_count_down", "getOnline_count_down", "setOnline_count_down", "set_remind", "getSet_remind", "setSet_remind", "trailer_remind_view_color", "getTrailer_remind_view_color", "setTrailer_remind_view_color", "book_reserve_name", "getBook_reserve_name", "setBook_reserve_name", "have_trailer", "Z", "getHave_trailer", "()Z", "setHave_trailer", "(Z)V", "Lcom/newleaf/app/android/victor/hall/bean/BookDetailActorBean;", "actors", "getActors", "setActors", "grade_tag", "getGrade_tag", "setGrade_tag", "grade_content", "getGrade_content", "setGrade_content", "Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "advert_pop", "getAdvert_pop", "setAdvert_pop", "lastCatalogUpdateTime", "getLastCatalogUpdateTime", "setLastCatalogUpdateTime", "limit_free_status", "getLimit_free_status", "setLimit_free_status", "hasShowFreeToast", "getHasShowFreeToast", "setHasShowFreeToast", "rent_status", "getRent_status", "setRent_status", "Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "blackFridayPop", "Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "getBlackFridayPop", "()Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "setBlackFridayPop", "(Lcom/newleaf/app/android/victor/player/bean/ActivityPop;)V", "hasShowRentToast", "getHasShowRentToast", "setHasShowRentToast", "rent_expire_hours", "getRent_expire_hours", "setRent_expire_hours", "vip_status", "getVip_status", "setVip_status", "Lcom/newleaf/app/android/victor/player/bean/AbBookReplace;", "ab_book_replace", "Lcom/newleaf/app/android/victor/player/bean/AbBookReplace;", "getAb_book_replace", "()Lcom/newleaf/app/android/victor/player/bean/AbBookReplace;", "setAb_book_replace", "(Lcom/newleaf/app/android/victor/player/bean/AbBookReplace;)V", "screen_mode", "getScreen_mode", "setScreen_mode", "rank_tag", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRank_tag", "setRank_tag", "(Lcom/newleaf/app/android/victor/hall/bean/RankTag;)V", "curEpisodeEntity", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getCurEpisodeEntity", "setCurEpisodeEntity", "(Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;)V", "cast", "getCast", "setCast", "Lcom/newleaf/app/android/victor/player/bean/CatalogBean;", "catalogList", "getCatalogList", "setCatalogList", "Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "adVipConfig", "Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "getAdVipConfig", "()Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "setAdVipConfig", "(Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;)V", "adChapterFreeConfig", "getAdChapterFreeConfig", "setAdChapterFreeConfig", "Lcom/newleaf/app/android/victor/player/bean/LoWorthDfg;", "loWorthCfg", "Lcom/newleaf/app/android/victor/player/bean/LoWorthDfg;", "getLoWorthCfg", "()Lcom/newleaf/app/android/victor/player/bean/LoWorthDfg;", "setLoWorthCfg", "(Lcom/newleaf/app/android/victor/player/bean/LoWorthDfg;)V", "isInstanceEntity", "setInstanceEntity", "earlyAccessDescBean", "Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "getEarlyAccessDescBean", "setEarlyAccessDescBean", "(Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;)V", "korean_rating", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKorean_rating", "setKorean_rating", "(Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;)V", "Lcom/newleaf/app/android/victor/player/bean/VoteEntrance;", "vote_entrance", "Lcom/newleaf/app/android/victor/player/bean/VoteEntrance;", "getVote_entrance", "()Lcom/newleaf/app/android/victor/player/bean/VoteEntrance;", "setVote_entrance", "(Lcom/newleaf/app/android/victor/player/bean/VoteEntrance;)V", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "ai_tag", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "getAi_tag", "()Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "setAi_tag", "(Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;)V", "Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;", "coins", "Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;", "getCoins", "()Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;", "setCoins", "(Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;)V", "lastChapterId", "getLastChapterId", "setLastChapterId", "lastPlayInfo", "getLastPlayInfo", "setLastPlayInfo", "convert_free", "getConvert_free", "setConvert_free", "book_source", "Ljava/lang/Integer;", "getBook_source", "()Ljava/lang/Integer;", "setBook_source", "(Ljava/lang/Integer;)V", "ad_free_status", "getAd_free_status", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayletEntity extends BaseBean implements sp4, Cloneable {

    @Nullable
    private AbBookReplace ab_book_replace;

    @NotNull
    private List<BookDetailActorBean> actors;

    @Nullable
    private AdChapterFreeConfig adChapterFreeConfig;

    @Nullable
    private AdChapterFreeConfig adVipConfig;

    @Nullable
    private final Integer ad_free_status;
    private int adult_content_remind;

    @Nullable
    private String adult_content_remind_text;

    @NotNull
    private List<AdvertPopBean> advert_pop;

    @Nullable
    private AiContentTag ai_tag;

    @Nullable
    private ActivityPop blackFridayPop;

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_reserve_name;

    @Nullable
    private String book_share_url;

    @Nullable
    private Integer book_source;

    @NotNull
    private String book_title;
    private int book_type;

    @Nullable
    private List<Cast> cast;

    @Nullable
    private List<CatalogBean> catalogList;
    private int chapter_count;

    @Nullable
    private CoinsExperience coins;
    private int collect_count;
    private int convert_free;

    @Nullable
    private EpisodeEntity curEpisodeEntity;
    private int discountOff;

    @Nullable
    private DrainageBean drainage;

    @Nullable
    private EarlyAccessDescBean earlyAccessDescBean;

    @NotNull
    private String grade_content;

    @NotNull
    private List<String> grade_tag;
    private boolean hasShowFreeToast;
    private boolean hasShowRentToast;
    private boolean have_trailer;

    @Expose(deserialize = false, serialize = false)
    private boolean isInstanceEntity;
    private int is_collect;
    private int is_paid;
    private int is_preview;

    @Nullable
    private KoreanRating korean_rating;
    private long lastCatalogUpdateTime;

    @Nullable
    private String lastChapterId;

    @Nullable
    private String lastPlayInfo;
    private int latest_episode;
    private int limit_free_status;

    @Nullable
    private LoWorthDfg loWorthCfg;
    private long online_at;

    @Nullable
    private String online_at_text;
    private long online_count_down;
    private int paid_start;

    @Nullable
    private Preload preLoad;

    @Nullable
    private RankTag rank_tag;
    private final long read_count;

    @SerializedName("refresh_paywall_chapter_id")
    @Nullable
    private String refreshPayWallChapterId;
    private int rent_expire_hours;
    private int rent_status;

    @NotNull
    private String schedule_text;
    private long score;
    private int screen_mode;
    private int serial_status;
    private int set_remind;

    @Nullable
    private String share_text;

    @NotNull
    private String special_desc;
    private int status;

    @NotNull
    private String t_book_id;

    @Nullable
    private List<String> tag;

    @Nullable
    private List<com.newleaf.app.android.victor.hall.bean.TagBean> tag_list;

    @Nullable
    private List<String> theme;

    @NotNull
    private String trailer_remind_view_color;

    @NotNull
    private String update_schedule;
    private int update_status;

    @Nullable
    private String update_time_text;
    private int vip_status;

    @Nullable
    private VoteEntrance vote_entrance;

    @NotNull
    private WaitFreeEntity waitFree;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/player/bean/PlayletEntity$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public PlayletEntity(@NotNull String str, int i2, @Nullable String str2, @Nullable String str3) {
        str.getClass();
        this.book_id = str;
        this.adult_content_remind = i2;
        this.adult_content_remind_text = str2;
        this.refreshPayWallChapterId = str3;
        this.book_type = 1;
        this.t_book_id = "";
        this.book_pic = "";
        this.book_title = "";
        this.chapter_count = 1;
        this.is_paid = 1;
        this.paid_start = 1;
        this.special_desc = "";
        this.status = 1;
        this.tag = new ArrayList();
        this.tag_list = new ArrayList();
        this.theme = new ArrayList();
        this.update_status = 1;
        this.update_time_text = "";
        this.schedule_text = "";
        this.update_schedule = "";
        this.share_text = "";
        this.book_share_url = "";
        this.waitFree = new WaitFreeEntity();
        this.discountOff = 1;
        this.trailer_remind_view_color = "";
        this.book_reserve_name = "";
        this.actors = new ArrayList();
        this.grade_tag = new ArrayList();
        this.grade_content = "";
        this.advert_pop = new ArrayList();
        this.lastChapterId = "";
        this.lastPlayInfo = "";
    }

    public static /* synthetic */ PlayletEntity copy$default(PlayletEntity playletEntity, String str, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playletEntity.book_id;
        }
        if ((i3 & 2) != 0) {
            i2 = playletEntity.adult_content_remind;
        }
        if ((i3 & 4) != 0) {
            str2 = playletEntity.adult_content_remind_text;
        }
        if ((i3 & 8) != 0) {
            str3 = playletEntity.refreshPayWallChapterId;
        }
        return playletEntity.copy(str, i2, str2, str3);
    }

    @NotNull
    public /* bridge */ Object clone() {
        return super.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRefreshPayWallChapterId() {
        return this.refreshPayWallChapterId;
    }

    @NotNull
    public final CollectBookEntity convertCollectDataBase(boolean isSyncNetwork) {
        CollectBookEntity collectBookEntity = new CollectBookEntity();
        CollectRepository companion = CollectRepository.INSTANCE.getInstance();
        String str = this.book_id;
        Lazy lazy = qy9.a;
        if (str == null) {
            str = "";
        }
        collectBookEntity.setKey(companion.getKey(str));
        collectBookEntity.setBookId(this.book_id);
        collectBookEntity.setBookType(this.book_type);
        collectBookEntity.setTBookId(this.t_book_id);
        collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
        collectBookEntity.setBookTitle(this.book_title);
        collectBookEntity.setBookPic(this.book_pic);
        collectBookEntity.setReadProgress(0);
        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        collectBookEntity.setIsSyncNetwork(isSyncNetwork);
        return collectBookEntity;
    }

    @NotNull
    public final PlayletEntity copy(@NotNull String book_id, int adult_content_remind, @Nullable String adult_content_remind_text, @Nullable String refreshPayWallChapterId) {
        book_id.getClass();
        return new PlayletEntity(book_id, adult_content_remind, adult_content_remind_text, refreshPayWallChapterId);
    }

    @NotNull
    public final PlayletEntity copyEntity() {
        try {
            PlayletEntity playletEntity = (PlayletEntity) qc4.a.fromJson(c94.H(this), PlayletEntity.class);
            playletEntity.vote_entrance = null;
            return playletEntity;
        } catch (Exception e) {
            e.printStackTrace();
            return this;
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayletEntity)) {
            return false;
        }
        PlayletEntity playletEntity = (PlayletEntity) other;
        return Intrinsics.b(this.book_id, playletEntity.book_id) && this.adult_content_remind == playletEntity.adult_content_remind && Intrinsics.b(this.adult_content_remind_text, playletEntity.adult_content_remind_text) && Intrinsics.b(this.refreshPayWallChapterId, playletEntity.refreshPayWallChapterId);
    }

    @Nullable
    public final AbBookReplace getAb_book_replace() {
        return this.ab_book_replace;
    }

    @NotNull
    public final List<BookDetailActorBean> getActors() {
        return this.actors;
    }

    @Nullable
    public final AdChapterFreeConfig getAdChapterFreeConfig() {
        return this.adChapterFreeConfig;
    }

    @Nullable
    public final AdChapterFreeConfig getAdVipConfig() {
        return this.adVipConfig;
    }

    @Nullable
    public final Integer getAd_free_status() {
        return this.ad_free_status;
    }

    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    @Nullable
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
    }

    @NotNull
    public final List<AdvertPopBean> getAdvert_pop() {
        return this.advert_pop;
    }

    @Nullable
    public final AiContentTag getAi_tag() {
        return this.ai_tag;
    }

    @Nullable
    public final ActivityPop getBlackFridayPop() {
        return this.blackFridayPop;
    }

    @Override // defpackage.sp4
    @NotNull
    public String getBookId() {
        return this.book_id;
    }

    @Override // defpackage.sp4
    @NotNull
    /* JADX INFO: renamed from: getBookPic, reason: from getter */
    public String getBook_pic() {
        return this.book_pic;
    }

    @Override // defpackage.sp4
    @NotNull
    /* JADX INFO: renamed from: getBookTitle, reason: from getter */
    public String getBook_title() {
        return this.book_title;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getBookType, reason: from getter */
    public int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_reserve_name() {
        return this.book_reserve_name;
    }

    @Nullable
    public final String getBook_share_url() {
        return this.book_share_url;
    }

    @Nullable
    public final Integer getBook_source() {
        return this.book_source;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final List<Cast> getCast() {
        return this.cast;
    }

    @Nullable
    public final List<CatalogBean> getCatalogList() {
        return this.catalogList;
    }

    /* JADX INFO: renamed from: getChapterCount, reason: from getter */
    public int getChapter_count() {
        return this.chapter_count;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final CoinsExperience getCoins() {
        return this.coins;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getCollectCount, reason: from getter */
    public int getCollect_count() {
        return this.collect_count;
    }

    public final int getCollect_count() {
        return this.collect_count;
    }

    public final int getConvert_free() {
        return this.convert_free;
    }

    @Nullable
    public final EpisodeEntity getCurEpisodeEntity() {
        return this.curEpisodeEntity;
    }

    public final int getDiscountOff() {
        return this.discountOff;
    }

    @Nullable
    public final DrainageBean getDrainage() {
        return this.drainage;
    }

    @Nullable
    public final EarlyAccessDescBean getEarlyAccessDescBean() {
        return this.earlyAccessDescBean;
    }

    @NotNull
    public final String getGrade_content() {
        return this.grade_content;
    }

    @NotNull
    public final List<String> getGrade_tag() {
        return this.grade_tag;
    }

    public final boolean getHasShowFreeToast() {
        return this.hasShowFreeToast;
    }

    public final boolean getHasShowRentToast() {
        return this.hasShowRentToast;
    }

    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    /* JADX INFO: renamed from: getHotCount, reason: from getter */
    public long getScore() {
        return this.score;
    }

    @Override // defpackage.sp4
    @Nullable
    public List<Cast> getICast() {
        return this.cast;
    }

    @Nullable
    public List<nn4> getICatalogList() {
        List<CatalogBean> list = this.catalogList;
        if (xla.g(list)) {
            return list;
        }
        return null;
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getKoreanRating, reason: from getter */
    public KoreanRating getKorean_rating() {
        return this.korean_rating;
    }

    @Nullable
    public final KoreanRating getKorean_rating() {
        return this.korean_rating;
    }

    public final long getLastCatalogUpdateTime() {
        return this.lastCatalogUpdateTime;
    }

    @Nullable
    public final String getLastChapterId() {
        return this.lastChapterId;
    }

    @Nullable
    public final String getLastPlayInfo() {
        return this.lastPlayInfo;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getLatestEpisode, reason: from getter */
    public int getLatest_episode() {
        return this.latest_episode;
    }

    public final int getLatest_episode() {
        return this.latest_episode;
    }

    public final int getLimit_free_status() {
        return this.limit_free_status;
    }

    @Nullable
    public final LoWorthDfg getLoWorthCfg() {
        return this.loWorthCfg;
    }

    public final long getOnline_at() {
        return this.online_at;
    }

    @Nullable
    public final String getOnline_at_text() {
        return this.online_at_text;
    }

    public final long getOnline_count_down() {
        return this.online_count_down;
    }

    public final int getPaid_start() {
        return this.paid_start;
    }

    @Nullable
    public final Preload getPreLoad() {
        return this.preLoad;
    }

    @Nullable
    public final String getPreloadUrl() {
        try {
            Preload preload = this.preLoad;
            return ((PlayInfo) ((List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, preload != null ? preload.getPlay_info() : null), new a().getType())).get(0)).getPlayURL();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getRankTag, reason: from getter */
    public RankTag getRank_tag() {
        return this.rank_tag;
    }

    @Nullable
    public final RankTag getRank_tag() {
        return this.rank_tag;
    }

    /* JADX INFO: renamed from: getReadCount, reason: from getter */
    public long getRead_count() {
        return this.read_count;
    }

    public final long getRead_count() {
        return this.read_count;
    }

    @Nullable
    public final String getRefreshPayWallChapterId() {
        return this.refreshPayWallChapterId;
    }

    public final int getRent_expire_hours() {
        return this.rent_expire_hours;
    }

    public final int getRent_status() {
        return this.rent_status;
    }

    @Override // defpackage.sp4
    @NotNull
    /* JADX INFO: renamed from: getScheduleText, reason: from getter */
    public String getSchedule_text() {
        return this.schedule_text;
    }

    @NotNull
    public final String getSchedule_text() {
        return this.schedule_text;
    }

    public final long getScore() {
        return this.score;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getSerialStatus, reason: from getter */
    public int getSerial_status() {
        return this.serial_status;
    }

    public final int getSerial_status() {
        return this.serial_status;
    }

    public final int getSet_remind() {
        return this.set_remind;
    }

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    @Nullable
    public EarlyAccessDescBean getSneakPeekDescription() {
        return this.earlyAccessDescBean;
    }

    @Override // defpackage.sp4
    @NotNull
    /* JADX INFO: renamed from: getSpecialDesc, reason: from getter */
    public String getSpecial_desc() {
        return this.special_desc;
    }

    @NotNull
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // defpackage.sp4
    @NotNull
    /* JADX INFO: renamed from: getTBookId, reason: from getter */
    public String getT_book_id() {
        return this.t_book_id;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    @Override // defpackage.sp4
    @Nullable
    public List<com.newleaf.app.android.victor.hall.bean.TagBean> getTagList() {
        return this.tag_list;
    }

    @Nullable
    public final List<com.newleaf.app.android.victor.hall.bean.TagBean> getTag_list() {
        return this.tag_list;
    }

    @Nullable
    public final List<String> getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTrailer_remind_view_color() {
        return this.trailer_remind_view_color;
    }

    @NotNull
    public final String getUpdate_schedule() {
        return this.update_schedule;
    }

    public final int getUpdate_status() {
        return this.update_status;
    }

    @Nullable
    public final String getUpdate_time_text() {
        return this.update_time_text;
    }

    public final int getVip_status() {
        return this.vip_status;
    }

    @Nullable
    public final VoteEntrance getVote_entrance() {
        return this.vote_entrance;
    }

    @NotNull
    public final WaitFreeEntity getWaitFree() {
        return this.waitFree;
    }

    public int hashCode() {
        int iD = ij6.d(this.adult_content_remind, this.book_id.hashCode() * 31, 31);
        String str = this.adult_content_remind_text;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refreshPayWallChapterId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: isCollect, reason: from getter */
    public int getIs_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: isInstanceEntity, reason: from getter */
    public final boolean getIsInstanceEntity() {
        return this.isInstanceEntity;
    }

    /* JADX INFO: renamed from: isPreview, reason: from getter */
    public int getIs_preview() {
        return this.is_preview;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: is_paid, reason: from getter */
    public final int getIs_paid() {
        return this.is_paid;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    public final void setAb_book_replace(@Nullable AbBookReplace abBookReplace) {
        this.ab_book_replace = abBookReplace;
    }

    public final void setActors(@NotNull List<BookDetailActorBean> list) {
        list.getClass();
        this.actors = list;
    }

    public final void setAdChapterFreeConfig(@Nullable AdChapterFreeConfig adChapterFreeConfig) {
        this.adChapterFreeConfig = adChapterFreeConfig;
    }

    public final void setAdVipConfig(@Nullable AdChapterFreeConfig adChapterFreeConfig) {
        this.adVipConfig = adChapterFreeConfig;
    }

    public final void setAdult_content_remind(int i2) {
        this.adult_content_remind = i2;
    }

    public final void setAdult_content_remind_text(@Nullable String str) {
        this.adult_content_remind_text = str;
    }

    public final void setAdvert_pop(@NotNull List<AdvertPopBean> list) {
        list.getClass();
        this.advert_pop = list;
    }

    public final void setAi_tag(@Nullable AiContentTag aiContentTag) {
        this.ai_tag = aiContentTag;
    }

    public final void setBlackFridayPop(@Nullable ActivityPop activityPop) {
        this.blackFridayPop = activityPop;
    }

    public final void setBook_id(@NotNull String str) {
        str.getClass();
        this.book_id = str;
    }

    public final void setBook_pic(@NotNull String str) {
        str.getClass();
        this.book_pic = str;
    }

    public final void setBook_reserve_name(@NotNull String str) {
        str.getClass();
        this.book_reserve_name = str;
    }

    public final void setBook_share_url(@Nullable String str) {
        this.book_share_url = str;
    }

    public final void setBook_source(@Nullable Integer num) {
        this.book_source = num;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setCast(@Nullable List<Cast> list) {
        this.cast = list;
    }

    public final void setCatalogList(@Nullable List<CatalogBean> list) {
        this.catalogList = list;
    }

    public final void setChapter_count(int i2) {
        this.chapter_count = i2;
    }

    public final void setCoins(@Nullable CoinsExperience coinsExperience) {
        this.coins = coinsExperience;
    }

    @Override // defpackage.sp4
    public void setCollect(int value) {
        this.is_collect = value;
    }

    @Override // defpackage.sp4
    public void setCollectCount(int value) {
        this.collect_count = value;
    }

    public final void setCollect_count(int i2) {
        this.collect_count = i2;
    }

    public final void setConvert_free(int i2) {
        this.convert_free = i2;
    }

    public final void setCurEpisodeEntity(@Nullable EpisodeEntity episodeEntity) {
        this.curEpisodeEntity = episodeEntity;
    }

    public final void setDiscountOff(int i2) {
        this.discountOff = i2;
    }

    public final void setDrainage(@Nullable DrainageBean drainageBean) {
        this.drainage = drainageBean;
    }

    public final void setEarlyAccessDescBean(@Nullable EarlyAccessDescBean earlyAccessDescBean) {
        this.earlyAccessDescBean = earlyAccessDescBean;
    }

    public final void setGrade_content(@NotNull String str) {
        str.getClass();
        this.grade_content = str;
    }

    public final void setGrade_tag(@NotNull List<String> list) {
        list.getClass();
        this.grade_tag = list;
    }

    public final void setHasShowFreeToast(boolean z) {
        this.hasShowFreeToast = z;
    }

    public final void setHasShowRentToast(boolean z) {
        this.hasShowRentToast = z;
    }

    public final void setHave_trailer(boolean z) {
        this.have_trailer = z;
    }

    public final void setInstanceEntity(boolean z) {
        this.isInstanceEntity = z;
    }

    public final void setKorean_rating(@Nullable KoreanRating koreanRating) {
        this.korean_rating = koreanRating;
    }

    public final void setLastCatalogUpdateTime(long j) {
        this.lastCatalogUpdateTime = j;
    }

    public final void setLastChapterId(@Nullable String str) {
        this.lastChapterId = str;
    }

    public final void setLastPlayInfo(@Nullable String str) {
        this.lastPlayInfo = str;
    }

    public final void setLatest_episode(int i2) {
        this.latest_episode = i2;
    }

    public final void setLimit_free_status(int i2) {
        this.limit_free_status = i2;
    }

    public final void setLoWorthCfg(@Nullable LoWorthDfg loWorthDfg) {
        this.loWorthCfg = loWorthDfg;
    }

    public final void setOnline_at(long j) {
        this.online_at = j;
    }

    public final void setOnline_at_text(@Nullable String str) {
        this.online_at_text = str;
    }

    public final void setOnline_count_down(long j) {
        this.online_count_down = j;
    }

    public final void setPaid_start(int i2) {
        this.paid_start = i2;
    }

    public final void setPreLoad(@Nullable Preload preload) {
        this.preLoad = preload;
    }

    public final void setRank_tag(@Nullable RankTag rankTag) {
        this.rank_tag = rankTag;
    }

    public final void setRefreshPayWallChapterId(@Nullable String str) {
        this.refreshPayWallChapterId = str;
    }

    public final void setRent_expire_hours(int i2) {
        this.rent_expire_hours = i2;
    }

    public final void setRent_status(int i2) {
        this.rent_status = i2;
    }

    public final void setSchedule_text(@NotNull String str) {
        str.getClass();
        this.schedule_text = str;
    }

    public final void setScore(long j) {
        this.score = j;
    }

    public final void setScreen_mode(int i2) {
        this.screen_mode = i2;
    }

    public final void setSerial_status(int i2) {
        this.serial_status = i2;
    }

    public final void setSet_remind(int i2) {
        this.set_remind = i2;
    }

    public final void setShare_text(@Nullable String str) {
        this.share_text = str;
    }

    public final void setSpecial_desc(@NotNull String str) {
        str.getClass();
        this.special_desc = str;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setT_book_id(@NotNull String str) {
        str.getClass();
        this.t_book_id = str;
    }

    public final void setTag(@Nullable List<String> list) {
        this.tag = list;
    }

    public final void setTag_list(@Nullable List<com.newleaf.app.android.victor.hall.bean.TagBean> list) {
        this.tag_list = list;
    }

    public final void setTheme(@Nullable List<String> list) {
        this.theme = list;
    }

    public final void setTrailer_remind_view_color(@NotNull String str) {
        str.getClass();
        this.trailer_remind_view_color = str;
    }

    public final void setUpdate_schedule(@NotNull String str) {
        str.getClass();
        this.update_schedule = str;
    }

    public final void setUpdate_status(int i2) {
        this.update_status = i2;
    }

    public final void setUpdate_time_text(@Nullable String str) {
        this.update_time_text = str;
    }

    public final void setVip_status(int i2) {
        this.vip_status = i2;
    }

    public final void setVote_entrance(@Nullable VoteEntrance voteEntrance) {
        this.vote_entrance = voteEntrance;
    }

    public final void setWaitFree(@NotNull WaitFreeEntity waitFreeEntity) {
        waitFreeEntity.getClass();
        this.waitFree = waitFreeEntity;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    public final void set_paid(int i2) {
        this.is_paid = i2;
    }

    public final void set_preview(int i2) {
        this.is_preview = i2;
    }

    @NotNull
    public final String toCacheJson() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        PlayletEntity playletEntity = (PlayletEntity) objClone;
        playletEntity.vote_entrance = null;
        String json = qc4.a.toJson(playletEntity);
        json.getClass();
        return json;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.adult_content_remind;
        return v10.j(v10.l(i2, "PlayletEntity(book_id=", str, ", adult_content_remind=", ", adult_content_remind_text="), this.adult_content_remind_text, ", refreshPayWallChapterId=", this.refreshPayWallChapterId, ")");
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getCurBaseEpisodeEntity, reason: from getter */
    public EpisodeEntity getCurEpisodeEntity() {
        return this.curEpisodeEntity;
    }

    public /* synthetic */ PlayletEntity(String str, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : str3);
    }
}
