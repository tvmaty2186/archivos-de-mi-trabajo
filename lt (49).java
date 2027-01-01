package com.bytedance.sdk.component.adexpress.dynamic.dj;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.util.TTConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private String aeu;
    private double ag;
    private int aq;
    private double av;
    private String bah;
    private int bba;
    private int bh;
    private double bhi;
    private String bjp;
    private JSONObject ci;
    private boolean cu;
    private int dc;
    private boolean dfk;
    private float dj;
    private boolean dqs;
    private boolean duz;
    private String dv;
    private int dwi;
    private String dy;
    private double ea;
    private float fby;
    private String ff;
    private int giw;
    private int hf;
    private int hfd;
    private JSONObject hpv;
    private String htf;
    private boolean ifb;
    private int iq;
    private float jc;

    /* JADX INFO: renamed from: jp, reason: collision with root package name */
    private boolean f733jp;
    private float jw;
    private String kgy;
    private String kh;
    private boolean kt;
    private int liq;
    private float lt;
    private boolean lud;
    private boolean lv;
    private String mp;
    private boolean mue;
    private int nc;
    private int nji;
    private String nq;
    private int nzi;
    private int oby;
    private double ok;
    private boolean oty;
    private boolean pg;
    private String pmi;
    private int py;
    private int pyn;
    private int qn;
    private JSONObject qt;
    private int rl;
    private String rmf;
    private String rmy;
    private int row;
    private String ry;
    private String rzo;
    private int sg;
    private int skm;
    private int sp;
    private String spv;
    private float sya;
    private String syc;
    private double sz;
    private JSONObject te;
    private String thx;
    private String tn;
    private int tpg;
    private int tru;
    private int tx;
    private boolean uf;
    private int ufy;
    private String uh;
    private String ui;
    private int ujb;
    private float ul;
    private int ur;
    private String uu;
    private boolean uz;
    private String vbt;
    private int vy;
    private boolean vyl;
    private String wie;
    private List<ycx> wk;
    private int wr;
    private String wwx;
    private boolean xf;
    private long xh = -1;
    private String xkz;
    private boolean xym;
    private String xz;
    private float ycx;
    private int yi;
    private int yw;
    private int yyc;
    private int yzp;
    private float zb;
    private int zk;
    private boolean zr;

    private void tru(String str) {
        this.bah = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void ycx(lt ltVar, JSONObject jSONObject) {
        if (ltVar == null || jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            byte b = -1;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        b = 0;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        b = 1;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        b = 2;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        b = 3;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        b = 4;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        b = 5;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        b = 6;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        b = 7;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        b = 8;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        b = 9;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        b = 10;
                    }
                    break;
                case -1224696685:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        b = 11;
                    }
                    break;
                case -1221029593:
                    if (next.equals(TJAdUnitConstants.String.HEIGHT)) {
                        b = 12;
                    }
                    break;
                case -1065511464:
                    if (next.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        b = 13;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        b = 14;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        b = 15;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        b = 16;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        b = 17;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        b = 18;
                    }
                    break;
                case -962590849:
                    if (next.equals("direction")) {
                        b = 19;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        b = 20;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        b = 21;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        b = 22;
                    }
                    break;
                case -734428249:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        b = 23;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        b = 24;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        b = 25;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        b = 26;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        b = 27;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        b = 28;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        b = 29;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        b = 30;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        b = 31;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        b = 32;
                    }
                    break;
                case 115029:
                    if (next.equals("top")) {
                        b = 33;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        b = 34;
                    }
                    break;
                case 3317767:
                    if (next.equals(TtmlNode.LEFT)) {
                        b = 35;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        b = 36;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        b = 37;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        b = 38;
                    }
                    break;
                case 94842723:
                    if (next.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        b = 39;
                    }
                    break;
                case 108511772:
                    if (next.equals(TtmlNode.RIGHT)) {
                        b = 40;
                    }
                    break;
                case 113126854:
                    if (next.equals(TJAdUnitConstants.String.WIDTH)) {
                        b = 41;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        b = 42;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        b = 43;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        b = 44;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        b = 45;
                    }
                    break;
                case 365601008:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        b = 46;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        b = 47;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        b = 48;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        b = 49;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        b = 50;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        b = 51;
                    }
                    break;
                case 747804969:
                    if (next.equals(RequestParameters.POSITION)) {
                        b = 52;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        b = 53;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        b = 54;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        b = 55;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        b = 56;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        b = 57;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        b = 58;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        b = 59;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        b = 60;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        b = 61;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        b = 62;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        b = Utf8.REPLACEMENT_BYTE;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        b = 64;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        b = 65;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        b = 66;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    ltVar.sya(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    ltVar.syc(jSONObject.optString(next));
                    break;
                case 2:
                    ltVar.hf(jSONObject.optString(next));
                    break;
                case 3:
                    ltVar.ul(jSONObject.optString(next));
                    break;
                case 4:
                    ltVar.jw(jSONObject.optInt(next));
                    break;
                case 5:
                    ltVar.pmi(jSONObject.optBoolean(next));
                    break;
                case 6:
                    ltVar.lt(jSONObject.optBoolean(next));
                    break;
                case 7:
                    ltVar.ry(jSONObject.optString(next));
                    break;
                case 8:
                    ltVar.lt((float) jSONObject.optDouble(next));
                    break;
                case 9:
                    ltVar.zb(jSONObject.optString(next));
                    break;
                case 10:
                    ltVar.tn(jSONObject.optInt(next));
                    break;
                case 11:
                    ltVar.sya(jSONObject.optString(next));
                    break;
                case 12:
                    ltVar.sya((float) jSONObject.optDouble(next));
                    break;
                case 13:
                    ltVar.dj(jSONObject.optString(next));
                    break;
                case 14:
                    ltVar.thx(jSONObject.optString(next));
                    break;
                case 15:
                    ltVar.zb(jSONObject.optBoolean(next));
                    break;
                case 16:
                    ltVar.jc(jSONObject.optInt(next));
                    break;
                case 17:
                    ltVar.jc(jSONObject.optBoolean(next));
                    break;
                case 18:
                    ltVar.ycx(jSONObject.optLong(next));
                    break;
                case 19:
                    ltVar.wwx(jSONObject.optString(next));
                    break;
                case 20:
                    ltVar.wie(jSONObject.optInt(next));
                    break;
                case 21:
                    ltVar.oty(jSONObject.optInt(next));
                    break;
                case 22:
                    ltVar.jw(jSONObject.optBoolean(next));
                    break;
                case 23:
                    ltVar.syc(jSONObject.optInt(next));
                    break;
                case 24:
                    ltVar.dv(jSONObject.optInt(next));
                    break;
                case 25:
                    ltVar.zb(jSONObject.optDouble(next));
                    break;
                case 26:
                    ltVar.lt(jSONObject.optDouble(next));
                    break;
                case 27:
                    ltVar.uh(jSONObject.optInt(next));
                    break;
                case 28:
                    ltVar.fby(jSONObject.optBoolean(next));
                    break;
                case 29:
                    ltVar.ea(jSONObject.optInt(next));
                    break;
                case 30:
                    ltVar.lt(jSONObject.optString(next));
                    break;
                case 31:
                    ltVar.ul(jSONObject.optBoolean(next));
                    break;
                case 32:
                    ltVar.ea(jSONObject.optString(next));
                    break;
                case 33:
                    ltVar.wwx(jSONObject.optInt(next));
                    break;
                case 34:
                    ltVar.htf(jSONObject.optString(next));
                    break;
                case 35:
                    ltVar.htf(jSONObject.optInt(next));
                    break;
                case 36:
                    ltVar.ycx(jSONObject.optBoolean(next));
                    break;
                case 37:
                    ltVar.fby((float) jSONObject.optDouble(next));
                    break;
                case 38:
                    ltVar.uh(jSONObject.optString(next));
                    break;
                case 39:
                    ltVar.lud(jSONObject.optString(next));
                    break;
                case 40:
                    ltVar.thx(jSONObject.optInt(next));
                    break;
                case 41:
                    ltVar.dj((float) jSONObject.optDouble(next));
                    break;
                case 42:
                    ltVar.sya(jSONObject.optDouble(next));
                    break;
                case 43:
                    ltVar.lud((float) jSONObject.optDouble(next));
                    break;
                case 44:
                    ltVar.ea(jSONObject.optBoolean(next));
                    break;
                case 45:
                    ltVar.xkz(jSONObject.optBoolean(next));
                    break;
                case 46:
                    ltVar.jw((float) jSONObject.optDouble(next));
                    break;
                case 47:
                    ltVar.pmi(jSONObject.optString(next));
                    break;
                case 48:
                    ltVar.av(jSONObject.optInt(next));
                    break;
                case 49:
                    ltVar.ul((float) jSONObject.optDouble(next));
                    break;
                case 50:
                    ltVar.fby(jSONObject.optString(next));
                    break;
                case 51:
                    ltVar.jw(jSONObject.optString(next));
                    break;
                case 52:
                    ltVar.dy(jSONObject.optInt(next));
                    break;
                case 53:
                    ltVar.lud(jSONObject.optBoolean(next));
                    break;
                case 54:
                    ltVar.ry(jSONObject.optInt(next));
                    break;
                case 55:
                    ltVar.wie(jSONObject.optString(next));
                    break;
                case 56:
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        ltVar.ul(jSONObjectOptJSONObject.optInt("translateY", 0));
                        ltVar.fby(jSONObjectOptJSONObject.optInt("translateX", 0));
                        ltVar.dj(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
                        ltVar.lud(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
                    }
                    break;
                case 57:
                    ltVar.dj(jSONObject.optBoolean(next));
                    break;
                case 58:
                    ltVar.ok(jSONObject.optString(next));
                    break;
                case 59:
                    ltVar.xkz(jSONObject.optString(next));
                    break;
                case 60:
                    ltVar.ycx((float) jSONObject.optDouble(next));
                    break;
                case 61:
                    ltVar.dy(jSONObject.optString(next));
                    break;
                case 62:
                    ltVar.jc(jSONObject.optString(next));
                    break;
                case 63:
                    ltVar.pmi(jSONObject.optInt(next));
                    break;
                case 64:
                    ltVar.zb((float) jSONObject.optDouble(next));
                    break;
                case 65:
                    ltVar.ok(jSONObject.optInt(next));
                    break;
                case 66:
                    ltVar.xkz(jSONObject.optInt(next));
                    break;
            }
        }
    }

    public boolean aeu() {
        return this.oty;
    }

    public int ag() {
        return this.nzi;
    }

    public boolean aq() {
        return this.dqs;
    }

    public String av() {
        return this.tn;
    }

    public int bba() {
        return this.dc;
    }

    public int bh() {
        return this.iq;
    }

    public String bhi() {
        return this.wwx;
    }

    public int bjp() {
        return this.ur;
    }

    public int ci() {
        return this.zk;
    }

    public JSONObject cu() {
        return this.te;
    }

    public String dc() {
        return this.kgy;
    }

    public boolean dfk() {
        return this.cu;
    }

    public int dj() {
        return this.vy;
    }

    public boolean dqs() {
        return this.duz;
    }

    public boolean duz() {
        return this.xym;
    }

    public String dv() {
        return this.pmi;
    }

    public String dwi() {
        return this.aeu;
    }

    public float dy() {
        return this.fby;
    }

    public float ea() {
        return this.ycx;
    }

    public double fby() {
        return this.ag;
    }

    public boolean ff() {
        return this.kt;
    }

    public String giw() {
        return this.ui;
    }

    public String hf() {
        return this.uh;
    }

    public void hfd() {
        ycx(this, this.te);
    }

    public String hpv() {
        return this.mp;
    }

    public double htf() {
        return this.ok;
    }

    public double ifb() {
        return this.av;
    }

    public boolean iq() {
        return this.uf;
    }

    public String jc() {
        return this.rzo;
    }

    public boolean jp() {
        return this.mue;
    }

    public int jw() {
        return this.sp;
    }

    public double kgy() {
        return this.bhi;
    }

    public boolean kh() {
        return this.f733jp;
    }

    public int kt() {
        return this.skm;
    }

    public boolean liq() {
        return this.dfk;
    }

    public JSONObject lt() {
        return this.ci;
    }

    public int lud() {
        return this.yw;
    }

    public boolean lv() {
        return this.zr;
    }

    public double mp() {
        return this.sz;
    }

    public String mue() {
        return this.vbt;
    }

    public int nc() {
        return this.yyc;
    }

    public String nji() {
        return this.rmy;
    }

    public String nq() {
        return this.spv;
    }

    public int nzi() {
        return this.aq;
    }

    public String oby() {
        return this.xz;
    }

    public float ok() {
        return this.zb;
    }

    public String oty() {
        return this.bah;
    }

    public int pg() {
        List<ycx> list = this.wk;
        if (list == null) {
            return 0;
        }
        for (ycx ycxVar : list) {
            if ("translate".equals(ycxVar.jw()) && ycxVar.ul() < 0) {
                return -ycxVar.ul();
            }
        }
        return 0;
    }

    public float pmi() {
        return this.jc;
    }

    public String py() {
        return this.kh;
    }

    public String pyn() {
        return this.nq;
    }

    public int qn() {
        return this.ufy;
    }

    public boolean qt() {
        return this.pg;
    }

    public int rl() {
        return this.oby;
    }

    public String rmf() {
        return this.dv;
    }

    public int rmy() {
        return this.tru;
    }

    public int row() {
        return this.hfd;
    }

    public boolean ry() {
        return this.lud;
    }

    public JSONObject sg() {
        return this.hpv;
    }

    public void skm() {
        ycx(this, this.qt);
    }

    public int sp() {
        return this.ujb;
    }

    public long spv() {
        return this.xh;
    }

    public int sya() {
        return this.liq;
    }

    public float syc() {
        return this.ul;
    }

    public boolean sz() {
        return this.ifb;
    }

    public String te() {
        return this.ff;
    }

    public String thx() {
        return this.syc;
    }

    public String tn() {
        return this.wie;
    }

    public int tpg() {
        return this.qn;
    }

    public int tx() {
        return this.sg;
    }

    public int uf() {
        return this.yi;
    }

    public int ufy() {
        return this.bh;
    }

    public double uh() {
        return this.ea;
    }

    public int ui() {
        return this.bba;
    }

    public int ujb() {
        return this.tx;
    }

    public int ul() {
        return this.nc;
    }

    public boolean ur() {
        return this.uz;
    }

    public int uu() {
        return this.wr;
    }

    public int uz() {
        return this.rl;
    }

    public List<ycx> vbt() {
        return this.wk;
    }

    public int vy() {
        return this.py;
    }

    public int vyl() {
        return this.pyn;
    }

    public float wie() {
        return this.jw;
    }

    public String wk() {
        return this.bjp;
    }

    public boolean wr() {
        return this.lv;
    }

    public String wwx() {
        return this.dy;
    }

    public int xf() {
        return this.giw;
    }

    public float xkz() {
        return this.lt;
    }

    public int xym() {
        return this.dwi;
    }

    public int xz() {
        return this.hf;
    }

    public int yi() {
        return this.yzp;
    }

    public boolean yw() {
        return this.vyl;
    }

    public int yyc() {
        return this.row;
    }

    public String yzp() {
        return this.rmf;
    }

    public int zb() {
        return this.tpg;
    }

    public String zk() {
        return this.uu;
    }

    public int zr() {
        return this.nji;
    }

    public void aeu(int i2) {
        this.zk = i2;
    }

    public void av(int i2) {
        this.nzi = i2;
    }

    public void bhi(int i2) {
        this.hfd = i2;
    }

    public void dj(int i2) {
        this.yw = i2;
    }

    public void dv(int i2) {
        this.tx = i2;
    }

    public void dy(String str) {
        this.xz = str;
    }

    public void ea(String str) {
        this.wwx = str;
    }

    public void fby(float f) {
        this.jw = f;
    }

    public void hf(int i2) {
        this.pyn = i2;
    }

    public void htf(String str) {
        this.ui = str;
    }

    public void ifb(int i2) {
        this.row = i2;
    }

    public void jc(String str) {
        this.thx = str;
    }

    public void jw(float f) {
        this.jc = f;
    }

    public void kgy(int i2) {
        this.py = i2;
    }

    public void lt(int i2) {
        this.sp = i2;
    }

    public void lud(int i2) {
        this.nc = i2;
    }

    public void ok(String str) {
        this.tn = str;
    }

    public void oty(int i2) {
        this.ufy = i2;
    }

    public void pmi(String str) {
        this.kgy = str;
    }

    public void rmf(int i2) {
        this.yyc = i2;
    }

    public void rmy(int i2) {
        this.qn = i2;
    }

    public void ry(String str) {
        this.dv = str;
    }

    public void sya(int i2) {
        this.vy = i2;
    }

    public void syc(String str) {
        this.aeu = str;
    }

    public void thx(int i2) {
        this.sg = i2;
    }

    public void tn(int i2) {
        this.aq = i2;
    }

    public String tru() {
        return this.thx;
    }

    public void uh(String str) {
        this.mp = str;
    }

    public void ul(float f) {
        this.fby = f;
    }

    public void wie(String str) {
        this.rmy = str;
    }

    public void wwx(int i2) {
        this.bh = i2;
    }

    public void xkz(String str) {
        this.rmf = str;
    }

    public void xz(int i2) {
        this.ujb = i2;
    }

    public void zb(int i2) {
        this.liq = i2;
    }

    public void dj(float f) {
        this.dj = f;
    }

    public void dv(String str) {
        this.ff = str;
    }

    public void dy(int i2) {
        this.bba = i2;
    }

    public void ea(int i2) {
        this.oby = i2;
    }

    public void fby(String str) {
        this.uh = str;
    }

    public void hf(String str) {
        this.spv = str;
    }

    public void htf(int i2) {
        this.giw = i2;
    }

    public void jc(int i2) {
        this.dwi = i2;
    }

    public void jw(String str) {
        this.htf = str;
    }

    public void lt(float f) {
        this.ul = f;
    }

    public void lud(float f) {
        this.lt = f;
    }

    public void ok(int i2) {
        this.nji = i2;
    }

    public void oty(String str) {
        this.nq = str;
    }

    public void pmi(int i2) {
        this.ur = i2;
    }

    public void ry(int i2) {
        this.dc = i2;
    }

    public void sya(float f) {
        this.sya = f;
    }

    public void syc(int i2) {
        this.rl = i2;
    }

    public void thx(String str) {
        this.bjp = str;
    }

    public void tn(String str) {
        this.kh = str;
    }

    public void tru(int i2) {
        this.skm = i2;
    }

    public void uh(int i2) {
        this.wr = i2;
    }

    public void ul(String str) {
        this.pmi = str;
    }

    public void wie(int i2) {
        this.iq = i2;
    }

    public void wwx(String str) {
        this.uu = str;
    }

    public void xkz(int i2) {
        this.yi = i2;
    }

    public void zb(float f) {
        this.zb = f;
    }

    public void dj(String str) {
        this.syc = str;
    }

    public void dy(boolean z) {
        this.vyl = z;
    }

    public void ea(boolean z) {
        this.dqs = z;
    }

    public void fby(int i2) {
        this.tru = i2;
    }

    public void jc(boolean z) {
        this.lv = z;
    }

    public void jw(int i2) {
        this.yzp = i2;
    }

    public void lt(String str) {
        this.wie = str;
    }

    public void lud(String str) {
        this.dy = str;
    }

    public void ok(boolean z) {
        this.cu = z;
    }

    public void pmi(boolean z) {
        this.f733jp = z;
    }

    public void ry(boolean z) {
        this.mue = z;
    }

    public void sya(double d) {
        this.ok = d;
    }

    public void syc(boolean z) {
        this.dfk = z;
    }

    public void ul(int i2) {
        this.hf = i2;
    }

    public void wie(boolean z) {
        this.kt = z;
    }

    public void xkz(boolean z) {
        this.pg = z;
    }

    public void zb(boolean z) {
        this.lud = z;
    }

    public void dj(double d) {
        this.bhi = d;
    }

    public void fby(boolean z) {
        this.duz = z;
    }

    public void jw(boolean z) {
        this.uz = z;
    }

    public void lt(double d) {
        this.sz = d;
    }

    public void lud(double d) {
        this.av = d;
    }

    public void sya(String str) {
        this.xkz = str;
    }

    public void ul(boolean z) {
        this.uf = z;
    }

    public void zb(double d) {
        this.ea = d;
    }

    public void dj(boolean z) {
        this.ifb = z;
    }

    public void lt(boolean z) {
        this.zr = z;
    }

    public void lud(boolean z) {
        this.xym = z;
    }

    public void sya(boolean z) {
        this.oty = z;
    }

    public void zb(String str) {
        this.ry = str;
    }

    public void dj(JSONObject jSONObject) {
        this.te = jSONObject;
    }

    public void lud(JSONObject jSONObject) {
        this.ci = jSONObject;
    }

    public void sya(JSONObject jSONObject) {
        this.qt = jSONObject;
    }

    public void zb(JSONObject jSONObject) {
        this.hpv = jSONObject;
    }

    public boolean ycx() {
        return this.xf;
    }

    public void ycx(boolean z) {
        this.xf = z;
    }

    public void ycx(int i2) {
        this.tpg = i2;
    }

    public void ycx(double d) {
        this.ag = d;
    }

    public void ycx(String str) {
        this.rzo = str;
    }

    public void ycx(float f) {
        this.ycx = f;
    }

    public void ycx(List<ycx> list) {
        this.wk = list;
    }

    public void ycx(long j) {
        this.xh = j;
    }

    public static lt ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        lt ltVar = new lt();
        ltVar.zb(jSONObject.optString("adType", "embeded"));
        ltVar.syc(jSONObject.optString("clickArea", "creative"));
        ltVar.dy(jSONObject.optString("clickTigger", "click"));
        ltVar.sya(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        ltVar.dj(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT));
        ltVar.lud(jSONObject.optString(TtmlNode.ATTR_TTS_COLOR, "#999999"));
        ltVar.lt(jSONObject.optString("bgColor", TJAdUnitConstants.String.TRANSPARENT));
        ltVar.ul(jSONObject.optString("bgImgUrl", ""));
        ltVar.tru(jSONObject.optString("bgImgData", ""));
        ltVar.fby(jSONObject.optString("borderColor", "#000000"));
        ltVar.jw(jSONObject.optString("borderStyle", "solid"));
        ltVar.jc(jSONObject.optString("heightMode", TTConst.TRACK_TYPE_AUTO));
        ltVar.ea(jSONObject.optString("widthMode", "fixed"));
        ltVar.ok(jSONObject.optString("interactText", ""));
        ltVar.sya(jSONObject.optBoolean("isShowBgControl", false));
        ltVar.ry(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interactPosition");
        if (jSONObjectOptJSONObject != null) {
            ltVar.ul(jSONObjectOptJSONObject.optInt("translateY", 0));
            ltVar.fby(jSONObjectOptJSONObject.optInt("translateX", 0));
            ltVar.dj(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
            ltVar.lud(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
        }
        ltVar.xkz(jSONObject.optString("interactType", ""));
        ltVar.lud(jSONObject.optInt("interactSlideDirection", -1));
        ltVar.wie(jSONObject.optString("justifyHorizontal", "space-around"));
        ltVar.pmi(jSONObject.optString("justifyVertical", "flex-start"));
        ltVar.zb(jSONObject.optDouble("timingStart"));
        ltVar.sya(jSONObject.optDouble("timingEnd"));
        ltVar.dj((float) jSONObject.optDouble(TJAdUnitConstants.String.WIDTH, 0.0d));
        ltVar.sya((float) jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT, 0.0d));
        ltVar.ycx((float) jSONObject.optDouble("borderRadius", 0.0d));
        ltVar.zb((float) jSONObject.optDouble("borderSize", 0.0d));
        ltVar.zb(jSONObject.optBoolean("interactValidate", false));
        ltVar.jw((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        ltVar.lud((float) jSONObject.optDouble("paddingBottom", 0.0d));
        ltVar.lt((float) jSONObject.optDouble("paddingLeft", 0.0d));
        ltVar.ul((float) jSONObject.optDouble("paddingRight", 0.0d));
        ltVar.fby((float) jSONObject.optDouble("paddingTop", 0.0d));
        ltVar.dj(jSONObject.optBoolean("lineFeed", false));
        ltVar.jw(jSONObject.optInt("lineCount", 0));
        ltVar.lt(jSONObject.optDouble("lineHeight", 1.2d));
        ltVar.xkz(jSONObject.optInt("letterSpacing", 0));
        ltVar.lud(jSONObject.optBoolean("isDataFixed", false));
        ltVar.syc(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        ltVar.lt(jSONObject.optBoolean("lineLimit"));
        ltVar.dy(jSONObject.optInt(RequestParameters.POSITION));
        ltVar.uh(jSONObject.optString("align"));
        ltVar.ul(jSONObject.optBoolean("useLeft"));
        ltVar.fby(jSONObject.optBoolean("useRight"));
        ltVar.jw(jSONObject.optBoolean("useTop"));
        ltVar.jc(jSONObject.optBoolean("useBottom"));
        ltVar.htf(jSONObject.optString("data"));
        ltVar.zb(jSONObject.optJSONObject("i18n"));
        ltVar.ok(jSONObject.optInt("marginLeft"));
        ltVar.ry(jSONObject.optInt("marginRight"));
        ltVar.jc(jSONObject.optInt("marginTop"));
        ltVar.ea(jSONObject.optInt("marginBottom"));
        ltVar.wie(jSONObject.optInt("tagMaxCount"));
        ltVar.ea(jSONObject.optBoolean("allowTextFlow"));
        ltVar.pmi(jSONObject.optInt("textFlowType"));
        ltVar.uh(jSONObject.optInt("textFlowDuration"));
        ltVar.htf(jSONObject.optInt(TtmlNode.LEFT));
        ltVar.thx(jSONObject.optInt(TtmlNode.RIGHT));
        ltVar.wwx(jSONObject.optInt("top"));
        ltVar.tn(jSONObject.optInt("bottom"));
        ltVar.thx(jSONObject.optString("alignItems", "flex-start"));
        ltVar.wwx(jSONObject.optString("direction", ""));
        ltVar.ycx(jSONObject.optBoolean("loop", false));
        ltVar.dv(jSONObject.optInt("zIndex"));
        ltVar.av(jSONObject.optInt("interactVisibleTime"));
        ltVar.oty(jSONObject.optInt("interactHiddenTime"));
        ltVar.ry(jSONObject.optBoolean("interactEnableMask"));
        ltVar.xkz(jSONObject.optBoolean("interactWontHide"));
        ltVar.ycx(jSONObject.optString("bgGradient"));
        ltVar.aeu(jSONObject.optInt("areaType"));
        ltVar.xz(jSONObject.optInt("interactSlideThreshold", 0));
        ltVar.ifb(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.dj.zb() ? 0 : 120));
        ltVar.pmi(jSONObject.optBoolean("openPlayableLandingPage", false));
        ltVar.sya(jSONObject.optJSONObject("video"));
        ltVar.dj(jSONObject.optJSONObject("image"));
        ltVar.rmy(jSONObject.optInt("borderShadowExtent"));
        ltVar.syc(jSONObject.optBoolean("bgGauseBlur"));
        ltVar.kgy(jSONObject.optInt("bgGauseBlurRadius"));
        ltVar.dy(jSONObject.optBoolean("showTimeProgress", false));
        ltVar.wie(jSONObject.optBoolean("showPlayButton", false));
        ltVar.ycx(jSONObject.optDouble("bgColorCg", 0.0d));
        ltVar.lt(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        ltVar.zb(jSONObject.optInt("borderTopLeftRadius", 0));
        ltVar.ycx(jSONObject.optInt("borderTopRightRadius", 0));
        ltVar.dj(jSONObject.optInt("borderBottomLeftRadius", 0));
        ltVar.sya(jSONObject.optInt("borderBottomRightRadius", 0));
        ltVar.lud(jSONObject.optJSONObject("interactI18n"));
        ltVar.dv(jSONObject.optString("imageObjectFit"));
        ltVar.oty(jSONObject.optString("interactTitle"));
        ltVar.rmf(jSONObject.optInt("interactTextPositionTop"));
        ltVar.tn(jSONObject.optString("imageLottieTosPath"));
        ltVar.ok(jSONObject.optBoolean("animationsLoop"));
        ltVar.hf(jSONObject.optInt("lottieAppNameMaxLength"));
        ltVar.bhi(jSONObject.optInt("lottieAdDescMaxLength"));
        ltVar.tru(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animations");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    ycx ycxVar = new ycx();
                    ycxVar.sya(jSONObject2.optString("animationType"));
                    ycxVar.ycx(jSONObject2.optDouble("animationDuration"));
                    ycxVar.zb(jSONObject2.optDouble("animationScaleX"));
                    ycxVar.sya(jSONObject2.optDouble("animationScaleY"));
                    ycxVar.dj(jSONObject2.optString("animationTimeFunction"));
                    ycxVar.dj(jSONObject2.optDouble("animationDelay"));
                    ycxVar.lt(jSONObject2.optInt("animationIterationCount"));
                    ycxVar.lud(jSONObject2.optString("animationDirection"));
                    ycxVar.lud(jSONObject2.optDouble("animationInterval"));
                    ycxVar.ycx(jSONObject2.optInt("animationBorderWidth"));
                    ycxVar.ycx(jSONObject2.optLong(TJKeyValueStorageKt.KEY));
                    ycxVar.zb(jSONObject2.optInt("animationEffectWidth"));
                    ycxVar.sya(jSONObject2.optInt("animationSwing", 1));
                    ycxVar.dj(jSONObject2.optInt("animationTranslateX"));
                    ycxVar.lud(jSONObject2.optInt("animationTranslateY"));
                    ycxVar.zb(jSONObject2.optString("animationRippleBackgroundColor"));
                    ycxVar.ycx(jSONObject2.optString("animationScaleDirection"));
                    ycxVar.ul(jSONObject2.optInt("animationFadeStart"));
                    ycxVar.fby(jSONObject2.optInt("animationFadeEnd"));
                    ycxVar.lt(jSONObject2.optString("animationFillMode"));
                    ycxVar.jw(jSONObject2.optInt("animationBounceHeight"));
                    if (ltVar.uh() > 0.0d) {
                        ycxVar.dj(ycxVar.xkz() + ltVar.uh());
                    }
                    arrayList.add(ycxVar);
                }
                ltVar.ycx(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                ltVar.hf(jSONObject.optString("triggerSlideDirection", MBridgeConstans.ENDCARD_URL_TYPE_PL));
                ltVar.ycx(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
            return ltVar;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImDOyIVjlG5QPqWw=", "XvY5hwK/feuBU9hImDOyIVjlG5QPqWw=", 344);
            return ltVar;
        }
    }
}
