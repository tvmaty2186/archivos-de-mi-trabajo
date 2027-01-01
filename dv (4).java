package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import defpackage.qub;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dv implements tn<com.bytedance.sdk.openadsdk.dj.ycx> {
    private final Context ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        final int dj;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.ycx fby;
        final ArrayList<Integer> jc;
        final String jw;
        final int lt;
        final String lud;
        final long sya;
        final String ul;
        final int ycx;
        final long zb;

        private ycx(String str, int i2, int i3, String str2, int i4, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.ycx = i2;
            this.dj = i3;
            this.lud = str2;
            this.ul = str3;
            this.fby = ycxVar;
            this.jw = str;
            this.lt = i4;
            this.zb = j;
            this.sya = j2;
            this.jc = arrayList;
        }

        public static ycx ycx(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.ycx, ArrayList<Integer>> pairYcx = com.bytedance.sdk.openadsdk.core.zb.ycx(jSONObject, adSlot, truVar);
            return pairYcx == null ? new ycx(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new ycx(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.ycx) pairYcx.first, jOptLong, jOptLong2, (ArrayList) pairYcx.second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        public final com.bytedance.sdk.openadsdk.core.model.rmy sya;
        public final int ycx;
        public final boolean zb;

        private zb(int i2, boolean z, com.bytedance.sdk.openadsdk.core.model.rmy rmyVar) {
            this.ycx = i2;
            this.zb = z;
            this.sya = rmyVar;
        }

        public static zb ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.rmy rmyVar = new com.bytedance.sdk.openadsdk.core.model.rmy();
            if (jSONObjectOptJSONObject != null) {
                try {
                    rmyVar.ycx(jSONObjectOptJSONObject.optInt("reason"));
                    rmyVar.zb(jSONObjectOptJSONObject.optInt("corp_type"));
                    rmyVar.sya(jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    rmyVar.ycx(jSONObjectOptJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRpNriQOpLkLcKIYTs2fUhQ==", "XfwimCmvZsk=", 1934);
                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", th.getMessage());
                }
            }
            return new zb(iOptInt, zOptBoolean, rmyVar);
        }
    }

    public dv(Context context) {
        this.ycx = context;
    }

    private void dj(JSONObject jSONObject) {
        byte[] bArr;
        Object obj;
        if (jc.zb().pmi()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Ses9mhGoTPOlXNJTmA==", 1146);
                com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", "reportETEvent error", e.getMessage());
            }
            com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
            djVarZb.sya(com.bytedance.sdk.openadsdk.utils.oby.wwx());
            Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(lud(jSONObject.toString()));
            if (pairEncryptType4WithoutBase64 == null || (obj = pairEncryptType4WithoutBase64.second) == null || ((byte[]) obj).length <= 0) {
                int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                hf.zb(false);
                hf.ycx(1, PangleEncryptConstant.CryptDataScene.APP_LOG, iIntValue);
                bArr = null;
            } else {
                bArr = (byte[]) obj;
                hf.zb(true);
            }
            if (bArr != null) {
                djVarZb.zb(HttpHeaders.CONTENT_ENCODING, "union_sdk_encode");
                djVarZb.zb("x-pgli18n", "4");
                djVarZb.ycx("application/octet-stream;tt-data=a", bArr);
            }
            if (bArr == null) {
                JSONObject jSONObjectYcx = com.bytedance.sdk.component.utils.ycx.ycx(jSONObject);
                if (sya(jSONObjectYcx)) {
                    jSONObject = jSONObjectYcx;
                }
                ycx(lud(jSONObject), djVarZb);
                djVarZb.ycx(jSONObject.toString(), pmi.dj().dy());
            }
            djVarZb.ycx(7);
            djVarZb.zb("et_applog");
            djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.2
                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                    if (zbVar == null || !zbVar.lt()) {
                        return;
                    }
                    zbVar.dj();
                }

                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    private boolean lt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Uv0YhQ+zaMOlXNJTmCK1K1jrPoY=", 1396);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:69:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    private byte[] lud(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        gZIPOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(str.getBytes("utf-8"));
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2259);
                            com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e.toString());
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        e = e2;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        try {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2253);
                            com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e3) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2259);
                                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e3.toString());
                                }
                            }
                            if (byteArrayOutputStream2 != null) {
                                byteArray = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            gZIPOutputStream2 = gZIPOutputStream;
                            if (gZIPOutputStream2 != null) {
                                try {
                                    gZIPOutputStream2.close();
                                } catch (IOException e4) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2259);
                                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e4.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e5) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2267);
                                com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e5.toString());
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        gZIPOutputStream2 = gZIPOutputStream;
                        if (gZIPOutputStream2 != null) {
                            gZIPOutputStream2.close();
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                    gZIPOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (gZIPOutputStream2 != null) {
                        gZIPOutputStream2.close();
                    }
                    if (byteArrayOutputStream == null) {
                        throw th;
                    }
                    byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (IOException e7) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e7, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WOEghRG5etTSbc1UnA==", 2267);
                com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e7.toString());
            }
        } catch (IOException e8) {
            e = e8;
            gZIPOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
        return byteArray;
    }

    public static JSONArray sya(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.ry.ycx.ycx> setYcx = com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(str);
            if (setYcx != null && setYcx.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.ry.ycx.ycx ycxVar : setYcx) {
                    if (ycxVar != null && !TextUtils.isEmpty(ycxVar.lud())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = ycxVar.ycx().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", ycxVar.zb());
                            jSONArray.put(jSONObject);
                        } else {
                            continue;
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oAS5Z/eBWNJTmCWwJHLqPg==", 2236);
            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    @DungeonFlag
    private void ul(JSONObject jSONObject) {
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, com.bytedance.sdk.openadsdk.utils.oby.lt());
            jSONObject.put("version_code", com.bytedance.sdk.openadsdk.utils.oby.ul());
            jSONObject.put("version", com.bytedance.sdk.openadsdk.utils.oby.fby());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "S/s5pQi7SMmEfNJPnxivJg==", 1570);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:114:0x020c A[Catch: all -> 0x0214, TryCatch #7 {all -> 0x0214, blocks: (B:112:0x01f8, B:114:0x020c, B:117:0x0218, B:119:0x0220, B:122:0x022e), top: B:143:0x01f8 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0220 A[Catch: all -> 0x0214, TryCatch #7 {all -> 0x0214, blocks: (B:112:0x01f8, B:114:0x020c, B:117:0x0218, B:119:0x0220, B:122:0x022e), top: B:143:0x01f8 }] */
    /* JADX WARN: Code duplicated, block: B:161:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.utils.dwi dwiVar, final AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.sya syaVar2, tn.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.tru truVar, int i2, List<String> list) {
        String str;
        com.bytedance.sdk.openadsdk.core.model.sya syaVar3;
        String str2;
        String str3;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        String str4;
        Exception e;
        String str5;
        ycx ycxVar2;
        Map<String, com.bytedance.sdk.openadsdk.core.model.tn> mapYcx;
        com.bytedance.sdk.openadsdk.core.model.aeu aeuVar;
        dv dvVar = this;
        tn.ycx ycxVar3 = ycxVar;
        if (z) {
            map.put("pgad_end", dwiVar);
        }
        if (zbVar == null) {
            return;
        }
        if (!zbVar.lt()) {
            if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.16
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                        ycxVarB.sya(adSlot.getCodeId());
                        ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                        return ycxVarB;
                    }
                });
            }
            int iYcx = zbVar.ycx();
            String strZb = zbVar.zb();
            ycxVar3.ycx(iYcx, strZb);
            syaVar2.ycx(iYcx);
            syaVar2.sya(11);
            syaVar2.zb(strZb);
            com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar2);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), iYcx, strZb, syaVar.sya(), list);
            return;
        }
        if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.15
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                    ycxVarB.sya(adSlot.getCodeId());
                    ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                    return ycxVarB;
                }
            });
        }
        try {
            com.bytedance.sdk.openadsdk.utils.dwi dwiVarZb = com.bytedance.sdk.openadsdk.utils.dwi.zb();
            String strDj = zbVar.dj();
            syaVar2.ycx(strDj);
            JSONObject jSONObject = new JSONObject(strDj);
            if (pmi.dj().uz() && xz.ycx().dj() == 1) {
                com.bytedance.sdk.openadsdk.utils.oby.ycx("Pangle_Debug_Mode", jSONObject.toString(), dvVar.ycx);
            }
            JSONObject jSONObjectYcx = dvVar.ycx(jSONObject);
            if (jSONObjectYcx == null) {
                syaVar2.sya(12);
                dvVar.ycx(ycxVar3, syaVar2);
                return;
            }
            ycx ycxVarYcx = ycx.ycx(jSONObjectYcx, adSlot, truVar);
            syaVar2.ycx(ycxVarYcx.jc);
            ry.ycx(ycxVarYcx.jw);
            int i3 = ycxVarYcx.dj;
            if (i3 != 20000) {
                syaVar2.ycx(i3);
                if (pmi.dj().yzp() || ycxVarYcx.dj != 40029) {
                    ycxVar3.ycx(ycxVarYcx.dj, ycxVarYcx.lud);
                } else {
                    ycxVar3.ycx(-100, jw.ycx(-100));
                }
                syaVar2.sya(9);
                com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar2);
                return;
            }
            com.bytedance.sdk.openadsdk.core.model.ycx ycxVar4 = ycxVarYcx.fby;
            if (ycxVar4 == null) {
                syaVar2.sya(13);
                dvVar.ycx(ycxVar3, syaVar2);
                return;
            }
            if (dvVar.ycx(ycxVar4, ycxVar3)) {
                return;
            }
            ycxVarYcx.fby.sya(strDj);
            com.bytedance.sdk.openadsdk.utils.dwi dwiVarZb2 = com.bytedance.sdk.openadsdk.utils.dwi.zb();
            if (truVar != null && (aeuVar = truVar.ea) != null) {
                aeuVar.ycx(dwiVar, dwiVarZb, ycxVarYcx.ycx, dwiVarZb2);
            }
            Object[] objArr = com.bytedance.sdk.openadsdk.dv.lud.lud() && i2 == 1;
            if (objArr != true) {
                str3 = "des5tBO1QMqQRg==";
                str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                ycxVar2 = ycxVarYcx;
                com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2.fby);
                syaVar3 = syaVar2;
                ycxVar3 = ycxVar;
                ycxVar3.ycx(ycxVar2.fby, syaVar3);
                ycx(ycxVar2.fby, i2);
                com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVar2.fby);
                mapYcx = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVar2.fby);
                if (mapYcx != null) {
                    com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx);
                }
                if (ycxVar2.fby.lud() != null) {
                    return;
                } else {
                    return;
                }
            }
            try {
                if (ycxVarYcx.fby.lud() == null || ycxVarYcx.fby.lud().isEmpty()) {
                    str3 = "des5tBO1QMqQRg==";
                    str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                    ycxVar2 = ycxVarYcx;
                } else {
                    com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = ycxVarYcx.fby.lud().get(0);
                    String strSya = com.bytedance.sdk.openadsdk.utils.oby.sya(i2);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    long jYcx = 0;
                    if (truVar != null) {
                        tnVar = tnVar2;
                        try {
                            com.bytedance.sdk.openadsdk.utils.dwi dwiVar2 = truVar.jc;
                            str4 = "des5tBO1QMqQRg==";
                            try {
                                try {
                                    if (dwiVar2.ycx > 0) {
                                        jYcx = dwiVarZb2.ycx(dwiVar2);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                                    syaVar3 = syaVar2;
                                    str2 = str4;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                                ycxVar2 = ycxVarYcx;
                                str3 = str4;
                                str = str5;
                                try {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, str, str3, "U+8jkTG5etePRMRY", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2.fby);
                                    syaVar3 = syaVar2;
                                    ycxVar3 = ycxVar;
                                    ycxVar3.ycx(ycxVar2.fby, syaVar3);
                                    try {
                                        ycx(ycxVar2.fby, i2);
                                        com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVar2.fby);
                                        mapYcx = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVar2.fby);
                                        if (mapYcx != null) {
                                            com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx);
                                        }
                                        if (ycxVar2.fby.lud() != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str2 = str3;
                                        dvVar = this;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    syaVar3 = syaVar2;
                                    ycxVar3 = ycxVar;
                                    str2 = str3;
                                    dvVar = this;
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                                    com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                                    syaVar3.zb(th.getMessage());
                                    syaVar3.sya(14);
                                    dvVar.ycx(ycxVar3, syaVar3);
                                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                                }
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                                com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                                syaVar3.zb(th.getMessage());
                                syaVar3.sya(14);
                                dvVar.ycx(ycxVar3, syaVar3);
                                com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str4 = "des5tBO1QMqQRg==";
                            str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                            ycxVar2 = ycxVarYcx;
                            str3 = str4;
                            str = str5;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, str, str3, "U+8jkTG5etePRMRY", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
                            com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2.fby);
                            syaVar3 = syaVar2;
                            ycxVar3 = ycxVar;
                            ycxVar3.ycx(ycxVar2.fby, syaVar3);
                            ycx(ycxVar2.fby, i2);
                            com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVar2.fby);
                            mapYcx = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVar2.fby);
                            if (mapYcx != null) {
                                com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx);
                            }
                            if (ycxVar2.fby.lud() != null) {
                                return;
                            } else {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                            syaVar3.zb(th.getMessage());
                            syaVar3.sya(14);
                            dvVar.ycx(ycxVar3, syaVar3);
                            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                        } catch (Throwable th4) {
                            th = th4;
                            str4 = "des5tBO1QMqQRg==";
                            str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                            syaVar3 = syaVar2;
                            str2 = str4;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                            syaVar3.zb(th.getMessage());
                            syaVar3.sya(14);
                            dvVar.ycx(ycxVar3, syaVar3);
                            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                        }
                    } else {
                        tnVar = tnVar2;
                        str4 = "des5tBO1QMqQRg==";
                    }
                    if (tnVar != null) {
                        boolean zAg = tnVar.ag();
                        jSONObject3.put("is_new_engine", zAg ? 1 : 0);
                        jSONObject3.put("webview_cache_size", zAg ? com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj() : com.bytedance.sdk.component.adexpress.lud.lud.ycx().sya());
                    }
                    try {
                        try {
                            str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                            ycxVar2 = ycxVarYcx;
                            long j = jYcx;
                            str3 = str4;
                            try {
                                ycx(zbVar.ul(), truVar, dwiVar, dwiVarZb, ycxVarYcx.ycx, dwiVarZb2, tnVar, strSya, jSONObject3, true);
                                jSONObject2.put("duration", j);
                                jSONObject2.put("extra_data", jSONObject3);
                                jSONObject2.put("tag", strSya);
                                jSONObject2.put("callback_start", dwiVarZb2.ycx());
                                ycxVar2.fby.ycx(jSONObject2);
                                str = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str = str5;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, str, str3, "U+8jkTG5etePRMRY", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
                            } catch (Throwable th5) {
                                th = th5;
                                syaVar3 = syaVar2;
                                ycxVar3 = ycxVar;
                                str2 = str3;
                                str = str5;
                                dvVar = this;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                                com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                                syaVar3.zb(th.getMessage());
                                syaVar3.sya(14);
                                dvVar.ycx(ycxVar3, syaVar3);
                                com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                            ycxVar2 = ycxVarYcx;
                            str3 = str4;
                            str = str5;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, str, str3, "U+8jkTG5etePRMRY", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
                            com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2.fby);
                            syaVar3 = syaVar2;
                            ycxVar3 = ycxVar;
                            ycxVar3.ycx(ycxVar2.fby, syaVar3);
                            ycx(ycxVar2.fby, i2);
                            com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVar2.fby);
                            mapYcx = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVar2.fby);
                            if (mapYcx != null) {
                                com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx);
                            }
                            if (ycxVar2.fby.lud() != null) {
                                return;
                            } else {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                            syaVar3.zb(th.getMessage());
                            syaVar3.sya(14);
                            dvVar.ycx(ycxVar3, syaVar3);
                            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                        } catch (Throwable th6) {
                            th = th6;
                            str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                            str3 = str4;
                            syaVar3 = syaVar2;
                            ycxVar3 = ycxVar;
                            str2 = str3;
                            str = str5;
                            dvVar = this;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                            syaVar3.zb(th.getMessage());
                            syaVar3.sya(14);
                            dvVar.ycx(ycxVar3, syaVar3);
                            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str5 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                    }
                }
                com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2.fby);
                syaVar3 = syaVar2;
                ycxVar3 = ycxVar;
                try {
                    ycxVar3.ycx(ycxVar2.fby, syaVar3);
                    ycx(ycxVar2.fby, i2);
                    com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVar2.fby);
                    mapYcx = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVar2.fby);
                    if (mapYcx != null) {
                        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx);
                    }
                    if (ycxVar2.fby.lud() != null || ycxVar2.fby.lud().isEmpty() || objArr == true) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.model.tn tnVar3 = ycxVar2.fby.lud().get(0);
                    String strSya2 = com.bytedance.sdk.openadsdk.utils.oby.sya(i2);
                    com.bytedance.sdk.component.zb.ycx.jc jcVarUl = zbVar.ul();
                    int i4 = ycxVar2.ycx;
                    str2 = str3;
                    dvVar = this;
                    try {
                        dvVar.ycx(jcVarUl, truVar, dwiVar, dwiVarZb, i4, dwiVarZb2, tnVar3, strSya2);
                        return;
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str2 = str3;
                    dvVar = this;
                }
            } catch (Throwable th10) {
                th = th10;
                str3 = "des5tBO1QMqQRg==";
                str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                syaVar3 = syaVar2;
                ycxVar3 = ycxVar;
                str2 = str3;
                dvVar = this;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
                com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                syaVar3.zb(th.getMessage());
                syaVar3.sya(14);
                dvVar.ycx(ycxVar3, syaVar3);
                com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
            }
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, "U+8jkTG5etePRMRY", 826);
            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
            syaVar3.zb(th.getMessage());
            syaVar3.sya(14);
            dvVar.ycx(ycxVar3, syaVar3);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", syaVar.lt(), -9, th.getMessage(), syaVar.sya(), list);
        } catch (Throwable th11) {
            th = th11;
            str = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
            syaVar3 = syaVar2;
            str2 = "des5tBO1QMqQRg==";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:127:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x0303  */
    /* JADX WARN: Code duplicated, block: B:146:0x030c  */
    /* JADX WARN: Code duplicated, block: B:149:0x031a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x0335  */
    /* JADX WARN: Code duplicated, block: B:155:0x0342 A[Catch: all -> 0x0358, TryCatch #4 {all -> 0x0358, blocks: (B:153:0x033c, B:155:0x0342, B:160:0x035d), top: B:181:0x033c }] */
    /* JADX WARN: Code duplicated, block: B:159:0x035c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0363  */
    /* JADX WARN: Code duplicated, block: B:167:0x037c  */
    public void zb(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.tru truVar, final int i2, final tn.ycx ycxVar) {
        boolean z;
        String str;
        String str2;
        Map<String, String> mapYcx;
        final com.bytedance.sdk.openadsdk.utils.dwi dwiVarZb;
        final Map<String, Object> requestExtraMap;
        final boolean z2;
        boolean z3;
        Map<String, Object> map;
        List<String> list;
        List<String> list2;
        com.bytedance.sdk.component.ul.zb zbVarLud;
        com.bytedance.sdk.component.ul.zb zbVar;
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar2;
        if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lt()) {
            ycxVar.ycx(40060, jw.ycx(40060));
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().dj()) {
            ycxVar.ycx(10007, jw.ycx(10007));
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().jw()) {
            ycxVar.ycx(10008, jw.ycx(10008));
            return;
        }
        boolean zDj = com.bytedance.sdk.openadsdk.dv.lud.dj();
        final com.bytedance.sdk.openadsdk.core.model.sya syaVar = new com.bytedance.sdk.openadsdk.core.model.sya();
        syaVar.ycx(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx()) {
            if (ycxVar != null) {
                ycxVar.ycx(1000, "Ad request is temporarily paused, Please contact your AM");
                syaVar.ycx(1000);
                com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                return;
            }
            return;
        }
        if (!pmi.dj().bba()) {
            if (ycxVar != null) {
                ycxVar.ycx(-16, jw.ycx(-16));
                syaVar.ycx(1001);
                com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                return;
            }
            return;
        }
        if (ycxVar == null) {
            return;
        }
        if (dj(adSlot.getCodeId())) {
            ycxVar.ycx(-8, jw.ycx(-8));
            return;
        }
        String str3 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !truVar.lt) {
            syaVar.zb(2);
            syaVar.ycx(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.syc.sya()) {
                com.bykv.vk.openvk.ycx.ycx.ycx.ul.zb.ycx(adSlot.getBidAdm());
            }
            if (pmi.dj().uz() && xz.ycx().dj() == 1) {
                com.bytedance.sdk.openadsdk.utils.oby.ycx("Pangle_Debug_Mode", adSlot.getBidAdm(), this.ycx);
            }
            try {
                JSONObject jSONObjectYcx = ycx(new JSONObject(adSlot.getBidAdm()));
                if (jSONObjectYcx == null) {
                    syaVar.sya(12);
                    ycx(ycxVar, syaVar);
                    return;
                }
                ycx ycxVarYcx = ycx.ycx(jSONObjectYcx, adSlot, truVar);
                syaVar.ycx(ycxVarYcx.jc);
                ry.ycx(ycxVarYcx.jw);
                int i3 = ycxVarYcx.dj;
                if (i3 != 20000) {
                    ycxVar.ycx(i3, ycxVarYcx.lud);
                    syaVar.ycx(ycxVarYcx.dj);
                    syaVar.sya(9);
                    com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVar3 = ycxVarYcx.fby;
                if (ycxVar3 == null) {
                    syaVar.sya(13);
                    ycx(ycxVar, syaVar);
                    return;
                }
                if (ycxVar3.lud() != null && !ycxVarYcx.fby.lud().isEmpty()) {
                    com.bytedance.sdk.openadsdk.dy.dj.ycx(ycxVarYcx.fby.lud().get(0));
                }
                ycx(ycxVarYcx.fby);
                if (ycx(ycxVarYcx.fby, ycxVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVarYcx.fby);
                ycxVar.ycx(ycxVarYcx.fby, syaVar);
                Map<String, com.bytedance.sdk.openadsdk.core.model.tn> mapYcx2 = com.bytedance.sdk.openadsdk.core.model.ycx.ycx(ycxVarYcx.fby);
                if (mapYcx2 != null) {
                    com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(mapYcx2);
                }
                ycx(ycxVarYcx.fby, i2);
                com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().ycx(ycxVarYcx.fby);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XvYoliS5feaE", 473);
                com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "get ad error: ", th);
                syaVar.sya(14);
                syaVar.zb(th.getMessage());
                ycx(ycxVar, syaVar);
                return;
            }
        }
        if (truVar != null && !TextUtils.isEmpty(truVar.ok)) {
            try {
                JSONObject jSONObjectYcx2 = ycx(new JSONObject(truVar.ok));
                if (jSONObjectYcx2 != null) {
                    ycx ycxVarYcx2 = ycx.ycx(jSONObjectYcx2, adSlot, truVar);
                    thx thxVar = truVar.ry;
                    if (thxVar != null && (ycxVar2 = ycxVarYcx2.fby) != null && thxVar.ycx(ycxVar2)) {
                        com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(ycxVar2);
                        ycxVar.ycx(ycxVar2, syaVar);
                        return;
                    }
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XvYoliS5feaE", 501);
            }
        }
        JSONObject jSONObjectZb = zb(adSlot, truVar, i2);
        if (jSONObjectZb == null) {
            ycxVar.ycx(-9, jw.ycx(-9));
            syaVar.ycx(-9);
            com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
            return;
        }
        if (pmi.dj().uz() && xz.ycx().dj() == 1) {
            com.bytedance.sdk.openadsdk.utils.oby.ycx("Pangle_Debug_Mode", jSONObjectZb.toString(), this.ycx);
        }
        String strYcx = com.bytedance.sdk.openadsdk.utils.oby.ycx("/api/ad/union/sdk/get_ads/", true, false);
        final com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        List<String> list3 = null;
        try {
            djVarZb.sya(com.bytedance.sdk.openadsdk.jw.dj.ycx(djVarZb, strYcx));
            if (com.bytedance.sdk.openadsdk.utils.zb.zb()) {
                z = zDj;
                try {
                    List<String> listYcx = com.bytedance.sdk.openadsdk.utils.oby.ycx("/api/ad/union/sdk/get_ads/", true);
                    try {
                        if (listYcx.isEmpty()) {
                            str = "XvYoliS5feaE";
                        } else {
                            djVarZb.ycx(listYcx);
                            str = "XvYoliS5feaE";
                            try {
                                djVarZb.ycx(60L, TimeUnit.SECONDS);
                            } catch (Exception e) {
                                e = e;
                                list3 = listYcx;
                                str2 = str;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", str2, 533);
                            }
                        }
                        list3 = listYcx;
                    } catch (Exception e2) {
                        e = e2;
                        str = "XvYoliS5feaE";
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = "XvYoliS5feaE";
                    str2 = str;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", str2, 533);
                    djVarZb.ycx(jSONObjectZb.toString(), pmi.dj().dy());
                    mapYcx = com.bytedance.sdk.openadsdk.core.ok.sya.ycx(strYcx, jSONObjectZb.toString());
                    if (mapYcx != null) {
                        for (String str4 : mapYcx.keySet()) {
                            try {
                                djVarZb.zb(str4, mapYcx.get(str4));
                            } catch (Exception e4) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", str2, 544);
                                com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e4.getMessage());
                            }
                        }
                    }
                    djVarZb.zb("User-Agent", com.bytedance.sdk.openadsdk.utils.oby.dj());
                    ycx(djVarZb, jSONObjectZb);
                    dwiVarZb = com.bytedance.sdk.openadsdk.utils.dwi.zb();
                    requestExtraMap = adSlot.getRequestExtraMap();
                    if (jc.zb().wie()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        requestExtraMap.put("pgad_start", dwiVarZb);
                    }
                    djVarZb.ycx(10);
                    djVarZb.zb("get_ad");
                    if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                        djVarZb.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.12
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                                ycxVarB.sya(adSlot.getCodeId());
                                ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                                return ycxVarB;
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.11
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                                ycxVarB.sya(adSlot.getCodeId());
                                ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                                return ycxVarB;
                            }
                        });
                    }
                    if (com.bytedance.sdk.component.utils.syc.sya()) {
                        Thread.currentThread().getName();
                    }
                    if (z) {
                        z3 = z2;
                        map = requestExtraMap;
                        list = list3;
                        try {
                            zbVarLud = djVarZb.lud();
                            if (zbVarLud == null) {
                                zbVar = new com.bytedance.sdk.component.ul.zb(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
                            } else {
                                zbVar = zbVarLud;
                            }
                            if (zbVar.lt()) {
                                try {
                                    ycx(djVarZb, zbVar, z3, map, dwiVarZb, adSlot, syaVar, ycxVar, truVar, i2, list);
                                } catch (Throwable th3) {
                                    th = th3;
                                    z3 = z3;
                                    map = map;
                                    syaVar = syaVar;
                                    list2 = list;
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str3, "des5tBO1QMqQRg==", str2, 630);
                                    ycx(djVarZb, new IOException(th.getMessage()), new com.bytedance.sdk.component.ul.zb(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z3, map, ycxVar, syaVar, list2);
                                }
                            } else {
                                str3 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                                list2 = list;
                                try {
                                    ycx(djVarZb, new IOException(zbVar.zb()), zbVar, adSlot, z3, map, ycxVar, syaVar, list2);
                                    com.bytedance.sdk.openadsdk.utils.tn.ycx(djVarZb.lt());
                                } catch (Throwable th4) {
                                    th = th4;
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str3, "des5tBO1QMqQRg==", str2, 630);
                                    ycx(djVarZb, new IOException(th.getMessage()), new com.bytedance.sdk.component.ul.zb(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z3, map, ycxVar, syaVar, list2);
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } else {
                        final List<String> list4 = list3;
                        djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.dv.13
                            @Override // com.bytedance.sdk.component.ul.ycx.zb
                            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar2, IOException iOException, com.bytedance.sdk.component.ul.zb zbVar2) {
                                dv.this.ycx(djVarZb, iOException, zbVar2, adSlot, z2, requestExtraMap, ycxVar, syaVar, list4);
                                if (syaVar2 != null) {
                                    com.bytedance.sdk.openadsdk.utils.tn.ycx(syaVar2.lt());
                                }
                            }

                            @Override // com.bytedance.sdk.component.ul.ycx.ycx
                            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar2, com.bytedance.sdk.component.ul.zb zbVar2) {
                                dv.this.ycx(syaVar2, zbVar2, z2, requestExtraMap, dwiVarZb, adSlot, syaVar, ycxVar, truVar, i2, list4);
                            }
                        });
                    }
                    com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(false);
                }
            } else {
                z = zDj;
                str = "XvYoliS5feaE";
            }
            str2 = str;
        } catch (Exception e5) {
            e = e5;
            z = zDj;
        }
        djVarZb.ycx(jSONObjectZb.toString(), pmi.dj().dy());
        mapYcx = com.bytedance.sdk.openadsdk.core.ok.sya.ycx(strYcx, jSONObjectZb.toString());
        if (mapYcx != null && mapYcx.size() > 0) {
            while (r6.hasNext()) {
                djVarZb.zb(str4, mapYcx.get(str4));
            }
        }
        try {
            djVarZb.zb("User-Agent", com.bytedance.sdk.openadsdk.utils.oby.dj());
            ycx(djVarZb, jSONObjectZb);
        } catch (Exception e6) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e6, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", str2, 552);
        }
        dwiVarZb = com.bytedance.sdk.openadsdk.utils.dwi.zb();
        requestExtraMap = adSlot.getRequestExtraMap();
        if (jc.zb().wie() || requestExtraMap == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            requestExtraMap.put("pgad_start", dwiVarZb);
        }
        djVarZb.ycx(10);
        djVarZb.zb("get_ad");
        if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.11
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                    ycxVarB.sya(adSlot.getCodeId());
                    ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                    return ycxVarB;
                }
            });
        } else {
            djVarZb.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.12
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                    ycxVarB.sya(adSlot.getCodeId());
                    ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                    return ycxVarB;
                }
            });
        }
        if (com.bytedance.sdk.component.utils.syc.sya()) {
            Thread.currentThread().getName();
        }
        if (z) {
            final List list5 = list3;
            djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.dv.13
                @Override // com.bytedance.sdk.component.ul.ycx.zb
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar2, IOException iOException, com.bytedance.sdk.component.ul.zb zbVar2) {
                    dv.this.ycx(djVarZb, iOException, zbVar2, adSlot, z2, requestExtraMap, ycxVar, syaVar, list5);
                    if (syaVar2 != null) {
                        com.bytedance.sdk.openadsdk.utils.tn.ycx(syaVar2.lt());
                    }
                }

                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar2, com.bytedance.sdk.component.ul.zb zbVar2) {
                    dv.this.ycx(syaVar2, zbVar2, z2, requestExtraMap, dwiVarZb, adSlot, syaVar, ycxVar, truVar, i2, list5);
                }
            });
        } else {
            z3 = z2;
            map = requestExtraMap;
            list = list3;
            zbVarLud = djVarZb.lud();
            if (zbVarLud == null) {
                zbVar = new com.bytedance.sdk.component.ul.zb(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
            } else {
                zbVar = zbVarLud;
            }
            if (zbVar.lt()) {
                ycx(djVarZb, zbVar, z3, map, dwiVarZb, adSlot, syaVar, ycxVar, truVar, i2, list);
            } else {
                str3 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=";
                list2 = list;
                ycx(djVarZb, new IOException(zbVar.zb()), zbVar, adSlot, z3, map, ycxVar, syaVar, list2);
                com.bytedance.sdk.openadsdk.utils.tn.ycx(djVarZb.lt());
            }
        }
        com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    @NonNull
    public JSONObject ycx(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar, int i2) throws JSONException {
        int i3;
        int i4;
        String strConcat;
        int i5;
        JSONObject jSONObject = new JSONObject();
        String strLud = (truVar == null || TextUtils.isEmpty(truVar.ycx)) ? com.bytedance.sdk.openadsdk.utils.oby.lud() : truVar.ycx;
        if (i2 == 7) {
            if (truVar != null && (i5 = truVar.zb) > 0) {
                jSONObject.put("req_type", i5);
            }
        } else if (i2 == 8) {
            if (truVar != null && (i4 = truVar.sya) > 0) {
                jSONObject.put("req_type", i4);
            }
        } else if (i2 == 3 && truVar != null && (i3 = truVar.dj) > 0) {
            jSONObject.put("req_type", i3);
        }
        try {
            String strJw = pmi.dj().jw();
            String strBhi = pmi.dj().bhi();
            if (strJw != null && strBhi != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", strJw);
                jSONObject2.put("param", strBhi);
                jSONObject.put("abtest", jSONObject2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WfskmQedbfWFW8JYnwWCJ1/3A5oXmWfEklPHSQ==", 230);
        }
        jSONObject.put("request_id", strLud);
        com.bytedance.sdk.openadsdk.utils.oby.ycx(jSONObject);
        jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
        jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.jc.ry.sya());
        jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.jc.ry.dj());
        jSONObject.put("source_type", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        String strYcx = ry.ycx(this.ycx);
        if (!TextUtils.isEmpty(strYcx)) {
            try {
                jSONObject.put("did", Long.parseLong(strYcx));
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WfskmQedbfWFW8JYnwWCJ1/3A5oXmWfEklPHSQ==", 243);
            }
        }
        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, zb());
        jSONObject.put("device", DeviceUtils.ycx(this.ycx, true));
        jSONObject.put("user", ycx(adSlot));
        jSONObject.put("ua", com.bytedance.sdk.openadsdk.utils.oby.dj());
        jSONObject.put(AppsFlyerProperties.CHANNEL, "main");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(ycx(adSlot, i2, truVar));
        jSONObject.put("adslots", jSONArray);
        ycx(jSONObject, truVar);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, jCurrentTimeMillis);
        if (adSlot != null && adSlot.getCodeId() != null && strLud != null) {
            strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strLud);
        } else {
            strConcat = "";
        }
        jSONObject.put("req_sign", com.bytedance.sdk.component.utils.lud.ycx(strConcat));
        if (com.bytedance.sdk.openadsdk.core.ok.sya.lud() != 0) {
            jSONObject.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.ok.sya.lud()));
        }
        jSONObject.put("adx_id", jc.zb().dv());
        com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx(jSONObject);
        return jSONObject;
    }

    private boolean sya(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private void ycx(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.tru truVar) {
        JSONArray jSONArray;
        if (truVar == null || (jSONArray = truVar.lud) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "S/s5uRaeaMmpTsR0ij+vPH7jPYEa", 289);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public void ycx(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar, int i2, thx thxVar) {
        if (!truVar.lt && TextUtils.isEmpty(adSlot.getBidAdm())) {
            if (!ycx(truVar) && thxVar != null) {
                String strYcx = thxVar.ycx();
                if (!TextUtils.isEmpty(strYcx)) {
                    truVar.ok = strYcx;
                    truVar.ry = thxVar;
                }
            }
            ycx(adSlot, truVar, i2, (tn.ycx) thxVar);
            return;
        }
        ycx(adSlot, truVar, i2, (tn.ycx) thxVar);
    }

    private boolean ycx(com.bytedance.sdk.openadsdk.core.model.tru truVar) {
        if (truVar != null) {
            return truVar.zb == 2 || truVar.sya == 2 || truVar.dj == 2;
        }
        return false;
    }

    public void ycx(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.tru truVar, final int i2, tn.ycx ycxVar) {
        if (truVar != null && (truVar.zb == 2 || truVar.sya == 2 || truVar.dj == 2)) {
            adSlot.setPreload(true);
        }
        final com.bytedance.sdk.openadsdk.core.zb.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.core.zb.ycx(ycxVar, adSlot, (adSlot.isPreload() || truVar == null || truVar.lt) ? false : true);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            syc.zb().post(new com.bytedance.sdk.component.fby.zb.sya("getAd") { // from class: com.bytedance.sdk.openadsdk.core.dv.1
                @Override // java.lang.Runnable
                public void run() {
                    dv.this.zb(adSlot, truVar, i2, ycxVar2);
                }
            });
        } else {
            zb(adSlot, truVar, i2, ycxVar2);
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVarUl;
        if (ycxVar == null || (tnVarUl = ycxVar.ul()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.settings.ea.rmf(tnVarUl.yl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.component.ul.zb.dj djVar, IOException iOException, com.bytedance.sdk.component.ul.zb zbVar, final AdSlot adSlot, boolean z, Map<String, Object> map, tn.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar, List<String> list) {
        String message;
        int iYcx;
        if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.14
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("get_ad");
                    ycxVarB.sya(adSlot.getCodeId());
                    ycxVarB.dj(com.bytedance.sdk.openadsdk.utils.oby.sya(adSlot.getDurationSlotType()));
                    return ycxVarB;
                }
            });
        }
        if (zbVar != null) {
            message = zbVar.zb();
        } else if (iOException != null) {
            message = iOException.getMessage();
        } else {
            message = "";
        }
        String str = message;
        com.bytedance.sdk.openadsdk.utils.dwi dwiVarZb = com.bytedance.sdk.openadsdk.utils.dwi.zb();
        if (z) {
            map.put("pgad_end", Long.valueOf(dwiVarZb.ycx));
        }
        if (pmi.dj().uz() && xz.ycx().dj() == 1) {
            com.bytedance.sdk.openadsdk.utils.oby.ycx("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.ycx);
        }
        if (zbVar != null) {
            iYcx = zbVar.ycx();
        } else {
            iYcx = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE;
        }
        int i2 = iYcx;
        if (ycxVar != null) {
            ycxVar.ycx(i2, str);
        }
        syaVar.ycx(i2);
        syaVar.sya(10);
        syaVar.zb(str);
        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
        com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("get_ad", djVar.lt(), i2, str, djVar.sya(), list);
    }

    private boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, tn.ycx ycxVar2) {
        if (ycxVar == null) {
            ycxVar2.ycx(40053, jw.ycx(40053));
            return true;
        }
        List<com.bytedance.sdk.openadsdk.core.model.tn> listLud = ycxVar.lud();
        if (listLud.isEmpty()) {
            return false;
        }
        for (final com.bytedance.sdk.openadsdk.core.model.tn tnVar : listLud) {
            if (TextUtils.isEmpty(tnVar.mnf().zb()) || TextUtils.isEmpty(tnVar.mnf().sya())) {
                ycxVar2.ycx(40053, jw.ycx(40053));
                com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, com.bytedance.sdk.openadsdk.utils.oby.ycx(tnVar), "material_error", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.17
                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject ycx() {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("ad_label", tnVar.mnf().ul());
                            return jSONObject;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRpMF", "XOs5pQK7Q9SPRPNcmBA=", 876);
                            return null;
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, int i2) {
        dv dvVar;
        List<com.bytedance.sdk.openadsdk.core.model.pmi> listCu;
        List<com.bytedance.sdk.openadsdk.core.model.tn> listLud = ycxVar.lud();
        if (listLud == null || listLud.size() == 0) {
            return;
        }
        int i3 = 0;
        while (i3 < listLud.size()) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = listLud.get(i3);
            if (tnVar == null || tnVar.duz() != null) {
                dvVar = this;
            } else {
                dvVar = this;
                dvVar.ycx("", 0, 0, tnVar.yyc(), tnVar);
                if (i2 == 3) {
                    dvVar.ycx("", 0, 0, tnVar.mue(), tnVar);
                }
                if (tnVar.ci() != null) {
                    dvVar.ycx(tnVar.ci().jc(), tnVar.ci().sya(), tnVar.ci().zb(), (com.bytedance.sdk.openadsdk.core.model.pmi) null, tnVar);
                }
                if ((i2 != 1 || tnVar.ci() == null) && (listCu = tnVar.cu()) != null && listCu.size() > 0) {
                    for (int i4 = 0; i4 < listCu.size(); i4++) {
                        dvVar.ycx(tnVar, listCu.get(i4));
                    }
                }
            }
            i3++;
            this = dvVar;
        }
    }

    @NonNull
    private Map<String, String> lud(JSONObject jSONObject) {
        HashMap mapL = qub.l("Content-Type", "application/json; charset=utf-8");
        if (sya(jSONObject)) {
            mapL.put(HttpHeaders.CONTENT_ENCODING, "union_sdk_encode");
        }
        return mapL;
    }

    private void ycx(String str, int i2, int i3, com.bytedance.sdk.openadsdk.core.model.pmi pmiVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.jc.dj.ycx(str).ycx(i2).zb(i3).lud(dc.lt(pmi.ycx())).dj(dc.dj(pmi.ycx())).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, str, null), 4);
        } else {
            if (pmiVar == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVar).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, pmiVar.ycx(), null), 4);
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, com.bytedance.sdk.openadsdk.core.model.pmi pmiVar) {
        if (pmiVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVar).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, pmiVar.ycx(), new com.bytedance.sdk.component.lud.dy() { // from class: com.bytedance.sdk.openadsdk.core.dv.18
            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
            }

            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(int i2, String str, @Nullable Throwable th) {
            }
        }), 4);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    private void ycx(com.bytedance.sdk.component.zb.ycx.jc jcVar, com.bytedance.sdk.openadsdk.core.model.tru truVar, com.bytedance.sdk.openadsdk.utils.dwi dwiVar, com.bytedance.sdk.openadsdk.utils.dwi dwiVar2, int i2, com.bytedance.sdk.openadsdk.utils.dwi dwiVar3, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str) {
        com.bytedance.sdk.openadsdk.utils.dwi dwiVar4;
        if (pmi.dj().hpv()) {
            JSONObject jSONObject = new JSONObject();
            long jYcx = 0;
            if (truVar != null) {
                try {
                    com.bytedance.sdk.openadsdk.utils.dwi dwiVar5 = truVar.jc;
                    if (dwiVar5.ycx > 0) {
                        dwiVar4 = dwiVar3;
                        jYcx = dwiVar4.ycx(dwiVar5);
                    } else {
                        dwiVar4 = dwiVar3;
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Ses9mhGoRciBTvZZuBitLQ==", 978);
                    return;
                }
            } else {
                dwiVar4 = dwiVar3;
            }
            long j = jYcx;
            ycx(jcVar, truVar, dwiVar, dwiVar2, i2, dwiVar4, tnVar, str, jSONObject, false);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, "load_ad_time", j, jSONObject);
        }
    }

    private boolean dj(String str) {
        if (com.bytedance.sdk.openadsdk.core.jw.zb.ycx()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.jw.zb.ycx(str)) {
            return false;
        }
        String strZb = com.bytedance.sdk.openadsdk.core.jw.zb.zb();
        if (!TextUtils.isEmpty(strZb)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(strZb, System.currentTimeMillis());
        }
        return true;
    }

    private static void ycx(com.bytedance.sdk.component.zb.ycx.jc jcVar, com.bytedance.sdk.openadsdk.core.model.tru truVar, com.bytedance.sdk.openadsdk.utils.dwi dwiVar, com.bytedance.sdk.openadsdk.utils.dwi dwiVar2, int i2, com.bytedance.sdk.openadsdk.utils.dwi dwiVar3, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (truVar != null) {
            com.bytedance.sdk.openadsdk.utils.dwi dwiVar4 = truVar.jc;
            if (dwiVar4.ycx > 0) {
                jSONObject.put("client_start_time", dwiVar.ycx(dwiVar4));
            }
        }
        jSONObject.put("network_time", dwiVar2.ycx(dwiVar));
        jSONObject.put("sever_time", i2);
        jSONObject.put("client_end_time", dwiVar3.ycx(dwiVar2));
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", tnVar.aeu() ? 1 : 0);
        }
        if (tnVar != null) {
            jSONObject.put("render_control_type", tnVar.aq());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.lud.lud.ycx().sya());
        jSONObject.put("sync_barrier_open", z ? 1 : 0);
        long j = jcVar.zb;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", jcVar.sya - j);
            jSONObject.put("run_2_connect_end_ts", jcVar.lud - jcVar.zb);
            jSONObject.put("connect_end_2_response_end_ts", jcVar.lt - jcVar.lud);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - jcVar.lt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.dj.lud ycx(JSONObject jSONObject, String str, List<String> list) {
        String str2;
        boolean z;
        int i2;
        Object obj;
        try {
            byte[] bArr = null;
            if (com.bytedance.sdk.openadsdk.core.settings.ul.ycx() && !com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
                com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
                djVarZb.sya(str);
                if (com.bytedance.sdk.openadsdk.utils.zb.zb() && list != null && !list.isEmpty()) {
                    djVarZb.ycx(list);
                    djVarZb.ycx(60L, TimeUnit.SECONDS);
                }
                if (com.bytedance.sdk.openadsdk.core.settings.ea.zb().wk()) {
                    djVarZb.zb("_disable_retry", "1");
                }
                Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(lud(jSONObject.toString()));
                if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                    bArr = (byte[]) obj;
                    hf.zb(true);
                } else {
                    int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                    hf.zb(false);
                    hf.ycx(1, PangleEncryptConstant.CryptDataScene.APP_LOG, iIntValue);
                }
                if (bArr != null) {
                    djVarZb.zb(HttpHeaders.CONTENT_ENCODING, "union_sdk_encode");
                    djVarZb.zb("x-pgli18n", "4");
                    djVarZb.ycx("application/octet-stream;tt-data=a", bArr);
                }
                if (bArr == null) {
                    try {
                        JSONObject jSONObjectYcx = com.bytedance.sdk.component.utils.ycx.ycx(jSONObject);
                        if (!sya(jSONObjectYcx)) {
                            jSONObjectYcx = jSONObject;
                        }
                        ycx(lud(jSONObjectYcx), djVarZb);
                        djVarZb.ycx(jSONObjectYcx.toString(), pmi.dj().dy());
                    } catch (OutOfMemoryError e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tv4hmgK4TNGFRMM=", 1071);
                        com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e.toString());
                        return new com.bytedance.sdk.openadsdk.dj.lud(false, -2, "encrypt_error", false);
                    }
                }
                com.bytedance.sdk.component.ul.zb zbVarLud = djVarZb.lud();
                boolean zLt = (zbVarLud == null || !zbVarLud.lt() || TextUtils.isEmpty(zbVarLud.dj())) ? false : lt(new JSONObject(zbVarLud.dj()));
                String strZb = "error unknown";
                int iYcx = zbVarLud != null ? zbVarLud.ycx() : 0;
                if (!zLt && iYcx == 200) {
                    str2 = "server say not success";
                    z = true;
                } else {
                    if (zbVarLud != null && zbVarLud.zb() != null) {
                        strZb = zbVarLud.zb();
                    }
                    str2 = strZb;
                    z = false;
                }
                if (zbVarLud == null) {
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("applog", str, -1, "response is null", djVarZb.sya(), list);
                } else {
                    if (!zbVarLud.lt()) {
                        i2 = iYcx;
                        com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("applog", str, i2, zbVarLud.zb(), djVarZb.sya(), list);
                    }
                    dj(jSONObject);
                    return new com.bytedance.sdk.openadsdk.dj.lud(zLt, i2, str2, z);
                }
                i2 = iYcx;
                dj(jSONObject);
                return new com.bytedance.sdk.openadsdk.dj.lud(zLt, i2, str2, z);
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tv4hmgK4TNGFRMM=", 1111);
            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.dj.lud(false, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_EXPIRED_VALUE, "service_busy", false);
        }
    }

    private void ycx(Map<String, String> map, com.bytedance.sdk.component.ul.zb.dj djVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    djVar.zb(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WuopvQa9bcKS", 1122);
                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", "ADD header exceptopn", e.getMessage());
                }
            }
        }
        try {
            djVar.zb("User-Agent", com.bytedance.sdk.openadsdk.utils.oby.dj());
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WuopvQa9bcKS", 1130);
            com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", "ADD header exceptopn", e2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public void ycx(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObjectZb;
        final List<String> listYcx;
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud() || (jSONObjectZb = zb(str, list, jSONObject, str2, str3)) == null) {
            return;
        }
        com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        final String strDj = com.bytedance.sdk.openadsdk.utils.oby.dj("/api/ad/union/dislike_event/");
        JSONObject jSONObjectYcx = ycx(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectZb);
        String string = jSONObjectYcx != null ? jSONObjectYcx.toString() : null;
        ycx(djVarZb, jSONObjectYcx);
        djVarZb.sya(strDj);
        if (com.bytedance.sdk.openadsdk.utils.zb.zb()) {
            listYcx = com.bytedance.sdk.openadsdk.utils.oby.ycx("/api/ad/union/dislike_event/", false);
            if (!listYcx.isEmpty()) {
                djVarZb.ycx(listYcx);
                djVarZb.ycx(60L, TimeUnit.SECONDS);
            }
        } else {
            listYcx = null;
        }
        djVarZb.lud(string);
        djVarZb.ycx(7);
        djVarZb.zb("dislike");
        if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            djVarZb.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.3
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("dislike");
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.4
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("dislike");
                }
            });
        }
        djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.5
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                boolean zYcx = com.bytedance.sdk.openadsdk.utils.zb.ycx();
                if (zbVar == null) {
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("dislike", strDj, -1, "response is null", syaVar.sya(), listYcx);
                    if (zYcx) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.5.3
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("dislike");
                        }
                    });
                    return;
                }
                if (zbVar.lt()) {
                    if (zYcx) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.5.1
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("dislike");
                        }
                    });
                } else {
                    if (!zYcx) {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.5.2
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("dislike");
                            }
                        });
                    }
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("dislike", strDj, zbVar.ycx(), zbVar.zb(), syaVar.sya(), listYcx);
                }
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("dislike", strDj, -1, iOException != null ? iOException.getMessage() : "null", syaVar.sya(), listYcx);
                com.bytedance.sdk.openadsdk.utils.tn.ycx(syaVar.lt());
                if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.5.4
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        return do3.b("dislike");
                    }
                });
            }
        });
        try {
            String strOptString = new JSONObject(str).optString(BidResponsedEx.KEY_CID, "");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("dislike", strOptString, (String) null, (String) null);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tv4hmgK4Tc6TRt5WiTS2LVX6", 1327);
            com.bytedance.sdk.component.utils.htf.sya(e.getMessage(), new Object[0]);
        }
    }

    public static JSONObject ycx(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new oty(cryptDataScene));
        hf.ycx(jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    private JSONArray ycx(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private void ycx(tn.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
        ycxVar.ycx(-1, jw.ycx(-1));
        syaVar.ycx(-1);
        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(tn.zb zbVar) {
        zbVar.ycx(-1, jw.ycx(-1));
    }

    public static JSONObject ycx(AdSlot adSlot) {
        bhi bhiVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", pmi.dj().mp());
            jSONObject.put("lmt", DeviceUtils.sya());
            if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ea()) {
                jSONObject.put("pa_consent", jc.zb().ok());
            }
            jSONObject.put("user_compliance_status", com.bytedance.sdk.openadsdk.core.ea.zb.ycx().fby());
            jSONObject.put("tcstring", com.bytedance.sdk.openadsdk.core.settings.ea.zb(pmi.ycx()));
            jSONObject.put("tcf_gdpr", com.bytedance.sdk.openadsdk.core.settings.ea.ycx(pmi.ycx()));
            if (adSlot != null && bhi.ycx.containsKey(Integer.valueOf(adSlot.getCodeId())) && (bhiVar = bhi.ycx.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", bhiVar.zb());
                jSONObject.put("lastbundle", bhiVar.sya());
                jSONObject.put("lastclick", bhiVar.dj());
                jSONObject.put("lastskip", bhiVar.lud());
            }
            ycx(jSONObject, "data", zb(adSlot));
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oBC5e+6OTNg=", 1498);
            return jSONObject;
        }
    }

    private static void ycx(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject ycx(AdSlot adSlot, int i2, com.bytedance.sdk.openadsdk.core.model.tru truVar) {
        Object obj;
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("id", adSlot.getCodeId());
                jSONObject.put("adtype", i2);
                if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (!TextUtils.isEmpty(adSlot.getAdId())) {
                        jSONObject2.put("ad_id", adSlot.getAdId());
                    }
                    if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                        jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                    }
                    if (adSlot.getExt() != null) {
                        jSONObject2.put("ext", adSlot.getExt());
                    }
                    jSONObject.put("preview_ads", jSONObject2);
                }
                if (truVar != null) {
                    jSONObject.put("render_method", truVar.jw);
                    int i3 = truVar.jw;
                    if (i3 == 1) {
                        ycx(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                    } else if (i3 == 2) {
                        ycx(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                    }
                } else {
                    jSONObject.put("render_method", 1);
                    ycx(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                }
                jSONObject.put("ptpl_ids", zb(adSlot.getCodeId()));
                jSONObject.put("ugen_ptpl_ids", sya(adSlot.getCodeId()));
                jSONObject.put("ptpl_ids_v3", sya(adSlot.getCodeId() + "_v3"));
                jSONObject.put("pos", AdSlot.getPosition(i2));
                jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
                if (i2 == 1 || i2 == 5) {
                    jSONObject.put("is_origin_ad", true);
                }
                if (truVar != null && (obj2 = truVar.ul) != null) {
                    jSONObject.put("session_params", obj2);
                }
                if (truVar != null && (obj = truVar.fby) != null) {
                    jSONObject.put("common_params", obj);
                }
                int adCount = adSlot.getAdCount();
                if (adCount <= 0) {
                    adCount = 1;
                }
                if (adCount > 3) {
                    adCount = 3;
                }
                if (i2 == 7 || i2 == 8) {
                    adCount = 1;
                }
                if (truVar != null && truVar.lud != null) {
                    adCount = adSlot.getAdCount();
                }
                jSONObject.put("ad_count", adCount);
                if (i2 == 1) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                    jSONObject3.put("rotate_time", adSlot.getRotateTime());
                    jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                    jSONObject3.put("type", adSlot.getBannerType());
                    jSONObject.put("banner", jSONObject3);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WuoemQyoXciqWdhT", 1650);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    private void ycx(JSONObject jSONObject, String str, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put(TJAdUnitConstants.String.WIDTH, i2);
            jSONObject2.put(TJAdUnitConstants.String.HEIGHT, i3);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "S/s5vA69bsKzQ81Y", 1665);
        }
    }

    private void ycx(JSONObject jSONObject, String str, float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put(TJAdUnitConstants.String.WIDTH, (int) f);
            jSONObject2.put(TJAdUnitConstants.String.HEIGHT, (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "S/s5owq5fvSJUNI=", 1679);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public void ycx(JSONObject jSONObject, final tn.zb zbVar) {
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            if (zbVar != null) {
                zbVar.ycx(1000, "Ad request is temporarily paused, Please contact your AM");
                return;
            }
            return;
        }
        if (jSONObject == null || zbVar == null) {
            return;
        }
        JSONObject jSONObjectYcx = ycx(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
        com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        final List<String> listYcx = null;
        try {
            djVarZb.sya(com.bytedance.sdk.openadsdk.jw.dj.ycx(djVarZb, com.bytedance.sdk.openadsdk.utils.oby.dj("/api/ad/union/sdk/reward_video/reward/")));
            if (com.bytedance.sdk.openadsdk.utils.zb.zb()) {
                listYcx = com.bytedance.sdk.openadsdk.utils.oby.ycx("/api/ad/union/sdk/reward_video/reward/", false);
                if (!listYcx.isEmpty()) {
                    djVarZb.ycx(listYcx);
                    djVarZb.ycx(60L, TimeUnit.SECONDS);
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tes/nAWlW8KXS8VZuhikLVQ=", 1762);
            com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e.getMessage());
        }
        ycx(djVarZb, jSONObjectYcx);
        djVarZb.lud(jSONObjectYcx != null ? jSONObjectYcx.toString() : "");
        djVarZb.ycx(10);
        djVarZb.zb("reward");
        if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            djVarZb.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.6
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("reward");
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.7
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("reward");
                }
            });
        }
        djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.8
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar2) {
                if (zbVar2 == null) {
                    if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.8.3
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("reward");
                            }
                        });
                    }
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("reward", syaVar.lt(), -1, "response is null", syaVar.sya(), listYcx);
                    dv.this.ycx(zbVar);
                    return;
                }
                if (!zbVar2.lt() || TextUtils.isEmpty(zbVar2.dj())) {
                    String strYcx = jw.ycx(-2);
                    int iYcx = zbVar2.ycx();
                    if (!zbVar2.lt() && !TextUtils.isEmpty(zbVar2.zb())) {
                        strYcx = zbVar2.zb();
                    }
                    String str = strYcx;
                    zbVar.ycx(iYcx, str);
                    if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.8.2
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("reward");
                            }
                        });
                    }
                    if (zbVar2.lt()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("reward", syaVar.lt(), iYcx, str, syaVar.sya(), listYcx);
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(zbVar2.dj());
                    String strYcx2 = dv.ycx(jSONObject2.optInt("cypher", -1), jSONObject2.optString("message"));
                    if (!TextUtils.isEmpty(strYcx2)) {
                        try {
                            jSONObject2 = new JSONObject(strYcx2);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRpMM2g==", "VOAfkBCsZsmTTw==", 1806);
                        }
                    }
                    zb zbVarYcx = zb.ycx(jSONObject2);
                    int i2 = zbVarYcx.ycx;
                    if (i2 != 20000) {
                        zbVar.ycx(i2, jw.ycx(i2));
                        return;
                    }
                    if (zbVarYcx.sya == null) {
                        dv.this.ycx(zbVar);
                        return;
                    }
                    zbVar.ycx(zbVarYcx);
                    if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.8.1
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("reward");
                        }
                    });
                } catch (JSONException e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRpMM2g==", "VOAfkBCsZsmTTw==", 1822);
                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", e2.getMessage());
                    dv.this.ycx(zbVar);
                }
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                String message;
                if (iOException != null) {
                    message = iOException.getMessage();
                } else {
                    message = "";
                }
                String str = message;
                zbVar.ycx(-2, str);
                if (syaVar != null) {
                    String strLt = syaVar.lt();
                    com.bytedance.sdk.openadsdk.utils.tn.ycx(strLt);
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("reward", strLt, -1, str, syaVar.sya(), listYcx);
                }
                if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dv.8.4
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        return do3.b("reward");
                    }
                });
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public JSONObject ycx(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Exception e;
        Throwable th;
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strYcx = ycx(iOptInt, strOptString);
            if (TextUtils.isEmpty(strYcx)) {
                return jSONObject;
            }
            try {
                jSONObject2 = new JSONObject(strYcx);
                try {
                    jSONObject2.put("auction_price", strOptString2);
                    return jSONObject2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "X+suhxqsfeaEeNJOnB6uO14=", 1960);
                    } catch (Exception e2) {
                        e = e2;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "X+suhxqsfeaEeNJOnB6uO14=", 1965);
                        return jSONObject2;
                    }
                    return jSONObject2;
                }
            } catch (Throwable th3) {
                jSONObject2 = jSONObject;
                th = th3;
            }
        } catch (Exception e3) {
            jSONObject2 = jSONObject;
            e = e3;
        }
    }

    @Nullable
    public static String ycx(int i2, String str) {
        Object obj;
        if (i2 == 3) {
            return com.bytedance.sdk.component.utils.ycx.sya(str);
        }
        if (i2 == 4) {
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                hf.ycx(true);
                return str2;
            }
            hf.ycx(false);
            hf.ycx(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    private void ycx(com.bytedance.sdk.component.ul.zb.dj djVar, JSONObject jSONObject) {
        try {
            if (sya(jSONObject) && jSONObject.optInt("cypher") == 4) {
                djVar.zb("x-pgli18n", "4");
                djVar.zb("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Wuopo1eUbMaET8U=", 2069);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycx() {
        com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarYcx;
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tpl_fetch_model", "date", 0L);
        String strYi = pmi.dj().yi();
        String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tpl_fetch_model", "last_url", "");
        if (jCurrentTimeMillis <= pmi.dj().kgy() && jCurrentTimeMillis >= 0 && TextUtils.equals(strYi, strZb)) {
            String strZb2 = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strZb2)) {
                    return com.bytedance.sdk.component.adexpress.ycx.sya.ycx.lud(strZb2);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oQaxecuBXtJtjRKrKVzr", 2090);
            }
        }
        try {
            com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
            String strYcx = com.bytedance.sdk.openadsdk.jw.dj.ycx(zbVarSya, strYi);
            zbVarSya.sya(strYcx);
            com.bytedance.sdk.component.ul.zb zbVarLud = zbVarSya.lud();
            if (zbVarLud == null || !zbVarLud.lt()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(zbVarLud.dj());
            jSONObject.put("template_fetch_url", strYcx);
            ycxVarYcx = com.bytedance.sdk.component.adexpress.ycx.sya.ycx.ycx(jSONObject);
            try {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tpl_fetch_model", "model", jSONObject.toString());
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tpl_fetch_model", "last_url", strYi);
            } catch (Throwable th) {
                th = th;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oQaxecuBXtJtjRKrKVzr", 2108);
                com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", th.getMessage());
            }
            return ycxVarYcx;
        } catch (Throwable th2) {
            th = th2;
            ycxVarYcx = null;
        }
        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oQaxecuBXtJtjRKrKVzr", 2108);
        com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", th.getMessage());
        return ycxVarYcx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public void ycx(String str) {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return;
        }
        com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
        zbVarSya.sya(str);
        zbVarSya.zb("upload_bidding");
        zbVarSya.ycx(7);
        zbVarSya.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.9
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                zbVar.dj();
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public void ycx(JSONObject jSONObject, String str) {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return;
        }
        com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        djVarZb.sya(str);
        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
        djVarZb.zb("cypher", (String) pairGenerateRequestHeader.first);
        djVarZb.zb("transfer-param", (String) pairGenerateRequestHeader.second);
        djVarZb.zb("x-pangle-target-idc", pmi.dj().pg());
        djVarZb.ycx(jSONObject);
        djVarZb.ycx(5);
        djVarZb.zb("apm_pv");
        djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dv.10
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                zbVar.dj();
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
            }
        });
    }

    @DungeonFlag
    private JSONObject zb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = ycx(PangleEncryptConstant.CryptDataScene.GET_ADS, ycx(adSlot, truVar, i2));
            if (jSONObject == null) {
                return jSONObject;
            }
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("oversea_version_type", 1);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WfskmQedbfWFW8JYnwWCJ1/3", 193);
            com.bytedance.sdk.component.utils.htf.sya("body data exception", th);
            return jSONObject;
        }
    }

    @DungeonFlag
    private JSONObject zb(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("timestamp", System.currentTimeMillis());
            jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            JSONObject jSONObject4 = new JSONObject(str);
            jSONObject4.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            jSONObject3.put("extra", jSONObject4.toString());
            jSONObject3.put("filter_words", ycx(list));
            jSONObject3.put("dislike_source", str3);
            if (jSONObject != null && !TextUtils.isEmpty(str2)) {
                jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.ycx.ycx(jSONObject).toString());
                jSONObject3.put("feedback_type", 1);
                jSONObject3.put("user_description", str2);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject2.put("actions", jSONArray);
            return jSONObject2;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "WfskmQeYYNSMQ9xYrh6kMQ==", 1364);
            return jSONObject2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x008e A[Catch: JSONException -> 0x0053, TryCatch #0 {JSONException -> 0x0053, blocks: (B:3:0x000b, B:12:0x0055, B:14:0x008e, B:25:0x00af, B:9:0x0038, B:5:0x0030), top: B:29:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac A[PHI: r4
      0x00ac: PHI (r4v14 int) = (r4v13 int), (r4v17 int) binds: [B:15:0x009f, B:19:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    @DungeonFlag
    private JSONObject zb() {
        int i2;
        int rotation;
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppsFlyerProperties.APP_ID, jc.zb().dj());
            jSONObject.put("name", jc.zb().fby());
            ul(jSONObject);
            Context contextYcx = pmi.ycx();
            String packageResourcePath = "";
            if (contextYcx != null) {
                try {
                    packageResourcePath = contextYcx.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5tBOsQMmGRQ==", 1431);
                    com.bytedance.sdk.component.utils.htf.sya("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
                jSONObject.put("package_install_path", packageResourcePath);
                i2 = 0;
                jSONObject.put("is_paid_app", false);
                jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.sya.jw());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - syc.ycx()) / 1000);
                jSONObject.put("fmwname", DeviceUtils.jc());
                jSONObject.put("is_init", syc.lud() ? 1 : 0);
                if (contextYcx != null) {
                    rotation = ((WindowManager) contextYcx.getSystemService("window")).getDefaultDisplay().getRotation();
                    i3 = 1;
                    if (rotation == 0) {
                        i2 = i3;
                    } else if (rotation != 1) {
                        i3 = 2;
                        if (rotation != 2) {
                            i2 = i3;
                        } else if (rotation != 3) {
                            i2 = 4;
                        }
                    } else {
                        i2 = 3;
                    }
                    jSONObject.put("orientation_support", new JSONArray().put(i2));
                }
            } else {
                jSONObject.put("package_install_path", packageResourcePath);
                i2 = 0;
                jSONObject.put("is_paid_app", false);
                jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.sya.jw());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - syc.ycx()) / 1000);
                jSONObject.put("fmwname", DeviceUtils.jc());
                jSONObject.put("is_init", syc.lud() ? 1 : 0);
                if (contextYcx != null) {
                    rotation = ((WindowManager) contextYcx.getSystemService("window")).getDefaultDisplay().getRotation();
                    i3 = 1;
                    if (rotation == 0) {
                        i2 = i3;
                    } else if (rotation != 1) {
                        i3 = 2;
                        if (rotation != 2) {
                            i2 = i3;
                        } else if (rotation != 3) {
                            i2 = 4;
                        }
                    } else {
                        i2 = 3;
                    }
                    jSONObject.put("orientation_support", new JSONArray().put(i2));
                }
            }
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5tBOsQMmGRQ==", 1463);
        }
        return jSONObject;
    }

    private static String zb(AdSlot adSlot) {
        String strXkz = jc.zb().xkz();
        if (adSlot == null) {
            if (TextUtils.isEmpty(strXkz)) {
                return "";
            }
        } else {
            String userData = adSlot.getUserData();
            if (TextUtils.isEmpty(strXkz)) {
                return userData;
            }
            if (!TextUtils.isEmpty(userData)) {
                HashSet hashSet = new HashSet();
                try {
                    JSONArray jSONArray = new JSONArray(userData);
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        if (jSONObject != null) {
                            hashSet.add(jSONObject.optString("name", null));
                        }
                    }
                    try {
                        JSONArray jSONArray2 = new JSONArray(strXkz);
                        int length2 = jSONArray2.length();
                        for (int i3 = 0; i3 < length2; i3++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                            if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                                jSONArray.put(jSONObject2);
                            }
                        }
                        return jSONArray.toString();
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oBC5e+OBXtY=", 1545);
                        return userData;
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5oBC5e+OBXtY=", 1528);
                    return strXkz;
                }
            }
        }
        return strXkz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn
    public com.bytedance.sdk.openadsdk.dj.lud zb(JSONObject jSONObject) {
        int i2;
        boolean z;
        boolean z2;
        List<String> listYcx;
        String strZb = "error unknown";
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        boolean z3 = false;
        int iYcx = 0;
        try {
            JSONObject jSONObjectYcx = ycx(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            djVarZb.ycx(jSONObjectYcx.toString(), pmi.dj().dy());
            djVarZb.sya(com.bytedance.sdk.openadsdk.utils.oby.dj("/api/ad/union/sdk/stats/batch/"));
            if (com.bytedance.sdk.openadsdk.utils.zb.zb() && (listYcx = com.bytedance.sdk.openadsdk.utils.oby.ycx("/api/ad/union/sdk/stats/batch/", false)) != null && !listYcx.isEmpty()) {
                djVarZb.ycx(listYcx);
                djVarZb.ycx(60L, TimeUnit.SECONDS);
            }
            ycx(djVarZb, jSONObjectYcx);
            djVarZb.zb("User-Agent", com.bytedance.sdk.openadsdk.utils.oby.dj());
            if (com.bytedance.sdk.openadsdk.core.settings.ea.zb().zk()) {
                djVarZb.zb("_disable_retry", "1");
            }
            com.bytedance.sdk.component.ul.zb zbVarLud = djVarZb.lud();
            try {
                if (zbVarLud == null) {
                    return new com.bytedance.sdk.openadsdk.dj.lud(false, 0, "error unknown", false);
                }
                if (!zbVarLud.lt() || TextUtils.isEmpty(zbVarLud.dj())) {
                    z2 = false;
                    z = false;
                } else {
                    JSONObject jSONObject2 = new JSONObject(zbVarLud.dj());
                    int iOptInt = jSONObject2.optInt("code", -1);
                    strZb = jSONObject2.optString("data", "");
                    z = true;
                    z2 = iOptInt == 20000;
                    if (iOptInt != 60005) {
                        z = false;
                    }
                }
                try {
                    iYcx = zbVarLud.ycx();
                    if (!zbVarLud.lt()) {
                        strZb = zbVarLud.zb();
                        com.bytedance.sdk.openadsdk.utils.tn.ycx(djVarZb.lt());
                    }
                } catch (Throwable th) {
                    th = th;
                    int i3 = iYcx;
                    z3 = z2;
                    i2 = i3;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tv4hmgK4WtOBXsRxgxY=", 2055);
                    boolean z4 = z3;
                    iYcx = i2;
                    z2 = z4;
                }
                return new com.bytedance.sdk.openadsdk.dj.lud(z2, iYcx, strZb, z);
            } catch (Throwable th2) {
                th = th2;
                i2 = 0;
                z = false;
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "Tv4hmgK4WtOBXsRxgxY=", 2026);
            return new com.bytedance.sdk.openadsdk.dj.lud(false, 0, "error unknown", false);
        }
    }

    public static JSONArray zb(String str) {
        try {
            Set<String> setZb = com.bytedance.sdk.component.adexpress.ycx.zb.zb.zb(str);
            if (setZb != null && setZb.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setZb.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.ycx.sya.zb zbVarYcx = com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx(it.next());
                    if (zbVarYcx != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", zbVarYcx.zb());
                        jSONObject.put("md5", zbVarYcx.sya());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "des5tBO1QMqQRg==", "XOs5pQKubMmUfsdRpRWz", 2210);
            com.bytedance.sdk.component.utils.htf.ycx("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }
}
