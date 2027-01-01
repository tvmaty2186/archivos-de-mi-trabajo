package com.aliyun.player.bean;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorInfo {
    private ErrorCode mCode;
    private String mDocLink;
    private String mErrorMessage;
    private String mExtra;
    private String mMsg;
    private List<String> mPossibleCauses;
    private List<String> mSuggestedActions;

    private void parseErrorExplanation(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("ErrorMessage")) {
                this.mErrorMessage = jSONObject.optString("ErrorMessage", null);
            }
            if (jSONObject.has("PossibleCauses")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("PossibleCauses");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    this.mPossibleCauses = Collections.EMPTY_LIST;
                } else {
                    this.mPossibleCauses = new ArrayList(jSONArrayOptJSONArray.length());
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        this.mPossibleCauses.add(jSONArrayOptJSONArray.optString(i2, ""));
                    }
                }
            }
            if (jSONObject.has("SuggestedActions")) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("SuggestedActions");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    this.mSuggestedActions = Collections.EMPTY_LIST;
                } else {
                    this.mSuggestedActions = new ArrayList(jSONArrayOptJSONArray2.length());
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                        this.mSuggestedActions.add(jSONArrayOptJSONArray2.optString(i3, ""));
                    }
                }
            }
            if (jSONObject.has("DocLink")) {
                this.mDocLink = jSONObject.optString("DocLink", "");
            }
        } catch (JSONException unused) {
        }
    }

    public ErrorCode getCode() {
        return this.mCode;
    }

    public String getDocLink() {
        String str = this.mDocLink;
        return str != null ? str : "";
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public String getMsg() {
        return this.mMsg;
    }

    public List<String> getPossibleCauses() {
        List<String> list = this.mPossibleCauses;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public List<String> getSuggestedActions() {
        List<String> list = this.mSuggestedActions;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public void setCode(ErrorCode errorCode) {
        this.mCode = errorCode;
    }

    public void setExtra(String str) {
        this.mExtra = str;
        parseErrorExplanation(str);
    }

    public void setMsg(String str) {
        this.mMsg = str;
    }
}
