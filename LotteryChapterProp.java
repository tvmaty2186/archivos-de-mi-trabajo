package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.a16;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u00010BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\"R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\"R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010\"¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", Keys.WebAuth.QUERY_SCOPE, NotificationCompat.CATEGORY_STATUS, "", "remaining_seconds", "consume_quantity", "remaining_quantity", "<init>", "(IIIJII)V", "component1", "()I", "component2", "component3", "component4", "()J", "component5", "component6", "copy", "(IIIJII)Lcom/newleaf/app/android/victor/player/bean/LotteryChapterProp;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "setType", "(I)V", "getScope", "setScope", "getStatus", "setStatus", "J", "getRemaining_seconds", "setRemaining_seconds", "(J)V", "getConsume_quantity", "setConsume_quantity", "getRemaining_quantity", "setRemaining_quantity", "Companion", "a16", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryChapterProp extends BaseBean {
    public static final int CONSUME_QUANTITY_USED = 1;

    @NotNull
    public static final a16 Companion = new a16();
    public static final int SCOPE_ALL_BOOKS = 2;
    public static final int SCOPE_CURRENT_BOOK = 1;
    public static final int STATUS_TIMING = 2;
    public static final int TYPE_CHAPTER_PASS = 2;
    public static final int TYPE_TIME_PASS = 1;
    private int consume_quantity;
    private int remaining_quantity;
    private long remaining_seconds;
    private int scope;
    private int status;
    private int type;

    public /* synthetic */ LotteryChapterProp(int i2, int i3, int i4, long j, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? 0 : i4, (i7 & 8) != 0 ? 0L : j, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }

    public static /* synthetic */ LotteryChapterProp copy$default(LotteryChapterProp lotteryChapterProp, int i2, int i3, int i4, long j, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = lotteryChapterProp.type;
        }
        if ((i7 & 2) != 0) {
            i3 = lotteryChapterProp.scope;
        }
        if ((i7 & 4) != 0) {
            i4 = lotteryChapterProp.status;
        }
        if ((i7 & 8) != 0) {
            j = lotteryChapterProp.remaining_seconds;
        }
        if ((i7 & 16) != 0) {
            i5 = lotteryChapterProp.consume_quantity;
        }
        if ((i7 & 32) != 0) {
            i6 = lotteryChapterProp.remaining_quantity;
        }
        long j2 = j;
        int i8 = i4;
        return lotteryChapterProp.copy(i2, i3, i8, j2, i5, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRemaining_seconds() {
        return this.remaining_seconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getConsume_quantity() {
        return this.consume_quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRemaining_quantity() {
        return this.remaining_quantity;
    }

    @NotNull
    public final LotteryChapterProp copy(int type, int scope, int status, long remaining_seconds, int consume_quantity, int remaining_quantity) {
        return new LotteryChapterProp(type, scope, status, remaining_seconds, consume_quantity, remaining_quantity);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryChapterProp)) {
            return false;
        }
        LotteryChapterProp lotteryChapterProp = (LotteryChapterProp) other;
        return this.type == lotteryChapterProp.type && this.scope == lotteryChapterProp.scope && this.status == lotteryChapterProp.status && this.remaining_seconds == lotteryChapterProp.remaining_seconds && this.consume_quantity == lotteryChapterProp.consume_quantity && this.remaining_quantity == lotteryChapterProp.remaining_quantity;
    }

    public final int getConsume_quantity() {
        return this.consume_quantity;
    }

    public final int getRemaining_quantity() {
        return this.remaining_quantity;
    }

    public final long getRemaining_seconds() {
        return this.remaining_seconds;
    }

    public final int getScope() {
        return this.scope;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.remaining_quantity) + ij6.d(this.consume_quantity, y02.c(ij6.d(this.status, ij6.d(this.scope, Integer.hashCode(this.type) * 31, 31), 31), 31, this.remaining_seconds), 31);
    }

    public final void setConsume_quantity(int i2) {
        this.consume_quantity = i2;
    }

    public final void setRemaining_quantity(int i2) {
        this.remaining_quantity = i2;
    }

    public final void setRemaining_seconds(long j) {
        this.remaining_seconds = j;
    }

    public final void setScope(int i2) {
        this.scope = i2;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.scope;
        int i4 = this.status;
        long j = this.remaining_seconds;
        int i5 = this.consume_quantity;
        int i6 = this.remaining_quantity;
        StringBuilder sbM = jl5.m(i2, i3, "LotteryChapterProp(type=", ", scope=", ", status=");
        sbM.append(i4);
        sbM.append(", remaining_seconds=");
        sbM.append(j);
        v10.p(i5, i6, ", consume_quantity=", ", remaining_quantity=", sbM);
        sbM.append(")");
        return sbM.toString();
    }

    public LotteryChapterProp(int i2, int i3, int i4, long j, int i5, int i6) {
        this.type = i2;
        this.scope = i3;
        this.status = i4;
        this.remaining_seconds = j;
        this.consume_quantity = i5;
        this.remaining_quantity = i6;
    }

    public LotteryChapterProp() {
        this(0, 0, 0, 0L, 0, 0, 63, null);
    }
}
