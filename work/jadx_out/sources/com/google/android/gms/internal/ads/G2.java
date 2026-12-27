package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class G2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f8259a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f8260b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Map f8261c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f8262d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f8261c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f8262d = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannedString a(String str, String str2, List list) {
        char c6;
        boolean z5;
        int i6;
        char c7;
        char c8;
        int i7 = -1;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            String str3 = "";
            if (i9 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    e(str, (D2) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                e(str, new D2("", i8, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            int i10 = i9 + 1;
            char charAt = str2.charAt(i9);
            if (charAt != '&') {
                if (charAt != '<') {
                    spannableStringBuilder.append(charAt);
                } else if (i10 < str2.length()) {
                    char charAt2 = str2.charAt(i10);
                    int indexOf = str2.indexOf(62, i10);
                    if (indexOf == i7) {
                        i10 = str2.length();
                    } else {
                        i10 = indexOf + 1;
                    }
                    int i11 = i10 - 2;
                    if (str2.charAt(i11) == '/') {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (charAt2 == '/') {
                        i6 = 2;
                    } else {
                        i6 = 1;
                    }
                    int i12 = i9 + i6;
                    if (!z5) {
                        i11 = i10 - 1;
                    }
                    String substring = str2.substring(i12, i11);
                    if (!substring.trim().isEmpty()) {
                        String trim = substring.trim();
                        K.M(!trim.isEmpty());
                        int i13 = AbstractC1230sp.f14158a;
                        String str4 = trim.split("[ \\.]", 2)[0];
                        int hashCode = str4.hashCode();
                        if (hashCode != 98) {
                            if (hashCode != 99) {
                                if (hashCode != 105) {
                                    if (hashCode != 3650) {
                                        if (hashCode != 3314158) {
                                            if (hashCode != 3511770) {
                                                if (hashCode != 117) {
                                                    if (hashCode == 118 && str4.equals("v")) {
                                                        c7 = 7;
                                                        switch (c7) {
                                                            case 0:
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                                if (charAt2 != '/') {
                                                                    if (!z5) {
                                                                        int length = spannableStringBuilder.length();
                                                                        String trim2 = substring.trim();
                                                                        K.M(!trim2.isEmpty());
                                                                        int indexOf2 = trim2.indexOf(" ");
                                                                        if (indexOf2 == -1) {
                                                                            c8 = 0;
                                                                        } else {
                                                                            str3 = trim2.substring(indexOf2).trim();
                                                                            c8 = 0;
                                                                            trim2 = trim2.substring(0, indexOf2);
                                                                        }
                                                                        String[] split = trim2.split("\\.", -1);
                                                                        String str5 = split[c8];
                                                                        HashSet hashSet = new HashSet();
                                                                        for (int i14 = 1; i14 < split.length; i14++) {
                                                                            hashSet.add(split[i14]);
                                                                        }
                                                                        arrayDeque.push(new D2(str5, length, str3, hashSet));
                                                                        break;
                                                                    }
                                                                }
                                                                while (!arrayDeque.isEmpty()) {
                                                                    D2 d22 = (D2) arrayDeque.pop();
                                                                    e(str, d22, arrayList, spannableStringBuilder, list);
                                                                    if (!arrayDeque.isEmpty()) {
                                                                        arrayList.add(new C2(d22, spannableStringBuilder.length()));
                                                                    } else {
                                                                        arrayList.clear();
                                                                    }
                                                                    if (d22.f7588a.equals(str4)) {
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    c7 = 65535;
                                                    switch (c7) {
                                                    }
                                                } else {
                                                    if (str4.equals("u")) {
                                                        c7 = 6;
                                                        switch (c7) {
                                                        }
                                                    }
                                                    c7 = 65535;
                                                    switch (c7) {
                                                    }
                                                }
                                            } else {
                                                if (str4.equals("ruby")) {
                                                    c7 = 4;
                                                    switch (c7) {
                                                    }
                                                }
                                                c7 = 65535;
                                                switch (c7) {
                                                }
                                            }
                                        } else {
                                            if (str4.equals("lang")) {
                                                c7 = 3;
                                                switch (c7) {
                                                }
                                            }
                                            c7 = 65535;
                                            switch (c7) {
                                            }
                                        }
                                    } else {
                                        if (str4.equals("rt")) {
                                            c7 = 5;
                                            switch (c7) {
                                            }
                                        }
                                        c7 = 65535;
                                        switch (c7) {
                                        }
                                    }
                                } else {
                                    if (str4.equals("i")) {
                                        c7 = 2;
                                        switch (c7) {
                                        }
                                    }
                                    c7 = 65535;
                                    switch (c7) {
                                    }
                                }
                            } else {
                                if (str4.equals("c")) {
                                    c7 = 1;
                                    switch (c7) {
                                    }
                                }
                                c7 = 65535;
                                switch (c7) {
                                }
                            }
                        } else {
                            if (str4.equals("b")) {
                                c7 = 0;
                                switch (c7) {
                                }
                            }
                            c7 = 65535;
                            switch (c7) {
                            }
                        }
                    }
                }
            } else {
                int indexOf3 = str2.indexOf(59, i10);
                int indexOf4 = str2.indexOf(32, i10);
                if (indexOf3 == -1) {
                    indexOf3 = indexOf4;
                } else if (indexOf4 != -1) {
                    indexOf3 = Math.min(indexOf3, indexOf4);
                }
                if (indexOf3 != -1) {
                    String substring2 = str2.substring(i10, indexOf3);
                    int hashCode2 = substring2.hashCode();
                    if (hashCode2 != 3309) {
                        if (hashCode2 != 3464) {
                            if (hashCode2 != 96708) {
                                if (hashCode2 == 3374865 && substring2.equals("nbsp")) {
                                    c6 = 2;
                                    if (c6 == 0) {
                                        if (c6 != 1) {
                                            if (c6 != 2) {
                                                if (c6 != 3) {
                                                    AbstractC0821jb.x("ignoring unsupported entity: '&" + substring2 + ";'");
                                                } else {
                                                    spannableStringBuilder.append('&');
                                                }
                                            } else {
                                                spannableStringBuilder.append(' ');
                                            }
                                        } else {
                                            spannableStringBuilder.append('>');
                                        }
                                    } else {
                                        spannableStringBuilder.append('<');
                                    }
                                    if (indexOf3 == indexOf4) {
                                        spannableStringBuilder.append((CharSequence) " ");
                                    }
                                    i9 = indexOf3 + 1;
                                }
                                c6 = 65535;
                                if (c6 == 0) {
                                }
                                if (indexOf3 == indexOf4) {
                                }
                                i9 = indexOf3 + 1;
                            } else {
                                if (substring2.equals("amp")) {
                                    c6 = 3;
                                    if (c6 == 0) {
                                    }
                                    if (indexOf3 == indexOf4) {
                                    }
                                    i9 = indexOf3 + 1;
                                }
                                c6 = 65535;
                                if (c6 == 0) {
                                }
                                if (indexOf3 == indexOf4) {
                                }
                                i9 = indexOf3 + 1;
                            }
                        } else {
                            if (substring2.equals("lt")) {
                                c6 = 0;
                                if (c6 == 0) {
                                }
                                if (indexOf3 == indexOf4) {
                                }
                                i9 = indexOf3 + 1;
                            }
                            c6 = 65535;
                            if (c6 == 0) {
                            }
                            if (indexOf3 == indexOf4) {
                            }
                            i9 = indexOf3 + 1;
                        }
                    } else {
                        if (substring2.equals("gt")) {
                            c6 = 1;
                            if (c6 == 0) {
                            }
                            if (indexOf3 == indexOf4) {
                            }
                            i9 = indexOf3 + 1;
                        }
                        c6 = 65535;
                        if (c6 == 0) {
                        }
                        if (indexOf3 == indexOf4) {
                        }
                        i9 = indexOf3 + 1;
                    }
                    i7 = -1;
                    i8 = 0;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            }
            i9 = i10;
            i7 = -1;
            i8 = 0;
        }
    }

    public static int b(List list, String str, D2 d22) {
        ArrayList d6 = d(list, str, d22);
        for (int i6 = 0; i6 < d6.size(); i6++) {
            int i7 = ((E2) d6.get(i6)).f7869l.f15731o;
            if (i7 != -1) {
                return i7;
            }
        }
        return -1;
    }

    public static A2 c(String str, Matcher matcher, C0660fo c0660fo, ArrayList arrayList) {
        F2 f22 = new F2();
        try {
            String group = matcher.group(1);
            if (group != null) {
                f22.f7952a = L.z(group);
                String group2 = matcher.group(2);
                if (group2 != null) {
                    f22.f7953b = L.z(group2);
                    String group3 = matcher.group(3);
                    group3.getClass();
                    f(group3, f22);
                    StringBuilder sb = new StringBuilder();
                    String G4 = c0660fo.G(AbstractC1498yt.f15670c);
                    while (!TextUtils.isEmpty(G4)) {
                        if (sb.length() > 0) {
                            sb.append("\n");
                        }
                        sb.append(G4.trim());
                        G4 = c0660fo.G(AbstractC1498yt.f15670c);
                    }
                    f22.f7954c = a(str, sb.toString(), arrayList);
                    return new A2(f22.a().a(), f22.f7952a, f22.f7953b);
                }
                throw null;
            }
            throw null;
        } catch (NumberFormatException unused) {
            AbstractC0821jb.x("Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    public static ArrayList d(List list, String str, D2 d22) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            C1508z2 c1508z2 = (C1508z2) list.get(i6);
            String str2 = d22.f7588a;
            if (c1508z2.f15719a.isEmpty() && c1508z2.f15720b.isEmpty() && c1508z2.f15721c.isEmpty() && c1508z2.f15722d.isEmpty()) {
                if (TextUtils.isEmpty(str2)) {
                    size = 1;
                }
                size = 0;
            } else {
                int a6 = C1508z2.a(C1508z2.a(C1508z2.a(0, 1073741824, c1508z2.f15719a, str), 2, c1508z2.f15720b, str2), 4, c1508z2.f15722d, d22.f7590c);
                if (a6 != -1) {
                    if (d22.f7591d.containsAll(c1508z2.f15721c)) {
                        size = a6 + (c1508z2.f15721c.size() * 4);
                    }
                }
                size = 0;
            }
            if (size > 0) {
                arrayList.add(new E2(size, c1508z2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x008a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(String str, D2 d22, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c6;
        ArrayList d6;
        int i6;
        char c7;
        char c8;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = d22.f7589b;
        int length = spannableStringBuilder.length();
        String str2 = d22.f7588a;
        int hashCode = str2.hashCode();
        int i13 = -1;
        if (hashCode != 0) {
            if (hashCode != 105) {
                if (hashCode != 3314158) {
                    if (hashCode != 3511770) {
                        if (hashCode != 98) {
                            if (hashCode != 99) {
                                if (hashCode != 117) {
                                    if (hashCode == 118 && str2.equals("v")) {
                                        c6 = 6;
                                    }
                                    c6 = 65535;
                                } else {
                                    if (str2.equals("u")) {
                                        c6 = 3;
                                    }
                                    c6 = 65535;
                                }
                            } else {
                                if (str2.equals("c")) {
                                    c6 = 4;
                                }
                                c6 = 65535;
                            }
                        } else {
                            if (str2.equals("b")) {
                                c6 = 0;
                            }
                            c6 = 65535;
                        }
                    } else {
                        if (str2.equals("ruby")) {
                            c6 = 2;
                        }
                        c6 = 65535;
                    }
                } else {
                    if (str2.equals("lang")) {
                        c6 = 5;
                    }
                    c6 = 65535;
                }
            } else {
                if (str2.equals("i")) {
                    c6 = 1;
                }
                c6 = 65535;
            }
        } else {
            if (str2.equals("")) {
                c6 = 7;
            }
            c6 = 65535;
        }
        switch (c6) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i12, length, 33);
                d6 = d(list2, str, d22);
                for (i6 = 0; i6 < d6.size(); i6++) {
                    C1508z2 c1508z2 = ((E2) d6.get(i6)).f7869l;
                    int i14 = c1508z2.f15727k;
                    if (i14 == -1 && c1508z2.f15728l == -1) {
                        i7 = -1;
                    } else {
                        if (i14 == 1) {
                            c7 = 1;
                        } else {
                            c7 = 0;
                        }
                        if (c1508z2.f15728l == 1) {
                            c8 = 2;
                        } else {
                            c8 = 0;
                        }
                        i7 = c8 | c7;
                    }
                    if (i7 != -1) {
                        int i15 = c1508z2.f15727k;
                        if (i15 != -1 || c1508z2.f15728l != -1) {
                            i8 = 1;
                            if (i15 == 1) {
                                i9 = 1;
                            } else {
                                i9 = 0;
                            }
                            if (c1508z2.f15728l == 1) {
                                i10 = 2;
                            } else {
                                i10 = 0;
                            }
                            i11 = i9 | i10;
                        } else {
                            i11 = -1;
                            i8 = 1;
                        }
                        L.q(spannableStringBuilder, new StyleSpan(i11), i12, length);
                    } else {
                        i8 = 1;
                    }
                    if (c1508z2.f15726j == i8) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
                    }
                    if (c1508z2.g) {
                        if (c1508z2.g) {
                            L.q(spannableStringBuilder, new ForegroundColorSpan(c1508z2.f15723f), i12, length);
                        } else {
                            throw new IllegalStateException("Font color not defined");
                        }
                    }
                    if (c1508z2.f15725i) {
                        if (c1508z2.f15725i) {
                            L.q(spannableStringBuilder, new BackgroundColorSpan(c1508z2.f15724h), i12, length);
                        } else {
                            throw new IllegalStateException("Background color not defined.");
                        }
                    }
                    if (c1508z2.e != null) {
                        L.q(spannableStringBuilder, new TypefaceSpan(c1508z2.e), i12, length);
                    }
                    int i16 = c1508z2.f15729m;
                    if (i16 != 1) {
                        if (i16 != 2) {
                            if (i16 == 3) {
                                L.q(spannableStringBuilder, new RelativeSizeSpan(c1508z2.f15730n / 100.0f), i12, length);
                            }
                        } else {
                            L.q(spannableStringBuilder, new RelativeSizeSpan(c1508z2.f15730n), i12, length);
                        }
                    } else {
                        L.q(spannableStringBuilder, new AbsoluteSizeSpan((int) c1508z2.f15730n, true), i12, length);
                    }
                    if (c1508z2.f15732p) {
                        spannableStringBuilder.setSpan(new Object(), i12, length, 33);
                    }
                }
                return;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
                d6 = d(list2, str, d22);
                while (i6 < d6.size()) {
                }
                return;
            case 2:
                int b2 = b(list2, str, d22);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, C2.f7435c);
                int i17 = d22.f7589b;
                int i18 = 0;
                int i19 = 0;
                while (i18 < arrayList.size()) {
                    if ("rt".equals(((C2) arrayList.get(i18)).f7436a.f7588a)) {
                        C2 c22 = (C2) arrayList.get(i18);
                        int b6 = b(list2, str, c22.f7436a);
                        if (b6 == i13) {
                            if (b2 != i13) {
                                b6 = b2;
                            } else {
                                b6 = 1;
                            }
                        }
                        int i20 = c22.f7436a.f7589b - i19;
                        int i21 = c22.f7437b - i19;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i20, i21);
                        spannableStringBuilder.delete(i20, i21);
                        spannableStringBuilder.setSpan(new Wi(subSequence.toString(), b6), i17, i20, 33);
                        i19 = subSequence.length() + i19;
                        i17 = i20;
                    }
                    i18++;
                    i13 = -1;
                }
                d6 = d(list2, str, d22);
                while (i6 < d6.size()) {
                }
                return;
            case 3:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
                d6 = d(list2, str, d22);
                while (i6 < d6.size()) {
                }
                return;
            case 4:
                for (String str3 : d22.f7591d) {
                    Map map = f8261c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i12, length, 33);
                    } else {
                        Map map2 = f8262d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i12, length, 33);
                        }
                    }
                }
                d6 = d(list2, str, d22);
                while (i6 < d6.size()) {
                }
                return;
            case 5:
            case 6:
            case 7:
                d6 = d(list2, str, d22);
                while (i6 < d6.size()) {
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015b, code lost:
    
        if (r14 == 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015d, code lost:
    
        if (r14 == 1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015f, code lost:
    
        if (r14 == 2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0161, code lost:
    
        if (r14 == 3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0164, code lost:
    
        if (r14 == 4) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0166, code lost:
    
        if (r14 == 5) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0168, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.x("Invalid alignment value: ".concat(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0173, code lost:
    
        r2 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0175, code lost:
    
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0171, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0177, code lost:
    
        r2 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0179, code lost:
    
        r17.f7955d = r2;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x018d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:90:0x00c0. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(String str, F2 f22) {
        Matcher matcher = f8260b.matcher(str);
        while (matcher.find()) {
            int i6 = 1;
            String group = matcher.group(1);
            group.getClass();
            int i7 = 2;
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                char c6 = 65535;
                if (!"line".equals(group)) {
                    if (!"align".equals(group)) {
                        if (!"position".equals(group)) {
                            if ("size".equals(group)) {
                                f22.f7959j = L.b(group2);
                            } else if (!"vertical".equals(group)) {
                                AbstractC0821jb.x("Unknown cue setting " + group + ":" + group2);
                            } else {
                                int hashCode = group2.hashCode();
                                if (hashCode != 3462) {
                                    if (hashCode == 3642 && group2.equals("rl")) {
                                        c6 = 0;
                                    }
                                } else if (group2.equals("lr")) {
                                    c6 = 1;
                                }
                                if (c6 != 0) {
                                    if (c6 != 1) {
                                        AbstractC0821jb.x("Invalid 'vertical' value: ".concat(group2));
                                        i6 = Integer.MIN_VALUE;
                                    } else {
                                        i6 = 2;
                                    }
                                }
                                f22.f7960k = i6;
                            }
                        } else {
                            int indexOf = group2.indexOf(44);
                            if (indexOf != -1) {
                                String substring = group2.substring(indexOf + 1);
                                switch (substring.hashCode()) {
                                    case -1842484672:
                                        if (substring.equals("line-left")) {
                                            c6 = 0;
                                            break;
                                        }
                                        break;
                                    case -1364013995:
                                        if (substring.equals("center")) {
                                            c6 = 2;
                                            break;
                                        }
                                        break;
                                    case -1276788989:
                                        if (substring.equals("line-right")) {
                                            c6 = 4;
                                            break;
                                        }
                                        break;
                                    case -1074341483:
                                        if (substring.equals("middle")) {
                                            c6 = 3;
                                            break;
                                        }
                                        break;
                                    case 100571:
                                        if (substring.equals("end")) {
                                            c6 = 5;
                                            break;
                                        }
                                        break;
                                    case 109757538:
                                        if (substring.equals("start")) {
                                            c6 = 1;
                                            break;
                                        }
                                        break;
                                }
                                if (c6 != 0 && c6 != 1) {
                                    if (c6 != 2 && c6 != 3) {
                                        if (c6 != 4 && c6 != 5) {
                                            AbstractC0821jb.x("Invalid anchor value: ".concat(substring));
                                            i6 = Integer.MIN_VALUE;
                                        } else {
                                            i6 = 2;
                                        }
                                    }
                                } else {
                                    i6 = 0;
                                }
                                f22.f7958i = i6;
                                group2 = group2.substring(0, indexOf);
                            }
                            f22.f7957h = L.b(group2);
                        }
                    } else {
                        switch (group2.hashCode()) {
                            case -1364013995:
                                if (group2.equals("center")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (group2.equals("middle")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                            case 100571:
                                if (group2.equals("end")) {
                                    c6 = 4;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (group2.equals("left")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (group2.equals("right")) {
                                    c6 = 5;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (group2.equals("start")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                        }
                    }
                } else {
                    int indexOf2 = group2.indexOf(44);
                    if (indexOf2 != -1) {
                        String substring2 = group2.substring(indexOf2 + 1);
                        switch (substring2.hashCode()) {
                            case -1364013995:
                                if (substring2.equals("center")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (substring2.equals("middle")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case 100571:
                                if (substring2.equals("end")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (substring2.equals("start")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                        }
                        if (c6 != 0) {
                            if (c6 != 1 && c6 != 2) {
                                if (c6 != 3) {
                                    AbstractC0821jb.x("Invalid anchor value: ".concat(substring2));
                                    i7 = Integer.MIN_VALUE;
                                }
                            } else {
                                i7 = 1;
                            }
                        } else {
                            i7 = 0;
                        }
                        f22.g = i7;
                        group2 = group2.substring(0, indexOf2);
                    }
                    if (group2.endsWith("%")) {
                        f22.e = L.b(group2);
                        f22.f7956f = 0;
                    } else {
                        f22.e = Integer.parseInt(group2);
                        f22.f7956f = 1;
                    }
                }
            } catch (NumberFormatException unused) {
                AbstractC0821jb.x("Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }
}
