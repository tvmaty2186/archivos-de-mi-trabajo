package defpackage;

import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class noa extends yoa implements moa {
    public final String b;
    public final ReadableArray c;
    public int d;
    public final /* synthetic */ zoa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noa(zoa zoaVar, int i2, String str, ReadableArray readableArray) {
        super(i2);
        this.e = zoaVar;
        this.d = 0;
        this.b = str;
        this.c = readableArray;
    }

    @Override // defpackage.moa
    public final int a() {
        return this.d;
    }

    @Override // defpackage.moa
    public final void b() {
        this.d++;
    }

    @Override // defpackage.moa
    public final void c() {
        this.e.b.f(this.a, this.b, this.c);
    }

    @Override // defpackage.voa
    public final void execute() {
        try {
            this.e.b.f(this.a, this.b, this.c);
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException(zoa.z, new RuntimeException("Error dispatching View Command", th));
        }
    }
}
