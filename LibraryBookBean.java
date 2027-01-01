package com.newleaf.app.android.victor.library.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.Expose;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CountDownEntity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jn4;
import defpackage.mq5;
import defpackage.qub;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u009b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u001e\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u001e\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b,\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010+J\u0011\u0010/\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0012¢\u0006\u0004\b6\u00105J\u0015\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b:\u0010+J\u0012\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b;\u0010+J\u0012\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b<\u0010+J\u0010\u0010=\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b=\u00102J\u0012\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b>\u0010+J\u0010\u0010?\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b?\u00102J\u0010\u0010@\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b@\u00102J\u0010\u0010A\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bA\u00102J\u0010\u0010B\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bB\u00102J\u0012\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bC\u0010+J\u0010\u0010D\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bD\u00102J\u0010\u0010E\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bE\u00102J\u0010\u0010F\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bF\u00102J\u0010\u0010G\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bG\u00105J\u0010\u0010H\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bH\u00102J\u0010\u0010I\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bI\u00105J\u0010\u0010J\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bJ\u00102J\u0010\u0010K\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bK\u00102J\u0010\u0010L\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bL\u00102J\u0012\u0010M\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bM\u00100J\u0012\u0010N\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bP\u0010+J\u0010\u0010Q\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bS\u0010RJ\u0018\u0010T\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bV\u0010+J\u0010\u0010W\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bW\u0010RJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bX\u0010+J\u0010\u0010Y\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bY\u00105JÌ\u0002\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010%\u001a\u00020\u001e2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010'\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\\\u0010+J\u0010\u0010]\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b]\u00102J\u001a\u0010`\u001a\u00020\u00122\b\u0010_\u001a\u0004\u0018\u00010^HÖ\u0003¢\u0006\u0004\b`\u0010aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010b\u001a\u0004\bc\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010b\u001a\u0004\bd\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010b\u001a\u0004\be\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010f\u001a\u0004\bg\u00102R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010b\u001a\u0004\bh\u0010+R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010f\u001a\u0004\bi\u00102R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010f\u001a\u0004\bj\u00102R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010f\u001a\u0004\bk\u00102R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010f\u001a\u0004\bl\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010b\u001a\u0004\bm\u0010+R\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010f\u001a\u0004\bn\u00102R\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010f\u001a\u0004\bo\u00102R\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010f\u001a\u0004\b\u0011\u00102R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010p\u001a\u0004\bq\u00105R\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010f\u001a\u0004\br\u00102R\"\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010p\u001a\u0004\b\u0015\u00105\"\u0004\bs\u00109R\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010f\u001a\u0004\b\u0016\u00102\"\u0004\bt\u0010uR\"\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010f\u001a\u0004\b\u0017\u00102\"\u0004\bv\u0010uR\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010f\u001a\u0004\bw\u00102\"\u0004\bx\u0010uR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010y\u001a\u0004\bz\u00100\"\u0004\b{\u0010|R%\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b\u001c\u0010}\u001a\u0004\b~\u0010O\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\r\n\u0004\b\u001d\u0010b\u001a\u0005\b\u0081\u0001\u0010+R\u0019\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010RR\u0019\u0010 \u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b \u0010\u0082\u0001\u001a\u0005\b\u0084\u0001\u0010RR!\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0006¢\u0006\u000e\n\u0005\b#\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010UR\u001a\u0010$\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\r\n\u0004\b$\u0010b\u001a\u0005\b\u0087\u0001\u0010+R\u0019\u0010%\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b%\u0010\u0082\u0001\u001a\u0005\b\u0088\u0001\u0010RR\u001a\u0010&\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\r\n\u0004\b&\u0010b\u001a\u0005\b\u0089\u0001\u0010+R\u0018\u0010'\u001a\u00020\u00128\u0006¢\u0006\r\n\u0004\b'\u0010p\u001a\u0005\b\u008a\u0001\u00105R+\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;", "Lcom/newleaf/app/android/victor/database/CountDownEntity;", "Ljn4;", "", "book_id", "book_title", "book_pic", "", "chapter_count", "read_chapter_id", "read_episode", "read_sec", "read_progress", "book_type", "t_book_id", "duration", "last_view", "is_preview", "", "have_trailer", "online_count_down", "isCheck", "is_recommend", "is_collect", "display_type", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "book_mark", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "start_play", "report", "", "read_count", "score", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "tag_list", "special_desc", "online_at", "schedule_text", "has_watched", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIILjava/lang/String;IIIZIZIIILcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Lcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;JJLjava/util/List;Ljava/lang/String;JLjava/lang/String;Z)V", "bookCoverUrl", "()Ljava/lang/String;", "bookTitle", "bookTag", "bookPlayCount", "bookMarkInfo", "()Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "bookCurrentEpisode", "()I", "bookTotalEpisode", "loadCoverWithArgb8888", "()Z", "isCollect", "", "setCollect", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component22", "component23", "()J", "component24", "component25", "()Ljava/util/List;", "component26", "component27", "component28", "component29", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIILjava/lang/String;IIIZIZIIILcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Lcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;JJLjava/util/List;Ljava/lang/String;JLjava/lang/String;Z)Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "getBook_title", "getBook_pic", "I", "getChapter_count", "getRead_chapter_id", "getRead_episode", "getRead_sec", "getRead_progress", "getBook_type", "getT_book_id", "getDuration", "getLast_view", "Z", "getHave_trailer", "getOnline_count_down", "setCheck", "set_recommend", "(I)V", "set_collect", "getDisplay_type", "setDisplay_type", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "getBook_mark", "setBook_mark", "(Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;)V", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getReport", "J", "getRead_count", "getScore", "Ljava/util/List;", "getTag_list", "getSpecial_desc", "getOnline_at", "getSchedule_text", "getHas_watched", "startPlayPosition", "Ljava/lang/Long;", "getStartPlayPosition", "()Ljava/lang/Long;", "setStartPlayPosition", "(Ljava/lang/Long;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LibraryBookBean extends CountDownEntity implements jn4 {

    @NotNull
    private final String book_id;

    @Nullable
    private BookMarkInfo book_mark;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private final int chapter_count;
    private int display_type;
    private final int duration;
    private final boolean has_watched;
    private final boolean have_trailer;
    private boolean isCheck;
    private int is_collect;
    private final int is_preview;
    private int is_recommend;
    private final int last_view;
    private final long online_at;
    private final int online_count_down;

    @Nullable
    private final String read_chapter_id;
    private final long read_count;
    private final int read_episode;
    private final int read_progress;
    private final int read_sec;

    @Nullable
    private final String report;

    @Nullable
    private final String schedule_text;
    private final long score;

    @Nullable
    private final String special_desc;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private Long startPlayPosition;

    @Nullable
    private StartPlay start_play;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final List<TagBean> tag_list;

    public /* synthetic */ LibraryBookBean(String str, String str2, String str3, int i2, String str4, int i3, int i4, int i5, int i6, String str5, int i7, int i8, int i9, boolean z, int i10, boolean z2, int i11, int i12, int i13, BookMarkInfo bookMarkInfo, StartPlay startPlay, String str6, long j, long j2, List list, String str7, long j3, String str8, boolean z3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, str4, i3, i4, i5, i6, str5, i7, i8, (i14 & 4096) != 0 ? 0 : i9, z, i10, z2, i11, i12, i13, (524288 & i14) != 0 ? null : bookMarkInfo, startPlay, (2097152 & i14) != 0 ? "" : str6, j, (8388608 & i14) != 0 ? 0L : j2, (16777216 & i14) != 0 ? null : list, (33554432 & i14) != 0 ? null : str7, (67108864 & i14) != 0 ? 0L : j3, (134217728 & i14) != 0 ? null : str8, (i14 & 268435456) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryBookBean copy$default(LibraryBookBean libraryBookBean, String str, String str2, String str3, int i2, String str4, int i3, int i4, int i5, int i6, String str5, int i7, int i8, int i9, boolean z, int i10, boolean z2, int i11, int i12, int i13, BookMarkInfo bookMarkInfo, StartPlay startPlay, String str6, long j, long j2, List list, String str7, long j3, String str8, boolean z3, int i14, Object obj) {
        String str9 = (i14 & 1) != 0 ? libraryBookBean.book_id : str;
        String str10 = (i14 & 2) != 0 ? libraryBookBean.book_title : str2;
        String str11 = (i14 & 4) != 0 ? libraryBookBean.book_pic : str3;
        int i15 = (i14 & 8) != 0 ? libraryBookBean.chapter_count : i2;
        String str12 = (i14 & 16) != 0 ? libraryBookBean.read_chapter_id : str4;
        int i16 = (i14 & 32) != 0 ? libraryBookBean.read_episode : i3;
        int i17 = (i14 & 64) != 0 ? libraryBookBean.read_sec : i4;
        int i18 = (i14 & 128) != 0 ? libraryBookBean.read_progress : i5;
        int i19 = (i14 & 256) != 0 ? libraryBookBean.book_type : i6;
        String str13 = (i14 & 512) != 0 ? libraryBookBean.t_book_id : str5;
        int i20 = (i14 & 1024) != 0 ? libraryBookBean.duration : i7;
        int i21 = (i14 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? libraryBookBean.last_view : i8;
        int i22 = (i14 & 4096) != 0 ? libraryBookBean.is_preview : i9;
        boolean z4 = (i14 & 8192) != 0 ? libraryBookBean.have_trailer : z;
        String str14 = str9;
        int i23 = (i14 & 16384) != 0 ? libraryBookBean.online_count_down : i10;
        return libraryBookBean.copy(str14, str10, str11, i15, str12, i16, i17, i18, i19, str13, i20, i21, i22, z4, i23, (i14 & 32768) != 0 ? libraryBookBean.isCheck : z2, (i14 & 65536) != 0 ? libraryBookBean.is_recommend : i11, (i14 & 131072) != 0 ? libraryBookBean.is_collect : i12, (i14 & 262144) != 0 ? libraryBookBean.display_type : i13, (i14 & 524288) != 0 ? libraryBookBean.book_mark : bookMarkInfo, (i14 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? libraryBookBean.start_play : startPlay, (i14 & 2097152) != 0 ? libraryBookBean.report : str6, (i14 & 4194304) != 0 ? libraryBookBean.read_count : j, (i14 & 8388608) != 0 ? libraryBookBean.score : j2, (i14 & 16777216) != 0 ? libraryBookBean.tag_list : list, (i14 & 33554432) != 0 ? libraryBookBean.special_desc : str7, (i14 & 67108864) != 0 ? libraryBookBean.online_at : j3, (i14 & 134217728) != 0 ? libraryBookBean.schedule_text : str8, (i14 & 268435456) != 0 ? libraryBookBean.has_watched : z3);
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
        return this.read_episode;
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
        String strR = mq5.R(this.read_count);
        strR.getClass();
        return strR;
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
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getLast_view() {
        return this.last_view;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getIs_preview() {
        return this.is_preview;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getOnline_count_down() {
        return this.online_count_down;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsCheck() {
        return this.isCheck;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getIs_recommend() {
        return this.is_recommend;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getDisplay_type() {
        return this.display_type;
    }

    @Nullable
    public final String component2() {
        return this.book_title;
    }

    @Nullable
    public final BookMarkInfo component20() {
        return this.book_mark;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final long getRead_count() {
        return this.read_count;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    @Nullable
    public final List<TagBean> component25() {
        return this.tag_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final long getOnline_at() {
        return this.online_at;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getSchedule_text() {
        return this.schedule_text;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getHas_watched() {
        return this.has_watched;
    }

    @Nullable
    public final String component3() {
        return this.book_pic;
    }

    public final int component4() {
        return this.chapter_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRead_chapter_id() {
        return this.read_chapter_id;
    }

    public final int component6() {
        return this.read_episode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRead_sec() {
        return this.read_sec;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRead_progress() {
        return this.read_progress;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final LibraryBookBean copy(@NotNull String book_id, @Nullable String book_title, @Nullable String book_pic, int chapter_count, @Nullable String read_chapter_id, int read_episode, int read_sec, int read_progress, int book_type, @Nullable String t_book_id, int duration, int last_view, int is_preview, boolean have_trailer, int online_count_down, boolean isCheck, int is_recommend, int is_collect, int display_type, @Nullable BookMarkInfo book_mark, @Nullable StartPlay start_play, @Nullable String report, long read_count, long score, @Nullable List<TagBean> tag_list, @Nullable String special_desc, long online_at, @Nullable String schedule_text, boolean has_watched) {
        book_id.getClass();
        return new LibraryBookBean(book_id, book_title, book_pic, chapter_count, read_chapter_id, read_episode, read_sec, read_progress, book_type, t_book_id, duration, last_view, is_preview, have_trailer, online_count_down, isCheck, is_recommend, is_collect, display_type, book_mark, start_play, report, read_count, score, tag_list, special_desc, online_at, schedule_text, has_watched);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryBookBean)) {
            return false;
        }
        LibraryBookBean libraryBookBean = (LibraryBookBean) other;
        return Intrinsics.b(this.book_id, libraryBookBean.book_id) && Intrinsics.b(this.book_title, libraryBookBean.book_title) && Intrinsics.b(this.book_pic, libraryBookBean.book_pic) && this.chapter_count == libraryBookBean.chapter_count && Intrinsics.b(this.read_chapter_id, libraryBookBean.read_chapter_id) && this.read_episode == libraryBookBean.read_episode && this.read_sec == libraryBookBean.read_sec && this.read_progress == libraryBookBean.read_progress && this.book_type == libraryBookBean.book_type && Intrinsics.b(this.t_book_id, libraryBookBean.t_book_id) && this.duration == libraryBookBean.duration && this.last_view == libraryBookBean.last_view && this.is_preview == libraryBookBean.is_preview && this.have_trailer == libraryBookBean.have_trailer && this.online_count_down == libraryBookBean.online_count_down && this.isCheck == libraryBookBean.isCheck && this.is_recommend == libraryBookBean.is_recommend && this.is_collect == libraryBookBean.is_collect && this.display_type == libraryBookBean.display_type && Intrinsics.b(this.book_mark, libraryBookBean.book_mark) && Intrinsics.b(this.start_play, libraryBookBean.start_play) && Intrinsics.b(this.report, libraryBookBean.report) && this.read_count == libraryBookBean.read_count && this.score == libraryBookBean.score && Intrinsics.b(this.tag_list, libraryBookBean.tag_list) && Intrinsics.b(this.special_desc, libraryBookBean.special_desc) && this.online_at == libraryBookBean.online_at && Intrinsics.b(this.schedule_text, libraryBookBean.schedule_text) && this.has_watched == libraryBookBean.has_watched;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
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
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    public final int getDisplay_type() {
        return this.display_type;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getHas_watched() {
        return this.has_watched;
    }

    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    public final int getLast_view() {
        return this.last_view;
    }

    public final long getOnline_at() {
        return this.online_at;
    }

    public final int getOnline_count_down() {
        return this.online_count_down;
    }

    @Nullable
    public final String getRead_chapter_id() {
        return this.read_chapter_id;
    }

    public final long getRead_count() {
        return this.read_count;
    }

    public final int getRead_episode() {
        return this.read_episode;
    }

    public final int getRead_progress() {
        return this.read_progress;
    }

    public final int getRead_sec() {
        return this.read_sec;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    @Nullable
    public final String getSchedule_text() {
        return this.schedule_text;
    }

    public final long getScore() {
        return this.score;
    }

    @Nullable
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    public final Long getStartPlayPosition() {
        return this.startPlayPosition;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<TagBean> getTag_list() {
        return this.tag_list;
    }

    public int hashCode() {
        int iHashCode = this.book_id.hashCode() * 31;
        String str = this.book_title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.book_pic;
        int iD = ij6.d(this.chapter_count, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.read_chapter_id;
        int iD2 = ij6.d(this.book_type, ij6.d(this.read_progress, ij6.d(this.read_sec, ij6.d(this.read_episode, (iD + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31), 31);
        String str4 = this.t_book_id;
        int iD3 = ij6.d(this.display_type, ij6.d(this.is_collect, ij6.d(this.is_recommend, qub.a(ij6.d(this.online_count_down, qub.a(ij6.d(this.is_preview, ij6.d(this.last_view, ij6.d(this.duration, (iD2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31), 31, this.have_trailer), 31), 31, this.isCheck), 31), 31), 31);
        BookMarkInfo bookMarkInfo = this.book_mark;
        int iHashCode3 = (iD3 + (bookMarkInfo == null ? 0 : bookMarkInfo.hashCode())) * 31;
        StartPlay startPlay = this.start_play;
        int iHashCode4 = (iHashCode3 + (startPlay == null ? 0 : startPlay.hashCode())) * 31;
        String str5 = this.report;
        int iC = y02.c(y02.c((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.read_count), 31, this.score);
        List<TagBean> list = this.tag_list;
        int iHashCode5 = (iC + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.special_desc;
        int iC2 = y02.c((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.online_at);
        String str7 = this.schedule_text;
        return Boolean.hashCode(this.has_watched) + ((iC2 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final boolean isCollect() {
        return this.is_collect == 1;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    public final int is_recommend() {
        return this.is_recommend;
    }

    @Override // defpackage.jn4
    public boolean loadCoverWithArgb8888() {
        return this.book_type == 3;
    }

    public final void setBook_mark(@Nullable BookMarkInfo bookMarkInfo) {
        this.book_mark = bookMarkInfo;
    }

    public final void setCheck(boolean z) {
        this.isCheck = z;
    }

    public final void setCollect(boolean isCollect) {
        this.is_collect = isCollect ? 1 : 0;
    }

    public final void setDisplay_type(int i2) {
        this.display_type = i2;
    }

    public final void setStartPlayPosition(@Nullable Long l) {
        this.startPlayPosition = l;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    public final void set_recommend(int i2) {
        this.is_recommend = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        int i2 = this.chapter_count;
        String str4 = this.read_chapter_id;
        int i3 = this.read_episode;
        int i4 = this.read_sec;
        int i5 = this.read_progress;
        int i6 = this.book_type;
        String str5 = this.t_book_id;
        int i7 = this.duration;
        int i8 = this.last_view;
        int i9 = this.is_preview;
        boolean z = this.have_trailer;
        int i10 = this.online_count_down;
        boolean z2 = this.isCheck;
        int i11 = this.is_recommend;
        int i12 = this.is_collect;
        int i13 = this.display_type;
        BookMarkInfo bookMarkInfo = this.book_mark;
        StartPlay startPlay = this.start_play;
        String str6 = this.report;
        long j = this.read_count;
        long j2 = this.score;
        List<TagBean> list = this.tag_list;
        String str7 = this.special_desc;
        long j3 = this.online_at;
        String str8 = this.schedule_text;
        boolean z3 = this.has_watched;
        StringBuilder sbO = dv9.o("LibraryBookBean(book_id=", str, ", book_title=", str2, ", book_pic=");
        yz0.l(i2, str3, ", chapter_count=", ", read_chapter_id=", sbO);
        yz0.l(i3, str4, ", read_episode=", ", read_sec=", sbO);
        dv9.r(i4, i5, ", read_progress=", ", book_type=", sbO);
        y02.p(i6, ", t_book_id=", str5, ", duration=", sbO);
        dv9.r(i7, i8, ", last_view=", ", is_preview=", sbO);
        sbO.append(i9);
        sbO.append(", have_trailer=");
        sbO.append(z);
        sbO.append(", online_count_down=");
        sbO.append(i10);
        sbO.append(", isCheck=");
        sbO.append(z2);
        sbO.append(", is_recommend=");
        dv9.r(i11, i12, ", is_collect=", ", display_type=", sbO);
        sbO.append(i13);
        sbO.append(", book_mark=");
        sbO.append(bookMarkInfo);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", report=");
        sbO.append(str6);
        sbO.append(", read_count=");
        sbO.append(j);
        ij6.y(sbO, j2, ", score=", ", tag_list=");
        sbO.append(list);
        sbO.append(", special_desc=");
        sbO.append(str7);
        sbO.append(", online_at=");
        qub.w(sbO, j3, ", schedule_text=", str8);
        sbO.append(", has_watched=");
        sbO.append(z3);
        sbO.append(")");
        return sbO.toString();
    }

    public LibraryBookBean(@NotNull String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, int i3, int i4, int i5, int i6, @Nullable String str5, int i7, int i8, int i9, boolean z, int i10, boolean z2, int i11, int i12, int i13, @Nullable BookMarkInfo bookMarkInfo, @Nullable StartPlay startPlay, @Nullable String str6, long j, long j2, @Nullable List<TagBean> list, @Nullable String str7, long j3, @Nullable String str8, boolean z3) {
        str.getClass();
        this.book_id = str;
        this.book_title = str2;
        this.book_pic = str3;
        this.chapter_count = i2;
        this.read_chapter_id = str4;
        this.read_episode = i3;
        this.read_sec = i4;
        this.read_progress = i5;
        this.book_type = i6;
        this.t_book_id = str5;
        this.duration = i7;
        this.last_view = i8;
        this.is_preview = i9;
        this.have_trailer = z;
        this.online_count_down = i10;
        this.isCheck = z2;
        this.is_recommend = i11;
        this.is_collect = i12;
        this.display_type = i13;
        this.book_mark = bookMarkInfo;
        this.start_play = startPlay;
        this.report = str6;
        this.read_count = j;
        this.score = j2;
        this.tag_list = list;
        this.special_desc = str7;
        this.online_at = j3;
        this.schedule_text = str8;
        this.has_watched = z3;
    }
}
