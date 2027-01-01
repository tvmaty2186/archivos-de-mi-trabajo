package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.dwi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tn {
    public static final String dj;
    protected static int ea;
    public static final String sya;
    public static final String zb;
    private int ac;
    private com.bytedance.sdk.openadsdk.core.model.ycx aeu;
    private boolean ag;
    private String aor;
    private int aq;
    private int av;
    private int bah;
    private pmi bba;
    private ry bh;
    private String bhi;
    private String bjp;
    private String bp;
    private boolean bxj;
    private int cd;
    private String cfr;
    private String ci;
    private String cu;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb dfk;
    private String doy;
    private String dqs;
    private com.bytedance.sdk.openadsdk.core.ry.fby.ycx du;
    private String duz;
    private int dw;
    private int dwi;
    private String eel;
    private uh eu;
    protected int fby;
    private int fdq;
    private wie fo;
    private boolean gjd;
    private com.bytedance.sdk.openadsdk.core.xkz.ycx gjv;
    private com.bytedance.sdk.openadsdk.core.ry.fby.ycx gmd;
    private ul gug;
    private String hpv;
    private int htf;
    private int hti;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private String f3if;
    private boolean ifb;
    private String iq;
    private boolean ixr;

    /* JADX INFO: renamed from: jp, reason: collision with root package name */
    private boolean f734jp;
    protected long jw;
    private int kdr;
    private String kfb;
    private int kgy;
    private xkz ko;
    private int ksy;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb kt;
    private String kyd;
    private boolean lbb;
    private String lw;
    private PAGBannerSize mm;
    private pmi mp;
    private rmf mqm;
    private JSONObject msc;
    private syc mu;
    private int mue;
    private boolean na;
    private int nc;
    private JSONObject nq;
    private av oq;
    private dv oty;
    private ycx pg;
    private int pks;
    private lud pmi;
    private boolean pu;
    private thx pvm;
    private boolean px;
    private int py;
    private bhi qh;
    private JSONObject qkm;
    private int qn;
    private int qt;
    private volatile boolean qu;
    private String rc;
    private int rg;
    private int rl;
    private String rmy;
    private boolean row;
    public long ry;
    private String rzo;
    private lt sg;
    private String sjd;
    private JSONObject sp;
    private JSONObject spv;
    private boolean te;
    private long tn;
    private int uci;
    private String uf;
    private String uh;
    private fby uhs;
    private String ui;
    private long ujb;
    private xz ulm;
    private String ur;
    private String uu;
    private Map<String, Object> vbt;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb vyl;
    private int wbt;
    private boolean wie;
    private String wnd;
    private int wr;
    private long wwx;
    private String xf;
    private int xym;
    private String xz;
    private int yi;
    private AdSlot yyc;
    private String yz;
    private int yzp;
    private hf zmn;
    private long dy = 0;
    protected boolean ycx = false;
    protected boolean lud = com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx;
    protected int lt = com.bytedance.sdk.openadsdk.oty.ycx.sya.zb;
    protected String ul = com.bytedance.sdk.openadsdk.oty.ycx.sya.sya;
    private int thx = 0;
    private boolean dv = false;
    private List<String> hf = new ArrayList();
    private int tru = -1;
    private HashMap<String, String> rmf = new HashMap<>();
    protected int jc = 0;
    private final List<pmi> oby = new ArrayList();
    private final List<String> nji = new ArrayList();
    private final List<FilterWord> dc = new ArrayList();
    private final dwi sz = dwi.sya();
    public boolean ok = false;
    private int zr = 0;
    private List<String> uz = new ArrayList();
    private List<String> lv = new ArrayList();
    private String giw = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private String tx = "";
    private int ufy = 0;
    private int nzi = 2;
    private int wk = -1;
    private int zk = 0;
    private int tpg = 0;
    private int liq = 1;
    private ea vy = new ea();
    private int yw = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int ff = 0;
    private int kh = 1;
    private int pyn = 0;
    private int skm = 0;
    private int hfd = 0;
    private int xh = 1;
    private int yl = 1;
    private float znc = 100.0f;
    private int pk = -1;
    private int gi = 2;
    private int rt = 1;
    private int ab = 0;
    private int eai = 1;
    private int gxx = -1;
    private long eh = -1;
    private int yfd = 0;
    private int hh = Integer.MIN_VALUE;
    private boolean rdj = false;
    private int cf = 0;
    private int an = -1;
    private int tz = -1;
    private long sl = -1;
    private int um = 50;
    private int iqv = -1;
    private final zb wqq = new zb();
    private boolean goq = false;
    private int ai = 0;
    private com.bytedance.sdk.openadsdk.oty.ycx.zb oi = null;
    protected int xkz = -1;
    protected int syc = -1;
    private int qq = 0;
    private float fh = -1.0f;

    static {
        CharSequence[] charSequenceArr = {"is", oby.rmf()};
        StringBuilder sb = new StringBuilder();
        sb.append(charSequenceArr[0]);
        sb.append((CharSequence) "_");
        sb.append(charSequenceArr[1]);
        zb = sb.toString();
        CharSequence[] charSequenceArr2 = {"is", oby.rmf(), "sample"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequenceArr2[0]);
        for (int i2 = 1; i2 < 3; i2++) {
            sb2.append((CharSequence) "_");
            sb2.append(charSequenceArr2[i2]);
        }
        sya = sb2.toString();
        CharSequence[] charSequenceArr3 = {oby.rmf(), "strategy"};
        StringBuilder sb3 = new StringBuilder();
        sb3.append(charSequenceArr3[0]);
        sb3.append((CharSequence) "_");
        sb3.append(charSequenceArr3[1]);
        dj = sb3.toString();
        ea = 330;
    }

    public tn() {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.model.ycx();
        this.aeu = ycxVar;
        ycxVar.ycx(this);
    }

    public static boolean dj(tn tnVar) {
        return (tnVar == null || tnVar.ci() == null || tnVar.ci().ycx() != 1) ? false : true;
    }

    private boolean htf(boolean z) {
        int i2 = this.qq;
        if (z) {
            return i2 == 1 || i2 == 3;
        }
        return i2 == 2 || i2 == 3;
    }

    private static double jw(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    private String oby(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.utils.dy.ycx(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOsjkBG9fcKpSdhTpxS5", 1675);
            com.bytedance.sdk.component.utils.htf.sya("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    private com.bytedance.sdk.openadsdk.core.ry.fby.ycx qv() {
        ycx ycxVarJp = jp();
        if (ycxVarJp == null) {
            return null;
        }
        return ycx.zb(ycxVarJp, String.valueOf(ksy()));
    }

    private com.bytedance.sdk.openadsdk.core.ry.fby.ycx ru() {
        xz xzVarNc = nc();
        if (xzVarNc == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.ry.fby.ycx().ycx(xzVarNc.ycx()).zb(xzVarNc.zb()).sya(xzVarNc.sya()).dj(xzVarNc.dj()).lud(ksy() + "_v3");
    }

    public static boolean ul(tn tnVar) {
        Object obj;
        if (tnVar == null) {
            return false;
        }
        try {
            Map<String, Object> mapAb = tnVar.ab();
            return (mapAb == null || (obj = mapAb.get(TTAdConstant.SDK_BIDDING_TYPE)) == null || 2 != Integer.parseInt(obj.toString())) ? false : true;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "Uv0OmQq5Z9OiQ9NZhR+n", 502);
            th.getMessage();
            return false;
        }
    }

    public static void zb(tn tnVar, JSONObject jSONObject) throws JSONException {
        lt ltVarZnc = tnVar.znc();
        if (ltVarZnc != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("app_name", ltVarZnc.zb());
            jSONObject2.put(CampaignEx.JSON_KEY_PACKAGE_NAME, ltVarZnc.sya());
            jSONObject2.put(DownloadModel.DOWNLOAD_URL, ltVarZnc.ycx());
            jSONObject2.put("score", ltVarZnc.dj());
            jSONObject2.put("comment_num", ltVarZnc.lud());
            jSONObject2.put(CampaignEx.JSON_KEY_APP_SIZE, ltVarZnc.lt());
            jSONObject2.put("app_category", ltVarZnc.ul());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject2);
        }
    }

    public Map<String, Object> ab() {
        return this.vbt;
    }

    public String ac() {
        JSONObject jSONObjectPu;
        String strOptString = this.wnd;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectPu = pu()) != null) {
            strOptString = jSONObjectPu.optString("req_id", "");
            rmy(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    public HashMap<String, String> ae() {
        return this.rmf;
    }

    public boolean aeu() {
        JSONArray jSONArrayOptJSONArray;
        List<Integer> listYcx;
        if (jp() != null && (listYcx = jp().ycx()) != null && listYcx.contains(57)) {
            return true;
        }
        JSONObject jSONObjectTe = te();
        if (jSONObjectTe != null && (jSONArrayOptJSONArray = jSONObjectTe.optJSONArray("tag_ids")) != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                if (jSONArrayOptJSONArray.optInt(i2) == 57) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean ag() {
        ycx ycxVar = this.pg;
        if (ycxVar != null) {
            return !TextUtils.isEmpty(ycxVar.ea());
        }
        int i2 = this.tpg;
        return i2 == 9 || i2 == 10 || i2 == 11;
    }

    public boolean ai() {
        return this.rdj;
    }

    public int an() {
        if (this.gxx < 0) {
            JSONObject jSONObjectPu = pu();
            if (jSONObjectPu != null) {
                this.gxx = jSONObjectPu.optInt("ad_slot_type", 0);
            } else {
                this.gxx = 0;
            }
        }
        return this.gxx;
    }

    public boolean aor() {
        return this.qu;
    }

    public int aq() {
        int i2;
        if (this.tpg == 11 && (i2 = this.nzi) == 2) {
            return i2;
        }
        int i3 = this.xym;
        if (i3 == 5 || i3 == 6 || i3 == 33) {
            return 1;
        }
        if (uhs()) {
            return 2;
        }
        return this.nzi;
    }

    public String av() {
        return this.eel;
    }

    public String bah() {
        if (!TextUtils.isEmpty(this.iq)) {
            return this.iq;
        }
        Context contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        int iLiq = liq();
        if (iLiq != 2 && iLiq != 3) {
            if (iLiq == 4) {
                return contextYcx != null ? com.bytedance.sdk.component.utils.wwx.ycx(contextYcx, "tt_video_download_apk") : this.iq;
            }
            if (iLiq != 8) {
                return this.iq;
            }
        }
        return contextYcx != null ? com.bytedance.sdk.component.utils.wwx.ycx(contextYcx, "tt_video_mobile_go_detail") : this.iq;
    }

    public String bba() {
        return this.bp;
    }

    public int bh() {
        return this.ufy;
    }

    public boolean bhi() {
        return this.na;
    }

    public int bjp() {
        return this.wk;
    }

    public boolean bp() {
        return an() == 1;
    }

    public int bxj() {
        return this.rg;
    }

    public com.bytedance.sdk.openadsdk.oty.ycx.zb ccj() {
        return this.oi;
    }

    public boolean cd() {
        return wnd() || this.pmi != null;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb cf() {
        return this.vyl;
    }

    public boolean cfr() {
        return an() == 8;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb ci() {
        return this.dfk;
    }

    public List<pmi> cu() {
        return this.oby;
    }

    public boolean cwg() {
        return this.lud;
    }

    public boolean dc() {
        return this.ixr;
    }

    public int dfk() {
        return this.py;
    }

    public int doy() {
        return this.cd;
    }

    public int dqs() {
        return this.rl;
    }

    public int du() {
        return this.qt;
    }

    public ul duz() {
        return this.gug;
    }

    public boolean dv() {
        return (TextUtils.isEmpty(wwx()) || TextUtils.isEmpty(tn())) ? false : true;
    }

    public String dw() {
        return this.f3if;
    }

    public com.bytedance.sdk.openadsdk.core.ry.fby.ycx dwi() {
        return this.gmd;
    }

    public String dy() {
        return this.kyd;
    }

    public void ea(int i2) {
        ycx(i2, -1);
    }

    public JSONObject eai() {
        return this.spv;
    }

    public boolean eel() {
        return this.uci == 1;
    }

    public int eh() {
        return this.dw;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tn.class == obj.getClass()) {
            tn tnVar = (tn) obj;
            if (this.giw.equals(tnVar.m336if()) && this.xf.equals(tnVar.pks())) {
                return true;
            }
        }
        return false;
    }

    public String etw() {
        return this.bhi;
    }

    public long eu() {
        return this.ry;
    }

    public String fby() {
        oty otyVarEa;
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = dj();
        if (ycxVarDj == null || (otyVarEa = ycxVarDj.ea()) == null) {
            return null;
        }
        return otyVarEa.ul();
    }

    public double fdq() {
        return jw(pu());
    }

    public int ff() {
        return this.ac;
    }

    public boolean fh() {
        return this.ycx;
    }

    public long fiz() {
        return this.jw;
    }

    public JSONObject fo() {
        JSONObject jSONObjectRy = ry(false);
        JSONObject jSONObjectUh = com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh(String.valueOf(ksy()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectRy);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectUh);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5swa5bcWBSdx3nx6uB1nk", 2127);
            com.bytedance.sdk.component.utils.htf.sya("MaterialMeta", "toJsonObjPlus", e.getMessage());
            return jSONObject;
        }
    }

    public int ghr() {
        return this.an;
    }

    public long gi() {
        return this.ujb;
    }

    public int giw() {
        return this.gi;
    }

    public boolean gjd() {
        return an() == 3 || an() == 4;
    }

    public boolean gjv() {
        if (this.oby.isEmpty()) {
            return false;
        }
        if (this.aq == 4 && this.oby.size() < 3) {
            return false;
        }
        Iterator<pmi> it = this.oby.iterator();
        while (it.hasNext()) {
            if (!it.next().lud()) {
                return false;
            }
        }
        return true;
    }

    public com.bytedance.sdk.component.jw.zb.ycx gmd() {
        com.bytedance.sdk.component.jw.zb.ycx ycxVar = new com.bytedance.sdk.component.jw.zb.ycx();
        ycxVar.zb(this.nc);
        ycxVar.zb(this.giw);
        ycxVar.sya(this.uu);
        ycxVar.ycx(pks());
        ycxVar.ycx(this.tpg);
        return ycxVar;
    }

    public void goq() {
        this.sz.lud();
        ul(false);
    }

    public JSONObject gug() {
        return this.qkm;
    }

    public int gxx() {
        return this.hti;
    }

    public fby hf() {
        return this.uhs;
    }

    public List<String> hfd() {
        return this.lv;
    }

    public int hh() {
        return this.eai;
    }

    public av hpv() {
        return this.oq;
    }

    public List<FilterWord> hti() {
        return this.dc;
    }

    public boolean hz() {
        return this.dv;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public String m336if() {
        return this.giw;
    }

    public void ifb(String str) {
        if (TextUtils.isEmpty(str)) {
            this.ul = com.bytedance.sdk.openadsdk.oty.ycx.sya.sya;
        } else {
            this.ul = str;
        }
    }

    public int iq() {
        return this.xym;
    }

    public boolean iqv() {
        return an() == 5;
    }

    public int ixr() {
        return this.wr;
    }

    public int jc() {
        return this.htf;
    }

    public int jdn() {
        return this.thx;
    }

    public long jf() {
        return this.wwx;
    }

    public int jl() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = dj();
        if (ycxVarDj != null && ycxVarDj.ea() != null) {
            return ycxVarDj.ea().jw();
        }
        if (qn() != null) {
            strValueOf = qn().getCodeId();
        } else {
            int iKsy = ksy();
            strValueOf = iKsy != 0 ? String.valueOf(iKsy) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.pmi.dj().htf(strValueOf);
        }
        return 5;
    }

    public ycx jp() {
        return this.pg;
    }

    public int jvd() {
        int i2 = this.xkz;
        return i2 >= 0 ? i2 : com.bytedance.sdk.openadsdk.core.pmi.dj().htf(String.valueOf(ksy()));
    }

    public int jxj() {
        int i2 = this.syc;
        return i2 >= 0 ? i2 : com.bytedance.sdk.openadsdk.core.pmi.dj().ea(String.valueOf(ksy()));
    }

    public JSONObject kdr() {
        return this.nq;
    }

    public boolean kfb() {
        return !wnd() && qkm() == 1;
    }

    public String kgy() {
        return this.doy;
    }

    public String kh() {
        return this.uf;
    }

    public String ko() {
        return this.uu;
    }

    public int ksy() {
        JSONObject jSONObjectPu = pu();
        if (jSONObjectPu != null) {
            return jSONObjectPu.optInt("rit", 0);
        }
        return 0;
    }

    public boolean kt() {
        return dfk() == 100 || this.xym == 20;
    }

    public syc kyd() {
        return this.mu;
    }

    public String lbb() {
        return this.dqs;
    }

    public int liq() {
        return this.yi;
    }

    public int lj() {
        return this.ai;
    }

    public hf ln() {
        return this.zmn;
    }

    public boolean lt() {
        hf hfVar;
        int iIq = iq();
        if (xym() && av.sya(this) && iIq != 43 && iIq != 44) {
            return false;
        }
        if (!xym() && aq(iIq) && (hfVar = this.zmn) != null && hfVar.ycx() == 1) {
            return false;
        }
        boolean z = (iIq == 33 || iIq == 5 || iIq == 6 || iIq == 19 || iIq == 12) ? false : true;
        if (wnd() || aq() == 2 || !z || !com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt.ycx(oby.sya(this.gxx))) {
            return aq() == 2 && z;
        }
        return true;
    }

    public void lud(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.yi = 4;
        this.giw = jSONObject.optString("id");
        this.bjp = jSONObject.optString("source");
        lt ltVar = new lt();
        this.sg = ltVar;
        ltVar.sya(jSONObject.optString("pkg_name"));
        this.sg.zb(jSONObject.optString("name"));
        this.sg.ycx(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    public int lv() {
        if (aeu()) {
            return 5;
        }
        return mu() ? 4 : 1;
    }

    public boolean lw() {
        return this.ok;
    }

    public int mm() {
        return this.yfd;
    }

    public boolean mmq() {
        hf hfVar = this.zmn;
        if (hfVar == null || hfVar.zb() != 1) {
            return false;
        }
        dv dvVar = this.oty;
        return dvVar == null || dvVar.ycx() <= 0;
    }

    public zb mnf() {
        return this.wqq;
    }

    public int mp() {
        if (this.iqv < 0) {
            try {
                JSONObject jSONObjectPu = pu();
                if (jSONObjectPu != null) {
                    this.iqv = jSONObjectPu.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.iqv = 0;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5sRGzefOPeNJJjQOnLU8=", 1079);
                this.iqv = 0;
            }
        }
        return this.iqv;
    }

    public boolean mqm() {
        return this.sz.ycx > 0;
    }

    public int msc() {
        return this.kdr;
    }

    public boolean mtm() {
        uh uhVar;
        AdSlot adSlot = this.yyc;
        if (adSlot == null || (uhVar = this.eu) == null) {
            return false;
        }
        return uhVar.ycx(!TextUtils.isEmpty(adSlot.getBidAdm()));
    }

    public boolean mu() {
        return this.yfd == 2;
    }

    public pmi mue() {
        return this.mp;
    }

    public wie na() {
        return this.fo;
    }

    public xz nc() {
        return this.ulm;
    }

    public long nf() {
        Map<String, Object> mapAb = ab();
        if (mapAb == null) {
            return 0L;
        }
        try {
            Object obj = mapAb.get("media_share_price");
            if (obj == null) {
                return 0L;
            }
            return Long.parseLong(obj.toString());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5uAa4YMazQtZPiSGyIVjr", 2905);
            return 0L;
        }
    }

    public int nfe() {
        return this.lt;
    }

    public boolean nji() {
        return this.lbb;
    }

    public List<String> nq() {
        return this.nji;
    }

    public String nzi() {
        return this.rzo;
    }

    @Nullable
    public lud oas() {
        return this.pmi;
    }

    public bhi oi() {
        return this.qh;
    }

    public boolean oiz() {
        return this.goq;
    }

    public void ok(String str) {
        if (TextUtils.isEmpty(str)) {
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar = this.dfk;
            str = (zbVar == null || TextUtils.isEmpty(zbVar.ok())) ? null : this.dfk.ok();
        }
        if (str != null) {
            try {
                if (str.contains("style_id")) {
                    this.bxj = true;
                    this.kyd = str;
                    this.doy = Uri.parse(str).getQueryParameters("style_id").get(0);
                    return;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "Tv4plBe5WtOZRtJ0iA==", 1120);
                com.bytedance.sdk.component.utils.htf.sya(th.getMessage(), new Object[0]);
                return;
            }
        }
        this.kyd = null;
        this.bxj = false;
    }

    public int om() {
        int i2 = this.tru;
        if (i2 >= 0) {
            return i2;
        }
        return um() ? 30 : 5;
    }

    public float oq() {
        if (this.znc <= 0.0f) {
            this.znc = 100.0f;
        }
        return (this.znc * 1000.0f) / 1000.0f;
    }

    public thx oty() {
        return this.pvm;
    }

    public int pg() {
        xkz xkzVar = this.ko;
        if (xkzVar == null) {
            return 0;
        }
        return xkzVar.ycx();
    }

    public boolean pj() {
        AdSlot adSlot = this.yyc;
        if (adSlot == null) {
            return false;
        }
        return htf(!TextUtils.isEmpty(adSlot.getBidAdm()));
    }

    public int pk() {
        return this.aq;
    }

    public String pks() {
        return this.xf;
    }

    public long pmi() {
        return this.sl;
    }

    public JSONObject pu() {
        if (this.sp == null) {
            try {
                if (!TextUtils.isEmpty(this.xf)) {
                    this.sp = new JSONObject(this.xf);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5sBuoQMmGRf1Ogx8=", 2426);
                com.bytedance.sdk.component.utils.htf.sya("MaterialMeta", e.getMessage());
            }
        }
        return this.sp;
    }

    public int pvm() {
        if (this.yl != 2) {
            this.yl = 1;
        }
        return this.yl;
    }

    public boolean px() {
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar = this.dfk;
        return zbVar == null || zbVar.uh() != 1;
    }

    public int py() {
        return this.yw;
    }

    public String pyn() {
        return this.duz;
    }

    public List<String> qgr() {
        return this.hf;
    }

    public boolean qh() {
        int i2 = this.xym;
        return (i2 == 2 || i2 == 1) && 3 == this.yi;
    }

    public int qkm() {
        return this.zk;
    }

    public boolean qlw() {
        dv dvVar = this.oty;
        return dvVar != null && dvVar.ycx() > 0;
    }

    public AdSlot qn() {
        return this.yyc;
    }

    public boolean qq() {
        return true;
    }

    public int qt() {
        JSONObject jSONObject;
        int i2 = this.hh;
        return (Integer.MIN_VALUE != i2 || (jSONObject = this.msc) == null) ? i2 : jSONObject.optInt("click_trigger_type", 0);
    }

    public int qu() {
        int i2 = this.pk;
        if (i2 >= 0) {
            return i2;
        }
        return 30;
    }

    @Nullable
    public dj qye() {
        dj djVarRy;
        lud ludVar = this.pmi;
        if (ludVar != null) {
            djVarRy = ludVar.zb();
        } else {
            com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar = this.gjv;
            djVarRy = ycxVar != null ? ycxVar.ry() : null;
        }
        if (djVarRy != null) {
            djVarRy.ycx(this);
        }
        return djVarRy;
    }

    public String rc() {
        return this.kfb;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb rdj() {
        return this.kt;
    }

    public com.bytedance.sdk.openadsdk.core.xkz.ycx rg() {
        return this.gjv;
    }

    public int rl() {
        return this.um;
    }

    public String rmf() {
        return this.aor;
    }

    public boolean rmy() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectTe = te();
        if (jSONObjectTe == null || (jSONArrayOptJSONArray = jSONObjectTe.optJSONArray("tag_ids")) == null) {
            return false;
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            if (jSONArrayOptJSONArray.optInt(i2) == 186) {
                return true;
            }
        }
        return false;
    }

    public int row() {
        return this.nc;
    }

    public boolean rt() {
        return this.te;
    }

    public JSONObject ry(boolean z) {
        try {
            String strYbg = ybg();
            if (TextUtils.isEmpty(strYbg)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put("raw_response_info", strYbg);
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strYbg).optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null && sya() >= 0 && sya() < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(sya());
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObjectOptJSONObject.get(next));
                    }
                }
                AdSlot adSlotQn = qn();
                if (adSlotQn != null) {
                    jSONObject.put("adslot", adSlotQn.toJsonObj());
                }
                if (!TextUtils.isEmpty(this.eel)) {
                    jSONObject.put("gdid_encrypted", this.eel);
                }
                jSONObject.put("hasReportShow", this.pu);
                jSONObject.put("isMrcReportFinish", this.qu);
                return jSONObject;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5uAaoaO2TRdlyjhs=", 2103);
            com.bytedance.sdk.component.utils.htf.ycx("MaterialMeta", "toJsonObj error", e);
            return null;
        }
    }

    public String rzo() {
        return this.iq;
    }

    public String sg() {
        return this.tx;
    }

    public boolean sim() {
        int i2 = this.rl;
        return i2 == 44 || i2 == 43;
    }

    public ry sjd() {
        return this.bh;
    }

    public List<String> skm() {
        return this.uz;
    }

    public long sl() {
        if (this.eh < 0) {
            JSONObject jSONObjectPu = pu();
            if (jSONObjectPu != null) {
                this.eh = jSONObjectPu.optLong("ad_id", 0L);
            } else {
                this.eh = 0L;
            }
        }
        return this.eh;
    }

    public String sp() {
        return this.bjp;
    }

    public String spv() {
        return this.ui;
    }

    public void sya(pmi pmiVar) {
        PAGBannerSize pAGBannerSizeVzs = vzs();
        if (pAGBannerSizeVzs != null && pAGBannerSizeVzs.getWidth() > 0 && pAGBannerSizeVzs.getHeight() > 0) {
            ycx(pmiVar, dc.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), pAGBannerSizeVzs.getWidth()), dc.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), pAGBannerSizeVzs.getHeight()));
        }
        this.oby.add(pmiVar);
    }

    public boolean syc() {
        return this.ifb;
    }

    public int sz() {
        try {
            JSONObject jSONObjectPu = pu();
            if (jSONObjectPu != null) {
                return jSONObjectPu.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5pwa/SsuL", 1021);
            return 0;
        }
    }

    @NonNull
    public List<tn> szb() {
        return this.aeu.lud();
    }

    public JSONObject te() {
        return this.msc;
    }

    public boolean thx() {
        return this.f734jp;
    }

    public String tn() {
        return this.yz;
    }

    public String tpg() {
        return this.ur;
    }

    public uh tru() {
        return this.eu;
    }

    public int tx() {
        return this.tpg;
    }

    public int tz() {
        return this.gxx;
    }

    public int uc() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = dj();
        if (ycxVarDj != null && ycxVarDj.ea() != null) {
            return ycxVarDj.ea().jw();
        }
        if (qn() != null) {
            strValueOf = qn().getCodeId();
        } else {
            int iKsy = ksy();
            strValueOf = iKsy != 0 ? String.valueOf(iKsy) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.pmi.dj().ok(strValueOf);
        }
        return 30;
    }

    public int uci() {
        return this.pks;
    }

    public boolean uf() {
        if (this.gxx <= 0) {
            this.gxx = an();
        }
        int i2 = this.gxx;
        return (i2 == 7 || i2 == 8) && !lud(this) && dqs() != 21 && this.ksy == 1;
    }

    public int ufy() {
        return this.liq;
    }

    public int uh() {
        return this.jc;
    }

    public boolean uhs() {
        return qn() != null && qn().getDurationSlotType() == 8 && mu();
    }

    public long ui() {
        ul ulVar = this.gug;
        if (ulVar == null) {
            return 0L;
        }
        return ulVar.sya();
    }

    public ea ujb() {
        return this.vy;
    }

    public int ulm() {
        return this.ab;
    }

    public boolean um() {
        return an() == 7;
    }

    public void ur(int i2) {
        if (i2 < 0 || i2 > 30) {
            i2 = 6;
        }
        this.lt = i2;
    }

    public boolean uu() {
        return this.pyn == 1;
    }

    public int uz() {
        ul ulVar = this.gug;
        if (ulVar == null) {
            return 2;
        }
        return ulVar.zb();
    }

    public float vb() {
        float f = this.fh;
        if (f > 0.0f) {
            return f;
        }
        xz xzVar = this.ulm;
        if (xzVar != null) {
            String strDj = xzVar.dj();
            if (TextUtils.isEmpty(strDj)) {
                strDj = com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx("adv3", this.ulm.ycx(), this.ulm.zb());
            }
            if (strDj != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strDj).optJSONObject(TtmlNode.TAG_BODY);
                    if (jSONObjectOptJSONObject != null) {
                        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ratio");
                        this.fh = fOptDouble;
                        return fOptDouble;
                    }
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5oROwX5SyS8NUgw==", 2865);
                }
            }
        }
        this.fh = 0.0f;
        return 0.0f;
    }

    public com.bytedance.sdk.component.adexpress.ycx.sya.dj vbt() {
        ycx ycxVarJp = jp();
        if (ycxVarJp == null) {
            return null;
        }
        return ycx.ycx(ycxVarJp, String.valueOf(ksy()));
    }

    public String vd() {
        return this.ul;
    }

    public int vsb() {
        return this.syc;
    }

    public boolean vy() {
        return this.fdq == 1;
    }

    public String vyl() {
        return this.ci;
    }

    public PAGBannerSize vzs() {
        return this.mm;
    }

    @Nullable
    public String wbt() {
        lt ltVarZnc = znc();
        if (ltVarZnc == null || TextUtils.isEmpty(ltVarZnc.ycx())) {
            return null;
        }
        return ltVarZnc.ycx();
    }

    public boolean wie() {
        return this.px;
    }

    public int wk() {
        return this.skm;
    }

    public boolean wnd() {
        int i2 = this.yfd;
        return (i2 == 1 || i2 == 3) && rg() != null;
    }

    public dwi wqq() {
        return this.sz;
    }

    public int wr() {
        return this.rt;
    }

    public int ww() {
        return this.fby;
    }

    public String wwx() {
        return this.rc;
    }

    public int xf() {
        return this.hfd;
    }

    public String xh() {
        return this.hpv;
    }

    public boolean xkz() {
        return this.wie;
    }

    public boolean xym() {
        return this.gjd;
    }

    public boolean xz() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectTe = te();
        if (jSONObjectTe != null && (jSONArrayOptJSONArray = jSONObjectTe.optJSONArray("tag_ids")) != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                if (jSONArrayOptJSONArray.optInt(i2) == 174) {
                    return true;
                }
            }
        }
        return false;
    }

    public String ybg() {
        return this.lw;
    }

    public void ycx(int i2, int i3) {
        this.rl = i2;
        this.xym = i2;
        if (this.yyc == null) {
            this.xym = 0;
            return;
        }
        if (i3 <= 0) {
            i3 = an();
        }
        if (this.yyc.getDurationSlotType() == 3 || i3 == 3) {
            this.xym = 14;
            return;
        }
        if (this.yyc.getDurationSlotType() != 7 && this.yyc.getDurationSlotType() != 8 && i3 != 7 && i3 != 8) {
            if (!this.gjd && av.zb(this)) {
                this.xym = 4;
                return;
            }
            if (this.rl == 4 && !av.zb(this)) {
                this.xym = 0;
            }
            int i4 = this.rl;
            if (i4 == 41) {
                this.xym = 41;
                return;
            }
            if (i2 >= 5) {
                this.xym = 0;
                return;
            }
            if (i4 == 2 && liq() != 3) {
                this.xym = 0;
                return;
            } else {
                if (i2 == 0 || (i2 == 1 && liq() != 3)) {
                    this.xym = 0;
                    return;
                }
                return;
            }
        }
        if (!this.gjd) {
            if (av.sya(this)) {
                this.xym = 12;
                return;
            } else if (av.zb(this)) {
                this.xym = 9;
                return;
            }
        }
        if (this.rl == 5 && !htf.dj(this)) {
            this.xym = 7;
        }
        if (this.rl == 6 && !htf.zb(this)) {
            this.xym = 7;
        }
        if (this.rl == 8 && dfk() != 100) {
            this.xym = 7;
        }
        if (this.rl == 19 && TextUtils.isEmpty(this.uf)) {
            this.xym = 7;
        }
        if (this.rl == 20 && TextUtils.isEmpty(this.uf)) {
            this.xym = 7;
        }
        if (this.rl == 38 && !htf.sya(this)) {
            this.xym = 7;
        }
        if (i2 < 5) {
            this.xym = 7;
        }
    }

    public void yfd() {
        this.qu = true;
    }

    public boolean yi() {
        return this.pu;
    }

    public String yl() {
        return this.uh;
    }

    public boolean yw() {
        return this.wbt == 1;
    }

    public pmi yyc() {
        return this.bba;
    }

    public int yz() {
        JSONObject jSONObject = this.qkm;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public void yzp(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.hf.add(str);
    }

    public rmf zg() {
        return this.mqm;
    }

    public int zk() {
        if (wnd()) {
            return 5;
        }
        if (oq() != 100.0f || aq() == 2) {
            return 0;
        }
        return this.ff;
    }

    public boolean zmn() {
        syc sycVar;
        return wnd() && !mqm() && (sycVar = this.mu) != null && sycVar.ycx() == 1;
    }

    public lt znc() {
        return this.sg;
    }

    public long zpw() {
        return this.tn;
    }

    public void zq() {
        if (!TextUtils.isEmpty(nzi())) {
            syc(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
        Map<String, Object> mapAb = ab();
        if (mapAb == null || !mapAb.containsKey("price")) {
            return;
        }
        mapAb.put("price", MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    public String zr() {
        JSONObject jSONObjectPu;
        if (this.cfr == null && (jSONObjectPu = pu()) != null) {
            this.cfr = jSONObjectPu.optString(BidResponsedEx.KEY_CID, "");
        }
        return this.cfr;
    }

    public int zs() {
        Map<String, Object> map = this.vbt;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "XOs5pge3S86ETt5TiyW5OF4=", 2724);
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private String dj;
        private String ea;
        private List<Integer> fby;
        private String jc;
        private String jw;
        private String lt;
        private String lud;
        private String ok;
        private String ry;
        private String sya;
        private String ul;
        private String xkz;
        private String ycx;
        private String zb;

        @NonNull
        public static com.bytedance.sdk.component.adexpress.ycx.sya.dj ycx(ycx ycxVar, String str) {
            return com.bytedance.sdk.component.adexpress.ycx.sya.dj.ycx().ycx(ycxVar.dj()).zb(ycxVar.lud()).sya(ycxVar.lt()).dj(ycxVar.ul()).lud(ycxVar.sya()).lt(str);
        }

        @NonNull
        public static com.bytedance.sdk.openadsdk.core.ry.fby.ycx zb(ycx ycxVar, String str) {
            return new com.bytedance.sdk.openadsdk.core.ry.fby.ycx().ycx(ycxVar.dj()).zb(ycxVar.xkz()).sya(ycxVar.ry()).dj(ycxVar.syc()).lud(str);
        }

        public String dj() {
            return this.ycx;
        }

        public String ea() {
            return this.jc;
        }

        public String fby() {
            return this.lud;
        }

        public String jc() {
            return this.ea;
        }

        public String jw() {
            return this.ul;
        }

        public String lt() {
            return this.sya;
        }

        public String lud() {
            return this.zb;
        }

        public boolean ok() {
            return !TextUtils.isEmpty(this.jc) && this.jc.equals("v3");
        }

        public String ry() {
            return this.ok;
        }

        public String sya() {
            return this.lt;
        }

        public String syc() {
            return this.xkz;
        }

        public String ul() {
            return this.dj;
        }

        public String xkz() {
            return this.ry;
        }

        public void dj(String str) {
            this.zb = str;
        }

        public void ea(String str) {
            this.ok = str;
        }

        public void fby(String str) {
            this.ul = str;
        }

        public void jc(String str) {
            this.jc = str;
        }

        public void jw(String str) {
            this.ea = str;
        }

        public void lt(String str) {
            this.dj = str;
        }

        public void lud(String str) {
            this.sya = str;
        }

        public void ry(String str) {
            this.xkz = str;
        }

        public void sya(String str) {
            this.ycx = str;
        }

        public void ul(String str) {
            this.lud = str;
        }

        public void ok(String str) {
            this.ry = str;
        }

        public String zb() {
            return this.jw;
        }

        public void zb(String str) {
            this.lt = str;
        }

        public List<Integer> ycx() {
            return this.fby;
        }

        public void ycx(List<Integer> list) {
            this.fby = list;
        }

        public void ycx(String str) {
            this.jw = str;
        }
    }

    public void av(int i2) {
        this.py = i2;
    }

    public void bba(int i2) {
        this.rg = i2;
    }

    public void bh(int i2) {
        this.an = i2;
    }

    public void bhi(int i2) {
        this.bah = i2;
    }

    public void dc(int i2) {
        this.pk = i2;
    }

    public void dqs(int i2) {
        this.fby = i2;
    }

    public void duz(int i2) {
        this.kdr = i2;
    }

    public void dwi(int i2) {
        this.yl = i2;
    }

    public void dy(int i2) {
        this.wk = i2;
    }

    public void giw(int i2) {
        this.syc = i2;
    }

    public void hf(int i2) {
        this.yw = i2;
    }

    public void hpv(int i2) {
        this.ai = i2;
    }

    public void iq(int i2) {
        this.qq = i2;
    }

    public void jc(String str) {
        this.aor = str;
    }

    public void kgy(int i2) {
        this.ac = i2;
    }

    public void nji(int i2) {
        this.pks = i2;
    }

    public void oty(int i2) {
        this.mue = i2;
    }

    public void pmi(int i2) {
        this.pyn = i2;
    }

    public void rl(int i2) {
        this.uci = i2;
    }

    public void rmf(int i2) {
        this.nc = i2;
    }

    public void sg(int i2) {
        this.thx = i2;
    }

    public void syc(int i2) {
        this.ufy = i2;
    }

    public void thx(int i2) {
        this.liq = i2;
    }

    public void tn(int i2) {
        this.kh = i2;
    }

    public void tru(int i2) {
        this.xh = i2;
    }

    public void uh(int i2) {
        this.hfd = i2;
    }

    public void wie(int i2) {
        this.nzi = i2;
    }

    public void wr(int i2) {
        this.xkz = i2;
    }

    public void wwx(int i2) {
        this.skm = i2;
    }

    public void xkz(int i2) {
        this.rl = i2;
    }

    public void xym(int i2) {
        this.dw = i2;
    }

    public void yi(int i2) {
        this.hti = i2;
    }

    public void av(String str) {
        this.cu = str;
    }

    public void bhi(String str) {
        this.f3if = str;
    }

    public void dwi(String str) {
        this.bhi = str;
    }

    public void dy(String str) {
        this.ci = str;
    }

    public void hf(String str) {
        this.uh = str;
    }

    public void jc(boolean z) {
        this.pu = z;
    }

    public void kgy(String str) {
        this.lw = str;
    }

    public void oty(String str) {
        this.uu = str;
    }

    public void pmi(String str) {
        this.ur = str;
    }

    public void rmf(String str) {
        this.kfb = str;
    }

    public void syc(String str) {
        this.rzo = str;
    }

    public void thx(String str) {
        this.ui = str;
    }

    public void tn(String str) {
        this.iq = str;
    }

    public void tru(String str) {
        this.xf = str;
    }

    public void uh(String str) {
        this.uf = str;
    }

    public void wie(String str) {
        this.bjp = str;
    }

    public void wwx(String str) {
        this.hpv = str;
    }

    public void xkz(String str) {
        this.sjd = str;
    }

    public void dy(boolean z) {
        this.ycx = z;
    }

    public void ea(boolean z) {
        this.gjd = z;
    }

    public void jc(int i2) {
        this.ksy = i2;
    }

    public void pmi(boolean z) {
        this.lud = z;
    }

    public void syc(boolean z) {
        this.rdj = z;
    }

    public void uh(boolean z) {
        this.dv = z;
    }

    public void wie(boolean z) {
        this.goq = z;
    }

    public void xkz(boolean z) {
        this.ok = z;
    }

    public void ea(String str) {
        this.bp = str;
    }

    public String ea() {
        return this.xz;
    }

    public int ur() {
        return this.zr;
    }

    public long jw() {
        return this.dy;
    }

    public void uz(int i2) {
        this.eai = i2;
    }

    public void jw(String str) {
        this.eel = str;
    }

    public void ui(int i2) {
        this.yfd = i2;
    }

    public void yzp(int i2) {
        this.qn = i2;
    }

    public void jw(boolean z) {
        this.ixr = z;
    }

    public com.bytedance.sdk.openadsdk.core.ry.fby.ycx yzp() {
        return this.du;
    }

    public void ifb(int i2) {
        this.aq = i2;
    }

    public void jw(int i2) {
        this.um = i2;
    }

    public boolean ifb() {
        return this.bxj;
    }

    public void lv(int i2) {
        this.wr = i2;
    }

    private static long fby(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public void fby(String str) {
        this.yz = str;
    }

    public void fby(int i2) {
        this.cf = i2;
    }

    public void htf(int i2) {
        this.tpg = i2;
    }

    public void dj(int i2) {
        this.htf = i2;
    }

    public void fby(boolean z) {
        this.lbb = z;
    }

    public void htf(String str) {
        this.duz = str;
    }

    public void zr(int i2) {
        this.cd = Math.max(0, i2);
    }

    public com.bytedance.sdk.openadsdk.core.model.ycx dj() {
        return this.aeu;
    }

    public void dv(int i2) {
        this.ff = i2;
    }

    public boolean htf() {
        return this.row;
    }

    public static int dj(String str) {
        return ycx(sya(str));
    }

    public void dv(String str) {
        this.giw = str;
    }

    public void dj(boolean z) {
        this.row = z;
    }

    public void dj(JSONObject jSONObject) {
        this.spv = jSONObject;
    }

    public void dj(long j) {
        this.ry = j;
    }

    public void sz(int i2) {
        this.tru = i2;
    }

    public void xz(int i2) {
        this.yi = i2;
    }

    public static boolean aq(int i2) {
        return i2 == 44 || i2 == 43 || i2 == 30 || i2 == 40 || i2 == 41 || i2 == 39;
    }

    public String xz(String str) {
        JSONObject jSONObjectPu = pu();
        return jSONObjectPu != null ? jSONObjectPu.optString("rit", str) : str;
    }

    public void rmy(int i2) {
        this.wbt = i2;
    }

    public void rmy(String str) {
        this.wnd = str;
    }

    public int oby() {
        return this.cf;
    }

    public void mp(int i2) {
        this.qt = i2;
    }

    public void oby(int i2) {
        this.zk = i2;
    }

    public void uf(int i2) {
        this.ab = i2;
    }

    public int ul() {
        return this.dwi;
    }

    public void ul(int i2) {
        this.jc = i2;
    }

    public void ul(String str) {
        this.rc = str;
    }

    public void sya(int i2) {
        this.av = i2;
    }

    public void ul(boolean z) {
        this.na = z;
    }

    public static boolean sya(tn tnVar) {
        return (tnVar == null || tnVar.ci() == null || tnVar.ci().dj() != 7 || av.zb(tnVar)) ? false : true;
    }

    public void ul(JSONObject jSONObject) {
        this.wqq.ycx(jSONObject);
    }

    public static JSONObject sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "WPwolBe5TN+UWNZ0ghevAmjBA7oBtmzElA==", 435);
            com.bytedance.sdk.component.utils.htf.sya("MaterialMeta", e.getMessage());
            return null;
        }
    }

    public void ul(long j) {
        this.tn = j;
    }

    public void sya(boolean z) {
        this.px = z;
    }

    public int sya() {
        return this.yzp;
    }

    public static boolean lud(tn tnVar) {
        if (tnVar == null) {
            return false;
        }
        int iPk = tnVar.pk();
        return tnVar.wnd() || iPk == 5 || iPk == 15 || iPk == 50;
    }

    public void sya(long j) {
        this.ujb = j;
    }

    public void sya(JSONObject jSONObject) {
        this.nq = jSONObject;
    }

    public void aeu(int i2) {
        this.fdq = i2;
    }

    public void lud(String str) {
        this.xz = str;
    }

    public void sya(com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar) {
        this.vyl = zbVar;
    }

    public void aeu(String str) {
        this.dqs = str;
    }

    public void lud(int i2) {
        this.kgy = i2;
    }

    public void lud(boolean z) {
        this.f734jp = z;
    }

    public String lud() {
        int iTz = tz();
        if (iTz == 1) {
            return "banner_ad";
        }
        if (iTz == 3) {
            return "open_ad";
        }
        if (iTz == 5) {
            return "embeded_ad";
        }
        if (iTz == 7) {
            return "rewarded_video";
        }
        if (iTz != 8) {
            return "unknown";
        }
        return "fullscreen_interstitial_ad";
    }

    public void lud(long j) {
        this.jw = j;
    }

    public void zb(int i2) {
        this.dwi = i2;
    }

    public static boolean zb(tn tnVar) {
        return (ycx(tnVar) || sya(tnVar)) ? false : true;
    }

    public static double zb(String str) {
        return jw(sya(str));
    }

    public static String zb(Context context, tn tnVar) {
        if (context != null && tnVar != null) {
            try {
                if (tnVar.liq() != 8) {
                    if (tnVar.hf().ycx()) {
                    }
                }
                String strYcx = com.bytedance.sdk.openadsdk.core.ycx.ycx.ycx(context);
                if (TextUtils.isEmpty(strYcx)) {
                    return null;
                }
                return strYcx;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "Uv0MlhePfNeQRcVJ", 482);
                com.bytedance.sdk.component.utils.htf.sya("MaterialMeta", th.getMessage());
            }
        }
        return null;
    }

    public void zb(boolean z) {
        this.ifb = z;
    }

    public String ok() {
        return this.rmy;
    }

    public void zb(long j) {
        this.sl = j;
    }

    public void ok(int i2) {
        this.zr = i2;
    }

    public void zb(com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVar) {
        this.gmd = ycxVar;
        com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(ycxVar, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public void ok(boolean z) {
        this.te = z;
    }

    public void zb(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.gi = 2;
        } else {
            this.gi = (int) d;
        }
    }

    public void zb(JSONObject jSONObject) {
        this.msc = jSONObject;
    }

    public void zb(pmi pmiVar) {
        this.mp = pmiVar;
    }

    public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar) {
        this.kt = zbVar;
    }

    public int zb() {
        ul ulVarDuz = duz();
        if (ulVarDuz != null) {
            return ulVarDuz.ycx();
        }
        return -1;
    }

    public static com.bytedance.sdk.openadsdk.core.syc.ycx.zb lt(tn tnVar) {
        String strZb;
        String strSya;
        int i2;
        tnVar.uf(0);
        int iAn = tnVar.an();
        int i3 = 4;
        if (iAn == 3 || iAn == 4) {
            strZb = CacheDirFactory.getICacheDir().zb();
        } else if (iAn == 7) {
            strZb = CacheDirFactory.getICacheDir().ycx();
            i3 = 1;
        } else {
            if (iAn != 8) {
                strSya = CacheDirFactory.getICacheDir().sya();
                i2 = 3;
            } else {
                strZb = CacheDirFactory.getICacheDir().ycx();
                i3 = 2;
            }
            com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.core.syc.ycx.zb(strSya, tnVar.rdj(), tnVar.cf(), tnVar.ulm(), tnVar.msc(), i2, tnVar.an());
            zbVar.ycx(com.bytedance.sdk.openadsdk.dv.lud.ycx("video_error_conf", 0));
            zbVar.sya(com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb(zbVar.dy()));
            return zbVar;
        }
        strSya = strZb;
        i2 = i3;
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVar2 = new com.bytedance.sdk.openadsdk.core.syc.ycx.zb(strSya, tnVar.rdj(), tnVar.cf(), tnVar.ulm(), tnVar.msc(), i2, tnVar.an());
        zbVar2.ycx(com.bytedance.sdk.openadsdk.dv.lud.ycx("video_error_conf", 0));
        zbVar2.sya(com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb(zbVar2.dy()));
        return zbVar2;
    }

    public void lt(String str) {
        this.rmy = str;
    }

    public void lt(int i2) {
        this.tz = i2;
    }

    public void lt(boolean z) {
        this.ag = z;
    }

    public void lt(JSONObject jSONObject) {
        this.qkm = jSONObject;
    }

    public void lt(long j) {
        this.wwx = j;
    }

    public void ry(int i2) {
        this.xym = i2;
    }

    public void ry(String str) {
        this.tx = str;
    }

    public int ry() {
        return this.kgy;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (ycxVar != null) {
            this.aeu = ycxVar;
        }
    }

    public void ycx(int i2) {
        this.yzp = i2;
    }

    public void ycx(long j) {
        this.dy = j;
    }

    public static boolean ycx(tn tnVar, boolean z, boolean z2, boolean z3, boolean z4) {
        if (ycx(tnVar) || z4 || tnVar == null || tnVar.ci() == null || TextUtils.isEmpty(tnVar.ci().ok())) {
            return false;
        }
        if (sya(tnVar)) {
            return z3;
        }
        return (tnVar.ci() == null || tnVar.ci().ycx() != 1) ? z : z2;
    }

    public static boolean ycx(tn tnVar) {
        return (tnVar == null || tnVar.ci() == null || tnVar.ci().dj() != 1) ? false : true;
    }

    public static long ycx(String str) {
        return fby(sya(str));
    }

    public static int ycx(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static String ycx(Context context, tn tnVar) {
        if (context == null || tnVar == null || !((tnVar.an() == 8 || tnVar.an() == 7) && tnVar.kt())) {
            return null;
        }
        String strZb = zb(context, tnVar);
        if (TextUtils.isEmpty(strZb) || com.bytedance.sdk.openadsdk.core.ycx.ycx.ycx() != 1) {
            return null;
        }
        return strZb;
    }

    public void ycx(boolean z) {
        this.wie = z;
    }

    public void ycx(fby fbyVar) {
        this.uhs = fbyVar;
    }

    public void ycx(thx thxVar) {
        this.pvm = thxVar;
    }

    public void ycx(uh uhVar) {
        this.eu = uhVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVar) {
        this.du = ycxVar;
        com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(ycxVar, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public void ycx(ul ulVar) {
        this.gug = ulVar;
    }

    public void ycx(av avVar) {
        this.oq = avVar;
    }

    public dv ycx() {
        return this.oty;
    }

    public void ycx(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.rt = 1;
        } else {
            this.rt = (int) d;
        }
    }

    public void ycx(ea eaVar) {
        this.vy = eaVar;
    }

    public void ycx(AdSlot adSlot) {
        this.yyc = adSlot;
    }

    public void ycx(ycx ycxVar) {
        this.pg = ycxVar;
        com.bytedance.sdk.component.adexpress.ycx.sya.dj djVarVbt = vbt();
        if (djVarVbt != null && !ag()) {
            com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx(djVarVbt);
        }
        if (ycxVar == null || TextUtils.isEmpty(ycxVar.ry())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(qv(), "ad");
    }

    public void ycx(xz xzVar) {
        this.ulm = xzVar;
        if (xzVar == null || TextUtils.isEmpty(xzVar.sya())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(ru(), "adv3");
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar) {
        this.dfk = zbVar;
    }

    public void ycx(xkz xkzVar) {
        this.ko = xkzVar;
    }

    public void ycx(pmi pmiVar) {
        ycx(pmiVar, ea);
        String strOby = oby(pmiVar.ycx());
        if (!TextUtils.isEmpty(strOby)) {
            pmiVar.zb(strOby);
        }
        this.bba = pmiVar;
    }

    private void ycx(pmi pmiVar, int i2) {
        if (pmiVar != null) {
            try {
                if (TextUtils.isEmpty(pmiVar.ycx())) {
                    return;
                }
                if (pmiVar.zb() == 0 && pmiVar.sya() == 0) {
                    pmiVar.ycx(i2);
                    pmiVar.zb(i2);
                    return;
                }
                if (pmiVar.zb() == 0) {
                    if (pmiVar.sya() > i2) {
                        pmiVar.zb(i2);
                        pmiVar.ycx(i2);
                        return;
                    } else {
                        pmiVar.ycx(pmiVar.sya());
                        return;
                    }
                }
                if (pmiVar.sya() == 0) {
                    if (pmiVar.zb() > i2) {
                        pmiVar.zb(i2);
                        pmiVar.ycx(i2);
                        return;
                    } else {
                        pmiVar.zb(pmiVar.zb());
                        return;
                    }
                }
                if (pmiVar.zb() > pmiVar.sya()) {
                    if (pmiVar.zb() > i2) {
                        pmiVar.zb((int) (i2 / (pmiVar.zb() / pmiVar.sya())));
                        pmiVar.ycx(i2);
                        return;
                    }
                    return;
                }
                if (pmiVar.sya() > i2) {
                    pmiVar.ycx((int) (i2 * (pmiVar.zb() / pmiVar.sya())));
                    pmiVar.zb(i2);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "WOYsmwS5QMSPRORUlhQ=", 1724);
            }
        }
    }

    private void ycx(pmi pmiVar, int i2, int i3) {
        try {
            if (pmiVar.sya() >= i3) {
                pmiVar.ycx((int) ((pmiVar.zb() / pmiVar.sya()) * i3));
                pmiVar.zb(i3);
            } else if (pmiVar.zb() >= i2) {
                pmiVar.ycx((int) ((i2 / i3) * pmiVar.sya()));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "du85kBG1aMutT8Nc", "WOYsmwS5QMqBTdJuhQul", 1741);
        }
    }

    public void ycx(lt ltVar) {
        this.sg = ltVar;
    }

    public void ycx(ry ryVar) {
        this.bh = ryVar;
    }

    public void ycx(FilterWord filterWord) {
        this.dc.add(filterWord);
    }

    public void ycx(Map<String, Object> map) {
        this.vbt = map;
    }

    public void ycx(float f) {
        this.znc = f;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar) {
        this.gjv = ycxVar;
    }

    public void ycx(wie wieVar) {
        this.fo = wieVar;
    }

    public void ycx(syc sycVar) {
        this.mu = sycVar;
    }

    public void ycx(bhi bhiVar) {
        this.qh = bhiVar;
    }

    public void ycx(PAGBannerSize pAGBannerSize) {
        this.mm = pAGBannerSize;
    }

    public void ycx(hf hfVar) {
        this.zmn = hfVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.oty.ycx.zb zbVar) {
        this.oi = zbVar;
    }

    public void ycx(rmf rmfVar) {
        this.mqm = rmfVar;
    }

    public void ycx(lud ludVar) {
        this.pmi = ludVar;
    }

    public void ycx(dv dvVar) {
        this.oty = dvVar;
    }

    public void ycx(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.rmf = map;
    }

    public static void ycx(tn tnVar, JSONObject jSONObject) throws JSONException {
        List<pmi> listCu = tnVar.cu();
        if (listCu != null) {
            JSONArray jSONArray = new JSONArray();
            for (pmi pmiVar : listCu) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", pmiVar.ycx());
                jSONObject2.put(TJAdUnitConstants.String.HEIGHT, pmiVar.sya());
                jSONObject2.put(TJAdUnitConstants.String.WIDTH, pmiVar.zb());
                jSONObject2.put("image_preview", pmiVar.lt());
                jSONObject2.put("image_key", pmiVar.ul());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("image", jSONArray);
        }
    }
}
