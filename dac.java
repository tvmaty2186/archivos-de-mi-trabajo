package defpackage;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dac extends ThreadLocal {
    public final /* synthetic */ Supplier a;

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return this.a.get();
    }
}
