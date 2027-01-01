package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.StateSet;
import android.util.Xml;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.b;
import androidx.compose.runtime.d;
import androidx.compose.ui.layout.c;
import androidx.compose.ui.node.a;
import androidx.compose.ui.platform.h;
import androidx.compose.ui.platform.i;
import androidx.compose.ui.unit.LayoutDirection;
import com.applovin.sdk.AppLovinEventParameters;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w34 {
    public static ds8 a;
    public static do7 c;
    public static final Object b = new Object();
    public static final int[] d = {R.attr.state_pressed};
    public static final int[] e = {R.attr.state_focused};
    public static final int[] f = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4449h = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f4450i = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_buyer_stage", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] j = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_cbs", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] k = {"items"};
    public static final String[] l = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_cbs", "discount", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    public static void A(Context context, Function1 function1) {
        context.getClass();
        WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
        function1.invoke(webPageParams);
        Intent intent = new Intent(context, (Class<?>) RewardWebActivity.class);
        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static final bm6 B(bm6 bm6Var, Function1 function1) {
        bm6Var.getClass();
        return bm6Var.w(new je7(function1, i.a));
    }

    public static void C(k1a k1aVar, int i2, xo1 xo1Var) {
        long eventTime = k1aVar.getEventTime(i2);
        List cues = k1aVar.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i2 == k1aVar.getEventTimeCount() - 1) {
            g0.e();
            return;
        }
        long eventTime2 = k1aVar.getEventTime(i2 + 1) - k1aVar.getEventTime(i2);
        if (eventTime2 > 0) {
            xo1Var.accept(new gx1(cues, eventTime, eventTime2));
        }
    }

    public static void D(Context context, String str) {
        synchronized (b) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument(C.UTF8_NAME, Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "locales");
                    xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                    xmlSerializerNewSerializer.endTag(null, "locales");
                    xmlSerializerNewSerializer.endDocument();
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
            }
        }
    }

    public static void E(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static ArrayList F(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                vb3 vb3Var = new vb3();
                vb3Var.a = null;
                vb3Var.b = null;
                vb3Var.c = null;
                vb3Var.d = null;
                vb3Var.e = null;
                vb3Var.f = null;
                vb3Var.g = null;
                vb3Var.f4370h = null;
                vb3Var.f4371i = null;
                vb3Var.j = null;
                vb3Var.k = null;
                vb3Var.l = null;
                vb3Var.m = null;
                vb3Var.n = null;
                vb3Var.o = null;
                vb3Var.p = null;
                vb3Var.q = null;
                vb3Var.r = null;
                vb3Var.s = null;
                vb3Var.t = null;
                vb3Var.u = null;
                vb3Var.v = null;
                vb3Var.w = null;
                vb3Var.x = null;
                vb3Var.y = null;
                vb3Var.z = null;
                vb3Var.A = null;
                vb3Var.B = null;
                vb3Var.C = null;
                int columnIndex = cursor.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                if (columnIndex != -1) {
                    vb3Var.a = Long.valueOf(cursor.getLong(columnIndex));
                }
                int columnIndex2 = cursor.getColumnIndex("calendar_id");
                if (columnIndex2 != -1) {
                    vb3Var.b = Long.valueOf(cursor.getLong(columnIndex2));
                }
                int columnIndex3 = cursor.getColumnIndex("title");
                if (columnIndex3 != -1) {
                    vb3Var.c = cursor.getString(columnIndex3);
                }
                int columnIndex4 = cursor.getColumnIndex("eventLocation");
                if (columnIndex4 != -1) {
                    vb3Var.d = cursor.getString(columnIndex4);
                }
                int columnIndex5 = cursor.getColumnIndex(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
                if (columnIndex5 != -1) {
                    vb3Var.e = cursor.getString(columnIndex5);
                }
                int columnIndex6 = cursor.getColumnIndex("eventTimezone");
                if (columnIndex6 != -1) {
                    vb3Var.k = cursor.getString(columnIndex6);
                }
                int columnIndex7 = cursor.getColumnIndex("rrule");
                if (columnIndex7 != -1) {
                    vb3Var.q = cursor.getString(columnIndex7);
                }
                int columnIndex8 = cursor.getColumnIndex("rdate");
                if (columnIndex8 != -1) {
                    vb3Var.r = cursor.getString(columnIndex8);
                }
                int columnIndex9 = cursor.getColumnIndex("exrule");
                if (columnIndex9 != -1) {
                    vb3Var.s = cursor.getString(columnIndex9);
                }
                int columnIndex10 = cursor.getColumnIndex("exdate");
                if (columnIndex10 != -1) {
                    vb3Var.t = cursor.getString(columnIndex10);
                }
                int columnIndex11 = cursor.getColumnIndex("organizer");
                if (columnIndex11 != -1) {
                    vb3Var.A = cursor.getString(columnIndex11);
                }
                int columnIndex12 = cursor.getColumnIndex("eventEndTimezone");
                if (columnIndex12 != -1) {
                    vb3Var.C = cursor.getString(columnIndex12);
                }
                int columnIndex13 = cursor.getColumnIndex("eventColor");
                if (columnIndex13 != -1) {
                    vb3Var.f = Integer.valueOf(cursor.getInt(columnIndex13));
                }
                int columnIndex14 = cursor.getColumnIndex("eventStatus");
                if (columnIndex14 != -1) {
                    vb3Var.g = Integer.valueOf(cursor.getInt(columnIndex14));
                }
                int columnIndex15 = cursor.getColumnIndex("selfAttendeeStatus");
                if (columnIndex15 != -1) {
                    vb3Var.f4370h = Integer.valueOf(cursor.getInt(columnIndex15));
                }
                int columnIndex16 = cursor.getColumnIndex("dtstart");
                if (columnIndex16 != -1) {
                    vb3Var.f4371i = Long.valueOf(cursor.getLong(columnIndex16));
                }
                int columnIndex17 = cursor.getColumnIndex("dtend");
                if (columnIndex17 != -1) {
                    vb3Var.j = Long.valueOf(cursor.getLong(columnIndex17));
                }
                int columnIndex18 = cursor.getColumnIndex("allDay");
                if (columnIndex18 != -1) {
                    vb3Var.l = Integer.valueOf(cursor.getInt(columnIndex18));
                }
                int columnIndex19 = cursor.getColumnIndex("accessLevel");
                if (columnIndex19 != -1) {
                    vb3Var.m = Integer.valueOf(cursor.getInt(columnIndex19));
                }
                int columnIndex20 = cursor.getColumnIndex("availability");
                if (columnIndex20 != -1) {
                    vb3Var.n = Integer.valueOf(cursor.getInt(columnIndex20));
                }
                int columnIndex21 = cursor.getColumnIndex("hasAlarm");
                if (columnIndex21 != -1) {
                    vb3Var.o = Integer.valueOf(cursor.getInt(columnIndex21));
                }
                int columnIndex22 = cursor.getColumnIndex("hasExtendedProperties");
                if (columnIndex22 != -1) {
                    vb3Var.p = Integer.valueOf(cursor.getInt(columnIndex22));
                }
                int columnIndex23 = cursor.getColumnIndex("original_id");
                if (columnIndex23 != -1) {
                    vb3Var.u = Integer.valueOf(cursor.getInt(columnIndex23));
                }
                int columnIndex24 = cursor.getColumnIndex("lastDate");
                if (columnIndex24 != -1) {
                    vb3Var.v = Integer.valueOf(cursor.getInt(columnIndex24));
                }
                int columnIndex25 = cursor.getColumnIndex("hasAttendeeData");
                if (columnIndex25 != -1) {
                    vb3Var.w = Integer.valueOf(cursor.getInt(columnIndex25));
                }
                int columnIndex26 = cursor.getColumnIndex("guestsCanModify");
                if (columnIndex26 != -1) {
                    vb3Var.x = Integer.valueOf(cursor.getInt(columnIndex26));
                }
                int columnIndex27 = cursor.getColumnIndex("guestsCanInviteOthers");
                if (columnIndex27 != -1) {
                    vb3Var.y = Integer.valueOf(cursor.getInt(columnIndex27));
                }
                int columnIndex28 = cursor.getColumnIndex("guestsCanSeeGuests");
                if (columnIndex28 != -1) {
                    vb3Var.z = Integer.valueOf(cursor.getInt(columnIndex28));
                }
                int columnIndex29 = cursor.getColumnIndex("deleted");
                if (columnIndex29 != -1) {
                    vb3Var.B = Integer.valueOf(cursor.getInt(columnIndex29));
                }
                arrayList.add(vb3Var);
            } while (cursor.moveToNext());
        }
        return arrayList;
    }

    public static String G(Context context) {
        String attributeValue;
        synchronized (b) {
            attributeValue = "";
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, C.UTF8_NAME);
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (FileNotFoundException unused4) {
                    return "";
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return attributeValue;
    }

    public static Intent H(Context context, Function1 function1) {
        context.getClass();
        WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
        function1.invoke(webPageParams);
        Intent intent = new Intent(context, (Class<?>) RewardWebActivity.class);
        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
        return intent;
    }

    public static ColorStateList I(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(f4449h, 0));
        }
        return colorStateList;
    }

    public static final void J(TextView textView, String[] strArr, int i2) {
        textView.getClass();
        textView.post(new u11(strArr, textView, i2, 23));
    }

    public static final void K(AppCompatTextView appCompatTextView, String str) {
        appCompatTextView.getClass();
        if (str != null) {
            try {
                if (str.length() > 0) {
                    appCompatTextView.setText(Marker.ANY_NON_NULL_MARKER.concat(str));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static final void L(TextView textView, int i2, int i3) {
        textView.getClass();
        try {
            Drawable drawable = textView.getContext().getResources().getDrawable(i2);
            drawable.getClass();
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            if (i3 == 1) {
                textView.setCompoundDrawables(drawable, null, null, null);
                return;
            }
            if (i3 == 2) {
                textView.setCompoundDrawables(null, drawable, null, null);
                return;
            }
            if (i3 == 3) {
                textView.setCompoundDrawables(null, null, drawable, null);
            } else if (i3 != 4) {
                textView.setCompoundDrawables(null, null, null, null);
            } else {
                textView.setCompoundDrawables(null, null, null, drawable);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final void M(TextView textView, String str) {
        textView.getClass();
        if (str == null || str.length() <= 0) {
            goa.i(textView);
        } else {
            goa.s(textView);
            textView.setText(str);
        }
    }

    public static final void N(TextView textView, Integer num) {
        textView.getClass();
        if (num != null) {
            textView.setTypeface(AppConfig.INSTANCE.getMBoldTypeface(), num.intValue());
        } else {
            textView.setTypeface(AppConfig.INSTANCE.getMBoldTypeface());
        }
    }

    public static void O(TextView textView) {
        textView.getClass();
        textView.setTypeface(AppConfig.INSTANCE.getMMediumTypeface());
    }

    public static final void P(TextView textView, Integer num) {
        textView.getClass();
        if (num != null) {
            textView.setTypeface(AppConfig.INSTANCE.getMRegularTypeface(), num.intValue());
        } else {
            textView.setTypeface(AppConfig.INSTANCE.getMRegularTypeface());
        }
    }

    public static boolean Q(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public static do7 R() {
        jo7 jo7Var;
        List listSubList;
        if (c == null) {
            lo7 lo7Var = new lo7();
            ArrayList arrayList = lo7Var.a;
            if (arrayList == null) {
                lo7Var.a = new ArrayList();
            } else {
                arrayList.clear();
            }
            int i2 = 0;
            lo7Var.b = false;
            lo7Var.c = false;
            lo7Var.d = new go7[10];
            io7 io7Var = new io7("P");
            lo7Var.a(io7Var, io7Var);
            lo7Var.b(0);
            lo7Var.c("Y");
            lo7Var.b(1);
            lo7Var.c("M");
            lo7Var.b(2);
            lo7Var.c("W");
            lo7Var.b(3);
            lo7Var.c("D");
            ArrayList arrayList2 = lo7Var.a;
            if (arrayList2.size() == 0) {
                io7 io7Var2 = io7.b;
                jo7 jo7Var2 = new jo7(io7Var2, io7Var2);
                lo7Var.a(jo7Var2, jo7Var2);
            } else {
                int size = arrayList2.size();
                while (true) {
                    int i3 = size - 1;
                    if (i3 < 0) {
                        jo7Var = null;
                        listSubList = arrayList2;
                        break;
                    }
                    if (arrayList2.get(i3) instanceof jo7) {
                        jo7Var = (jo7) arrayList2.get(i3);
                        listSubList = arrayList2.subList(size, arrayList2.size());
                        break;
                    }
                    size -= 2;
                }
                if (jo7Var != null && listSubList.size() == 0) {
                    j2b.h("Cannot have two adjacent separators");
                    return null;
                }
                Object[] objArrD = lo7.d(listSubList);
                listSubList.clear();
                jo7 jo7Var3 = new jo7((no7) objArrD[0], (mo7) objArrD[1]);
                listSubList.add(jo7Var3);
                listSubList.add(jo7Var3);
            }
            lo7Var.b(4);
            lo7Var.c("H");
            lo7Var.b(5);
            lo7Var.c("M");
            lo7Var.b(9);
            lo7Var.c("S");
            do7 do7VarE = lo7.e(lo7Var.a, lo7Var.b, lo7Var.c);
            go7[] go7VarArr = lo7Var.d;
            int length = go7VarArr.length;
            int i4 = 0;
            while (i4 < length) {
                go7 go7Var = go7VarArr[i4];
                if (go7Var != null) {
                    go7[] go7VarArr2 = lo7Var.d;
                    HashSet hashSet = new HashSet();
                    HashSet<ho7> hashSet2 = new HashSet();
                    int length2 = go7VarArr2.length;
                    for (int i5 = i2; i5 < length2; i5++) {
                        go7 go7Var2 = go7VarArr2[i5];
                        if (go7Var2 != null && go7Var != go7Var2) {
                            hashSet.add(null);
                            hashSet2.add(go7Var2.f);
                        }
                    }
                    ho7 ho7Var = go7Var.f;
                    if (ho7Var != null && ho7Var.a == null) {
                        String[] strArrB = ho7Var.b();
                        int length3 = strArrB.length;
                        int length4 = Integer.MAX_VALUE;
                        String str = null;
                        for (int i6 = i2; i6 < length3; i6++) {
                            String str2 = strArrB[i6];
                            if (str2.length() < length4) {
                                length4 = str2.length();
                                str = str2;
                            }
                        }
                        HashSet hashSet3 = new HashSet();
                        for (ho7 ho7Var2 : hashSet2) {
                            if (ho7Var2 != null) {
                                String[] strArrB2 = ho7Var2.b();
                                int length5 = strArrB2.length;
                                for (int i7 = i2; i7 < length5; i7++) {
                                    String str3 = strArrB2[i7];
                                    if (str3.length() > length4 || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                        hashSet3.add(str3);
                                    }
                                }
                            }
                            i2 = 0;
                        }
                        ho7Var.a = (String[]) hashSet3.toArray(new String[hashSet3.size()]);
                    }
                }
                i4++;
                i2 = 0;
            }
            lo7Var.d = (go7[]) lo7Var.d.clone();
            c = do7VarE;
        }
        return c;
    }

    public static final SpannableString U(CharSequence charSequence, IntRange intRange, int i2, boolean z, Function0 function0) {
        charSequence.getClass();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new kba(i2, function0, z), intRange.a, intRange.b, 17);
        return spannableString;
    }

    public static final SpannableString V(String str, IntRange intRange, int i2) {
        str.getClass();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i2), intRange.a, intRange.b, 17);
        return spannableString;
    }

    public static String W(int i2) {
        Object[] objArr = {Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Double.valueOf(((double) Color.alpha(i2)) / 255.0d)};
        int i3 = iya.a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void X(k1a k1aVar, y1a y1aVar, xo1 xo1Var) {
        int nextEventTimeIndex;
        boolean z;
        long j2 = y1aVar.b;
        if (j2 == C.TIME_UNSET) {
            nextEventTimeIndex = 0;
        } else {
            nextEventTimeIndex = k1aVar.getNextEventTimeIndex(j2);
            if (nextEventTimeIndex == -1) {
                nextEventTimeIndex = k1aVar.getEventTimeCount();
            }
            if (nextEventTimeIndex > 0 && k1aVar.getEventTime(nextEventTimeIndex - 1) == j2) {
                nextEventTimeIndex--;
            }
        }
        if (j2 == C.TIME_UNSET || nextEventTimeIndex >= k1aVar.getEventTimeCount()) {
            z = false;
        } else {
            List cues = k1aVar.getCues(j2);
            long eventTime = k1aVar.getEventTime(nextEventTimeIndex);
            if (cues.isEmpty()) {
                z = false;
            } else {
                long j3 = y1aVar.b;
                if (j3 < eventTime) {
                    xo1Var.accept(new gx1(cues, j3, eventTime - j3));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i2 = nextEventTimeIndex; i2 < k1aVar.getEventTimeCount(); i2++) {
            C(k1aVar, i2, xo1Var);
        }
        if (y1aVar.a) {
            if (z) {
                nextEventTimeIndex--;
            }
            for (int i3 = 0; i3 < nextEventTimeIndex; i3++) {
                C(k1aVar, i3, xo1Var);
            }
            if (z) {
                xo1Var.accept(new gx1(k1aVar.getCues(j2), k1aVar.getEventTime(nextEventTimeIndex), j2 - k1aVar.getEventTime(nextEventTimeIndex)));
            }
        }
    }

    public static Object Z(w34 w34Var, String str) {
        Object objT;
        if (str == null || (objT = w34Var.T(str)) == null) {
            return null;
        }
        return objT;
    }

    public static final long a(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final long a0(long j2) {
        return bxb.b((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static final p68 b(String str) {
        l68 l68Var = l68.z;
        if (StringsKt.V(str)) {
            zg0.p("Blank serial names are prohibited");
            return null;
        }
        for (KSerializer kSerializer : s68.a.values()) {
            if (str.equals(kSerializer.getDescriptor().h())) {
                StringBuilder sbO = js1.o("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbO.append(wq8.a(kSerializer.getClass()).getSimpleName());
                sbO.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                zg0.p(zy9.c(sbO.toString()));
                return null;
            }
        }
        return new p68(str, l68Var);
    }

    public static final double b0(long j2) {
        return ((j2 >>> 11) * 2048.0d) + (j2 & 2047);
    }

    public static final void c(al1 al1Var, bm6 bm6Var) {
        bm6Var.getClass();
        d dVar = (d) al1Var;
        dVar.O(-72882467);
        b bVar = b.c;
        dVar.O(-1323940314);
        xe2 xe2Var = (xe2) dVar.j(h.e);
        LayoutDirection layoutDirection = (LayoutDirection) dVar.j(h.k);
        j7b j7bVar = (j7b) dVar.j(h.o);
        xk1.Y8.getClass();
        Function0 function0 = a.b;
        androidx.compose.runtime.internal.a aVarA = c.a(bm6Var);
        dVar.Q();
        if (dVar.O) {
            dVar.k(function0);
        } else {
            dVar.Y();
        }
        dVar.x = false;
        d94.O(dVar, bVar, a.e);
        d94.O(dVar, xe2Var, a.d);
        d94.O(dVar, layoutDirection, a.f);
        v10.q(0, aVarA, js1.e(dVar, j7bVar, a.g, dVar), dVar, 2058660585);
        dVar.O(1142320198);
        dVar.p(false);
        dVar.p(false);
        dVar.p(true);
        dVar.p(false);
        dVar.p(false);
    }

    public static float c0(int i2, float f2, float f3, float f4) {
        return i2 > 0 ? (f4 / 2.0f) + f3 : f2;
    }

    public static final HallBookShelf d(ArrayList arrayList) {
        Object obj = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((HallBookShelf) obj2).getUi_style() == 22) {
                obj = obj2;
                break;
            }
        }
        return (HallBookShelf) obj;
    }

    public static float e(int i2, float f2, float f3) {
        return (Math.max(0, i2 - 1) * f3) + f2;
    }

    public static float f(int i2, float f2, float f3) {
        return i2 > 0 ? (f3 / 2.0f) + f2 : f2;
    }

    public static final void g(TextView textView) {
        textView.getClass();
        try {
            boolean zX = ji1.x();
            textView.setLayoutDirection(zX ? 1 : 0);
            textView.setTextDirection(zX ? 4 : 3);
            textView.setTextAlignment(1);
            textView.setGravity(8388611);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final yb9 h(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.V(str)) {
            zg0.p("Blank serial names are prohibited");
            return null;
        }
        d81 d81Var = new d81(str);
        function1.invoke(d81Var);
        return new yb9(str, pz9.r, d81Var.c.size(), oz.N(serialDescriptorArr), d81Var);
    }

    public static final yb9 i(String str, c94 c94Var, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.V(str)) {
            zg0.p("Blank serial names are prohibited");
            return null;
        }
        if (c94Var.equals(pz9.r)) {
            zg0.p("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        d81 d81Var = new d81(str);
        function1.invoke(d81Var);
        return new yb9(str, c94Var, d81Var.c.size(), oz.N(serialDescriptorArr), d81Var);
    }

    public static yb9 j(String str, c94 c94Var, SerialDescriptor[] serialDescriptorArr) {
        if (StringsKt.V(str)) {
            zg0.p("Blank serial names are prohibited");
            return null;
        }
        if (c94Var.equals(pz9.r)) {
            zg0.p("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        d81 d81Var = new d81(str);
        Unit unit = Unit.a;
        return new yb9(str, c94Var, d81Var.c.size(), oz.N(serialDescriptorArr), d81Var);
    }

    public static final void k(TextView textView, Function1 function1) {
        textView.getClass();
        v23 v23Var = new v23();
        function1.invoke(v23Var);
        textView.setText(v23Var.a);
    }

    public static final void l(TextView textView) {
        textView.getClass();
        try {
            textView.setLayoutDirection(ji1.x() ? 1 : 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final void m(TextView textView) {
        textView.getClass();
        try {
            textView.setTextDirection(ji1.x() ? 4 : 3);
            textView.setTextAlignment(5);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static float n(float f2, float f3, float f4) {
        if (f2 < f3) {
            return f3;
        }
        return f2 > f4 ? f4 : f2;
    }

    public static int o(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static ColorStateList p(ColorStateList colorStateList) {
        int[] iArr = e;
        return new ColorStateList(new int[][]{g, iArr, StateSet.NOTHING}, new int[]{v(colorStateList, f), v(colorStateList, iArr), v(colorStateList, d)});
    }

    public static final double q(int i2, int i3) {
        return ((((long) i2) << 27) + ((long) i3)) / 9.007199254740992E15d;
    }

    public static final void r(TextView textView) {
        textView.getClass();
        try {
            textView.setTextLocale(Locale.ENGLISH);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static mr0 s(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j2 = length - 22;
        if (j2 < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j3 = length - 65558;
        long j4 = j3 >= 0 ? j3 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j2);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                mr0 mr0Var = new mr0();
                mr0Var.b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                mr0Var.a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return mr0Var;
            }
            j2--;
        } while (j2 >= j4);
        throw new ZipException("End Of Central Directory signature not found");
    }

    public static void t(String str, int i2, int i3, String str2, String str3, String str4) throws JSONException {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("popup_name", i3 == 1 ? "adult_content_alert_popup" : "terrifying_moment_alert");
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", str4);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_story_id", str2);
        jSONObject.put("t_book_id", str3);
        Unit unit = Unit.a;
        linkedHashMap.put("popup_info", jSONObject.toString());
        linkedHashMap.put("screen_play_type", Integer.valueOf(i2));
        lt8.a.I("m_custom_event", "genral_notification_popup", linkedHashMap);
    }

    public static final KClass u(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof tq1) {
            return ((tq1) serialDescriptor).b;
        }
        if (serialDescriptor instanceof xb9) {
            return u(((xb9) serialDescriptor).a);
        }
        return null;
    }

    public static int v(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return ce1.e(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    public static d12 w(int i2, int i3, int i4) {
        if (i2 == -2) {
            return un2.q;
        }
        int i5 = i2 - i4;
        if (i5 > 0) {
            return new tn2(i5);
        }
        int i6 = i3 - i4;
        if (i6 > 0) {
            return new tn2(i6);
        }
        return null;
    }

    public static jm9 x(coil.size.a aVar) {
        ImageView imageView = aVar.a;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        d12 d12VarW = w(layoutParams != null ? layoutParams.width : -1, imageView.getWidth(), imageView.getPaddingRight() + imageView.getPaddingLeft());
        if (d12VarW == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        d12 d12VarW2 = w(layoutParams2 != null ? layoutParams2.height : -1, imageView.getHeight(), imageView.getPaddingBottom() + imageView.getPaddingTop());
        if (d12VarW2 == null) {
            return null;
        }
        return new jm9(d12VarW, d12VarW2);
    }

    public static final void y() {
        if (a == null) {
            synchronized (w34.class) {
                a = new ds8(7);
            }
        }
    }

    public static void z(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) MyListActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("switch_channel", str2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public abstract Object S(Object obj);

    public abstract Object T(String str);

    public Object Y(Object obj, Object obj2) {
        Object objS;
        return (obj == null || (objS = S(obj)) == null) ? obj2 : objS;
    }
}
