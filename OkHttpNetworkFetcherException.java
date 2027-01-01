package com.facebook.imagepipeline.backends.okhttp3;

import defpackage.fx8;
import defpackage.nd7;
import defpackage.zh4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/backends/okhttp3/OkHttpNetworkFetcherException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "responseCode", "Lzh4;", "responseHeaders", "<init>", "(Ljava/lang/Integer;Lzh4;)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "Lzh4;", "getResponseHeaders", "()Lzh4;", "Companion", "nd7", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OkHttpNetworkFetcherException extends Exception {

    @NotNull
    public static final nd7 Companion = new nd7();

    @Nullable
    private final Integer responseCode;

    @Nullable
    private final zh4 responseHeaders;

    public /* synthetic */ OkHttpNetworkFetcherException(Integer num, zh4 zh4Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : zh4Var);
    }

    @NotNull
    public static final OkHttpNetworkFetcherException fromResponse(@NotNull fx8 fx8Var) {
        Companion.getClass();
        fx8Var.getClass();
        fx8 fx8Var2 = fx8Var.f2806h;
        return new OkHttpNetworkFetcherException(fx8Var2 != null ? Integer.valueOf(fx8Var2.d) : null, fx8Var2 != null ? fx8Var2.f : null);
    }

    @Nullable
    public final Integer getResponseCode() {
        return this.responseCode;
    }

    @Nullable
    public final zh4 getResponseHeaders() {
        return this.responseHeaders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpNetworkFetcherException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public OkHttpNetworkFetcherException(@Nullable Integer num, @Nullable zh4 zh4Var) {
        this.responseCode = num;
        this.responseHeaders = zh4Var;
    }
}
