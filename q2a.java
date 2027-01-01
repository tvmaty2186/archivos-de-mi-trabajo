package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q2a extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public q2a(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i2;
        ColorStateList colorStateList;
        p2a p2aVar = new p2a(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i2 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    my5.h("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                my5.h("Unexpected end of document");
                return;
            }
            Menu menu2 = p2aVar.a;
            if (eventType == i2) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ef8.r);
                        p2aVar.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        p2aVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        p2aVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        p2aVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        p2aVar.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        p2aVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        jw jwVarP = jw.p(context, attributeSet, ef8.s);
                        TypedArray typedArray = (TypedArray) jwVarP.b;
                        p2aVar.f3853i = typedArray.getResourceId(2, 0);
                        p2aVar.j = (typedArray.getInt(6, p2aVar.d) & 65535) | (typedArray.getInt(5, p2aVar.c) & (-65536));
                        p2aVar.k = typedArray.getText(7);
                        p2aVar.l = typedArray.getText(8);
                        p2aVar.m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        p2aVar.n = string == null ? (char) 0 : string.charAt(0);
                        p2aVar.o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        p2aVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                        p2aVar.q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            p2aVar.r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            p2aVar.r = p2aVar.e;
                        }
                        p2aVar.s = typedArray.getBoolean(3, false);
                        p2aVar.t = typedArray.getBoolean(4, p2aVar.f);
                        p2aVar.u = typedArray.getBoolean(1, p2aVar.g);
                        p2aVar.v = typedArray.getInt(21, -1);
                        p2aVar.y = typedArray.getString(12);
                        p2aVar.w = typedArray.getResourceId(13, 0);
                        p2aVar.x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        if (string3 != null && p2aVar.w == 0 && p2aVar.x == null) {
                            p2aVar.z = (y5) p2aVar.a(string3, f, this.b);
                        } else {
                            p2aVar.z = null;
                        }
                        p2aVar.A = typedArray.getText(17);
                        p2aVar.B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            p2aVar.D = a13.c(typedArray.getInt(19, -1), p2aVar.D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            p2aVar.D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            p2aVar.C = jwVarP.g(18);
                        } else {
                            p2aVar.C = colorStateList;
                        }
                        jwVarP.r();
                        p2aVar.f3852h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        p2aVar.f3852h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(p2aVar.b, p2aVar.f3853i, p2aVar.j, p2aVar.k);
                        p2aVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        p2aVar.b = 0;
                        p2aVar.c = 0;
                        p2aVar.d = 0;
                        p2aVar.e = 0;
                        p2aVar.f = true;
                        p2aVar.g = true;
                    } else if (name3.equals("item")) {
                        if (!p2aVar.f3852h) {
                            y5 y5Var = p2aVar.z;
                            if (y5Var == null || !((sh6) y5Var).d.hasSubMenu()) {
                                p2aVar.f3852h = true;
                                p2aVar.b(menu2.add(p2aVar.b, p2aVar.f3853i, p2aVar.j, p2aVar.k));
                            } else {
                                p2aVar.f3852h = true;
                                p2aVar.b(menu2.addSubMenu(p2aVar.b, p2aVar.f3853i, p2aVar.j, p2aVar.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i2 = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i2, Menu menu) {
        if (!(menu instanceof hh6)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof hh6) {
                    hh6 hh6Var = (hh6) menu;
                    if (!hh6Var.p) {
                        hh6Var.B();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((hh6) menu).A();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((hh6) menu).A();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
