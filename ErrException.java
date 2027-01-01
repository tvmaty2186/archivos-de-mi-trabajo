package com.newleaf.app.android.victor.net.exception;

import androidx.core.app.NotificationCompat;
import defpackage.fx8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/net/exception/ErrException;", "", "", "code", NotificationCompat.CATEGORY_MESSAGE, "Lfx8;", "response", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lfx8;)V", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "getMsg", "Lfx8;", "getResponse", "()Lfx8;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrException extends Throwable {

    @NotNull
    private final String code;

    @Nullable
    private final String msg;

    @Nullable
    private final fx8 response;

    public /* synthetic */ ErrException(String str, String str2, fx8 fx8Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : fx8Var);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final fx8 getResponse() {
        return this.response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrException(@NotNull String str, @Nullable String str2, @Nullable fx8 fx8Var) {
        super(str2);
        str.getClass();
        this.code = str;
        this.msg = str2;
        this.response = fx8Var;
    }
}
