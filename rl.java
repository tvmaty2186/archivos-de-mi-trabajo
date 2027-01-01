package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rl {
    public final Context a;

    public rl(Context context, int i2) {
        switch (i2) {
            case 1:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context.getApplicationContext();
                break;
        }
    }
}
