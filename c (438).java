package com.fingerprintjs.android.fingerprint.info_providers;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import defpackage.gf8;
import defpackage.zb6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final MediaCodecList a;

    public c(MediaCodecList mediaCodecList) {
        this.a = mediaCodecList;
    }

    public final List a() {
        Object objR = gf8.R(1000L, new Function0<List<? extends zb6>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProviderImpl$codecsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<zb6> invoke() {
                MediaCodecList mediaCodecList = this.this$0.a;
                mediaCodecList.getClass();
                MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
                codecInfos.getClass();
                ArrayList arrayList = new ArrayList(codecInfos.length);
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    mediaCodecInfo.getClass();
                    String name = mediaCodecInfo.getName();
                    name.getClass();
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    supportedTypes.getClass();
                    ArrayList arrayList2 = new ArrayList(supportedTypes.length);
                    for (String str : supportedTypes) {
                        arrayList2.add(String.valueOf(str));
                    }
                    arrayList.add(new zb6(name, arrayList2));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }
}
