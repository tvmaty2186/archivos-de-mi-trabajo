package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;", "Lcom/newleaf/app/android/victor/base/BaseBean;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "title", "", "unlock_coin_text", "subtitle", "pop_text", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getUnlock_coin_text", "setUnlock_coin_text", "getSubtitle", "setSubtitle", "getPop_text", "setPop_text", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/player/bean/CoinsExperience;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CoinsExperience extends BaseBean {

    @Nullable
    private Integer index;

    @Nullable
    private String pop_text;

    @Nullable
    private String subtitle;

    @Nullable
    private String title;

    @Nullable
    private String unlock_coin_text;

    public /* synthetic */ CoinsExperience(Integer num, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ CoinsExperience copy$default(CoinsExperience coinsExperience, Integer num, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = coinsExperience.index;
        }
        if ((i2 & 2) != 0) {
            str = coinsExperience.title;
        }
        if ((i2 & 4) != 0) {
            str2 = coinsExperience.unlock_coin_text;
        }
        if ((i2 & 8) != 0) {
            str3 = coinsExperience.subtitle;
        }
        if ((i2 & 16) != 0) {
            str4 = coinsExperience.pop_text;
        }
        String str5 = str4;
        String str6 = str2;
        return coinsExperience.copy(num, str, str6, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnlock_coin_text() {
        return this.unlock_coin_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPop_text() {
        return this.pop_text;
    }

    @NotNull
    public final CoinsExperience copy(@Nullable Integer index, @Nullable String title, @Nullable String unlock_coin_text, @Nullable String subtitle, @Nullable String pop_text) {
        return new CoinsExperience(index, title, unlock_coin_text, subtitle, pop_text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoinsExperience)) {
            return false;
        }
        CoinsExperience coinsExperience = (CoinsExperience) other;
        return Intrinsics.b(this.index, coinsExperience.index) && Intrinsics.b(this.title, coinsExperience.title) && Intrinsics.b(this.unlock_coin_text, coinsExperience.unlock_coin_text) && Intrinsics.b(this.subtitle, coinsExperience.subtitle) && Intrinsics.b(this.pop_text, coinsExperience.pop_text);
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    @Nullable
    public final String getPop_text() {
        return this.pop_text;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUnlock_coin_text() {
        return this.unlock_coin_text;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.unlock_coin_text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pop_text;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setIndex(@Nullable Integer num) {
        this.index = num;
    }

    public final void setPop_text(@Nullable String str) {
        this.pop_text = str;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setUnlock_coin_text(@Nullable String str) {
        this.unlock_coin_text = str;
    }

    @NotNull
    public String toString() {
        Integer num = this.index;
        String str = this.title;
        String str2 = this.unlock_coin_text;
        String str3 = this.subtitle;
        String str4 = this.pop_text;
        StringBuilder sb = new StringBuilder("CoinsExperience(index=");
        sb.append(num);
        sb.append(", title=");
        sb.append(str);
        sb.append(", unlock_coin_text=");
        dv9.x(sb, str2, ", subtitle=", str3, ", pop_text=");
        return dv9.l(sb, str4, ")");
    }

    public CoinsExperience(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.index = num;
        this.title = str;
        this.unlock_coin_text = str2;
        this.subtitle = str3;
        this.pop_text = str4;
    }

    public CoinsExperience() {
        this(null, null, null, null, null, 31, null);
    }
}
