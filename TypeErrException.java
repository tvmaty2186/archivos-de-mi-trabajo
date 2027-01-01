package com.newleaf.app.android.victor.net.exception;

import androidx.core.app.NotificationCompat;
import defpackage.fx8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/net/exception/TypeErrException;", "", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "Lfx8;", "response", "type", "<init>", "(ILjava/lang/String;Lfx8;I)V", "I", "getCode", "()I", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "Lfx8;", "getResponse", "()Lfx8;", "getType", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TypeErrException extends Throwable {
    private final int code;

    @Nullable
    private final String msg;

    @Nullable
    private final fx8 response;
    private final int type;

    public /* synthetic */ TypeErrException(int i2, String str, fx8 fx8Var, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? null : fx8Var, i3);
    }

    public final int getCode() {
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

    public final int getType() {
        return this.type;
    }

    public TypeErrException(int i2, @Nullable String str, @Nullable fx8 fx8Var, int i3) {
        super(str);
        this.code = i2;
        this.msg = str;
        this.response = fx8Var;
        this.type = i3;
    }
}
