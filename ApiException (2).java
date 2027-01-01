package com.newleaf.app.android.victor.net.exception;

import androidx.core.app.NotificationCompat;
import com.tiktok.open.sdk.auth.constants.Keys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/net/exception/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "e", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE, "getErrCode", "()I", "setErrCode", "(I)V", "errMsg", "getErrMsg", "()Ljava/lang/String;", "setErrMsg", "(Ljava/lang/String;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ApiException extends Exception {
    private int errCode;

    @NotNull
    private String errMsg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiException(int i2, @NotNull String str, @Nullable Throwable th) {
        super(th);
        str.getClass();
        this.errCode = i2;
        this.errMsg = str;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    @NotNull
    public final String getErrMsg() {
        return this.errMsg;
    }

    public final void setErrCode(int i2) {
        this.errCode = i2;
    }

    public final void setErrMsg(@NotNull String str) {
        str.getClass();
        this.errMsg = str;
    }

    public /* synthetic */ ApiException(int i2, String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, (i3 & 4) != 0 ? null : th);
    }
}
