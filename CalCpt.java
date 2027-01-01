package com.mbridge.msdk.config.component.cal;

import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.component.nori.NoriCpt;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.im0;
import defpackage.k5c;
import defpackage.qub;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpVersion;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class CalCpt extends a {
    private com.mbridge.msdk.config.component.cal.model.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MBridgeIds f1198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1199i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private Object p;

    private b a(boolean z, String str, String str2, Object obj) {
        HashMap map = new HashMap();
        map.put(c.c("500"), z ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (!z) {
            map.put(c.c("code"), str);
            map.put(c.c("reason"), str2);
        }
        if (obj != null) {
            map.put(c.c("28"), obj);
        }
        return b("910002", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Map map) {
        ((com.mbridge.msdk.config.manager.callback.c) this.p).onAdCallback(map);
    }

    private RewardInfo f() {
        Map<String, Object> mapI = this.g.i();
        if (mapI == null) {
            return new RewardInfo(false, 1);
        }
        this.k = qub.h("110", mapI);
        this.l = qub.h("111", mapI);
        RewardInfo rewardInfo = new RewardInfo("1".equals(String.valueOf(mapI.get(c.c("112")))), 1);
        rewardInfo.setRewardName(this.k);
        rewardInfo.setRewardAmount(this.l);
        return rewardInfo;
    }

    private void g() {
        if (this.p instanceof com.mbridge.msdk.config.manager.callback.c) {
            HashMap map = new HashMap();
            map.put(HandleInvocationsFromAdViewer.KEY_ACTION, this.g.c());
            map.put("ad_type", Integer.valueOf(this.g.a()));
            map.put("ids", this.f1198h);
            map.put("error_code", this.g.d() == null ? "" : this.g.d());
            map.put("error_msg", this.g.e() != null ? this.g.e() : "");
            map.put("result", this.g.h());
            Map<String, Object> mapI = this.g.i();
            if (mapI != null && !mapI.isEmpty()) {
                map.put("reward", mapI);
                map.put("reward_info", f());
            }
            if (!this.g.k()) {
                ((com.mbridge.msdk.config.manager.callback.c) this.p).onAdCallback(map);
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                ((com.mbridge.msdk.config.manager.callback.c) this.p).onAdCallback(map);
            } else {
                com.mbridge.msdk.foundation.same.threadpool.a.c().post(new im0(4, this, map));
            }
        }
    }

    private String i() {
        Map<String, Object> mapI = this.g.i();
        this.f1199i = qub.h("107", mapI);
        this.j = qub.h("cbType", mapI);
        this.k = qub.h("110", mapI);
        this.l = qub.h("111", mapI);
        this.m = qub.h("106", mapI);
        this.n = qub.h("108", mapI);
        this.o = qub.h("109", mapI);
        Object objB = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) this.d.b((Object) "adModel")).b((Object) "host");
        StringBuilder sb = new StringBuilder();
        if (objB instanceof String) {
            sb.append(objB);
            sb.append("/addReward?user_id=");
            sb.append(this.f1199i);
            sb.append("&cb_type=");
            sb.append(this.j);
            sb.append("&reward_name=");
            sb.append(this.k);
            sb.append("&reward_amount=");
            sb.append(this.l);
            sb.append("&unit_id=");
            sb.append(this.m);
            sb.append("&click_id=");
            sb.append(this.n);
            sb.append("&extra=");
            sb.append(this.o);
        }
        return sb.toString();
    }

    private Object j() {
        HashMap map = new HashMap();
        map.put(c.c("buyer_id"), this.g.b());
        Object obj = this.p;
        if (obj instanceof com.mbridge.msdk.config.manager.callback.a) {
            ((com.mbridge.msdk.config.manager.callback.a) obj).a(map);
        }
        return map;
    }

    private Object k() {
        HashMap map = new HashMap();
        map.put(c.c("unit_id"), this.g.j());
        map.put(c.c("ready_state"), Boolean.valueOf(this.g.g() == 1));
        Object obj = this.p;
        if (obj instanceof com.mbridge.msdk.config.manager.callback.a) {
            ((com.mbridge.msdk.config.manager.callback.a) obj).a(map);
        }
        return map;
    }

    private Object l() {
        HashMap map = new HashMap();
        map.put(c.c("init_status"), Integer.valueOf(this.g.f()));
        map.put(c.c("reason"), this.g.e());
        Object obj = this.p;
        if (obj instanceof com.mbridge.msdk.config.manager.callback.a) {
            ((com.mbridge.msdk.config.manager.callback.a) obj).a(map);
        }
        return map;
    }

    private void m() {
        String strI = i();
        NoriCpt noriCpt = new NoriCpt();
        HashMap map = new HashMap();
        HashMap mapM = k5c.m("URLs", strI, "scheme", HttpVersion.HTTP);
        mapM.put(TJAdUnitConstants.String.METHOD, "GET");
        map.put("componentConfig", mapM);
        noriCpt.a(this.b);
        noriCpt.a(map, this.d);
        a(noriCpt.d());
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "910001";
        this.g = new com.mbridge.msdk.config.component.cal.model.a(map);
        MBridgeIds mBridgeIds = new MBridgeIds();
        this.f1198h = mBridgeIds;
        mBridgeIds.setUnitId(this.g.j());
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
            if (aVar != null && aVar.a((Object) c.c("sdk_context"))) {
                Object objB = this.d.b((Object) c.c("sdk_context"));
                if (objB instanceof Map) {
                    this.p = ((Map) objB).get(c.c("callback"));
                }
            }
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar2 = this.d;
            if (aVar2 != null && aVar2.a((Object) c.c("51"))) {
                Object objB2 = this.d.b((Object) c.c("51"));
                if (objB2 instanceof Map) {
                    String strValueOf = String.valueOf(((Map) objB2).get("id"));
                    if (!TextUtils.isEmpty(strValueOf) && strValueOf.contains("-")) {
                        this.f1198h.setContextId(strValueOf);
                    }
                } else if (objB2 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    String strValueOf2 = String.valueOf(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) objB2).b((Object) "id"));
                    if (!TextUtils.isEmpty(strValueOf2) && strValueOf2.contains("-")) {
                        this.f1198h.setContextId(strValueOf2);
                    }
                }
            }
        } catch (Throwable th) {
            q0.b("CalCpt", th.getMessage(), th);
        }
        arrayList.addAll(h());
        return arrayList;
    }

    public List<b> h() {
        Object objJ;
        String strC = this.g.c();
        Object obj = null;
        if (strC == null) {
            return a(a(false, "900001", "command is null", null));
        }
        try {
            if (c.c("308").equals(strC)) {
                m();
            } else {
                if (c.c("300").equals(strC)) {
                    objJ = k();
                } else if (c.c("sdkInit").equals(strC)) {
                    objJ = l();
                } else if (c.c("309").equals(strC)) {
                    objJ = j();
                } else {
                    g();
                }
                obj = objJ;
            }
            return a(a(true, "", "", obj));
        } catch (Exception e) {
            q0.b("CalCpt", e.getMessage(), e);
            return a(a(false, "900002", "callback type failed", null));
        }
    }
}
