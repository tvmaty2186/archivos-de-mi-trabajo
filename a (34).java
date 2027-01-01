package org.joda.time;

import defpackage.c32;
import defpackage.k5c;
import defpackage.pz;
import defpackage.r22;
import defpackage.r61;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.joda.time.chrono.BaseChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public static final Map a;
    public static final r22 b;

    static {
        HashMap mapM = k5c.m("GMT", "UTC", "WET", "WET");
        mapM.put("CET", "CET");
        mapM.put("MET", "CET");
        mapM.put("ECT", "CET");
        mapM.put("EET", "EET");
        mapM.put("MIT", "Pacific/Apia");
        mapM.put("HST", "Pacific/Honolulu");
        mapM.put("AST", "America/Anchorage");
        mapM.put("PST", "America/Los_Angeles");
        mapM.put("MST", "America/Denver");
        mapM.put("PNT", "America/Phoenix");
        mapM.put("CST", "America/Chicago");
        mapM.put("EST", "America/New_York");
        mapM.put("IET", "America/Indiana/Indianapolis");
        mapM.put("PRT", "America/Puerto_Rico");
        mapM.put("CNT", "America/St_Johns");
        mapM.put("AGT", "America/Argentina/Buenos_Aires");
        mapM.put("BET", "America/Sao_Paulo");
        mapM.put("ART", "Africa/Cairo");
        mapM.put("CAT", "Africa/Harare");
        mapM.put("EAT", "Africa/Addis_Ababa");
        mapM.put("NET", "Asia/Yerevan");
        mapM.put("PLT", "Asia/Karachi");
        mapM.put("IST", "Asia/Kolkata");
        mapM.put("BST", "Asia/Dhaka");
        mapM.put("VST", "Asia/Ho_Chi_Minh");
        mapM.put("CTT", "Asia/Shanghai");
        mapM.put("JST", "Asia/Tokyo");
        mapM.put("ACT", "Australia/Darwin");
        mapM.put("AET", "Australia/Sydney");
        mapM.put("SST", "Pacific/Guadalcanal");
        mapM.put("NST", "Pacific/Auckland");
        a = Collections.unmodifiableMap(mapM);
        BaseChronology baseChronology = new BaseChronology() { // from class: org.joda.time.DateTimeZone$LazyInit$1
            private static final long serialVersionUID = -3128740902654445468L;

            @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
            public DateTimeZone getZone() {
                return null;
            }

            @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
            public String toString() {
                return DateTimeZone$LazyInit$1.class.getName();
            }

            @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
            public r61 withUTC() {
                return this;
            }

            @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
            public r61 withZone(DateTimeZone dateTimeZone) {
                return this;
            }
        };
        pz pzVar = new pz(28);
        pzVar.v(new c32(null, null, true, 4));
        b = pzVar.q0().h(baseChronology);
    }
}
