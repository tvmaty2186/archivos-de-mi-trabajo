package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/bean/StsInfoEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "accessKeyId", "", "accessKeySecret", "expiration", "", "securityToken", "regionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAccessKeyId", "()Ljava/lang/String;", "getAccessKeySecret", "getExpiration", "()I", "getSecurityToken", "getRegionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StsInfoEntity extends BaseBean {

    @NotNull
    private final String accessKeyId;

    @NotNull
    private final String accessKeySecret;
    private final int expiration;

    @NotNull
    private final String regionId;

    @NotNull
    private final String securityToken;

    public StsInfoEntity(@NotNull String str, @NotNull String str2, int i2, @NotNull String str3, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.accessKeyId = str;
        this.accessKeySecret = str2;
        this.expiration = i2;
        this.securityToken = str3;
        this.regionId = str4;
    }

    public static /* synthetic */ StsInfoEntity copy$default(StsInfoEntity stsInfoEntity, String str, String str2, int i2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = stsInfoEntity.accessKeyId;
        }
        if ((i3 & 2) != 0) {
            str2 = stsInfoEntity.accessKeySecret;
        }
        if ((i3 & 4) != 0) {
            i2 = stsInfoEntity.expiration;
        }
        if ((i3 & 8) != 0) {
            str3 = stsInfoEntity.securityToken;
        }
        if ((i3 & 16) != 0) {
            str4 = stsInfoEntity.regionId;
        }
        String str5 = str4;
        int i4 = i2;
        return stsInfoEntity.copy(str, str2, i4, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getExpiration() {
        return this.expiration;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecurityToken() {
        return this.securityToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final StsInfoEntity copy(@NotNull String accessKeyId, @NotNull String accessKeySecret, int expiration, @NotNull String securityToken, @NotNull String regionId) {
        accessKeyId.getClass();
        accessKeySecret.getClass();
        securityToken.getClass();
        regionId.getClass();
        return new StsInfoEntity(accessKeyId, accessKeySecret, expiration, securityToken, regionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StsInfoEntity)) {
            return false;
        }
        StsInfoEntity stsInfoEntity = (StsInfoEntity) other;
        return Intrinsics.b(this.accessKeyId, stsInfoEntity.accessKeyId) && Intrinsics.b(this.accessKeySecret, stsInfoEntity.accessKeySecret) && this.expiration == stsInfoEntity.expiration && Intrinsics.b(this.securityToken, stsInfoEntity.securityToken) && Intrinsics.b(this.regionId, stsInfoEntity.regionId);
    }

    @NotNull
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    @NotNull
    public final String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    public final int getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final String getSecurityToken() {
        return this.securityToken;
    }

    public int hashCode() {
        return this.regionId.hashCode() + y02.d(ij6.d(this.expiration, y02.d(this.accessKeyId.hashCode() * 31, 31, this.accessKeySecret), 31), 31, this.securityToken);
    }

    @NotNull
    public String toString() {
        String str = this.accessKeyId;
        String str2 = this.accessKeySecret;
        int i2 = this.expiration;
        String str3 = this.securityToken;
        String str4 = this.regionId;
        StringBuilder sbO = dv9.o("StsInfoEntity(accessKeyId=", str, ", accessKeySecret=", str2, ", expiration=");
        y02.p(i2, ", securityToken=", str3, ", regionId=", sbO);
        return dv9.l(sbO, str4, ")");
    }
}
