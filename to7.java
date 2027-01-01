package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class to7 {
    public static final Set a = oz.Q(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.WRITE_SETTINGS", "android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission.REQUEST_INSTALL_PACKAGES", "android.permission.POST_NOTIFICATIONS", "android.permission.BODY_SENSORS_BACKGROUND"});
    public static final Map b;
    public static final Map c;
    public static final Map d;
    public static final Map e;

    static {
        Map mapH = b.h(new Pair("android.permission.READ_CALENDAR", "android.permission-group.CALENDAR"), new Pair("android.permission.WRITE_CALENDAR", "android.permission-group.CALENDAR"), new Pair("android.permission.READ_CALL_LOG", "android.permission-group.CALL_LOG"), new Pair("android.permission.WRITE_CALL_LOG", "android.permission-group.CALL_LOG"), new Pair("android.permission.PROCESS_OUTGOING_CALLS", "android.permission-group.CALL_LOG"), new Pair("android.permission.CAMERA", "android.permission-group.CAMERA"), new Pair("android.permission.READ_CONTACTS", "android.permission-group.CONTACTS"), new Pair("android.permission.WRITE_CONTACTS", "android.permission-group.CONTACTS"), new Pair("android.permission.GET_ACCOUNTS", "android.permission-group.CONTACTS"), new Pair("android.permission.ACCESS_FINE_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.ACCESS_COARSE_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.RECORD_AUDIO", "android.permission-group.MICROPHONE"), new Pair("android.permission.READ_PHONE_STATE", "android.permission-group.PHONE"), new Pair("android.permission.READ_PHONE_NUMBERS", "android.permission-group.PHONE"), new Pair("android.permission.CALL_PHONE", "android.permission-group.PHONE"), new Pair("android.permission.ANSWER_PHONE_CALLS", "android.permission-group.PHONE"), new Pair("com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission-group.PHONE"), new Pair("android.permission.USE_SIP", "android.permission-group.PHONE"), new Pair("android.permission.ACCEPT_HANDOVER", "android.permission-group.PHONE"), new Pair("android.permission.BODY_SENSORS", "android.permission-group.SENSORS"), new Pair("android.permission.ACTIVITY_RECOGNITION", "android.permission-group.ACTIVITY_RECOGNITION"), new Pair("android.permission.SEND_SMS", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_SMS", "android.permission-group.SMS"), new Pair("android.permission.READ_SMS", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_WAP_PUSH", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_MMS", "android.permission-group.SMS"), new Pair("android.permission.READ_EXTERNAL_STORAGE", "android.permission-group.STORAGE"), new Pair("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission-group.STORAGE"), new Pair("android.permission.ACCESS_MEDIA_LOCATION", "android.permission-group.STORAGE"));
        b = mapH;
        LinkedHashMap linkedHashMapR = b.r(t76.c(new Pair("android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission-group.STORAGE")));
        linkedHashMapR.putAll(mapH);
        Map mapP = b.p(linkedHashMapR);
        c = mapP;
        LinkedHashMap linkedHashMap = new LinkedHashMap(b.h(new Pair("android.permission.BLUETOOTH_SCAN", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BLUETOOTH_ADVERTISE", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BLUETOOTH_CONNECT", "android.permission-group.NEARBY_DEVICES")));
        linkedHashMap.putAll(mapP);
        Map mapP2 = b.p(linkedHashMap);
        d = mapP2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(b.h(new Pair("android.permission.READ_MEDIA_IMAGES", "android.permission-group.READ_MEDIA_VISUAL"), new Pair("android.permission.READ_MEDIA_VIDEO", "android.permission-group.READ_MEDIA_VISUAL"), new Pair("android.permission.READ_MEDIA_AUDIO", "android.permission-group.READ_MEDIA_AURAL"), new Pair("android.permission.POST_NOTIFICATIONS", "android.permission-group.NOTIFICATIONS"), new Pair("android.permission.NEARBY_WIFI_DEVICES", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BODY_SENSORS_BACKGROUND", "android.permission-group.SENSORS")));
        linkedHashMap2.putAll(mapP2);
        e = b.p(linkedHashMap2);
    }
}
