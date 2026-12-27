package m;

import T4.C0128i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import f.AbstractC1735a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f22429a;

    /* renamed from: b, reason: collision with root package name */
    public C0128i f22430b;

    /* renamed from: c, reason: collision with root package name */
    public C0128i f22431c;

    /* renamed from: d, reason: collision with root package name */
    public C0128i f22432d;
    public C0128i e;

    /* renamed from: f, reason: collision with root package name */
    public C0128i f22433f;
    public C0128i g;

    /* renamed from: h, reason: collision with root package name */
    public C0128i f22434h;

    /* renamed from: i, reason: collision with root package name */
    public final U f22435i;

    /* renamed from: j, reason: collision with root package name */
    public int f22436j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f22437k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f22438l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22439m;

    public O(TextView textView) {
        this.f22429a = textView;
        this.f22435i = new U(textView);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, T4.i] */
    public static C0128i c(Context context, C1944x c1944x, int i6) {
        ColorStateList i7;
        synchronized (c1944x) {
            i7 = c1944x.f22658a.i(context, i6);
        }
        if (i7 != null) {
            ?? obj = new Object();
            obj.f3414b = true;
            obj.f3415c = i7;
            return obj;
        }
        return null;
    }

    public static void f(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i6;
        int i7;
        CharSequence subSequence;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i8 >= 30) {
                Q.b.a(editorInfo, text);
                return;
            }
            text.getClass();
            if (i8 >= 30) {
                Q.b.a(editorInfo, text);
                return;
            }
            int i9 = editorInfo.initialSelStart;
            int i10 = editorInfo.initialSelEnd;
            if (i9 > i10) {
                i6 = i10;
            } else {
                i6 = i9;
            }
            if (i9 <= i10) {
                i9 = i10;
            }
            int length = text.length();
            if (i6 >= 0 && i9 <= length) {
                int i11 = editorInfo.inputType & 4095;
                if (i11 != 129 && i11 != 225 && i11 != 18) {
                    if (length <= 2048) {
                        Q.c.a(editorInfo, text, i6, i9);
                        return;
                    }
                    int i12 = i9 - i6;
                    if (i12 > 1024) {
                        i7 = 0;
                    } else {
                        i7 = i12;
                    }
                    int i13 = 2048 - i7;
                    int min = Math.min(text.length() - i9, i13 - Math.min(i6, (int) (i13 * 0.8d)));
                    int min2 = Math.min(i6, i13 - min);
                    int i14 = i6 - min2;
                    if (Character.isLowSurrogate(text.charAt(i14))) {
                        i14++;
                        min2--;
                    }
                    if (Character.isHighSurrogate(text.charAt((i9 + min) - 1))) {
                        min--;
                    }
                    int i15 = min2 + i7;
                    int i16 = i15 + min;
                    if (i7 != i12) {
                        subSequence = TextUtils.concat(text.subSequence(i14, i14 + min2), text.subSequence(i9, min + i9));
                    } else {
                        subSequence = text.subSequence(i14, i16 + i14);
                    }
                    Q.c.a(editorInfo, subSequence, min2, i15);
                    return;
                }
                Q.c.a(editorInfo, null, 0, 0);
                return;
            }
            Q.c.a(editorInfo, null, 0, 0);
        }
    }

    public final void a(Drawable drawable, C0128i c0128i) {
        if (drawable != null && c0128i != null) {
            C1944x.e(drawable, c0128i, this.f22429a.getDrawableState());
        }
    }

    public final void b() {
        C0128i c0128i = this.f22430b;
        TextView textView = this.f22429a;
        if (c0128i != null || this.f22431c != null || this.f22432d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f22430b);
            a(compoundDrawables[1], this.f22431c);
            a(compoundDrawables[2], this.f22432d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f22433f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f22433f);
        a(compoundDrawablesRelative[2], this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(AttributeSet attributeSet, int i6) {
        String str;
        String str2;
        boolean z5;
        boolean z6;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        boolean z7;
        int i7;
        U u4;
        TypedArray obtainStyledAttributes;
        float f6;
        float f7;
        float f8;
        TypedArray obtainStyledAttributes2;
        int resourceId;
        Drawable drawable;
        int resourceId2;
        Drawable drawable2;
        int resourceId3;
        Drawable drawable3;
        int resourceId4;
        Drawable drawable4;
        int resourceId5;
        Drawable drawable5;
        int resourceId6;
        Drawable drawable6;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        ColorStateList colorStateList4;
        int resourceId7;
        int[] iArr;
        int autoSizeStepGranularity;
        int i8;
        int resourceId8;
        int length;
        LocaleList forLanguageTags;
        TextView textView = this.f22429a;
        Context context = textView.getContext();
        C1944x a6 = C1944x.a();
        int[] iArr2 = AbstractC1735a.f21334i;
        g2.e E5 = g2.e.E(context, attributeSet, iArr2, i6);
        O.S.o(textView, textView.getContext(), iArr2, attributeSet, (TypedArray) E5.f21498m, i6);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        int resourceId9 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f22430b = c(context, a6, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f22431c = c(context, a6, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f22432d = c(context, a6, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = c(context, a6, typedArray.getResourceId(2, 0));
        }
        int i9 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f22433f = c(context, a6, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, a6, typedArray.getResourceId(6, 0));
        }
        E5.G();
        boolean z8 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr3 = AbstractC1735a.f21350y;
        if (resourceId9 != -1) {
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(resourceId9, iArr3);
            g2.e eVar = new g2.e(context, obtainStyledAttributes3);
            if (!z8 && obtainStyledAttributes3.hasValue(14)) {
                z6 = obtainStyledAttributes3.getBoolean(14, false);
                z5 = true;
            } else {
                z5 = false;
                z6 = false;
            }
            j(context, eVar);
            if (i9 < 23) {
                if (obtainStyledAttributes3.hasValue(3)) {
                    colorStateList = eVar.s(3);
                } else {
                    colorStateList = null;
                }
                if (obtainStyledAttributes3.hasValue(4)) {
                    colorStateList2 = eVar.s(4);
                } else {
                    colorStateList2 = null;
                }
                if (obtainStyledAttributes3.hasValue(5)) {
                    colorStateList3 = eVar.s(5);
                    if (!obtainStyledAttributes3.hasValue(15)) {
                        str2 = obtainStyledAttributes3.getString(15);
                    } else {
                        str2 = null;
                    }
                    if (i9 < 26 && obtainStyledAttributes3.hasValue(13)) {
                        str = obtainStyledAttributes3.getString(13);
                    } else {
                        str = null;
                    }
                    eVar.G();
                }
            } else {
                colorStateList = null;
                colorStateList2 = null;
            }
            colorStateList3 = null;
            if (!obtainStyledAttributes3.hasValue(15)) {
            }
            if (i9 < 26) {
            }
            str = null;
            eVar.G();
        } else {
            str = null;
            str2 = null;
            z5 = false;
            z6 = false;
            colorStateList = null;
            colorStateList2 = null;
            colorStateList3 = null;
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3, i6, 0);
        g2.e eVar2 = new g2.e(context, obtainStyledAttributes4);
        if (!z8 && obtainStyledAttributes4.hasValue(14)) {
            z6 = obtainStyledAttributes4.getBoolean(14, false);
            z5 = true;
        }
        boolean z9 = z6;
        if (i9 < 23) {
            if (obtainStyledAttributes4.hasValue(3)) {
                colorStateList = eVar2.s(3);
            }
            if (obtainStyledAttributes4.hasValue(4)) {
                colorStateList2 = eVar2.s(4);
            }
            if (obtainStyledAttributes4.hasValue(5)) {
                colorStateList3 = eVar2.s(5);
            }
        }
        ColorStateList colorStateList5 = colorStateList;
        ColorStateList colorStateList6 = colorStateList2;
        ColorStateList colorStateList7 = colorStateList3;
        if (obtainStyledAttributes4.hasValue(15)) {
            str2 = obtainStyledAttributes4.getString(15);
        }
        if (i9 >= 26 && obtainStyledAttributes4.hasValue(13)) {
            str = obtainStyledAttributes4.getString(13);
        }
        if (i9 >= 28 && obtainStyledAttributes4.hasValue(0)) {
            z7 = z8;
            if (obtainStyledAttributes4.getDimensionPixelSize(0, -1) == 0) {
                textView.setTextSize(0, 0.0f);
            }
        } else {
            z7 = z8;
        }
        j(context, eVar2);
        eVar2.G();
        if (colorStateList5 != null) {
            textView.setTextColor(colorStateList5);
        }
        if (colorStateList6 != null) {
            textView.setHintTextColor(colorStateList6);
        }
        if (colorStateList7 != null) {
            textView.setLinkTextColor(colorStateList7);
        }
        if (!z7 && z5) {
            textView.setAllCaps(z9);
        }
        Typeface typeface = this.f22438l;
        if (typeface != null) {
            if (this.f22437k == -1) {
                textView.setTypeface(typeface, this.f22436j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            textView.setFontVariationSettings(str);
        }
        if (str2 != null) {
            if (i9 >= 24) {
                forLanguageTags = LocaleList.forLanguageTags(str2);
                textView.setTextLocales(forLanguageTags);
            } else {
                i7 = 0;
                textView.setTextLocale(Locale.forLanguageTag(str2.substring(0, str2.indexOf(44))));
                int[] iArr4 = AbstractC1735a.f21335j;
                u4 = this.f22435i;
                Context context2 = u4.f22475j;
                obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr4, i6, i7);
                TextView textView2 = u4.f22474i;
                O.S.o(textView2, textView2.getContext(), iArr4, attributeSet, obtainStyledAttributes, i6);
                if (obtainStyledAttributes.hasValue(5)) {
                    u4.f22468a = obtainStyledAttributes.getInt(5, i7);
                }
                if (!obtainStyledAttributes.hasValue(4)) {
                    f6 = obtainStyledAttributes.getDimension(4, -1.0f);
                } else {
                    f6 = -1.0f;
                }
                if (!obtainStyledAttributes.hasValue(2)) {
                    f7 = obtainStyledAttributes.getDimension(2, -1.0f);
                } else {
                    f7 = -1.0f;
                }
                if (!obtainStyledAttributes.hasValue(1)) {
                    f8 = obtainStyledAttributes.getDimension(1, -1.0f);
                } else {
                    f8 = -1.0f;
                }
                if (obtainStyledAttributes.hasValue(3) && (resourceId8 = obtainStyledAttributes.getResourceId(3, 0)) > 0) {
                    TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId8);
                    length = obtainTypedArray.length();
                    int[] iArr5 = new int[length];
                    if (length > 0) {
                        for (int i10 = 0; i10 < length; i10++) {
                            iArr5[i10] = obtainTypedArray.getDimensionPixelSize(i10, -1);
                        }
                        u4.f22472f = U.b(iArr5);
                        u4.i();
                    }
                    obtainTypedArray.recycle();
                }
                obtainStyledAttributes.recycle();
                if (!u4.j()) {
                    if (u4.f22468a == 1) {
                        if (!u4.g) {
                            DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                            if (f7 == -1.0f) {
                                i8 = 2;
                                f7 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                            } else {
                                i8 = 2;
                            }
                            if (f8 == -1.0f) {
                                f8 = TypedValue.applyDimension(i8, 112.0f, displayMetrics);
                            }
                            float f9 = f8;
                            if (f6 == -1.0f) {
                                f6 = 1.0f;
                            }
                            u4.k(f7, f9, f6);
                        }
                        u4.h();
                    }
                } else {
                    u4.f22468a = 0;
                }
                if (R.b.e && u4.f22468a != 0) {
                    iArr = u4.f22472f;
                    if (iArr.length > 0) {
                        autoSizeStepGranularity = textView.getAutoSizeStepGranularity();
                        if (autoSizeStepGranularity != -1.0f) {
                            textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(u4.f22471d), Math.round(u4.e), Math.round(u4.f22470c), 0);
                        } else {
                            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, 0);
                        }
                    }
                }
                obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr4);
                resourceId = obtainStyledAttributes2.getResourceId(8, -1);
                if (resourceId == -1) {
                    drawable = a6.b(context, resourceId);
                } else {
                    drawable = null;
                }
                resourceId2 = obtainStyledAttributes2.getResourceId(13, -1);
                if (resourceId2 == -1) {
                    drawable2 = a6.b(context, resourceId2);
                } else {
                    drawable2 = null;
                }
                resourceId3 = obtainStyledAttributes2.getResourceId(9, -1);
                if (resourceId3 == -1) {
                    drawable3 = a6.b(context, resourceId3);
                } else {
                    drawable3 = null;
                }
                resourceId4 = obtainStyledAttributes2.getResourceId(6, -1);
                if (resourceId4 == -1) {
                    drawable4 = a6.b(context, resourceId4);
                } else {
                    drawable4 = null;
                }
                resourceId5 = obtainStyledAttributes2.getResourceId(10, -1);
                if (resourceId5 == -1) {
                    drawable5 = a6.b(context, resourceId5);
                } else {
                    drawable5 = null;
                }
                resourceId6 = obtainStyledAttributes2.getResourceId(7, -1);
                if (resourceId6 == -1) {
                    drawable6 = a6.b(context, resourceId6);
                } else {
                    drawable6 = null;
                }
                if (drawable5 != null && drawable6 == null) {
                    if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                        Drawable drawable7 = compoundDrawablesRelative[0];
                        if (drawable7 == null && compoundDrawablesRelative[2] == null) {
                            Drawable[] compoundDrawables = textView.getCompoundDrawables();
                            if (drawable == null) {
                                drawable = compoundDrawables[0];
                            }
                            if (drawable2 == null) {
                                drawable2 = compoundDrawables[1];
                            }
                            if (drawable3 == null) {
                                drawable3 = compoundDrawables[2];
                            }
                            if (drawable4 == null) {
                                drawable4 = compoundDrawables[3];
                            }
                            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                        } else {
                            if (drawable2 == null) {
                                drawable2 = compoundDrawablesRelative[1];
                            }
                            Drawable drawable8 = compoundDrawablesRelative[2];
                            if (drawable4 == null) {
                                drawable4 = compoundDrawablesRelative[3];
                            }
                            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                        }
                    }
                } else {
                    Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
                    if (drawable5 == null) {
                        drawable5 = compoundDrawablesRelative2[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative2[1];
                    }
                    if (drawable6 == null) {
                        drawable6 = compoundDrawablesRelative2[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative2[3];
                    }
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
                }
                if (obtainStyledAttributes2.hasValue(11)) {
                    if (!obtainStyledAttributes2.hasValue(11) || (resourceId7 = obtainStyledAttributes2.getResourceId(11, 0)) == 0 || (colorStateList4 = c2.a.p(context, resourceId7)) == null) {
                        colorStateList4 = obtainStyledAttributes2.getColorStateList(11);
                    }
                    com.bumptech.glide.d.P(textView, colorStateList4);
                }
                if (obtainStyledAttributes2.hasValue(12)) {
                    PorterDuff.Mode d6 = AbstractC1905b0.d(obtainStyledAttributes2.getInt(12, -1), null);
                    if (Build.VERSION.SDK_INT >= 24) {
                        D.c.n(textView, d6);
                    } else if (textView instanceof R.l) {
                        ((R.l) textView).setSupportCompoundDrawablesTintMode(d6);
                    }
                }
                dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(15, -1);
                dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(18, -1);
                dimensionPixelSize3 = obtainStyledAttributes2.getDimensionPixelSize(19, -1);
                obtainStyledAttributes2.recycle();
                if (dimensionPixelSize != -1) {
                    com.bumptech.glide.d.Q(textView, dimensionPixelSize);
                }
                if (dimensionPixelSize2 != -1) {
                    com.bumptech.glide.d.R(textView, dimensionPixelSize2);
                }
                if (dimensionPixelSize3 == -1) {
                    com.bumptech.glide.d.h(dimensionPixelSize3);
                    if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                        textView.setLineSpacing(dimensionPixelSize3 - r1, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i7 = 0;
        int[] iArr42 = AbstractC1735a.f21335j;
        u4 = this.f22435i;
        Context context22 = u4.f22475j;
        obtainStyledAttributes = context22.obtainStyledAttributes(attributeSet, iArr42, i6, i7);
        TextView textView22 = u4.f22474i;
        O.S.o(textView22, textView22.getContext(), iArr42, attributeSet, obtainStyledAttributes, i6);
        if (obtainStyledAttributes.hasValue(5)) {
        }
        if (!obtainStyledAttributes.hasValue(4)) {
        }
        if (!obtainStyledAttributes.hasValue(2)) {
        }
        if (!obtainStyledAttributes.hasValue(1)) {
        }
        if (obtainStyledAttributes.hasValue(3)) {
            TypedArray obtainTypedArray2 = obtainStyledAttributes.getResources().obtainTypedArray(resourceId8);
            length = obtainTypedArray2.length();
            int[] iArr52 = new int[length];
            if (length > 0) {
            }
            obtainTypedArray2.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!u4.j()) {
        }
        if (R.b.e) {
            iArr = u4.f22472f;
            if (iArr.length > 0) {
            }
        }
        obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr42);
        resourceId = obtainStyledAttributes2.getResourceId(8, -1);
        if (resourceId == -1) {
        }
        resourceId2 = obtainStyledAttributes2.getResourceId(13, -1);
        if (resourceId2 == -1) {
        }
        resourceId3 = obtainStyledAttributes2.getResourceId(9, -1);
        if (resourceId3 == -1) {
        }
        resourceId4 = obtainStyledAttributes2.getResourceId(6, -1);
        if (resourceId4 == -1) {
        }
        resourceId5 = obtainStyledAttributes2.getResourceId(10, -1);
        if (resourceId5 == -1) {
        }
        resourceId6 = obtainStyledAttributes2.getResourceId(7, -1);
        if (resourceId6 == -1) {
        }
        if (drawable5 != null) {
        }
        Drawable[] compoundDrawablesRelative22 = textView.getCompoundDrawablesRelative();
        if (drawable5 == null) {
        }
        if (drawable2 == null) {
        }
        if (drawable6 == null) {
        }
        if (drawable4 == null) {
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        if (obtainStyledAttributes2.hasValue(11)) {
        }
        if (obtainStyledAttributes2.hasValue(12)) {
        }
        dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(15, -1);
        dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(18, -1);
        dimensionPixelSize3 = obtainStyledAttributes2.getDimensionPixelSize(19, -1);
        obtainStyledAttributes2.recycle();
        if (dimensionPixelSize != -1) {
        }
        if (dimensionPixelSize2 != -1) {
        }
        if (dimensionPixelSize3 == -1) {
        }
    }

    public final void e(Context context, int i6) {
        String string;
        ColorStateList s4;
        ColorStateList s5;
        ColorStateList s6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, AbstractC1735a.f21350y);
        g2.e eVar = new g2.e(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f22429a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 23) {
            if (obtainStyledAttributes.hasValue(3) && (s6 = eVar.s(3)) != null) {
                textView.setTextColor(s6);
            }
            if (obtainStyledAttributes.hasValue(5) && (s5 = eVar.s(5)) != null) {
                textView.setLinkTextColor(s5);
            }
            if (obtainStyledAttributes.hasValue(4) && (s4 = eVar.s(4)) != null) {
                textView.setHintTextColor(s4);
            }
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, eVar);
        if (i7 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            textView.setFontVariationSettings(string);
        }
        eVar.G();
        Typeface typeface = this.f22438l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f22436j);
        }
    }

    public final void g(int i6, int i7, int i8, int i9) {
        U u4 = this.f22435i;
        if (u4.j()) {
            DisplayMetrics displayMetrics = u4.f22475j.getResources().getDisplayMetrics();
            u4.k(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (u4.h()) {
                u4.a();
            }
        }
    }

    public final void h(int[] iArr, int i6) {
        U u4 = this.f22435i;
        if (u4.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i6 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = u4.f22475j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArr2[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                u4.f22472f = U.b(iArr2);
                if (!u4.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                u4.g = false;
            }
            if (u4.h()) {
                u4.a();
            }
        }
    }

    public final void i(int i6) {
        U u4 = this.f22435i;
        if (u4.j()) {
            if (i6 != 0) {
                if (i6 == 1) {
                    DisplayMetrics displayMetrics = u4.f22475j.getResources().getDisplayMetrics();
                    u4.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (u4.h()) {
                        u4.a();
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException(Up.j(i6, "Unknown auto-size text type: "));
            }
            u4.f22468a = 0;
            u4.f22471d = -1.0f;
            u4.e = -1.0f;
            u4.f22470c = -1.0f;
            u4.f22472f = new int[0];
            u4.f22469b = false;
        }
    }

    public final void j(Context context, g2.e eVar) {
        String string;
        Typeface create;
        boolean z5;
        boolean z6;
        Typeface create2;
        int i6 = this.f22436j;
        TypedArray typedArray = (TypedArray) eVar.f21498m;
        this.f22436j = typedArray.getInt(2, i6);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            int i8 = typedArray.getInt(11, -1);
            this.f22437k = i8;
            if (i8 != -1) {
                this.f22436j &= 2;
            }
        }
        int i9 = 10;
        boolean z7 = false;
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f22439m = false;
                int i10 = typedArray.getInt(1, 1);
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            this.f22438l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f22438l = Typeface.SERIF;
                    return;
                }
                this.f22438l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f22438l = null;
        if (typedArray.hasValue(12)) {
            i9 = 12;
        }
        int i11 = this.f22437k;
        int i12 = this.f22436j;
        if (!context.isRestricted()) {
            try {
                Typeface v5 = eVar.v(i9, this.f22436j, new N(this, i11, i12, new WeakReference(this.f22429a)));
                if (v5 != null) {
                    if (i7 >= 28 && this.f22437k != -1) {
                        Typeface create3 = Typeface.create(v5, 0);
                        int i13 = this.f22437k;
                        if ((this.f22436j & 2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        create2 = Typeface.create(create3, i13, z6);
                        this.f22438l = create2;
                    } else {
                        this.f22438l = v5;
                    }
                }
                if (this.f22438l == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f22439m = z5;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f22438l == null && (string = typedArray.getString(i9)) != null) {
            if (Build.VERSION.SDK_INT >= 28 && this.f22437k != -1) {
                Typeface create4 = Typeface.create(string, 0);
                int i14 = this.f22437k;
                if ((this.f22436j & 2) != 0) {
                    z7 = true;
                }
                create = Typeface.create(create4, i14, z7);
                this.f22438l = create;
                return;
            }
            this.f22438l = Typeface.create(string, this.f22436j);
        }
    }
}
