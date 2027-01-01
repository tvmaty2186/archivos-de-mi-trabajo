package com.aliyun.sls.android.producer.utils;

import android.content.Context;
import android.os.SystemClock;
import com.aliyun.sls.android.producer.LogProducerHttpTool;
import com.tiktok.util.UrlConst;
import defpackage.iw9;
import defpackage.jl5;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class TimeUtils {
    public static long elapsedRealTime;
    public static long serverTime;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Holder {
        private static final TimeUtils INSTANCE = new TimeUtils();

        private Holder() {
        }
    }

    public static TimeUtils getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startUpdateServerTime$0(String str, String[] strArr) {
        LogProducerHttpTool.android_http_post(str, "GET", strArr, new byte[0]);
    }

    public String[] getRequestHeader() {
        return new String[]{"x-log-apiversion", "0.6.0"};
    }

    public String getRequestUrl(String str, String str2) {
        if (str.contains(HttpHost.DEFAULT_SCHEME_NAME)) {
            str = str.substring(str.indexOf("://") + 3);
        }
        return jl5.i(UrlConst.HTTPS, str2, ".", str, "/servertime");
    }

    public long getTimeInMillis() {
        if (0 == elapsedRealTime) {
            return System.currentTimeMillis() / 1000;
        }
        return ((SystemClock.elapsedRealtime() - elapsedRealTime) / 1000) + serverTime;
    }

    public void startUpdateServerTime(Context context, String str, String str2) {
        if (Utils.checkInternetPermission(context)) {
            ThreadUtils.exec(new iw9(getRequestUrl(str, str2), getRequestHeader(), 11));
        }
    }

    public void updateServerTime(long j) {
        serverTime = j;
        elapsedRealTime = SystemClock.elapsedRealtime();
    }

    private TimeUtils() {
    }
}
