package com.newleaf.app.android.victor.upload;

import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.lx5;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R(\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/upload/LocalMediaEx;", "Ljava/io/Serializable;", "<init>", "()V", "", "o", "", "equals", "(Ljava/lang/Object;)Z", "", NotificationCompat.CATEGORY_STATUS, "I", "getStatus", "()I", "setStatus", "(I)V", "progress", "getProgress", "setProgress", "", "uploadKeyPath", "Ljava/lang/String;", "getUploadKeyPath", "()Ljava/lang/String;", "setUploadKeyPath", "(Ljava/lang/String;)V", "uploadFilePath", "getUploadFilePath", "setUploadFilePath", "Lcom/alibaba/sdk/android/oss/model/MultipartUploadRequest;", "request", "Lcom/alibaba/sdk/android/oss/model/MultipartUploadRequest;", "getRequest", "()Lcom/alibaba/sdk/android/oss/model/MultipartUploadRequest;", "setRequest", "(Lcom/alibaba/sdk/android/oss/model/MultipartUploadRequest;)V", "errorMsg", "getErrorMsg", "setErrorMsg", "Companion", "lx5", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalMediaEx implements Serializable {

    @NotNull
    public static final lx5 Companion = new lx5();
    private static final int FORMAT_ERROR = 4;
    private static final int UPLOADED = 2;
    private static final int UPLOADING = 1;
    private static final int UPLOAD_FAIL = 3;
    private static final int UPLOAD_REFUSE = 5;
    private static final int WAIT_UPLOAD = 0;
    private int progress;

    @Nullable
    private MultipartUploadRequest<?> request;
    private int status = -1;

    @NotNull
    private String uploadKeyPath = "";

    @NotNull
    private String uploadFilePath = "";

    @NotNull
    private String errorMsg = "";

    public boolean equals(@Nullable Object o) {
        return this == o;
    }

    @NotNull
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getProgress() {
        return this.progress;
    }

    @Nullable
    public final MultipartUploadRequest<?> getRequest() {
        return this.request;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUploadFilePath() {
        return this.uploadFilePath;
    }

    @NotNull
    public final String getUploadKeyPath() {
        return this.uploadKeyPath;
    }

    public final void setErrorMsg(@NotNull String str) {
        str.getClass();
        this.errorMsg = str;
    }

    public final void setProgress(int i2) {
        this.progress = i2;
    }

    public final void setRequest(@Nullable MultipartUploadRequest<?> multipartUploadRequest) {
        this.request = multipartUploadRequest;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setUploadFilePath(@NotNull String str) {
        str.getClass();
        this.uploadFilePath = str;
    }

    public final void setUploadKeyPath(@NotNull String str) {
        str.getClass();
        this.uploadKeyPath = str;
    }
}
