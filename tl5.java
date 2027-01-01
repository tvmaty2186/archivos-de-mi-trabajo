package defpackage;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tl5 {
    public static final HashMap b;
    public HashMap a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        try {
            map.put("KeyAttribute", pl5.class.getConstructor(null));
            map.put("KeyPosition", bm5.class.getConstructor(null));
            map.put("KeyCycle", ql5.class.getConstructor(null));
            map.put("KeyTimeCycle", cm5.class.getConstructor(null));
            map.put("KeyTrigger", dm5.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public tl5(Context context, XmlResourceParser xmlResourceParser) {
        Exception e;
        kl5 kl5Var;
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlResourceParser.getEventType();
            kl5 kl5Var2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap map3 = b;
                    if (map3.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) map3.get(name);
                            if (constructor == null) {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                            kl5Var = (kl5) constructor.newInstance(null);
                            try {
                                kl5Var.c(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kl5Var);
                            } catch (Exception e2) {
                                e = e2;
                                Log.e("KeyFrames", "unable to create ", e);
                            }
                            kl5Var2 = kl5Var;
                        } catch (Exception e3) {
                            kl5 kl5Var3 = kl5Var2;
                            e = e3;
                            kl5Var = kl5Var3;
                        }
                        Log.e("KeyFrames", "unable to create ", e);
                        kl5Var2 = kl5Var;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (kl5Var2 != null && (map2 = kl5Var2.d) != null) {
                            vn1.d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && kl5Var2 != null && (map = kl5Var2.d) != null) {
                        vn1.d(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }

    public final void a(gn6 gn6Var) {
        HashMap map = this.a;
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(gn6Var.c));
        if (arrayList != null) {
            gn6Var.w.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) map.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                kl5 kl5Var = (kl5) obj;
                String str = ((ConstraintLayout.LayoutParams) gn6Var.b.getLayoutParams()).Y;
                String str2 = kl5Var.c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    gn6Var.a(kl5Var);
                }
            }
        }
    }

    public final void b(kl5 kl5Var) {
        HashMap map = this.a;
        if (!map.containsKey(Integer.valueOf(kl5Var.b))) {
            map.put(Integer.valueOf(kl5Var.b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(kl5Var.b));
        if (arrayList != null) {
            arrayList.add(kl5Var);
        }
    }
}
