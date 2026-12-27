package C0;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import com.luutinhit.launcher6.Launcher;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f655a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f656b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f657c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f658d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f659f = {R.attr.name, R.attr.animation};
    public static final int[] g = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f660h = {R.attr.ordering};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f661i = {R.attr.valueFrom, R.attr.valueTo, R.attr.valueType, R.attr.propertyName};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f662j = {R.attr.value, R.attr.interpolator, R.attr.valueType, R.attr.fraction};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f663k = {R.attr.propertyName, R.attr.pathData, R.attr.propertyXName, R.attr.propertyYName};

    /* JADX WARN: Code restructure failed: missing block: B:10:0x03a1, code lost:
    
        r2 = new android.animation.Animator[r10.size()];
        r3 = r10.size();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x03ac, code lost:
    
        if (r1 >= r3) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x03ae, code lost:
    
        r4 = r10.get(r1);
        r1 = r1 + 1;
        r2[r11] = (android.animation.Animator) r4;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x03bc, code lost:
    
        if (r32 != 0) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x03be, code lost:
    
        r31.playTogether(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x03c1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x03c2, code lost:
    
        r31.playSequentially(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x03c5, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x039d, code lost:
    
        if (r31 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x039f, code lost:
    
        if (r10 == null) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0379  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i6) {
        int i7;
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        int i8;
        String str;
        boolean z5;
        int i9;
        PropertyValuesHolder propertyValuesHolder;
        int size;
        float fraction;
        int i10;
        int i11;
        int i12;
        Keyframe ofObject;
        Keyframe ofObject2;
        String str2;
        TypedValue peekValue;
        boolean z6;
        int i13;
        Keyframe ofInt;
        int i14;
        float f6;
        int i15;
        TypedValue peekValue2;
        int i16;
        Resources.Theme theme2;
        int i17;
        AttributeSet attributeSet3;
        Resources resources2;
        XmlResourceParser xmlResourceParser2;
        ValueAnimator valueAnimator;
        int depth = xmlResourceParser.getDepth();
        ValueAnimator valueAnimator2 = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z7 = false;
            int i18 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i19 = 1;
            if (next == 1) {
                break;
            }
            int i20 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    valueAnimator = objectAnimator;
                } else if (name.equals("animator")) {
                    valueAnimator = d(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else {
                    Resources resources3 = resources;
                    Resources.Theme theme3 = theme;
                    XmlResourceParser xmlResourceParser3 = xmlResourceParser;
                    if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray h6 = G.b.h(resources3, theme3, attributeSet, f660h);
                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "ordering") != null) {
                            theme2 = theme3;
                            i17 = h6.getInt(0, 0);
                            attributeSet3 = attributeSet;
                            xmlResourceParser2 = xmlResourceParser3;
                            resources2 = resources3;
                        } else {
                            theme2 = theme3;
                            i17 = 0;
                            attributeSet3 = attributeSet;
                            resources2 = resources3;
                            xmlResourceParser2 = xmlResourceParser3;
                        }
                        a(context, resources2, theme2, xmlResourceParser2, attributeSet3, animatorSet2, i17);
                        valueAnimator2 = animatorSet2;
                        h6.recycle();
                        i7 = depth;
                        if (animatorSet != null && !z7) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(valueAnimator2);
                        }
                        depth = i7;
                    } else {
                        String str3 = "propertyValuesHolder";
                        if (name.equals("propertyValuesHolder")) {
                            AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser3);
                            ArrayList arrayList2 = null;
                            while (true) {
                                int eventType = xmlResourceParser3.getEventType();
                                if (eventType == i18 || eventType == i19) {
                                    break;
                                }
                                if (eventType != i20) {
                                    xmlResourceParser3.next();
                                } else {
                                    if (xmlResourceParser3.getName().equals(str3)) {
                                        TypedArray h7 = G.b.h(resources3, theme3, asAttributeSet, f661i);
                                        String d6 = G.b.d(h7, xmlResourceParser3, "propertyName", i18);
                                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (!z5) {
                                            i9 = 4;
                                        } else {
                                            i9 = h7.getInt(i20, 4);
                                        }
                                        attributeSet2 = asAttributeSet;
                                        int i21 = i9;
                                        ArrayList arrayList3 = null;
                                        while (true) {
                                            int next2 = xmlResourceParser3.next();
                                            i8 = depth;
                                            if (next2 == 3 || next2 == 1) {
                                                break;
                                            }
                                            if (xmlResourceParser3.getName().equals("keyframe")) {
                                                int[] iArr = f662j;
                                                str2 = str3;
                                                if (i21 == 4) {
                                                    TypedArray h8 = G.b.h(resources3, theme3, Xml.asAttributeSet(xmlResourceParser3), iArr);
                                                    if (!G.b.e(xmlResourceParser3, "value")) {
                                                        peekValue2 = null;
                                                    } else {
                                                        peekValue2 = h8.peekValue(0);
                                                    }
                                                    if (peekValue2 != null && c(peekValue2.type)) {
                                                        i16 = 3;
                                                    } else {
                                                        i16 = 0;
                                                    }
                                                    h8.recycle();
                                                    i21 = i16;
                                                }
                                                TypedArray h9 = G.b.h(resources3, theme3, Xml.asAttributeSet(xmlResourceParser3), iArr);
                                                float f7 = -1.0f;
                                                if (G.b.e(xmlResourceParser3, "fraction")) {
                                                    f7 = h9.getFloat(3, -1.0f);
                                                }
                                                if (!G.b.e(xmlResourceParser3, "value")) {
                                                    peekValue = null;
                                                } else {
                                                    peekValue = h9.peekValue(0);
                                                }
                                                if (peekValue != null) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (i21 == 4) {
                                                    if (z6 && c(peekValue.type)) {
                                                        i13 = 3;
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                } else {
                                                    i13 = i21;
                                                }
                                                if (z6) {
                                                    if (i13 != 0) {
                                                        if (i13 != 1 && i13 != 3) {
                                                            ofInt = null;
                                                        } else {
                                                            if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "value") != null) {
                                                                i15 = h9.getInt(0, 0);
                                                            } else {
                                                                i15 = 0;
                                                            }
                                                            ofInt = Keyframe.ofInt(f7, i15);
                                                        }
                                                    } else {
                                                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "value") != null) {
                                                            f6 = h9.getFloat(0, 0.0f);
                                                        } else {
                                                            f6 = 0.0f;
                                                        }
                                                        ofInt = Keyframe.ofFloat(f7, f6);
                                                    }
                                                } else if (i13 == 0) {
                                                    ofInt = Keyframe.ofFloat(f7);
                                                } else {
                                                    ofInt = Keyframe.ofInt(f7);
                                                }
                                                if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null) {
                                                    i14 = h9.getResourceId(1, 0);
                                                } else {
                                                    i14 = 0;
                                                }
                                                if (i14 > 0) {
                                                    ofInt.setInterpolator(AnimationUtils.loadInterpolator(context, i14));
                                                }
                                                h9.recycle();
                                                if (ofInt != null) {
                                                    if (arrayList3 == null) {
                                                        arrayList3 = new ArrayList();
                                                    }
                                                    arrayList3.add(ofInt);
                                                }
                                                xmlResourceParser3.next();
                                            } else {
                                                str2 = str3;
                                            }
                                            resources3 = resources;
                                            theme3 = theme;
                                            depth = i8;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
                                            Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                            Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                            float fraction2 = keyframe2.getFraction();
                                            int i22 = size;
                                            Class cls = Integer.TYPE;
                                            Class cls2 = Float.TYPE;
                                            if (fraction2 < 1.0f) {
                                                if (fraction2 < 0.0f) {
                                                    keyframe2.setFraction(1.0f);
                                                } else {
                                                    int size2 = arrayList3.size();
                                                    if (keyframe2.getType() == cls2) {
                                                        ofObject2 = Keyframe.ofFloat(1.0f);
                                                    } else if (keyframe2.getType() == cls) {
                                                        ofObject2 = Keyframe.ofInt(1.0f);
                                                    } else {
                                                        ofObject2 = Keyframe.ofObject(1.0f);
                                                    }
                                                    arrayList3.add(size2, ofObject2);
                                                    i22++;
                                                    fraction = keyframe.getFraction();
                                                    if (fraction != 0.0f) {
                                                        if (fraction < 0.0f) {
                                                            keyframe.setFraction(0.0f);
                                                        } else {
                                                            if (keyframe.getType() == cls2) {
                                                                ofObject = Keyframe.ofFloat(0.0f);
                                                            } else if (keyframe.getType() == cls) {
                                                                ofObject = Keyframe.ofInt(0.0f);
                                                            } else {
                                                                ofObject = Keyframe.ofObject(0.0f);
                                                            }
                                                            arrayList3.add(0, ofObject);
                                                            i22++;
                                                        }
                                                    }
                                                    i10 = i22;
                                                    Keyframe[] keyframeArr = new Keyframe[i10];
                                                    arrayList3.toArray(keyframeArr);
                                                    i11 = 0;
                                                    while (i11 < i10) {
                                                        Keyframe keyframe3 = keyframeArr[i11];
                                                        if (keyframe3.getFraction() < 0.0f) {
                                                            if (i11 == 0) {
                                                                keyframe3.setFraction(0.0f);
                                                            } else {
                                                                int i23 = i10 - 1;
                                                                if (i11 == i23) {
                                                                    keyframe3.setFraction(1.0f);
                                                                } else {
                                                                    int i24 = i11;
                                                                    for (int i25 = i11 + 1; i25 < i23 && keyframeArr[i25].getFraction() < 0.0f; i25++) {
                                                                        i24 = i25;
                                                                    }
                                                                    float fraction3 = (keyframeArr[i24 + 1].getFraction() - keyframeArr[i11 - 1].getFraction()) / ((i24 - i11) + 2);
                                                                    int i26 = i11;
                                                                    while (i26 <= i24) {
                                                                        keyframeArr[i26].setFraction(keyframeArr[i26 - 1].getFraction() + fraction3);
                                                                        i26++;
                                                                        i10 = i10;
                                                                    }
                                                                    i12 = i10;
                                                                    i11++;
                                                                    i10 = i12;
                                                                }
                                                            }
                                                        }
                                                        i12 = i10;
                                                        i11++;
                                                        i10 = i12;
                                                    }
                                                    propertyValuesHolder = PropertyValuesHolder.ofKeyframe(d6, keyframeArr);
                                                    if (i21 == 3) {
                                                        propertyValuesHolder.setEvaluator(g.f677a);
                                                    }
                                                }
                                            }
                                            fraction = keyframe.getFraction();
                                            if (fraction != 0.0f) {
                                            }
                                            i10 = i22;
                                            Keyframe[] keyframeArr2 = new Keyframe[i10];
                                            arrayList3.toArray(keyframeArr2);
                                            i11 = 0;
                                            while (i11 < i10) {
                                            }
                                            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(d6, keyframeArr2);
                                            if (i21 == 3) {
                                            }
                                        } else {
                                            propertyValuesHolder = null;
                                        }
                                        if (propertyValuesHolder == null) {
                                            propertyValuesHolder = b(h7, i9, 0, 1, d6);
                                        }
                                        if (propertyValuesHolder != null) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(propertyValuesHolder);
                                        }
                                        h7.recycle();
                                    } else {
                                        attributeSet2 = asAttributeSet;
                                        i8 = depth;
                                        str = str3;
                                    }
                                    xmlResourceParser.next();
                                    resources3 = resources;
                                    theme3 = theme;
                                    xmlResourceParser3 = xmlResourceParser;
                                    asAttributeSet = attributeSet2;
                                    depth = i8;
                                    str3 = str;
                                    i18 = 3;
                                    i19 = 1;
                                    i20 = 2;
                                }
                            }
                            i7 = depth;
                            if (arrayList2 != null) {
                                int size3 = arrayList2.size();
                                propertyValuesHolderArr = new PropertyValuesHolder[size3];
                                for (int i27 = 0; i27 < size3; i27++) {
                                    propertyValuesHolderArr[i27] = (PropertyValuesHolder) arrayList2.get(i27);
                                }
                            } else {
                                propertyValuesHolderArr = null;
                            }
                            if (propertyValuesHolderArr != null && (valueAnimator2 instanceof ValueAnimator)) {
                                valueAnimator2.setValues(propertyValuesHolderArr);
                            }
                            z7 = true;
                            if (animatorSet != null) {
                                if (arrayList == null) {
                                }
                                arrayList.add(valueAnimator2);
                            }
                            depth = i7;
                        } else {
                            throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                        }
                    }
                }
                valueAnimator2 = valueAnimator;
                i7 = depth;
                if (animatorSet != null) {
                }
                depth = i7;
            }
        }
    }

    public static PropertyValuesHolder b(TypedArray typedArray, int i6, int i7, int i8, String str) {
        boolean z5;
        int i9;
        boolean z6;
        int i10;
        boolean z7;
        g gVar;
        int i11;
        int i12;
        int i13;
        float f6;
        PropertyValuesHolder ofFloat;
        float f7;
        float f8;
        TypedValue peekValue = typedArray.peekValue(i7);
        int i14 = 0;
        if (peekValue != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            i9 = peekValue.type;
        } else {
            i9 = 0;
        }
        TypedValue peekValue2 = typedArray.peekValue(i8);
        if (peekValue2 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            i10 = peekValue2.type;
        } else {
            i10 = 0;
        }
        if (i6 == 4) {
            if ((z5 && c(i9)) || (z6 && c(i10))) {
                i6 = 3;
            } else {
                i6 = 0;
            }
        }
        if (i6 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        PropertyValuesHolder propertyValuesHolder = null;
        if (i6 == 2) {
            String string = typedArray.getString(i7);
            String string2 = typedArray.getString(i8);
            H.d[] l2 = com.bumptech.glide.d.l(string);
            H.d[] l5 = com.bumptech.glide.d.l(string2);
            if (l2 != null || l5 != null) {
                if (l2 != null) {
                    f fVar = new f(i14);
                    if (l5 != null) {
                        if (com.bumptech.glide.d.f(l2, l5)) {
                            return PropertyValuesHolder.ofObject(str, fVar, l2, l5);
                        }
                        throw new InflateException(" Can't morph from " + string + " to " + string2);
                    }
                    return PropertyValuesHolder.ofObject(str, fVar, l2);
                }
                if (l5 != null) {
                    return PropertyValuesHolder.ofObject(str, new f(i14), l5);
                }
            }
            return null;
        }
        if (i6 == 3) {
            gVar = g.f677a;
        } else {
            gVar = null;
        }
        if (z7) {
            if (z5) {
                if (i9 == 5) {
                    f7 = typedArray.getDimension(i7, 0.0f);
                } else {
                    f7 = typedArray.getFloat(i7, 0.0f);
                }
                if (z6) {
                    if (i10 == 5) {
                        f8 = typedArray.getDimension(i8, 0.0f);
                    } else {
                        f8 = typedArray.getFloat(i8, 0.0f);
                    }
                    ofFloat = PropertyValuesHolder.ofFloat(str, f7, f8);
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, f7);
                }
            } else {
                if (i10 == 5) {
                    f6 = typedArray.getDimension(i8, 0.0f);
                } else {
                    f6 = typedArray.getFloat(i8, 0.0f);
                }
                ofFloat = PropertyValuesHolder.ofFloat(str, f6);
            }
            propertyValuesHolder = ofFloat;
        } else if (z5) {
            if (i9 == 5) {
                i12 = (int) typedArray.getDimension(i7, 0.0f);
            } else if (c(i9)) {
                i12 = typedArray.getColor(i7, 0);
            } else {
                i12 = typedArray.getInt(i7, 0);
            }
            if (z6) {
                if (i10 == 5) {
                    i13 = (int) typedArray.getDimension(i8, 0.0f);
                } else if (c(i10)) {
                    i13 = typedArray.getColor(i8, 0);
                } else {
                    i13 = typedArray.getInt(i8, 0);
                }
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i12, i13);
            } else {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i12);
            }
        } else if (z6) {
            if (i10 == 5) {
                i11 = (int) typedArray.getDimension(i8, 0.0f);
            } else if (c(i10)) {
                i11 = typedArray.getColor(i8, 0);
            } else {
                i11 = typedArray.getInt(i8, 0);
            }
            propertyValuesHolder = PropertyValuesHolder.ofInt(str, i11);
        }
        if (propertyValuesHolder != null && gVar != null) {
            propertyValuesHolder.setEvaluator(gVar);
        }
        return propertyValuesHolder;
    }

    public static boolean c(int i6) {
        if (i6 >= 28 && i6 <= 31) {
            return true;
        }
        return false;
    }

    public static ValueAnimator d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        int i8;
        int i9;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        boolean z7;
        int i10;
        boolean z8;
        int i11;
        int i12 = 0;
        TypedArray h6 = G.b.h(resources, theme, attributeSet, g);
        TypedArray h7 = G.b.h(resources, theme, attributeSet, f663k);
        if (objectAnimator == null) {
            valueAnimator = new ValueAnimator();
        } else {
            valueAnimator = objectAnimator;
        }
        boolean e4 = G.b.e(xmlResourceParser, "duration");
        int i13 = Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
        if (e4) {
            i13 = h6.getInt(1, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT);
        }
        long j6 = i13;
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startOffset") != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            i6 = 0;
        } else {
            i6 = h6.getInt(2, 0);
        }
        long j7 = i6;
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            i7 = 4;
        } else {
            i7 = h6.getInt(7, 4);
        }
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueFrom") != null && xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueTo") != null) {
            if (i7 == 4) {
                TypedValue peekValue = h6.peekValue(5);
                if (peekValue != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    i10 = peekValue.type;
                } else {
                    i10 = 0;
                }
                TypedValue peekValue2 = h6.peekValue(6);
                if (peekValue2 != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i11 = peekValue2.type;
                } else {
                    i11 = 0;
                }
                if ((z7 && c(i10)) || (z8 && c(i11))) {
                    i7 = 3;
                } else {
                    i7 = 0;
                }
            }
            PropertyValuesHolder b2 = b(h6, i7, 5, 6, "");
            if (b2 != null) {
                valueAnimator.setValues(b2);
            }
        }
        valueAnimator.setDuration(j6);
        valueAnimator.setStartDelay(j7);
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatCount") != null) {
            i8 = h6.getInt(3, 0);
        } else {
            i8 = 0;
        }
        valueAnimator.setRepeatCount(i8);
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatMode") != null) {
            i9 = h6.getInt(4, 1);
        } else {
            i9 = 1;
        }
        valueAnimator.setRepeatMode(i9);
        if (h7 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator;
            String d6 = G.b.d(h7, xmlResourceParser, "pathData", 1);
            if (d6 != null) {
                String d7 = G.b.d(h7, xmlResourceParser, "propertyXName", 2);
                String d8 = G.b.d(h7, xmlResourceParser, "propertyYName", 3);
                if (i7 != 2) {
                }
                if (d7 == null && d8 == null) {
                    throw new InflateException(h7.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path m5 = com.bumptech.glide.d.m(d6);
                PathMeasure pathMeasure = new PathMeasure(m5, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f6 = 0.0f;
                do {
                    f6 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f6));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(m5, false);
                int min = Math.min(100, ((int) (f6 / 0.5f)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f7 = f6 / (min - 1);
                valueAnimator2 = valueAnimator;
                float f8 = 0.0f;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    propertyValuesHolder = null;
                    if (i14 >= min) {
                        break;
                    }
                    int i16 = i14;
                    pathMeasure2.getPosTan(f8 - ((Float) arrayList.get(i15)).floatValue(), fArr3, null);
                    fArr[i16] = fArr3[0];
                    fArr2[i16] = fArr3[1];
                    int i17 = i15 + 1;
                    f8 += f7;
                    if (i17 < arrayList.size() && f8 > ((Float) arrayList.get(i17)).floatValue()) {
                        pathMeasure2.nextContour();
                        i15 = i17;
                    }
                    i14 = i16 + 1;
                }
                if (d7 != null) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(d7, fArr);
                } else {
                    propertyValuesHolder2 = null;
                }
                if (d8 != null) {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(d8, fArr2);
                }
                if (propertyValuesHolder2 == null) {
                    objectAnimator2.setValues(propertyValuesHolder);
                } else if (propertyValuesHolder == null) {
                    objectAnimator2.setValues(propertyValuesHolder2);
                } else {
                    objectAnimator2.setValues(propertyValuesHolder2, propertyValuesHolder);
                }
                i12 = 0;
            } else {
                valueAnimator2 = valueAnimator;
                i12 = 0;
                objectAnimator2.setPropertyName(G.b.d(h7, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator;
        }
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null) {
            i12 = h6.getResourceId(i12, i12);
        }
        if (i12 > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(AnimationUtils.loadInterpolator(context, i12));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        h6.recycle();
        if (h7 != null) {
            h7.recycle();
        }
        return valueAnimator3;
    }
}
