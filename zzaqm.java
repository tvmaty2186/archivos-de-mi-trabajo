package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqm implements zzasc {
    private final List zza;

    public zzaqm(int i2) {
        this.zza = zzgzb.zzi();
    }

    private final zzars zzc(zzasb zzasbVar) {
        return new zzars(zze(zzasbVar), "video/mp2t");
    }

    private final zzash zzd(zzasb zzasbVar) {
        return new zzash(zze(zzasbVar), "video/mp2t");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    private final List zze(zzasb zzasbVar) {
        String str;
        int i2;
        List listSingletonList;
        zzey zzeyVar = new zzey(zzasbVar.zze);
        ArrayList arrayList = this.zza;
        while (zzeyVar.zzd() > 0) {
            int iZzs = zzeyVar.zzs();
            int iZzg = zzeyVar.zzg() + zzeyVar.zzs();
            if (iZzs == 134) {
                arrayList = new ArrayList();
                int iZzs2 = zzeyVar.zzs() & 31;
                for (int i3 = 0; i3 < iZzs2; i3++) {
                    String strZzK = zzeyVar.zzK(3, StandardCharsets.UTF_8);
                    int iZzs3 = zzeyVar.zzs();
                    boolean z = (iZzs3 & 128) != 0;
                    if (z) {
                        i2 = iZzs3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte bZzs = (byte) zzeyVar.zzs();
                    zzeyVar.zzk(1);
                    if (z) {
                        int i4 = bZzs & 64;
                        int i5 = zzdr.zza;
                        listSingletonList = Collections.singletonList(i4 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    zzt zztVar = new zzt();
                    zztVar.zzo(str);
                    zztVar.zze(strZzK);
                    zztVar.zzN(i2);
                    zztVar.zzr(listSingletonList);
                    arrayList.add(zztVar.zzQ());
                }
            }
            zzeyVar.zzh(iZzg);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final SparseArray zza() {
        return new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    @Nullable
    public final zzase zzb(int i2, zzasb zzasbVar) {
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new zzari(new zzarb(zzasbVar.zzb, zzasbVar.zza(), "video/mp2t"));
            }
            if (i2 == 21) {
                return new zzari(new zzaqz("video/mp2t"));
            }
            if (i2 == 27) {
                return new zzari(new zzaqw(zzc(zzasbVar), false, false, "video/mp2t"));
            }
            if (i2 == 36) {
                return new zzari(new zzaqy(zzc(zzasbVar), "video/mp2t"));
            }
            if (i2 == 45) {
                return new zzari(new zzarc("video/mp2t"));
            }
            if (i2 == 89) {
                return new zzari(new zzaqo(zzasbVar.zzd, "video/mp2t"));
            }
            if (i2 == 172) {
                return new zzari(new zzaqi(zzasbVar.zzb, zzasbVar.zza(), "video/mp2t"));
            }
            if (i2 == 257) {
                return new zzarq(new zzarh("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i2 != 128) {
                if (i2 != 129) {
                    if (i2 != 138) {
                        if (i2 == 139) {
                            return new zzari(new zzaqn(zzasbVar.zzb, zzasbVar.zza(), 5408, "video/mp2t"));
                        }
                        switch (i2) {
                            case 15:
                                return new zzari(new zzaql(false, zzasbVar.zzb, zzasbVar.zza(), "video/mp2t"));
                            case 16:
                                return new zzari(new zzaqu(zzd(zzasbVar), "video/mp2t"));
                            case 17:
                                return new zzari(new zzara(zzasbVar.zzb, zzasbVar.zza(), "video/mp2t"));
                            default:
                                switch (i2) {
                                    case 134:
                                        return new zzarq(new zzarh(MimeTypes.APPLICATION_SCTE35, "video/mp2t"));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                    return new zzari(new zzaqn(zzasbVar.zzb, zzasbVar.zza(), 4096, "video/mp2t"));
                }
                return new zzari(new zzaqf(zzasbVar.zzb, zzasbVar.zza(), "video/mp2t"));
            }
        }
        return new zzari(new zzaqr(zzd(zzasbVar), "video/mp2t"));
    }

    public zzaqm() {
        this(0);
    }

    public zzaqm(int i2, List list) {
        this.zza = list;
    }
}
