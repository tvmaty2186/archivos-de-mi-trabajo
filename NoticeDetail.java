package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b9\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b@\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BÉ\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010#\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010!\u0012\u0006\u0010'\u001a\u00020\u0005\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b0\u0010,J\u0011\u00101\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020\u0003H\u0016¢\u0006\u0004\b2\u0010,J\u0011\u00103\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b3\u0010,J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\b\u0010,J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010.J\u0012\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b5\u0010,J\u0010\u00106\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b6\u0010.J\u0010\u00107\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b7\u0010.J\u0012\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b8\u0010,J\u0012\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b9\u0010,J\u0012\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b:\u0010,J\u0012\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b;\u0010,J\u0010\u0010<\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b<\u0010.J\u0010\u0010=\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b=\u0010.J\u0012\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b>\u0010,J\u0010\u0010?\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b?\u0010.J\u0012\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b@\u0010,J\u0012\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bA\u0010,J\u0010\u0010B\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bB\u0010.J\u0010\u0010C\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bC\u0010.J\u0012\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bD\u0010,J\u0010\u0010E\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bE\u0010.J\u0010\u0010F\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bF\u0010.J\u0010\u0010G\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bG\u0010,J\u0012\u0010H\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bJ\u0010.J\u0010\u0010K\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bK\u0010.J\u0010\u0010L\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bL\u0010,J\u0010\u0010M\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bM\u0010,J\u0012\u0010N\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bP\u0010.J\u0012\u0010Q\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0018\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010#HÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bU\u0010.J\u0012\u0010V\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bV\u0010RJ\u0010\u0010W\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bW\u0010.J\u0012\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bX\u0010,Jô\u0002\u0010Y\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010#2\b\b\u0002\u0010%\u001a\u00020\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010'\u001a\u00020\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b[\u0010,J\u0010\u0010\\\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\\\u0010.J\u001a\u0010`\u001a\u00020_2\b\u0010^\u001a\u0004\u0018\u00010]HÖ\u0003¢\u0006\u0004\b`\u0010aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010b\u001a\u0004\bc\u0010,\"\u0004\bd\u0010eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010f\u001a\u0004\bg\u0010.\"\u0004\bh\u0010iR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010f\u001a\u0004\bj\u0010.\"\u0004\bk\u0010iR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010b\u001a\u0004\bl\u0010,\"\u0004\bm\u0010eR$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010b\u001a\u0004\bn\u0010,\"\u0004\bo\u0010eR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010b\u001a\u0004\bp\u0010,\"\u0004\bq\u0010eR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010b\u001a\u0004\br\u0010,\"\u0004\bs\u0010eR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010f\u001a\u0004\bt\u0010.\"\u0004\bu\u0010iR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010f\u001a\u0004\bv\u0010.\"\u0004\bw\u0010iR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010b\u001a\u0004\bx\u0010,\"\u0004\by\u0010eR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010f\u001a\u0004\bz\u0010.\"\u0004\b{\u0010iR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010b\u001a\u0004\b|\u0010,\"\u0004\b}\u0010eR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010b\u001a\u0004\b~\u0010,\"\u0004\b\u007f\u0010eR$\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0012\u0010f\u001a\u0005\b\u0080\u0001\u0010.\"\u0005\b\u0081\u0001\u0010iR$\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0013\u0010f\u001a\u0005\b\u0082\u0001\u0010.\"\u0005\b\u0083\u0001\u0010iR&\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0014\u0010b\u001a\u0005\b\u0084\u0001\u0010,\"\u0005\b\u0085\u0001\u0010eR$\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010f\u001a\u0005\b\u0086\u0001\u0010.\"\u0005\b\u0087\u0001\u0010iR$\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010f\u001a\u0005\b\u0088\u0001\u0010.\"\u0005\b\u0089\u0001\u0010iR$\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010b\u001a\u0005\b\u008a\u0001\u0010,\"\u0005\b\u008b\u0001\u0010eR(\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010I\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001a\u0010f\u001a\u0005\b\u0090\u0001\u0010.R\u001b\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001b\u0010f\u001a\u0005\b\u0091\u0001\u0010.R\u001b\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010b\u001a\u0005\b\u0092\u0001\u0010,R\u001b\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001d\u0010b\u001a\u0005\b\u0093\u0001\u0010,R\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010OR\u0018\u0010 \u001a\u00020\u00058\u0006¢\u0006\r\n\u0004\b \u0010f\u001a\u0005\b\u0096\u0001\u0010.R\u001e\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010RR$\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010\u0099\u0001\u001a\u0005\b\u009a\u0001\u0010TR\u001b\u0010%\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010f\u001a\u0005\b\u009b\u0001\u0010.R\u001b\u0010&\u001a\u0004\u0018\u00010!8\u0006¢\u0006\u000e\n\u0005\b&\u0010\u0097\u0001\u001a\u0005\b\u009c\u0001\u0010RR\u001b\u0010'\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b'\u0010f\u001a\u0005\b\u009d\u0001\u0010.R\u001a\u0010(\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\r\n\u0004\b(\u0010b\u001a\u0005\b\u009e\u0001\u0010,¨\u0006\u009f\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/bean/NoticeDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", DynamicRoomEventStore.ID_COLUMN, "", "type", "ui_style", "title", "pic", "gif", "content", "action_type", "url_type", "redirect_url", "app_page", "ok_button_text", "book_id", "author_uid", "ver_force", "ver_store", "bonus", "watch_coupon_num", "watch_coupon_book_id", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "start_play", "watchCouponRange", "watchCouponExpireDay", "watchCouponTitle", "watchCouponPic", "Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;", "coupRecs", "book_type", "Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "activityInfo", "", "newVipBenefits", "uiType", "checkin", "rewardType", "vote_id", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;IILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;ILcom/newleaf/app/android/victor/bean/ActivityInfo;Ljava/util/List;ILcom/newleaf/app/android/victor/bean/ActivityInfo;ILjava/lang/String;)V", "getVoteId", "()Ljava/lang/String;", "actionType", "()I", "appPage", "bookId", "tBookId", "reportInfo", "url", "bookType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component21", "component22", "component23", "component24", "component25", "()Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;", "component26", "component27", "()Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "component28", "()Ljava/util/List;", "component29", "component30", "component31", "component32", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;IILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;ILcom/newleaf/app/android/victor/bean/ActivityInfo;Ljava/util/List;ILcom/newleaf/app/android/victor/bean/ActivityInfo;ILjava/lang/String;)Lcom/newleaf/app/android/victor/bean/NoticeDetail;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get_id", "set_id", "(Ljava/lang/String;)V", "I", "getType", "setType", "(I)V", "getUi_style", "setUi_style", "getTitle", "setTitle", "getPic", "setPic", "getGif", "setGif", "getContent", "setContent", "getAction_type", "setAction_type", "getUrl_type", "setUrl_type", "getRedirect_url", "setRedirect_url", "getApp_page", "setApp_page", "getOk_button_text", "setOk_button_text", "getBook_id", "setBook_id", "getAuthor_uid", "setAuthor_uid", "getVer_force", "setVer_force", "getVer_store", "setVer_store", "getBonus", "setBonus", "getWatch_coupon_num", "setWatch_coupon_num", "getWatch_coupon_book_id", "setWatch_coupon_book_id", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getWatchCouponRange", "getWatchCouponExpireDay", "getWatchCouponTitle", "getWatchCouponPic", "Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;", "getCoupRecs", "getBook_type", "Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "getActivityInfo", "Ljava/util/List;", "getNewVipBenefits", "getUiType", "getCheckin", "getRewardType", "getVote_id", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoticeDetail extends BaseBean implements ep4 {

    @Nullable
    private String _id;
    private int action_type;

    @SerializedName("activity")
    @Nullable
    private final ActivityInfo activityInfo;
    private int app_page;
    private int author_uid;
    private int bonus;

    @Nullable
    private String book_id;
    private final int book_type;

    @Nullable
    private final ActivityInfo checkin;

    @Nullable
    private String content;

    @Nullable
    private final CoupRecsInfo coupRecs;

    @Nullable
    private String gif;

    @SerializedName("vip_pop_list")
    @Nullable
    private final List<String> newVipBenefits;

    @Nullable
    private String ok_button_text;

    @Nullable
    private String pic;

    @Nullable
    private String redirect_url;

    @SerializedName("reward_type")
    private final int rewardType;

    @Nullable
    private StartPlay start_play;

    @Nullable
    private String title;
    private int type;

    @SerializedName("ui_type")
    private final int uiType;
    private int ui_style;
    private int url_type;
    private int ver_force;

    @Nullable
    private String ver_store;

    @Nullable
    private final String vote_id;

    @SerializedName("watch_coupon_expire_day")
    private final int watchCouponExpireDay;

    @SerializedName("watch_coupon_book_pic")
    @NotNull
    private final String watchCouponPic;

    @SerializedName("watch_coupon_book_range")
    private final int watchCouponRange;

    @SerializedName("watch_coupon_book_title")
    @NotNull
    private final String watchCouponTitle;

    @NotNull
    private String watch_coupon_book_id;
    private int watch_coupon_num;

    public /* synthetic */ NoticeDetail(String str, int i2, int i3, String str2, String str3, String str4, String str5, int i4, int i5, String str6, int i6, String str7, String str8, int i7, int i8, String str9, int i9, int i10, String str10, StartPlay startPlay, int i11, int i12, String str11, String str12, CoupRecsInfo coupRecsInfo, int i13, ActivityInfo activityInfo, List list, int i14, ActivityInfo activityInfo2, int i15, String str13, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? "" : str, i2, i3, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : str3, (i16 & 32) != 0 ? null : str4, (i16 & 64) != 0 ? null : str5, i4, i5, (i16 & 512) != 0 ? null : str6, i6, (i16 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str7, (i16 & 4096) != 0 ? null : str8, i7, i8, (32768 & i16) != 0 ? null : str9, (65536 & i16) != 0 ? 0 : i9, (131072 & i16) != 0 ? 0 : i10, (262144 & i16) != 0 ? "" : str10, startPlay, (1048576 & i16) != 0 ? 0 : i11, i12, (4194304 & i16) != 0 ? "" : str11, (i16 & 8388608) != 0 ? "" : str12, coupRecsInfo, i13, activityInfo, list, i14, activityInfo2, i15, str13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoticeDetail copy$default(NoticeDetail noticeDetail, String str, int i2, int i3, String str2, String str3, String str4, String str5, int i4, int i5, String str6, int i6, String str7, String str8, int i7, int i8, String str9, int i9, int i10, String str10, StartPlay startPlay, int i11, int i12, String str11, String str12, CoupRecsInfo coupRecsInfo, int i13, ActivityInfo activityInfo, List list, int i14, ActivityInfo activityInfo2, int i15, String str13, int i16, Object obj) {
        String str14;
        int i17;
        String str15 = (i16 & 1) != 0 ? noticeDetail._id : str;
        int i18 = (i16 & 2) != 0 ? noticeDetail.type : i2;
        int i19 = (i16 & 4) != 0 ? noticeDetail.ui_style : i3;
        String str16 = (i16 & 8) != 0 ? noticeDetail.title : str2;
        String str17 = (i16 & 16) != 0 ? noticeDetail.pic : str3;
        String str18 = (i16 & 32) != 0 ? noticeDetail.gif : str4;
        String str19 = (i16 & 64) != 0 ? noticeDetail.content : str5;
        int i20 = (i16 & 128) != 0 ? noticeDetail.action_type : i4;
        int i21 = (i16 & 256) != 0 ? noticeDetail.url_type : i5;
        String str20 = (i16 & 512) != 0 ? noticeDetail.redirect_url : str6;
        int i22 = (i16 & 1024) != 0 ? noticeDetail.app_page : i6;
        String str21 = (i16 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? noticeDetail.ok_button_text : str7;
        String str22 = (i16 & 4096) != 0 ? noticeDetail.book_id : str8;
        int i23 = (i16 & 8192) != 0 ? noticeDetail.author_uid : i7;
        String str23 = str15;
        int i24 = (i16 & 16384) != 0 ? noticeDetail.ver_force : i8;
        String str24 = (i16 & 32768) != 0 ? noticeDetail.ver_store : str9;
        int i25 = (i16 & 65536) != 0 ? noticeDetail.bonus : i9;
        int i26 = (i16 & 131072) != 0 ? noticeDetail.watch_coupon_num : i10;
        String str25 = (i16 & 262144) != 0 ? noticeDetail.watch_coupon_book_id : str10;
        StartPlay startPlay2 = (i16 & 524288) != 0 ? noticeDetail.start_play : startPlay;
        int i27 = (i16 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? noticeDetail.watchCouponRange : i11;
        int i28 = (i16 & 2097152) != 0 ? noticeDetail.watchCouponExpireDay : i12;
        String str26 = (i16 & 4194304) != 0 ? noticeDetail.watchCouponTitle : str11;
        String str27 = (i16 & 8388608) != 0 ? noticeDetail.watchCouponPic : str12;
        CoupRecsInfo coupRecsInfo2 = (i16 & 16777216) != 0 ? noticeDetail.coupRecs : coupRecsInfo;
        int i29 = (i16 & 33554432) != 0 ? noticeDetail.book_type : i13;
        ActivityInfo activityInfo3 = (i16 & 67108864) != 0 ? noticeDetail.activityInfo : activityInfo;
        List list2 = (i16 & 134217728) != 0 ? noticeDetail.newVipBenefits : list;
        int i30 = (i16 & 268435456) != 0 ? noticeDetail.uiType : i14;
        ActivityInfo activityInfo4 = (i16 & 536870912) != 0 ? noticeDetail.checkin : activityInfo2;
        int i31 = (i16 & 1073741824) != 0 ? noticeDetail.rewardType : i15;
        if ((i16 & Integer.MIN_VALUE) != 0) {
            i17 = i31;
            str14 = noticeDetail.vote_id;
        } else {
            str14 = str13;
            i17 = i31;
        }
        return noticeDetail.copy(str23, i18, i19, str16, str17, str18, str19, i20, i21, str20, i22, str21, str22, i23, i24, str24, i25, i26, str25, startPlay2, i27, i28, str26, str27, coupRecsInfo2, i29, activityInfo3, list2, i30, activityInfo4, i17, str14);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getAction_type() {
        return this.action_type;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityId() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityUrl() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityVersion() {
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.app_page;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId, reason: from getter */
    public String getBook_id() {
        return this.book_id;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType, reason: from getter */
    public int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRedirect_url() {
        return this.redirect_url;
    }

    public final int component11() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOk_button_text() {
        return this.ok_button_text;
    }

    @Nullable
    public final String component13() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getAuthor_uid() {
        return this.author_uid;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getVer_force() {
        return this.ver_force;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVer_store() {
        return this.ver_store;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getWatch_coupon_num() {
        return this.watch_coupon_num;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getWatch_coupon_book_id() {
        return this.watch_coupon_book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getWatchCouponRange() {
        return this.watchCouponRange;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getWatchCouponExpireDay() {
        return this.watchCouponExpireDay;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getWatchCouponTitle() {
        return this.watchCouponTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getWatchCouponPic() {
        return this.watchCouponPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final CoupRecsInfo getCoupRecs() {
        return this.coupRecs;
    }

    public final int component26() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final ActivityInfo getActivityInfo() {
        return this.activityInfo;
    }

    @Nullable
    public final List<String> component28() {
        return this.newVipBenefits;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getUiType() {
        return this.uiType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUi_style() {
        return this.ui_style;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final ActivityInfo getCheckin() {
        return this.checkin;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGif() {
        return this.gif;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final int component8() {
        return this.action_type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUrl_type() {
        return this.url_type;
    }

    @NotNull
    public final NoticeDetail copy(@Nullable String _id, int type, int ui_style, @Nullable String title, @Nullable String pic, @Nullable String gif, @Nullable String content, int action_type, int url_type, @Nullable String redirect_url, int app_page, @Nullable String ok_button_text, @Nullable String book_id, int author_uid, int ver_force, @Nullable String ver_store, int bonus, int watch_coupon_num, @NotNull String watch_coupon_book_id, @Nullable StartPlay start_play, int watchCouponRange, int watchCouponExpireDay, @NotNull String watchCouponTitle, @NotNull String watchCouponPic, @Nullable CoupRecsInfo coupRecs, int book_type, @Nullable ActivityInfo activityInfo, @Nullable List<String> newVipBenefits, int uiType, @Nullable ActivityInfo checkin, int rewardType, @Nullable String vote_id) {
        watch_coupon_book_id.getClass();
        watchCouponTitle.getClass();
        watchCouponPic.getClass();
        return new NoticeDetail(_id, type, ui_style, title, pic, gif, content, action_type, url_type, redirect_url, app_page, ok_button_text, book_id, author_uid, ver_force, ver_store, bonus, watch_coupon_num, watch_coupon_book_id, start_play, watchCouponRange, watchCouponExpireDay, watchCouponTitle, watchCouponPic, coupRecs, book_type, activityInfo, newVipBenefits, uiType, checkin, rewardType, vote_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeDetail)) {
            return false;
        }
        NoticeDetail noticeDetail = (NoticeDetail) other;
        return Intrinsics.b(this._id, noticeDetail._id) && this.type == noticeDetail.type && this.ui_style == noticeDetail.ui_style && Intrinsics.b(this.title, noticeDetail.title) && Intrinsics.b(this.pic, noticeDetail.pic) && Intrinsics.b(this.gif, noticeDetail.gif) && Intrinsics.b(this.content, noticeDetail.content) && this.action_type == noticeDetail.action_type && this.url_type == noticeDetail.url_type && Intrinsics.b(this.redirect_url, noticeDetail.redirect_url) && this.app_page == noticeDetail.app_page && Intrinsics.b(this.ok_button_text, noticeDetail.ok_button_text) && Intrinsics.b(this.book_id, noticeDetail.book_id) && this.author_uid == noticeDetail.author_uid && this.ver_force == noticeDetail.ver_force && Intrinsics.b(this.ver_store, noticeDetail.ver_store) && this.bonus == noticeDetail.bonus && this.watch_coupon_num == noticeDetail.watch_coupon_num && Intrinsics.b(this.watch_coupon_book_id, noticeDetail.watch_coupon_book_id) && Intrinsics.b(this.start_play, noticeDetail.start_play) && this.watchCouponRange == noticeDetail.watchCouponRange && this.watchCouponExpireDay == noticeDetail.watchCouponExpireDay && Intrinsics.b(this.watchCouponTitle, noticeDetail.watchCouponTitle) && Intrinsics.b(this.watchCouponPic, noticeDetail.watchCouponPic) && Intrinsics.b(this.coupRecs, noticeDetail.coupRecs) && this.book_type == noticeDetail.book_type && Intrinsics.b(this.activityInfo, noticeDetail.activityInfo) && Intrinsics.b(this.newVipBenefits, noticeDetail.newVipBenefits) && this.uiType == noticeDetail.uiType && Intrinsics.b(this.checkin, noticeDetail.checkin) && this.rewardType == noticeDetail.rewardType && Intrinsics.b(this.vote_id, noticeDetail.vote_id);
    }

    public final int getAction_type() {
        return this.action_type;
    }

    @Nullable
    public final ActivityInfo getActivityInfo() {
        return this.activityInfo;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getActorId() {
        return null;
    }

    public final int getApp_page() {
        return this.app_page;
    }

    public final int getAuthor_uid() {
        return this.author_uid;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final ActivityInfo getCheckin() {
        return this.checkin;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final CoupRecsInfo getCoupRecs() {
        return this.coupRecs;
    }

    @Nullable
    public final String getGif() {
        return this.gif;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Nullable
    public final List<String> getNewVipBenefits() {
        return this.newVipBenefits;
    }

    @Nullable
    public final String getOk_button_text() {
        return this.ok_button_text;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    @Nullable
    public final String getRedirect_url() {
        return this.redirect_url;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUiType() {
        return this.uiType;
    }

    public final int getUi_style() {
        return this.ui_style;
    }

    public final int getUrl_type() {
        return this.url_type;
    }

    public final int getVer_force() {
        return this.ver_force;
    }

    @Nullable
    public final String getVer_store() {
        return this.ver_store;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getVoteId() {
        return this.vote_id;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public final int getWatchCouponExpireDay() {
        return this.watchCouponExpireDay;
    }

    @NotNull
    public final String getWatchCouponPic() {
        return this.watchCouponPic;
    }

    public final int getWatchCouponRange() {
        return this.watchCouponRange;
    }

    @NotNull
    public final String getWatchCouponTitle() {
        return this.watchCouponTitle;
    }

    @NotNull
    public final String getWatch_coupon_book_id() {
        return this.watch_coupon_book_id;
    }

    public final int getWatch_coupon_num() {
        return this.watch_coupon_num;
    }

    @Nullable
    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this._id;
        int iD = ij6.d(this.ui_style, ij6.d(this.type, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pic;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gif;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.content;
        int iD2 = ij6.d(this.url_type, ij6.d(this.action_type, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31);
        String str6 = this.redirect_url;
        int iD3 = ij6.d(this.app_page, (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.ok_button_text;
        int iHashCode4 = (iD3 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.book_id;
        int iD4 = ij6.d(this.ver_force, ij6.d(this.author_uid, (iHashCode4 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31);
        String str9 = this.ver_store;
        int iD5 = y02.d(ij6.d(this.watch_coupon_num, ij6.d(this.bonus, (iD4 + (str9 == null ? 0 : str9.hashCode())) * 31, 31), 31), 31, this.watch_coupon_book_id);
        StartPlay startPlay = this.start_play;
        int iD6 = y02.d(y02.d(ij6.d(this.watchCouponExpireDay, ij6.d(this.watchCouponRange, (iD5 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31), 31), 31, this.watchCouponTitle), 31, this.watchCouponPic);
        CoupRecsInfo coupRecsInfo = this.coupRecs;
        int iD7 = ij6.d(this.book_type, (iD6 + (coupRecsInfo == null ? 0 : coupRecsInfo.hashCode())) * 31, 31);
        ActivityInfo activityInfo = this.activityInfo;
        int iHashCode5 = (iD7 + (activityInfo == null ? 0 : activityInfo.hashCode())) * 31;
        List<String> list = this.newVipBenefits;
        int iD8 = ij6.d(this.uiType, (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31, 31);
        ActivityInfo activityInfo2 = this.checkin;
        int iD9 = ij6.d(this.rewardType, (iD8 + (activityInfo2 == null ? 0 : activityInfo2.hashCode())) * 31, 31);
        String str10 = this.vote_id;
        return iD9 + (str10 != null ? str10.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    @Override // defpackage.ep4
    @NotNull
    public String reportInfo() {
        return " ";
    }

    public final void setAction_type(int i2) {
        this.action_type = i2;
    }

    public final void setApp_page(int i2) {
        this.app_page = i2;
    }

    public final void setAuthor_uid(int i2) {
        this.author_uid = i2;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final void setGif(@Nullable String str) {
        this.gif = str;
    }

    public final void setOk_button_text(@Nullable String str) {
        this.ok_button_text = str;
    }

    public final void setPic(@Nullable String str) {
        this.pic = str;
    }

    public final void setRedirect_url(@Nullable String str) {
        this.redirect_url = str;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setUi_style(int i2) {
        this.ui_style = i2;
    }

    public final void setUrl_type(int i2) {
        this.url_type = i2;
    }

    public final void setVer_force(int i2) {
        this.ver_force = i2;
    }

    public final void setVer_store(@Nullable String str) {
        this.ver_store = str;
    }

    public final void setWatch_coupon_book_id(@NotNull String str) {
        str.getClass();
        this.watch_coupon_book_id = str;
    }

    public final void setWatch_coupon_num(int i2) {
        this.watch_coupon_num = i2;
    }

    public final void set_id(@Nullable String str) {
        this._id = str;
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        return "";
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        return this.title;
    }

    @NotNull
    public String toString() {
        String str = this._id;
        int i2 = this.type;
        int i3 = this.ui_style;
        String str2 = this.title;
        String str3 = this.pic;
        String str4 = this.gif;
        String str5 = this.content;
        int i4 = this.action_type;
        int i5 = this.url_type;
        String str6 = this.redirect_url;
        int i6 = this.app_page;
        String str7 = this.ok_button_text;
        String str8 = this.book_id;
        int i7 = this.author_uid;
        int i8 = this.ver_force;
        String str9 = this.ver_store;
        int i9 = this.bonus;
        int i10 = this.watch_coupon_num;
        String str10 = this.watch_coupon_book_id;
        StartPlay startPlay = this.start_play;
        int i11 = this.watchCouponRange;
        int i12 = this.watchCouponExpireDay;
        String str11 = this.watchCouponTitle;
        String str12 = this.watchCouponPic;
        CoupRecsInfo coupRecsInfo = this.coupRecs;
        int i13 = this.book_type;
        ActivityInfo activityInfo = this.activityInfo;
        List<String> list = this.newVipBenefits;
        int i14 = this.uiType;
        ActivityInfo activityInfo2 = this.checkin;
        int i15 = this.rewardType;
        String str13 = this.vote_id;
        StringBuilder sbL = v10.l(i2, "NoticeDetail(_id=", str, ", type=", ", ui_style=");
        y02.p(i3, ", title=", str2, ", pic=", sbL);
        dv9.x(sbL, str3, ", gif=", str4, ", content=");
        yz0.l(i4, str5, ", action_type=", ", url_type=", sbL);
        y02.p(i5, ", redirect_url=", str6, ", app_page=", sbL);
        y02.p(i6, ", ok_button_text=", str7, ", book_id=", sbL);
        yz0.l(i7, str8, ", author_uid=", ", ver_force=", sbL);
        y02.p(i8, ", ver_store=", str9, ", bonus=", sbL);
        dv9.r(i9, i10, ", watch_coupon_num=", ", watch_coupon_book_id=", sbL);
        sbL.append(str10);
        sbL.append(", start_play=");
        sbL.append(startPlay);
        sbL.append(", watchCouponRange=");
        dv9.r(i11, i12, ", watchCouponExpireDay=", ", watchCouponTitle=", sbL);
        dv9.x(sbL, str11, ", watchCouponPic=", str12, ", coupRecs=");
        sbL.append(coupRecsInfo);
        sbL.append(", book_type=");
        sbL.append(i13);
        sbL.append(", activityInfo=");
        sbL.append(activityInfo);
        sbL.append(", newVipBenefits=");
        sbL.append(list);
        sbL.append(", uiType=");
        sbL.append(i14);
        sbL.append(", checkin=");
        sbL.append(activityInfo2);
        sbL.append(", rewardType=");
        sbL.append(i15);
        sbL.append(", vote_id=");
        sbL.append(str13);
        sbL.append(")");
        return sbL.toString();
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        return this.redirect_url;
    }

    public NoticeDetail(@Nullable String str, int i2, int i3, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i4, int i5, @Nullable String str6, int i6, @Nullable String str7, @Nullable String str8, int i7, int i8, @Nullable String str9, int i9, int i10, @NotNull String str10, @Nullable StartPlay startPlay, int i11, int i12, @NotNull String str11, @NotNull String str12, @Nullable CoupRecsInfo coupRecsInfo, int i13, @Nullable ActivityInfo activityInfo, @Nullable List<String> list, int i14, @Nullable ActivityInfo activityInfo2, int i15, @Nullable String str13) {
        qub.D(str10, str11, str12);
        this._id = str;
        this.type = i2;
        this.ui_style = i3;
        this.title = str2;
        this.pic = str3;
        this.gif = str4;
        this.content = str5;
        this.action_type = i4;
        this.url_type = i5;
        this.redirect_url = str6;
        this.app_page = i6;
        this.ok_button_text = str7;
        this.book_id = str8;
        this.author_uid = i7;
        this.ver_force = i8;
        this.ver_store = str9;
        this.bonus = i9;
        this.watch_coupon_num = i10;
        this.watch_coupon_book_id = str10;
        this.start_play = startPlay;
        this.watchCouponRange = i11;
        this.watchCouponExpireDay = i12;
        this.watchCouponTitle = str11;
        this.watchCouponPic = str12;
        this.coupRecs = coupRecsInfo;
        this.book_type = i13;
        this.activityInfo = activityInfo;
        this.newVipBenefits = list;
        this.uiType = i14;
        this.checkin = activityInfo2;
        this.rewardType = i15;
        this.vote_id = str13;
    }
}
