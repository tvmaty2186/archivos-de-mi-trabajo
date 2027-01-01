package com.cms.ad.sdk.core;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/core/AdLoadInfo;", "", "unitList", "", "", "callback", "Lcom/cms/ad/sdk/core/LoadInfoCallback;", "<init>", "(Ljava/util/List;Lcom/cms/ad/sdk/core/LoadInfoCallback;)V", "getUnitList", "()Ljava/util/List;", "getCallback", "()Lcom/cms/ad/sdk/core/LoadInfoCallback;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdLoadInfo {

    @NotNull
    private final LoadInfoCallback callback;

    @NotNull
    private final List<String> unitList;

    public AdLoadInfo(@NotNull List<String> list, @NotNull LoadInfoCallback loadInfoCallback) {
        list.getClass();
        loadInfoCallback.getClass();
        this.unitList = list;
        this.callback = loadInfoCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdLoadInfo copy$default(AdLoadInfo adLoadInfo, List list, LoadInfoCallback loadInfoCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = adLoadInfo.unitList;
        }
        if ((i2 & 2) != 0) {
            loadInfoCallback = adLoadInfo.callback;
        }
        return adLoadInfo.copy(list, loadInfoCallback);
    }

    @NotNull
    public final List<String> component1() {
        return this.unitList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoadInfoCallback getCallback() {
        return this.callback;
    }

    @NotNull
    public final AdLoadInfo copy(@NotNull List<String> unitList, @NotNull LoadInfoCallback callback) {
        unitList.getClass();
        callback.getClass();
        return new AdLoadInfo(unitList, callback);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdLoadInfo)) {
            return false;
        }
        AdLoadInfo adLoadInfo = (AdLoadInfo) other;
        return Intrinsics.b(this.unitList, adLoadInfo.unitList) && Intrinsics.b(this.callback, adLoadInfo.callback);
    }

    @NotNull
    public final LoadInfoCallback getCallback() {
        return this.callback;
    }

    @NotNull
    public final List<String> getUnitList() {
        return this.unitList;
    }

    public int hashCode() {
        return this.callback.hashCode() + (this.unitList.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "AdLoadInfo(unitList=" + this.unitList + ", callback=" + this.callback + ')';
    }
}
