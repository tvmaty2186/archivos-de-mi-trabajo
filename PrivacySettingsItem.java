package com.newleaf.app.android.victor.profile.setting.privacy;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.e78;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\"B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000e¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/privacy/PrivacySettingsItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", "privacy_switch", "", "title", "content", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(IILjava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/profile/setting/privacy/PrivacySettingsItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "getPrivacy_switch", "setPrivacy_switch", "(I)V", "Ljava/lang/String;", "getTitle", "getContent", "Companion", "e78", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrivacySettingsItem extends BaseBean {

    @NotNull
    public static final e78 Companion = new e78();
    public static final int TYPE_HISTORY = 1;

    @Nullable
    private final String content;
    private int privacy_switch;

    @Nullable
    private final String title;
    private final int type;

    public PrivacySettingsItem(int i2, int i3, @Nullable String str, @Nullable String str2) {
        this.type = i2;
        this.privacy_switch = i3;
        this.title = str;
        this.content = str2;
    }

    public static /* synthetic */ PrivacySettingsItem copy$default(PrivacySettingsItem privacySettingsItem, int i2, int i3, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = privacySettingsItem.type;
        }
        if ((i4 & 2) != 0) {
            i3 = privacySettingsItem.privacy_switch;
        }
        if ((i4 & 4) != 0) {
            str = privacySettingsItem.title;
        }
        if ((i4 & 8) != 0) {
            str2 = privacySettingsItem.content;
        }
        return privacySettingsItem.copy(i2, i3, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPrivacy_switch() {
        return this.privacy_switch;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final PrivacySettingsItem copy(int type, int privacy_switch, @Nullable String title, @Nullable String content) {
        return new PrivacySettingsItem(type, privacy_switch, title, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacySettingsItem)) {
            return false;
        }
        PrivacySettingsItem privacySettingsItem = (PrivacySettingsItem) other;
        return this.type == privacySettingsItem.type && this.privacy_switch == privacySettingsItem.privacy_switch && Intrinsics.b(this.title, privacySettingsItem.title) && Intrinsics.b(this.content, privacySettingsItem.content);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final int getPrivacy_switch() {
        return this.privacy_switch;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = ij6.d(this.privacy_switch, Integer.hashCode(this.type) * 31, 31);
        String str = this.title;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPrivacy_switch(int i2) {
        this.privacy_switch = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.privacy_switch;
        return v10.j(jl5.m(i2, i3, "PrivacySettingsItem(type=", ", privacy_switch=", ", title="), this.title, ", content=", this.content, ")");
    }
}
