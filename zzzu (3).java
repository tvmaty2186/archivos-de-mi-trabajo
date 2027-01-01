package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzzu extends zzvp {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        zzabbVar.zzc();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (zzabbVar.zzr() != 4) {
            String strZzf = zzabbVar.zzf();
            int iZzl = zzabbVar.zzl();
            switch (strZzf.hashCode()) {
                case -1181204563:
                    if (strZzf.equals("dayOfMonth")) {
                        i4 = iZzl;
                    }
                    break;
                case -1074026988:
                    if (strZzf.equals("minute")) {
                        i6 = iZzl;
                    }
                    break;
                case -906279820:
                    if (strZzf.equals("second")) {
                        i7 = iZzl;
                    }
                    break;
                case 3704893:
                    if (strZzf.equals("year")) {
                        i2 = iZzl;
                    }
                    break;
                case 104080000:
                    if (strZzf.equals("month")) {
                        i3 = iZzl;
                    }
                    break;
                case 985252545:
                    if (strZzf.equals("hourOfDay")) {
                        i5 = iZzl;
                    }
                    break;
            }
        }
        zzabbVar.zzd();
        return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            zzabdVar.zzm();
            return;
        }
        zzabdVar.zzd();
        zzabdVar.zzf("year");
        zzabdVar.zzk(calendar.get(1));
        zzabdVar.zzf("month");
        zzabdVar.zzk(calendar.get(2));
        zzabdVar.zzf("dayOfMonth");
        zzabdVar.zzk(calendar.get(5));
        zzabdVar.zzf("hourOfDay");
        zzabdVar.zzk(calendar.get(11));
        zzabdVar.zzf("minute");
        zzabdVar.zzk(calendar.get(12));
        zzabdVar.zzf("second");
        zzabdVar.zzk(calendar.get(13));
        zzabdVar.zze();
    }
}
