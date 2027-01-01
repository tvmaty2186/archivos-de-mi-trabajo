package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/upload/StsInfoBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "securityToken", "", "accessKeyId", "accessKeySecret", "expiration", "", "regionId", "bucket", "endPoint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSecurityToken", "()Ljava/lang/String;", "setSecurityToken", "(Ljava/lang/String;)V", "getAccessKeyId", "setAccessKeyId", "getAccessKeySecret", "setAccessKeySecret", "getExpiration", "()I", "setExpiration", "(I)V", "getRegionId", "setRegionId", "getBucket", "setBucket", "getEndPoint", "setEndPoint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StsInfoBean extends BaseBean {

    @NotNull
    private String accessKeyId;

    @NotNull
    private String accessKeySecret;

    @NotNull
    private String bucket;

    @NotNull
    private String endPoint;
    private int expiration;

    @NotNull
    private String regionId;

    @NotNull
    private String securityToken;

    public StsInfoBean(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.securityToken = str;
        this.accessKeyId = str2;
        this.accessKeySecret = str3;
        this.expiration = i2;
        this.regionId = str4;
        this.bucket = str5;
        this.endPoint = str6;
    }

    public static /* synthetic */ StsInfoBean copy$default(StsInfoBean stsInfoBean, String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = stsInfoBean.securityToken;
        }
        if ((i3 & 2) != 0) {
            str2 = stsInfoBean.accessKeyId;
        }
        if ((i3 & 4) != 0) {
            str3 = stsInfoBean.accessKeySecret;
        }
        if ((i3 & 8) != 0) {
            i2 = stsInfoBean.expiration;
        }
        if ((i3 & 16) != 0) {
            str4 = stsInfoBean.regionId;
        }
        if ((i3 & 32) != 0) {
            str5 = stsInfoBean.bucket;
        }
        if ((i3 & 64) != 0) {
            str6 = stsInfoBean.endPoint;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return stsInfoBean.copy(str, str2, str10, i2, str9, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSecurityToken() {
        return this.securityToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpiration() {
        return this.expiration;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBucket() {
        return this.bucket;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndPoint() {
        return this.endPoint;
    }

    @NotNull
    public final StsInfoBean copy(@NotNull String securityToken, @NotNull String accessKeyId, @NotNull String accessKeySecret, int expiration, @NotNull String regionId, @NotNull String bucket, @NotNull String endPoint) {
        do3.r(securityToken, accessKeyId, accessKeySecret, regionId, bucket);
        endPoint.getClass();
        return new StsInfoBean(securityToken, accessKeyId, accessKeySecret, expiration, regionId, bucket, endPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StsInfoBean)) {
            return false;
        }
        StsInfoBean stsInfoBean = (StsInfoBean) other;
        return Intrinsics.b(this.securityToken, stsInfoBean.securityToken) && Intrinsics.b(this.accessKeyId, stsInfoBean.accessKeyId) && Intrinsics.b(this.accessKeySecret, stsInfoBean.accessKeySecret) && this.expiration == stsInfoBean.expiration && Intrinsics.b(this.regionId, stsInfoBean.regionId) && Intrinsics.b(this.bucket, stsInfoBean.bucket) && Intrinsics.b(this.endPoint, stsInfoBean.endPoint);
    }

    @NotNull
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    @NotNull
    public final String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    @NotNull
    public final String getBucket() {
        return this.bucket;
    }

    @NotNull
    public final String getEndPoint() {
        return this.endPoint;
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
        return this.endPoint.hashCode() + y02.d(y02.d(ij6.d(this.expiration, y02.d(y02.d(this.securityToken.hashCode() * 31, 31, this.accessKeyId), 31, this.accessKeySecret), 31), 31, this.regionId), 31, this.bucket);
    }

    public final void setAccessKeyId(@NotNull String str) {
        str.getClass();
        this.accessKeyId = str;
    }

    public final void setAccessKeySecret(@NotNull String str) {
        str.getClass();
        this.accessKeySecret = str;
    }

    public final void setBucket(@NotNull String str) {
        str.getClass();
        this.bucket = str;
    }

    public final void setEndPoint(@NotNull String str) {
        str.getClass();
        this.endPoint = str;
    }

    public final void setExpiration(int i2) {
        this.expiration = i2;
    }

    public final void setRegionId(@NotNull String str) {
        str.getClass();
        this.regionId = str;
    }

    public final void setSecurityToken(@NotNull String str) {
        str.getClass();
        this.securityToken = str;
    }

    @NotNull
    public String toString() {
        String str = this.securityToken;
        String str2 = this.accessKeyId;
        String str3 = this.accessKeySecret;
        int i2 = this.expiration;
        String str4 = this.regionId;
        String str5 = this.bucket;
        String str6 = this.endPoint;
        StringBuilder sbO = dv9.o("StsInfoBean(securityToken=", str, ", accessKeyId=", str2, ", accessKeySecret=");
        yz0.l(i2, str3, ", expiration=", ", regionId=", sbO);
        dv9.x(sbO, str4, ", bucket=", str5, ", endPoint=");
        return dv9.l(sbO, str6, ")");
    }
}
