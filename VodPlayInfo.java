package com.aliyun.player.nativeclass;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class VodPlayInfo {
    private String coverURL;
    private String creationTime;
    private float duration;
    private String mediaType;
    private String outputType;
    private String requestId;
    private String status;
    private String title;
    private String transcodeMode;
    private String videoId;
    private List<PlayInfoForVod> playInfos = new ArrayList();
    private List<ThumbnailUrl> thumbnailUrls = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class PlayInfoForVod {
        private double bitrate;
        private String codecName;
        private String creationTime;
        private String definition;
        private float duration;
        private int encrypt;
        private String encryptType;
        private String format;
        private int fps;
        private int height;
        private int infoIndex;
        private String jobId;
        private String modificationTime;
        private String plaintext;
        private String playURL;
        private String preprocessStatus;
        private String rand;
        private long size;
        private String status;
        private String streamType;
        private String watermarkId;
        private int width;

        public double getBitrate() {
            return this.bitrate;
        }

        public String getCodecName() {
            return this.codecName;
        }

        public String getCreationTime() {
            return this.creationTime;
        }

        public String getDefinition() {
            return this.definition;
        }

        public float getDuration() {
            return this.duration;
        }

        public int getEncrypt() {
            return this.encrypt;
        }

        public String getEncryptType() {
            return this.encryptType;
        }

        public String getFormat() {
            return this.format;
        }

        public int getFps() {
            return this.fps;
        }

        public int getHeight() {
            return this.height;
        }

        public int getInfoIndex() {
            return this.infoIndex;
        }

        public String getJobId() {
            return this.jobId;
        }

        public String getModificationTime() {
            return this.modificationTime;
        }

        public String getPlaintext() {
            return this.plaintext;
        }

        public String getPlayURL() {
            return this.playURL;
        }

        public String getPreprocessStatus() {
            return this.preprocessStatus;
        }

        public String getRand() {
            return this.rand;
        }

        public long getSize() {
            return this.size;
        }

        public String getStatus() {
            return this.status;
        }

        public String getStreamType() {
            return this.streamType;
        }

        public String getWatermarkId() {
            return this.watermarkId;
        }

        public int getWidth() {
            return this.width;
        }

        public void setBitrate(double d) {
            this.bitrate = d;
        }

        public void setCodecName(String str) {
            this.codecName = str;
        }

        public void setCreationTime(String str) {
            this.creationTime = str;
        }

        public void setDefinition(String str) {
            this.definition = str;
        }

        public void setDuration(float f) {
            this.duration = f;
        }

        public void setEncrypt(int i2) {
            this.encrypt = i2;
        }

        public void setEncryptType(String str) {
            this.encryptType = str;
        }

        public void setFormat(String str) {
            this.format = str;
        }

        public void setFps(int i2) {
            this.fps = i2;
        }

        public void setHeight(int i2) {
            this.height = i2;
        }

        public void setInfoIndex(int i2) {
            this.infoIndex = i2;
        }

        public void setJobId(String str) {
            this.jobId = str;
        }

        public void setModificationTime(String str) {
            this.modificationTime = str;
        }

        public void setPlaintext(String str) {
            this.plaintext = str;
        }

        public void setPlayURL(String str) {
            this.playURL = str;
        }

        public void setPreprocessStatus(String str) {
            this.preprocessStatus = str;
        }

        public void setRand(String str) {
            this.rand = str;
        }

        public void setSize(long j) {
            this.size = j;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setStreamType(String str) {
            this.streamType = str;
        }

        public void setWatermarkId(String str) {
            this.watermarkId = str;
        }

        public void setWidth(int i2) {
            this.width = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ThumbnailUrl {
        private String url;

        public ThumbnailUrl(String str) {
            this.url = str;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public VodPlayInfo(String str) throws JSONException {
        parseJson(str);
    }

    private void parseJson(String str) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject = new JSONObject(str);
        this.requestId = jSONObject.optString("RequestId");
        if (jSONObject.has("VideoBase")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("VideoBase");
            this.videoId = jSONObject2.optString("VideoId");
            this.title = jSONObject2.optString("Title");
            this.coverURL = jSONObject2.optString("CoverURL");
            this.transcodeMode = jSONObject2.optString("TranscodeMode");
            this.creationTime = jSONObject2.optString("CreationTime");
            this.status = jSONObject2.optString("Status");
            this.mediaType = jSONObject2.optString("MediaType");
            this.duration = (float) jSONObject2.optDouble("Duration");
            this.outputType = jSONObject2.optString("OutputType");
            if (jSONObject2.has("ThumbnailList")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("ThumbnailList");
                if (jSONObject3.has("Thumbnail")) {
                    Object obj = jSONObject3.get("Thumbnail");
                    if (obj instanceof JSONArray) {
                        jSONArray2 = (JSONArray) obj;
                    } else {
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(obj);
                        jSONArray2 = jSONArray3;
                    }
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        this.thumbnailUrls.add(new ThumbnailUrl(jSONArray2.getJSONObject(i2).optString("URL")));
                    }
                }
            }
        }
        if (jSONObject.has("PlayInfoList")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("PlayInfoList");
            if (jSONObject4.has("PlayInfo")) {
                Object obj2 = jSONObject4.get("PlayInfo");
                if (obj2 instanceof JSONArray) {
                    jSONArray = (JSONArray) obj2;
                } else {
                    JSONArray jSONArray4 = new JSONArray();
                    jSONArray4.put(obj2);
                    jSONArray = jSONArray4;
                }
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                    PlayInfoForVod playInfoForVod = new PlayInfoForVod();
                    parsePlayInfo(jSONObject5, playInfoForVod, i3);
                    this.playInfos.add(playInfoForVod);
                }
            }
        }
    }

    private void parsePlayInfo(JSONObject jSONObject, PlayInfoForVod playInfoForVod, int i2) throws JSONException {
        playInfoForVod.setFormat(jSONObject.optString("Format"));
        playInfoForVod.setStreamType(jSONObject.optString("StreamType"));
        playInfoForVod.setPreprocessStatus(jSONObject.optString("PreprocessStatus"));
        playInfoForVod.setModificationTime(jSONObject.optString("ModificationTime"));
        playInfoForVod.setHeight(jSONObject.optInt("Height"));
        playInfoForVod.setPlayURL(jSONObject.optString("PlayURL"));
        playInfoForVod.setCreationTime(jSONObject.optString("CreationTime"));
        playInfoForVod.setStatus(jSONObject.optString("Status"));
        playInfoForVod.setDuration((float) jSONObject.optDouble("Duration"));
        playInfoForVod.setJobId(jSONObject.optString("JobId"));
        playInfoForVod.setEncrypt(jSONObject.optInt("Encrypt"));
        playInfoForVod.setEncryptType(jSONObject.optString("EncryptType"));
        playInfoForVod.setWidth(jSONObject.optInt("Width"));
        playInfoForVod.setFps(jSONObject.optInt("Fps"));
        playInfoForVod.setBitrate(jSONObject.optDouble("Bitrate"));
        playInfoForVod.setSize(jSONObject.optLong("Size"));
        playInfoForVod.setDefinition(jSONObject.optString("Definition"));
        playInfoForVod.setCodecName(jSONObject.optString("CodecName"));
        playInfoForVod.setRand(jSONObject.optString("Rand"));
        playInfoForVod.setPlaintext(jSONObject.optString("Plaintext"));
        playInfoForVod.setWatermarkId(jSONObject.optString("WatermarkId"));
        playInfoForVod.setInfoIndex(i2);
    }

    public String getCoverURL() {
        return this.coverURL;
    }

    public String getCreationTime() {
        return this.creationTime;
    }

    public float getDuration() {
        return this.duration;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public String getOutputType() {
        return this.outputType;
    }

    public List<PlayInfoForVod> getPlayInfos() {
        return this.playInfos;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getStatus() {
        return this.status;
    }

    public List<ThumbnailUrl> getThumbnailUrls() {
        return this.thumbnailUrls;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTranscodeMode() {
        return this.transcodeMode;
    }

    public String getVideoId() {
        return this.videoId;
    }
}
