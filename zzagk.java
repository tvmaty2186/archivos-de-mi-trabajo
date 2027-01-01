package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagk implements zzagu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final zzagj zzc = new zzagj(zzagh.zza);
    private static final zzagj zzd = new zzagj(zzagg.zza);

    @Nullable
    private zzgzb zze;
    private final zzaof zzf = new zzaoa();

    private final void zzc(int i2, List list) {
        switch (i2) {
            case 0:
                list.add(new zzaqe());
                break;
            case 1:
                list.add(new zzaqh());
                break;
            case 2:
                list.add(new zzaqk(0));
                break;
            case 3:
                list.add(new zzaif(0));
                break;
            case 4:
                zzago zzagoVarZza = zzc.zza(0);
                if (zzagoVarZza == null) {
                    list.add(new zzaiw(0));
                } else {
                    list.add(zzagoVarZza);
                }
                break;
            case 5:
                list.add(new zzaiz());
                break;
            case 6:
                list.add(new zzala(this.zzf, 0));
                break;
            case 7:
                list.add(new zzali(0, C.TIME_UNSET));
                break;
            case 8:
                zzaof zzaofVar = this.zzf;
                list.add(new zzaml(zzaofVar, 704, null, null, zzgzb.zzi(), null));
                list.add(new zzamx(zzaofVar, 160));
                break;
            case 9:
                list.add(new zzano());
                break;
            case 10:
                list.add(new zzaro());
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzgzb.zzi();
                }
                list.add(new zzarz(1, 0, this.zzf, new zzfn(0L), new zzaqm(0, this.zze), 112800));
                break;
            case 12:
                list.add(new zzasm());
                break;
            case 14:
                list.add(new zzajh(0));
                break;
            case 15:
                zzago zzagoVarZza2 = zzd.zza(new Object[0]);
                if (zzagoVarZza2 != null) {
                    list.add(zzagoVarZza2);
                }
                break;
            case 16:
                list.add(new zzaij(0, this.zzf));
                break;
            case 17:
                list.add(new zzany());
                break;
            case 18:
                list.add(new zzasr());
                break;
            case 19:
                list.add(new zzair());
                break;
            case 20:
                list.add(new zzajf(0));
                break;
            case 21:
                list.add(new zzaiq());
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final synchronized zzago[] zza() {
        return zzb(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d6 A[PHI: r18
      0x01d6: PHI (r18v2 int) = (r18v0 int), (r18v1 int), (r18v1 int) binds: [B:125:0x01d4, B:128:0x01e2, B:131:0x01ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzagu
    public final synchronized zzago[] zzb(Uri uri, Map map) {
        ArrayList arrayList;
        int i2;
        try {
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = null;
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
            }
            int i3 = 6;
            int i4 = 1;
            if (str != null) {
                String strZzh = zzas.zzh(str);
                switch (strZzh.hashCode()) {
                    case -2123537834:
                        if (strZzh.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1662384011:
                        if (strZzh.equals("video/mp2p")) {
                            i2 = 10;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1662384007:
                        if (strZzh.equals("video/mp2t")) {
                            i2 = 11;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1662095187:
                        if (strZzh.equals("video/webm")) {
                            i2 = 6;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1606874997:
                        if (strZzh.equals(MimeTypes.AUDIO_AMR_WB)) {
                            i2 = 3;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1487656890:
                        if (strZzh.equals("image/avif")) {
                            i2 = 21;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1487464693:
                        if (strZzh.equals("image/heic")) {
                            i2 = 20;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1487464690:
                        if (strZzh.equals("image/heif")) {
                            i2 = 20;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1487394660:
                        if (strZzh.equals("image/jpeg")) {
                            i2 = 14;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1487018032:
                        if (strZzh.equals("image/webp")) {
                            i2 = 18;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1248337486:
                        if (strZzh.equals(MimeTypes.APPLICATION_MP4)) {
                            i2 = 8;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1079884372:
                        if (strZzh.equals("video/x-msvideo")) {
                            i2 = 16;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -1004728940:
                        if (strZzh.equals(MimeTypes.TEXT_VTT)) {
                            i2 = 13;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -879272239:
                        if (strZzh.equals("image/bmp")) {
                            i2 = 19;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -879258763:
                        if (strZzh.equals("image/png")) {
                            i2 = 17;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -387023398:
                        if (strZzh.equals("audio/x-matroska")) {
                            i2 = 6;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case -43467528:
                        if (strZzh.equals(MimeTypes.APPLICATION_WEBM)) {
                            i2 = 6;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 13915911:
                        if (strZzh.equals("video/x-flv")) {
                            i2 = 5;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187078296:
                        if (strZzh.equals(MimeTypes.AUDIO_AC3)) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187078297:
                        if (strZzh.equals("audio/ac4")) {
                            i2 = 1;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187078669:
                        if (strZzh.equals("audio/amr")) {
                            i2 = 3;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187090232:
                        if (strZzh.equals(MimeTypes.AUDIO_MP4)) {
                            i2 = 8;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187091926:
                        if (strZzh.equals("audio/ogg")) {
                            i2 = 9;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 187099443:
                        if (strZzh.equals("audio/wav")) {
                            i2 = 12;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1331848029:
                        if (strZzh.equals(MimeTypes.VIDEO_MP4)) {
                            i2 = 8;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1503095341:
                        if (strZzh.equals(MimeTypes.AUDIO_AMR_NB)) {
                            i2 = 3;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1504578661:
                        if (strZzh.equals(MimeTypes.AUDIO_E_AC3)) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1504619009:
                        if (strZzh.equals(MimeTypes.AUDIO_FLAC)) {
                            i2 = 4;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1504824762:
                        if (strZzh.equals("audio/midi")) {
                            i2 = 15;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1504831518:
                        if (strZzh.equals(MimeTypes.AUDIO_MPEG)) {
                            i2 = 7;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 1505118770:
                        if (strZzh.equals(MimeTypes.AUDIO_WEBM)) {
                            i2 = 6;
                        } else {
                            i2 = -1;
                        }
                        break;
                    case 2039520277:
                        if (strZzh.equals("video/x-matroska")) {
                            i2 = 6;
                        } else {
                            i2 = -1;
                        }
                        break;
                    default:
                        i2 = -1;
                        break;
                }
            } else {
                i2 = -1;
            }
            if (i2 != -1) {
                zzc(i2, arrayList);
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                i3 = -1;
            } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                i3 = 0;
            } else if (lastPathSegment.endsWith(".ac4")) {
                i3 = i4;
            } else {
                i4 = 2;
                if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                    i3 = i4;
                } else if (lastPathSegment.endsWith(".amr")) {
                    i3 = 3;
                } else if (lastPathSegment.endsWith(".flac")) {
                    i3 = 4;
                } else if (lastPathSegment.endsWith(".flv")) {
                    i3 = 5;
                } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                    i3 = 15;
                } else if (!lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) && !lastPathSegment.endsWith(".webm")) {
                    if (lastPathSegment.endsWith(".mp3")) {
                        i3 = 7;
                    } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                        i3 = 8;
                    } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                        i3 = 9;
                    } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                        i3 = 10;
                    } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                        i3 = 11;
                    } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                        i3 = 12;
                    } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                        i3 = 13;
                    } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                        i3 = 14;
                    } else if (lastPathSegment.endsWith(".avi")) {
                        i3 = 16;
                    } else if (lastPathSegment.endsWith(".png")) {
                        i3 = 17;
                    } else if (lastPathSegment.endsWith(".webp")) {
                        i3 = 18;
                    } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                        i3 = 19;
                    } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                        i3 = 20;
                    } else if (lastPathSegment.endsWith(".avif")) {
                        i3 = 21;
                    } else {
                        i3 = -1;
                    }
                }
            }
            if (i3 != -1 && i3 != i2) {
                zzc(i3, arrayList);
            }
            int[] iArr = zzb;
            for (int i5 = 0; i5 < 21; i5++) {
                int i6 = iArr[i5];
                if (i6 != i2 && i6 != i3) {
                    zzc(i6, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzago[]) arrayList.toArray(new zzago[0]);
    }
}
