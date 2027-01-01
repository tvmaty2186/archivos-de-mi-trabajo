package com.mbridge.msdk.config.component.log.model;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import defpackage.qub;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private int a = 2;
    private int b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
    private int c = 0;
    private int d = 0;
    private int e = 50;
    private int f = 50;
    private int g = 604800000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f1233i;
    private Map<String, Object> j;
    private Map<String, Object> k;

    public a(Map<String, Object> map) {
        if (map != null) {
            a(map);
        }
    }

    private void a(Map<String, Object> map) {
        if (map != null) {
            if (map.containsKey(c.c("181"))) {
                String strH = qub.h("181", map);
                if (!TextUtils.isEmpty(strH) && !"null".equalsIgnoreCase(strH)) {
                    try {
                        this.a = Integer.parseInt(strH);
                    } catch (Exception e) {
                        q0.b("LogSenderModel", e.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("162"))) {
                String strH2 = qub.h("162", map);
                if (!TextUtils.isEmpty(strH2) && !"null".equalsIgnoreCase(strH2)) {
                    try {
                        this.b = Integer.parseInt(strH2) * 1000;
                    } catch (Exception e2) {
                        q0.b("LogSenderModel", e2.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("182"))) {
                String strH3 = qub.h("182", map);
                if (!TextUtils.isEmpty(strH3) && !"null".equalsIgnoreCase(strH3)) {
                    try {
                        this.c = Integer.parseInt(strH3);
                    } catch (Exception e3) {
                        q0.b("LogSenderModel", e3.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("183"))) {
                String strH4 = qub.h("183", map);
                if (!TextUtils.isEmpty(strH4) && !"null".equalsIgnoreCase(strH4)) {
                    try {
                        this.d = Integer.parseInt(strH4);
                    } catch (Exception e4) {
                        q0.b("LogSenderModel", e4.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("174"))) {
                String strH5 = qub.h("174", map);
                if (!TextUtils.isEmpty(strH5) && !"null".equalsIgnoreCase(strH5)) {
                    try {
                        this.e = Integer.parseInt(strH5);
                    } catch (Exception e5) {
                        q0.b("LogSenderModel", e5.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("184"))) {
                String strH6 = qub.h("184", map);
                if (!TextUtils.isEmpty(strH6) && !"null".equalsIgnoreCase(strH6)) {
                    try {
                        this.f = Integer.parseInt(strH6);
                    } catch (Exception e6) {
                        q0.b("LogSenderModel", e6.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("185"))) {
                String strH7 = qub.h("185", map);
                if (!TextUtils.isEmpty(strH7) && !"null".equalsIgnoreCase(strH7)) {
                    try {
                        this.g = Integer.parseInt(strH7) * 1000;
                    } catch (Exception e7) {
                        q0.b("LogSenderModel", e7.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("178"))) {
                String strH8 = qub.h("178", map);
                if (!TextUtils.isEmpty(strH8) && !"null".equalsIgnoreCase(strH8)) {
                    try {
                        this.f1232h = Integer.parseInt(strH8);
                    } catch (Exception e8) {
                        q0.b("LogSenderModel", e8.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("180"))) {
                Object obj = map.get(c.c("180"));
                if (obj instanceof Map) {
                    this.f1233i = (Map) obj;
                } else if (obj instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.f1233i = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj).b();
                }
            }
            if (map.containsKey(c.c("179"))) {
                Object obj2 = map.get(c.c("179"));
                if (obj2 instanceof Map) {
                    this.j = (Map) obj2;
                } else if (obj2 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.j = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj2).b();
                }
            }
            if (map.containsKey(c.c("186"))) {
                Object obj3 = map.get(c.c("186"));
                if (obj3 instanceof Map) {
                    this.k = (Map) obj3;
                } else if (obj3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.k = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj3).b();
                }
            }
        }
    }

    public int b() {
        return this.b;
    }

    public String c() {
        Map<String, Object> map = this.f1233i;
        if (map == null || !map.containsKey(c.c("116"))) {
            return "";
        }
        String strH = qub.h("116", this.f1233i);
        return (TextUtils.isEmpty(strH) || "null".equalsIgnoreCase(strH)) ? "" : strH;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.f1232h;
    }

    public int f() {
        Map<String, Object> map = this.f1233i;
        return (map == null || map.isEmpty()) ? 1 : 0;
    }

    public int g() {
        return this.e;
    }

    public Map<String, Object> h() {
        return this.k;
    }

    public String i() {
        Map<String, Object> map = this.j;
        if (map == null || !map.containsKey(c.c("114"))) {
            return "";
        }
        String strH = qub.h("114", this.j);
        return (TextUtils.isEmpty(strH) || "null".equalsIgnoreCase(strH)) ? "" : strH;
    }

    public int j() {
        Map<String, Object> map = this.j;
        if (map == null || !map.containsKey(c.c("172"))) {
            return 9377;
        }
        String strH = qub.h("172", this.j);
        if (TextUtils.isEmpty(strH) || "null".equals(strH)) {
            return 9377;
        }
        try {
            return Integer.parseInt(strH);
        } catch (Exception e) {
            q0.b("LogSenderModel", e.getMessage());
            return 9377;
        }
    }

    public int k() {
        return this.g;
    }

    public int a() {
        return this.a;
    }
}
