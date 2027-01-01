package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class c implements Serializable, Cloneable {
    private int A;
    private int B;
    private CampaignEx C;
    private CopyOnWriteArrayList<CampaignEx> D;
    private boolean a;
    private Map<String, Map<String, String>> b;
    private Map<String, Map<String, String>> c;
    private Map<String, Map<String, String>> d;
    private Map<String, Long> e;
    private com.mbridge.msdk.foundation.error.b f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f1372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1373i;
    private int j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;

    public c(boolean z) {
        this.a = false;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.g = "";
        this.f1372h = new CopyOnWriteArrayList<>();
        this.s = -1;
        this.u = false;
        this.w = false;
        this.D = new CopyOnWriteArrayList<>();
        this.a = z;
    }

    public int A() {
        return this.B;
    }

    public String B() {
        Map<String, String> map;
        boolean zIsEmpty = TextUtils.isEmpty(this.f1373i);
        String str = this.f1373i;
        if (!zIsEmpty) {
            return str;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                String str2 = this.g + this.r;
                Map<String, Map<String, String>> map2 = this.b;
                if (map2 != null && map2.containsKey(str2) && (map = this.b.get(str2)) != null && map.containsKey("unit_id")) {
                    this.f1373i = map.get("unit_id");
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return this.f1373i;
    }

    public String C() {
        return this.n;
    }

    public boolean D() {
        return this.u;
    }

    public boolean E() {
        return this.w;
    }

    public boolean F() {
        return this.v;
    }

    public boolean G() {
        return this.a;
    }

    public void a(CampaignEx campaignEx) {
        this.C = campaignEx;
        if (campaignEx == null) {
            return;
        }
        try {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.D;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                for (int i2 = 0; i2 < this.D.size(); i2++) {
                    if (this.D.get(i2) != null && this.D.get(i2).getId().equals(campaignEx.getId())) {
                        this.D.set(i2, campaignEx);
                        break;
                    }
                }
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f1372h;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < this.f1372h.size(); i3++) {
                if (this.f1372h.get(i3) != null && this.f1372h.get(i3).getId().equals(campaignEx.getId())) {
                    this.f1372h.set(i3, campaignEx);
                    return;
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void b(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.g + str;
            Map<String, Map<String, String>> map2 = this.c;
            if (map2 != null) {
                if (!map2.containsKey(str2) || (map = this.c.get(str2)) == null) {
                    this.c.put(str2, eVar.a());
                } else {
                    map.putAll(eVar.a());
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public Map<String, String> c(String str) {
        com.mbridge.msdk.foundation.error.b bVarU;
        com.mbridge.msdk.foundation.error.b bVarU2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e eVar = new e();
        try {
            this.r = str;
            eVar.a(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(B())) {
                eVar.a("unit_id", B());
            }
            if (this.j != 0) {
                eVar.a("adtp", Integer.valueOf(g()));
            }
            if (!TextUtils.isEmpty(s())) {
                eVar.a(CampaignEx.JSON_KEY_HB, s());
            }
            if (!TextUtils.isEmpty(l())) {
                eVar.a("bid_tk", l());
            }
            if (!TextUtils.isEmpty(str)) {
                eVar.a(TJKeyValueStorageKt.KEY, str);
            }
            if (Arrays.asList(b.a).contains(str)) {
                eVar.a("from_cache", D() ? "1" : "2");
            }
            if ("2000047".contains(str) && (bVarU2 = u()) != null) {
                eVar.a("type", Integer.valueOf(bVarU2.h()));
                eVar.a("reason", bVarU2.l());
                if (!TextUtils.isEmpty(bVarU2.m())) {
                    eVar.a("reason_d", bVarU2.m());
                    eVar.a("type_d", Integer.valueOf(bVarU2.n()));
                }
            }
            if ("2000048".contains(str) && (bVarU = u()) != null && !TextUtils.isEmpty(bVarU.m())) {
                eVar.a("type", Integer.valueOf(bVarU.n()));
                eVar.a("reason", bVarU.m());
            }
            if (this.j == 296) {
                eVar.a("auto_load", j());
                eVar.a("auto_refresh", Integer.valueOf(i()));
                eVar.a("auto_refresh_interval", Integer.valueOf(k()));
                eVar.a(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, Integer.valueOf(p()));
                eVar.a("temp_display_type", Integer.valueOf(A()));
            }
            a(eVar);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d(String str) {
        if (this.e == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.e.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.g + str;
            Map<String, Map<String, String>> map = this.b;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.b.remove(str2);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void f(String str) {
        this.q = str;
    }

    public int g() {
        return this.j;
    }

    public void h(String str) {
        this.p = str;
    }

    public void i(String str) {
        this.g = str;
    }

    public void j(String str) {
        this.r = str;
    }

    public void k(String str) {
        this.l = str;
    }

    public String l() {
        return this.k;
    }

    public List<CampaignEx> m() {
        return this.f1372h;
    }

    public CampaignEx n() {
        return this.C;
    }

    public List<CampaignEx> o() {
        return this.D;
    }

    public int p() {
        return this.A;
    }

    public int q() {
        return this.s;
    }

    public int r() {
        return this.t;
    }

    public String s() {
        return this.p;
    }

    public String t() {
        return this.g;
    }

    public com.mbridge.msdk.foundation.error.b u() {
        return this.f;
    }

    public Map<String, Map<String, String>> v() {
        return this.d;
    }

    public Map<String, Map<String, String>> w() {
        return this.b;
    }

    public String x() {
        return this.l;
    }

    public String y() {
        return this.o;
    }

    public String z() {
        return this.m;
    }

    public void f(int i2) {
        this.t = i2;
    }

    public void g(String str) {
        this.k = str;
    }

    public int i() {
        return this.y;
    }

    public String j() {
        return this.q;
    }

    public int k() {
        return this.z;
    }

    public void l(String str) {
        this.o = str;
    }

    public void m(String str) {
        this.m = str;
    }

    public void n(String str) {
        this.f1373i = str;
    }

    public void o(String str) {
        this.n = str;
    }

    public void g(int i2) {
        this.B = i2;
    }

    public void d(boolean z) {
        this.x = z;
    }

    public void d(int i2) {
        this.A = i2;
    }

    public void e(int i2) {
        this.s = i2;
    }

    public c() {
        this.a = false;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.g = "";
        this.f1372h = new CopyOnWriteArrayList<>();
        this.s = -1;
        this.u = false;
        this.w = false;
        this.D = new CopyOnWriteArrayList<>();
    }

    public void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (!this.D.isEmpty()) {
                        this.D.clear();
                    }
                    this.D.addAll(list);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public long b(String str) {
        Map<String, Long> map;
        try {
            if (!TextUtils.isEmpty(str) && (map = this.e) != null && map.containsKey(str)) {
                Long l = this.e.get(str);
                return System.currentTimeMillis() - (l != null ? l.longValue() : 0L);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public void b(boolean z) {
        this.w = z;
    }

    public void b(int i2) {
        this.y = i2;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                if (!this.f1372h.isEmpty()) {
                    this.f1372h.clear();
                }
                this.f1372h.addAll(list);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void a(boolean z) {
        this.u = z;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public Map<String, String> a(String str) {
        return this.c.containsKey(str) ? this.c.remove(str) : new HashMap();
    }

    public void a(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.g + str;
            Map<String, Map<String, String>> map2 = this.b;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.b.get(str2)) != null) {
                    map.putAll(eVar.a());
                } else {
                    this.b.put(str2, eVar.a());
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    private void a(e eVar) {
        if ("2000126".equals(this.r)) {
            String strA = com.mbridge.msdk.foundation.same.net.d.a(l());
            if (eVar != null) {
                eVar.a("dns_ty", Integer.valueOf(com.mbridge.msdk.setting.e.a().a(strA)));
                eVar.a("dns_hs", strA);
            }
        }
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        this.f = bVar;
    }

    public void c(boolean z) {
        this.v = z;
    }

    public void c(int i2) {
        this.z = i2;
    }
}
