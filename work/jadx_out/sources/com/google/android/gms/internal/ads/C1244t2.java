package com.google.android.gms.internal.ads;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.google.android.gms.internal.ads.t2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1244t2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14192a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14193b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14194c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14195d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final C1376w2 f14196f;
    public final String[] g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14197h;

    /* renamed from: i, reason: collision with root package name */
    public final String f14198i;

    /* renamed from: j, reason: collision with root package name */
    public final C1244t2 f14199j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f14200k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f14201l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f14202m;

    public C1244t2(String str, String str2, long j6, long j7, C1376w2 c1376w2, String[] strArr, String str3, String str4, C1244t2 c1244t2) {
        boolean z5;
        this.f14192a = str;
        this.f14193b = str2;
        this.f14198i = str4;
        this.f14196f = c1376w2;
        this.g = strArr;
        if (str2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f14194c = z5;
        this.f14195d = j6;
        this.e = j7;
        str3.getClass();
        this.f14197h = str3;
        this.f14199j = c1244t2;
        this.f14200k = new HashMap();
        this.f14201l = new HashMap();
    }

    public static C1244t2 b(String str, long j6, long j7, C1376w2 c1376w2, String[] strArr, String str2, String str3, C1244t2 c1244t2) {
        return new C1244t2(str, null, j6, j7, c1376w2, strArr, str2, str3, c1244t2);
    }

    public static C1244t2 c(String str) {
        return new C1244t2(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder f(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C0567di c0567di = new C0567di();
            c0567di.f11874a = new SpannableStringBuilder();
            treeMap.put(str, c0567di);
        }
        CharSequence charSequence = ((C0567di) treeMap.get(str)).f11874a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final int a() {
        ArrayList arrayList = this.f14202m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final C1244t2 d(int i6) {
        ArrayList arrayList = this.f14202m;
        if (arrayList != null) {
            return (C1244t2) arrayList.get(i6);
        }
        throw new IndexOutOfBoundsException();
    }

    public final boolean e(long j6) {
        long j7 = this.e;
        long j8 = this.f14195d;
        if (j8 == -9223372036854775807L) {
            if (j7 == -9223372036854775807L) {
                return true;
            }
            j8 = -9223372036854775807L;
        }
        if (j8 <= j6 && j7 == -9223372036854775807L) {
            return true;
        }
        if (j8 != -9223372036854775807L || j6 >= j7) {
            return j8 <= j6 && j6 < j7;
        }
        return true;
    }

    public final void g(TreeSet treeSet, boolean z5) {
        String str = this.f14192a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z5 || equals || (equals2 && this.f14198i != null)) {
            long j6 = this.f14195d;
            if (j6 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j6));
            }
            long j7 = this.e;
            if (j7 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j7));
            }
        }
        if (this.f14202m != null) {
            for (int i6 = 0; i6 < this.f14202m.size(); i6++) {
                C1244t2 c1244t2 = (C1244t2) this.f14202m.get(i6);
                boolean z6 = true;
                if (!z5 && !equals) {
                    z6 = false;
                }
                c1244t2.g(treeSet, z6);
            }
        }
    }

    public final void h(long j6, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f14197h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (e(j6) && "div".equals(this.f14192a) && (str2 = this.f14198i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i6 = 0; i6 < a(); i6++) {
            d(i6).h(j6, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j6, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        String str2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C1244t2 c1244t2;
        int i11;
        C1376w2 h6;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Map map2 = map;
        int i18 = -1;
        int i19 = 1;
        if (e(j6)) {
            String str3 = this.f14197h;
            if (!"".equals(str3)) {
                str2 = str3;
            } else {
                str2 = str;
            }
            for (Map.Entry entry : this.f14201l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.f14200k;
                if (hashMap2.containsKey(str4)) {
                    i6 = ((Integer) hashMap2.get(str4)).intValue();
                } else {
                    i6 = 0;
                }
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i6 != intValue) {
                    C0567di c0567di = (C0567di) treeMap.get(str4);
                    c0567di.getClass();
                    C1332v2 c1332v2 = (C1332v2) hashMap.get(str2);
                    c1332v2.getClass();
                    C1376w2 h7 = K.h(this.f14196f, this.g, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0567di.f11874a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        c0567di.f11874a = spannableStringBuilder;
                    }
                    if (h7 == null) {
                        continue;
                    } else {
                        int i20 = h7.f15097h;
                        if (i20 == i18 && h7.f15098i == i18) {
                            i9 = -1;
                        } else {
                            if (i20 == i19) {
                                i7 = 1;
                            } else {
                                i7 = 0;
                            }
                            if (h7.f15098i == i19) {
                                i8 = 2;
                            } else {
                                i8 = 0;
                            }
                            i9 = i7 | i8;
                        }
                        if (i9 != i18) {
                            int i21 = h7.f15097h;
                            if (i21 == i18) {
                                if (h7.f15098i != i18) {
                                    i19 = 1;
                                } else {
                                    i19 = 1;
                                    i17 = -1;
                                    StyleSpan styleSpan = new StyleSpan(i17);
                                    i10 = 33;
                                    spannableStringBuilder.setSpan(styleSpan, i6, intValue, 33);
                                }
                            }
                            if (i21 == i19) {
                                i15 = 1;
                            } else {
                                i15 = 0;
                            }
                            if (h7.f15098i == i19) {
                                i16 = 2;
                            } else {
                                i16 = 0;
                            }
                            i17 = i15 | i16;
                            StyleSpan styleSpan2 = new StyleSpan(i17);
                            i10 = 33;
                            spannableStringBuilder.setSpan(styleSpan2, i6, intValue, 33);
                        } else {
                            i10 = 33;
                        }
                        if (h7.f15096f == i19) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i6, intValue, i10);
                        }
                        if (h7.g == i19) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i6, intValue, i10);
                        }
                        if (h7.f15094c) {
                            if (h7.f15094c) {
                                L.q(spannableStringBuilder, new ForegroundColorSpan(h7.f15093b), i6, intValue);
                            } else {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                        }
                        if (h7.e) {
                            if (h7.e) {
                                L.q(spannableStringBuilder, new BackgroundColorSpan(h7.f15095d), i6, intValue);
                            } else {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                        }
                        if (h7.f15092a != null) {
                            L.q(spannableStringBuilder, new TypefaceSpan(h7.f15092a), i6, intValue);
                        }
                        C1200s2 c1200s2 = h7.f15107r;
                        if (c1200s2 != null) {
                            int i22 = c1200s2.f14065a;
                            if (i22 == i18) {
                                int i23 = c1332v2.f14937j;
                                if (i23 == 2 || i23 == 1) {
                                    i14 = 3;
                                } else {
                                    i14 = 1;
                                }
                                i22 = i14;
                                i13 = 1;
                            } else {
                                i13 = c1200s2.f14066b;
                            }
                            int i24 = c1200s2.f14067c;
                            if (i24 == -2) {
                                i24 = 1;
                            }
                            L.q(spannableStringBuilder, new C0873kj(i22, i13, i24), i6, intValue);
                        }
                        int i25 = h7.f15102m;
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 4) {
                                spannableStringBuilder.setSpan(new Object(), i6, intValue, 33);
                            }
                        } else {
                            C1244t2 c1244t22 = this.f14199j;
                            while (true) {
                                if (c1244t22 != null) {
                                    C1376w2 h8 = K.h(c1244t22.f14196f, c1244t22.g, map2);
                                    if (h8 != null && h8.f15102m == 1) {
                                        break;
                                    } else {
                                        c1244t22 = c1244t22.f14199j;
                                    }
                                } else {
                                    c1244t22 = null;
                                    break;
                                }
                            }
                            if (c1244t22 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c1244t22);
                                while (true) {
                                    if (!arrayDeque.isEmpty()) {
                                        C1244t2 c1244t23 = (C1244t2) arrayDeque.pop();
                                        C1376w2 h9 = K.h(c1244t23.f14196f, c1244t23.g, map2);
                                        if (h9 != null && h9.f15102m == 3) {
                                            c1244t2 = c1244t23;
                                            break;
                                        }
                                        int a6 = c1244t23.a();
                                        while (true) {
                                            a6--;
                                            if (a6 >= 0) {
                                                arrayDeque.push(c1244t23.d(a6));
                                            }
                                        }
                                    } else {
                                        c1244t2 = null;
                                        break;
                                    }
                                }
                                if (c1244t2 != null) {
                                    if (c1244t2.a() == 1 && c1244t2.d(0).f14193b != null) {
                                        String str5 = c1244t2.d(0).f14193b;
                                        int i26 = AbstractC1230sp.f14158a;
                                        C1376w2 h10 = K.h(c1244t2.f14196f, c1244t2.g, map2);
                                        if (h10 != null) {
                                            i11 = h10.f15103n;
                                        } else {
                                            i11 = -1;
                                        }
                                        if (i11 == -1 && (h6 = K.h(c1244t22.f14196f, c1244t22.g, map2)) != null) {
                                            i11 = h6.f15103n;
                                        }
                                        spannableStringBuilder.setSpan(new Wi(str5, i11), i6, intValue, 33);
                                    } else {
                                        AbstractC0821jb.v("Skipping rubyText node without exactly one text child.");
                                    }
                                    if (h7.f15106q == 1) {
                                        L.q(spannableStringBuilder, new Object(), i6, intValue);
                                    }
                                    i12 = h7.f15099j;
                                    if (i12 == 1) {
                                        if (i12 != 2) {
                                            if (i12 == 3) {
                                                L.q(spannableStringBuilder, new RelativeSizeSpan(h7.f15100k / 100.0f), i6, intValue);
                                            }
                                        } else {
                                            L.q(spannableStringBuilder, new RelativeSizeSpan(h7.f15100k), i6, intValue);
                                        }
                                    } else {
                                        L.q(spannableStringBuilder, new AbsoluteSizeSpan((int) h7.f15100k, true), i6, intValue);
                                    }
                                    if ("p".equals(this.f14192a)) {
                                        float f6 = h7.f15108s;
                                        if (f6 != Float.MAX_VALUE) {
                                            c0567di.f11886o = (f6 * (-90.0f)) / 100.0f;
                                        }
                                        Layout.Alignment alignment = h7.f15104o;
                                        if (alignment != null) {
                                            c0567di.f11876c = alignment;
                                        }
                                        Layout.Alignment alignment2 = h7.f15105p;
                                        if (alignment2 != null) {
                                            c0567di.f11877d = alignment2;
                                        }
                                    }
                                    i18 = -1;
                                    i19 = 1;
                                }
                            }
                        }
                        if (h7.f15106q == 1) {
                        }
                        i12 = h7.f15099j;
                        if (i12 == 1) {
                        }
                        if ("p".equals(this.f14192a)) {
                        }
                        i18 = -1;
                        i19 = 1;
                    }
                }
            }
            int i27 = 0;
            while (i27 < a()) {
                d(i27).i(j6, map2, hashMap, str2, treeMap);
                i27++;
                map2 = map;
            }
        }
    }

    public final void j(long j6, boolean z5, String str, TreeMap treeMap) {
        String str2;
        long j7;
        TreeMap treeMap2;
        boolean z6;
        HashMap hashMap = this.f14200k;
        hashMap.clear();
        HashMap hashMap2 = this.f14201l;
        hashMap2.clear();
        String str3 = this.f14192a;
        if (!"metadata".equals(str3)) {
            String str4 = this.f14197h;
            if (!"".equals(str4)) {
                str2 = str4;
            } else {
                str2 = str;
            }
            if (this.f14194c && z5) {
                SpannableStringBuilder f6 = f(str2, treeMap);
                String str5 = this.f14193b;
                str5.getClass();
                f6.append((CharSequence) str5);
                return;
            }
            if ("br".equals(str3) && z5) {
                f(str2, treeMap).append('\n');
                return;
            }
            if (e(j6)) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    CharSequence charSequence = ((C0567di) entry.getValue()).f11874a;
                    charSequence.getClass();
                    hashMap.put(str6, Integer.valueOf(charSequence.length()));
                }
                boolean equals = "p".equals(str3);
                for (int i6 = 0; i6 < a(); i6++) {
                    C1244t2 d6 = d(i6);
                    if (z5 || equals) {
                        j7 = j6;
                        treeMap2 = treeMap;
                        z6 = true;
                    } else {
                        j7 = j6;
                        treeMap2 = treeMap;
                        z6 = false;
                    }
                    d6.j(j7, z6, str2, treeMap2);
                }
                if (equals) {
                    SpannableStringBuilder f7 = f(str2, treeMap);
                    int length = f7.length();
                    do {
                        length--;
                        if (length < 0) {
                            break;
                        }
                    } while (f7.charAt(length) == ' ');
                    if (length >= 0 && f7.charAt(length) != '\n') {
                        f7.append('\n');
                    }
                }
                for (Map.Entry entry2 : treeMap.entrySet()) {
                    String str7 = (String) entry2.getKey();
                    CharSequence charSequence2 = ((C0567di) entry2.getValue()).f11874a;
                    charSequence2.getClass();
                    hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
                }
            }
        }
    }
}
