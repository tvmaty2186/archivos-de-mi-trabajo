package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.ij6;
import defpackage.j2b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_IconsViewData extends IconsViewData {
    private final List<IconData> icons;

    public AutoValue_IconsViewData(List<IconData> list) {
        if (list != null) {
            this.icons = list;
        } else {
            j2b.o("Null icons");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IconsViewData) {
            return this.icons.equals(((IconsViewData) obj).icons());
        }
        return false;
    }

    public int hashCode() {
        return this.icons.hashCode() ^ 1000003;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconsViewData
    public List<IconData> icons() {
        return this.icons;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.icons);
        return ij6.q(new StringBuilder(strValueOf.length() + 21), "IconsViewData{icons=", strValueOf, "}");
    }
}
