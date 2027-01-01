package defpackage;

import com.facebook.d;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.a;
import com.facebook.internal.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class aj6 extends mi9 {
    static {
        CallbackManagerImpl$RequestCodeOffset.Message.toRequestCode();
    }

    public aj6(d dVar, int i2) {
        super(dVar, i2);
        h.b.p(i2, new ri9(i2));
    }

    @Override // defpackage.mi9, com.facebook.internal.l
    public final a a() {
        return new a(this.d);
    }

    @Override // defpackage.mi9, com.facebook.internal.l
    public final List c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ki9(this));
        return arrayList;
    }

    @Override // defpackage.mi9
    public final boolean f() {
        return false;
    }
}
