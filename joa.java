package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class joa implements voa {
    public final ReadableMap a;
    public final Callback b;
    public final /* synthetic */ zoa c;

    public joa(zoa zoaVar, ReadableMap readableMap, Callback callback) {
        this.c = zoaVar;
        this.a = readableMap;
        this.b = callback;
    }

    @Override // defpackage.voa
    public final void execute() {
        mx6 mx6Var = this.c.b;
        synchronized (mx6Var) {
            mx6Var.g.getClass();
            LegacyArchitectureLogLevel.ERROR.getClass();
        }
    }
}
