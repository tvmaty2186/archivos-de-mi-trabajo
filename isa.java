package defpackage;

import android.content.Context;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import io.adjoe.core.net.v;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class isa implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ isa(Context context, String str, int i2) {
        this.a = i2;
        this.b = context;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return ContextExtensionsKt.unityAdsDataStoreFile(this.b, this.c);
            default:
                v.a(this.b, this.c);
                return null;
        }
    }
}
