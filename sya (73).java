package com.bytedance.sdk.openadsdk.core.xkz;

import com.bytedance.sdk.openadsdk.core.model.tn;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    protected com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb dj;
    protected String fby;
    private String jc;
    protected List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> lt;
    protected String lud;
    private tn ok;
    protected com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx sya;
    protected List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ul;
    protected int ycx;
    protected int zb;
    private final AtomicBoolean ea = new AtomicBoolean(false);
    protected String jw = "endcard_click";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.xkz.sya$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;

        static {
            int[] iArr = new int[com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.values().length];
            ycx = iArr;
            try {
                iArr[com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
            }
        }
    }

    public sya(int i2, int i3, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar, String str, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list2, String str2) {
        this.lt = new ArrayList();
        this.ul = new ArrayList();
        this.ycx = i2;
        this.zb = i3;
        this.sya = enumC0124ycx;
        this.dj = zbVar;
        this.lud = str;
        this.lt = list;
        this.ul = list2;
        this.fby = str2;
    }

    private static float ycx(com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx) {
        int i2 = AnonymousClass1.ycx[zbVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return i2 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.JAVASCRIPT.equals(enumC0124ycx)) {
            return 1.0f;
        }
        return com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.IMAGE.equals(enumC0124ycx) ? 0.8f : 0.0f;
    }

    public static sya zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt(TJAdUnitConstants.String.WIDTH);
        int iOptInt2 = jSONObject.optInt(TJAdUnitConstants.String.HEIGHT);
        String strOptString = jSONObject.optString("creativeType", com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            arrayList.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONArrayOptJSONArray.optString(i2)).ycx());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
            arrayList2.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONArrayOptJSONArray2.optString(i3)).ycx());
        }
        return new sya(iOptInt, iOptInt2, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.valueOf(strOptString), com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    public String dj() {
        if (this.dj == com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.STATIC_RESOURCE && this.sya == com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.IMAGE) {
            return this.lud;
        }
        return null;
    }

    public String lud() {
        return this.lud;
    }

    public String sya() {
        int i2 = AnonymousClass1.ycx[this.dj.ordinal()];
        if (i2 == 1) {
            com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx = this.sya;
            if (enumC0124ycx == com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.IMAGE) {
                return dv9.l(new StringBuilder("<html><head></head><body style=\"margin:0;padding:0\"><img src=\""), this.lud, "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>");
            }
            if (enumC0124ycx == com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.JAVASCRIPT) {
                return dv9.l(new StringBuilder("<script src=\""), this.lud, "\"></script>");
            }
            return null;
        }
        if (i2 == 2) {
            return this.lud;
        }
        if (i2 != 3) {
            return null;
        }
        StringBuilder sb = new StringBuilder("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
        sb.append(this.ycx);
        sb.append("\" height=\"");
        sb.append(this.zb);
        sb.append("\" src=\"");
        return dv9.l(sb, this.lud, "\"></iframe>");
    }

    public void ycx(long j) {
        com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(null, this.lt, null, j, this.jc, new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(this.jw, this.ok), null);
    }

    public static float ycx(int i2, int i3, int i4, int i5, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx) {
        if (i3 == 0 || i5 == 0) {
            return 0.0f;
        }
        float f = i2;
        float f2 = i4;
        return ycx(zbVar, enumC0124ycx) / ((Math.abs((f - f2) / f) + Math.abs((f / i3) - (f2 / i5))) + 1.0f);
    }

    public int ycx() {
        return this.ycx;
    }

    public void ycx(String str) {
        this.jc = str;
    }

    public void ycx(tn tnVar) {
        this.ok = tnVar;
    }

    public void zb(long j) {
        if (this.ea.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb((tn) null, this.ul, (com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx) null, j, this.jc, (String) null);
        }
    }

    public int zb() {
        return this.zb;
    }
}
