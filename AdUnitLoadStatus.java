package com.cms.ad.sdk.cache;

import com.cms.ad.sdk.strategy.CoroutineResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "", "<init>", "()V", "Idle", "Loading", "Success", "Fail", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Fail;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Idle;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Loading;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Success;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdUnitLoadStatus {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Fail;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "result", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;", "<init>", "(Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;)V", "getResult", "()Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Fail extends AdUnitLoadStatus {

        @NotNull
        private final CoroutineResult.Failure result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fail(@NotNull CoroutineResult.Failure failure) {
            super(null);
            failure.getClass();
            this.result = failure;
        }

        public static /* synthetic */ Fail copy$default(Fail fail, CoroutineResult.Failure failure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                failure = fail.result;
            }
            return fail.copy(failure);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CoroutineResult.Failure getResult() {
            return this.result;
        }

        @NotNull
        public final Fail copy(@NotNull CoroutineResult.Failure result) {
            result.getClass();
            return new Fail(result);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fail) && Intrinsics.b(this.result, ((Fail) other).result);
        }

        @NotNull
        public final CoroutineResult.Failure getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "Fail error=" + this.result;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Idle;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "<init>", "()V", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends AdUnitLoadStatus {

        @NotNull
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Loading;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "<init>", "()V", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends AdUnitLoadStatus {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004J\r\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\u0017\u0010\u000b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitLoadStatus$Success;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "result", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", "<init>", "(Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;)V", "getResult", "()Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends AdUnitLoadStatus {

        @NotNull
        private final CoroutineResult.Success<?> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull CoroutineResult.Success<?> success) {
            super(null);
            success.getClass();
            this.result = success;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, CoroutineResult.Success success2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                success2 = success.result;
            }
            return success.copy(success2);
        }

        @NotNull
        public final CoroutineResult.Success<?> component1() {
            return this.result;
        }

        @NotNull
        public final Success copy(@NotNull CoroutineResult.Success<?> result) {
            result.getClass();
            return new Success(result);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.b(this.result, ((Success) other).result);
        }

        @NotNull
        public final CoroutineResult.Success<?> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AdUnitLoadStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdUnitLoadStatus() {
    }
}
