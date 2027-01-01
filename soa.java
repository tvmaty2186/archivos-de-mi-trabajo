package defpackage;

import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class soa extends yoa {
    public final int b;
    public final /* synthetic */ zoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soa(zoa zoaVar, int i2, int i3) {
        super(i2);
        this.c = zoaVar;
        this.b = i3;
    }

    @Override // defpackage.voa
    public final void execute() {
        try {
            this.c.b.m(this.a, this.b);
        } catch (RetryableMountingLayerException e) {
            ReactSoftExceptionLogger.logSoftException(zoa.z, e);
        }
    }
}
