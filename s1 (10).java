package com.applovin.impl;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.BuildConfig;
import defpackage.js1;
import defpackage.k5c;
import defpackage.q4c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class s1 extends i2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f634i;

    public s1(com.applovin.impl.sdk.l lVar) {
        super(lVar, h2.b.ERROR);
    }

    public void a(String str, String str2, int i2, String str3) {
        List listA = a(str2);
        boolean z = listA != null;
        if (z && listA.contains(Integer.valueOf(i2))) {
            return;
        }
        if (z || i2 >= 400) {
            HashMap map = new HashMap(4);
            map.put("source", str);
            map.put("url", StringUtils.emptyIfNull(str2));
            map.put("code", String.valueOf(i2));
            map.put("error_message", j2.a(str3));
            d(h2.l1, map);
        }
    }

    public void b(String str, String str2, Throwable th) {
        this.a.s0().a((n5) new x6(this.a, "reportCaughtException", new q4c(this, str, str2, th, 6)), i6.b.OTHER);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(String str, String str2, Throwable th) {
        a(str, str2, th, new HashMap());
    }

    public void b() {
        this.f634i = JsonUtils.deserialize((String) this.a.a(c5.K));
    }

    public void a(String str, String str2, Throwable th, Map map) {
        a(js1.i(str, ":", str2), th, map);
    }

    public void a(String str, Throwable th, Map map) {
        map.put("source", str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap map2 = new HashMap();
            CollectionUtils.putStringIfValid("source", str, map2);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), map2);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), map2);
            arrayList.add(map2);
        }
        a(h2.c1, arrayList, 0L);
    }

    public void a(String str, String str2, com.applovin.impl.sdk.ad.b bVar) {
        HashMap mapM = k5c.m("source", str, "error_message", str2);
        if (bVar != null) {
            mapM.putAll(j2.a((AppLovinAdImpl) bVar));
            mapM.putAll(j2.a(bVar));
            boolean zD0 = bVar.D0();
            mapM.put("is_video_stream", String.valueOf(zD0));
            if (zD0 && (bVar instanceof com.applovin.impl.sdk.ad.a)) {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, ((com.applovin.impl.sdk.ad.a) bVar).l1(), mapM);
            } else {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, bVar.K(), mapM);
            }
        }
        d(h2.i1, mapM);
    }

    public void a(String str, Throwable th) {
        a(str, th, new HashMap());
    }

    private List a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.f634i, StringUtils.getHost(str), null);
        return integerList == null ? JsonUtils.getIntegerList(this.f634i, BuildConfig.FLAVOR, null) : integerList;
    }
}
