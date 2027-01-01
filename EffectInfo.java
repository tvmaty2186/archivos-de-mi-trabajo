package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/EffectInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "frame_start", "", "frame_end", "<init>", "(Ljava/lang/String;II)V", "getType", "()Ljava/lang/String;", "getFrame_start", "()I", "getFrame_end", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EffectInfo extends BaseBean {
    private final int frame_end;
    private final int frame_start;

    @Nullable
    private final String type;

    public EffectInfo(@Nullable String str, int i2, int i3) {
        this.type = str;
        this.frame_start = i2;
        this.frame_end = i3;
    }

    public static /* synthetic */ EffectInfo copy$default(EffectInfo effectInfo, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = effectInfo.type;
        }
        if ((i4 & 2) != 0) {
            i2 = effectInfo.frame_start;
        }
        if ((i4 & 4) != 0) {
            i3 = effectInfo.frame_end;
        }
        return effectInfo.copy(str, i2, i3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrame_start() {
        return this.frame_start;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFrame_end() {
        return this.frame_end;
    }

    @NotNull
    public final EffectInfo copy(@Nullable String type, int frame_start, int frame_end) {
        return new EffectInfo(type, frame_start, frame_end);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EffectInfo)) {
            return false;
        }
        EffectInfo effectInfo = (EffectInfo) other;
        return Intrinsics.b(this.type, effectInfo.type) && this.frame_start == effectInfo.frame_start && this.frame_end == effectInfo.frame_end;
    }

    public final int getFrame_end() {
        return this.frame_end;
    }

    public final int getFrame_start() {
        return this.frame_start;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        return Integer.hashCode(this.frame_end) + ij6.d(this.frame_start, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        int i2 = this.frame_start;
        return js1.k(v10.l(i2, "EffectInfo(type=", str, ", frame_start=", ", frame_end="), ")", this.frame_end);
    }
}
