package com.aliyun.player.source;

import com.aliyun.player.nativeclass.VodPlayInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class VodAsset extends SourceBase {
    private String clientRand;
    private String danMuURL;
    private double duration;
    private String videoId;
    private boolean adaptiveCodecEnable = true;
    private List<VodPlayInfo> playInfos = new ArrayList();

    public VodAsset(String str) throws JSONException {
        parseJson(str);
    }

    private void parseJson(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("VideoBase")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("VideoBase");
            this.videoId = jSONObject2.optString("VideoId");
            setTitle(jSONObject2.optString("Title"));
            setCoverPath(jSONObject2.optString("CoverURL"));
            this.danMuURL = jSONObject2.optString("DanMuURL");
            this.duration = jSONObject2.optDouble("Duration");
            this.clientRand = jSONObject2.optString("ClientRand");
        }
        if (jSONObject.has("PlayInfoList")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("PlayInfoList");
            if (jSONObject3.has("PlayInfo")) {
                Object obj = jSONObject3.get("PlayInfo");
                JSONArray jSONArrayPut = obj instanceof JSONArray ? (JSONArray) obj : new JSONArray().put(obj);
                for (int i2 = 0; i2 < jSONArrayPut.length(); i2++) {
                    this.playInfos.add(new VodPlayInfo(new JSONObject().put("RequestId", jSONObject.optString("RequestId")).put("VideoBase", jSONObject.getJSONObject("VideoBase")).put("PlayInfoList", new JSONObject().put("PlayInfo", jSONArrayPut.getJSONObject(i2))).toString()));
                }
            }
        }
    }

    public boolean getAdaptiveCodecEnable() {
        return this.adaptiveCodecEnable;
    }

    public String getClientRand() {
        return this.clientRand;
    }

    public List<VodPlayInfo> getPlayInfos() {
        return this.playInfos;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public void setAdaptiveCodecEnable(boolean z) {
        this.adaptiveCodecEnable = z;
    }

    public void setClientRand(String str) {
        this.clientRand = str;
    }

    public void setDanMuURL(String str) {
        this.danMuURL = str;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }
}
