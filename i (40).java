package com.moloco.sdk.acm;

import com.facebook.q;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final h Companion = new h();
    public final q a;
    public long b;
    public final ArrayList c = new ArrayList();
    public final String d;

    public i(String str, q qVar) {
        this.a = qVar;
        this.d = str;
    }

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = this.c;
        if (arrayList.size() >= 10 || str.length() > 100 || str2.length() > 100) {
            return;
        }
        arrayList.add(new e(str, str2));
    }
}
