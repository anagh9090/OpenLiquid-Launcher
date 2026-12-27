package G;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.renderscript.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1216a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013a  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        ?? r9;
        int color;
        float f6;
        float f7;
        int attributeCount;
        int i6;
        boolean z5;
        int alpha;
        int i7;
        int[] iArr;
        int i8;
        int f8;
        float min;
        int i9;
        float cbrt;
        int i10;
        int i11;
        TypedValue typedValue;
        ?? r02 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (name.equals("selector")) {
            ?? r42 = 1;
            int depth2 = xmlResourceParser.getDepth() + 1;
            int[][] iArr2 = new int[20];
            int[] iArr3 = new int[20];
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int next = xmlResourceParser.next();
                if (next == r42 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                    break;
                }
                if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                    int[] iArr4 = C.a.f651a;
                    if (theme2 == null) {
                        r9 = r02.obtainAttributes(attributeSet2, iArr4);
                    } else {
                        r9 = theme2.obtainStyledAttributes(attributeSet2, iArr4, i12, i12);
                    }
                    int resourceId = r9.getResourceId(i12, -1);
                    if (resourceId != -1) {
                        ThreadLocal threadLocal = f1216a;
                        TypedValue typedValue2 = (TypedValue) threadLocal.get();
                        if (typedValue2 == null) {
                            typedValue = new TypedValue();
                            threadLocal.set(typedValue);
                        } else {
                            typedValue = typedValue2;
                        }
                        r02.getValue(resourceId, typedValue, r42);
                        int i14 = typedValue.type;
                        if (i14 < 28 || i14 > 31) {
                            try {
                                color = a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                            } catch (Exception unused) {
                                color = r9.getColor(i12, -65281);
                            }
                            if (!r9.hasValue(r42)) {
                                f6 = r9.getFloat(r42, 1.0f);
                            } else if (r9.hasValue(3)) {
                                f6 = r9.getFloat(3, 1.0f);
                            } else {
                                f6 = 1.0f;
                            }
                            if (Build.VERSION.SDK_INT < 31 && r9.hasValue(2)) {
                                f7 = r9.getFloat(2, -1.0f);
                            } else {
                                f7 = r9.getFloat(4, -1.0f);
                            }
                            r9.recycle();
                            attributeCount = attributeSet2.getAttributeCount();
                            int[] iArr5 = new int[attributeCount];
                            int i15 = 0;
                            for (i6 = 0; i6 < attributeCount; i6++) {
                                int attributeNameResource = attributeSet2.getAttributeNameResource(i6);
                                if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                    int i16 = i15 + 1;
                                    if (!attributeSet2.getAttributeBooleanValue(i6, false)) {
                                        attributeNameResource = -attributeNameResource;
                                    }
                                    iArr5[i15] = attributeNameResource;
                                    i15 = i16;
                                }
                            }
                            int[] trimStateSet = StateSet.trimStateSet(iArr5, i15);
                            if (f7 < 0.0f && f7 <= 100.0f) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (f6 != 1.0f && !z5) {
                                iArr = trimStateSet;
                                i8 = depth2;
                            } else {
                                alpha = (int) ((Color.alpha(color) * f6) + 0.5f);
                                if (alpha >= 0) {
                                    i7 = 0;
                                } else {
                                    i7 = 255;
                                    if (alpha <= 255) {
                                        i7 = alpha;
                                    }
                                }
                                if (!z5) {
                                    a b2 = a.b(color);
                                    o oVar = o.f1242k;
                                    float f9 = b2.f1207b;
                                    if (f9 < 1.0d || Math.round(f7) <= 0.0d || Math.round(f7) >= 100.0d) {
                                        iArr = trimStateSet;
                                        i8 = depth2;
                                        f8 = b.f(f7);
                                    } else {
                                        float f10 = b2.f1206a;
                                        if (f10 < 0.0f) {
                                            min = 0.0f;
                                        } else {
                                            min = Math.min(360.0f, f10);
                                        }
                                        float f11 = f9;
                                        a aVar = null;
                                        boolean z6 = true;
                                        float f12 = 0.0f;
                                        while (true) {
                                            if (Math.abs(f12 - f9) >= 0.4f) {
                                                float f13 = 1000.0f;
                                                float f14 = 1000.0f;
                                                float f15 = 0.0f;
                                                float f16 = 100.0f;
                                                a aVar2 = null;
                                                while (true) {
                                                    if (Math.abs(f15 - f16) > 0.01f) {
                                                        float f17 = ((f16 - f15) / 2.0f) + f15;
                                                        iArr = trimStateSet;
                                                        int d6 = a.c(f17, f11, min).d(o.f1242k);
                                                        float g = b.g(Color.red(d6));
                                                        float g5 = b.g(Color.green(d6));
                                                        float g6 = b.g(Color.blue(d6));
                                                        float[] fArr = b.f1214d[1];
                                                        float f18 = ((g6 * fArr[2]) + ((g5 * fArr[1]) + (g * fArr[0]))) / 100.0f;
                                                        if (f18 <= 0.008856452f) {
                                                            cbrt = f18 * 903.2963f;
                                                            i9 = d6;
                                                        } else {
                                                            i9 = d6;
                                                            cbrt = (((float) Math.cbrt(f18)) * 116.0f) - 16.0f;
                                                        }
                                                        float abs = Math.abs(f7 - cbrt);
                                                        if (abs < 0.2f) {
                                                            a b6 = a.b(i9);
                                                            a c6 = a.c(b6.f1208c, b6.f1207b, min);
                                                            float f19 = b6.f1209d - c6.f1209d;
                                                            float f20 = b6.e - c6.e;
                                                            float f21 = b6.f1210f - c6.f1210f;
                                                            i8 = depth2;
                                                            float pow = (float) (Math.pow(Math.sqrt((f21 * f21) + (f20 * f20) + (f19 * f19)), 0.63d) * 1.41d);
                                                            if (pow <= 1.0f) {
                                                                f14 = pow;
                                                                f13 = abs;
                                                                aVar2 = b6;
                                                            }
                                                        } else {
                                                            i8 = depth2;
                                                        }
                                                        if (f13 == 0.0f && f14 == 0.0f) {
                                                            break;
                                                        }
                                                        if (cbrt < f7) {
                                                            f15 = f17;
                                                        } else {
                                                            f16 = f17;
                                                        }
                                                        trimStateSet = iArr;
                                                        depth2 = i8;
                                                    } else {
                                                        iArr = trimStateSet;
                                                        i8 = depth2;
                                                        break;
                                                    }
                                                }
                                                a aVar3 = aVar2;
                                                if (z6) {
                                                    if (aVar3 != null) {
                                                        f8 = aVar3.d(oVar);
                                                        break;
                                                    }
                                                    f11 = ((f9 - f12) / 2.0f) + f12;
                                                    trimStateSet = iArr;
                                                    depth2 = i8;
                                                    z6 = false;
                                                } else {
                                                    if (aVar3 == null) {
                                                        f9 = f11;
                                                    } else {
                                                        aVar = aVar3;
                                                        f12 = f11;
                                                    }
                                                    f11 = ((f9 - f12) / 2.0f) + f12;
                                                    trimStateSet = iArr;
                                                    depth2 = i8;
                                                }
                                            } else {
                                                iArr = trimStateSet;
                                                i8 = depth2;
                                                if (aVar == null) {
                                                    f8 = b.f(f7);
                                                } else {
                                                    f8 = aVar.d(oVar);
                                                }
                                            }
                                        }
                                    }
                                    color = f8;
                                } else {
                                    iArr = trimStateSet;
                                    i8 = depth2;
                                }
                                color = (16777215 & color) | (i7 << 24);
                            }
                            i10 = i13 + 1;
                            int i17 = 8;
                            if (i10 > iArr3.length) {
                                if (i13 <= 4) {
                                    i11 = 8;
                                } else {
                                    i11 = i13 * 2;
                                }
                                int[] iArr6 = new int[i11];
                                System.arraycopy(iArr3, 0, iArr6, 0, i13);
                                iArr3 = iArr6;
                            }
                            iArr3[i13] = color;
                            if (i10 > iArr2.length) {
                                Class<?> componentType = iArr2.getClass().getComponentType();
                                if (i13 > 4) {
                                    i17 = i13 * 2;
                                }
                                ?? r12 = (Object[]) Array.newInstance(componentType, i17);
                                System.arraycopy(iArr2, 0, r12, 0, i13);
                                iArr2 = r12;
                            }
                            iArr2[i13] = iArr;
                            iArr2 = iArr2;
                            attributeSet2 = attributeSet;
                            theme2 = theme;
                            i13 = i10;
                            depth2 = i8;
                            r42 = 1;
                            i12 = 0;
                            r02 = resources;
                        }
                    }
                    color = r9.getColor(i12, -65281);
                    if (!r9.hasValue(r42)) {
                    }
                    if (Build.VERSION.SDK_INT < 31) {
                    }
                    f7 = r9.getFloat(4, -1.0f);
                    r9.recycle();
                    attributeCount = attributeSet2.getAttributeCount();
                    int[] iArr52 = new int[attributeCount];
                    int i152 = 0;
                    while (i6 < attributeCount) {
                    }
                    int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i152);
                    if (f7 < 0.0f) {
                    }
                    z5 = false;
                    if (f6 != 1.0f) {
                    }
                    alpha = (int) ((Color.alpha(color) * f6) + 0.5f);
                    if (alpha >= 0) {
                    }
                    if (!z5) {
                    }
                    color = (16777215 & color) | (i7 << 24);
                    i10 = i13 + 1;
                    int i172 = 8;
                    if (i10 > iArr3.length) {
                    }
                    iArr3[i13] = color;
                    if (i10 > iArr2.length) {
                    }
                    iArr2[i13] = iArr;
                    iArr2 = iArr2;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    i13 = i10;
                    depth2 = i8;
                    r42 = 1;
                    i12 = 0;
                    r02 = resources;
                } else {
                    r02 = resources;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    depth2 = depth2;
                    r42 = 1;
                    i12 = 0;
                }
            }
            int[] iArr7 = new int[i13];
            int[][] iArr8 = new int[i13];
            System.arraycopy(iArr3, 0, iArr7, 0, i13);
            System.arraycopy(iArr2, 0, iArr8, 0, i13);
            return new ColorStateList(iArr8, iArr7);
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
    }
}
