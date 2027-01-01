package defpackage;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import java.io.File;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ql3 implements rk3 {
    public final File a;

    public ql3(File file) {
        this.a = file;
    }

    @Override // defpackage.rk3
    public final Object a(Continuation continuation) {
        String str = ul7.b;
        File file = this.a;
        return new qq9(new sl3(nl4.y(file), fm3.a, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(vm3.l(file)), DataSource.DISK);
    }
}
