package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zi0 implements iq4 {
    public String a;
    public String b;
    public boolean c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi0)) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        return this.a.equals(zi0Var.a) && Intrinsics.b(this.b, zi0Var.b) && this.c == zi0Var.c;
    }

    @Override // defpackage.iq4
    public final String getDisplayRedPointTabMark() {
        return null;
    }

    @Override // defpackage.iq4
    public final String getId() {
        return this.a;
    }

    @Override // defpackage.iq4
    public final String getItemName() {
        return this.b;
    }

    @Override // defpackage.iq4
    public final String getItemPicture() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return qub.a(qub.a((iHashCode + (str == null ? 0 : str.hashCode())) * 961, 31, this.c), 961, false);
    }

    @Override // defpackage.iq4
    public final boolean isDisplayRedPoint() {
        return false;
    }

    @Override // defpackage.iq4
    /* JADX INFO: renamed from: isItemSelect */
    public final boolean getIsItemSelect() {
        return this.c;
    }

    @Override // defpackage.iq4
    public final void setItemSelect(boolean z) {
        this.c = z;
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        return js1.l(dv9.o("TagListInfo(id=", str, ", itemName=", str2, ", itemPicture=null, isItemSelect="), this.c, ", isDisplayRedPoint=false, displayRedPointTabMark=null, recommendBooks=null)");
    }

    @Override // defpackage.iq4
    public final void setDisplayRedPoint(boolean z) {
    }
}
