package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.cb;
import defpackage.cd1;
import defpackage.jl5;
import defpackage.oz;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ,\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BackupInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playURL", "", "urlType", "", "Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;", "<init>", "(Ljava/lang/String;[Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;)V", "getPlayURL", "()Ljava/lang/String;", "setPlayURL", "(Ljava/lang/String;)V", "getUrlType", "()[Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;", "setUrlType", "([Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;)V", "[Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;", "getReportUrlType", "component1", "component2", "copy", "(Ljava/lang/String;[Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;)Lcom/newleaf/app/android/victor/bean/BackupInfo;", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BackupInfo extends BaseBean {

    @Nullable
    private String playURL;

    @Nullable
    private UrlTypeInfo[] urlType;

    public BackupInfo(@Nullable String str, @Nullable UrlTypeInfo[] urlTypeInfoArr) {
        this.playURL = str;
        this.urlType = urlTypeInfoArr;
    }

    public static /* synthetic */ BackupInfo copy$default(BackupInfo backupInfo, String str, UrlTypeInfo[] urlTypeInfoArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = backupInfo.playURL;
        }
        if ((i2 & 2) != 0) {
            urlTypeInfoArr = backupInfo.urlType;
        }
        return backupInfo.copy(str, urlTypeInfoArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getReportUrlType$lambda$0(UrlTypeInfo urlTypeInfo) {
        urlTypeInfo.getClass();
        String type = urlTypeInfo.getType();
        String encode = urlTypeInfo.getEncode();
        Integer dpi = urlTypeInfo.getDpi();
        String strValueOf = dpi != null ? String.valueOf(dpi.intValue()) : null;
        if (strValueOf == null) {
            strValueOf = "";
        }
        return CollectionsKt.U(cd1.i(type, encode, strValueOf), "-", null, null, null, 62);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayURL() {
        return this.playURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UrlTypeInfo[] getUrlType() {
        return this.urlType;
    }

    @NotNull
    public final BackupInfo copy(@Nullable String playURL, @Nullable UrlTypeInfo[] urlType) {
        return new BackupInfo(playURL, urlType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupInfo)) {
            return false;
        }
        BackupInfo backupInfo = (BackupInfo) other;
        return Intrinsics.b(this.playURL, backupInfo.playURL) && Intrinsics.b(this.urlType, backupInfo.urlType);
    }

    @Nullable
    public final String getPlayURL() {
        return this.playURL;
    }

    @NotNull
    public final String getReportUrlType() {
        UrlTypeInfo[] urlTypeInfoArr = this.urlType;
        String strF = urlTypeInfoArr != null ? oz.F(urlTypeInfoArr, ",", new cb(24), 30) : null;
        return strF == null ? "" : strF;
    }

    @Nullable
    public final UrlTypeInfo[] getUrlType() {
        return this.urlType;
    }

    public int hashCode() {
        String str = this.playURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlTypeInfo[] urlTypeInfoArr = this.urlType;
        return iHashCode + (urlTypeInfoArr != null ? Arrays.hashCode(urlTypeInfoArr) : 0);
    }

    public final void setPlayURL(@Nullable String str) {
        this.playURL = str;
    }

    public final void setUrlType(@Nullable UrlTypeInfo[] urlTypeInfoArr) {
        this.urlType = urlTypeInfoArr;
    }

    @NotNull
    public String toString() {
        return jl5.i("BackupInfo(playURL=", this.playURL, ", urlType=", Arrays.toString(this.urlType), ")");
    }
}
