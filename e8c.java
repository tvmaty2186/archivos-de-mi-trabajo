package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import io.bidmachine.AdFormat;
import io.bidmachine.NetworkConfig;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e8c {
    public static final String[] a = {"network", "format", "ad_units"};

    public static NetworkConfig a(Context context, String str, Map map) {
        m7c m7cVarA;
        ConcurrentHashMap concurrentHashMap = i7c.a;
        if (concurrentHashMap.containsKey(str)) {
            m7cVarA = (m7c) concurrentHashMap.get(str);
        } else {
            try {
                AssetManager assets = context.getAssets();
                m7cVarA = assets == null ? null : i7c.a(assets, str + ".bmnetwork");
            } catch (Exception unused) {
            }
        }
        if (m7cVarA == null) {
            return null;
        }
        try {
            Constructor<?> constructor = Class.forName(m7cVarA.c).getConstructor(Map.class);
            if (map != null) {
                try {
                    String[] strArr = a;
                    for (int i2 = 0; i2 < 3; i2++) {
                        map.remove(strArr[i2]);
                    }
                } catch (Exception unused2) {
                }
            }
            return (NetworkConfig) constructor.newInstance(map);
        } catch (Throwable th) {
            az5.a(new qf(str, 23));
            az5.i(th);
            return null;
        }
    }

    public static NetworkConfig b(Context context, JSONObject jSONObject) {
        String string;
        if (context != null) {
            try {
                string = jSONObject.getString("network");
                try {
                    NetworkConfig networkConfigA = a(context, string, rya.m(jSONObject));
                    if (networkConfigA != null) {
                        JSONArray jSONArray = jSONObject.getJSONArray("ad_units");
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                            AdFormat adFormatByRemoteName = AdFormat.byRemoteName(jSONObject2.getString("format"));
                            if (adFormatByRemoteName != null) {
                                HashMap mapM = rya.m(jSONObject2);
                                try {
                                    String[] strArr = a;
                                    for (int i3 = 0; i3 < 3; i3++) {
                                        mapM.remove(strArr[i3]);
                                    }
                                } catch (Exception unused) {
                                }
                                networkConfigA.withMediationConfig(adFormatByRemoteName, mapM);
                            } else {
                                az5.a(new qf(string, 21));
                            }
                        }
                        az5.a(new eya(networkConfigA, 29));
                        return networkConfigA;
                    }
                } catch (Throwable th) {
                    th = th;
                    az5.a(new qf(string, 22));
                    az5.i(th);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                string = null;
            }
        }
        return null;
    }
}
