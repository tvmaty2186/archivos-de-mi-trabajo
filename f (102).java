package com.google.firebase.sessions;

import defpackage.df9;
import defpackage.xj6;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final xj6 a;
    public final Function0 b;
    public final String c;
    public int d;
    public df9 e;

    public f() {
        xj6 xj6Var = xj6.o;
        SessionGenerator$1 sessionGenerator$1 = SessionGenerator$1.INSTANCE;
        sessionGenerator$1.getClass();
        this.a = xj6Var;
        this.b = sessionGenerator$1;
        this.c = a();
        this.d = -1;
    }

    public final String a() {
        String string = ((UUID) this.b.invoke()).toString();
        string.getClass();
        String lowerCase = kotlin.text.d.u(string, "-", "", false).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
