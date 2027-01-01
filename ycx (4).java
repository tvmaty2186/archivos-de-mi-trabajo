package com.bytedance.ycx.ycx.ycx;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import com.bytedance.ycx.sya;
import com.bytedance.ycx.ycx.lt;
import com.bytedance.ycx.ycx.ul;
import com.bytedance.ycx.ycx.zb;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements Handler.Callback {
    private final sya.InterfaceC0154sya dj;
    private Handler lt;
    private final SparseIntArray lud = new SparseIntArray();
    private final String sya;
    private final String ycx;
    private final zb zb;

    public ycx(zb zbVar, String str, sya.InterfaceC0154sya interfaceC0154sya) {
        this.ycx = zbVar.sya().sya();
        this.zb = zbVar;
        this.sya = str;
        this.dj = interfaceC0154sya;
    }

    private SharedPreferences sya() {
        return lt.ycx().getSharedPreferences("event_monitor_" + this.ycx + "_" + this.sya + "_" + com.bytedance.ycx.ycx.zb.zb.ycx(), 0);
    }

    private void zb() {
        Objects.toString(this.lud);
        JSONObject jSONObject = new JSONObject();
        synchronized (this.lud) {
            for (int i2 = 0; i2 < this.lud.size(); i2++) {
                try {
                    jSONObject.putOpt(String.valueOf(this.lud.keyAt(i2)), Integer.valueOf(this.lud.valueAt(i2)));
                } catch (Exception unused) {
                }
            }
        }
        if (jSONObject.length() > 0) {
            SharedPreferences.Editor editorEdit = sya().edit();
            editorEdit.putString("event_counts", jSONObject.toString());
            editorEdit.apply();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 10000) {
            return true;
        }
        zb();
        return true;
    }

    public void ycx(Looper looper, ul<? extends com.bytedance.ycx.ycx> ulVar) {
        long j = sya().getLong("last_upload_time", 0L);
        long jYcx = this.dj.ycx();
        if (j <= 0 || System.currentTimeMillis() - j <= jYcx) {
            SharedPreferences sharedPreferencesSya = sya();
            String string = sharedPreferencesSya.getString("event_counts", null);
            if (string != null) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    Iterator<String> itKeys = jSONObject.keys();
                    synchronized (this.lud) {
                        while (itKeys.hasNext()) {
                            try {
                                String next = itKeys.next();
                                this.lud.put(Integer.parseInt(next), jSONObject.getInt(next));
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (j == 0) {
                sharedPreferencesSya.edit().putLong("last_upload_time", System.currentTimeMillis()).apply();
            }
            Objects.toString(this.lud);
        } else {
            ycx(ulVar);
        }
        this.lt = new Handler(looper, this);
    }

    public void ycx(int i2, int i3) {
        synchronized (this.lud) {
            this.lud.put(i2, this.lud.get(i2) + i3);
        }
    }

    public void ycx() {
        Handler handler = this.lt;
        if (handler == null || handler.hasMessages(10000)) {
            return;
        }
        this.lt.sendEmptyMessageDelayed(10000, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public void ycx(int i2) {
        ycx(i2, 1);
    }

    private void ycx(ul<? extends com.bytedance.ycx.ycx> ulVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("instance_id", this.ycx);
            jSONObject.putOpt("event_type", this.sya);
            jSONObject.putOpt("db_data_count", Integer.valueOf(ulVar.sya(this.zb.ycx())));
            SharedPreferences sharedPreferencesSya = sya();
            Map<String, ?> all = sharedPreferencesSya.getAll();
            for (String str : all.keySet()) {
                if (!"last_upload_time".equals(str)) {
                    jSONObject.put(str, all.get(str));
                }
            }
            this.dj.ycx(jSONObject.toString());
            sharedPreferencesSya.edit().clear().putLong("last_upload_time", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }
}
