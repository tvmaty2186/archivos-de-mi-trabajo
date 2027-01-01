package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xga implements ku0 {
    public static final xga d = new xga(new vga[0]);
    public final int a;
    public final ImmutableList b;
    public int c;

    /* JADX WARN: Multi-variable type inference failed */
    public xga(vga... vgaVarArr) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(vgaVarArr);
        this.b = immutableListCopyOf;
        this.a = vgaVarArr.length;
        int i2 = 0;
        while (i2 < immutableListCopyOf.size()) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < immutableListCopyOf.size(); i4++) {
                if (((vga) immutableListCopyOf.get(i2)).equals(immutableListCopyOf.get(i4))) {
                    hw6.X("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final vga a(int i2) {
        return (vga) this.b.get(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xga.class == obj.getClass()) {
            xga xgaVar = (xga) obj;
            if (this.a == xgaVar.a && this.b.equals(xgaVar.b)) {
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
}
