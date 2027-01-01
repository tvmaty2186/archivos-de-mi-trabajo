package com.crazymaple.reelshort.common.bean;

import android.text.SpannableStringBuilder;
import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.Expose;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.on4;
import defpackage.qc4;
import defpackage.qub;
import defpackage.rv;
import defpackage.v10;
import defpackage.wo0;
import defpackage.y02;
import defpackage.yz0;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\bP\b\u0086\b\u0018\u0000 Ù\u00012\u00020\u00012\u00020\u0002:\u0002Ú\u0001BÛ\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001c\u001a\u00020\t\u0012\u0006\u0010\u001d\u001a\u00020\t\u0012\u0006\u0010\u001e\u001a\u00020\t\u0012\u0006\u0010\u001f\u001a\u00020\t\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010!\u001a\u00020\r\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010#\u001a\u00020\t\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010%\u001a\u00020\t\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\t\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0006\u0010-\u001a\u00020\t\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00103\u001a\u00020\t\u0012\u0006\u00105\u001a\u000204\u0012\b\u00106\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\t¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u000204¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u000204¢\u0006\u0004\bD\u0010CJ\r\u0010F\u001a\u00020E¢\u0006\u0004\bF\u0010GJ\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010HJ\u000f\u0010I\u001a\u00020\u0003H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0003H\u0016¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0003H\u0016¢\u0006\u0004\bN\u0010JJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bR\u0010JJ\u0010\u0010S\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bS\u0010JJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bT\u0010JJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bU\u0010JJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bV\u0010JJ\u0010\u0010W\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bW\u0010MJ\u0010\u0010X\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bX\u0010MJ\u0010\u0010Y\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bY\u0010MJ\u0010\u0010Z\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\\\u0010[J\u0010\u0010]\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b]\u0010MJ\u0018\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b^\u0010_J\u0012\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b`\u0010JJ\u0012\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\ba\u0010JJ\u0012\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bb\u0010JJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bc\u0010JJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bd\u0010JJ\u0010\u0010e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\be\u0010MJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bf\u0010JJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bg\u0010JJ\u0010\u0010h\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bh\u0010MJ\u0010\u0010i\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bi\u0010MJ\u0010\u0010j\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bj\u0010MJ\u0010\u0010k\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bk\u0010MJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bl\u0010JJ\u0010\u0010m\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bm\u0010[J\u0012\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bn\u0010JJ\u0010\u0010o\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bo\u0010MJ\u0012\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bp\u0010JJ\u0010\u0010q\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bq\u0010MJ\u0018\u0010r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\br\u0010_J\u0012\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bs\u0010JJ\u0010\u0010t\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bt\u0010MJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bu\u0010JJ\u0012\u0010v\u001a\u0004\u0018\u00010*HÆ\u0003¢\u0006\u0004\bv\u0010HJ\u0018\u0010w\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bw\u0010_J\u0010\u0010x\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bx\u0010MJ\u0010\u0010y\u001a\u00020.HÆ\u0003¢\u0006\u0004\by\u0010zJ\u0012\u0010{\u001a\u0004\u0018\u000100HÆ\u0003¢\u0006\u0004\b{\u0010|J\u0012\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b}\u0010JJ\u0010\u0010~\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b~\u0010MJ\u0010\u0010\u007f\u001a\u000204HÆ\u0003¢\u0006\u0004\b\u007f\u0010CJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010JJ\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u000107HÆ\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010JJ\u0015\u0010\u0084\u0001\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0012\u0010\u0086\u0001\u001a\u00020\tHÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010MJ\u00ad\u0004\u0010\u0087\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010!\u001a\u00020\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010#\u001a\u00020\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010%\u001a\u00020\t2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010(\u001a\u00020\t2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00103\u001a\u00020\t2\b\b\u0002\u00105\u001a\u0002042\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010<\u001a\u00020\tHÆ\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u0003HÖ\u0001¢\u0006\u0005\b\u0089\u0001\u0010JJ\u0012\u0010\u008a\u0001\u001a\u00020\tHÖ\u0001¢\u0006\u0005\b\u008a\u0001\u0010MJ\u001f\u0010\u008d\u0001\u001a\u0002042\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001HÖ\u0003¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010JR\u0019\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010\u008f\u0001\u001a\u0005\b\u0091\u0001\u0010JR\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010\u008f\u0001\u001a\u0005\b\u0092\u0001\u0010JR\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010\u008f\u0001\u001a\u0005\b\u0093\u0001\u0010JR\u001b\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u008f\u0001\u001a\u0005\b\u0094\u0001\u0010JR\u0019\u0010\n\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\n\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010MR%\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u000b\u0010\u0095\u0001\u001a\u0004\b\u000b\u0010M\"\u0006\b\u0097\u0001\u0010\u0098\u0001R%\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\f\u0010\u0095\u0001\u001a\u0004\b\f\u0010M\"\u0006\b\u0099\u0001\u0010\u0098\u0001R&\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010[\"\u0006\b\u009c\u0001\u0010\u009d\u0001R&\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010\u009a\u0001\u001a\u0005\b\u009e\u0001\u0010[\"\u0006\b\u009f\u0001\u0010\u009d\u0001R&\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u0095\u0001\u001a\u0005\b \u0001\u0010M\"\u0006\b¡\u0001\u0010\u0098\u0001R!\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\u000e\n\u0005\b\u0013\u0010¢\u0001\u001a\u0005\b£\u0001\u0010_R\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010\u008f\u0001\u001a\u0005\b¤\u0001\u0010JR\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010\u008f\u0001\u001a\u0005\b¥\u0001\u0010JR\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0016\u0010\u008f\u0001\u001a\u0005\b¦\u0001\u0010JR\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010\u008f\u0001\u001a\u0005\b§\u0001\u0010JR\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010\u008f\u0001\u001a\u0005\b¨\u0001\u0010JR\u0019\u0010\u0019\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010\u0095\u0001\u001a\u0005\b©\u0001\u0010MR\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u008f\u0001\u001a\u0005\bª\u0001\u0010JR\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010\u008f\u0001\u001a\u0005\b«\u0001\u0010JR%\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001c\u0010\u0095\u0001\u001a\u0004\b\u001c\u0010M\"\u0006\b¬\u0001\u0010\u0098\u0001R\u0019\u0010\u001d\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010\u0095\u0001\u001a\u0005\b\u00ad\u0001\u0010MR&\u0010\u001e\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0095\u0001\u001a\u0005\b®\u0001\u0010M\"\u0006\b¯\u0001\u0010\u0098\u0001R\u0019\u0010\u001f\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u0095\u0001\u001a\u0005\b°\u0001\u0010MR\u001b\u0010 \u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b \u0010\u008f\u0001\u001a\u0005\b±\u0001\u0010JR&\u0010!\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010\u009a\u0001\u001a\u0005\b²\u0001\u0010[\"\u0006\b³\u0001\u0010\u009d\u0001R\u001b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\"\u0010\u008f\u0001\u001a\u0005\b´\u0001\u0010JR\u0019\u0010#\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b#\u0010\u0095\u0001\u001a\u0005\bµ\u0001\u0010MR\u001b\u0010$\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b$\u0010\u008f\u0001\u001a\u0005\b¶\u0001\u0010JR\u0019\u0010%\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b%\u0010\u0095\u0001\u001a\u0005\b·\u0001\u0010MR!\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00118\u0006¢\u0006\u000e\n\u0005\b&\u0010¢\u0001\u001a\u0005\b¸\u0001\u0010_R\u001b\u0010'\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b'\u0010\u008f\u0001\u001a\u0005\b¹\u0001\u0010JR&\u0010(\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b(\u0010\u0095\u0001\u001a\u0005\bº\u0001\u0010M\"\u0006\b»\u0001\u0010\u0098\u0001R\u001b\u0010)\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b)\u0010\u008f\u0001\u001a\u0005\b¼\u0001\u0010JR(\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b+\u0010½\u0001\u001a\u0005\b¾\u0001\u0010H\"\u0006\b¿\u0001\u0010À\u0001R!\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00118\u0006¢\u0006\u000e\n\u0005\b,\u0010¢\u0001\u001a\u0005\bÁ\u0001\u0010_R\u0019\u0010-\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b-\u0010\u0095\u0001\u001a\u0005\bÂ\u0001\u0010MR&\u0010/\u001a\u00020.8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010z\"\u0006\bÅ\u0001\u0010Æ\u0001R\u001e\u00101\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b1\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010|R\u001b\u00102\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b2\u0010\u008f\u0001\u001a\u0005\bÉ\u0001\u0010JR\u0019\u00103\u001a\u00020\t8\u0006¢\u0006\u000e\n\u0005\b3\u0010\u0095\u0001\u001a\u0005\bÊ\u0001\u0010MR\u0019\u00105\u001a\u0002048\u0006¢\u0006\u000e\n\u0005\b5\u0010Ë\u0001\u001a\u0005\bÌ\u0001\u0010CR\u001b\u00106\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b6\u0010\u008f\u0001\u001a\u0005\bÍ\u0001\u0010JR\u001c\u00108\u001a\u0004\u0018\u0001078\u0006¢\u0006\u000f\n\u0005\b8\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010\u0082\u0001R\u001b\u00109\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b9\u0010\u008f\u0001\u001a\u0005\bÐ\u0001\u0010JR\u001c\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\u000f\n\u0005\b;\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010\u0085\u0001R\u0018\u0010<\u001a\u00020\t8\u0006¢\u0006\r\n\u0005\b<\u0010\u0095\u0001\u001a\u0004\b<\u0010MR(\u0010Ó\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bÓ\u0001\u0010\u009a\u0001\u001a\u0005\bÔ\u0001\u0010[\"\u0006\bÕ\u0001\u0010\u009d\u0001R(\u0010Ö\u0001\u001a\u0002048\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bÖ\u0001\u0010Ë\u0001\u001a\u0005\bÖ\u0001\u0010C\"\u0006\b×\u0001\u0010Ø\u0001¨\u0006Û\u0001"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookChapterEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lon4;", "", "book_id", "chapter_id", "book_title", "chapter_name", "chapter_cover", "", NotificationCompat.CATEGORY_STATUS, "is_like", "is_collect", "", "collect_num", "like_num", "lock_status", "", "Lcom/crazymaple/reelshort/common/bean/ComicUrl;", "comic_pics", "prev_chapter_id", "next_chapter_id", "volume_id", "volume_name", "book_pic", "sequence", "t_book_id", "book_share_url", "is_auto", "unlock_coins", "limited_status", "original_unlock_coins", "discount_rate_text", "limited_end_seconds", "novel_content", "chapter_count", "share_text", "pic_count", "grade_tag", "grade_content", "adult_content_remind", "adult_content_remind_text", "Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "advUnlock", "adv_unlock_chapters", "word_count", "Landroid/text/SpannableStringBuilder;", "builder", "Lcom/newleaf/app/android/victor/bean/Account;", "account", "content_hash", "unlock_type", "", "auto_unlock_switch", "unlock_yen_price", "Lcom/crazymaple/reelshort/common/bean/VipOffButtonInfo;", "vip_off_button", "vip_unlimited_read_text", "Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;", "offline_popup", "is_vip_unlock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJJILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;Ljava/util/List;ILandroid/text/SpannableStringBuilder;Lcom/newleaf/app/android/victor/bean/Account;Ljava/lang/String;IZLjava/lang/String;Lcom/crazymaple/reelshort/common/bean/VipOffButtonInfo;Ljava/lang/String;Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;I)V", "", "toGzipData", "()[B", "isReadEnable", "()Z", "isAdultLeveAgree", "Lcom/newleaf/app/android/victor/ad/AdReportInfo;", "convertToAdReportInfo", "()Lcom/newleaf/app/android/victor/ad/AdReportInfo;", "()Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "chapterId", "()Ljava/lang/String;", "bookId", "serialNumber", "()I", "tBookId", "Lcom/newleaf/app/android/victor/bean/ReportBean;", "convertEntityToReportConfig", "()Lcom/newleaf/app/android/victor/bean/ReportBean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()J", "component10", "component11", "component12", "()Ljava/util/List;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "()Landroid/text/SpannableStringBuilder;", "component39", "()Lcom/newleaf/app/android/victor/bean/Account;", "component40", "component41", "component42", "component43", "component44", "()Lcom/crazymaple/reelshort/common/bean/VipOffButtonInfo;", "component45", "component46", "()Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;", "component47", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJJILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;Ljava/util/List;ILandroid/text/SpannableStringBuilder;Lcom/newleaf/app/android/victor/bean/Account;Ljava/lang/String;IZLjava/lang/String;Lcom/crazymaple/reelshort/common/bean/VipOffButtonInfo;Ljava/lang/String;Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;I)Lcom/crazymaple/reelshort/common/bean/BookChapterEntity;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "getChapter_id", "getBook_title", "getChapter_name", "getChapter_cover", "I", "getStatus", "set_like", "(I)V", "set_collect", "J", "getCollect_num", "setCollect_num", "(J)V", "getLike_num", "setLike_num", "getLock_status", "setLock_status", "Ljava/util/List;", "getComic_pics", "getPrev_chapter_id", "getNext_chapter_id", "getVolume_id", "getVolume_name", "getBook_pic", "getSequence", "getT_book_id", "getBook_share_url", "set_auto", "getUnlock_coins", "getLimited_status", "setLimited_status", "getOriginal_unlock_coins", "getDiscount_rate_text", "getLimited_end_seconds", "setLimited_end_seconds", "getNovel_content", "getChapter_count", "getShare_text", "getPic_count", "getGrade_tag", "getGrade_content", "getAdult_content_remind", "setAdult_content_remind", "getAdult_content_remind_text", "Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "getAdvUnlock", "setAdvUnlock", "(Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;)V", "getAdv_unlock_chapters", "getWord_count", "Landroid/text/SpannableStringBuilder;", "getBuilder", "setBuilder", "(Landroid/text/SpannableStringBuilder;)V", "Lcom/newleaf/app/android/victor/bean/Account;", "getAccount", "getContent_hash", "getUnlock_type", "Z", "getAuto_unlock_switch", "getUnlock_yen_price", "Lcom/crazymaple/reelshort/common/bean/VipOffButtonInfo;", "getVip_off_button", "getVip_unlimited_read_text", "Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;", "getOffline_popup", "limitedEndTime", "getLimitedEndTime", "setLimitedEndTime", "isDbData", "setDbData", "(Z)V", "Companion", "wo0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookChapterEntity extends BaseBean implements on4 {

    @NotNull
    public static final wo0 Companion = new wo0();

    @Expose(deserialize = true, serialize = false)
    @Nullable
    private final Account account;
    private int adult_content_remind;

    @Nullable
    private final String adult_content_remind_text;

    @Nullable
    private AdvUnlockEntity advUnlock;

    @Nullable
    private final List<String> adv_unlock_chapters;
    private final boolean auto_unlock_switch;

    @NotNull
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_share_url;

    @Nullable
    private final String book_title;

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private SpannableStringBuilder builder;
    private final int chapter_count;

    @Nullable
    private final String chapter_cover;

    @NotNull
    private final String chapter_id;

    @Nullable
    private final String chapter_name;
    private long collect_num;

    @Nullable
    private final List<ComicUrl> comic_pics;

    @Nullable
    private final String content_hash;

    @Nullable
    private final String discount_rate_text;

    @Nullable
    private final String grade_content;

    @Nullable
    private final List<String> grade_tag;

    @Expose(deserialize = false, serialize = false)
    private boolean isDbData;
    private int is_auto;
    private int is_collect;
    private int is_like;
    private final int is_vip_unlock;
    private long like_num;

    @Expose(deserialize = false, serialize = false)
    private long limitedEndTime;

    @Expose(deserialize = true, serialize = false)
    private long limited_end_seconds;
    private int limited_status;
    private int lock_status;

    @Nullable
    private final String next_chapter_id;

    @Nullable
    private final String novel_content;

    @Nullable
    private final BookChapterOfflinePopup offline_popup;
    private final int original_unlock_coins;
    private final int pic_count;

    @Nullable
    private final String prev_chapter_id;
    private final int sequence;

    @Nullable
    private final String share_text;
    private final int status;

    @Nullable
    private final String t_book_id;
    private final int unlock_coins;
    private final int unlock_type;

    @Nullable
    private final String unlock_yen_price;

    @Nullable
    private final VipOffButtonInfo vip_off_button;

    @Nullable
    private final String vip_unlimited_read_text;

    @Nullable
    private final String volume_id;

    @Nullable
    private final String volume_name;
    private final int word_count;

    public /* synthetic */ BookChapterEntity(String str, String str2, String str3, String str4, String str5, int i2, int i3, int i4, long j, long j2, int i5, List list, String str6, String str7, String str8, String str9, String str10, int i6, String str11, String str12, int i7, int i8, int i9, int i10, String str13, long j3, String str14, int i11, String str15, int i12, List list2, String str16, int i13, String str17, AdvUnlockEntity advUnlockEntity, List list3, int i14, SpannableStringBuilder spannableStringBuilder, Account account, String str18, int i15, boolean z, String str19, VipOffButtonInfo vipOffButtonInfo, String str20, BookChapterOfflinePopup bookChapterOfflinePopup, int i16, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, i2, i3, i4, j, j2, i5, list, str6, str7, str8, str9, str10, i6, str11, str12, i7, i8, i9, i10, str13, j3, str14, i11, str15, i12, (i17 & 1073741824) != 0 ? null : list2, (i17 & Integer.MIN_VALUE) != 0 ? null : str16, (i18 & 1) != 0 ? 0 : i13, str17, (i18 & 4) != 0 ? null : advUnlockEntity, (i18 & 8) != 0 ? null : list3, i14, spannableStringBuilder, (i18 & 64) != 0 ? null : account, (i18 & 128) != 0 ? null : str18, (i18 & 256) != 0 ? 0 : i15, z, str19, (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : vipOffButtonInfo, (i18 & 4096) != 0 ? null : str20, (i18 & 8192) != 0 ? null : bookChapterOfflinePopup, (i18 & 16384) != 0 ? 0 : i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookChapterEntity copy$default(BookChapterEntity bookChapterEntity, String str, String str2, String str3, String str4, String str5, int i2, int i3, int i4, long j, long j2, int i5, List list, String str6, String str7, String str8, String str9, String str10, int i6, String str11, String str12, int i7, int i8, int i9, int i10, String str13, long j3, String str14, int i11, String str15, int i12, List list2, String str16, int i13, String str17, AdvUnlockEntity advUnlockEntity, List list3, int i14, SpannableStringBuilder spannableStringBuilder, Account account, String str18, int i15, boolean z, String str19, VipOffButtonInfo vipOffButtonInfo, String str20, BookChapterOfflinePopup bookChapterOfflinePopup, int i16, int i17, int i18, Object obj) {
        String str21 = (i17 & 1) != 0 ? bookChapterEntity.book_id : str;
        return bookChapterEntity.copy(str21, (i17 & 2) != 0 ? bookChapterEntity.chapter_id : str2, (i17 & 4) != 0 ? bookChapterEntity.book_title : str3, (i17 & 8) != 0 ? bookChapterEntity.chapter_name : str4, (i17 & 16) != 0 ? bookChapterEntity.chapter_cover : str5, (i17 & 32) != 0 ? bookChapterEntity.status : i2, (i17 & 64) != 0 ? bookChapterEntity.is_like : i3, (i17 & 128) != 0 ? bookChapterEntity.is_collect : i4, (i17 & 256) != 0 ? bookChapterEntity.collect_num : j, (i17 & 512) != 0 ? bookChapterEntity.like_num : j2, (i17 & 1024) != 0 ? bookChapterEntity.lock_status : i5, (i17 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookChapterEntity.comic_pics : list, (i17 & 4096) != 0 ? bookChapterEntity.prev_chapter_id : str6, (i17 & 8192) != 0 ? bookChapterEntity.next_chapter_id : str7, (i17 & 16384) != 0 ? bookChapterEntity.volume_id : str8, (i17 & 32768) != 0 ? bookChapterEntity.volume_name : str9, (i17 & 65536) != 0 ? bookChapterEntity.book_pic : str10, (i17 & 131072) != 0 ? bookChapterEntity.sequence : i6, (i17 & 262144) != 0 ? bookChapterEntity.t_book_id : str11, (i17 & 524288) != 0 ? bookChapterEntity.book_share_url : str12, (i17 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? bookChapterEntity.is_auto : i7, (i17 & 2097152) != 0 ? bookChapterEntity.unlock_coins : i8, (i17 & 4194304) != 0 ? bookChapterEntity.limited_status : i9, (i17 & 8388608) != 0 ? bookChapterEntity.original_unlock_coins : i10, (i17 & 16777216) != 0 ? bookChapterEntity.discount_rate_text : str13, (i17 & 33554432) != 0 ? bookChapterEntity.limited_end_seconds : j3, (i17 & 67108864) != 0 ? bookChapterEntity.novel_content : str14, (i17 & 134217728) != 0 ? bookChapterEntity.chapter_count : i11, (i17 & 268435456) != 0 ? bookChapterEntity.share_text : str15, (i17 & 536870912) != 0 ? bookChapterEntity.pic_count : i12, (i17 & 1073741824) != 0 ? bookChapterEntity.grade_tag : list2, (i17 & Integer.MIN_VALUE) != 0 ? bookChapterEntity.grade_content : str16, (i18 & 1) != 0 ? bookChapterEntity.adult_content_remind : i13, (i18 & 2) != 0 ? bookChapterEntity.adult_content_remind_text : str17, (i18 & 4) != 0 ? bookChapterEntity.advUnlock : advUnlockEntity, (i18 & 8) != 0 ? bookChapterEntity.adv_unlock_chapters : list3, (i18 & 16) != 0 ? bookChapterEntity.word_count : i14, (i18 & 32) != 0 ? bookChapterEntity.builder : spannableStringBuilder, (i18 & 64) != 0 ? bookChapterEntity.account : account, (i18 & 128) != 0 ? bookChapterEntity.content_hash : str18, (i18 & 256) != 0 ? bookChapterEntity.unlock_type : i15, (i18 & 512) != 0 ? bookChapterEntity.auto_unlock_switch : z, (i18 & 1024) != 0 ? bookChapterEntity.unlock_yen_price : str19, (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookChapterEntity.vip_off_button : vipOffButtonInfo, (i18 & 4096) != 0 ? bookChapterEntity.vip_unlimited_read_text : str20, (i18 & 8192) != 0 ? bookChapterEntity.offline_popup : bookChapterOfflinePopup, (i18 & 16384) != 0 ? bookChapterEntity.is_vip_unlock : i16);
    }

    @Override // defpackage.on4
    @Nullable
    /* JADX INFO: renamed from: advUnlock, reason: from getter */
    public AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    @Override // defpackage.on4
    @NotNull
    /* JADX INFO: renamed from: bookId, reason: from getter */
    public String getBook_id() {
        return this.book_id;
    }

    @Override // defpackage.on4
    @NotNull
    /* JADX INFO: renamed from: chapterId, reason: from getter */
    public String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    public final String component1() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getLike_num() {
        return this.like_num;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getLock_status() {
        return this.lock_status;
    }

    @Nullable
    public final List<ComicUrl> component12() {
        return this.comic_pics;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPrev_chapter_id() {
        return this.prev_chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getNext_chapter_id() {
        return this.next_chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVolume_id() {
        return this.volume_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVolume_name() {
        return this.volume_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @NotNull
    public final String component2() {
        return this.chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getBook_share_url() {
        return this.book_share_url;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getIs_auto() {
        return this.is_auto;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getUnlock_coins() {
        return this.unlock_coins;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getLimited_status() {
        return this.limited_status;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getOriginal_unlock_coins() {
        return this.original_unlock_coins;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getDiscount_rate_text() {
        return this.discount_rate_text;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final long getLimited_end_seconds() {
        return this.limited_end_seconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getNovel_content() {
        return this.novel_content;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getShare_text() {
        return this.share_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getPic_count() {
        return this.pic_count;
    }

    @Nullable
    public final List<String> component31() {
        return this.grade_tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getGrade_content() {
        return this.grade_content;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
    }

    @Nullable
    public final AdvUnlockEntity component35() {
        return this.advUnlock;
    }

    @Nullable
    public final List<String> component36() {
        return this.adv_unlock_chapters;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getWord_count() {
        return this.word_count;
    }

    @NotNull
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final SpannableStringBuilder getBuilder() {
        return this.builder;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChapter_name() {
        return this.chapter_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getContent_hash() {
        return this.content_hash;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final int getUnlock_type() {
        return this.unlock_type;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getAuto_unlock_switch() {
        return this.auto_unlock_switch;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getUnlock_yen_price() {
        return this.unlock_yen_price;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final VipOffButtonInfo getVip_off_button() {
        return this.vip_off_button;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getVip_unlimited_read_text() {
        return this.vip_unlimited_read_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final BookChapterOfflinePopup getOffline_popup() {
        return this.offline_popup;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final int getIs_vip_unlock() {
        return this.is_vip_unlock;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChapter_cover() {
        return this.chapter_cover;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIs_like() {
        return this.is_like;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCollect_num() {
        return this.collect_num;
    }

    @NotNull
    public final ReportBean convertEntityToReportConfig() {
        ReportBean reportBean = new ReportBean();
        reportBean.setBookId(this.book_id);
        reportBean.setChapterId(this.chapter_id);
        reportBean.setChapterOrderId(Integer.valueOf(this.sequence));
        reportBean.setTBookId(this.t_book_id);
        return reportBean;
    }

    @NotNull
    public final AdReportInfo convertToAdReportInfo() {
        AdReportInfo adReportInfo = new AdReportInfo();
        adReportInfo.setStoryId(this.book_id);
        adReportInfo.setChapterId(this.chapter_id);
        adReportInfo.setChapOrder(this.sequence);
        String str = this.t_book_id;
        if (str == null) {
            str = "";
        }
        adReportInfo.setTBookId(str);
        return adReportInfo;
    }

    @NotNull
    public final BookChapterEntity copy(@NotNull String book_id, @NotNull String chapter_id, @Nullable String book_title, @Nullable String chapter_name, @Nullable String chapter_cover, int status, int is_like, int is_collect, long collect_num, long like_num, int lock_status, @Nullable List<ComicUrl> comic_pics, @Nullable String prev_chapter_id, @Nullable String next_chapter_id, @Nullable String volume_id, @Nullable String volume_name, @Nullable String book_pic, int sequence, @Nullable String t_book_id, @Nullable String book_share_url, int is_auto, int unlock_coins, int limited_status, int original_unlock_coins, @Nullable String discount_rate_text, long limited_end_seconds, @Nullable String novel_content, int chapter_count, @Nullable String share_text, int pic_count, @Nullable List<String> grade_tag, @Nullable String grade_content, int adult_content_remind, @Nullable String adult_content_remind_text, @Nullable AdvUnlockEntity advUnlock, @Nullable List<String> adv_unlock_chapters, int word_count, @NotNull SpannableStringBuilder builder, @Nullable Account account, @Nullable String content_hash, int unlock_type, boolean auto_unlock_switch, @Nullable String unlock_yen_price, @Nullable VipOffButtonInfo vip_off_button, @Nullable String vip_unlimited_read_text, @Nullable BookChapterOfflinePopup offline_popup, int is_vip_unlock) {
        book_id.getClass();
        chapter_id.getClass();
        builder.getClass();
        return new BookChapterEntity(book_id, chapter_id, book_title, chapter_name, chapter_cover, status, is_like, is_collect, collect_num, like_num, lock_status, comic_pics, prev_chapter_id, next_chapter_id, volume_id, volume_name, book_pic, sequence, t_book_id, book_share_url, is_auto, unlock_coins, limited_status, original_unlock_coins, discount_rate_text, limited_end_seconds, novel_content, chapter_count, share_text, pic_count, grade_tag, grade_content, adult_content_remind, adult_content_remind_text, advUnlock, adv_unlock_chapters, word_count, builder, account, content_hash, unlock_type, auto_unlock_switch, unlock_yen_price, vip_off_button, vip_unlimited_read_text, offline_popup, is_vip_unlock);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookChapterEntity)) {
            return false;
        }
        BookChapterEntity bookChapterEntity = (BookChapterEntity) other;
        return Intrinsics.b(this.book_id, bookChapterEntity.book_id) && Intrinsics.b(this.chapter_id, bookChapterEntity.chapter_id) && Intrinsics.b(this.book_title, bookChapterEntity.book_title) && Intrinsics.b(this.chapter_name, bookChapterEntity.chapter_name) && Intrinsics.b(this.chapter_cover, bookChapterEntity.chapter_cover) && this.status == bookChapterEntity.status && this.is_like == bookChapterEntity.is_like && this.is_collect == bookChapterEntity.is_collect && this.collect_num == bookChapterEntity.collect_num && this.like_num == bookChapterEntity.like_num && this.lock_status == bookChapterEntity.lock_status && Intrinsics.b(this.comic_pics, bookChapterEntity.comic_pics) && Intrinsics.b(this.prev_chapter_id, bookChapterEntity.prev_chapter_id) && Intrinsics.b(this.next_chapter_id, bookChapterEntity.next_chapter_id) && Intrinsics.b(this.volume_id, bookChapterEntity.volume_id) && Intrinsics.b(this.volume_name, bookChapterEntity.volume_name) && Intrinsics.b(this.book_pic, bookChapterEntity.book_pic) && this.sequence == bookChapterEntity.sequence && Intrinsics.b(this.t_book_id, bookChapterEntity.t_book_id) && Intrinsics.b(this.book_share_url, bookChapterEntity.book_share_url) && this.is_auto == bookChapterEntity.is_auto && this.unlock_coins == bookChapterEntity.unlock_coins && this.limited_status == bookChapterEntity.limited_status && this.original_unlock_coins == bookChapterEntity.original_unlock_coins && Intrinsics.b(this.discount_rate_text, bookChapterEntity.discount_rate_text) && this.limited_end_seconds == bookChapterEntity.limited_end_seconds && Intrinsics.b(this.novel_content, bookChapterEntity.novel_content) && this.chapter_count == bookChapterEntity.chapter_count && Intrinsics.b(this.share_text, bookChapterEntity.share_text) && this.pic_count == bookChapterEntity.pic_count && Intrinsics.b(this.grade_tag, bookChapterEntity.grade_tag) && Intrinsics.b(this.grade_content, bookChapterEntity.grade_content) && this.adult_content_remind == bookChapterEntity.adult_content_remind && Intrinsics.b(this.adult_content_remind_text, bookChapterEntity.adult_content_remind_text) && Intrinsics.b(this.advUnlock, bookChapterEntity.advUnlock) && Intrinsics.b(this.adv_unlock_chapters, bookChapterEntity.adv_unlock_chapters) && this.word_count == bookChapterEntity.word_count && Intrinsics.b(this.builder, bookChapterEntity.builder) && Intrinsics.b(this.account, bookChapterEntity.account) && Intrinsics.b(this.content_hash, bookChapterEntity.content_hash) && this.unlock_type == bookChapterEntity.unlock_type && this.auto_unlock_switch == bookChapterEntity.auto_unlock_switch && Intrinsics.b(this.unlock_yen_price, bookChapterEntity.unlock_yen_price) && Intrinsics.b(this.vip_off_button, bookChapterEntity.vip_off_button) && Intrinsics.b(this.vip_unlimited_read_text, bookChapterEntity.vip_unlimited_read_text) && Intrinsics.b(this.offline_popup, bookChapterEntity.offline_popup) && this.is_vip_unlock == bookChapterEntity.is_vip_unlock;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    @Nullable
    public final String getAdult_content_remind_text() {
        return this.adult_content_remind_text;
    }

    @Nullable
    public final AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    @Nullable
    public final List<String> getAdv_unlock_chapters() {
        return this.adv_unlock_chapters;
    }

    public final boolean getAuto_unlock_switch() {
        return this.auto_unlock_switch;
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

    @NotNull
    public final SpannableStringBuilder getBuilder() {
        return this.builder;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final String getChapter_cover() {
        return this.chapter_cover;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    public final String getChapter_name() {
        return this.chapter_name;
    }

    public final long getCollect_num() {
        return this.collect_num;
    }

    @Nullable
    public final List<ComicUrl> getComic_pics() {
        return this.comic_pics;
    }

    @Nullable
    public final String getContent_hash() {
        return this.content_hash;
    }

    @Nullable
    public final String getDiscount_rate_text() {
        return this.discount_rate_text;
    }

    @Nullable
    public final String getGrade_content() {
        return this.grade_content;
    }

    @Nullable
    public final List<String> getGrade_tag() {
        return this.grade_tag;
    }

    public final long getLike_num() {
        return this.like_num;
    }

    public final long getLimitedEndTime() {
        return this.limitedEndTime;
    }

    public final long getLimited_end_seconds() {
        return this.limited_end_seconds;
    }

    public final int getLimited_status() {
        return this.limited_status;
    }

    public final int getLock_status() {
        return this.lock_status;
    }

    @Nullable
    public final String getNext_chapter_id() {
        return this.next_chapter_id;
    }

    @Nullable
    public final String getNovel_content() {
        return this.novel_content;
    }

    @Nullable
    public final BookChapterOfflinePopup getOffline_popup() {
        return this.offline_popup;
    }

    public final int getOriginal_unlock_coins() {
        return this.original_unlock_coins;
    }

    public final int getPic_count() {
        return this.pic_count;
    }

    @Nullable
    public final String getPrev_chapter_id() {
        return this.prev_chapter_id;
    }

    public final int getSequence() {
        return this.sequence;
    }

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    public final int getUnlock_coins() {
        return this.unlock_coins;
    }

    public final int getUnlock_type() {
        return this.unlock_type;
    }

    @Nullable
    public final String getUnlock_yen_price() {
        return this.unlock_yen_price;
    }

    @Nullable
    public final VipOffButtonInfo getVip_off_button() {
        return this.vip_off_button;
    }

    @Nullable
    public final String getVip_unlimited_read_text() {
        return this.vip_unlimited_read_text;
    }

    @Nullable
    public final String getVolume_id() {
        return this.volume_id;
    }

    @Nullable
    public final String getVolume_name() {
        return this.volume_name;
    }

    public final int getWord_count() {
        return this.word_count;
    }

    public int hashCode() {
        int iD = y02.d(this.book_id.hashCode() * 31, 31, this.chapter_id);
        String str = this.book_title;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.chapter_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chapter_cover;
        int iD2 = ij6.d(this.lock_status, y02.c(y02.c(ij6.d(this.is_collect, ij6.d(this.is_like, ij6.d(this.status, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31), 31, this.collect_num), 31, this.like_num), 31);
        List<ComicUrl> list = this.comic_pics;
        int iHashCode3 = (iD2 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.prev_chapter_id;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.next_chapter_id;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.volume_id;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.volume_name;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.book_pic;
        int iD3 = ij6.d(this.sequence, (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31, 31);
        String str9 = this.t_book_id;
        int iHashCode8 = (iD3 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.book_share_url;
        int iD4 = ij6.d(this.original_unlock_coins, ij6.d(this.limited_status, ij6.d(this.unlock_coins, ij6.d(this.is_auto, (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31, 31), 31), 31), 31);
        String str11 = this.discount_rate_text;
        int iC = y02.c((iD4 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.limited_end_seconds);
        String str12 = this.novel_content;
        int iD5 = ij6.d(this.chapter_count, (iC + (str12 == null ? 0 : str12.hashCode())) * 31, 31);
        String str13 = this.share_text;
        int iD6 = ij6.d(this.pic_count, (iD5 + (str13 == null ? 0 : str13.hashCode())) * 31, 31);
        List<String> list2 = this.grade_tag;
        int iHashCode9 = (iD6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str14 = this.grade_content;
        int iD7 = ij6.d(this.adult_content_remind, (iHashCode9 + (str14 == null ? 0 : str14.hashCode())) * 31, 31);
        String str15 = this.adult_content_remind_text;
        int iHashCode10 = (iD7 + (str15 == null ? 0 : str15.hashCode())) * 31;
        AdvUnlockEntity advUnlockEntity = this.advUnlock;
        int iHashCode11 = (iHashCode10 + (advUnlockEntity == null ? 0 : advUnlockEntity.hashCode())) * 31;
        List<String> list3 = this.adv_unlock_chapters;
        int iHashCode12 = (this.builder.hashCode() + ij6.d(this.word_count, (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31, 31)) * 31;
        Account account = this.account;
        int iHashCode13 = (iHashCode12 + (account == null ? 0 : account.hashCode())) * 31;
        String str16 = this.content_hash;
        int iA = qub.a(ij6.d(this.unlock_type, (iHashCode13 + (str16 == null ? 0 : str16.hashCode())) * 31, 31), 31, this.auto_unlock_switch);
        String str17 = this.unlock_yen_price;
        int iHashCode14 = (iA + (str17 == null ? 0 : str17.hashCode())) * 31;
        VipOffButtonInfo vipOffButtonInfo = this.vip_off_button;
        int iHashCode15 = (iHashCode14 + (vipOffButtonInfo == null ? 0 : vipOffButtonInfo.hashCode())) * 31;
        String str18 = this.vip_unlimited_read_text;
        int iHashCode16 = (iHashCode15 + (str18 == null ? 0 : str18.hashCode())) * 31;
        BookChapterOfflinePopup bookChapterOfflinePopup = this.offline_popup;
        return Integer.hashCode(this.is_vip_unlock) + ((iHashCode16 + (bookChapterOfflinePopup != null ? bookChapterOfflinePopup.hashCode() : 0)) * 31);
    }

    public final boolean isAdultLeveAgree() {
        return this.adult_content_remind == 0;
    }

    /* JADX INFO: renamed from: isDbData, reason: from getter */
    public final boolean getIsDbData() {
        return this.isDbData;
    }

    public final boolean isReadEnable() {
        return this.lock_status != 1;
    }

    public final int is_auto() {
        return this.is_auto;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final int is_like() {
        return this.is_like;
    }

    public final int is_vip_unlock() {
        return this.is_vip_unlock;
    }

    @Override // defpackage.on4
    public int serialNumber() {
        return this.sequence;
    }

    public final void setAdult_content_remind(int i2) {
        this.adult_content_remind = i2;
    }

    public final void setAdvUnlock(@Nullable AdvUnlockEntity advUnlockEntity) {
        this.advUnlock = advUnlockEntity;
    }

    public final void setBuilder(@NotNull SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.getClass();
        this.builder = spannableStringBuilder;
    }

    public final void setCollect_num(long j) {
        this.collect_num = j;
    }

    public final void setDbData(boolean z) {
        this.isDbData = z;
    }

    public final void setLike_num(long j) {
        this.like_num = j;
    }

    public final void setLimitedEndTime(long j) {
        this.limitedEndTime = j;
    }

    public final void setLimited_end_seconds(long j) {
        this.limited_end_seconds = j;
    }

    public final void setLimited_status(int i2) {
        this.limited_status = i2;
    }

    public final void setLock_status(int i2) {
        this.lock_status = i2;
    }

    public final void set_auto(int i2) {
        this.is_auto = i2;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    public final void set_like(int i2) {
        this.is_like = i2;
    }

    @Override // defpackage.on4
    @NotNull
    public String tBookId() {
        String str = this.t_book_id;
        return str == null ? "" : str;
    }

    @NotNull
    public final byte[] toGzipData() throws IOException {
        byte[] bArrQ = rv.q(qc4.a.toJson(this));
        bArrQ.getClass();
        return bArrQ;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.chapter_id;
        String str3 = this.book_title;
        String str4 = this.chapter_name;
        String str5 = this.chapter_cover;
        int i2 = this.status;
        int i3 = this.is_like;
        int i4 = this.is_collect;
        long j = this.collect_num;
        long j2 = this.like_num;
        int i5 = this.lock_status;
        List<ComicUrl> list = this.comic_pics;
        String str6 = this.prev_chapter_id;
        String str7 = this.next_chapter_id;
        String str8 = this.volume_id;
        String str9 = this.volume_name;
        String str10 = this.book_pic;
        int i6 = this.sequence;
        String str11 = this.t_book_id;
        String str12 = this.book_share_url;
        int i7 = this.is_auto;
        int i8 = this.unlock_coins;
        int i9 = this.limited_status;
        int i10 = this.original_unlock_coins;
        String str13 = this.discount_rate_text;
        long j3 = this.limited_end_seconds;
        String str14 = this.novel_content;
        int i11 = this.chapter_count;
        String str15 = this.share_text;
        int i12 = this.pic_count;
        List<String> list2 = this.grade_tag;
        String str16 = this.grade_content;
        int i13 = this.adult_content_remind;
        String str17 = this.adult_content_remind_text;
        AdvUnlockEntity advUnlockEntity = this.advUnlock;
        List<String> list3 = this.adv_unlock_chapters;
        int i14 = this.word_count;
        SpannableStringBuilder spannableStringBuilder = this.builder;
        Account account = this.account;
        String str18 = this.content_hash;
        int i15 = this.unlock_type;
        boolean z = this.auto_unlock_switch;
        String str19 = this.unlock_yen_price;
        VipOffButtonInfo vipOffButtonInfo = this.vip_off_button;
        String str20 = this.vip_unlimited_read_text;
        BookChapterOfflinePopup bookChapterOfflinePopup = this.offline_popup;
        int i16 = this.is_vip_unlock;
        StringBuilder sbO = dv9.o("BookChapterEntity(book_id=", str, ", chapter_id=", str2, ", book_title=");
        dv9.x(sbO, str3, ", chapter_name=", str4, ", chapter_cover=");
        yz0.l(i2, str5, ", status=", ", is_like=", sbO);
        dv9.r(i3, i4, ", is_collect=", ", collect_num=", sbO);
        sbO.append(j);
        ij6.y(sbO, j2, ", like_num=", ", lock_status=");
        sbO.append(i5);
        sbO.append(", comic_pics=");
        sbO.append(list);
        sbO.append(", prev_chapter_id=");
        dv9.x(sbO, str6, ", next_chapter_id=", str7, ", volume_id=");
        dv9.x(sbO, str8, ", volume_name=", str9, ", book_pic=");
        yz0.l(i6, str10, ", sequence=", ", t_book_id=", sbO);
        dv9.x(sbO, str11, ", book_share_url=", str12, ", is_auto=");
        dv9.r(i7, i8, ", unlock_coins=", ", limited_status=", sbO);
        dv9.r(i9, i10, ", original_unlock_coins=", ", discount_rate_text=", sbO);
        qub.y(sbO, str13, ", limited_end_seconds=", j3);
        do3.p(i11, ", novel_content=", str14, ", chapter_count=", sbO);
        do3.p(i12, ", share_text=", str15, ", pic_count=", sbO);
        sbO.append(", grade_tag=");
        sbO.append(list2);
        sbO.append(", grade_content=");
        sbO.append(str16);
        v10.r(i13, ", adult_content_remind=", ", adult_content_remind_text=", str17, sbO);
        sbO.append(", advUnlock=");
        sbO.append(advUnlockEntity);
        sbO.append(", adv_unlock_chapters=");
        sbO.append(list3);
        sbO.append(", word_count=");
        sbO.append(i14);
        sbO.append(", builder=");
        sbO.append((Object) spannableStringBuilder);
        sbO.append(", account=");
        sbO.append(account);
        sbO.append(", content_hash=");
        sbO.append(str18);
        sbO.append(", unlock_type=");
        sbO.append(i15);
        sbO.append(", auto_unlock_switch=");
        sbO.append(z);
        sbO.append(", unlock_yen_price=");
        sbO.append(str19);
        sbO.append(", vip_off_button=");
        sbO.append(vipOffButtonInfo);
        sbO.append(", vip_unlimited_read_text=");
        sbO.append(str20);
        sbO.append(", offline_popup=");
        sbO.append(bookChapterOfflinePopup);
        return v10.i(sbO, ", is_vip_unlock=", i16, ")");
    }

    public BookChapterEntity(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, int i4, long j, long j2, int i5, @Nullable List<ComicUrl> list, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, int i6, @Nullable String str11, @Nullable String str12, int i7, int i8, int i9, int i10, @Nullable String str13, long j3, @Nullable String str14, int i11, @Nullable String str15, int i12, @Nullable List<String> list2, @Nullable String str16, int i13, @Nullable String str17, @Nullable AdvUnlockEntity advUnlockEntity, @Nullable List<String> list3, int i14, @NotNull SpannableStringBuilder spannableStringBuilder, @Nullable Account account, @Nullable String str18, int i15, boolean z, @Nullable String str19, @Nullable VipOffButtonInfo vipOffButtonInfo, @Nullable String str20, @Nullable BookChapterOfflinePopup bookChapterOfflinePopup, int i16) {
        str.getClass();
        str2.getClass();
        spannableStringBuilder.getClass();
        this.book_id = str;
        this.chapter_id = str2;
        this.book_title = str3;
        this.chapter_name = str4;
        this.chapter_cover = str5;
        this.status = i2;
        this.is_like = i3;
        this.is_collect = i4;
        this.collect_num = j;
        this.like_num = j2;
        this.lock_status = i5;
        this.comic_pics = list;
        this.prev_chapter_id = str6;
        this.next_chapter_id = str7;
        this.volume_id = str8;
        this.volume_name = str9;
        this.book_pic = str10;
        this.sequence = i6;
        this.t_book_id = str11;
        this.book_share_url = str12;
        this.is_auto = i7;
        this.unlock_coins = i8;
        this.limited_status = i9;
        this.original_unlock_coins = i10;
        this.discount_rate_text = str13;
        this.limited_end_seconds = j3;
        this.novel_content = str14;
        this.chapter_count = i11;
        this.share_text = str15;
        this.pic_count = i12;
        this.grade_tag = list2;
        this.grade_content = str16;
        this.adult_content_remind = i13;
        this.adult_content_remind_text = str17;
        this.advUnlock = advUnlockEntity;
        this.adv_unlock_chapters = list3;
        this.word_count = i14;
        this.builder = spannableStringBuilder;
        this.account = account;
        this.content_hash = str18;
        this.unlock_type = i15;
        this.auto_unlock_switch = z;
        this.unlock_yen_price = str19;
        this.vip_off_button = vipOffButtonInfo;
        this.vip_unlimited_read_text = str20;
        this.offline_popup = bookChapterOfflinePopup;
        this.is_vip_unlock = i16;
    }
}
