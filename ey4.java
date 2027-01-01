package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ey4 extends InputConnectionWrapper {
    public final /* synthetic */ kw3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey4(InputConnection inputConnection, kw3 kw3Var) {
        super(inputConnection, false);
        this.a = kw3Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        iy4 iy4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            iy4Var = new iy4(new gy4(inputContentInfo));
        }
        if (this.a.i(iy4Var, i2, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i2, bundle);
    }
}
