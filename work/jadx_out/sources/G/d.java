package G;

import T4.y;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.net.ProtocolException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import t1.AbstractC2125d;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1217a;

    /* renamed from: b, reason: collision with root package name */
    public int f1218b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1219c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1220d;

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e1, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d a(int i6, Resources.Theme theme, Resources resources) {
        int next;
        boolean z5;
        float f6;
        float f7;
        float f8;
        float f9;
        boolean z6;
        float f10;
        float f11;
        boolean z7;
        int i7;
        int i8;
        boolean z8;
        int i9;
        int i10;
        float f12;
        int i11;
        float f13;
        float f14;
        float f15;
        m2.h hVar;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i6);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xml.getName();
            name.getClass();
            if (!name.equals("gradient")) {
                if (name.equals("selector")) {
                    ColorStateList b2 = c.b(resources, xml, asAttributeSet, theme);
                    return new d((Shader) null, b2, b2.getDefaultColor());
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
            }
            String name2 = xml.getName();
            if (name2.equals("gradient")) {
                TypedArray h6 = b.h(resources, theme, asAttributeSet, C.a.f654d);
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    f6 = 0.0f;
                } else {
                    f6 = h6.getFloat(8, 0.0f);
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null) {
                    f7 = h6.getFloat(9, 0.0f);
                } else {
                    f7 = 0.0f;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null) {
                    f8 = h6.getFloat(10, 0.0f);
                } else {
                    f8 = 0.0f;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null) {
                    f9 = h6.getFloat(11, 0.0f);
                } else {
                    f9 = 0.0f;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    f10 = 0.0f;
                } else {
                    f10 = h6.getFloat(3, 0.0f);
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null) {
                    f11 = h6.getFloat(4, 0.0f);
                } else {
                    f11 = 0.0f;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z7) {
                    i7 = 0;
                } else {
                    i7 = h6.getInt(2, 0);
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null) {
                    i8 = h6.getColor(0, 0);
                } else {
                    i8 = 0;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null) {
                    i9 = h6.getColor(7, 0);
                } else {
                    i9 = 0;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null) {
                    i10 = h6.getColor(1, 0);
                } else {
                    i10 = 0;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
                    f12 = f6;
                    i11 = h6.getInt(6, 0);
                } else {
                    f12 = f6;
                    i11 = 0;
                }
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null) {
                    f13 = h6.getFloat(5, 0.0f);
                } else {
                    f13 = 0.0f;
                }
                h6.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f16 = f13;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    f14 = f7;
                    if (next2 != 1) {
                        int depth2 = xml.getDepth();
                        f15 = f8;
                        if (depth2 < depth && next2 == 3) {
                            break;
                        }
                        if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                            TypedArray h7 = b.h(resources, theme, asAttributeSet, C.a.e);
                            boolean hasValue = h7.hasValue(0);
                            boolean hasValue2 = h7.hasValue(1);
                            if (!hasValue || !hasValue2) {
                                break;
                            }
                            int color = h7.getColor(0, 0);
                            float f17 = h7.getFloat(1, 0.0f);
                            h7.recycle();
                            arrayList2.add(Integer.valueOf(color));
                            arrayList.add(Float.valueOf(f17));
                        }
                        f7 = f14;
                        f8 = f15;
                    } else {
                        f15 = f8;
                        break;
                    }
                }
                if (arrayList2.size() > 0) {
                    hVar = new m2.h(arrayList2, arrayList);
                } else {
                    hVar = null;
                }
                if (hVar == null) {
                    if (z8) {
                        hVar = new m2.h(i8, i9, i10);
                    } else {
                        hVar = new m2.h(i8, i10);
                    }
                }
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                tileMode2 = Shader.TileMode.CLAMP;
                            } else {
                                tileMode2 = Shader.TileMode.MIRROR;
                            }
                        } else {
                            tileMode2 = Shader.TileMode.REPEAT;
                        }
                        radialGradient = new LinearGradient(f12, f14, f15, f9, (int[]) hVar.f22687l, (float[]) hVar.f22688m, tileMode2);
                    } else {
                        radialGradient = new SweepGradient(f10, f11, (int[]) hVar.f22687l, (float[]) hVar.f22688m);
                    }
                } else if (f16 > 0.0f) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            tileMode = Shader.TileMode.CLAMP;
                        } else {
                            tileMode = Shader.TileMode.MIRROR;
                        }
                    } else {
                        tileMode = Shader.TileMode.REPEAT;
                    }
                    radialGradient = new RadialGradient(f10, f11, f16, (int[]) hVar.f22687l, (float[]) hVar.f22688m, tileMode);
                } else {
                    throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                }
                return new d(radialGradient, (ColorStateList) null, 0);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static d c(String str) {
        int i6;
        String str2;
        boolean startsWith = str.startsWith("HTTP/1.");
        y yVar = y.f3521l;
        if (startsWith) {
            i6 = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        yVar = y.f3522m;
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                }
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (str.startsWith("ICY ")) {
            i6 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i7 = i6 + 3;
        if (str.length() >= i7) {
            try {
                int parseInt = Integer.parseInt(str.substring(i6, i7));
                if (str.length() > i7) {
                    if (str.charAt(i7) == ' ') {
                        str2 = str.substring(i6 + 4);
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                } else {
                    str2 = "";
                }
                return new d(yVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        }
        throw new ProtocolException("Unexpected status line: ".concat(str));
    }

    public boolean b() {
        ColorStateList colorStateList;
        if (((Shader) this.f1219c) == null && (colorStateList = (ColorStateList) this.f1220d) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public String toString() {
        String str;
        switch (this.f1217a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                if (((y) this.f1219c) == y.f3521l) {
                    str = "HTTP/1.0";
                } else {
                    str = "HTTP/1.1";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(this.f1218b);
                String str2 = (String) this.f1220d;
                if (str2 != null) {
                    sb.append(' ');
                    sb.append(str2);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d(y yVar, int i6, String str) {
        this.f1217a = 1;
        this.f1219c = yVar;
        this.f1218b = i6;
        this.f1220d = str;
    }

    public d(Shader shader, ColorStateList colorStateList, int i6) {
        this.f1217a = 0;
        this.f1219c = shader;
        this.f1220d = colorStateList;
        this.f1218b = i6;
    }

    public d(Z0.l lVar) {
        this.f1217a = 2;
        this.f1220d = AbstractC2125d.a(150, new R0.f(21, this));
        this.f1219c = lVar;
    }
}
