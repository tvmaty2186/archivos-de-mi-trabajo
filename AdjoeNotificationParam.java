package io.adjoe.utils.widget.notification;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, d2 = {"Lio/adjoe/utils/widget/notification/AdjoeNotificationParam;", "", "", "a", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "title", "b", "getDescription", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "c", "getImageURL", "imageURL", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Long;", "getDuration", "()Ljava/lang/Long;", "duration", "", "e", "Ljava/lang/Integer;", "getImageResource", "()Ljava/lang/Integer;", "imageResource", "f", "getPrimaryColor", "primaryColor", "Builder", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeNotificationParam {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String imageURL;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Long duration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Integer imageResource;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Integer primaryColor;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/adjoe/utils/widget/notification/AdjoeNotificationParam$Builder;", "", "<init>", "()V", "", "title", "setTitle", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/AdjoeNotificationParam$Builder;", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "setDescription", "", "resId", "setImageResource", "(I)Lio/adjoe/utils/widget/notification/AdjoeNotificationParam$Builder;", "url", "setImageURL", "primaryColor", "setPrimaryColor", "", "duration", "setDuration", "(J)Lio/adjoe/utils/widget/notification/AdjoeNotificationParam$Builder;", "Lio/adjoe/utils/widget/notification/AdjoeNotificationParam;", "build", "()Lio/adjoe/utils/widget/notification/AdjoeNotificationParam;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public String b;
        public Integer c;
        public String d;
        public Long e;
        public Integer f;

        @NotNull
        public final AdjoeNotificationParam build() {
            return new AdjoeNotificationParam(this.a, this.b, this.d, this.e, this.c, this.f, null);
        }

        @NotNull
        public final Builder setDescription(@NotNull String description) {
            description.getClass();
            this.b = description;
            return this;
        }

        @NotNull
        public final Builder setDuration(long duration) {
            this.e = Long.valueOf(duration);
            return this;
        }

        @NotNull
        public final Builder setImageResource(int resId) {
            this.c = Integer.valueOf(resId);
            return this;
        }

        @NotNull
        public final Builder setImageURL(@Nullable String url) {
            this.d = url;
            return this;
        }

        @NotNull
        public final Builder setPrimaryColor(int primaryColor) {
            this.f = Integer.valueOf(primaryColor);
            return this;
        }

        @NotNull
        public final Builder setTitle(@NotNull String title) {
            title.getClass();
            this.a = title;
            return this;
        }
    }

    public AdjoeNotificationParam(String str, String str2, String str3, Long l, Integer num, Integer num2, DefaultConstructorMarker defaultConstructorMarker) {
        this.title = str;
        this.description = str2;
        this.imageURL = str3;
        this.duration = l;
        this.imageResource = num;
        this.primaryColor = num2;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Long getDuration() {
        return this.duration;
    }

    @Nullable
    public final Integer getImageResource() {
        return this.imageResource;
    }

    @Nullable
    public final String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    public final Integer getPrimaryColor() {
        return this.primaryColor;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }
}
