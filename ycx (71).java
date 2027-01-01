package com.bytedance.sdk.openadsdk.wie;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements Comparable<ycx> {
    private int lud;
    private int sya;
    private int ul;
    private long xkz;
    private final String zb;
    private final ArrayList<Long> ycx = new ArrayList<>();
    private final ArrayList<Long> dj = new ArrayList<>();
    private final ArrayList<Long> lt = new ArrayList<>();
    private final ArrayList<Long> fby = new ArrayList<>();
    private final HashMap<String, zb> jw = new HashMap<>();
    private int jc = 0;
    private int ea = 0;
    private final HashMap<String, zb> ok = new HashMap<>();
    private int ry = 0;
    private final ArrayList<String> syc = new ArrayList<>();

    public ycx(String str) {
        this.zb = str;
    }

    private void zb(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int[] iArrOk = com.bytedance.sdk.openadsdk.lt.ycx.ycx().ok();
        if (iArrOk != null) {
            int i5 = 0;
            while (i5 < iArrOk.length) {
                int i6 = iArrOk[i5];
                long j = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                long j2 = jElapsedRealtime - (((long) i6) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                Iterator<String> it = this.ok.keySet().iterator();
                long j3 = 0;
                while (it.hasNext()) {
                    long j4 = j;
                    String next = it.next();
                    Iterator<String> it2 = it;
                    zb zbVar = this.ok.get(next);
                    if (zbVar != null) {
                        long jYcx = zbVar.ycx(j2, jElapsedRealtime);
                        j3 += jYcx;
                        if (jYcx <= 0 && i5 == iArrOk.length - 1) {
                            hashSet.add(next);
                        }
                    }
                    it = it2;
                    j = j4;
                }
                if (j3 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i6)), j3);
                    iArr = iArrOk;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i6)))) + j3;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i6)), jOptInt);
                    }
                } else {
                    iArr = iArrOk;
                }
                i5++;
                iArrOk = iArr;
            }
        }
        int[] iArrRy = com.bytedance.sdk.openadsdk.lt.ycx.ycx().ry();
        if (iArrRy != null) {
            int i7 = 0;
            while (i7 < iArrRy.length) {
                int i8 = iArrRy[i7];
                long j5 = jElapsedRealtime - (((long) i8) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                long j6 = 0;
                int i9 = 0;
                for (String str : this.jw.keySet()) {
                    HashSet hashSet3 = hashSet;
                    int i10 = i8;
                    zb zbVar2 = this.jw.get(str);
                    if (zbVar2 != null) {
                        long jYcx2 = zbVar2.ycx(j5, jElapsedRealtime);
                        j6 += jYcx2;
                        if (jYcx2 > Const.REPORT_TIME_INTERVAL) {
                            i9++;
                        }
                        if (jYcx2 <= 0 && i7 == iArrRy.length - 1) {
                            hashSet2.add(str);
                        }
                    }
                    i8 = i10;
                    hashSet = hashSet3;
                }
                HashSet hashSet4 = hashSet;
                int i11 = i8;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i11)), j6);
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i11)))) + j6;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i11)), jOptInt2);
                    }
                }
                if (i9 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i11)), i9);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i11))) + i9;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i11)), iOptInt);
                    }
                }
                i7++;
                hashSet = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet;
        if (!hashSet5.isEmpty()) {
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                this.ok.remove((String) it3.next());
            }
        }
        if (!hashSet2.isEmpty()) {
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                this.jw.remove((String) it4.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().syc() && (i4 = this.jc) != 0) {
            jSONObject.put("v_stay_t_s", i4);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.jc;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().xkz() && (i3 = this.ry) != 0) {
            jSONObject.put("lp_stay_t_s", i3);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.ry;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.lt.ycx.ycx().wie() || (i2 = this.ea) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i2);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.ea;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    public void ycx(@NonNull String str, @Nullable String str2) {
        zb zbVar;
        zb zbVar2;
        zb zbVar3;
        zb zbVar4;
        zb zbVar5;
        zb zbVar6;
        str.getClass();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (zbVar = this.ok.get(str2)) != null) {
                    zbVar.dj(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (zbVar2 = this.ok.get(str2)) != null) {
                    zbVar2.sya(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.ok.get(str2) == null) {
                    zb zbVar7 = new zb();
                    this.ok.put(str2, zbVar7);
                    zbVar7.ycx(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (zbVar3 = this.jw.get(str2)) != null && zbVar3.ycx() != zb.lud) {
                    zbVar3.zb(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().syc()) {
                        this.jc = (int) (zbVar3.ycx(this.xkz, SystemClock.elapsedRealtime()) + ((long) this.jc));
                        break;
                    }
                }
                break;
            case "feed_play":
                this.lt.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().fby()) {
                    this.ul++;
                }
                if (!TextUtils.isEmpty(str2) && this.jw.get(str2) == null) {
                    zb zbVar8 = new zb();
                    this.jw.put(str2, zbVar8);
                    zbVar8.ycx(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.ycx.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().lt()) {
                    this.sya++;
                    break;
                }
                break;
            case "click":
                if (!this.syc.contains(str2)) {
                    if (this.syc.size() > 50) {
                        this.syc.subList(0, 25).clear();
                    }
                    this.syc.add(str2);
                    this.dj.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().ul()) {
                        this.lud++;
                        break;
                    }
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (zbVar4 = this.jw.get(str2)) != null) {
                    zbVar4.dj(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (zbVar5 = this.jw.get(str2)) != null) {
                    zbVar5.sya(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (zbVar6 = this.ok.get(str2)) != null && zbVar6.ycx() != zb.lud) {
                    zbVar6.zb(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().xkz()) {
                        this.ry = (int) (zbVar6.ycx(this.xkz, SystemClock.elapsedRealtime()) + ((long) this.ry));
                        break;
                    }
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().wie()) {
                    this.ea++;
                    break;
                }
                break;
            case "dislike":
                this.fby.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public String zb() {
        return this.zb;
    }

    public JSONObject ycx(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            ycx(jSONObject2, jSONObject);
            zb(jSONObject2, jSONObject);
            return jSONObject2;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EepC1X", "fessgRaubOSPRttYjwWpJ1XDIpEGsA==", "WO8hlhawaNOF", 188);
            htf.sya(th.getMessage(), new Object[0]);
            return jSONObject2;
        }
    }

    private void ycx(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i2 = 0;
        for (int i3 : iArr) {
            long j2 = j - (((long) i3) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i2++;
                size--;
            }
            if (i2 != 0) {
                jSONObject.put(str + i3, i2);
                int iOptInt = jSONObject2.optInt(str + i3) + i2;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i3, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void ycx(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i2;
        int i3;
        int i4;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ycx("show_c_", jSONObject, this.ycx, com.bytedance.sdk.openadsdk.lt.ycx.ycx().jw(), jElapsedRealtime, jSONObject2);
        ycx("click_c_", jSONObject, this.dj, com.bytedance.sdk.openadsdk.lt.ycx.ycx().jc(), jElapsedRealtime, jSONObject2);
        ycx("v_play_c_", jSONObject, this.lt, com.bytedance.sdk.openadsdk.lt.ycx.ycx().ea(), jElapsedRealtime, jSONObject2);
        ycx("dislike_c_", jSONObject, this.fby, com.bytedance.sdk.openadsdk.lt.ycx.ycx().dy(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().lt() && (i4 = this.sya) != 0) {
            jSONObject.put("show_c_s", i4);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.sya;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.lt.ycx.ycx().ul() && (i3 = this.lud) != 0) {
            jSONObject.put("click_c_s", i3);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.lud;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.lt.ycx.ycx().fby() || (i2 = this.ul) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i2);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.ul;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void ycx() {
        this.xkz = SystemClock.elapsedRealtime();
        this.ea = 0;
        this.lud = 0;
        this.sya = 0;
        this.ry = 0;
        this.jc = 0;
        this.ul = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(ycx ycxVar) {
        return ycxVar.sya - this.sya;
    }
}
