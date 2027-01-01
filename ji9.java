package defpackage;

import android.os.Bundle;
import com.facebook.internal.a;
import com.facebook.internal.k;
import com.facebook.share.model.ShareContent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ji9 implements k {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;
    public final /* synthetic */ ShareContent c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ji9(a aVar, ShareContent shareContent, boolean z, int i2) {
        this.a = i2;
        this.b = aVar;
        this.c = shareContent;
        this.d = z;
    }

    @Override // com.facebook.internal.k
    public final Bundle f() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return sa2.k(this.b.a(), this.c, this.d);
    }

    @Override // com.facebook.internal.k
    public final Bundle getParameters() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return d94.k(this.b.a(), this.c, this.d);
    }
}
