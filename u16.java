package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.b;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u16 {
    public final WeakReference a;
    public boolean b;
    public String c;
    public ImageView.ScaleType d;
    public String e;
    public Boolean f;
    public Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ReadableArray f4247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ReadableArray f4248i;
    public RenderMode j;
    public Integer k;
    public String l;
    public String m;
    public String n;
    public Float o;
    public Boolean p;
    public Boolean q;
    public Float r;

    public u16(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.getClass();
        this.a = new WeakReference(lottieAnimationView);
        lottieAnimationView.setFontAssetDelegate(new t16(lottieAnimationView));
    }

    public final void a() {
        int iIntValue;
        Collection collectionL0;
        Object objH;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.a.get();
        if (lottieAnimationView == null) {
            return;
        }
        b bVar = lottieAnimationView.e;
        ReadableArray readableArray = this.f4248i;
        if (readableArray != null && readableArray.size() > 0) {
            k9a k9aVar = new k9a(lottieAnimationView);
            int size = readableArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = readableArray.getMap(i2);
                if (map != null) {
                    k9aVar.a.put(map.getString("find"), map.getString("replace"));
                    LottieAnimationView lottieAnimationView2 = k9aVar.b;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.invalidate();
                    }
                }
            }
            lottieAnimationView.setTextDelegate(k9aVar);
        }
        String str = this.l;
        if (str != null) {
            lottieAnimationView.l(new ByteArrayInputStream(str.getBytes()), String.valueOf(str.hashCode()));
            this.l = null;
        }
        String str2 = this.m;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                lottieAnimationView.l(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                lottieAnimationView.n(str2, String.valueOf(str2.hashCode()));
            }
            this.m = null;
        }
        String str3 = this.n;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                lottieAnimationView.m(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.n = null;
                return;
            }
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Uri.parse(str3).getScheme());
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = null;
            }
            String str4 = (String) objH;
            if (str4 != null) {
                if (str4.equals("file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        lottieAnimationView.m(new ZipInputStream(new FileInputStream(new File(path))), String.valueOf(str3.hashCode()));
                    }
                } else {
                    lottieAnimationView.setAnimationFromUrl(str3);
                }
                this.n = null;
                return;
            }
            int identifier = lottieAnimationView.getResources().getIdentifier(str3, "raw", lottieAnimationView.getContext().getPackageName());
            if (identifier == 0) {
                xi3.f("ReactNative", "Animation for " + str3 + " was not found in raw resources");
                return;
            }
            lottieAnimationView.setAnimation(identifier);
            this.b = false;
            this.n = null;
        }
        if (this.b) {
            lottieAnimationView.setAnimation(this.c);
            this.b = false;
        }
        Float f = this.o;
        if (f != null) {
            lottieAnimationView.setProgress(f.floatValue());
            this.o = null;
        }
        Boolean bool = this.p;
        if (bool != null) {
            lottieAnimationView.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.p = null;
        }
        Boolean bool2 = this.q;
        if (bool2 != null && bool2.booleanValue() && !bVar.j()) {
            lottieAnimationView.i();
        }
        Float f2 = this.r;
        if (f2 != null) {
            lottieAnimationView.setSpeed(f2.floatValue());
            this.r = null;
        }
        ImageView.ScaleType scaleType = this.d;
        if (scaleType != null) {
            lottieAnimationView.setScaleType(scaleType);
            this.d = null;
        }
        RenderMode renderMode = this.j;
        if (renderMode != null) {
            lottieAnimationView.setRenderMode(renderMode);
            this.j = null;
        }
        Integer num = this.k;
        if (num != null) {
            lottieAnimationView.setLayerType(num.intValue(), null);
        }
        String str5 = this.e;
        if (str5 != null) {
            lottieAnimationView.setImageAssetsFolder(str5);
            this.e = null;
        }
        Boolean bool3 = this.f;
        if (bool3 != null) {
            lottieAnimationView.f(bool3.booleanValue());
            this.f = null;
        }
        Boolean bool4 = this.g;
        if (bool4 != null) {
            lottieAnimationView.setSafeMode(bool4.booleanValue());
            this.g = null;
        }
        ReadableArray readableArray2 = this.f4247h;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ReadableMap map2 = readableArray2.getMap(i3);
            if (map2 != null) {
                if (map2.getType(TtmlNode.ATTR_TTS_COLOR) == ReadableType.Map) {
                    ReadableMap map3 = map2.getMap(TtmlNode.ATTR_TTS_COLOR);
                    Context context = lottieAnimationView.getContext();
                    context.getClass();
                    Integer color = ColorPropConverter.getColor(map3, context);
                    iIntValue = color != null ? color.intValue() : 0;
                } else {
                    iIntValue = map2.getInt(TtmlNode.ATTR_TTS_COLOR);
                }
                String strI = do3.i(map2.getString("keypath"), ".**");
                String strQuote = Pattern.quote(".");
                strQuote.getClass();
                List<String> listSplit = new Regex(strQuote).split(strI, 0);
                if (listSplit.isEmpty()) {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    } else {
                        collectionL0 = EmptyList.INSTANCE;
                        break;
                    }
                }
                String[] strArr = (String[]) collectionL0.toArray(new String[0]);
                bVar.a(new xl5((String[]) Arrays.copyOf(strArr, strArr.length)), q26.F, new j72(new kl9(iIntValue)));
            }
        }
    }
}
