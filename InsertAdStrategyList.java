package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "strategy_version", "", "adv_unlock_chapter_id", "list", "", "Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStrategy_version", "()Ljava/lang/String;", "getAdv_unlock_chapter_id", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InsertAdStrategyList extends BaseBean {

    @Nullable
    private final String adv_unlock_chapter_id;

    @Nullable
    private final List<InsertAdStrategy> list;

    @Nullable
    private final String strategy_version;

    public /* synthetic */ InsertAdStrategyList(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsertAdStrategyList copy$default(InsertAdStrategyList insertAdStrategyList, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = insertAdStrategyList.strategy_version;
        }
        if ((i2 & 2) != 0) {
            str2 = insertAdStrategyList.adv_unlock_chapter_id;
        }
        if ((i2 & 4) != 0) {
            list = insertAdStrategyList.list;
        }
        return insertAdStrategyList.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStrategy_version() {
        return this.strategy_version;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdv_unlock_chapter_id() {
        return this.adv_unlock_chapter_id;
    }

    @Nullable
    public final List<InsertAdStrategy> component3() {
        return this.list;
    }

    @NotNull
    public final InsertAdStrategyList copy(@Nullable String strategy_version, @Nullable String adv_unlock_chapter_id, @Nullable List<InsertAdStrategy> list) {
        return new InsertAdStrategyList(strategy_version, adv_unlock_chapter_id, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsertAdStrategyList)) {
            return false;
        }
        InsertAdStrategyList insertAdStrategyList = (InsertAdStrategyList) other;
        return Intrinsics.b(this.strategy_version, insertAdStrategyList.strategy_version) && Intrinsics.b(this.adv_unlock_chapter_id, insertAdStrategyList.adv_unlock_chapter_id) && Intrinsics.b(this.list, insertAdStrategyList.list);
    }

    @Nullable
    public final String getAdv_unlock_chapter_id() {
        return this.adv_unlock_chapter_id;
    }

    @Nullable
    public final List<InsertAdStrategy> getList() {
        return this.list;
    }

    @Nullable
    public final String getStrategy_version() {
        return this.strategy_version;
    }

    public int hashCode() {
        String str = this.strategy_version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.adv_unlock_chapter_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<InsertAdStrategy> list = this.list;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.strategy_version;
        String str2 = this.adv_unlock_chapter_id;
        return dv9.m(dv9.o("InsertAdStrategyList(strategy_version=", str, ", adv_unlock_chapter_id=", str2, ", list="), this.list, ")");
    }

    public InsertAdStrategyList(@Nullable String str, @Nullable String str2, @Nullable List<InsertAdStrategy> list) {
        this.strategy_version = str;
        this.adv_unlock_chapter_id = str2;
        this.list = list;
    }

    public InsertAdStrategyList() {
        this(null, null, null, 7, null);
    }
}
