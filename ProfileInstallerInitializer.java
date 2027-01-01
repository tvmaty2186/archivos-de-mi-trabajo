package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.fi4;
import defpackage.q88;
import defpackage.xx4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements xx4 {
    @Override // defpackage.xx4
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new q88(this, context.getApplicationContext()));
        return new fi4(25);
    }

    @Override // defpackage.xx4
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
