package io.adjoe.sdk;

import io.adjoe.core.net.w1;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u001b\u001cB=\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rB\u0015\b\u0016\u0012\n\u0010\u000e\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\f\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\n\u0010\u001a¨\u0006\u001d"}, d2 = {"Lio/adjoe/sdk/PlaytimeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "", "cause", "Lio/adjoe/sdk/PlaytimeException$ErrorType;", "errorType", "", "isRetryable", "code", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Lio/adjoe/sdk/PlaytimeException$ErrorType;ZLjava/lang/String;)V", "exception", "(Ljava/lang/Exception;)V", "a", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "b", "Lio/adjoe/sdk/PlaytimeException$ErrorType;", "getErrorType", "()Lio/adjoe/sdk/PlaytimeException$ErrorType;", "c", "Z", "()Z", "ErrorType", "Errors", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class PlaytimeException extends Exception {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String code;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ErrorType errorType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean isRetryable;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.sdk.PlaytimeException$ErrorType[], still in use, count: 1, list:
      (r0v1 io.adjoe.sdk.PlaytimeException$ErrorType[]) from 0x0042: INVOKE (r0v1 io.adjoe.sdk.PlaytimeException$ErrorType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:67)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/PlaytimeException$ErrorType;", "", "NETWORK", "NETWORK_VPN", "API", "RESPONSE_FORMAT", "SDK_CONFIG", "UNKNOWN", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ErrorType {
        NETWORK,
        NETWORK_VPN,
        API,
        RESPONSE_FORMAT,
        SDK_CONFIG,
        UNKNOWN;

        public static final /* synthetic */ EnumEntries b;

        static {
            b = kotlin.enums.a.a(errorTypeArr);
        }

        public ErrorType() {
            super(str, i);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static ErrorType valueOf(String str) {
            return (ErrorType) Enum.valueOf(ErrorType.class, str);
        }

        public static ErrorType[] values() {
            return (ErrorType[]) a.clone();
        }
    }

    public /* synthetic */ PlaytimeException(String str, Throwable th, ErrorType errorType, boolean z, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th, (i2 & 4) != 0 ? ErrorType.UNKNOWN : errorType, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str2);
    }

    @NotNull
    public String getCode() {
        return this.code;
    }

    @NotNull
    public ErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: isRetryable, reason: from getter */
    public boolean getIsRetryable() {
        return this.isRetryable;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0004\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lio/adjoe/sdk/PlaytimeException$Errors;", "", "Lio/adjoe/sdk/a;", "Lio/adjoe/sdk/PlaytimeException;", "getThrowable", "()Lio/adjoe/sdk/PlaytimeException;", "", "cause", "(Ljava/lang/Throwable;)Lio/adjoe/sdk/PlaytimeException;", "", "message", "(Ljava/lang/String;)Lio/adjoe/sdk/PlaytimeException;", "Companion", "CONTEXT_IS_NULL", "ACTIVITY_IS_NULL", "CONTAINER_IS_NULL", "INIT_NOT_RUN_IN_MAIN", "GET_CATALOG_INTENT_NOT_RUN_IN_MAIN", "DEVICE_ERROR", "BUNDLE_NOT_AVAILABLE", "CATALOG_NOT_AVAILABLE", "USAGE_PERMISSION_NOT_GIVEN", "USAGE_PERMISSION_ALREADY_GIVEN", "TOS_NOT_GIVEN", "PARTNER_APP_IS_NULL", "OLD_GAID_EXIST", "MALFORMED_TIMESTAMP", "EMPTY_SDK_HASH", "INVALID_SDK_HASH", "INTERNAL_ERROR", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Errors implements a {
        public static final Errors ACTIVITY_IS_NULL;
        public static final Errors BUNDLE_NOT_AVAILABLE;
        public static final Errors CATALOG_NOT_AVAILABLE;
        public static final Errors CONTAINER_IS_NULL;
        public static final Errors CONTEXT_IS_NULL;
        public static final Errors DEVICE_ERROR;
        public static final Errors EMPTY_SDK_HASH;
        public static final Errors GET_CATALOG_INTENT_NOT_RUN_IN_MAIN;
        public static final Errors INIT_NOT_RUN_IN_MAIN;
        public static final Errors INTERNAL_ERROR;
        public static final Errors INVALID_SDK_HASH;
        public static final Errors MALFORMED_TIMESTAMP;
        public static final Errors OLD_GAID_EXIST;
        public static final Errors PARTNER_APP_IS_NULL;
        public static final Errors TOS_NOT_GIVEN;
        public static final Errors USAGE_PERMISSION_ALREADY_GIVEN;
        public static final Errors USAGE_PERMISSION_NOT_GIVEN;
        public static final /* synthetic */ Errors[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            f fVar = new f();
            CONTEXT_IS_NULL = fVar;
            b bVar = new b();
            ACTIVITY_IS_NULL = bVar;
            e eVar = new e();
            CONTAINER_IS_NULL = eVar;
            j jVar = new j();
            INIT_NOT_RUN_IN_MAIN = jVar;
            i iVar = new i();
            GET_CATALOG_INTENT_NOT_RUN_IN_MAIN = iVar;
            g gVar = new g();
            DEVICE_ERROR = gVar;
            c cVar = new c();
            BUNDLE_NOT_AVAILABLE = cVar;
            d dVar = new d();
            CATALOG_NOT_AVAILABLE = dVar;
            s sVar = new s();
            USAGE_PERMISSION_NOT_GIVEN = sVar;
            q qVar = new q();
            USAGE_PERMISSION_ALREADY_GIVEN = qVar;
            p pVar = new p();
            TOS_NOT_GIVEN = pVar;
            o oVar = new o();
            PARTNER_APP_IS_NULL = oVar;
            n nVar = new n();
            OLD_GAID_EXIST = nVar;
            m mVar = new m();
            MALFORMED_TIMESTAMP = mVar;
            h hVar = new h();
            EMPTY_SDK_HASH = hVar;
            l lVar = new l();
            INVALID_SDK_HASH = lVar;
            k kVar = new k();
            INTERNAL_ERROR = kVar;
            Errors[] errorsArr = {fVar, bVar, eVar, jVar, iVar, gVar, cVar, dVar, sVar, qVar, pVar, oVar, nVar, mVar, hVar, lVar, kVar};
            a = errorsArr;
            b = kotlin.enums.a.a(errorsArr);
            INSTANCE = new Companion();
        }

        public Errors(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            super(str, i2);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static Errors valueOf(String str) {
            return (Errors) Enum.valueOf(Errors.class, str);
        }

        public static Errors[] values() {
            return (Errors[]) a.clone();
        }

        @NotNull
        public ErrorType getErrorType() {
            return ErrorType.UNKNOWN;
        }

        @Override // io.adjoe.sdk.a
        @Nullable
        public abstract /* synthetic */ String getMessage();

        @Override // io.adjoe.sdk.a
        public /* bridge */ /* synthetic */ int getOrdinal() {
            return ordinal();
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeException m671getThrowable(@NotNull Throwable cause) {
            cause.getClass();
            return new PlaytimeException(w1.a(this, "PlaytimeException", cause), cause, getErrorType(), isRetryable(), w1.a(this, "PlaytimeException"));
        }

        public boolean isRetryable() {
            return false;
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeException m669getThrowable() {
            return new PlaytimeException(w1.a(this, "PlaytimeException", null), null, getErrorType(), isRetryable(), w1.a(this, "PlaytimeException"));
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeException m670getThrowable(@NotNull String message) {
            message.getClass();
            return new PlaytimeException(message, null, null, false, null, 30, null);
        }
    }

    public PlaytimeException(@Nullable String str, @Nullable Throwable th) {
        this(str, th, null, false, null, 28, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaytimeException(@Nullable String str, @Nullable Throwable th, @NotNull ErrorType errorType) {
        this(str, th, errorType, false, null, 24, null);
        errorType.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaytimeException(@Nullable String str, @Nullable Throwable th, @NotNull ErrorType errorType, boolean z) {
        this(str, th, errorType, z, null, 16, null);
        errorType.getClass();
    }

    public PlaytimeException(@Nullable String str) {
        this(str, null, null, false, null, 30, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaytimeException(@Nullable String str, @Nullable Throwable th, @NotNull ErrorType errorType, boolean z, @NotNull String str2) {
        super(str, th);
        errorType.getClass();
        str2.getClass();
        this.errorType = errorType;
        this.isRetryable = z;
        this.code = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaytimeException(@NotNull Exception exc) {
        super(exc);
        exc.getClass();
        this.errorType = ErrorType.UNKNOWN;
        this.isRetryable = false;
        this.code = "";
    }
}
