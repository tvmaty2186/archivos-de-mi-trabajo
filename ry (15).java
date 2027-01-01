package com.bytedance.sdk.component.adexpress.zb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry {
    private String aeu;
    private JSONObject av;
    private JSONObject bhi;
    private jw dj;
    private double dv;
    private boolean dy;
    private long ea;
    private String fby;
    private boolean hf;
    private int htf;
    private final String ifb;
    private int jc;
    private boolean jw;
    private final String kgy;
    private String lt;
    private int lud;
    private int ok;
    private int oty;
    private int pmi;
    private boolean rmf;
    private final boolean rmy;
    private String ry;
    private String sya;
    private int syc;
    private int thx;
    private String tn;
    private JSONObject tru;
    private int uh;
    private String ul;
    private String wie;
    private int wwx;
    private Map<String, String> xkz;
    private int xz;
    private JSONObject ycx;
    private final boolean yzp;
    private lud zb;

    public ry(ycx ycxVar) {
        this.ycx = ycxVar.ycx;
        this.zb = ycxVar.zb;
        this.sya = ycxVar.sya;
        this.dj = ycxVar.dj;
        this.lud = ycxVar.lud;
        this.lt = ycxVar.lt;
        this.ul = ycxVar.ul;
        this.fby = ycxVar.fby;
        this.jw = ycxVar.jw;
        this.jc = ycxVar.jc;
        this.ea = ycxVar.ea;
        this.ok = ycxVar.ok;
        this.ry = ycxVar.ry;
        this.xkz = ycxVar.xkz;
        this.syc = ycxVar.syc;
        this.dy = ycxVar.dy;
        this.wie = ycxVar.wie;
        this.pmi = ycxVar.pmi;
        this.uh = ycxVar.uh;
        this.htf = ycxVar.htf;
        this.thx = ycxVar.thx;
        this.wwx = ycxVar.wwx;
        this.tn = ycxVar.tn;
        this.dv = ycxVar.dv;
        this.oty = ycxVar.oty;
        this.hf = ycxVar.hf;
        this.tru = ycxVar.tru;
        this.bhi = ycxVar.bhi;
        this.av = ycxVar.av;
        this.rmf = ycxVar.rmf;
        this.aeu = ycxVar.aeu;
        this.xz = ycxVar.ifb;
        this.rmy = ycxVar.xz;
        this.kgy = ycxVar.rmy;
        this.ifb = ycxVar.kgy;
        this.yzp = ycxVar.yzp;
    }

    public boolean av() {
        return this.yzp;
    }

    public String bhi() {
        return this.ifb;
    }

    public String dj() {
        return this.sya;
    }

    public String dv() {
        return this.aeu;
    }

    public int dy() {
        return this.uh;
    }

    public Map<String, String> ea() {
        return this.xkz;
    }

    public boolean fby() {
        return this.jw;
    }

    public boolean hf() {
        return this.rmy;
    }

    public JSONObject htf() {
        return this.av;
    }

    public int jc() {
        return this.ok;
    }

    public long jw() {
        return this.ea;
    }

    public int lt() {
        return this.lud;
    }

    public jw lud() {
        return this.dj;
    }

    public int ok() {
        return this.syc;
    }

    public int oty() {
        return this.xz;
    }

    public JSONObject pmi() {
        return this.tru;
    }

    public boolean ry() {
        return this.dy;
    }

    public JSONObject sya() {
        lud ludVar;
        if (this.ycx == null && (ludVar = this.zb) != null) {
            this.ycx = ludVar.ycx();
        }
        return this.ycx;
    }

    public int syc() {
        return this.pmi;
    }

    public int thx() {
        return this.thx;
    }

    public boolean tn() {
        return this.rmf;
    }

    public String tru() {
        return this.kgy;
    }

    public JSONObject uh() {
        return this.bhi;
    }

    public int ul() {
        return this.oty;
    }

    public int wie() {
        return this.htf;
    }

    public int wwx() {
        return this.wwx;
    }

    public String xkz() {
        return this.wie;
    }

    public boolean ycx() {
        return this.hf;
    }

    public double zb() {
        return this.dv;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private String aeu;
        private JSONObject av;
        private JSONObject bhi;
        private jw dj;
        private double dv;
        private boolean dy;
        private long ea;
        private String fby;
        private int htf;
        private int ifb;
        private int jc;
        private boolean jw;
        private String kgy;
        private String lt;
        private int lud;
        private int ok;
        private int oty;
        private int pmi;
        private boolean rmf;
        private String rmy;
        private String ry;
        private String sya;
        private int syc;
        private int thx;
        private String tn;
        private JSONObject tru;
        private int uh;
        private String ul;
        private String wie;
        private int wwx;
        private Map<String, String> xkz;
        private JSONObject ycx;
        private lud zb;
        private boolean hf = true;
        private boolean xz = true;
        private boolean yzp = false;

        public ry ycx() {
            return new ry(this);
        }

        public ycx dj(String str) {
            this.fby = str;
            return this;
        }

        public ycx fby(String str) {
            this.kgy = str;
            return this;
        }

        public ycx lt(String str) {
            this.aeu = str;
            return this;
        }

        public ycx lud(String str) {
            this.wie = str;
            return this;
        }

        public ycx sya(String str) {
            this.ul = str;
            return this;
        }

        public ycx ul(String str) {
            this.rmy = str;
            return this;
        }

        public ycx zb(String str) {
            this.lt = str;
            return this;
        }

        public ycx dj(int i2) {
            this.syc = i2;
            return this;
        }

        public ycx lt(int i2) {
            this.ifb = i2;
            return this;
        }

        public ycx lud(int i2) {
            this.oty = i2;
            return this;
        }

        public ycx sya(boolean z) {
            this.xz = z;
            return this;
        }

        public ycx zb(boolean z) {
            this.jw = z;
            return this;
        }

        public ycx dj(boolean z) {
            this.dy = z;
            return this;
        }

        public ycx lt(boolean z) {
            this.yzp = z;
            return this;
        }

        public ycx lud(boolean z) {
            this.rmf = z;
            return this;
        }

        public ycx sya(int i2) {
            this.ok = i2;
            return this;
        }

        public ycx zb(int i2) {
            this.jc = i2;
            return this;
        }

        public ycx ycx(lud ludVar) {
            this.zb = ludVar;
            return this;
        }

        public ycx ycx(boolean z) {
            this.hf = z;
            return this;
        }

        public ycx ycx(String str) {
            this.sya = str;
            return this;
        }

        public ycx ycx(jw jwVar) {
            this.dj = jwVar;
            return this;
        }

        public ycx ycx(int i2) {
            this.lud = i2;
            return this;
        }

        public ycx ycx(long j) {
            this.ea = j;
            return this;
        }

        public ycx ycx(Map<String, String> map) {
            this.xkz = map;
            return this;
        }

        public ycx ycx(double d) {
            this.dv = d;
            return this;
        }
    }
}
