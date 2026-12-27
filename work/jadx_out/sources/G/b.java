package G;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f1211a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    public static final float[][] f1212b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f1213c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    public static final float[][] f1214d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final Object e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static Method f1215f;
    public static boolean g;

    public static int b(Context context, int i6, int i7) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i6, typedValue, true);
        if (typedValue.resourceId != 0) {
            return i6;
        }
        return i7;
    }

    public static d c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6) {
        d dVar;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i7 = typedValue.type;
            if (i7 >= 28 && i7 <= 31) {
                return new d((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                dVar = d.a(typedArray.getResourceId(i6, 0), theme, typedArray.getResources());
            } catch (Exception unused) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar;
            }
        }
        return new d((Shader) null, (ColorStateList) null, 0);
    }

    public static String d(TypedArray typedArray, XmlResourceParser xmlResourceParser, String str, int i6) {
        if (!e(xmlResourceParser, str)) {
            return null;
        }
        return typedArray.getString(i6);
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return true;
        }
        return false;
    }

    public static int f(float f6) {
        float f7;
        boolean z5;
        float f8;
        if (f6 < 1.0f) {
            return -16777216;
        }
        if (f6 > 99.0f) {
            return -1;
        }
        float f9 = (f6 + 16.0f) / 116.0f;
        if (f6 > 8.0f) {
            f7 = f9 * f9 * f9;
        } else {
            f7 = f6 / 903.2963f;
        }
        float f10 = f9 * f9 * f9;
        if (f10 > 0.008856452f) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            f8 = f10;
        } else {
            f8 = ((f9 * 116.0f) - 16.0f) / 903.2963f;
        }
        if (!z5) {
            f10 = ((f9 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f1213c;
        return H.a.b(f8 * fArr[0], f7 * fArr[1], f10 * fArr[2]);
    }

    public static float g(int i6) {
        float pow;
        float f6 = i6 / 255.0f;
        if (f6 <= 0.04045f) {
            pow = f6 / 12.92f;
        } else {
            pow = (float) Math.pow((f6 + 0.055f) / 1.055f, 2.4000000953674316d);
        }
        return pow * 100.0f;
    }

    public static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static e k(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i6;
        boolean z5;
        int i7;
        int i8;
        L.d dVar;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            xmlResourceParser.require(2, null, "font-family");
            if (xmlResourceParser.getName().equals("font-family")) {
                TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), C.a.f652b);
                String string = obtainAttributes.getString(0);
                String string2 = obtainAttributes.getString(5);
                String string3 = obtainAttributes.getString(6);
                String string4 = obtainAttributes.getString(2);
                int resourceId = obtainAttributes.getResourceId(1, 0);
                int integer = obtainAttributes.getInteger(3, 1);
                int integer2 = obtainAttributes.getInteger(4, 500);
                String string5 = obtainAttributes.getString(7);
                obtainAttributes.recycle();
                if (string != null && string2 != null && string3 != null) {
                    while (xmlResourceParser.next() != 3) {
                        m(xmlResourceParser);
                    }
                    List l2 = l(resourceId, resources);
                    if (string4 != null) {
                        dVar = new L.d(string, string2, string4, l2);
                    } else {
                        dVar = null;
                    }
                    return new h(new L.d(string, string2, string3, l2), dVar, integer, integer2, string5);
                }
                ArrayList arrayList = new ArrayList();
                while (xmlResourceParser.next() != 3) {
                    if (xmlResourceParser.getEventType() == 2) {
                        if (xmlResourceParser.getName().equals("font")) {
                            TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), C.a.f653c);
                            int i9 = 8;
                            if (!obtainAttributes2.hasValue(8)) {
                                i9 = 1;
                            }
                            int i10 = obtainAttributes2.getInt(i9, 400);
                            if (obtainAttributes2.hasValue(6)) {
                                i6 = 6;
                            } else {
                                i6 = 2;
                            }
                            if (1 == obtainAttributes2.getInt(i6, 0)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            int i11 = 9;
                            if (!obtainAttributes2.hasValue(9)) {
                                i11 = 3;
                            }
                            if (obtainAttributes2.hasValue(7)) {
                                i7 = 7;
                            } else {
                                i7 = 4;
                            }
                            String string6 = obtainAttributes2.getString(i7);
                            int i12 = obtainAttributes2.getInt(i11, 0);
                            if (obtainAttributes2.hasValue(5)) {
                                i8 = 5;
                            } else {
                                i8 = 0;
                            }
                            int resourceId2 = obtainAttributes2.getResourceId(i8, 0);
                            String string7 = obtainAttributes2.getString(i8);
                            obtainAttributes2.recycle();
                            while (xmlResourceParser.next() != 3) {
                                m(xmlResourceParser);
                            }
                            arrayList.add(new g(string7, i10, z5, string6, i12, resourceId2));
                        } else {
                            m(xmlResourceParser);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new f((g[]) arrayList.toArray(new g[0]));
            }
            m(xmlResourceParser);
            return null;
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List l(int i6, Resources resources) {
        if (i6 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i7 = 0; i7 < obtainTypedArray.length(); i7++) {
                    int resourceId = obtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i6);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static void m(XmlResourceParser xmlResourceParser) {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlResourceParser.next();
            if (next != 2) {
                if (next == 3) {
                    i6--;
                }
            } else {
                i6++;
            }
        }
    }

    public static float n() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public void a(int i6) {
        new Handler(Looper.getMainLooper()).post(new l(i6, 0, this));
    }

    public abstract void i(int i6);

    public abstract void j(Typeface typeface);
}
