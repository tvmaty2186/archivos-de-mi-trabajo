package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.interackPlayer.bean.VibEntity;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import defpackage.qy9;
import defpackage.xxa;
import defpackage.y02;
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
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bi\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u0014\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\u0014\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0012\u0012\b\b\u0002\u00100\u001a\u00020\u0014\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u00103\u001a\u00020\u0014\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010;\u001a\u00020\u0003¢\u0006\u0004\b<\u0010=J,\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010£\u0001\u001a\u00020\u00032\u0007\u0010¤\u0001\u001a\u00020\u00102\u0007\u0010¥\u0001\u001a\u00020\u00102\u0007\u0010¦\u0001\u001a\u00020\u0003J\u0017\u0010§\u0001\u001a\u00020\u00142\n\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001H\u0096\u0082\u0004J\u000b\u0010ª\u0001\u001a\u00020\u0010H\u0096\u0080\u0004J\u0007\u0010«\u0001\u001a\u00020\u0000J\n\u0010¬\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0003HÆ\u0003J\u0010\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\n\u0010³\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010·\u0001\u001a\u00020\u0012HÆ\u0003J\n\u0010¸\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010»\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010À\u0001\u001a\u00020\u0003HÆ\u0003J\u0010\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eHÆ\u0003J\n\u0010Â\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ã\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0014HÆ\u0003J\f\u0010Å\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010È\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010É\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ê\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010Ë\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010Ì\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\n\u0010Í\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Î\u0001\u001a\u00020\u0012HÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\n\u0010Ò\u0001\u001a\u00020\u0014HÆ\u0003J\f\u0010Ó\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0012\u0010Ô\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nHÆ\u0003J\f\u0010Õ\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\f\u0010Ö\u0001\u001a\u0004\u0018\u000108HÆ\u0003J\n\u0010×\u0001\u001a\u00020\u0003HÆ\u0003J\u0012\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0003\u0010\u009e\u0001J\n\u0010Ù\u0001\u001a\u00020\u0003HÆ\u0003J\u0080\u0004\u0010Ú\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00142\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00122\b\b\u0002\u00100\u001a\u00020\u00142\b\b\u0002\u00101\u001a\u00020\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00103\u001a\u00020\u00142\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00107\u001a\u0004\u0018\u0001082\b\b\u0002\u00109\u001a\u00020\u00032\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010;\u001a\u00020\u0003HÆ\u0001¢\u0006\u0003\u0010Û\u0001J\u000b\u0010Ü\u0001\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010?\"\u0004\bC\u0010AR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010?\"\u0004\bF\u0010AR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010?\"\u0004\bG\u0010AR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010?\"\u0004\bH\u0010AR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010?\"\u0004\bN\u0010AR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010?\"\u0004\bP\u0010AR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010?\"\u0004\bR\u0010AR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010[\"\u0004\b\\\u0010]R\u001a\u0010\u0015\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010[\"\u0004\b^\u0010]R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010?\"\u0004\b`\u0010AR\u001a\u0010\u0017\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010[\"\u0004\ba\u0010]R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010?R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010?\"\u0004\bc\u0010AR\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010?\"\u0004\bd\u0010AR\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010?\"\u0004\be\u0010AR\u001a\u0010\u001c\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010?\"\u0004\bg\u0010AR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010J\"\u0004\bi\u0010LR\u001a\u0010 \u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010?\"\u0004\bk\u0010AR\u001a\u0010!\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010?\"\u0004\bm\u0010AR\u001a\u0010\"\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010[\"\u0004\bo\u0010]R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u0010%\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010[\"\u0004\bu\u0010]R\u001a\u0010&\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010?\"\u0004\bw\u0010AR\u001a\u0010'\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010?\"\u0004\by\u0010AR\u001a\u0010(\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010?\"\u0004\b{\u0010AR\u001a\u0010)\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010?\"\u0004\b}\u0010AR\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010.\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010?\"\u0005\b\u0087\u0001\u0010AR \u0010/\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010X\"\u0005\b\u0089\u0001\u0010ZR\u001f\u00100\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b0\u0010[\"\u0005\b\u008a\u0001\u0010]R \u00101\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010?\"\u0005\b\u008c\u0001\u0010AR\u001e\u00102\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010T\"\u0005\b\u008e\u0001\u0010VR \u00103\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010[\"\u0005\b\u0090\u0001\u0010]R\"\u00104\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010T\"\u0005\b\u0092\u0001\u0010VR$\u00105\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010J\"\u0005\b\u0094\u0001\u0010LR\u001e\u00106\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010T\"\u0005\b\u0096\u0001\u0010VR \u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R \u00109\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010?\"\u0005\b\u009c\u0001\u0010AR\u0018\u0010:\u001a\u0004\u0018\u00010\u0003¢\u0006\r\n\u0003\u0010\u009f\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0012\u0010;\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010?¨\u0006Ý\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "coins", "", "bonus", "cost_coins", "is_auto", "is_auto_pay", "is_go_store", "recommend", "", "Lcom/newleaf/app/android/victor/player/bean/Recommend;", "removed", "unlock_cost", "original_unlock_cost", "video_id", "", "duration", "", "isRealServiceData", "", "isFirstLoad", NotificationCompat.CATEGORY_STATUS, "isComplete", "is_wait_free_unlock", "todayFirstVipFreeAdvUnlock", "isVipFreeAdvUnlock", "is_adv_unlock", "discountOff", "preLoad", "", "Lcom/newleaf/app/android/victor/bean/Preload;", "watch_coupon_status", "account_bind_unlock", "watch_coupon_hasShowed", "adPobBean", "Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "hasShowedADPob", "limit_free_status", "rent_expire_hours", "rent_status", "vip_status", "lottery_prop", "Lcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "ads_free_left_times", "waitFreeLocalTime", "isHandWaitFreeUnlock", "previewTimeSec", "thumbnail_url", "showPreRoll", "midRollUrl", "vtt_lang", "subtitleLanguage", "vib", "Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;", "hdExperienceStatus", "ad_free_status", "uac_privilege", "<init>", "(IIIIIILjava/util/List;IIILjava/lang/String;JZZIZIIIIILjava/util/List;IIZLcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;ZIIIILcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;Lcom/newleaf/app/android/victor/bean/Account;IJZILjava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;ILjava/lang/Integer;I)V", "getCoins", "()I", "setCoins", "(I)V", "getBonus", "setBonus", "getCost_coins", "setCost_coins", "set_auto", "set_auto_pay", "set_go_store", "getRecommend", "()Ljava/util/List;", "setRecommend", "(Ljava/util/List;)V", "getRemoved", "setRemoved", "getUnlock_cost", "setUnlock_cost", "getOriginal_unlock_cost", "setOriginal_unlock_cost", "getVideo_id", "()Ljava/lang/String;", "setVideo_id", "(Ljava/lang/String;)V", "getDuration", "()J", "setDuration", "(J)V", "()Z", "setRealServiceData", "(Z)V", "setFirstLoad", "getStatus", "setStatus", "setComplete", "getTodayFirstVipFreeAdvUnlock", "setTodayFirstVipFreeAdvUnlock", "setVipFreeAdvUnlock", "set_adv_unlock", "getDiscountOff", "setDiscountOff", "getPreLoad", "setPreLoad", "getWatch_coupon_status", "setWatch_coupon_status", "getAccount_bind_unlock", "setAccount_bind_unlock", "getWatch_coupon_hasShowed", "setWatch_coupon_hasShowed", "getAdPobBean", "()Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "setAdPobBean", "(Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;)V", "getHasShowedADPob", "setHasShowedADPob", "getLimit_free_status", "setLimit_free_status", "getRent_expire_hours", "setRent_expire_hours", "getRent_status", "setRent_status", "getVip_status", "setVip_status", "getLottery_prop", "()Lcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;", "setLottery_prop", "(Lcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getAds_free_left_times", "setAds_free_left_times", "getWaitFreeLocalTime", "setWaitFreeLocalTime", "setHandWaitFreeUnlock", "getPreviewTimeSec", "setPreviewTimeSec", "getThumbnail_url", "setThumbnail_url", "getShowPreRoll", "setShowPreRoll", "getMidRollUrl", "setMidRollUrl", "getVtt_lang", "setVtt_lang", "getSubtitleLanguage", "setSubtitleLanguage", "getVib", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;", "setVib", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;)V", "getHdExperienceStatus", "setHdExperienceStatus", "getAd_free_status", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUac_privilege", "convertHistoryDataBase", "Lcom/newleaf/app/android/victor/database/HistoryBookEntity;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "book_title", "book_pic", "chapTotal", "equals", "o", "", "toString", "copyEntity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "copy", "(IIIIIILjava/util/List;IIILjava/lang/String;JZZIZIIIIILjava/util/List;IIZLcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;ZIIIILcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;Lcom/newleaf/app/android/victor/bean/Account;IJZILjava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;ILjava/lang/Integer;I)Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "hashCode", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EpisodeEntity extends BaseEpisodeEntity {

    @Nullable
    private Account account;
    private int account_bind_unlock;

    @Nullable
    private AdvertPopBean adPobBean;

    @Nullable
    private final Integer ad_free_status;
    private int ads_free_left_times;
    private int bonus;
    private int coins;
    private int cost_coins;
    private int discountOff;
    private long duration;
    private boolean hasShowedADPob;

    @Expose(deserialize = false, serialize = false)
    private int hdExperienceStatus;
    private boolean isComplete;
    private boolean isFirstLoad;

    @Expose(deserialize = false, serialize = false)
    private boolean isHandWaitFreeUnlock;
    private boolean isRealServiceData;
    private int isVipFreeAdvUnlock;
    private int is_adv_unlock;
    private int is_auto;
    private int is_auto_pay;
    private int is_go_store;
    private final int is_wait_free_unlock;
    private int limit_free_status;

    @Nullable
    private LotteryChapterProp lottery_prop;

    @SerializedName("mid_roll_url")
    @Nullable
    private String midRollUrl;
    private int original_unlock_cost;

    @NotNull
    private List<Preload> preLoad;

    @SerializedName("trial_sec")
    private int previewTimeSec;

    @NotNull
    private List<Recommend> recommend;
    private int removed;
    private int rent_expire_hours;
    private int rent_status;

    @SerializedName("need_show_pre_roll")
    private boolean showPreRoll;
    private int status;

    @Nullable
    private String subtitleLanguage;

    @Nullable
    private String thumbnail_url;
    private int todayFirstVipFreeAdvUnlock;
    private final int uac_privilege;
    private int unlock_cost;

    @Nullable
    private VibEntity vib;

    @NotNull
    private String video_id;
    private int vip_status;

    @Nullable
    private List<String> vtt_lang;

    @Expose(deserialize = false, serialize = false)
    private long waitFreeLocalTime;
    private boolean watch_coupon_hasShowed;
    private int watch_coupon_status;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EpisodeEntity(int i2, int i3, int i4, int i5, int i6, int i7, List list, int i8, int i9, int i10, String str, long j, boolean z, boolean z2, int i11, boolean z3, int i12, int i13, int i14, int i15, int i16, List list2, int i17, int i18, boolean z4, AdvertPopBean advertPopBean, boolean z5, int i19, int i20, int i21, int i22, LotteryChapterProp lotteryChapterProp, Account account, int i23, long j2, boolean z6, int i24, String str2, boolean z7, String str3, List list3, String str4, VibEntity vibEntity, int i25, Integer num, int i26, int i27, int i28, DefaultConstructorMarker defaultConstructorMarker) {
        int i29 = (i27 & 1) != 0 ? 0 : i2;
        this(i29, (i27 & 2) != 0 ? 0 : i3, (i27 & 4) != 0 ? 0 : i4, (i27 & 8) != 0 ? 0 : i5, (i27 & 16) != 0 ? 0 : i6, (i27 & 32) != 0 ? 0 : i7, (i27 & 64) != 0 ? new ArrayList() : list, (i27 & 128) != 0 ? 0 : i8, (i27 & 256) != 0 ? 0 : i9, (i27 & 512) != 0 ? 0 : i10, (i27 & 1024) != 0 ? "" : str, (i27 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0L : j, (i27 & 4096) != 0 ? false : z, (i27 & 8192) != 0 ? false : z2, (i27 & 16384) != 0 ? 1 : i11, (i27 & 32768) != 0 ? false : z3, (i27 & 65536) != 0 ? 0 : i12, (i27 & 131072) != 0 ? 0 : i13, (i27 & 262144) != 0 ? 0 : i14, (i27 & 524288) != 0 ? 0 : i15, (i27 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? 0 : i16, (i27 & 2097152) != 0 ? new ArrayList() : list2, (i27 & 4194304) != 0 ? 0 : i17, (i27 & 8388608) != 0 ? 0 : i18, (i27 & 16777216) != 0 ? false : z4, (i27 & 33554432) != 0 ? null : advertPopBean, (i27 & 67108864) != 0 ? false : z5, (i27 & 134217728) != 0 ? 0 : i19, (i27 & 268435456) != 0 ? 0 : i20, (i27 & 536870912) != 0 ? 0 : i21, (i27 & 1073741824) != 0 ? 0 : i22, (i27 & Integer.MIN_VALUE) != 0 ? null : lotteryChapterProp, (i28 & 1) != 0 ? null : account, (i28 & 2) != 0 ? 0 : i23, (i28 & 4) == 0 ? j2 : 0L, (i28 & 8) != 0 ? false : z6, (i28 & 16) != 0 ? 0 : i24, (i28 & 32) == 0 ? str2 : "", (i28 & 64) != 0 ? false : z7, (i28 & 128) != 0 ? null : str3, (i28 & 256) != 0 ? null : list3, (i28 & 512) != 0 ? null : str4, (i28 & 1024) != 0 ? null : vibEntity, (i28 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i25, (i28 & 4096) == 0 ? num : null, (i28 & 8192) != 0 ? 0 : i26);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EpisodeEntity copy$default(EpisodeEntity episodeEntity, int i2, int i3, int i4, int i5, int i6, int i7, List list, int i8, int i9, int i10, String str, long j, boolean z, boolean z2, int i11, boolean z3, int i12, int i13, int i14, int i15, int i16, List list2, int i17, int i18, boolean z4, AdvertPopBean advertPopBean, boolean z5, int i19, int i20, int i21, int i22, LotteryChapterProp lotteryChapterProp, Account account, int i23, long j2, boolean z6, int i24, String str2, boolean z7, String str3, List list3, String str4, VibEntity vibEntity, int i25, Integer num, int i26, int i27, int i28, Object obj) {
        int i29 = (i27 & 1) != 0 ? episodeEntity.coins : i2;
        return episodeEntity.copy(i29, (i27 & 2) != 0 ? episodeEntity.bonus : i3, (i27 & 4) != 0 ? episodeEntity.cost_coins : i4, (i27 & 8) != 0 ? episodeEntity.is_auto : i5, (i27 & 16) != 0 ? episodeEntity.is_auto_pay : i6, (i27 & 32) != 0 ? episodeEntity.is_go_store : i7, (i27 & 64) != 0 ? episodeEntity.recommend : list, (i27 & 128) != 0 ? episodeEntity.removed : i8, (i27 & 256) != 0 ? episodeEntity.unlock_cost : i9, (i27 & 512) != 0 ? episodeEntity.original_unlock_cost : i10, (i27 & 1024) != 0 ? episodeEntity.video_id : str, (i27 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? episodeEntity.duration : j, (i27 & 4096) != 0 ? episodeEntity.isRealServiceData : z, (i27 & 8192) != 0 ? episodeEntity.isFirstLoad : z2, (i27 & 16384) != 0 ? episodeEntity.status : i11, (i27 & 32768) != 0 ? episodeEntity.isComplete : z3, (i27 & 65536) != 0 ? episodeEntity.is_wait_free_unlock : i12, (i27 & 131072) != 0 ? episodeEntity.todayFirstVipFreeAdvUnlock : i13, (i27 & 262144) != 0 ? episodeEntity.isVipFreeAdvUnlock : i14, (i27 & 524288) != 0 ? episodeEntity.is_adv_unlock : i15, (i27 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? episodeEntity.discountOff : i16, (i27 & 2097152) != 0 ? episodeEntity.preLoad : list2, (i27 & 4194304) != 0 ? episodeEntity.watch_coupon_status : i17, (i27 & 8388608) != 0 ? episodeEntity.account_bind_unlock : i18, (i27 & 16777216) != 0 ? episodeEntity.watch_coupon_hasShowed : z4, (i27 & 33554432) != 0 ? episodeEntity.adPobBean : advertPopBean, (i27 & 67108864) != 0 ? episodeEntity.hasShowedADPob : z5, (i27 & 134217728) != 0 ? episodeEntity.limit_free_status : i19, (i27 & 268435456) != 0 ? episodeEntity.rent_expire_hours : i20, (i27 & 536870912) != 0 ? episodeEntity.rent_status : i21, (i27 & 1073741824) != 0 ? episodeEntity.vip_status : i22, (i27 & Integer.MIN_VALUE) != 0 ? episodeEntity.lottery_prop : lotteryChapterProp, (i28 & 1) != 0 ? episodeEntity.account : account, (i28 & 2) != 0 ? episodeEntity.ads_free_left_times : i23, (i28 & 4) != 0 ? episodeEntity.waitFreeLocalTime : j2, (i28 & 8) != 0 ? episodeEntity.isHandWaitFreeUnlock : z6, (i28 & 16) != 0 ? episodeEntity.previewTimeSec : i24, (i28 & 32) != 0 ? episodeEntity.thumbnail_url : str2, (i28 & 64) != 0 ? episodeEntity.showPreRoll : z7, (i28 & 128) != 0 ? episodeEntity.midRollUrl : str3, (i28 & 256) != 0 ? episodeEntity.vtt_lang : list3, (i28 & 512) != 0 ? episodeEntity.subtitleLanguage : str4, (i28 & 1024) != 0 ? episodeEntity.vib : vibEntity, (i28 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? episodeEntity.hdExperienceStatus : i25, (i28 & 4096) != 0 ? episodeEntity.ad_free_status : num, (i28 & 8192) != 0 ? episodeEntity.uac_privilege : i26);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getOriginal_unlock_cost() {
        return this.original_unlock_cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVideo_id() {
        return this.video_id;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsRealServiceData() {
        return this.isRealServiceData;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsFirstLoad() {
        return this.isFirstLoad;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getIs_wait_free_unlock() {
        return this.is_wait_free_unlock;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getTodayFirstVipFreeAdvUnlock() {
        return this.todayFirstVipFreeAdvUnlock;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getIsVipFreeAdvUnlock() {
        return this.isVipFreeAdvUnlock;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getIs_adv_unlock() {
        return this.is_adv_unlock;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getDiscountOff() {
        return this.discountOff;
    }

    @NotNull
    public final List<Preload> component22() {
        return this.preLoad;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getWatch_coupon_status() {
        return this.watch_coupon_status;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getAccount_bind_unlock() {
        return this.account_bind_unlock;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getWatch_coupon_hasShowed() {
        return this.watch_coupon_hasShowed;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final AdvertPopBean getAdPobBean() {
        return this.adPobBean;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getHasShowedADPob() {
        return this.hasShowedADPob;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getLimit_free_status() {
        return this.limit_free_status;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getRent_expire_hours() {
        return this.rent_expire_hours;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCost_coins() {
        return this.cost_coins;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getRent_status() {
        return this.rent_status;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getVip_status() {
        return this.vip_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final LotteryChapterProp getLottery_prop() {
        return this.lottery_prop;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getAds_free_left_times() {
        return this.ads_free_left_times;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final long getWaitFreeLocalTime() {
        return this.waitFreeLocalTime;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getIsHandWaitFreeUnlock() {
        return this.isHandWaitFreeUnlock;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getPreviewTimeSec() {
        return this.previewTimeSec;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final boolean getShowPreRoll() {
        return this.showPreRoll;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIs_auto() {
        return this.is_auto;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getMidRollUrl() {
        return this.midRollUrl;
    }

    @Nullable
    public final List<String> component41() {
        return this.vtt_lang;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getSubtitleLanguage() {
        return this.subtitleLanguage;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final VibEntity getVib() {
        return this.vib;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final int getHdExperienceStatus() {
        return this.hdExperienceStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Integer getAd_free_status() {
        return this.ad_free_status;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final int getUac_privilege() {
        return this.uac_privilege;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIs_auto_pay() {
        return this.is_auto_pay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIs_go_store() {
        return this.is_go_store;
    }

    @NotNull
    public final List<Recommend> component7() {
        return this.recommend;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRemoved() {
        return this.removed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUnlock_cost() {
        return this.unlock_cost;
    }

    @NotNull
    public final HistoryBookEntity convertHistoryDataBase(int index, @NotNull String book_title, @NotNull String book_pic, int chapTotal) {
        book_title.getClass();
        book_pic.getClass();
        HistoryBookEntity historyBookEntity = new HistoryBookEntity();
        HistoryRepository companion = HistoryRepository.INSTANCE.getInstance();
        String book_id = getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        historyBookEntity.setKey(companion.getKey(book_id));
        historyBookEntity.setTBookId(getT_book_id());
        historyBookEntity.setBookId(getBook_id());
        historyBookEntity.setBookType(getBook_type());
        historyBookEntity.setUserId(String.valueOf(xxa.a.z()));
        historyBookEntity.setBookTitle(book_title);
        historyBookEntity.setBookPic(book_pic);
        historyBookEntity.setReadProgress(index);
        historyBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        historyBookEntity.setChapterIndex(String.valueOf(getSerial_number()));
        historyBookEntity.setChapterCount(chapTotal);
        historyBookEntity.setIsCollect(getIs_collect() == 1);
        return historyBookEntity;
    }

    @NotNull
    public final EpisodeEntity copy(int coins, int bonus, int cost_coins, int is_auto, int is_auto_pay, int is_go_store, @NotNull List<Recommend> recommend, int removed, int unlock_cost, int original_unlock_cost, @NotNull String video_id, long duration, boolean isRealServiceData, boolean isFirstLoad, int status, boolean isComplete, int is_wait_free_unlock, int todayFirstVipFreeAdvUnlock, int isVipFreeAdvUnlock, int is_adv_unlock, int discountOff, @NotNull List<Preload> preLoad, int watch_coupon_status, int account_bind_unlock, boolean watch_coupon_hasShowed, @Nullable AdvertPopBean adPobBean, boolean hasShowedADPob, int limit_free_status, int rent_expire_hours, int rent_status, int vip_status, @Nullable LotteryChapterProp lottery_prop, @Nullable Account account, int ads_free_left_times, long waitFreeLocalTime, boolean isHandWaitFreeUnlock, int previewTimeSec, @Nullable String thumbnail_url, boolean showPreRoll, @Nullable String midRollUrl, @Nullable List<String> vtt_lang, @Nullable String subtitleLanguage, @Nullable VibEntity vib, int hdExperienceStatus, @Nullable Integer ad_free_status, int uac_privilege) {
        recommend.getClass();
        video_id.getClass();
        preLoad.getClass();
        return new EpisodeEntity(coins, bonus, cost_coins, is_auto, is_auto_pay, is_go_store, recommend, removed, unlock_cost, original_unlock_cost, video_id, duration, isRealServiceData, isFirstLoad, status, isComplete, is_wait_free_unlock, todayFirstVipFreeAdvUnlock, isVipFreeAdvUnlock, is_adv_unlock, discountOff, preLoad, watch_coupon_status, account_bind_unlock, watch_coupon_hasShowed, adPobBean, hasShowedADPob, limit_free_status, rent_expire_hours, rent_status, vip_status, lottery_prop, account, ads_free_left_times, waitFreeLocalTime, isHandWaitFreeUnlock, previewTimeSec, thumbnail_url, showPreRoll, midRollUrl, vtt_lang, subtitleLanguage, vib, hdExperienceStatus, ad_free_status, uac_privilege);
    }

    @NotNull
    public final EpisodeEntity copyEntity() {
        BaseEpisodeEntity baseEpisodeEntityCopyEntity = copyEntity(copy$default(this, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null));
        baseEpisodeEntityCopyEntity.getClass();
        return (EpisodeEntity) baseEpisodeEntityCopyEntity;
    }

    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        }
        return (o instanceof EpisodeEntity) && Intrinsics.b(getChapter_id(), ((EpisodeEntity) o).getChapter_id());
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getAccount_bind_unlock() {
        return this.account_bind_unlock;
    }

    @Nullable
    public final AdvertPopBean getAdPobBean() {
        return this.adPobBean;
    }

    @Nullable
    public final Integer getAd_free_status() {
        return this.ad_free_status;
    }

    public final int getAds_free_left_times() {
        return this.ads_free_left_times;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCost_coins() {
        return this.cost_coins;
    }

    public final int getDiscountOff() {
        return this.discountOff;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getHasShowedADPob() {
        return this.hasShowedADPob;
    }

    public final int getHdExperienceStatus() {
        return this.hdExperienceStatus;
    }

    public final int getLimit_free_status() {
        return this.limit_free_status;
    }

    @Nullable
    public final LotteryChapterProp getLottery_prop() {
        return this.lottery_prop;
    }

    @Nullable
    public final String getMidRollUrl() {
        return this.midRollUrl;
    }

    public final int getOriginal_unlock_cost() {
        return this.original_unlock_cost;
    }

    @NotNull
    public final List<Preload> getPreLoad() {
        return this.preLoad;
    }

    public final int getPreviewTimeSec() {
        return this.previewTimeSec;
    }

    @NotNull
    public final List<Recommend> getRecommend() {
        return this.recommend;
    }

    public final int getRemoved() {
        return this.removed;
    }

    public final int getRent_expire_hours() {
        return this.rent_expire_hours;
    }

    public final int getRent_status() {
        return this.rent_status;
    }

    public final boolean getShowPreRoll() {
        return this.showPreRoll;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSubtitleLanguage() {
        return this.subtitleLanguage;
    }

    @Nullable
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    public final int getTodayFirstVipFreeAdvUnlock() {
        return this.todayFirstVipFreeAdvUnlock;
    }

    public final int getUac_privilege() {
        return this.uac_privilege;
    }

    public final int getUnlock_cost() {
        return this.unlock_cost;
    }

    @Nullable
    public final VibEntity getVib() {
        return this.vib;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    public final int getVip_status() {
        return this.vip_status;
    }

    @Nullable
    public final List<String> getVtt_lang() {
        return this.vtt_lang;
    }

    public final long getWaitFreeLocalTime() {
        return this.waitFreeLocalTime;
    }

    public final boolean getWatch_coupon_hasShowed() {
        return this.watch_coupon_hasShowed;
    }

    public final int getWatch_coupon_status() {
        return this.watch_coupon_status;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.account_bind_unlock, ij6.d(this.watch_coupon_status, dv9.a(ij6.d(this.discountOff, ij6.d(this.is_adv_unlock, ij6.d(this.isVipFreeAdvUnlock, ij6.d(this.todayFirstVipFreeAdvUnlock, ij6.d(this.is_wait_free_unlock, qub.a(ij6.d(this.status, qub.a(qub.a(y02.c(y02.d(ij6.d(this.original_unlock_cost, ij6.d(this.unlock_cost, ij6.d(this.removed, dv9.a(ij6.d(this.is_go_store, ij6.d(this.is_auto_pay, ij6.d(this.is_auto, ij6.d(this.cost_coins, ij6.d(this.bonus, Integer.hashCode(this.coins) * 31, 31), 31), 31), 31), 31), 31, this.recommend), 31), 31), 31), 31, this.video_id), 31, this.duration), 31, this.isRealServiceData), 31, this.isFirstLoad), 31), 31, this.isComplete), 31), 31), 31), 31), 31), 31, this.preLoad), 31), 31), 31, this.watch_coupon_hasShowed);
        AdvertPopBean advertPopBean = this.adPobBean;
        int iD = ij6.d(this.vip_status, ij6.d(this.rent_status, ij6.d(this.rent_expire_hours, ij6.d(this.limit_free_status, qub.a((iA + (advertPopBean == null ? 0 : advertPopBean.hashCode())) * 31, 31, this.hasShowedADPob), 31), 31), 31), 31);
        LotteryChapterProp lotteryChapterProp = this.lottery_prop;
        int iHashCode = (iD + (lotteryChapterProp == null ? 0 : lotteryChapterProp.hashCode())) * 31;
        Account account = this.account;
        int iD2 = ij6.d(this.previewTimeSec, qub.a(y02.c(ij6.d(this.ads_free_left_times, (iHashCode + (account == null ? 0 : account.hashCode())) * 31, 31), 31, this.waitFreeLocalTime), 31, this.isHandWaitFreeUnlock), 31);
        String str = this.thumbnail_url;
        int iA2 = qub.a((iD2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.showPreRoll);
        String str2 = this.midRollUrl;
        int iHashCode2 = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.vtt_lang;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.subtitleLanguage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VibEntity vibEntity = this.vib;
        int iD3 = ij6.d(this.hdExperienceStatus, (iHashCode4 + (vibEntity == null ? 0 : vibEntity.hashCode())) * 31, 31);
        Integer num = this.ad_free_status;
        return Integer.hashCode(this.uac_privilege) + ((iD3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final boolean isFirstLoad() {
        return this.isFirstLoad;
    }

    public final boolean isHandWaitFreeUnlock() {
        return this.isHandWaitFreeUnlock;
    }

    public final boolean isRealServiceData() {
        return this.isRealServiceData;
    }

    public final int isVipFreeAdvUnlock() {
        return this.isVipFreeAdvUnlock;
    }

    public final int is_adv_unlock() {
        return this.is_adv_unlock;
    }

    public final int is_auto() {
        return this.is_auto;
    }

    public final int is_auto_pay() {
        return this.is_auto_pay;
    }

    public final int is_go_store() {
        return this.is_go_store;
    }

    public final int is_wait_free_unlock() {
        return this.is_wait_free_unlock;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAccount_bind_unlock(int i2) {
        this.account_bind_unlock = i2;
    }

    public final void setAdPobBean(@Nullable AdvertPopBean advertPopBean) {
        this.adPobBean = advertPopBean;
    }

    public final void setAds_free_left_times(int i2) {
        this.ads_free_left_times = i2;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }

    public final void setCost_coins(int i2) {
        this.cost_coins = i2;
    }

    public final void setDiscountOff(int i2) {
        this.discountOff = i2;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setFirstLoad(boolean z) {
        this.isFirstLoad = z;
    }

    public final void setHandWaitFreeUnlock(boolean z) {
        this.isHandWaitFreeUnlock = z;
    }

    public final void setHasShowedADPob(boolean z) {
        this.hasShowedADPob = z;
    }

    public final void setHdExperienceStatus(int i2) {
        this.hdExperienceStatus = i2;
    }

    public final void setLimit_free_status(int i2) {
        this.limit_free_status = i2;
    }

    public final void setLottery_prop(@Nullable LotteryChapterProp lotteryChapterProp) {
        this.lottery_prop = lotteryChapterProp;
    }

    public final void setMidRollUrl(@Nullable String str) {
        this.midRollUrl = str;
    }

    public final void setOriginal_unlock_cost(int i2) {
        this.original_unlock_cost = i2;
    }

    public final void setPreLoad(@NotNull List<Preload> list) {
        list.getClass();
        this.preLoad = list;
    }

    public final void setPreviewTimeSec(int i2) {
        this.previewTimeSec = i2;
    }

    public final void setRealServiceData(boolean z) {
        this.isRealServiceData = z;
    }

    public final void setRecommend(@NotNull List<Recommend> list) {
        list.getClass();
        this.recommend = list;
    }

    public final void setRemoved(int i2) {
        this.removed = i2;
    }

    public final void setRent_expire_hours(int i2) {
        this.rent_expire_hours = i2;
    }

    public final void setRent_status(int i2) {
        this.rent_status = i2;
    }

    public final void setShowPreRoll(boolean z) {
        this.showPreRoll = z;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setSubtitleLanguage(@Nullable String str) {
        this.subtitleLanguage = str;
    }

    public final void setThumbnail_url(@Nullable String str) {
        this.thumbnail_url = str;
    }

    public final void setTodayFirstVipFreeAdvUnlock(int i2) {
        this.todayFirstVipFreeAdvUnlock = i2;
    }

    public final void setUnlock_cost(int i2) {
        this.unlock_cost = i2;
    }

    public final void setVib(@Nullable VibEntity vibEntity) {
        this.vib = vibEntity;
    }

    public final void setVideo_id(@NotNull String str) {
        str.getClass();
        this.video_id = str;
    }

    public final void setVipFreeAdvUnlock(int i2) {
        this.isVipFreeAdvUnlock = i2;
    }

    public final void setVip_status(int i2) {
        this.vip_status = i2;
    }

    public final void setVtt_lang(@Nullable List<String> list) {
        this.vtt_lang = list;
    }

    public final void setWaitFreeLocalTime(long j) {
        this.waitFreeLocalTime = j;
    }

    public final void setWatch_coupon_hasShowed(boolean z) {
        this.watch_coupon_hasShowed = z;
    }

    public final void setWatch_coupon_status(int i2) {
        this.watch_coupon_status = i2;
    }

    public final void set_adv_unlock(int i2) {
        this.is_adv_unlock = i2;
    }

    public final void set_auto(int i2) {
        this.is_auto = i2;
    }

    public final void set_auto_pay(int i2) {
        this.is_auto_pay = i2;
    }

    public final void set_go_store(int i2) {
        this.is_go_store = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.coins;
        int i3 = this.is_auto;
        String video_pic = getVideo_pic();
        String chapter_id = getChapter_id();
        int is_lock = getIs_lock();
        int i4 = this.is_auto;
        int i5 = this.vip_status;
        String play_info = getPlay_info();
        int serial_number = getSerial_number();
        int unlockOptimize = getUnlockOptimize();
        StringBuilder sbM = jl5.m(i2, i3, "coins=", ",is_auto=", ",video_pic=");
        dv9.x(sbM, video_pic, ",chapter_id=", chapter_id, ",is_lock=");
        dv9.r(is_lock, i4, ",is_auto=", ",vip_status=", sbM);
        y02.p(i5, ",play_info=", play_info, "serial_number=", sbM);
        return js1.h(serial_number, unlockOptimize, ",unlockOptimize=", " ", sbM);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeEntity(int i2, int i3, int i4, int i5, int i6, int i7, @NotNull List<Recommend> list, int i8, int i9, int i10, @NotNull String str, long j, boolean z, boolean z2, int i11, boolean z3, int i12, int i13, int i14, int i15, int i16, @NotNull List<Preload> list2, int i17, int i18, boolean z4, @Nullable AdvertPopBean advertPopBean, boolean z5, int i19, int i20, int i21, int i22, @Nullable LotteryChapterProp lotteryChapterProp, @Nullable Account account, int i23, long j2, boolean z6, int i24, @Nullable String str2, boolean z7, @Nullable String str3, @Nullable List<String> list3, @Nullable String str4, @Nullable VibEntity vibEntity, int i25, @Nullable Integer num, int i26) {
        super(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, false, 0, 0L, null, false, 0, 0.0f, 0, null, false, 0, 0, null, null, null, -1, 3, null);
        list.getClass();
        str.getClass();
        list2.getClass();
        this.coins = i2;
        this.bonus = i3;
        this.cost_coins = i4;
        this.is_auto = i5;
        this.is_auto_pay = i6;
        this.is_go_store = i7;
        this.recommend = list;
        this.removed = i8;
        this.unlock_cost = i9;
        this.original_unlock_cost = i10;
        this.video_id = str;
        this.duration = j;
        this.isRealServiceData = z;
        this.isFirstLoad = z2;
        this.status = i11;
        this.isComplete = z3;
        this.is_wait_free_unlock = i12;
        this.todayFirstVipFreeAdvUnlock = i13;
        this.isVipFreeAdvUnlock = i14;
        this.is_adv_unlock = i15;
        this.discountOff = i16;
        this.preLoad = list2;
        this.watch_coupon_status = i17;
        this.account_bind_unlock = i18;
        this.watch_coupon_hasShowed = z4;
        this.adPobBean = advertPopBean;
        this.hasShowedADPob = z5;
        this.limit_free_status = i19;
        this.rent_expire_hours = i20;
        this.rent_status = i21;
        this.vip_status = i22;
        this.lottery_prop = lotteryChapterProp;
        this.account = account;
        this.ads_free_left_times = i23;
        this.waitFreeLocalTime = j2;
        this.isHandWaitFreeUnlock = z6;
        this.previewTimeSec = i24;
        this.thumbnail_url = str2;
        this.showPreRoll = z7;
        this.midRollUrl = str3;
        this.vtt_lang = list3;
        this.subtitleLanguage = str4;
        this.vib = vibEntity;
        this.hdExperienceStatus = i25;
        this.ad_free_status = num;
        this.uac_privilege = i26;
        setBook_type(1);
    }

    public EpisodeEntity() {
        this(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
    }
}
