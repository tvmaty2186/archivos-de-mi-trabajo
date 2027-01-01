package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.uc8;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017j\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/notification/PushChannel;", "", "", "channelName", "groupName", "", "importance", "soundName", "", "showBadge", "vibrate", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZ)V", "Ljava/lang/String;", "getChannelName", "()Ljava/lang/String;", "getGroupName", "I", "getImportance", "()I", "getSoundName", "Z", "getShowBadge", "()Z", "getVibrate", "Companion", "uc8", "OTHER", "REELSHORT_PUSH", "CHECK_IN", "COUPONS", "BONUS_EXPIRATION", "BONUS_TASK", "CONTINUE_WATCHING", "RECOMMENDED_SERIES", "LIMITED_TIME_FREE", "NEW_SERIES", "DEFAULT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PushChannel {
    OTHER("Other", "GENERAL", 4, "", true, true),
    REELSHORT_PUSH("ReelShort Push", "GENERAL", 4, null, false, false),
    CHECK_IN("Check-in", "REWARDS", 4, "reelshort_sound", true, true),
    COUPONS("Coupons", "REWARDS", 4, "", true, true),
    BONUS_EXPIRATION("Bonus Expiration", "REWARDS", 4, "", true, true),
    BONUS_TASK("Bonus Task", "REWARDS", 4, "", true, true),
    CONTINUE_WATCHING("Continue Watching", "FOR YOU", 4, "reelshort_sound", true, true),
    RECOMMENDED_SERIES("Recommended Series", "FOR YOU", 4, "", true, true),
    LIMITED_TIME_FREE("Limited-Time Free", "FOR YOU", 4, "", true, true),
    NEW_SERIES("New Series", "FOR YOU", 4, "", true, true),
    DEFAULT("Default", "GENERAL", 3, "", true, true);


    @NotNull
    private final String channelName;

    @Nullable
    private final String groupName;
    private final int importance;
    private final boolean showBadge;

    @Nullable
    private final String soundName;
    private final boolean vibrate;
    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final uc8 Companion = new uc8();

    PushChannel(String str, String str2, int i2, String str3, boolean z, boolean z2) {
        this.channelName = str;
        this.groupName = str2;
        this.importance = i2;
        this.soundName = str3;
        this.showBadge = z;
        this.vibrate = z2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getChannelName() {
        return this.channelName;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }

    public final int getImportance() {
        return this.importance;
    }

    public final boolean getShowBadge() {
        return this.showBadge;
    }

    @Nullable
    public final String getSoundName() {
        return this.soundName;
    }

    public final boolean getVibrate() {
        return this.vibrate;
    }
}
