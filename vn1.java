package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vn1 {
    public boolean a = false;
    public String b;
    public ConstraintAttribute$AttributeType c;
    public int d;
    public float e;
    public String f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4395h;

    public vn1(vn1 vn1Var, Object obj) {
        this.b = vn1Var.b;
        this.c = vn1Var.c;
        f(obj);
    }

    public static void d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), we8.f4487h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                constraintAttribute$AttributeType2 = ConstraintAttribute$AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == 9) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 8) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                constraintAttribute$AttributeType2 = constraintAttribute$AttributeType;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            vn1 vn1Var = new vn1();
            vn1Var.b = string;
            vn1Var.c = constraintAttribute$AttributeType2;
            vn1Var.a = z;
            vn1Var.f(objValueOf2);
            map.put(string, vn1Var);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void e(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            vn1 vn1Var = (vn1) map.get(str);
            String strH = !vn1Var.a ? jl5.h("set", str) : str;
            try {
                int i2 = un1.a[vn1Var.c.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i2) {
                    case 1:
                        cls.getMethod(strH, cls3).invoke(view, Integer.valueOf(vn1Var.d));
                        break;
                    case 2:
                        cls.getMethod(strH, Boolean.TYPE).invoke(view, Boolean.valueOf(vn1Var.g));
                        break;
                    case 3:
                        cls.getMethod(strH, CharSequence.class).invoke(view, vn1Var.f);
                        break;
                    case 4:
                        cls.getMethod(strH, cls3).invoke(view, Integer.valueOf(vn1Var.f4395h));
                        break;
                    case 5:
                        Method method = cls.getMethod(strH, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(vn1Var.f4395h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(strH, cls3).invoke(view, Integer.valueOf(vn1Var.d));
                        break;
                    case 7:
                        cls.getMethod(strH, cls2).invoke(view, Float.valueOf(vn1Var.e));
                        break;
                    case 8:
                        cls.getMethod(strH, cls2).invoke(view, Float.valueOf(vn1Var.e));
                        break;
                }
            } catch (IllegalAccessException e) {
                StringBuilder sbO = js1.o(" Custom Attribute \"", str, "\" not found on ");
                sbO.append(cls.getName());
                Log.e("TransitionLayout", sbO.toString());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", e2.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strH);
            } catch (InvocationTargetException e3) {
                StringBuilder sbO2 = js1.o(" Custom Attribute \"", str, "\" not found on ");
                sbO2.append(cls.getName());
                Log.e("TransitionLayout", sbO2.toString());
                e3.printStackTrace();
            }
        }
    }

    public final float a() {
        switch (un1.a[this.c.ordinal()]) {
            case 2:
                return this.g ? 1.0f : 0.0f;
            case 3:
                my5.h("Cannot interpolate String");
                return 0.0f;
            case 4:
            case 5:
                my5.h("Color does not have a single color to interpolate");
                return 0.0f;
            case 6:
                return this.d;
            case 7:
                return this.e;
            case 8:
                return this.e;
            default:
                return Float.NaN;
        }
    }

    public final void b(float[] fArr) {
        switch (un1.a[this.c.ordinal()]) {
            case 2:
                fArr[0] = this.g ? 1.0f : 0.0f;
                break;
            case 3:
                my5.h("Color does not have a single color to interpolate");
                break;
            case 4:
            case 5:
                int i2 = this.f4395h;
                int i3 = (i2 >> 24) & 255;
                float fPow = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i2 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i3 / 255.0f;
                break;
            case 6:
                fArr[0] = this.d;
                break;
            case 7:
                fArr[0] = this.e;
                break;
            case 8:
                fArr[0] = this.e;
                break;
        }
    }

    public final int c() {
        int i2 = un1.a[this.c.ordinal()];
        return (i2 == 4 || i2 == 5) ? 4 : 1;
    }

    public final void f(Object obj) {
        switch (un1.a[this.c.ordinal()]) {
            case 1:
            case 6:
                this.d = ((Integer) obj).intValue();
                break;
            case 2:
                this.g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f = (String) obj;
                break;
            case 4:
            case 5:
                this.f4395h = ((Integer) obj).intValue();
                break;
            case 7:
                this.e = ((Float) obj).floatValue();
                break;
            case 8:
                this.e = ((Float) obj).floatValue();
                break;
        }
    }
}
