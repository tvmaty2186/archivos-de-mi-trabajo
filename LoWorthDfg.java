package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/LoWorthDfg;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "ad_mode", "", "start_episode", "end_episode", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/player/bean/LoConfig;", "Lkotlin/collections/ArrayList;", "<init>", "(IIILjava/util/ArrayList;)V", "getAd_mode", "()I", "setAd_mode", "(I)V", "getStart_episode", "setStart_episode", "getEnd_episode", "setEnd_episode", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoWorthDfg extends BaseBean {
    private int ad_mode;
    private int end_episode;

    @NotNull
    private ArrayList<LoConfig> list;
    private int start_episode;

    public /* synthetic */ LoWorthDfg(int i2, int i3, int i4, ArrayList arrayList, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 1 : i2, (i5 & 2) != 0 ? 3 : i3, (i5 & 4) != 0 ? 1000 : i4, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoWorthDfg copy$default(LoWorthDfg loWorthDfg, int i2, int i3, int i4, ArrayList arrayList, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = loWorthDfg.ad_mode;
        }
        if ((i5 & 2) != 0) {
            i3 = loWorthDfg.start_episode;
        }
        if ((i5 & 4) != 0) {
            i4 = loWorthDfg.end_episode;
        }
        if ((i5 & 8) != 0) {
            arrayList = loWorthDfg.list;
        }
        return loWorthDfg.copy(i2, i3, i4, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAd_mode() {
        return this.ad_mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStart_episode() {
        return this.start_episode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEnd_episode() {
        return this.end_episode;
    }

    @NotNull
    public final ArrayList<LoConfig> component4() {
        return this.list;
    }

    @NotNull
    public final LoWorthDfg copy(int ad_mode, int start_episode, int end_episode, @NotNull ArrayList<LoConfig> list) {
        list.getClass();
        return new LoWorthDfg(ad_mode, start_episode, end_episode, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoWorthDfg)) {
            return false;
        }
        LoWorthDfg loWorthDfg = (LoWorthDfg) other;
        return this.ad_mode == loWorthDfg.ad_mode && this.start_episode == loWorthDfg.start_episode && this.end_episode == loWorthDfg.end_episode && Intrinsics.b(this.list, loWorthDfg.list);
    }

    public final int getAd_mode() {
        return this.ad_mode;
    }

    public final int getEnd_episode() {
        return this.end_episode;
    }

    @NotNull
    public final ArrayList<LoConfig> getList() {
        return this.list;
    }

    public final int getStart_episode() {
        return this.start_episode;
    }

    public int hashCode() {
        return this.list.hashCode() + ij6.d(this.end_episode, ij6.d(this.start_episode, Integer.hashCode(this.ad_mode) * 31, 31), 31);
    }

    public final void setAd_mode(int i2) {
        this.ad_mode = i2;
    }

    public final void setEnd_episode(int i2) {
        this.end_episode = i2;
    }

    public final void setList(@NotNull ArrayList<LoConfig> arrayList) {
        arrayList.getClass();
        this.list = arrayList;
    }

    public final void setStart_episode(int i2) {
        this.start_episode = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.ad_mode;
        int i3 = this.start_episode;
        int i4 = this.end_episode;
        ArrayList<LoConfig> arrayList = this.list;
        StringBuilder sbM = jl5.m(i2, i3, "LoWorthDfg(ad_mode=", ", start_episode=", ", end_episode=");
        sbM.append(i4);
        sbM.append(", list=");
        sbM.append(arrayList);
        sbM.append(")");
        return sbM.toString();
    }

    public LoWorthDfg(int i2, int i3, int i4, @NotNull ArrayList<LoConfig> arrayList) {
        arrayList.getClass();
        this.ad_mode = i2;
        this.start_episode = i3;
        this.end_episode = i4;
        this.list = arrayList;
    }
}
