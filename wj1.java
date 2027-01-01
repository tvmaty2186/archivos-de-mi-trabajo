package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.util.Xml;
import com.google.common.base.f;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.processor.DefaultMediaPicker;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.AdContentTag;
import io.bidmachine.iab.vast.tags.AdTag;
import io.bidmachine.iab.vast.tags.AdVerificationsExtensionTag;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionAdsCreativeTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.CreativeContentTag;
import io.bidmachine.iab.vast.tags.CreativeTag;
import io.bidmachine.iab.vast.tags.ExtensionTag;
import io.bidmachine.iab.vast.tags.InLineAdTag;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.VastTag;
import io.bidmachine.iab.vast.tags.VideoClicksTag;
import io.bidmachine.iab.vast.tags.WrapperAdTag;
import io.bidmachine.media3.common.b;
import io.bidmachine.rendering.model.WatermarkParams$Algorithm;
import io.bidmachine.rendering.model.WatermarkParams$Location;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.apache.http.conn.ConnectTimeoutException;
import org.brotli.dec.a;
import org.brotli.dec.c;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wj1 implements iy9, nl0, h {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;

    public wj1(c2 c2Var, int i2) {
        this.a = 15;
        xz8.g(i2, "k (%s) must be >= 0", i2 >= 0);
        xz8.g(i2, "k (%s) must be <= Integer.MAX_VALUE / 2", i2 <= 1073741823);
        long j = ((long) i2) * 2;
        int i3 = (int) j;
        d12.h(i2, 2, "checkedMultiply", j == ((long) i3));
        this.c = new Object[i3];
        this.b = 0;
        this.d = null;
    }

    public static wj1 b(Resources resources, int i2, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i2);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = yd1.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new wj1((Shader) null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayB = f6c.B(resources, theme, attributeSetAsAttributeSet, ye8.d);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayB.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayB.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayB.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayB.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayB.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayB.getFloat(4, 0.0f) : 0.0f;
        int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayB.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayB.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayB.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayB.getColor(1, 0) : 0;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayB.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayB.getFloat(5, 0.0f) : 0.0f;
        typedArrayB.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayB2 = f6c.B(resources, theme, attributeSetAsAttributeSet, ye8.e);
                boolean zHasValue = typedArrayB2.hasValue(0);
                boolean zHasValue2 = typedArrayB2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayB2.getColor(0, 0);
                float f11 = typedArrayB2.getFloat(1, 0.0f);
                typedArrayB2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f5 = f;
            f6 = f2;
        }
        b72 b72Var = arrayList2.size() > 0 ? new b72(arrayList2, arrayList) : null;
        if (b72Var == null) {
            b72Var = z ? new b72(color, color2, color3) : new b72(color, color3);
        }
        if (i3 != 1) {
            if (i3 != 2) {
                int[] iArr = (int[]) b72Var.b;
                float[] fArr = (float[]) b72Var.c;
                if (i4 != 1) {
                    tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f3, f4, f, f2, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) b72Var.b, (float[]) b72Var.c);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) b72Var.b;
            float[] fArr2 = (float[]) b72Var.c;
            if (i4 != 1) {
                tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr2, fArr2, tileMode);
        }
        return new wj1(radialGradient, (ColorStateList) null, 0);
    }

    public static void e(wj1 wj1Var, a aVar) {
        int length = ((int[]) wj1Var.d).length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            ((int[]) wj1Var.d)[i3] = i2;
            c.e(wj1Var.b, (int[]) wj1Var.c, i2, aVar);
            i2 += 1080;
        }
    }

    public static wj1 m(char c) {
        return new wj1(new ph6(new l51(c), 19));
    }

    public static void n(int i2, String str) {
        rv.C("RSIMLoginHelper_IM_LOG", "request IM token failed code=" + i2 + ", desc=" + str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:295:0x0472  */
    /* JADX WARN: Code duplicated, block: B:297:0x047c  */
    /* JADX WARN: Code duplicated, block: B:299:0x0480  */
    /* JADX WARN: Code duplicated, block: B:301:0x0486  */
    /* JADX WARN: Code duplicated, block: B:302:0x0488  */
    /* JADX WARN: Code duplicated, block: B:304:0x048e  */
    /* JADX WARN: Code duplicated, block: B:305:0x0492  */
    /* JADX WARN: Code duplicated, block: B:307:0x0496  */
    /* JADX WARN: Code duplicated, block: B:318:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:319:0x04af  */
    /* JADX WARN: Code duplicated, block: B:321:0x04b8 A[LOOP:1: B:320:0x04b6->B:321:0x04b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:333:0x0430 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0463 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x049d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0452 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0441 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0471 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:? A[SYNTHETIC] */
    public h20 a(WrapperAdTag wrapperAdTag, VastTag vastTag, wo1 wo1Var) {
        int i2;
        Stack stack;
        int i3;
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2;
        a0b a0bVar;
        a0b a0bVar2;
        int iSearch;
        int i4;
        Pair<LinearCreativeTag, MediaFileTag> pairPickVideo;
        LinearCreativeTag linearCreativeTag;
        List<MediaFileTag> mediaFileTagList;
        InLineAdTag inLineAdTag;
        AppodealExtensionTag appodealExtensionTag;
        int i5;
        List<String> companionClickTrackingList;
        List arrayList;
        a0b a0bVar3;
        a0b a0bVar4;
        Stack<AdContentTag> stack2 = (Stack) this.d;
        int i6 = 11;
        h20 h20Var = new h20(11);
        int i7 = 0;
        while (true) {
            int size = vastTag.getAdTagList().size();
            a0b a0bVar5 = a0b.f14h;
            if (i7 >= size) {
                if (((a0b) h20Var.d) != null || wrapperAdTag == null) {
                    break;
                    break;
                }
                h20Var.a(wrapperAdTag, a0bVar5);
                break;
            }
            AdTag adTag = vastTag.getAdTagList().get(i7);
            if (adTag == null || adTag.getAdContentTag() == null) {
                i2 = i7;
            } else {
                AdContentTag adContentTag = adTag.getAdContentTag();
                boolean z = adContentTag instanceof InLineAdTag;
                a0b a0bVar6 = a0b.l;
                a0b a0bVar7 = a0b.d;
                if (z) {
                    InLineAdTag inLineAdTag2 = (InLineAdTag) adContentTag;
                    stack2.push(inLineAdTag2);
                    h20 h20Var2 = new h20(i6);
                    List<CreativeTag> creativeTagList = inLineAdTag2.getCreativeTagList();
                    if (creativeTagList == null) {
                        pairPickVideo = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (CreativeTag creativeTag : creativeTagList) {
                            if (creativeTag != null) {
                                CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                                if ((creativeContentTag instanceof LinearCreativeTag) && (mediaFileTagList = (linearCreativeTag = (LinearCreativeTag) creativeContentTag).getMediaFileTagList()) != null && !mediaFileTagList.isEmpty()) {
                                    for (Iterator<MediaFileTag> it = mediaFileTagList.iterator(); it.hasNext(); it = it) {
                                        arrayList2.add(new Pair(linearCreativeTag, it.next()));
                                    }
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            pairPickVideo = null;
                        } else {
                            pairPickVideo = ((DefaultMediaPicker) this.c).pickVideo(arrayList2);
                            if (pairPickVideo == null) {
                                pairPickVideo = new Pair<>(null, null);
                            }
                        }
                    }
                    if (pairPickVideo == null) {
                        h20Var2.a(inLineAdTag2, a0bVar7);
                    } else {
                        if (pairPickVideo.first == null && pairPickVideo.second == null) {
                            h20Var2.a(inLineAdTag2, a0b.f15i);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            EnumMap enumMap = new EnumMap(TrackingEvent.class);
                            ArrayList arrayList6 = new ArrayList();
                            if (stack2.empty()) {
                                inLineAdTag = inLineAdTag2;
                                appodealExtensionTag = null;
                            } else {
                                AppodealExtensionTag appodealExtensionTag2 = null;
                                for (AdContentTag adContentTag2 : stack2) {
                                    if (adContentTag2 == null) {
                                        inLineAdTag2 = inLineAdTag2;
                                        i5 = i7;
                                    } else {
                                        if (adContentTag2.getImpressionUrlList() != null) {
                                            arrayList3.addAll(adContentTag2.getImpressionUrlList());
                                        }
                                        List<CreativeTag> creativeTagList2 = adContentTag2.getCreativeTagList();
                                        if (creativeTagList2 != null) {
                                            Iterator<CreativeTag> it2 = creativeTagList2.iterator();
                                            while (it2.hasNext()) {
                                                CreativeTag next = it2.next();
                                                if (next != null) {
                                                    Iterator<CreativeTag> it3 = it2;
                                                    CreativeContentTag creativeContentTag2 = next.getCreativeContentTag();
                                                    int i8 = i7;
                                                    if (creativeContentTag2 instanceof LinearCreativeTag) {
                                                        LinearCreativeTag linearCreativeTag2 = (LinearCreativeTag) creativeContentTag2;
                                                        VideoClicksTag videoClicksTag = linearCreativeTag2.getVideoClicksTag();
                                                        if (videoClicksTag != null && videoClicksTag.getClickTrackingUrlList() != null) {
                                                            arrayList4.addAll(videoClicksTag.getClickTrackingUrlList());
                                                        }
                                                        Map<TrackingEvent, List<String>> trackingEventListMap = linearCreativeTag2.getTrackingEventListMap();
                                                        if (trackingEventListMap != null && !trackingEventListMap.isEmpty()) {
                                                            Iterator<Map.Entry<TrackingEvent, List<String>>> it4 = trackingEventListMap.entrySet().iterator();
                                                            while (it4.hasNext()) {
                                                                Map.Entry<TrackingEvent, List<String>> next2 = it4.next();
                                                                Iterator<Map.Entry<TrackingEvent, List<String>>> it5 = it4;
                                                                TrackingEvent key = next2.getKey();
                                                                List list = (List) enumMap.get(key);
                                                                if (list == null) {
                                                                    arrayList = new ArrayList();
                                                                    enumMap.put(key, arrayList);
                                                                } else {
                                                                    arrayList = list;
                                                                }
                                                                arrayList.addAll(next2.getValue());
                                                                it4 = it5;
                                                            }
                                                        }
                                                    } else if (creativeContentTag2 instanceof CompanionAdsCreativeTag) {
                                                        for (CompanionTag companionTag : ((CompanionAdsCreativeTag) creativeContentTag2).getCompanionTagList()) {
                                                            if (!companionTag.hasCreative() && (companionClickTrackingList = companionTag.getCompanionClickTrackingList()) != null) {
                                                                arrayList5.addAll(companionClickTrackingList);
                                                            }
                                                        }
                                                    }
                                                    i7 = i8;
                                                    it2 = it3;
                                                }
                                            }
                                        }
                                        i5 = i7;
                                        List<ExtensionTag> extensionTagList = adContentTag2.getExtensionTagList();
                                        if (extensionTagList != null) {
                                            Iterator<ExtensionTag> it6 = extensionTagList.iterator();
                                            while (it6.hasNext()) {
                                                ExtensionTag next3 = it6.next();
                                                Iterator<ExtensionTag> it7 = it6;
                                                if (next3 instanceof AppodealExtensionTag) {
                                                    if (appodealExtensionTag2 == null) {
                                                        appodealExtensionTag2 = (AppodealExtensionTag) next3;
                                                    }
                                                } else if (next3 instanceof AdVerificationsExtensionTag) {
                                                    arrayList6.add((AdVerificationsExtensionTag) next3);
                                                }
                                                it6 = it7;
                                            }
                                        }
                                    }
                                    inLineAdTag2 = inLineAdTag2;
                                    i7 = i5;
                                }
                                inLineAdTag = inLineAdTag2;
                                appodealExtensionTag = appodealExtensionTag2;
                            }
                            i2 = i7;
                            VastAd vastAd = new VastAd((LinearCreativeTag) pairPickVideo.first, (MediaFileTag) pairPickVideo.second);
                            vastAd.g(arrayList3);
                            ArrayList arrayList7 = new ArrayList();
                            if (!stack2.empty()) {
                                for (AdContentTag adContentTag3 : stack2) {
                                    if (adContentTag3 != null && adContentTag3.getErrorUrlList() != null) {
                                        arrayList7.addAll(adContentTag3.getErrorUrlList());
                                    }
                                }
                            }
                            vastAd.f(arrayList7);
                            vastAd.c(arrayList4);
                            vastAd.setWrapperCompanionClickTrackingUrlList(arrayList5);
                            vastAd.d(enumMap);
                            ArrayList arrayList8 = new ArrayList();
                            List<CreativeTag> creativeTagList3 = inLineAdTag.getCreativeTagList();
                            if (creativeTagList3 != null) {
                                for (CreativeTag creativeTag2 : creativeTagList3) {
                                    if (creativeTag2 != null) {
                                        CreativeContentTag creativeContentTag3 = creativeTag2.getCreativeContentTag();
                                        if (creativeContentTag3 instanceof CompanionAdsCreativeTag) {
                                            arrayList8.addAll(((CompanionAdsCreativeTag) creativeContentTag3).getCompanionTagList());
                                        }
                                    }
                                }
                            }
                            vastAd.e(arrayList8);
                            vastAd.a(appodealExtensionTag);
                            vastAd.setAdVerificationsExtensionList(arrayList6);
                            h20Var2.c = vastAd;
                        }
                        if (((VastAd) h20Var2.c) != null) {
                            return h20Var2;
                        }
                        yza.g((ArrayList) h20Var2.b, null);
                        if (wrapperAdTag != null) {
                            h20Var.d = (a0b) h20Var2.d;
                        } else if (h20Var2.a) {
                            a0bVar3 = (a0b) h20Var2.d;
                            if (a0bVar3 != null) {
                                a0bVar4 = a0bVar3;
                            } else {
                                a0bVar4 = a0bVar6;
                            }
                            h20Var.a(wrapperAdTag, a0bVar4);
                        }
                    }
                    i2 = i7;
                    if (((VastAd) h20Var2.c) != null) {
                        return h20Var2;
                    }
                    yza.g((ArrayList) h20Var2.b, null);
                    if (wrapperAdTag != null) {
                        h20Var.d = (a0b) h20Var2.d;
                    } else if (h20Var2.a) {
                        a0bVar3 = (a0b) h20Var2.d;
                        if (a0bVar3 != null) {
                            a0bVar4 = a0bVar3;
                        } else {
                            a0bVar4 = a0bVar6;
                        }
                        h20Var.a(wrapperAdTag, a0bVar4);
                    }
                } else {
                    i2 = i7;
                    if ((adContentTag instanceof WrapperAdTag) && wo1Var.a) {
                        WrapperAdTag wrapperAdTag2 = (WrapperAdTag) adContentTag;
                        h20 h20Var3 = new h20(11);
                        int i9 = this.b;
                        if (i9 < 5) {
                            this.b = i9 + 1;
                            stack2.push(wrapperAdTag2);
                            boolean zIsEmpty = TextUtils.isEmpty(wrapperAdTag2.getVastAdTagUri());
                            a0b a0bVar8 = a0b.f;
                            if (zIsEmpty) {
                                uza.b("VastProcessor", "VASTAdTagURI is null or empty", new Object[0]);
                                h20Var3.a(wrapperAdTag2, a0bVar8);
                            } else {
                                boolean booleanAttributeValueByName = wrapperAdTag2.getBooleanAttributeValueByName("followAdditionalWrappers", true);
                                boolean booleanAttributeValueByName2 = wrapperAdTag2.getBooleanAttributeValueByName("allowMultipleAds", true);
                                stack = stack2;
                                wo1 wo1Var2 = new wo1(booleanAttributeValueByName, booleanAttributeValueByName2, wrapperAdTag2.getBooleanAttributeValueByName("fallbackOnNoAd", true));
                                try {
                                    try {
                                        URLConnection uRLConnectionOpenConnection = new URL(wrapperAdTag2.getVastAdTagUri()).openConnection();
                                        int responseCode = ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode();
                                        if (responseCode != 200) {
                                            if (responseCode != 204) {
                                                try {
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                } catch (MalformedURLException e) {
                                                    e = e;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e2) {
                                                            uza.c("VastProcessor", e2);
                                                        }
                                                    }
                                                } catch (SocketTimeoutException e3) {
                                                    e = e3;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e4) {
                                                            uza.c("VastProcessor", e4);
                                                        }
                                                    }
                                                } catch (UnknownHostException e5) {
                                                    e = e5;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                } catch (SSLException e6) {
                                                    e = e6;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                } catch (ConnectTimeoutException e7) {
                                                    e = e7;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                } catch (IOException e8) {
                                                    e = e8;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    uza.c("VastProcessor", e);
                                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e9) {
                                                            uza.c("VastProcessor", e9);
                                                        }
                                                    }
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    inputStream = null;
                                                    i3 = 0;
                                                    try {
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0b.c);
                                                        if (inputStream != null) {
                                                            try {
                                                                inputStream.close();
                                                            } catch (Exception e11) {
                                                                uza.c("VastProcessor", e11);
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream2 = inputStream;
                                                        if (inputStream2 != null) {
                                                            throw th;
                                                        }
                                                        try {
                                                            inputStream2.close();
                                                            throw th;
                                                        } catch (Exception e12) {
                                                            uza.c("VastProcessor", e12);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            } else {
                                                uza.b("VastProcessor", "Wrapper response code: 204", new Object[0]);
                                                h20Var3.a(wrapperAdTag2, a0bVar5);
                                            }
                                            i3 = 0;
                                        } else {
                                            inputStream = uRLConnectionOpenConnection.getInputStream();
                                            try {
                                                VastTag vastTagL = ofa.L(inputStream);
                                                if (vastTagL == null) {
                                                    uza.b("VastProcessor", "Invalid Vast", new Object[0]);
                                                    h20Var3.a(wrapperAdTag2, a0bVar7);
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception e13) {
                                                        uza.c("VastProcessor", e13);
                                                    }
                                                } else if (!vastTagL.hasAd()) {
                                                    uza.b("VastProcessor", "Vast has no ad", new Object[0]);
                                                    h20Var3.a(wrapperAdTag2, a0bVar5);
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception e14) {
                                                        uza.c("VastProcessor", e14);
                                                    }
                                                } else if (vastTagL.getAdTagList().size() <= 1 || booleanAttributeValueByName2) {
                                                    h20 h20VarA = a(wrapperAdTag2, vastTagL, wo1Var2);
                                                    i3 = 0;
                                                    try {
                                                        h20VarA.a = false;
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e15) {
                                                            uza.c("VastProcessor", e15);
                                                        }
                                                        h20Var3 = h20VarA;
                                                    } catch (MalformedURLException e16) {
                                                        e = e16;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (SocketTimeoutException e17) {
                                                        e = e17;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (UnknownHostException e18) {
                                                        e = e18;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (SSLException e19) {
                                                        e = e19;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (ConnectTimeoutException e20) {
                                                        e = e20;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (IOException e21) {
                                                        e = e21;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0bVar8);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (Exception e22) {
                                                        e = e22;
                                                        uza.c("VastProcessor", e);
                                                        h20Var3.a(wrapperAdTag2, a0b.c);
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    }
                                                } else {
                                                    h20Var3.a(wrapperAdTag2, a0b.e);
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception e23) {
                                                        uza.c("VastProcessor", e23);
                                                    }
                                                }
                                                i3 = 0;
                                            } catch (MalformedURLException e24) {
                                                e = e24;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    for (i4 = i3; i4 < iSearch; i4++) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (SocketTimeoutException e25) {
                                                e = e25;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (UnknownHostException e26) {
                                                e = e26;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (SSLException e27) {
                                                e = e27;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (ConnectTimeoutException e28) {
                                                e = e28;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (IOException e29) {
                                                e = e29;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0bVar8);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            } catch (Exception e30) {
                                                e = e30;
                                                i3 = 0;
                                                uza.c("VastProcessor", e);
                                                h20Var3.a(wrapperAdTag2, a0b.c);
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (((VastAd) h20Var3.c) != null) {
                                                    return h20Var3;
                                                }
                                                yza.g((ArrayList) h20Var3.b, null);
                                                if (wrapperAdTag == null) {
                                                    h20Var.d = a0bVar5;
                                                } else if (h20Var3.a) {
                                                    a0bVar = (a0b) h20Var3.d;
                                                    if (a0bVar != null) {
                                                        a0bVar2 = a0bVar;
                                                    } else {
                                                        a0bVar2 = a0bVar6;
                                                    }
                                                    h20Var.a(wrapperAdTag, a0bVar2);
                                                } else {
                                                    h20Var.a(wrapperAdTag, a0bVar5);
                                                }
                                                if (i2 == 0) {
                                                    break;
                                                    return h20Var;
                                                }
                                                if (stack.empty()) {
                                                    stack2 = stack;
                                                } else {
                                                    stack2 = stack;
                                                    iSearch = stack2.search(adContentTag);
                                                    while (i4 < iSearch) {
                                                        stack2.pop();
                                                    }
                                                }
                                                i7 = i2 + 1;
                                                i6 = 11;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream2 = null;
                                        if (inputStream2 != null) {
                                            throw th;
                                        }
                                        inputStream2.close();
                                        throw th;
                                    }
                                } catch (MalformedURLException e31) {
                                    e = e31;
                                    i3 = 0;
                                    inputStream = null;
                                } catch (SocketTimeoutException e32) {
                                    e = e32;
                                    i3 = 0;
                                    inputStream = null;
                                    uza.c("VastProcessor", e);
                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (((VastAd) h20Var3.c) != null) {
                                        return h20Var3;
                                    }
                                    yza.g((ArrayList) h20Var3.b, null);
                                    if (wrapperAdTag == null) {
                                        h20Var.d = a0bVar5;
                                    } else if (h20Var3.a) {
                                        a0bVar = (a0b) h20Var3.d;
                                        if (a0bVar != null) {
                                            a0bVar2 = a0bVar;
                                        } else {
                                            a0bVar2 = a0bVar6;
                                        }
                                        h20Var.a(wrapperAdTag, a0bVar2);
                                    } else {
                                        h20Var.a(wrapperAdTag, a0bVar5);
                                    }
                                    if (i2 == 0) {
                                        break;
                                        return h20Var;
                                    }
                                    if (stack.empty()) {
                                        stack2 = stack;
                                    } else {
                                        stack2 = stack;
                                        iSearch = stack2.search(adContentTag);
                                        while (i4 < iSearch) {
                                            stack2.pop();
                                        }
                                    }
                                    i7 = i2 + 1;
                                    i6 = 11;
                                } catch (UnknownHostException e33) {
                                    e = e33;
                                    i3 = 0;
                                    inputStream = null;
                                    uza.c("VastProcessor", e);
                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (((VastAd) h20Var3.c) != null) {
                                        return h20Var3;
                                    }
                                    yza.g((ArrayList) h20Var3.b, null);
                                    if (wrapperAdTag == null) {
                                        h20Var.d = a0bVar5;
                                    } else if (h20Var3.a) {
                                        a0bVar = (a0b) h20Var3.d;
                                        if (a0bVar != null) {
                                            a0bVar2 = a0bVar;
                                        } else {
                                            a0bVar2 = a0bVar6;
                                        }
                                        h20Var.a(wrapperAdTag, a0bVar2);
                                    } else {
                                        h20Var.a(wrapperAdTag, a0bVar5);
                                    }
                                    if (i2 == 0) {
                                        break;
                                        return h20Var;
                                    }
                                    if (stack.empty()) {
                                        stack2 = stack;
                                    } else {
                                        stack2 = stack;
                                        iSearch = stack2.search(adContentTag);
                                        while (i4 < iSearch) {
                                            stack2.pop();
                                        }
                                    }
                                    i7 = i2 + 1;
                                    i6 = 11;
                                } catch (SSLException e34) {
                                    e = e34;
                                    i3 = 0;
                                    inputStream = null;
                                    uza.c("VastProcessor", e);
                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (((VastAd) h20Var3.c) != null) {
                                        return h20Var3;
                                    }
                                    yza.g((ArrayList) h20Var3.b, null);
                                    if (wrapperAdTag == null) {
                                        h20Var.d = a0bVar5;
                                    } else if (h20Var3.a) {
                                        a0bVar = (a0b) h20Var3.d;
                                        if (a0bVar != null) {
                                            a0bVar2 = a0bVar;
                                        } else {
                                            a0bVar2 = a0bVar6;
                                        }
                                        h20Var.a(wrapperAdTag, a0bVar2);
                                    } else {
                                        h20Var.a(wrapperAdTag, a0bVar5);
                                    }
                                    if (i2 == 0) {
                                        break;
                                        return h20Var;
                                    }
                                    if (stack.empty()) {
                                        stack2 = stack;
                                    } else {
                                        stack2 = stack;
                                        iSearch = stack2.search(adContentTag);
                                        while (i4 < iSearch) {
                                            stack2.pop();
                                        }
                                    }
                                    i7 = i2 + 1;
                                    i6 = 11;
                                } catch (ConnectTimeoutException e35) {
                                    e = e35;
                                    i3 = 0;
                                    inputStream = null;
                                    uza.c("VastProcessor", e);
                                    h20Var3.a(wrapperAdTag2, a0bVar8);
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (((VastAd) h20Var3.c) != null) {
                                        return h20Var3;
                                    }
                                    yza.g((ArrayList) h20Var3.b, null);
                                    if (wrapperAdTag == null) {
                                        h20Var.d = a0bVar5;
                                    } else if (h20Var3.a) {
                                        a0bVar = (a0b) h20Var3.d;
                                        if (a0bVar != null) {
                                            a0bVar2 = a0bVar;
                                        } else {
                                            a0bVar2 = a0bVar6;
                                        }
                                        h20Var.a(wrapperAdTag, a0bVar2);
                                    } else {
                                        h20Var.a(wrapperAdTag, a0bVar5);
                                    }
                                    if (i2 == 0) {
                                        break;
                                        return h20Var;
                                    }
                                    if (stack.empty()) {
                                        stack2 = stack;
                                    } else {
                                        stack2 = stack;
                                        iSearch = stack2.search(adContentTag);
                                        while (i4 < iSearch) {
                                            stack2.pop();
                                        }
                                    }
                                    i7 = i2 + 1;
                                    i6 = 11;
                                } catch (IOException e36) {
                                    e = e36;
                                    i3 = 0;
                                    inputStream = null;
                                } catch (Exception e37) {
                                    e = e37;
                                    i3 = 0;
                                    inputStream = null;
                                }
                            }
                            if (((VastAd) h20Var3.c) != null) {
                                return h20Var3;
                            }
                            yza.g((ArrayList) h20Var3.b, null);
                            if (wrapperAdTag == null) {
                                h20Var.d = a0bVar5;
                            } else if (h20Var3.a) {
                                a0bVar = (a0b) h20Var3.d;
                                if (a0bVar != null) {
                                    a0bVar2 = a0bVar;
                                } else {
                                    a0bVar2 = a0bVar6;
                                }
                                h20Var.a(wrapperAdTag, a0bVar2);
                            } else {
                                h20Var.a(wrapperAdTag, a0bVar5);
                            }
                            if (i2 == 0 && !wo1Var.b) {
                                break;
                            }
                        } else {
                            uza.b("VastProcessor", "VAST wrapping exceeded max limit of %d", 5);
                            h20Var3.a(wrapperAdTag2, a0b.g);
                        }
                        stack = stack2;
                        i3 = 0;
                        if (((VastAd) h20Var3.c) != null) {
                            return h20Var3;
                        }
                        yza.g((ArrayList) h20Var3.b, null);
                        if (wrapperAdTag == null) {
                            h20Var.d = a0bVar5;
                        } else if (h20Var3.a) {
                            a0bVar = (a0b) h20Var3.d;
                            if (a0bVar != null) {
                                a0bVar2 = a0bVar;
                            } else {
                                a0bVar2 = a0bVar6;
                            }
                            h20Var.a(wrapperAdTag, a0bVar2);
                        } else {
                            h20Var.a(wrapperAdTag, a0bVar5);
                        }
                        if (i2 == 0) {
                            break;
                            break;
                        }
                    }
                    if (stack.empty()) {
                        stack2 = stack;
                    } else {
                        stack2 = stack;
                        iSearch = stack2.search(adContentTag);
                        while (i4 < iSearch) {
                            stack2.pop();
                        }
                    }
                }
                stack = stack2;
                i3 = 0;
                if (stack.empty()) {
                    stack2 = stack;
                } else {
                    stack2 = stack;
                    iSearch = stack2.search(adContentTag);
                    while (i4 < iSearch) {
                        stack2.pop();
                    }
                }
            }
            i7 = i2 + 1;
            i6 = 11;
        }
        return h20Var;
    }

    @Override // defpackage.nl0
    public void c() {
        gl7 gl7Var = (gl7) this.d;
        byte[] bArr = jya.c;
        gl7Var.getClass();
        gl7Var.D(bArr, bArr.length);
    }

    @Override // defpackage.nl0
    public ml0 d(di3 di3Var, long j) {
        long j2;
        long position = di3Var.getPosition();
        int iMin = (int) Math.min(112800L, di3Var.getLength() - position);
        gl7 gl7Var = (gl7) this.d;
        gl7Var.C(iMin);
        di3Var.peekFully(gl7Var.a, 0, iMin);
        int i2 = gl7Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = C.TIME_UNSET;
        while (true) {
            if (gl7Var.a() < 188) {
                j2 = C.TIME_UNSET;
                break;
            }
            byte[] bArr = gl7Var.a;
            int i3 = gl7Var.b;
            while (true) {
                if (i3 >= i2) {
                    j2 = C.TIME_UNSET;
                    break;
                }
                byte b = bArr[i3];
                j2 = C.TIME_UNSET;
                if (b == 71) {
                    break;
                }
                i3++;
            }
            int i4 = i3 + 188;
            if (i4 > i2) {
                break;
            }
            long jP = ofa.P(gl7Var, i3, this.b);
            if (jP != j2) {
                long jB = ((sda) this.c).b(jP);
                if (jB > j) {
                    return j5 == j2 ? new ml0(-1, jB, position) : new ml0(0, C.TIME_UNSET, position + j4);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new ml0(0, C.TIME_UNSET, position + ((long) i3));
                }
                j4 = i3;
            }
            gl7Var.F(i4);
            j3 = i4;
        }
        return j5 != j2 ? new ml0(-2, j5, position + j3) : ml0.d;
    }

    public Object f(int i2) {
        switch (this.a) {
            case 12:
                SparseArray sparseArray = (SparseArray) this.c;
                if (this.b == -1) {
                    this.b = 0;
                }
                while (true) {
                    int i3 = this.b;
                    if (i3 <= 0 || i2 >= sparseArray.keyAt(i3)) {
                        break;
                    }
                    this.b--;
                }
                while (this.b < sparseArray.size() - 1 && i2 >= sparseArray.keyAt(this.b + 1)) {
                    this.b++;
                }
                return sparseArray.valueAt(this.b);
            default:
                SparseArray sparseArray2 = (SparseArray) this.c;
                if (this.b == -1) {
                    this.b = 0;
                }
                while (true) {
                    int i4 = this.b;
                    if (i4 <= 0 || i2 >= sparseArray2.keyAt(i4)) {
                        break;
                    }
                    this.b--;
                }
                while (this.b < sparseArray2.size() - 1 && i2 >= sparseArray2.keyAt(this.b + 1)) {
                    this.b++;
                }
                return sparseArray2.valueAt(this.b);
        }
    }

    public synchronized int g() {
        return ((LinkedHashMap) this.d).size();
    }

    public synchronized ArrayList h(kw3 kw3Var) {
        ArrayList arrayList;
        arrayList = new ArrayList(((LinkedHashMap) this.d).entrySet().size());
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (kw3Var.mo804apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public String i() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = this.b + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = ((Object[]) this.c)[i3];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                boolean zB = Intrinsics.b(serialDescriptor.getKind(), pz9.s);
                int[] iArr = (int[]) this.d;
                if (!zB) {
                    int i4 = iArr[i3];
                    if (i4 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.f(i4));
                    }
                } else if (iArr[i3] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i3]);
                    sb.append("]");
                }
            } else if (obj != yy5.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public synchronized int j() {
        return this.b;
    }

    public boolean k() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public cv9 l() {
        throw null;
    }

    public synchronized void o(Object obj, Object obj2) {
        Object objRemove = ((LinkedHashMap) this.d).remove(obj);
        this.b -= objRemove == null ? 0 : ((du4) this.c).a(objRemove);
        ((LinkedHashMap) this.d).put(obj, obj2);
        this.b += ((du4) this.c).a(obj2);
    }

    public synchronized Object p(Object obj) {
        Object objRemove;
        objRemove = ((LinkedHashMap) this.d).remove(obj);
        this.b -= objRemove == null ? 0 : ((du4) this.c).a(objRemove);
        return objRemove;
    }

    public synchronized ArrayList q(m48 m48Var) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (m48Var.mo804apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i2 = this.b;
                Object value = entry.getValue();
                this.b = i2 - (value == null ? 0 : ((du4) this.c).a(value));
                it.remove();
            }
        }
        return arrayList;
    }

    public List r(CharSequence charSequence) {
        charSequence.getClass();
        ph6 ph6Var = (ph6) this.d;
        ph6Var.getClass();
        f fVar = new f(ph6Var, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (fVar.hasNext()) {
            arrayList.add((String) fVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h
    public void reset() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h hVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h) this.c;
        int i2 = this.b;
        f0 f0Var = hVar.b;
        gn8 gn8VarA = d0.a(i2, hVar.a, null);
        f0Var.getClass();
        f0Var.k(null, gn8VarA);
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return i();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.iy9
    public void writeTo(OutputStream outputStream) throws IOException {
        Logger logger = (Logger) this.d;
        Level level = Level.CONFIG;
        kz5 kz5Var = new kz5(outputStream, logger, this.b);
        iz5 iz5Var = kz5Var.a;
        try {
            ((iy9) this.c).writeTo(kz5Var);
            iz5Var.close();
            outputStream.flush();
        } catch (Throwable th) {
            iz5Var.close();
            throw th;
        }
    }

    public wj1(int i2, ws1 ws1Var) {
        Object dVar;
        this.a = 21;
        ws1Var.getClass();
        this.b = i2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h hVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h(i2, ws1Var);
        this.c = hVar;
        k kVar = new k(hVar.c, 1);
        e0 e0Var = new e0(Long.MAX_VALUE);
        if (i2 == 0) {
            dVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c.a;
        } else {
            dVar = new d(i2);
        }
        this.d = e.u(kVar, ws1Var, e0Var, dVar);
    }

    public wj1(WatermarkParams$Algorithm watermarkParams$Algorithm, String str, int i2, WatermarkParams$Location watermarkParams$Location) {
        this.a = 20;
        watermarkParams$Algorithm.getClass();
        watermarkParams$Location.getClass();
        this.c = str;
        this.b = i2;
        this.d = watermarkParams$Location;
    }

    public wj1(yza yzaVar, DefaultMediaPicker defaultMediaPicker) {
        this.a = 17;
        this.b = 0;
        this.c = defaultMediaPicker;
        this.d = new Stack();
    }

    public wj1(URL url, int i2, Map map) {
        this.a = 10;
        url.getClass();
        this.c = url;
        this.b = i2;
        this.d = map;
    }

    public wj1(du4 du4Var) {
        this.a = 1;
        this.d = new LinkedHashMap();
        this.b = 0;
        this.c = du4Var;
    }

    public wj1(swa swaVar, Logger logger, int i2) {
        this.a = 6;
        Level level = Level.CONFIG;
        this.c = swaVar;
        this.d = logger;
        this.b = i2;
    }

    public wj1(gx8 gx8Var) {
        this.a = 12;
        this.c = new SparseArray();
        this.d = gx8Var;
        this.b = -1;
    }

    public wj1(gx8 gx8Var, byte b) {
        this.a = 13;
        this.c = new SparseArray();
        this.d = gx8Var;
        this.b = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj1(int i2, cy7 cy7Var, int i3) {
        this(i2, (i3 & 2) != 0 ? null : cy7Var, (Function0) null);
        this.a = 8;
    }

    public wj1(int i2, cy7 cy7Var, Function0 function0) {
        this.a = 8;
        this.b = i2;
        this.c = cy7Var;
        this.d = function0;
    }

    public wj1(Shader shader, ColorStateList colorStateList, int i2) {
        this.a = 0;
        this.c = shader;
        this.d = colorStateList;
        this.b = i2;
    }

    public wj1(int i2, sda sdaVar) {
        this.a = 16;
        this.b = i2;
        this.c = sdaVar;
        this.d = new gl7();
    }

    public wj1(z12 z12Var) {
        this.a = 2;
        j82 j82Var = new j82();
        j82Var.a = new nl4(7);
        this.d = j82Var;
        this.c = z12Var;
        this.b = 1;
    }

    public wj1(int i2, String str, lf8 lf8Var, rf8 rf8Var) {
        this.a = 9;
        this.b = i2;
        this.c = str;
        this.d = rf8Var;
    }

    public /* synthetic */ wj1(int i2) {
        this.a = i2;
    }

    public wj1(ph6 ph6Var) {
        this.a = 14;
        i51 i51Var = i51.d;
        this.d = ph6Var;
        this.c = i51Var;
        this.b = Integer.MAX_VALUE;
    }

    public wj1(h93 h93Var) {
        this.a = 3;
        this.d = ju1.a0(150, new oz6(this, 25));
        this.c = h93Var;
    }

    public wj1(b bVar, int i2, String str) {
        this.a = 7;
        this.c = bVar;
        this.b = i2;
        this.d = str;
    }
}
