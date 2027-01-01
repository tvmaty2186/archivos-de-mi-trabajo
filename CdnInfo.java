package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.Expose;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010!\u001a\u00020\u0003H\u0096\u0080\u0004J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J+\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u000fHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CdnInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "cdn", "", "testPath", "enable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getCdn", "()Ljava/lang/String;", "getTestPath", "getEnable", "()Z", "type", "", "getType", "()I", "setType", "(I)V", "askTime", "", "getAskTime", "()J", "setAskTime", "(J)V", "downloadTime", "getDownloadTime", "setDownloadTime", "host", "getHost", "setHost", "(Ljava/lang/String;)V", "toString", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdnInfo extends BaseBean {

    @Expose(deserialize = false, serialize = false)
    private long askTime;

    @Nullable
    private final String cdn;

    @Expose(deserialize = false, serialize = false)
    private long downloadTime;
    private final boolean enable;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private String host;

    @Nullable
    private final String testPath;

    @Expose(deserialize = false, serialize = false)
    private int type;

    public CdnInfo(@Nullable String str, @Nullable String str2, boolean z) {
        this.cdn = str;
        this.testPath = str2;
        this.enable = z;
    }

    public static /* synthetic */ CdnInfo copy$default(CdnInfo cdnInfo, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdnInfo.cdn;
        }
        if ((i2 & 2) != 0) {
            str2 = cdnInfo.testPath;
        }
        if ((i2 & 4) != 0) {
            z = cdnInfo.enable;
        }
        return cdnInfo.copy(str, str2, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCdn() {
        return this.cdn;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTestPath() {
        return this.testPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final CdnInfo copy(@Nullable String cdn, @Nullable String testPath, boolean enable) {
        return new CdnInfo(cdn, testPath, enable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdnInfo)) {
            return false;
        }
        CdnInfo cdnInfo = (CdnInfo) other;
        return Intrinsics.b(this.cdn, cdnInfo.cdn) && Intrinsics.b(this.testPath, cdnInfo.testPath) && this.enable == cdnInfo.enable;
    }

    public final long getAskTime() {
        return this.askTime;
    }

    @Nullable
    public final String getCdn() {
        return this.cdn;
    }

    public final long getDownloadTime() {
        return this.downloadTime;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final String getTestPath() {
        return this.testPath;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.cdn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.testPath;
        return Boolean.hashCode(this.enable) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setAskTime(long j) {
        this.askTime = j;
    }

    public final void setDownloadTime(long j) {
        this.downloadTime = j;
    }

    public final void setHost(@Nullable String str) {
        this.host = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        String str = this.cdn;
        String str2 = this.testPath;
        boolean z = this.enable;
        int i2 = this.type;
        long j = this.askTime;
        long j2 = this.downloadTime;
        String str3 = this.host;
        StringBuilder sbO = dv9.o("CdnInfo(cdn=", str, ", testPath=", str2, ", enable=");
        sbO.append(z);
        sbO.append(", type=");
        sbO.append(i2);
        sbO.append(", askTime=");
        sbO.append(j);
        ij6.y(sbO, j2, ", downloadTime=", ", host=");
        return dv9.l(sbO, str3, ")");
    }
}
