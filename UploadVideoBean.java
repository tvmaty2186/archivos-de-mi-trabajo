package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/upload/UploadVideoBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", CampaignEx.JSON_KEY_VIDEO_URL, "", "getVideo_url", "()Ljava/lang/String;", "setVideo_url", "(Ljava/lang/String;)V", "video_image", "getVideo_image", "setVideo_image", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "check_status", "", "getCheck_status", "()I", "setCheck_status", "(I)V", "can_edit", "", "getCan_edit", "()Z", "setCan_edit", "(Z)V", "is_draft", "set_draft", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UploadVideoBean extends BaseBean {
    private boolean can_edit;
    private long duration;
    private int is_draft;

    @NotNull
    private String video_url = "";

    @NotNull
    private String video_image = "";
    private int check_status = 1;

    public final boolean getCan_edit() {
        return this.can_edit;
    }

    public final int getCheck_status() {
        return this.check_status;
    }

    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getVideo_image() {
        return this.video_image;
    }

    @NotNull
    public final String getVideo_url() {
        return this.video_url;
    }

    /* JADX INFO: renamed from: is_draft, reason: from getter */
    public final int getIs_draft() {
        return this.is_draft;
    }

    public final void setCan_edit(boolean z) {
        this.can_edit = z;
    }

    public final void setCheck_status(int i2) {
        this.check_status = i2;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setVideo_image(@NotNull String str) {
        str.getClass();
        this.video_image = str;
    }

    public final void setVideo_url(@NotNull String str) {
        str.getClass();
        this.video_url = str;
    }

    public final void set_draft(int i2) {
        this.is_draft = i2;
    }
}
