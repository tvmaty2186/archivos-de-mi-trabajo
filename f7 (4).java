package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import io.bidmachine.protobuf.EventTypeExtended;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class f7 implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final com.applovin.impl.sdk.l a;
    private final SharedPreferences b;
    private Integer c;
    private Integer d;
    private Integer e;
    private String f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f544i;
    private String j;

    public f7(com.applovin.impl.sdk.l lVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.l.p());
        this.b = defaultSharedPreferences;
        this.a = lVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.c = a(e5.u.a());
        this.d = a(e5.v.a());
        this.e = h();
        this.f = (String) f5.a(e5.x, (Object) null, defaultSharedPreferences, false);
        this.g = (String) f5.a(e5.y, (Object) null, defaultSharedPreferences, false);
        this.f543h = (String) f5.a(e5.z, (Object) null, defaultSharedPreferences, false);
        this.f544i = (String) f5.a(e5.B, (Object) null, defaultSharedPreferences, false);
        this.j = (String) f5.a(e5.D, (Object) null, defaultSharedPreferences, false);
        b(this.g);
    }

    private Integer a(String str) {
        if (this.b.contains(str)) {
            Integer num = (Integer) f5.a(str, null, Integer.class, this.b, false);
            if (num != null) {
                return num;
            }
            Long l = (Long) f5.a(str, null, Long.class, this.b, false);
            if (l != null && l.longValue() >= -2147483648L && l.longValue() <= 2147483647L) {
                return Integer.valueOf(l.intValue());
            }
            String str2 = (String) f5.a(str, null, String.class, this.b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("TcfManager", jl5.i("String value (", str2, ") for ", str, " is not numeric - storing value as null"));
                }
            }
        }
        return null;
    }

    private void b(String str) {
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            qub.u("Attempting to update consent from Additional Consent string: ", str, this.a.Q(), "TcfManager");
        }
        Boolean boolA = i7.a(EventTypeExtended.EVENT_TYPE_SDK_ANR_VALUE, str);
        if (boolA == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
                return;
            }
            return;
        }
        boolean zBooleanValue = boolA.booleanValue();
        com.applovin.impl.sdk.l lVar = this.a;
        if (zBooleanValue) {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
            }
            q0.b(true, com.applovin.impl.sdk.l.p());
        } else {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
            }
            q0.b(false, com.applovin.impl.sdk.l.p());
        }
        this.a.T0();
    }

    private Integer h() {
        String strA = e5.w.a();
        if (this.b.contains(strA)) {
            Integer num = (Integer) f5.a(strA, null, Integer.class, this.b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("TcfManager", "Integer value (" + num + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l = (Long) f5.a(strA, null, Long.class, this.b, false);
            if (l != null) {
                if (l.longValue() == 1 || l.longValue() == 0) {
                    return Integer.valueOf(l.intValue());
                }
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("TcfManager", "Long value (" + l + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) f5.a(strA, null, Boolean.class, this.b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) f5.a(strA, null, String.class, this.b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if (MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(str) || TJAdUnitConstants.String.FALSE.equals(str)) {
                    return 0;
                }
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("TcfManager", jl5.i("String value (", str, ") for ", strA, " is invalid - setting GDPR Applies to null"));
                }
                return null;
            }
        }
        return null;
    }

    public Boolean c(int i2) {
        String str = this.j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(i7.a(str, i2 - 1));
    }

    public Boolean d(int i2) {
        String str = this.f543h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(i7.a(str, i2 - 1));
    }

    public Integer e() {
        return this.c;
    }

    public Integer f() {
        return this.d;
    }

    public Integer g() {
        return this.e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.c) + a("CMP SDK Version", this.d) + a(e5.w.a(), this.e) + a(e5.x.a(), this.f) + a(e5.y.a(), this.g);
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.f543h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
            return;
        }
        if (str.equals(e5.u.a())) {
            this.c = a(str);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ = this.a.Q();
                StringBuilder sbO = js1.o("SharedPreferences entry updated - key: ", str, ", value: ");
                sbO.append(this.c);
                pVarQ.a("TcfManager", sbO.toString());
            }
            this.a.T0();
            return;
        }
        if (str.equals(e5.v.a())) {
            this.d = a(str);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ2 = this.a.Q();
                StringBuilder sbO2 = js1.o("SharedPreferences entry updated - key: ", str, ", value: ");
                sbO2.append(this.d);
                pVarQ2.a("TcfManager", sbO2.toString());
                return;
            }
            return;
        }
        if (str.equals(e5.w.a())) {
            this.e = h();
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ3 = this.a.Q();
                StringBuilder sbO3 = js1.o("SharedPreferences entry updated - key: ", str, ", value: ");
                sbO3.append(this.e);
                pVarQ3.a("TcfManager", sbO3.toString());
                return;
            }
            return;
        }
        if (str.equals(e5.x.a())) {
            this.f = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(js1.o("SharedPreferences entry updated - key: ", str, ", value: "), this.f, this.a.Q(), "TcfManager");
            }
            this.a.T0();
            return;
        }
        if (str.equals(e5.y.a())) {
            this.g = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(js1.o("SharedPreferences entry updated - key: ", str, ", value: "), this.g, this.a.Q(), "TcfManager");
            }
            b(this.g);
            return;
        }
        if (str.equals(e5.z.a())) {
            this.f543h = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(js1.o("SharedPreferences entry updated - key: ", str, ", value: "), this.f543h, this.a.Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.equals(e5.A.a())) {
            String str2 = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", do3.j("SharedPreferences entry updated - key: ", str, ", value: ", str2));
                return;
            }
            return;
        }
        if (str.equals(e5.B.a())) {
            this.f544i = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(js1.o("SharedPreferences entry updated - key: ", str, ", value: "), this.f544i, this.a.Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.equals(e5.C.a())) {
            String str3 = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", do3.j("SharedPreferences entry updated - key: ", str, ", value: ", str3));
                return;
            }
            return;
        }
        if (str.equals(e5.D.a())) {
            this.j = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(js1.o("SharedPreferences entry updated - key: ", str, ", value: "), this.j, this.a.Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) f5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("TcfManager", do3.j("SharedPreferences entry updated - key: ", str, ", value: ", str4));
            }
        }
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return d7.a(this.c);
    }

    public Boolean a(int i2) {
        return i7.a(i2, this.g);
    }

    public Boolean b(int i2) {
        String str = this.f544i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(i7.a(str, i2 - 1));
    }

    private void a() {
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f543h = null;
    }

    public boolean b() {
        return i7.a(this.g);
    }

    private String a(String str, Object obj) {
        StringBuilder sbO = js1.o("\n", str, " - ");
        sbO.append(obj != null ? obj.toString() : "No value set");
        return sbO.toString();
    }
}
