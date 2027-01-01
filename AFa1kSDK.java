package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AFa1kSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int $12 = 0;
    private static int $13 = 1;
    public static final Map AFInAppEventType;
    private static long afDebugLog;
    private static int afErrorLog;
    private static int afInfoLog;
    private static int afRDLog;
    private static byte[] d;
    public static final Map e;
    private static long force;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f713i;
    private static Object unregisterClient;
    private static long v;
    private static byte[] w;

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0030 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, int r8, int r9) {
        /*
            int r8 = 49 - r8
            byte[] r0 = com.appsflyer.internal.AFa1kSDK.$$a
            int r7 = 1184 - r7
            int r9 = r9 + 33
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L1f
            int r9 = com.appsflyer.internal.AFa1kSDK.$12
            int r9 = r9 + 99
            int r3 = r9 % 128
            com.appsflyer.internal.AFa1kSDK.$13 = r3
            int r9 = r9 % 2
            if (r9 == 0) goto L1d
            r9 = r7
            r3 = r8
            r4 = r2
            goto L3d
        L1d:
            r7 = 0
            throw r7
        L1f:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L23:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L30
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L30:
            r3 = r0[r9]
            int r5 = com.appsflyer.internal.AFa1kSDK.$13
            int r5 = r5 + 35
            int r5 = r5 % 128
            com.appsflyer.internal.AFa1kSDK.$12 = r5
            r6 = r9
            r9 = r7
            r7 = r6
        L3d:
            int r7 = r7 + 1
            int r3 = -r3
            int r9 = r9 + r3
            int r9 = r9 + (-1)
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r4
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1kSDK.$$c(int, int, int):java.lang.String");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 68581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    static {
        /*
            Method dump skipped, instruction units count: 6858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1kSDK.<clinit>():void");
    }

    private AFa1kSDK() {
    }

    public static int getCurrencyIso4217Code(Object obj) throws Throwable {
        int i2 = $10;
        int i3 = (i2 ^ 41) + ((i2 & 41) << 1);
        int i4 = i3 % 128;
        $11 = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        Object obj2 = unregisterClient;
        int i5 = (i4 + 95) % 128;
        $10 = i5;
        $11 = ((i5 & 115) + (i5 | 115)) % 128;
        try {
            byte[] bArr = $$a;
            return ((Integer) Class.forName($$c(595, bArr[13], bArr[62]), true, (ClassLoader) f713i).getMethod($$c(bArr[5], (byte) (-bArr[255]), (byte) (-bArr[585])), Object.class).invoke(obj2, obj)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int getMediationNetwork(int i2) throws Throwable {
        int i3 = $11;
        int i4 = ((i3 & 49) + (i3 | 49)) % 128;
        $10 = i4;
        Object obj = unregisterClient;
        $11 = (((i4 | 7) << 1) - (i4 ^ 7)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i2)};
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c(595, bArr[13], bArr[62]), true, (ClassLoader) f713i).getMethod($$c(bArr[135], (byte) (-bArr[510]), (byte) (-bArr[585])), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i5 = $11;
            int i6 = ((i5 | 57) << 1) - (i5 ^ 57);
            $10 = i6 % 128;
            if (i6 % 2 == 0) {
                return iIntValue;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void getRevenue(int i2, int i3) {
        $10 = ($11 + 69) % 128;
    }

    public static void init$0() {
        int i2 = $11;
        $10 = (((i2 | 83) << 1) - (i2 ^ 83)) % 128;
        byte[] bArr = new byte[1202];
        System.arraycopy("5Ð\u0003xò\tñ\u0002\u0005\u00045Æô\u0010ð\u0007þ\u0005ïDÉñ\u0010é\u0015þõ\u00066éÑ\u0010é\u0015þõ\u0006\fñ\u0003\u0002õ\u0010\u0015Þ\u000eýùôúó\u0001=Íðÿü\fùò\u0013òBÅúù\u000eò\u0003\fô<íúã0·%\u000eø÷ÿó\u0001>Ìðÿü\fùò\u0013òò\tñ\u0002\u0005\u00045ÌðÿAìÝî\nò\fôú$ëõ\f\u0003üí\u0002ÿ\föù2Ðÿ\u0003\u0002\u0005\u0001ì\nù\u0000ò\tñ\u0002\u0005\u00045ÌðÿAìÐÿ(Úü\f\u0000ôø\u0001ð*Ú\u0004ô\n\u0007ô*Ðÿ\u0003\u0002\u0005\u0001ì\nù\u0000\u0001ð-Üü\u0006ñ.Úö\u0001ð0Ó\nþ!áýú\u0002 Úö\u0001ð0áýú\u0002 ÚöÊ\u0002ì\u00121Ê\u0002ì\u00121\bê\u00142Äù@çÜü\u0006\bê\u00142Äù@¹\u0006ü\u000búö\bê\u00142Á\nò\u00068ÚÙ\u0005þ\u000e÷\u0001ð#Ý\u0002þ\nòýúó\nþ\u0005û\u0001ýú\u0002ò\tñ\u0002\u0005\u00045¾ûDëÌ\u000bü\u0007?Í\u0010òþ\tù\u0000\u000eøë\u0015úù\u0001ò\u0016ä\bô\u000e\u0014ù\u0015÷\bê\u00142Äù@äù\tÌ\u0014ýôû\nù\u0000í\u0002ÿ\föù\u001fêû\u0007\u0017ãüÿ\u0002õ\bê\u00142Äù@çÜü\u0006\u0015Ù\u0000\u0003ú\u0000 Þ\u0001\f\u0003óöüû\r\u0014ü\u0012÷Ííÿ\rð\u0000CËó\u0001=Íðÿü\fùò\u0013òBÅúù\u000eò\u0003\fô<È1\u0002Ë1ú\u0000Òý5Í/Ë-ÿÖ3\u0001ð!ìñ\u0003ù\u0002\u000eý\bê\u00142¿\bðEØ\u0002\u0005\u0001ð#îì\u000b\bê\u00142Äù@ëÌ\u000eÿ\u0000ò\f\u0000\u001aÚýú\u0000 Þ\u0001\f\u0003ó\bê\u00142Äù@äÚýú\u0000 Þ\u0001\f\u0003ó\bê\u00142Äù@éâì\u0012\u0017Úýú\u0000 Þ\u0001\f\u0003ó\f\u0003ü\u001dÐ\bÿò\bê\u00142Äù@ëÈ\u0004\u000e#Îÿ\u0010ç/Úýú\u0000 Þ\u0001\f\u0003óó\u0001>Ìðÿü\fùò\u0013òCÄúù\u000eò\u0003\fô=ìúÚ9º\"\u000eøó\u0001>Ìðÿü\fùò\u0013òCÄúù\u000eò\u0003\fô=ìúã0·%\u000eø÷ÿ\u0001ð0Í\u0002ÿ\fö\né/Õ\u0003:\u0001\u0000ùóÓ\nþ\u0007\u0001ø\f\u0003ü\rð!ì\u0003ü\u0014à\u0001ò\u0014û\u0013÷\u0004\bô\u000e\u0001ð-\u0001\bê\u00142Äù@çÜü\u0006 Þñ\u000fð\bøû\u0004üù\n\n\u0002ôõ\fý<ºù\u0005þ\u000e÷>éÞì1Üü\u0006ü\rü\u001fÞì\u0001ð2Þî\u0003\u0002ö\u0000\u000e\u0014îì\u000bþø\u0006ð\u000e\u0001ð0Ö\níÿ&Ü\rüþò\bê\u00142¸\u0000\nü=³\u0010øAÓðø&Úýú\u0000 Þ\u0001\f\u0003ó\u0001ð%èì\u0003.Öù\u0001ø\bê\u00142¸\u0000\nü=³\u0010øAÓðø*Öù\u0001ø\u0001ð éî\u0014\bê\u00142Äù@ëÈ\u0004\u000e#Îÿ\u0010ç)Ù\u0000\u0003ú\u0000 Þ\u0001\f\u0003ó\u0004,È\u0004\u000e#Îÿ\u0010ç\bê\u00142Äù@êÖüû\r\u0003þõ\u0006\u0002ôõ\fý<ºù\u0005þ\u000e÷>äÚ ç÷ýüø4Þì4Ö\níÿ&Ü\rüþò\bê\u00142¿\u0004ù@ëÈ\u0004\u000e\"Ì\u000eÿ\u0000ò\bê\u00142Á\nò\u00068êÖ\níÿ&Ü\rüþò\u0004\u0010ð\u0002ôõ\fý<ºù\u0005þ\u000e÷>ëàí\r Þì4Ö\níÿ&Ü\rüþò\u000eì\u000b\u001bâõþ\fì\nò\u0010\u0018â\u0006ï\u0010îø4Úö\f\u0001î\u0004ü\b\u0003ñ\fì\nò\u0010\u0018â\u0006ï\u0010îø(îì\u000b\"Ø\u0006÷\u0007öù\u0000\u0001ð0Ó\u0001ü\u0000\u0000\böù\u001fÚ\b\n\u0014÷\u0017÷ü\rü Ö\níÿó\u0001=Íðÿü\fùò\u0013òBÅúù\u000eò\u0003\fô<íúä/Å\u0017\u000eø&¯Ííÿ\rð\u0000CËó\u0001=Íðÿü\fùò\u0013òBÅúù\u000eò\u0003\fô<õ\u0000\u0003Í\u0002+\u0005ÿø\u0003ÿÑ,Ð3øÔ4\u0014ø\u0016÷¹þN¹\u0004ôÿ\t\u0000ý÷÷R³\u0006þñJú\u0004Ü\u0011ìî\u0010öø\u000f âì\u0012\u0001ð!ìî\u0010öø\u000f\u0001ð&ç\u0000ú\u0007ì\nù\u0000\u001fèðü\u0007ü\u0006".getBytes("ISO-8859-1"), 0, bArr, 0, 1202);
        $$a = bArr;
        $$b = 230;
        int i3 = $11;
        $10 = (((i3 | 71) << 1) - (i3 ^ 71)) % 128;
    }

    public static Object getMediationNetwork(int i2, char c, int i3) throws Throwable {
        int i4 = $11;
        Object obj = unregisterClient;
        $10 = (i4 + 5) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i2), Character.valueOf(c), Integer.valueOf(i3)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c(595, bArr[13], bArr[62]), true, (ClassLoader) f713i);
            String str$$c = $$c(bArr[347], bArr[586], bArr[198]);
            Class cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, cls2, Character.TYPE, cls2).invoke(obj, objArr);
            int i5 = $10;
            $11 = ((i5 & 9) + (i5 | 9)) % 128;
            return objInvoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
