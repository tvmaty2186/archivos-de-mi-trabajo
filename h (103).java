package com.facebook.internal;

import android.content.Intent;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.facebook.v {
    public static final com.facebook.l b = new com.facebook.l(6);
    public static final HashMap c = new HashMap();
    public final HashMap a = new HashMap();

    public final boolean a(int i2, int i3, Intent intent) {
        g gVar;
        g gVar2 = (g) this.a.get(Integer.valueOf(i2));
        if (gVar2 != null) {
            return gVar2.a(i3, intent);
        }
        synchronized (b) {
            gVar = (g) c.get(Integer.valueOf(i2));
        }
        if (gVar != null) {
            return gVar.a(i3, intent);
        }
        return false;
    }
}
