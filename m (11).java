package io.adjoe.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m extends PlaytimeException.Errors {
    public m() {
        super("MALFORMED_TIMESTAMP", 13, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Malformed Timestamp";
    }
}
