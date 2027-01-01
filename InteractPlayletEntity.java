package com.newleaf.app.android.victor.interackPlayer.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.Expose;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.player.bean.ActivityPop;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EarlyAccessDescBean;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.nn4;
import defpackage.qc4;
import defpackage.sp4;
import defpackage.v10;
import defpackage.xla;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001aH\u0016¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u001eJ\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u001eJ\u0017\u0010*\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u001eJ\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u001eJ\u0011\u00107\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b7\u0010\u000bJ\u0010\u00108\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b8\u0010\u000bJ\u0010\u00109\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b9\u0010\u001eJ\u0010\u0010:\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b:\u0010\u000bJ.\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b=\u0010\u000bJ\u0010\u0010>\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b>\u0010\u001eJ\u001a\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bB\u0010CR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010D\u001a\u0004\bE\u0010\u000b\"\u0004\bF\u0010GR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010H\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010(R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010D\u001a\u0004\bK\u0010\u000b\"\u0004\bL\u0010GR\"\u0010M\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010D\u001a\u0004\bN\u0010\u000b\"\u0004\bO\u0010GR\"\u0010P\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010D\u001a\u0004\bQ\u0010\u000b\"\u0004\bR\u0010GR\"\u0010S\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010D\u001a\u0004\bT\u0010\u000b\"\u0004\bU\u0010GR\"\u0010V\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010H\u001a\u0004\bW\u0010\u001e\"\u0004\bX\u0010(R\"\u0010Y\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010H\u001a\u0004\bY\u0010\u001e\"\u0004\bZ\u0010(R\"\u0010[\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010H\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010(R\"\u0010^\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010H\u001a\u0004\b_\u0010\u001e\"\u0004\b`\u0010(R$\u0010a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010D\u001a\u0004\bb\u0010\u000b\"\u0004\bc\u0010GR\"\u0010d\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010H\u001a\u0004\be\u0010\u001e\"\u0004\bf\u0010(R\"\u0010g\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010H\u001a\u0004\bh\u0010\u001e\"\u0004\bi\u0010(R$\u0010j\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010D\u001a\u0004\bk\u0010\u000b\"\u0004\bl\u0010GR$\u0010m\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010D\u001a\u0004\bn\u0010\u000b\"\u0004\bo\u0010GR$\u0010p\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010D\u001a\u0004\bq\u0010\u000b\"\u0004\br\u0010GR*\u0010s\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010\u0019\"\u0004\bv\u0010wR*\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010t\u001a\u0004\by\u0010\u0019\"\u0004\bz\u0010wR*\u0010{\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010t\u001a\u0004\b|\u0010\u0019\"\u0004\b}\u0010wR%\u0010~\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b~\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010-\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0083\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010H\u001a\u0005\b\u0084\u0001\u0010\u001e\"\u0005\b\u0085\u0001\u0010(R,\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R&\u0010\u008d\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010H\u001a\u0005\b\u008e\u0001\u0010\u001e\"\u0005\b\u008f\u0001\u0010(R)\u0010\u0090\u0001\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R \u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010t\u001a\u0005\b\u0097\u0001\u0010\u0019R\u001d\u0010\u0098\u0001\u001a\u00020\u00038\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010D\u001a\u0005\b\u0099\u0001\u0010\u000bR,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R&\u0010¡\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010H\u001a\u0005\b¢\u0001\u0010\u001e\"\u0005\b£\u0001\u0010(R\u001d\u0010¤\u0001\u001a\u00020\u00058\u0006X\u0086D¢\u0006\u000e\n\u0005\b¤\u0001\u0010H\u001a\u0005\b¥\u0001\u0010\u001eR*\u0010¦\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0005\b¨\u0001\u0010\u000f\"\u0006\b©\u0001\u0010ª\u0001R&\u0010«\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010H\u001a\u0005\b¬\u0001\u0010\u001e\"\u0005\b\u00ad\u0001\u0010(R&\u0010®\u0001\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010D\u001a\u0005\b¯\u0001\u0010\u000b\"\u0005\b°\u0001\u0010GR.\u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010t\u001a\u0005\b²\u0001\u0010\u0019\"\u0005\b³\u0001\u0010wR/\u0010µ\u0001\u001a\u000b\u0012\u0005\u0012\u00030´\u0001\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010t\u001a\u0005\b¶\u0001\u0010\u0019\"\u0005\b·\u0001\u0010wR*\u0010¸\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0005\bº\u0001\u0010\u0014\"\u0006\b»\u0001\u0010¼\u0001R\u001d\u0010½\u0001\u001a\u00020+8\u0006X\u0086D¢\u0006\u000e\n\u0005\b½\u0001\u0010\u007f\u001a\u0005\b¾\u0001\u0010-R'\u0010¿\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¿\u0001\u0010\u007f\u001a\u0005\bÀ\u0001\u0010-\"\u0006\bÁ\u0001\u0010\u0082\u0001R*\u0010Â\u0001\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u00104\"\u0006\bÅ\u0001\u0010Æ\u0001R,\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R)\u0010Î\u0001\u001a\u00020A8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010\u0091\u0001\u001a\u0006\bÎ\u0001\u0010\u0093\u0001\"\u0006\bÏ\u0001\u0010\u0095\u0001¨\u0006Ð\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lsp4;", "", "book_id", "", "adult_content_remind", "adult_content_remind_text", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPreloadUrl", "()Ljava/lang/String;", "getBookId", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "getCurBaseEpisodeEntity", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "getBookPic", "getBookTitle", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRankTag", "()Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getSpecialDesc", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "getTagList", "()Ljava/util/List;", "", "Lcom/newleaf/app/android/victor/player/bean/Cast;", "getICast", "getChapterCount", "()I", "getBookType", "Lnn4;", "getICatalogList", "isPreview", "getTBookId", "isCollect", "value", "", "setCollect", "(I)V", "getCollectCount", "setCollectCount", "", "getReadCount", "()J", "getHotCount", "Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "getSneakPeekDescription", "()Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKoreanRating", "()Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getSerialStatus", "getLatestEpisode", "getScheduleText", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "setBook_id", "(Ljava/lang/String;)V", "I", "getAdult_content_remind", "setAdult_content_remind", "getAdult_content_remind_text", "setAdult_content_remind_text", "t_book_id", "getT_book_id", "setT_book_id", "book_pic", "getBook_pic", "setBook_pic", "book_title", "getBook_title", "setBook_title", "chapter_count", "getChapter_count", "setChapter_count", "is_collect", "set_collect", "collect_count", "getCollect_count", "setCollect_count", "update_status", "getUpdate_status", "setUpdate_status", "update_time_text", "getUpdate_time_text", "setUpdate_time_text", "serial_status", "getSerial_status", "setSerial_status", "latest_episode", "getLatest_episode", "setLatest_episode", "schedule_text", "getSchedule_text", "setSchedule_text", "share_text", "getShare_text", "setShare_text", "book_share_url", "getBook_share_url", "setBook_share_url", "tag", "Ljava/util/List;", "getTag", "setTag", "(Ljava/util/List;)V", "tag_list", "getTag_list", "setTag_list", "theme", "getTheme", "setTheme", "lastCatalogUpdateTime", "J", "getLastCatalogUpdateTime", "setLastCatalogUpdateTime", "(J)V", "limit_free_status", "getLimit_free_status", "setLimit_free_status", "Lcom/newleaf/app/android/victor/bean/Preload;", "preLoad", "Lcom/newleaf/app/android/victor/bean/Preload;", "getPreLoad", "()Lcom/newleaf/app/android/victor/bean/Preload;", "setPreLoad", "(Lcom/newleaf/app/android/victor/bean/Preload;)V", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "hasShowFreeToast", "Z", "getHasShowFreeToast", "()Z", "setHasShowFreeToast", "(Z)V", "grade_tag", "getGrade_tag", "grade_content", "getGrade_content", "Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "blackFridayPop", "Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "getBlackFridayPop", "()Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "setBlackFridayPop", "(Lcom/newleaf/app/android/victor/player/bean/ActivityPop;)V", "vip_status", "getVip_status", "setVip_status", "book_type", "getBook_type", "curEpisodeEntity", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "getCurEpisodeEntity", "setCurEpisodeEntity", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;)V", "screen_mode", "getScreen_mode", "setScreen_mode", "special_desc", "getSpecial_desc", "setSpecial_desc", "cast", "getCast", "setCast", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogBean;", "catalogList", "getCatalogList", "setCatalogList", "rank_tag", "Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "getRank_tag", "setRank_tag", "(Lcom/newleaf/app/android/victor/hall/bean/RankTag;)V", "read_count", "getRead_count", "score", "getScore", "setScore", "korean_rating", "Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "getKorean_rating", "setKorean_rating", "(Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;)V", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "ai_tag", "Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "getAi_tag", "()Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "setAi_tag", "(Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;)V", "isInstanceEntity", "setInstanceEntity", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractPlayletEntity extends BaseBean implements sp4 {
    private int adult_content_remind;

    @NotNull
    private String adult_content_remind_text;

    @Nullable
    private AiContentTag ai_tag;

    @Nullable
    private ActivityPop blackFridayPop;

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @Nullable
    private String book_share_url;

    @NotNull
    private String book_title;
    private final int book_type;

    @Nullable
    private List<Cast> cast;

    @Nullable
    private List<InteractCatalogBean> catalogList;
    private int chapter_count;
    private int collect_count;

    @Nullable
    private InteractEntity curEpisodeEntity;

    @NotNull
    private final String grade_content;

    @NotNull
    private final List<String> grade_tag;
    private boolean hasShowFreeToast;

    @Expose(deserialize = false, serialize = false)
    private boolean isInstanceEntity;
    private int is_collect;

    @Nullable
    private KoreanRating korean_rating;
    private long lastCatalogUpdateTime;
    private int latest_episode;
    private int limit_free_status;

    @Nullable
    private Preload preLoad;

    @Nullable
    private RankTag rank_tag;
    private final long read_count;

    @Nullable
    private String schedule_text;
    private long score;
    private int screen_mode;
    private int serial_status;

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
    private List<TagBean> tag_list;

    @Nullable
    private List<String> theme;
    private int update_status;

    @Nullable
    private String update_time_text;
    private int vip_status;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public InteractPlayletEntity(@NotNull String str, int i2, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.book_id = str;
        this.adult_content_remind = i2;
        this.adult_content_remind_text = str2;
        this.t_book_id = "";
        this.book_pic = "";
        this.book_title = "";
        this.update_status = 1;
        this.update_time_text = "";
        this.schedule_text = "";
        this.share_text = "";
        this.book_share_url = "";
        this.tag = new ArrayList();
        this.tag_list = new ArrayList();
        this.theme = new ArrayList();
        this.grade_tag = new ArrayList();
        this.grade_content = "";
        this.book_type = 2;
        this.special_desc = "";
    }

    public static /* synthetic */ InteractPlayletEntity copy$default(InteractPlayletEntity interactPlayletEntity, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = interactPlayletEntity.book_id;
        }
        if ((i3 & 2) != 0) {
            i2 = interactPlayletEntity.adult_content_remind;
        }
        if ((i3 & 4) != 0) {
            str2 = interactPlayletEntity.adult_content_remind_text;
        }
        return interactPlayletEntity.copy(str, i2, str2);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
    }

    @NotNull
    public final InteractPlayletEntity copy(@NotNull String book_id, int adult_content_remind, @NotNull String adult_content_remind_text) {
        book_id.getClass();
        adult_content_remind_text.getClass();
        return new InteractPlayletEntity(book_id, adult_content_remind, adult_content_remind_text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractPlayletEntity)) {
            return false;
        }
        InteractPlayletEntity interactPlayletEntity = (InteractPlayletEntity) other;
        return Intrinsics.b(this.book_id, interactPlayletEntity.book_id) && this.adult_content_remind == interactPlayletEntity.adult_content_remind && Intrinsics.b(this.adult_content_remind_text, interactPlayletEntity.adult_content_remind_text);
    }

    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    @NotNull
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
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

    @Nullable
    public final String getBook_share_url() {
        return this.book_share_url;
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
    public final List<InteractCatalogBean> getCatalogList() {
        return this.catalogList;
    }

    /* JADX INFO: renamed from: getChapterCount, reason: from getter */
    public int getChapter_count() {
        return this.chapter_count;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Override // defpackage.sp4
    /* JADX INFO: renamed from: getCollectCount, reason: from getter */
    public int getCollect_count() {
        return this.collect_count;
    }

    public final int getCollect_count() {
        return this.collect_count;
    }

    @Nullable
    public final InteractEntity getCurEpisodeEntity() {
        return this.curEpisodeEntity;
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
        List<InteractCatalogBean> list = this.catalogList;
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

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getScheduleText, reason: from getter */
    public String getSchedule_text() {
        return this.schedule_text;
    }

    @Nullable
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

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    @Nullable
    public EarlyAccessDescBean getSneakPeekDescription() {
        return null;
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
    public List<TagBean> getTagList() {
        return this.tag_list;
    }

    @Nullable
    public final List<TagBean> getTag_list() {
        return this.tag_list;
    }

    @Nullable
    public final List<String> getTheme() {
        return this.theme;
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

    public int hashCode() {
        return this.adult_content_remind_text.hashCode() + ij6.d(this.adult_content_remind, this.book_id.hashCode() * 31, 31);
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

    public int isPreview() {
        return 0;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final void setAdult_content_remind(int i2) {
        this.adult_content_remind = i2;
    }

    public final void setAdult_content_remind_text(@NotNull String str) {
        str.getClass();
        this.adult_content_remind_text = str;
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

    public final void setBook_share_url(@Nullable String str) {
        this.book_share_url = str;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setCast(@Nullable List<Cast> list) {
        this.cast = list;
    }

    public final void setCatalogList(@Nullable List<InteractCatalogBean> list) {
        this.catalogList = list;
    }

    public final void setChapter_count(int i2) {
        this.chapter_count = i2;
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

    public final void setCurEpisodeEntity(@Nullable InteractEntity interactEntity) {
        this.curEpisodeEntity = interactEntity;
    }

    public final void setHasShowFreeToast(boolean z) {
        this.hasShowFreeToast = z;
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

    public final void setLatest_episode(int i2) {
        this.latest_episode = i2;
    }

    public final void setLimit_free_status(int i2) {
        this.limit_free_status = i2;
    }

    public final void setPreLoad(@Nullable Preload preload) {
        this.preLoad = preload;
    }

    public final void setRank_tag(@Nullable RankTag rankTag) {
        this.rank_tag = rankTag;
    }

    public final void setSchedule_text(@Nullable String str) {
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

    public final void setTag_list(@Nullable List<TagBean> list) {
        this.tag_list = list;
    }

    public final void setTheme(@Nullable List<String> list) {
        this.theme = list;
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

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.adult_content_remind;
        return dv9.l(v10.l(i2, "InteractPlayletEntity(book_id=", str, ", adult_content_remind=", ", adult_content_remind_text="), this.adult_content_remind_text, ")");
    }

    @Override // defpackage.sp4
    @Nullable
    /* JADX INFO: renamed from: getCurBaseEpisodeEntity, reason: from getter */
    public InteractEntity getCurEpisodeEntity() {
        return this.curEpisodeEntity;
    }

    public /* synthetic */ InteractPlayletEntity(String str, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2);
    }
}
