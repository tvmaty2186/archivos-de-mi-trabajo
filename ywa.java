package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ywa implements ql6 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList(HttpHost.DEFAULT_SCHEME_NAME, "https")));
    public final ql6 a;

    public ywa(ql6 ql6Var) {
        this.a = ql6Var;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        return this.a.a(new r94(((Uri) obj).toString()), i2, i3, ih7Var);
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }
}
