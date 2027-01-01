package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/bean/LogoShowConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "url", "", "enable_about", "", "enable_profile", "<init>", "(Ljava/lang/String;ZZ)V", "getUrl", "()Ljava/lang/String;", "getEnable_about", "()Z", "getEnable_profile", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LogoShowConfig extends BaseBean {
    private final boolean enable_about;
    private final boolean enable_profile;

    @Nullable
    private final String url;

    public /* synthetic */ LogoShowConfig(String str, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ LogoShowConfig copy$default(LogoShowConfig logoShowConfig, String str, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = logoShowConfig.url;
        }
        if ((i2 & 2) != 0) {
            z = logoShowConfig.enable_about;
        }
        if ((i2 & 4) != 0) {
            z2 = logoShowConfig.enable_profile;
        }
        return logoShowConfig.copy(str, z, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnable_about() {
        return this.enable_about;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnable_profile() {
        return this.enable_profile;
    }

    @NotNull
    public final LogoShowConfig copy(@Nullable String url, boolean enable_about, boolean enable_profile) {
        return new LogoShowConfig(url, enable_about, enable_profile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogoShowConfig)) {
            return false;
        }
        LogoShowConfig logoShowConfig = (LogoShowConfig) other;
        return Intrinsics.b(this.url, logoShowConfig.url) && this.enable_about == logoShowConfig.enable_about && this.enable_profile == logoShowConfig.enable_profile;
    }

    public final boolean getEnable_about() {
        return this.enable_about;
    }

    public final boolean getEnable_profile() {
        return this.enable_profile;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        return Boolean.hashCode(this.enable_profile) + qub.a((str == null ? 0 : str.hashCode()) * 31, 31, this.enable_about);
    }

    @NotNull
    public String toString() {
        String str = this.url;
        boolean z = this.enable_about;
        boolean z2 = this.enable_profile;
        StringBuilder sb = new StringBuilder("LogoShowConfig(url=");
        sb.append(str);
        sb.append(", enable_about=");
        sb.append(z);
        sb.append(", enable_profile=");
        return js1.l(sb, z2, ")");
    }

    public LogoShowConfig(@Nullable String str, boolean z, boolean z2) {
        this.url = str;
        this.enable_about = z;
        this.enable_profile = z2;
    }

    public LogoShowConfig() {
        this(null, false, false, 7, null);
    }
}
