package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import com.tapjoy.TJAdUnitConstants;
import defpackage.c39;
import defpackage.d39;
import defpackage.dd1;
import defpackage.i39;
import defpackage.l8c;
import defpackage.o29;
import defpackage.oz;
import defpackage.p29;
import defpackage.q29;
import defpackage.z29;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.IntRange;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public boolean a = true;
    public final MovieEntity b;
    public final z29 c;
    public final int d;
    public final int e;
    public List f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SoundPool f2432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2433i;
    public final File j;
    public Function0 k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    public d(MovieEntity movieEntity, File file) {
        ?? arrayList;
        this.c = new z29(0.0d, 0.0d);
        this.d = 15;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f = emptyList;
        this.g = emptyList;
        this.f2433i = new HashMap();
        this.j = file;
        this.b = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            Float f = movieParams.viewBoxWidth;
            double dFloatValue = f != null ? f.floatValue() : 0.0f;
            Float f2 = movieParams.viewBoxHeight;
            this.c = new z29(dFloatValue, f2 != null ? f2.floatValue() : 0.0f);
            Integer num = movieParams.fps;
            this.d = num != null ? num.intValue() : 20;
            Integer num2 = movieParams.frames;
            this.e = num2 != null ? num2.intValue() : 0;
        }
        try {
            b(movieEntity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        List<SpriteEntity> list = movieEntity.sprites;
        if (list != null) {
            List<SpriteEntity> list2 = list;
            arrayList = new ArrayList(dd1.o(list2, 10));
            for (SpriteEntity spriteEntity : list2) {
                spriteEntity.getClass();
                arrayList.add(new i39(spriteEntity));
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        this.f = arrayList;
    }

    public final String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        File file = this.j;
        sb.append(file.getAbsolutePath());
        sb.append("/");
        sb.append(str);
        String string = sb.toString();
        String strConcat = string.concat(".png");
        String str3 = file.getAbsolutePath() + "/" + str2 + ".png";
        if (new File(string).exists()) {
            return string;
        }
        if (new File(strConcat).exists()) {
            return strConcat;
        }
        return new File(str3).exists() ? str3 : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> setEntrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ?? byteArray = ((ByteString) entry.getValue()).toByteArray();
            byteArray.getClass();
            if (byteArray.length >= 4) {
                List listJ = oz.J(byteArray, new IntRange(0, 3, 1));
                if (((Number) listJ.get(0)).byteValue() != 73 || ((Number) listJ.get(1)).byteValue() != 68 || ((Number) listJ.get(2)).byteValue() != 51) {
                    String strUtf8 = ((ByteString) entry.getValue()).utf8();
                    strUtf8.getClass();
                    Object key = entry.getKey();
                    key.getClass();
                    String strA = a(strUtf8, (String) key);
                    Bitmap bitmapQ = p29.r.q(byteArray);
                    if (bitmapQ == null) {
                        bitmapQ = p29.s.q(strA);
                    }
                    if (bitmapQ != null) {
                        Object key2 = entry.getKey();
                        key2.getClass();
                        this.f2433i.put(key2, bitmapQ);
                    }
                }
            }
        }
    }

    public final void c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("images");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObjectOptJSONObject.get(next).toString();
                next.getClass();
                String strA = a(string, next);
                if (strA.length() == 0) {
                    return;
                }
                String strU = kotlin.text.d.u(next, ".matte", "", false);
                Bitmap bitmapQ = p29.s.q(strA);
                if (bitmapQ != null) {
                    this.f2433i.put(strU, bitmapQ);
                }
            }
        }
    }

    public final void d(Function0 function0) throws IOException {
        SoundPool soundPoolBuild;
        File file;
        Set<Map.Entry<String, ByteString>> setEntrySet;
        this.k = function0;
        MovieEntity movieEntity = this.b;
        if (movieEntity == null) {
            function0.invoke();
            return;
        }
        Function0<Unit> function1 = new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAVideoEntity$prepare$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m499invoke() {
                Function0 function2 = this.this$0.k;
                if (function2 != null) {
                    function2.invoke();
                } else {
                    Intrinsics.h("mCallback");
                    throw null;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m499invoke();
                return Unit.a;
            }
        };
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            function1.invoke();
            return;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        int i2 = c39.a;
        try {
            SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
            List<AudioEntity> list2 = movieEntity.audios;
            list2.getClass();
            int size = list2.size();
            if (12 <= size) {
                size = 12;
            }
            soundPoolBuild = audioAttributes.setMaxStreams(size).build();
        } catch (Exception unused) {
            soundPoolBuild = null;
        }
        this.f2432h = soundPoolBuild;
        if (soundPoolBuild != null) {
            soundPoolBuild.setOnLoadCompleteListener(new d39(ref$IntRef, movieEntity, function1));
        }
        HashMap map = new HashMap();
        Map<String, ByteString> map2 = movieEntity.images;
        if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                byteArray.getClass();
                if (byteArray.length >= 4) {
                    List listJ = oz.J(byteArray, new IntRange(0, 3, 1));
                    if (((Number) listJ.get(0)).byteValue() == 73 && ((Number) listJ.get(1)).byteValue() == 68 && ((Number) listJ.get(2)).byteValue() == 51) {
                        str.getClass();
                        map.put(str, byteArray);
                    } else if (((Number) listJ.get(0)).byteValue() == -1 && ((Number) listJ.get(1)).byteValue() == -5 && ((Number) listJ.get(2)).byteValue() == -108) {
                        str.getClass();
                        map.put(str, byteArray);
                    }
                }
            }
        }
        HashMap map3 = new HashMap();
        if (map.size() > 0) {
            for (Map.Entry entry2 : map.entrySet()) {
                SVGACache$Type sVGACache$Type = q29.a;
                String str2 = (String) entry2.getKey();
                str2.getClass();
                File file2 = new File(q29.e() + str2 + ".mp3");
                Object key = entry2.getKey();
                File file3 = file2.exists() ? file2 : null;
                if (file3 != null) {
                    file2 = file3;
                } else {
                    byte[] bArr = (byte[]) entry2.getValue();
                    file2.createNewFile();
                    new FileOutputStream(file2).write(bArr);
                }
                map3.put(key, file2);
            }
        }
        if (map3.size() == 0) {
            function1.invoke();
            return;
        }
        List<AudioEntity> list3 = movieEntity.audios;
        ArrayList arrayList = new ArrayList(dd1.o(list3, 10));
        for (AudioEntity audioEntity : list3) {
            audioEntity.getClass();
            o29 o29Var = new o29(audioEntity);
            Integer num = audioEntity.startTime;
            double dIntValue = num != null ? num.intValue() : 0;
            Integer num2 = audioEntity.totalTime;
            double dIntValue2 = num2 != null ? num2.intValue() : 0;
            if (((int) dIntValue2) != 0 && (file = (File) map3.get(audioEntity.audioKey)) != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    double dAvailable = fileInputStream.available();
                    long j = (long) ((dIntValue / dIntValue2) * dAvailable);
                    int i3 = c39.a;
                    SoundPool soundPool = this.f2432h;
                    o29Var.c = soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) dAvailable, 1)) : null;
                    Unit unit = Unit.a;
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileInputStream, th);
                        throw th2;
                    }
                }
            }
            arrayList.add(o29Var);
        }
        this.g = arrayList;
    }

    public d(File file, JSONObject jSONObject) {
        this.c = new z29(0.0d, 0.0d);
        this.d = 15;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f = emptyList;
        this.g = emptyList;
        this.f2433i = new HashMap();
        this.j = file;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("movie");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("viewBox");
            if (jSONObjectOptJSONObject2 != null) {
                this.c = new z29(jSONObjectOptJSONObject2.optDouble(TJAdUnitConstants.String.WIDTH, 0.0d), jSONObjectOptJSONObject2.optDouble(TJAdUnitConstants.String.HEIGHT, 0.0d));
            }
            this.d = jSONObjectOptJSONObject.optInt("fps", 20);
            this.e = jSONObjectOptJSONObject.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_FRAME_ADS, 0);
            try {
                c(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sprites");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject3 != null) {
                        arrayList.add(new i39(jSONObjectOptJSONObject3));
                    }
                }
            }
            this.f = CollectionsKt.q0(arrayList);
        }
    }
}
