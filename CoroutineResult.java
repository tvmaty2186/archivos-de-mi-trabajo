package com.cms.ad.sdk.strategy;

import com.cms.ad.sdk.api.AdError;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.l2c;
import defpackage.qub;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0086\bø\u0001\u0000J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\f0\u0000\"\u0004\b\u0001\u0010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\f0\tH\u0086\bø\u0001\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006\u0082\u0001\u0002\u0016\u0017\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"Lcom/cms/ad/sdk/strategy/CoroutineResult;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "getOrNull", "()Ljava/lang/Object;", "onSuccess", HandleInvocationsFromAdViewer.KEY_ACTION, "Lkotlin/Function1;", "", "map", "R", "transform", "isSuccess", "", "()Z", "isFailure", "getData", "getGetData", "Success", "Failure", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CoroutineResult<T> {
    public /* synthetic */ CoroutineResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final T getGetData() {
        if (this instanceof Success) {
            return (T) ((Success) this).getData();
        }
        if (this instanceof Failure) {
            return null;
        }
        l2c.g();
        return null;
    }

    @Nullable
    public final T getOrNull() {
        if (this instanceof Success) {
            return (T) ((Success) this).getData();
        }
        if (this instanceof Failure) {
            return null;
        }
        l2c.g();
        return null;
    }

    public final boolean isFailure() {
        return this instanceof Failure;
    }

    public final boolean isSuccess() {
        return this instanceof Success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <R> CoroutineResult<R> map(@NotNull Function1<? super T, ? extends R> transform) {
        transform.getClass();
        if (this instanceof Success) {
            return new Success(transform.invoke(((Success) this).getData()), false, 0, 6, null);
        }
        if (this instanceof Failure) {
            return this;
        }
        l2c.g();
        return null;
    }

    @NotNull
    public final CoroutineResult<T> onSuccess(@NotNull Function1<? super T, Unit> action) {
        action.getClass();
        if (this instanceof Success) {
            action.invoke(((Success) this).getData());
        }
        return this;
    }

    private CoroutineResult() {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "retry", "", "<init>", "(Lcom/cms/ad/sdk/api/AdError;Z)V", "getAdError", "()Lcom/cms/ad/sdk/api/AdError;", "getRetry", "()Z", "setRetry", "(Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure extends CoroutineResult {

        @NotNull
        private final AdError adError;
        private boolean retry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull AdError adError, boolean z) {
            super(null);
            adError.getClass();
            this.adError = adError;
            this.retry = z;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, AdError adError, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                adError = failure.adError;
            }
            if ((i2 & 2) != 0) {
                z = failure.retry;
            }
            return failure.copy(adError, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AdError getAdError() {
            return this.adError;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRetry() {
            return this.retry;
        }

        @NotNull
        public final Failure copy(@NotNull AdError adError, boolean retry) {
            adError.getClass();
            return new Failure(adError, retry);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.b(this.adError, failure.adError) && this.retry == failure.retry;
        }

        @NotNull
        public final AdError getAdError() {
            return this.adError;
        }

        public final boolean getRetry() {
            return this.retry;
        }

        public int hashCode() {
            return Boolean.hashCode(this.retry) + (this.adError.hashCode() * 31);
        }

        public final void setRetry(boolean z) {
            this.retry = z;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Failure(adError=");
            sb.append(this.adError);
            sb.append(", retry=");
            return v10.k(sb, this.retry, ')');
        }

        public /* synthetic */ Failure(AdError adError, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(adError, (i2 & 2) != 0 ? false : z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0015\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J2\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "data", "retry", "", "code", "", "<init>", "(Ljava/lang/Object;ZI)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getRetry", "()Z", "setRetry", "(Z)V", "getCode", "()I", "setCode", "(I)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;ZI)Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", "equals", "other", "", "hashCode", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success<T> extends CoroutineResult<T> {
        private int code;
        private final T data;
        private boolean retry;

        public /* synthetic */ Success(Object obj, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, boolean z, int i2, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                obj = success.data;
            }
            if ((i3 & 2) != 0) {
                z = success.retry;
            }
            if ((i3 & 4) != 0) {
                i2 = success.code;
            }
            return success.copy(obj, z, i2);
        }

        public final T component1() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRetry() {
            return this.retry;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final Success<T> copy(T data, boolean retry, int code) {
            return new Success<>(data, retry, code);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.b(this.data, success.data) && this.retry == success.retry && this.code == success.code;
        }

        public final int getCode() {
            return this.code;
        }

        public final T getData() {
            return this.data;
        }

        public final boolean getRetry() {
            return this.retry;
        }

        public int hashCode() {
            T t = this.data;
            return Integer.hashCode(this.code) + qub.a((t == null ? 0 : t.hashCode()) * 31, 31, this.retry);
        }

        public final void setCode(int i2) {
            this.code = i2;
        }

        public final void setRetry(boolean z) {
            this.retry = z;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(this.data);
            sb.append(", retry=");
            sb.append(this.retry);
            sb.append(", code=");
            return v10.g(sb, this.code, ')');
        }

        public Success(T t, boolean z, int i2) {
            super(null);
            this.data = t;
            this.retry = z;
            this.code = i2;
        }
    }
}
