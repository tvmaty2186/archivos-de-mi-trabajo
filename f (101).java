package com.google.common.base;

import defpackage.l51;
import defpackage.m51;
import defpackage.ph6;
import defpackage.wj1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends a {
    public final CharSequence c;
    public final m51 d;
    public int e = 0;
    public int f;
    public final /* synthetic */ ph6 g;

    public f(ph6 ph6Var, wj1 wj1Var, CharSequence charSequence) {
        this.g = ph6Var;
        this.d = (m51) wj1Var.c;
        this.f = wj1Var.b;
        this.c = charSequence;
    }

    @Override // com.google.common.base.a
    public final Object a() {
        m51 m51Var;
        int i2 = this.e;
        while (true) {
            int i3 = this.e;
            if (i3 == -1) {
                this.a = AbstractIterator$State.DONE;
                return null;
            }
            l51 l51Var = (l51) this.g.b;
            CharSequence charSequence = this.c;
            int iB = l51Var.b(charSequence, i3);
            if (iB == -1) {
                iB = charSequence.length();
                this.e = -1;
            } else {
                this.e = iB + 1;
            }
            int i4 = this.e;
            if (i4 != i2) {
                while (true) {
                    m51Var = this.d;
                    if (i2 >= iB || !m51Var.c(charSequence.charAt(i2))) {
                        break;
                    }
                    i2++;
                }
                while (iB > i2 && m51Var.c(charSequence.charAt(iB - 1))) {
                    iB--;
                }
                int i5 = this.f;
                if (i5 == 1) {
                    iB = charSequence.length();
                    this.e = -1;
                    while (iB > i2 && m51Var.c(charSequence.charAt(iB - 1))) {
                        iB--;
                    }
                } else {
                    this.f = i5 - 1;
                }
                return charSequence.subSequence(i2, iB).toString();
            }
            int i6 = i4 + 1;
            this.e = i6;
            if (i6 > charSequence.length()) {
                this.e = -1;
            }
        }
    }
}
