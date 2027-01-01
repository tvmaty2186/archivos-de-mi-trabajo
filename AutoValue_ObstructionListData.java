package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzqu;
import defpackage.ij6;
import defpackage.j2b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_ObstructionListData extends ObstructionListData {
    private final zzqu<ObstructionListData.ObstructionData> obstructions;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends ObstructionListData.Builder {
        private zzqu<ObstructionListData.ObstructionData> obstructions;

        @Override // com.google.ads.interactivemedia.v3.impl.data.ObstructionListData.Builder
        public ObstructionListData build() {
            zzqu<ObstructionListData.ObstructionData> zzquVar = this.obstructions;
            byte[] bArr = null;
            if (zzquVar != null) {
                return new AutoValue_ObstructionListData(zzquVar, bArr);
            }
            j2b.h("Missing required properties: obstructions");
            return null;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.ObstructionListData.Builder
        public ObstructionListData.Builder obstructions(List<ObstructionListData.ObstructionData> list) {
            this.obstructions = zzqu.zzk(list);
            return this;
        }
    }

    private AutoValue_ObstructionListData(zzqu<ObstructionListData.ObstructionData> zzquVar) {
        this.obstructions = zzquVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ObstructionListData) {
            return this.obstructions.equals(((ObstructionListData) obj).obstructions());
        }
        return false;
    }

    public int hashCode() {
        return this.obstructions.hashCode() ^ 1000003;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ObstructionListData
    public zzqu<ObstructionListData.ObstructionData> obstructions() {
        return this.obstructions;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.obstructions);
        return ij6.q(new StringBuilder(strValueOf.length() + 34), "ObstructionListData{obstructions=", strValueOf, "}");
    }

    public /* synthetic */ AutoValue_ObstructionListData(zzqu zzquVar, byte[] bArr) {
        this(zzquVar);
    }
}
