package defpackage;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ao1 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public ao1(Context context, ConstraintLayout constraintLayout, int i2) {
        String str;
        this.a = -1;
        this.b = -1;
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.c = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            yn1 yn1Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                yn1Var = new yn1(context, xml);
                                ((SparseArray) this.d).put(yn1Var.a, yn1Var);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                zn1 zn1Var = new zn1(context, xml);
                                if (yn1Var != null) {
                                    yn1Var.b.add(zn1Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public int a(int i2) {
        int i3 = this.a + 1;
        int[] iArr = (int[]) this.c;
        int length = iArr.length;
        if (i3 > length) {
            int i4 = length * 2;
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            lz.h(0, 14, iArr, iArr2);
            lz.h(0, 14, (int[]) this.d, iArr3);
            this.c = iArr2;
            this.d = iArr3;
        }
        int i5 = this.a;
        this.a = i5 + 1;
        int length2 = ((int[]) this.e).length;
        if (this.b >= length2) {
            int i6 = length2 * 2;
            int[] iArr4 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i7 + 1;
                iArr4[i7] = i8;
                i7 = i8;
            }
            lz.h(0, 14, (int[]) this.e, iArr4);
            this.e = iArr4;
        }
        int i9 = this.b;
        int[] iArr5 = (int[]) this.e;
        this.b = iArr5[i9];
        int[] iArr6 = (int[]) this.c;
        iArr6[i5] = i2;
        ((int[]) this.d)[i5] = i9;
        iArr5[i9] = i5;
        int i10 = iArr6[i5];
        while (i5 > 0) {
            int i11 = ((i5 + 1) >> 1) - 1;
            if (iArr6[i11] <= i10) {
                break;
            }
            c(i11, i5);
            i5 = i11;
        }
        return i9;
    }

    public void b(Context context, XmlResourceParser xmlResourceParser) {
        d dVar = new d();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.n(context, xmlResourceParser);
                ((SparseArray) this.e).put(identifier, dVar);
                return;
            }
        }
    }

    public void c(int i2, int i3) {
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.d;
        int[] iArr3 = (int[]) this.e;
        int i4 = iArr[i2];
        iArr[i2] = iArr[i3];
        iArr[i3] = i4;
        int i5 = iArr2[i2];
        iArr2[i2] = iArr2[i3];
        iArr2[i3] = i5;
        iArr3[iArr2[i2]] = i2;
        iArr3[iArr2[i3]] = i3;
    }

    public ao1() {
    }
}
