package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TapjoyCache {
    public static final String CACHE_DIRECTORY_NAME = "Tapjoy/Cache/";
    public static final int CACHE_LIMIT = -1;
    public static TapjoyCache f = null;
    public static boolean unit_test_mode = false;
    public final Context a;
    public TapjoyCacheMap b;
    public final Vector c;
    public final ExecutorService d;
    public final File e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class CacheAssetThread implements Callable<Boolean> {
        public final URL a;
        public final String b;
        public final long c;

        public CacheAssetThread(URL url, String str, long j) {
            this.a = url;
            this.b = str;
            this.c = j;
            if (j <= 0) {
                this.c = 86400L;
            }
            TapjoyCache.this.c.add(TapjoyCache.a(url.toString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v12, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r6v13, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /* JADX WARN: Type inference failed for: r6v9 */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Throwable {
            ?? r6;
            ?? r7;
            BufferedInputStream bufferedInputStream;
            int responseCode;
            TapjoyCache tapjoyCache = TapjoyCache.this;
            String string = this.a.toString();
            tapjoyCache.getClass();
            String strA = TapjoyCache.a(string);
            if (TapjoyCache.this.b.containsKey(strA)) {
                if (new File(TapjoyCache.this.b.get(strA).getLocalFilePath()).exists()) {
                    long j = this.c;
                    TapjoyCache tapjoyCache2 = TapjoyCache.this;
                    if (j != 0) {
                        tapjoyCache2.b.get(strA).resetTimeToLive(this.c);
                    } else {
                        tapjoyCache2.b.get(strA).resetTimeToLive(86400L);
                    }
                    TapjoyLog.d("Reseting time to live for " + this.a.toString());
                    TapjoyCache.this.c.remove(strA);
                    return Boolean.TRUE;
                }
                TapjoyCache.getInstance().removeAssetFromCache(strA);
            }
            System.currentTimeMillis();
            try {
                File file = new File(TapjoyCache.this.e + "/" + TapjoyUtil.SHA256(strA));
                StringBuilder sb = new StringBuilder("Downloading and caching asset from: ");
                sb.append(this.a);
                ?? bufferedOutputStream = " to ";
                sb.append(" to ");
                sb.append(file);
                TapjoyLog.d(sb.toString());
                BufferedInputStream bufferedInputStream2 = null;
                ?? r5 = 0;
                BufferedInputStream bufferedInputStream3 = null;
                try {
                    try {
                        URL url = this.a;
                        url.getClass();
                        url.getClass();
                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                        uRLConnectionOpenConnection.getClass();
                        uRLConnectionOpenConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                        uRLConnectionOpenConnection.setReadTimeout(30000);
                        uRLConnectionOpenConnection.connect();
                        if ((uRLConnectionOpenConnection instanceof HttpURLConnection) && (responseCode = ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode()) != 200) {
                            throw new IOException("Unexpected response code: " + responseCode);
                        }
                        bufferedInputStream = new BufferedInputStream(uRLConnectionOpenConnection.getInputStream());
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                            try {
                                TapjoyUtil.writeFileToDevice(bufferedInputStream, bufferedOutputStream);
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException unused) {
                                }
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException unused2) {
                                }
                                TapjoyCachedAssetData tapjoyCachedAssetData = new TapjoyCachedAssetData(this.a.toString(), file.getAbsolutePath(), this.c);
                                String str = this.b;
                                if (str != null) {
                                    tapjoyCachedAssetData.setOfferID(str);
                                }
                                TapjoyCache.this.b.put(strA, tapjoyCachedAssetData);
                                TapjoyCache.this.getClass();
                                TapjoyCache.this.c.remove(strA);
                                TapjoyLog.d("----- Download complete -----" + tapjoyCachedAssetData);
                                return Boolean.TRUE;
                            } catch (SocketTimeoutException e) {
                                e = e;
                                bufferedInputStream3 = bufferedInputStream;
                                r7 = bufferedOutputStream;
                                TapjoyLog.d("Network timeout during caching: " + e);
                                TapjoyCache.this.c.remove(strA);
                                TapjoyUtil.deleteFileOrDirectory(file);
                                Boolean bool = Boolean.FALSE;
                                if (bufferedInputStream3 != null) {
                                    try {
                                        bufferedInputStream3.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (r7 != 0) {
                                    try {
                                        r7.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                return bool;
                            } catch (Exception e2) {
                                e = e2;
                                bufferedInputStream2 = bufferedInputStream;
                                r6 = bufferedOutputStream;
                                TapjoyLog.d("Error caching asset: " + e);
                                TapjoyCache.this.c.remove(strA);
                                TapjoyUtil.deleteFileOrDirectory(file);
                                Boolean bool2 = Boolean.FALSE;
                                if (bufferedInputStream2 != null) {
                                    try {
                                        bufferedInputStream2.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                return bool2;
                            } catch (Throwable th) {
                                th = th;
                                r5 = bufferedOutputStream;
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException unused7) {
                                    }
                                }
                                if (r5 != 0) {
                                    throw th;
                                }
                                try {
                                    r5.close();
                                    throw th;
                                } catch (IOException unused8) {
                                    throw th;
                                }
                            }
                        } catch (SocketTimeoutException e3) {
                            e = e3;
                            bufferedOutputStream = 0;
                        } catch (Exception e4) {
                            e = e4;
                            bufferedOutputStream = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (r5 != 0) {
                                throw th;
                            }
                            r5.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = null;
                        r5 = bufferedOutputStream;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (r5 != 0) {
                            throw th;
                        }
                        r5.close();
                        throw th;
                    }
                } catch (SocketTimeoutException e5) {
                    e = e5;
                    r7 = 0;
                } catch (Exception e6) {
                    e = e6;
                    r6 = 0;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = 0;
                    bufferedInputStream = null;
                    r5 = bufferedOutputStream;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (r5 != 0) {
                        throw th;
                    }
                    r5.close();
                    throw th;
                }
            } catch (Exception unused9) {
                TapjoyCache.this.c.remove(strA);
                return Boolean.FALSE;
            }
        }
    }

    public TapjoyCache(Context context) {
        if (f == null || unit_test_mode) {
            f = this;
            this.a = context;
            this.b = new TapjoyCacheMap(context, -1);
            this.c = new Vector();
            this.d = Executors.newFixedThreadPool(5);
            if (Environment.getExternalStorageDirectory() != null) {
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tapjoy"));
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tjcache/tmp/"));
            }
            File file = new File(context.getFilesDir() + "/Tapjoy/Cache/");
            this.e = file;
            if (!file.exists()) {
                if (file.mkdirs()) {
                    TapjoyLog.d("Created directory at: " + file.getPath());
                } else {
                    TapjoyLog.d("Error initializing cache");
                    f = null;
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.PREF_TAPJOY_CACHE, 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                File file2 = new File(entry.getKey());
                if (file2.exists() && file2.isFile()) {
                    TapjoyCachedAssetData tapjoyCachedAssetDataFromRawJSONString = TapjoyCachedAssetData.fromRawJSONString(entry.getValue().toString());
                    if (tapjoyCachedAssetDataFromRawJSONString != null) {
                        TapjoyLog.d("Loaded Asset: " + tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        String strA = a(tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        if (strA == null || "".equals(strA) || strA.length() <= 0) {
                            TapjoyLog.d("Removing asset because deserialization failed.");
                            editorEdit.remove(entry.getKey()).apply();
                        } else if (tapjoyCachedAssetDataFromRawJSONString.getTimeOfDeathInSeconds() < System.currentTimeMillis() / 1000) {
                            TapjoyLog.d("Asset expired, removing from cache: " + tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                            if (tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath() != null && tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath().length() > 0) {
                                TapjoyUtil.deleteFileOrDirectory(new File(tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath()));
                            }
                        } else {
                            this.b.put(strA, tapjoyCachedAssetDataFromRawJSONString);
                        }
                    } else {
                        TapjoyLog.d("Removing asset because deserialization failed.");
                        editorEdit.remove(entry.getKey()).apply();
                    }
                } else {
                    TapjoyLog.d("Removing reference to missing asset: " + entry.getKey());
                    editorEdit.remove(entry.getKey()).apply();
                }
            }
        }
    }

    public static String a(String str) {
        if (str.startsWith("//")) {
            str = "http:".concat(str);
        }
        try {
            return new URL(str).getFile();
        } catch (MalformedURLException unused) {
            TapjoyLog.d("Invalid URL ".concat(str));
            return "";
        }
    }

    public static TapjoyCache getInstance() {
        return f;
    }

    public static void setInstance(TapjoyCache tapjoyCache) {
        f = tapjoyCache;
    }

    public Future<Boolean> cacheAssetFromJSONObject(JSONObject jSONObject) {
        try {
            return cacheAssetFromURL(jSONObject.getString("url"), jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID), jSONObject.optLong(TapjoyConstants.TJC_TIME_TO_LIVE));
        } catch (JSONException unused) {
            TapjoyLog.d("Required parameters to cache an asset from JSON is not present");
            return null;
        }
    }

    public Future<Boolean> cacheAssetFromURL(String str, String str2, long j) {
        try {
            URL url = new URL(str);
            if (!this.c.contains(a(str))) {
                return startCachingThread(url, str2, j);
            }
            TapjoyLog.d("URL is already in the process of being cached: ".concat(str));
            return null;
        } catch (MalformedURLException unused) {
            TapjoyLog.d("Invalid cache assetURL");
            return null;
        }
    }

    public void cacheAssetGroup(JSONArray jSONArray, TJCacheListener tJCacheListener) {
        if (jSONArray != null && jSONArray.length() > 0) {
            new s0(this, jSONArray, tJCacheListener).start();
        } else if (tJCacheListener != null) {
            tJCacheListener.onCachingComplete(1);
        }
    }

    public String cachedAssetsToJSON() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, TapjoyCachedAssetData> entry : this.b.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue().toRawJSONString());
            } catch (JSONException e) {
                TapjoyLog.w(e.getMessage());
            }
        }
        return jSONObject.toString();
    }

    public void clearTapjoyCache() {
        TapjoyLog.d("Cleaning Tapjoy cache!");
        TapjoyUtil.deleteFileOrDirectory(this.e);
        if (this.e.mkdirs()) {
            TapjoyLog.d("Created new cache directory at: " + this.e.getPath());
        }
        this.b = new TapjoyCacheMap(this.a, -1);
    }

    public TapjoyCacheMap getCachedData() {
        return this.b;
    }

    public TapjoyCachedAssetData getCachedDataForURL(String str) {
        String strA = a(str);
        if (strA != "") {
            return this.b.get(strA);
        }
        return null;
    }

    public String getPathOfCachedURL(String str) {
        String strA = a(str);
        if (strA != "" && this.b.containsKey(strA)) {
            TapjoyCachedAssetData tapjoyCachedAssetData = this.b.get(strA);
            if (new File(tapjoyCachedAssetData.getLocalFilePath()).exists()) {
                return tapjoyCachedAssetData.getLocalURL();
            }
            getInstance().removeAssetFromCache(str);
        }
        return str;
    }

    public boolean isURLCached(String str) {
        return this.b.get(a(str)) != null;
    }

    public boolean isURLDownloading(String str) {
        String strA;
        return (this.c == null || (strA = a(str)) == "" || !this.c.contains(strA)) ? false : true;
    }

    public void printCacheInformation() {
        TapjoyLog.d("------------- Cache Data -------------");
        TapjoyLog.d("Number of files in cache: " + this.b.size());
        TapjoyLog.d("Cache Size: " + TapjoyUtil.fileOrDirectorySize(this.e));
        TapjoyLog.d("--------------------------------------");
    }

    public boolean removeAssetFromCache(String str) {
        String strA = a(str);
        return (strA == "" || this.b.remove((Object) strA) == null) ? false : true;
    }

    public Future<Boolean> startCachingThread(URL url, String str, long j) {
        if (url != null) {
            return this.d.submit(new CacheAssetThread(url, str, j));
        }
        return null;
    }
}
