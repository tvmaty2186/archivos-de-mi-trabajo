package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeca {
    public final long zza;
    public final int[] zzb;

    private zzeca(long j, int[] iArr) {
        this.zza = j;
        this.zzb = iArr;
    }

    public static zzgzb zza(JsonReader jsonReader) throws IOException {
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            zzgzb zzgzbVarZzi = zzgzb.zzi();
            jsonReader.beginObject();
            zzeca zzecaVar = null;
            Long lValueOf = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Objects.equals(strNextName, "id")) {
                    lValueOf = Long.valueOf(jsonReader.nextLong());
                } else if (Objects.equals(strNextName, "event_types")) {
                    zzgyy zzgyyVar2 = new zzgyy();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzgyyVar2.zzf(Integer.valueOf(jsonReader.nextInt()));
                    }
                    jsonReader.endArray();
                    zzgzbVarZzi = zzgyyVar2.zzi();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (lValueOf != null && !zzgzbVarZzi.isEmpty()) {
                long jLongValue = lValueOf.longValue();
                int[] iArr = new int[zzgzbVarZzi.size()];
                for (int i3 = 0; i3 < zzgzbVarZzi.size(); i3++) {
                    iArr[i3] = ((Integer) zzgzbVarZzi.get(i3)).intValue();
                }
                zzecaVar = new zzeca(jLongValue, iArr);
            }
            if (zzecaVar != null) {
                zzgyyVar.zzf(zzecaVar);
            }
        }
        jsonReader.endArray();
        return zzgyyVar.zzi();
    }
}
