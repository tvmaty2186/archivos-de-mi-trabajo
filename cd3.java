package defpackage;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cd3 implements tj3 {
    public final /* synthetic */ int a;
    public final Provider b;

    public /* synthetic */ cd3(Provider provider, int i2) {
        this.a = i2;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        int i2 = this.a;
        Provider provider = this.b;
        switch (i2) {
            case 0:
                String packageName = ((Context) provider.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                j2b.o("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new r69((Context) provider.get(), "com.google.android.datatransport.events", Integer.valueOf(r69.d).intValue());
        }
    }
}
