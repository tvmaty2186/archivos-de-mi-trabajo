package defpackage;

import com.newleaf.app.android.victor.notification.PushItemBean;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zc8 {
    public static PushItemBean a(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        return (PushItemBean) qc4.a.fromJson(rv.x(bArr), PushItemBean.class);
    }
}
