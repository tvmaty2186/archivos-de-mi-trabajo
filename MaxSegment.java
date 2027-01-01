package com.applovin.mediation;

import com.applovin.impl.sdk.p;
import defpackage.jl5;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaxSegment {
    private final int a;
    private final List b;

    public MaxSegment(int i2, List<Integer> list) {
        this.a = i2;
        this.b = list;
        a(i2);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            a(it.next().intValue());
        }
    }

    private void a(int i2) {
        if (i2 >= 0) {
            return;
        }
        p.h("MaxSegment", "Please ensure that the segment value entered is a non-negative number in the range of [0, 2147483647]: " + i2);
    }

    public int getKey() {
        return this.a;
    }

    public List<Integer> getValues() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxSegment{key=");
        sb.append(this.a);
        sb.append(", values=");
        return jl5.k(sb, this.b, '}');
    }
}
