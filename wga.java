package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wga {
    public static final wga d = new wga(new uga[0]);
    public final int a;
    public final ImmutableList b;
    public int c;

    static {
        jya.J(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wga(uga... ugaVarArr) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(ugaVarArr);
        this.b = immutableListCopyOf;
        this.a = ugaVarArr.length;
        int i2 = 0;
        while (i2 < immutableListCopyOf.size()) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < immutableListCopyOf.size(); i4++) {
                if (((uga) immutableListCopyOf.get(i2)).equals(immutableListCopyOf.get(i4))) {
                    te6.c0("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final uga a(int i2) {
        return (uga) this.b.get(i2);
    }

    public final int b(uga ugaVar) {
        int iIndexOf = this.b.indexOf(ugaVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wga.class == obj.getClass()) {
            wga wgaVar = (wga) obj;
            if (this.a == wgaVar.a && this.b.equals(wgaVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }

    public final String toString() {
        return this.b.toString();
    }
}
