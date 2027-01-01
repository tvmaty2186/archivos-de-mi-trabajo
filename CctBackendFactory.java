package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import defpackage.aw1;
import defpackage.bka;
import defpackage.o21;
import defpackage.s80;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory {
    public bka create(aw1 aw1Var) {
        Context context = ((s80) aw1Var).a;
        s80 s80Var = (s80) aw1Var;
        return new o21(context, s80Var.b, s80Var.c);
    }
}
