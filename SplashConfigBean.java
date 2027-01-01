package com.newleaf.app.android.victor.bean;

import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002XYB\u008f\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u001cJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u001dJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u001cJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010\u001dJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\u001dJ\u0011\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b(\u0010\u001cJ\u0012\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u001dJ\u0010\u0010-\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b2\u0010\u001cJ\u0012\u00103\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b5\u0010\u001dJ\u0012\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b6\u0010\u001dJ¶\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b9\u0010\u001dJ\u0010\u0010:\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b:\u0010\u001cJ\u001a\u0010>\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b>\u0010?R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010@\u001a\u0004\bA\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010B\u001a\u0004\bC\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bD\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bF\u0010\u001cR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010E\u001a\u0004\bG\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bI\u0010*R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bJ\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bK\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bM\u0010.R\u001a\u0010\u0011\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\bN\u0010.R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010O\u001a\u0004\bP\u00101\"\u0004\bQ\u0010RR\u001a\u0010\u0014\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010E\u001a\u0004\bS\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010T\u001a\u0004\bU\u00104R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010@\u001a\u0004\bV\u0010\u001dR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bW\u0010\u001d¨\u0006Z"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SplashConfigBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "id", "Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;", "resourcesType", "resourcesUrl", "", "jumpType", "appPage", "Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;", "showRate", "putInDuration", "bookId", "", "disableTime", "publishTime", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "start_play", "bookType", "Lcom/newleaf/app/android/victor/bean/H5Activity;", "activity", "url", "title", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;ILjava/lang/String;JJLcom/newleaf/app/android/victor/bean/StartPlay;ILcom/newleaf/app/android/victor/bean/H5Activity;Ljava/lang/String;Ljava/lang/String;)V", "actionType", "()I", "()Ljava/lang/String;", "tBookId", "reportInfo", "activityId", "activityUrl", "activityVersion", "component1", "component2", "()Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;", "component3", "component4", "component5", "component6", "()Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;", "component7", "component8", "component9", "()J", "component10", "component11", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component12", "component13", "()Lcom/newleaf/app/android/victor/bean/H5Activity;", "component14", "component15", "copy", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;ILjava/lang/String;JJLcom/newleaf/app/android/victor/bean/StartPlay;ILcom/newleaf/app/android/victor/bean/H5Activity;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/bean/SplashConfigBean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;", "getResourcesType", "getResourcesUrl", "I", "getJumpType", "getAppPage", "Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;", "getShowRate", "getPutInDuration", "getBookId", "J", "getDisableTime", "getPublishTime", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getBookType", "Lcom/newleaf/app/android/victor/bean/H5Activity;", "getActivity", "getUrl", "getTitle", "ResourcesType", "ShowRate", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SplashConfigBean extends BaseBean implements ep4 {

    @Nullable
    private final H5Activity activity;

    @SerializedName("app_page")
    private final int appPage;

    @SerializedName("book_id")
    @Nullable
    private final String bookId;

    @SerializedName("book_type")
    private final int bookType;

    @SerializedName("disable_time")
    private final long disableTime;

    @SerializedName(DynamicRoomEventStore.ID_COLUMN)
    @Nullable
    private final String id;

    @SerializedName("jump_type")
    private final int jumpType;

    @SerializedName("publish_time")
    private final long publishTime;

    @SerializedName("put_in_duration")
    private final int putInDuration;

    @SerializedName("resources_type")
    @Nullable
    private final ResourcesType resourcesType;

    @SerializedName("resources_url")
    @Nullable
    private final String resourcesUrl;

    @SerializedName("show_rate")
    @Nullable
    private final ShowRate showRate;

    @NotNull
    private StartPlay start_play;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ResourcesType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "IMAGE", "SVGA", "VIDEO", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ResourcesType {
        IMAGE(1),
        SVGA(2),
        VIDEO(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        ResourcesType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SplashConfigBean$ShowRate;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ONLY_ONE", "ONE_DAILY", "EVERY", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ShowRate {
        ONLY_ONE(1),
        ONE_DAILY(2),
        EVERY(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        ShowRate(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public SplashConfigBean(@Nullable String str, @Nullable ResourcesType resourcesType, @Nullable String str2, int i2, int i3, @Nullable ShowRate showRate, int i4, @Nullable String str3, long j, long j2, @NotNull StartPlay startPlay, int i5, @Nullable H5Activity h5Activity, @Nullable String str4, @Nullable String str5) {
        startPlay.getClass();
        this.id = str;
        this.resourcesType = resourcesType;
        this.resourcesUrl = str2;
        this.jumpType = i2;
        this.appPage = i3;
        this.showRate = showRate;
        this.putInDuration = i4;
        this.bookId = str3;
        this.disableTime = j;
        this.publishTime = j2;
        this.start_play = startPlay;
        this.bookType = i5;
        this.activity = h5Activity;
        this.url = str4;
        this.title = str5;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJumpType() {
        return this.jumpType;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityId() {
        H5Activity h5Activity = this.activity;
        if (h5Activity != null) {
            return h5Activity.getActivityId();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityUrl() {
        H5Activity h5Activity = this.activity;
        if (h5Activity != null) {
            return h5Activity.getActivityUrl();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityVersion() {
        H5Activity h5Activity = this.activity;
        if (h5Activity != null) {
            return h5Activity.getVersion();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getAppPage() {
        return this.appPage;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId, reason: from getter */
    public String getBookId() {
        return this.bookId;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType, reason: from getter */
    public int getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getPublishTime() {
        return this.publishTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public final int component12() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final H5Activity getActivity() {
        return this.activity;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourcesType getResourcesType() {
        return this.resourcesType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourcesUrl() {
        return this.resourcesUrl;
    }

    public final int component4() {
        return this.jumpType;
    }

    public final int component5() {
        return this.appPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ShowRate getShowRate() {
        return this.showRate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPutInDuration() {
        return this.putInDuration;
    }

    @Nullable
    public final String component8() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getDisableTime() {
        return this.disableTime;
    }

    @NotNull
    public final SplashConfigBean copy(@Nullable String id, @Nullable ResourcesType resourcesType, @Nullable String resourcesUrl, int jumpType, int appPage, @Nullable ShowRate showRate, int putInDuration, @Nullable String bookId, long disableTime, long publishTime, @NotNull StartPlay start_play, int bookType, @Nullable H5Activity activity, @Nullable String url, @Nullable String title) {
        start_play.getClass();
        return new SplashConfigBean(id, resourcesType, resourcesUrl, jumpType, appPage, showRate, putInDuration, bookId, disableTime, publishTime, start_play, bookType, activity, url, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplashConfigBean)) {
            return false;
        }
        SplashConfigBean splashConfigBean = (SplashConfigBean) other;
        return Intrinsics.b(this.id, splashConfigBean.id) && this.resourcesType == splashConfigBean.resourcesType && Intrinsics.b(this.resourcesUrl, splashConfigBean.resourcesUrl) && this.jumpType == splashConfigBean.jumpType && this.appPage == splashConfigBean.appPage && this.showRate == splashConfigBean.showRate && this.putInDuration == splashConfigBean.putInDuration && Intrinsics.b(this.bookId, splashConfigBean.bookId) && this.disableTime == splashConfigBean.disableTime && this.publishTime == splashConfigBean.publishTime && Intrinsics.b(this.start_play, splashConfigBean.start_play) && this.bookType == splashConfigBean.bookType && Intrinsics.b(this.activity, splashConfigBean.activity) && Intrinsics.b(this.url, splashConfigBean.url) && Intrinsics.b(this.title, splashConfigBean.title);
    }

    @Nullable
    public final H5Activity getActivity() {
        return this.activity;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getActorId() {
        return null;
    }

    public final int getAppPage() {
        return this.appPage;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final long getDisableTime() {
        return this.disableTime;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    public final long getPublishTime() {
        return this.publishTime;
    }

    public final int getPutInDuration() {
        return this.putInDuration;
    }

    @Nullable
    public final ResourcesType getResourcesType() {
        return this.resourcesType;
    }

    @Nullable
    public final String getResourcesUrl() {
        return this.resourcesUrl;
    }

    @Nullable
    public final ShowRate getShowRate() {
        return this.showRate;
    }

    @NotNull
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getVoteId() {
        return null;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ResourcesType resourcesType = this.resourcesType;
        int iHashCode2 = (iHashCode + (resourcesType == null ? 0 : resourcesType.hashCode())) * 31;
        String str2 = this.resourcesUrl;
        int iD = ij6.d(this.appPage, ij6.d(this.jumpType, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        ShowRate showRate = this.showRate;
        int iD2 = ij6.d(this.putInDuration, (iD + (showRate == null ? 0 : showRate.hashCode())) * 31, 31);
        String str3 = this.bookId;
        int iD3 = ij6.d(this.bookType, (this.start_play.hashCode() + y02.c(y02.c((iD2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.disableTime), 31, this.publishTime)) * 31, 31);
        H5Activity h5Activity = this.activity;
        int iHashCode3 = (iD3 + (h5Activity == null ? 0 : h5Activity.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    @Override // defpackage.ep4
    @NotNull
    public String reportInfo() {
        return " ";
    }

    public final void setStart_play(@NotNull StartPlay startPlay) {
        startPlay.getClass();
        this.start_play = startPlay;
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        return "";
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        return this.title;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        ResourcesType resourcesType = this.resourcesType;
        String str2 = this.resourcesUrl;
        int i2 = this.jumpType;
        int i3 = this.appPage;
        ShowRate showRate = this.showRate;
        int i4 = this.putInDuration;
        String str3 = this.bookId;
        long j = this.disableTime;
        long j2 = this.publishTime;
        StartPlay startPlay = this.start_play;
        int i5 = this.bookType;
        H5Activity h5Activity = this.activity;
        String str4 = this.url;
        String str5 = this.title;
        StringBuilder sb = new StringBuilder("SplashConfigBean(id=");
        sb.append(str);
        sb.append(", resourcesType=");
        sb.append(resourcesType);
        sb.append(", resourcesUrl=");
        yz0.l(i2, str2, ", jumpType=", ", appPage=", sb);
        sb.append(i3);
        sb.append(", showRate=");
        sb.append(showRate);
        sb.append(", putInDuration=");
        y02.p(i4, ", bookId=", str3, ", disableTime=", sb);
        sb.append(j);
        ij6.y(sb, j2, ", publishTime=", ", start_play=");
        sb.append(startPlay);
        sb.append(", bookType=");
        sb.append(i5);
        sb.append(", activity=");
        sb.append(h5Activity);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", title=");
        return dv9.l(sb, str5, ")");
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        return this.url;
    }
}
