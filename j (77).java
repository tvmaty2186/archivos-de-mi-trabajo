package com.facebook.datasource;

import defpackage.gf8;
import defpackage.i93;
import defpackage.l2a;
import defpackage.tv;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements l2a {
    public final ArrayList a;

    public j(ArrayList arrayList) {
        gf8.i("List of suppliers is empty!", !arrayList.isEmpty());
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return tv.k(this.a, ((j) obj).a);
        }
        return false;
    }

    @Override // defpackage.l2a
    public final Object get() {
        return new i(this);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.y(this.a, "list");
        return i93VarJ0.toString();
    }
}
