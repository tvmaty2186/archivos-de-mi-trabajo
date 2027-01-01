package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "clear_bgm_frame", "", "list", "", "Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmInfo;", "<init>", "(ILjava/util/List;)V", "getClear_bgm_frame", "()I", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BgmEntity extends BaseBean {
    private final int clear_bgm_frame;

    @Nullable
    private final List<BgmInfo> list;

    public BgmEntity(int i2, @Nullable List<BgmInfo> list) {
        this.clear_bgm_frame = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BgmEntity copy$default(BgmEntity bgmEntity, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = bgmEntity.clear_bgm_frame;
        }
        if ((i3 & 2) != 0) {
            list = bgmEntity.list;
        }
        return bgmEntity.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getClear_bgm_frame() {
        return this.clear_bgm_frame;
    }

    @Nullable
    public final List<BgmInfo> component2() {
        return this.list;
    }

    @NotNull
    public final BgmEntity copy(int clear_bgm_frame, @Nullable List<BgmInfo> list) {
        return new BgmEntity(clear_bgm_frame, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BgmEntity)) {
            return false;
        }
        BgmEntity bgmEntity = (BgmEntity) other;
        return this.clear_bgm_frame == bgmEntity.clear_bgm_frame && Intrinsics.b(this.list, bgmEntity.list);
    }

    public final int getClear_bgm_frame() {
        return this.clear_bgm_frame;
    }

    @Nullable
    public final List<BgmInfo> getList() {
        return this.list;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.clear_bgm_frame) * 31;
        List<BgmInfo> list = this.list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "BgmEntity(clear_bgm_frame=" + this.clear_bgm_frame + ", list=" + this.list + ")";
    }
}
