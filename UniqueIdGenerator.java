package com.cms.ad.sdk.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import defpackage.do3;
import defpackage.oz;
import defpackage.s8a;
import defpackage.tka;
import defpackage.yz0;
import defpackage.zg0;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\u000bJ\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rJ\u0010\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020!J\u001a\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020\rJ&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020!0&2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020\rJ\u0010\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020.H\u0007J\u000e\u0010/\u001a\u00020\r2\u0006\u0010-\u001a\u00020.J\u0018\u00100\u001a\u00020\r2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010\u0018\u001a\u00020\rJ\u0010\u00101\u001a\u00020\r2\u0006\u0010-\u001a\u00020.H\u0007J\u0012\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u00020\rH\u0002J\u0010\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002J\u000e\u00106\u001a\u0002072\u0006\u0010-\u001a\u00020.J\u0006\u00108\u001a\u00020\rR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/cms/ad/sdk/util/UniqueIdGenerator;", "", "<init>", "()V", "defaultSnowflake", "Lcom/cms/ad/sdk/util/UniqueIdGenerator$SnowflakeIdWorker;", "getDefaultSnowflake", "()Lcom/cms/ad/sdk/util/UniqueIdGenerator$SnowflakeIdWorker;", "defaultSnowflake$delegate", "Lkotlin/Lazy;", "generateSnowflakeId", "", "generateSnowflakeIdString", "", "generateUUID", "generateCompactUUID", "generateUpperCaseUUID", "generateCompactUpperCaseUUID", "timestampSequence", "Ljava/util/concurrent/atomic/AtomicLong;", "lastTimestampMillis", "generateTimestampId", "generateTimestampIdLong", "generateIdWithPrefix", RequestParameters.PREFIX, "useSnowflake", "", "generateBusinessId", "businessType", "shortIdChars", "shortIdSequence", "generateShortId", "length", "", "performanceTest", "count", "type", "uniquenessTest", "Lkotlin/Pair;", "PREFS_NAME", "KEY_DEVICE_ID", "KEY_DEVICE_UUID", "cachedDeviceId", "cachedDeviceUUID", "getDeviceId", "context", "Landroid/content/Context;", "getDeviceUUID", "getDeviceIdWithPrefix", "getDeviceHardwareId", "generateDeviceIdFromInfo", "androidId", "md5", "input", "clearDeviceIdCache", "", "getDeviceInfoSummary", "SnowflakeIdWorker", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UniqueIdGenerator {

    @NotNull
    private static final String KEY_DEVICE_ID = "device_id";

    @NotNull
    private static final String KEY_DEVICE_UUID = "device_uuid";

    @NotNull
    private static final String PREFS_NAME = "cms_ad_sdk_device_id";

    @Nullable
    private static volatile String cachedDeviceId;

    @Nullable
    private static volatile String cachedDeviceUUID;
    private static long lastTimestampMillis;

    @NotNull
    public static final UniqueIdGenerator INSTANCE = new UniqueIdGenerator();

    /* JADX INFO: renamed from: defaultSnowflake$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy defaultSnowflake = a.b(new tka(2));

    @NotNull
    private static final AtomicLong timestampSequence = new AtomicLong(0);

    @NotNull
    private static final String shortIdChars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    @NotNull
    private static final AtomicLong shortIdSequence = new AtomicLong(0);

    private UniqueIdGenerator() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnowflakeIdWorker defaultSnowflake_delegate$lambda$0() {
        return new SnowflakeIdWorker(Process.myPid() & 31, Random.Default.nextLong(0L, 32L));
    }

    private final String generateDeviceIdFromInfo(String androidId) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.BRAND);
        sb.append(Build.MODEL);
        sb.append(Build.MANUFACTURER);
        sb.append(Build.DEVICE);
        sb.append(Build.PRODUCT);
        sb.append(Build.HARDWARE);
        sb.append(Build.BOARD);
        if (androidId.length() > 0) {
            sb.append(androidId);
        }
        return md5(sb.toString());
    }

    public static /* synthetic */ String generateDeviceIdFromInfo$default(UniqueIdGenerator uniqueIdGenerator, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return uniqueIdGenerator.generateDeviceIdFromInfo(str);
    }

    public static /* synthetic */ String generateIdWithPrefix$default(UniqueIdGenerator uniqueIdGenerator, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return uniqueIdGenerator.generateIdWithPrefix(str, z);
    }

    public static /* synthetic */ String generateShortId$default(UniqueIdGenerator uniqueIdGenerator, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 8;
        }
        return uniqueIdGenerator.generateShortId(i2);
    }

    private final SnowflakeIdWorker getDefaultSnowflake() {
        return (SnowflakeIdWorker) defaultSnowflake.getValue();
    }

    public static /* synthetic */ String getDeviceIdWithPrefix$default(UniqueIdGenerator uniqueIdGenerator, Context context, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "device";
        }
        return uniqueIdGenerator.getDeviceIdWithPrefix(context, str);
    }

    private final String md5(String input) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bytes = input.getBytes(Charsets.UTF_8);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            return oz.E(bArrDigest, "", new s8a(23), 30);
        } catch (Exception unused) {
            String string = UUID.randomUUID().toString();
            string.getClass();
            return d.u(string, "-", "", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence md5$lambda$0(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }

    public static /* synthetic */ long performanceTest$default(UniqueIdGenerator uniqueIdGenerator, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = DefaultOggSeeker.MATCH_BYTE_RANGE;
        }
        if ((i3 & 2) != 0) {
            str = "snowflake";
        }
        return uniqueIdGenerator.performanceTest(i2, str);
    }

    public static /* synthetic */ Pair uniquenessTest$default(UniqueIdGenerator uniqueIdGenerator, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = DefaultOggSeeker.MATCH_BYTE_RANGE;
        }
        if ((i3 & 2) != 0) {
            str = "snowflake";
        }
        return uniqueIdGenerator.uniquenessTest(i2, str);
    }

    public final void clearDeviceIdCache(@NotNull Context context) {
        context.getClass();
        synchronized (this) {
            cachedDeviceId = null;
            cachedDeviceUUID = null;
            context.getSharedPreferences(PREFS_NAME, 0).edit().clear().apply();
            Unit unit = Unit.a;
        }
    }

    @NotNull
    public final String generateBusinessId(@NotNull String businessType) {
        businessType.getClass();
        return businessType + '_' + generateTimestampId();
    }

    @NotNull
    public final String generateCompactUUID() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return d.u(string, "-", "", false);
    }

    @NotNull
    public final String generateCompactUpperCaseUUID() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        String upperCase = d.u(string, "-", "", false).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    @NotNull
    public final String generateIdWithPrefix(@NotNull String prefix, boolean useSnowflake) {
        prefix.getClass();
        return yz0.f('_', prefix, useSnowflake ? generateSnowflakeIdString() : generateCompactUUID());
    }

    @NotNull
    public final synchronized String generateShortId(int length) {
        StringBuilder sb;
        try {
            long jCurrentTimeMillis = (System.currentTimeMillis() << 20) | (shortIdSequence.incrementAndGet() & 1048575);
            sb = new StringBuilder(length);
            for (int i2 = 0; i2 < length; i2++) {
                sb.append(shortIdChars.charAt((int) (jCurrentTimeMillis % 62)));
                jCurrentTimeMillis /= 62;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public final long generateSnowflakeId() {
        return getDefaultSnowflake().nextId();
    }

    @NotNull
    public final String generateSnowflakeIdString() {
        return getDefaultSnowflake().nextIdString();
    }

    @NotNull
    public final synchronized String generateTimestampId() {
        long jCurrentTimeMillis;
        long jIncrementAndGet;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis == lastTimestampMillis) {
                jIncrementAndGet = timestampSequence.incrementAndGet() % 1000000;
            } else {
                lastTimestampMillis = jCurrentTimeMillis;
                timestampSequence.set(0L);
                jIncrementAndGet = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return String.format("%d%06d", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis), Long.valueOf(jIncrementAndGet)}, 2));
    }

    public final synchronized long generateTimestampIdLong() {
        long jCurrentTimeMillis;
        long jIncrementAndGet;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis == lastTimestampMillis) {
                jIncrementAndGet = timestampSequence.incrementAndGet() % 1000000;
            } else {
                lastTimestampMillis = jCurrentTimeMillis;
                jIncrementAndGet = 0;
                timestampSequence.set(0L);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (jCurrentTimeMillis * 1000000) + jIncrementAndGet;
    }

    @NotNull
    public final String generateUUID() {
        return do3.d();
    }

    @NotNull
    public final String generateUpperCaseUUID() {
        String upperCase = do3.d().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    @SuppressLint({"HardwareIds"})
    @NotNull
    public final String getDeviceHardwareId(@NotNull Context context) {
        String str = "";
        context.getClass();
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string != null) {
                str = string;
            }
        } catch (Exception unused) {
        }
        return generateDeviceIdFromInfo(str);
    }

    @SuppressLint({"HardwareIds"})
    @NotNull
    public final String getDeviceId(@NotNull Context context) {
        String strGenerateDeviceIdFromInfo$default;
        context.getClass();
        String str = cachedDeviceId;
        if (str != null) {
            return str;
        }
        synchronized (this) {
            String str2 = cachedDeviceId;
            if (str2 != null) {
                return str2;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
            String string = sharedPreferences.getString(KEY_DEVICE_ID, null);
            if (string == null || string.length() == 0) {
                try {
                    strGenerateDeviceIdFromInfo$default = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (strGenerateDeviceIdFromInfo$default == null || strGenerateDeviceIdFromInfo$default.length() <= 0 || strGenerateDeviceIdFromInfo$default.equals("9774d56d682e549c")) {
                        strGenerateDeviceIdFromInfo$default = null;
                    }
                } catch (Exception unused) {
                }
                if (strGenerateDeviceIdFromInfo$default == null || strGenerateDeviceIdFromInfo$default.length() == 0) {
                    strGenerateDeviceIdFromInfo$default = generateDeviceIdFromInfo$default(INSTANCE, null, 1, null);
                }
                string = strGenerateDeviceIdFromInfo$default;
                sharedPreferences.edit().putString(KEY_DEVICE_ID, string).apply();
            }
            cachedDeviceId = string;
            return string;
        }
    }

    @NotNull
    public final String getDeviceIdWithPrefix(@NotNull Context context, @NotNull String prefix) {
        context.getClass();
        prefix.getClass();
        return prefix + '_' + getDeviceId(context);
    }

    @NotNull
    public final String getDeviceInfoSummary() {
        StringBuilder sb = new StringBuilder("Device Info:\n");
        sb.append("  Brand: " + Build.BRAND);
        sb.append('\n');
        sb.append("  Model: " + Build.MODEL);
        sb.append('\n');
        sb.append("  Manufacturer: " + Build.MANUFACTURER);
        sb.append('\n');
        sb.append("  Device: " + Build.DEVICE);
        sb.append('\n');
        sb.append("  Product: " + Build.PRODUCT);
        sb.append('\n');
        sb.append("  Hardware: " + Build.HARDWARE);
        sb.append('\n');
        sb.append("  Board: " + Build.BOARD);
        sb.append('\n');
        sb.append("  Android Version: " + Build.VERSION.RELEASE);
        sb.append('\n');
        sb.append("  SDK Int: " + Build.VERSION.SDK_INT);
        sb.append('\n');
        return sb.toString();
    }

    @NotNull
    public final String getDeviceUUID(@NotNull Context context) {
        context.getClass();
        String str = cachedDeviceUUID;
        if (str != null) {
            return str;
        }
        synchronized (this) {
            try {
                String str2 = cachedDeviceUUID;
                if (str2 != null) {
                    return str2;
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
                String string = sharedPreferences.getString(KEY_DEVICE_UUID, null);
                if (string == null || string.length() == 0) {
                    string = UUID.randomUUID().toString();
                    sharedPreferences.edit().putString(KEY_DEVICE_UUID, string).apply();
                }
                cachedDeviceUUID = string;
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final long performanceTest(int count, @NotNull String type) {
        type.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String lowerCase = type.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int i2 = 0;
        switch (lowerCase.hashCode()) {
            case -30181550:
                if (lowerCase.equals("snowflake")) {
                    while (i2 < count) {
                        INSTANCE.generateSnowflakeId();
                        i2++;
                    }
                    return System.currentTimeMillis() - jCurrentTimeMillis;
                }
                break;
            case 3601339:
                if (lowerCase.equals("uuid")) {
                    while (i2 < count) {
                        INSTANCE.generateUUID();
                        i2++;
                    }
                    return System.currentTimeMillis() - jCurrentTimeMillis;
                }
                break;
            case 55126294:
                if (lowerCase.equals("timestamp")) {
                    while (i2 < count) {
                        INSTANCE.generateTimestampId();
                        i2++;
                    }
                    return System.currentTimeMillis() - jCurrentTimeMillis;
                }
                break;
            case 109413500:
                if (lowerCase.equals("short")) {
                    for (int i3 = 0; i3 < count; i3++) {
                        generateShortId$default(INSTANCE, 0, 1, null);
                    }
                    return System.currentTimeMillis() - jCurrentTimeMillis;
                }
                break;
        }
        zg0.p("Unknown type: ".concat(type));
        return 0L;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Pair<Boolean, Integer> uniquenessTest(int count, @NotNull String type) {
        String strGenerateSnowflakeIdString;
        type.getClass();
        HashSet hashSet = new HashSet(count);
        for (int i2 = 0; i2 < count; i2++) {
            String lowerCase = type.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -30181550:
                    if (!lowerCase.equals("snowflake")) {
                        zg0.p("Unknown type: ".concat(type));
                        return null;
                    }
                    strGenerateSnowflakeIdString = INSTANCE.generateSnowflakeIdString();
                    break;
                    break;
                case 3601339:
                    if (!lowerCase.equals("uuid")) {
                        zg0.p("Unknown type: ".concat(type));
                        return null;
                    }
                    strGenerateSnowflakeIdString = INSTANCE.generateUUID();
                    break;
                    break;
                case 55126294:
                    if (!lowerCase.equals("timestamp")) {
                        zg0.p("Unknown type: ".concat(type));
                        return null;
                    }
                    strGenerateSnowflakeIdString = INSTANCE.generateTimestampId();
                    break;
                    break;
                case 109413500:
                    if (!lowerCase.equals("short")) {
                        zg0.p("Unknown type: ".concat(type));
                        return null;
                    }
                    strGenerateSnowflakeIdString = generateShortId$default(INSTANCE, 0, 1, null);
                    break;
                    break;
                default:
                    zg0.p("Unknown type: ".concat(type));
                    return null;
            }
            hashSet.add(strGenerateSnowflakeIdString);
        }
        int size = count - hashSet.size();
        return new Pair<>(Boolean.valueOf(size == 0), Integer.valueOf(size));
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/util/UniqueIdGenerator$SnowflakeIdWorker;", "", "workerId", "", "datacenterId", "<init>", "(JJ)V", "sequence", "Ljava/util/concurrent/atomic/AtomicLong;", "lastTimestamp", "timeOffset", "nextId", "nextIdString", "", "currentTime", "waitNextMillis", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SnowflakeIdWorker {
        private static final long DATACENTER_ID_BITS = 5;
        private static final long DATACENTER_ID_SHIFT = 17;
        private static final long MAX_DATACENTER_ID = 31;
        private static final long MAX_SEQUENCE = 4095;
        private static final long MAX_WORKER_ID = 31;
        private static final long SEQUENCE_BITS = 12;
        private static final long START_TIMESTAMP = 1704067200000L;
        private static final long TIMESTAMP_SHIFT = 22;
        private static final long WORKER_ID_BITS = 5;
        private static final long WORKER_ID_SHIFT = 12;
        private final long datacenterId;
        private long lastTimestamp;

        @NotNull
        private final AtomicLong sequence;
        private final long timeOffset;
        private final long workerId;

        public SnowflakeIdWorker(long j, long j2) {
            this.workerId = j;
            this.datacenterId = j2;
            this.sequence = new AtomicLong(0L);
            this.lastTimestamp = -1L;
            this.timeOffset = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            if (0 > j || j >= 32) {
                zg0.p("workerId must be between 0 and 31");
                throw null;
            }
            if (0 > j2 || j2 >= 32) {
                zg0.p("datacenterId must be between 0 and 31");
                throw null;
            }
        }

        private final long currentTime() {
            return SystemClock.elapsedRealtime() + this.timeOffset;
        }

        private final long waitNextMillis(long lastTimestamp) {
            long jCurrentTime = currentTime();
            while (jCurrentTime <= lastTimestamp) {
                jCurrentTime = currentTime();
            }
            return jCurrentTime;
        }

        public final synchronized long nextId() {
            long jCurrentTime;
            try {
                jCurrentTime = currentTime();
                long j = this.lastTimestamp;
                if (jCurrentTime < j) {
                    jCurrentTime = j;
                }
                AtomicLong atomicLong = this.sequence;
                if (jCurrentTime != j) {
                    atomicLong.set(0L);
                } else if ((atomicLong.incrementAndGet() & MAX_SEQUENCE) == 0) {
                    jCurrentTime = waitNextMillis(this.lastTimestamp);
                    this.sequence.set(0L);
                }
                this.lastTimestamp = jCurrentTime;
            } catch (Throwable th) {
                throw th;
            }
            return ((jCurrentTime - START_TIMESTAMP) << TIMESTAMP_SHIFT) | (this.datacenterId << DATACENTER_ID_SHIFT) | (this.workerId << 12) | this.sequence.get();
        }

        @NotNull
        public final String nextIdString() {
            return String.valueOf(nextId());
        }

        public SnowflakeIdWorker() {
            this(0L, 0L, 3, null);
        }

        public /* synthetic */ SnowflakeIdWorker(long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1L : j, (i2 & 2) != 0 ? 1L : j2);
        }
    }
}
