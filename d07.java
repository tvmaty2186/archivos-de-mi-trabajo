package defpackage;

import androidx.annotation.Nullable;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d07 {
    public Object createFailResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception {
        return null;
    }

    public abstract Object createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception;

    @Nullable
    public abstract byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable Object obj) throws Exception;

    public abstract void prepareHeaders(j07 j07Var, URLConnection uRLConnection);

    public void prepareRequest(j07 j07Var, URLConnection uRLConnection) {
    }
}
