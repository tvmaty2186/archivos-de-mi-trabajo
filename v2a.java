package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface v2a extends Closeable {
    String getDatabaseName();

    s2a getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);
}
