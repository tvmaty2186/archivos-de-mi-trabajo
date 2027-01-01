package com.newleaf.app.android.victor.profile.about;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003JK\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/profile/about/AboutUsOption;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "url_type", "", "url", "task_type", "task_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getUrl_type", "()I", "setUrl_type", "(I)V", "getUrl", "setUrl", "getTask_type", "setTask_type", "getTask_id", "setTask_id", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AboutUsOption extends BaseBean {

    @Nullable
    private String subtitle;
    private int task_id;
    private int task_type;

    @Nullable
    private String title;

    @Nullable
    private String url;
    private int url_type;

    public /* synthetic */ AboutUsOption(String str, String str2, int i2, String str3, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? "" : str3, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4);
    }

    public static /* synthetic */ AboutUsOption copy$default(AboutUsOption aboutUsOption, String str, String str2, int i2, String str3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = aboutUsOption.title;
        }
        if ((i5 & 2) != 0) {
            str2 = aboutUsOption.subtitle;
        }
        if ((i5 & 4) != 0) {
            i2 = aboutUsOption.url_type;
        }
        if ((i5 & 8) != 0) {
            str3 = aboutUsOption.url;
        }
        if ((i5 & 16) != 0) {
            i3 = aboutUsOption.task_type;
        }
        if ((i5 & 32) != 0) {
            i4 = aboutUsOption.task_id;
        }
        int i6 = i3;
        int i7 = i4;
        return aboutUsOption.copy(str, str2, i2, str3, i6, i7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUrl_type() {
        return this.url_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTask_type() {
        return this.task_type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTask_id() {
        return this.task_id;
    }

    @NotNull
    public final AboutUsOption copy(@Nullable String title, @Nullable String subtitle, int url_type, @Nullable String url, int task_type, int task_id) {
        return new AboutUsOption(title, subtitle, url_type, url, task_type, task_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AboutUsOption)) {
            return false;
        }
        AboutUsOption aboutUsOption = (AboutUsOption) other;
        return Intrinsics.b(this.title, aboutUsOption.title) && Intrinsics.b(this.subtitle, aboutUsOption.subtitle) && this.url_type == aboutUsOption.url_type && Intrinsics.b(this.url, aboutUsOption.url) && this.task_type == aboutUsOption.task_type && this.task_id == aboutUsOption.task_id;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getTask_id() {
        return this.task_id;
    }

    public final int getTask_type() {
        return this.task_type;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final int getUrl_type() {
        return this.url_type;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iD = ij6.d(this.url_type, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.url;
        return Integer.hashCode(this.task_id) + ij6.d(this.task_type, (iD + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTask_id(int i2) {
        this.task_id = i2;
    }

    public final void setTask_type(int i2) {
        this.task_type = i2;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    public final void setUrl_type(int i2) {
        this.url_type = i2;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        int i2 = this.url_type;
        String str3 = this.url;
        int i3 = this.task_type;
        int i4 = this.task_id;
        StringBuilder sbO = dv9.o("AboutUsOption(title=", str, ", subtitle=", str2, ", url_type=");
        y02.p(i2, ", url=", str3, ", task_type=", sbO);
        return js1.h(i3, i4, ", task_id=", ")", sbO);
    }

    public AboutUsOption(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, int i3, int i4) {
        this.title = str;
        this.subtitle = str2;
        this.url_type = i2;
        this.url = str3;
        this.task_type = i3;
        this.task_id = i4;
    }

    public AboutUsOption() {
        this(null, null, 0, null, 0, 0, 63, null);
    }
}
