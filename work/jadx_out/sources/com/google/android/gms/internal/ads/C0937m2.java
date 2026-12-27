package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.m2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0937m2 implements Y1 {

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f13062q = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: k, reason: collision with root package name */
    public final boolean f13063k;

    /* renamed from: l, reason: collision with root package name */
    public final C0893l2 f13064l;

    /* renamed from: n, reason: collision with root package name */
    public LinkedHashMap f13066n;

    /* renamed from: o, reason: collision with root package name */
    public float f13067o = -3.4028235E38f;

    /* renamed from: p, reason: collision with root package name */
    public float f13068p = -3.4028235E38f;

    /* renamed from: m, reason: collision with root package name */
    public final C0660fo f13065m = new C0660fo();

    public C0937m2(List list) {
        if (list != null && !list.isEmpty()) {
            this.f13063k = true;
            byte[] bArr = (byte[]) list.get(0);
            Charset charset = AbstractC1498yt.f15670c;
            String str = new String(bArr, charset);
            K.M(str.startsWith("Format:"));
            C0893l2 b2 = C0893l2.b(str);
            b2.getClass();
            this.f13064l = b2;
            d(new C0660fo((byte[]) list.get(1)), charset);
            return;
        }
        this.f13063k = false;
        this.f13064l = null;
    }

    public static int a(long j6, ArrayList arrayList, ArrayList arrayList2) {
        int i6;
        ArrayList arrayList3;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (((Long) arrayList.get(size)).longValue() == j6) {
                    return size;
                }
                if (((Long) arrayList.get(size)).longValue() < j6) {
                    i6 = size + 1;
                    break;
                }
            } else {
                i6 = 0;
                break;
            }
        }
        arrayList.add(i6, Long.valueOf(j6));
        if (i6 == 0) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = new ArrayList((Collection) arrayList2.get(i6 - 1));
        }
        arrayList2.add(i6, arrayList3);
        return i6;
    }

    public static long b(String str) {
        Matcher matcher = f13062q.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        int i6 = AbstractC1230sp.f14158a;
        long parseLong = Long.parseLong(group) * 3600000000L;
        long parseLong2 = Long.parseLong(matcher.group(2)) * 60000000;
        return parseLong + parseLong2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:131:0x02a4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:71:0x0182. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0173 A[Catch: RuntimeException -> 0x0191, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x0191, blocks: (B:61:0x0167, B:63:0x0173, B:70:0x017a, B:65:0x0193, B:72:0x0185), top: B:60:0x0167 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0199 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.Y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        C0893l2 c0893l2;
        Charset charset;
        C0893l2 c0893l22;
        C1069p2 c1069p2;
        float f6;
        int i8;
        int i9;
        float f7;
        Layout.Alignment alignment;
        int i10;
        PointF pointF;
        int i11;
        int i12;
        float f8;
        float f9;
        float f10;
        int i13;
        float f11;
        int i14;
        float f12;
        int i15;
        int i16;
        int i17;
        Integer num;
        Charset charset2;
        C0893l2 c0893l23;
        Matcher matcher;
        int i18;
        Matcher matcher2;
        Matcher matcher3;
        boolean find;
        boolean find2;
        PointF pointF2;
        String group;
        String str;
        int i19;
        C0937m2 c0937m2 = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C0660fo c0660fo = c0937m2.f13065m;
        c0660fo.g(i6 + i7, bArr);
        c0660fo.i(i6);
        Charset b2 = c0660fo.b();
        if (b2 == null) {
            b2 = AbstractC1498yt.f15670c;
        }
        boolean z5 = c0937m2.f13063k;
        if (!z5) {
            c0937m2.d(c0660fo, b2);
        }
        if (z5) {
            c0893l2 = c0937m2.f13064l;
        } else {
            c0893l2 = null;
        }
        while (true) {
            String G4 = c0660fo.G(b2);
            int i20 = 1;
            if (G4 != null) {
                if (G4.startsWith("Format:")) {
                    c0893l2 = C0893l2.b(G4);
                } else {
                    if (G4.startsWith("Dialogue:")) {
                        if (c0893l2 == null) {
                            AbstractC0821jb.x("Skipping dialogue line before complete format: ".concat(G4));
                        } else {
                            K.M(G4.startsWith("Dialogue:"));
                            String substring = G4.substring(9);
                            int i21 = c0893l2.e;
                            String[] split = substring.split(",", i21);
                            if (split.length != i21) {
                                AbstractC0821jb.x("Skipping dialogue line with fewer columns than format: ".concat(G4));
                            } else {
                                long b6 = b(split[c0893l2.f12880a]);
                                if (b6 == -9223372036854775807L) {
                                    AbstractC0821jb.x("Skipping invalid timing: ".concat(G4));
                                } else {
                                    long b7 = b(split[c0893l2.f12881b]);
                                    if (b7 == -9223372036854775807L) {
                                        AbstractC0821jb.x("Skipping invalid timing: ".concat(G4));
                                        charset = b2;
                                        c0893l22 = c0893l2;
                                    } else {
                                        LinkedHashMap linkedHashMap = c0937m2.f13066n;
                                        if (linkedHashMap != null && (i19 = c0893l2.f12882c) != -1) {
                                            c1069p2 = (C1069p2) linkedHashMap.get(split[i19].trim());
                                        } else {
                                            c1069p2 = null;
                                        }
                                        String str2 = split[c0893l2.f12883d];
                                        Matcher matcher4 = C1025o2.f13331a.matcher(str2);
                                        PointF pointF3 = null;
                                        int i22 = -1;
                                        while (matcher4.find()) {
                                            String group2 = matcher4.group(i20);
                                            group2.getClass();
                                            try {
                                                matcher2 = C1025o2.f13332b.matcher(group2);
                                                charset2 = b2;
                                                try {
                                                    matcher3 = C1025o2.f13333c.matcher(group2);
                                                    find = matcher2.find();
                                                    find2 = matcher3.find();
                                                } catch (RuntimeException unused) {
                                                    c0893l23 = c0893l2;
                                                    try {
                                                        matcher = C1025o2.f13334d.matcher(group2);
                                                        if (matcher.find()) {
                                                        }
                                                        i18 = -1;
                                                        if (i18 == -1) {
                                                        }
                                                    } catch (RuntimeException unused2) {
                                                    }
                                                    b2 = charset2;
                                                    c0893l2 = c0893l23;
                                                    i20 = 1;
                                                }
                                            } catch (RuntimeException unused3) {
                                                charset2 = b2;
                                            }
                                            if (find) {
                                                if (find2) {
                                                    StringBuilder sb = new StringBuilder();
                                                    c0893l23 = c0893l2;
                                                    try {
                                                        sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                                                        sb.append(group2);
                                                        sb.append("'");
                                                        AbstractC0821jb.v(sb.toString());
                                                    } catch (RuntimeException unused4) {
                                                    }
                                                } else {
                                                    c0893l23 = c0893l2;
                                                }
                                                str = matcher2.group(1);
                                                group = matcher2.group(2);
                                            } else {
                                                c0893l23 = c0893l2;
                                                if (find2) {
                                                    String group3 = matcher3.group(1);
                                                    group = matcher3.group(2);
                                                    str = group3;
                                                } else {
                                                    pointF2 = null;
                                                    if (pointF2 != null) {
                                                        pointF3 = pointF2;
                                                    }
                                                    matcher = C1025o2.f13334d.matcher(group2);
                                                    if (matcher.find()) {
                                                        String group4 = matcher.group(1);
                                                        if (group4 != null) {
                                                            try {
                                                                i18 = Integer.parseInt(group4.trim());
                                                            } catch (NumberFormatException unused5) {
                                                            }
                                                            switch (i18) {
                                                                case 1:
                                                                case 2:
                                                                case 3:
                                                                case 4:
                                                                case 5:
                                                                case 6:
                                                                case 7:
                                                                case 8:
                                                                case 9:
                                                                    break;
                                                                default:
                                                                    AbstractC0821jb.x("Ignoring unknown alignment: ".concat(group4));
                                                                    break;
                                                            }
                                                            if (i18 == -1) {
                                                                i22 = i18;
                                                            }
                                                            b2 = charset2;
                                                            c0893l2 = c0893l23;
                                                            i20 = 1;
                                                        } else {
                                                            throw null;
                                                        }
                                                    }
                                                    i18 = -1;
                                                    if (i18 == -1) {
                                                    }
                                                    b2 = charset2;
                                                    c0893l2 = c0893l23;
                                                    i20 = 1;
                                                }
                                            }
                                            if (str != null) {
                                                float parseFloat = Float.parseFloat(str.trim());
                                                if (group != null) {
                                                    pointF2 = new PointF(parseFloat, Float.parseFloat(group.trim()));
                                                    if (pointF2 != null) {
                                                    }
                                                    matcher = C1025o2.f13334d.matcher(group2);
                                                    if (matcher.find()) {
                                                    }
                                                    i18 = -1;
                                                    if (i18 == -1) {
                                                    }
                                                    b2 = charset2;
                                                    c0893l2 = c0893l23;
                                                    i20 = 1;
                                                } else {
                                                    throw null;
                                                }
                                            } else {
                                                throw null;
                                            }
                                        }
                                        charset = b2;
                                        c0893l22 = c0893l2;
                                        String replace = C1025o2.f13331a.matcher(str2).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f13 = c0937m2.f13067o;
                                        float f14 = c0937m2.f13068p;
                                        SpannableString spannableString = new SpannableString(replace);
                                        if (c1069p2 != null) {
                                            Integer num2 = c1069p2.f13499c;
                                            f6 = -3.4028235E38f;
                                            if (num2 != null) {
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            }
                                            if (c1069p2.f13504j == 3 && (num = c1069p2.f13500d) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f15 = c1069p2.e;
                                            if (f15 != -3.4028235E38f && f14 != -3.4028235E38f) {
                                                f11 = f15 / f14;
                                                i14 = 1;
                                            } else {
                                                f11 = -3.4028235E38f;
                                                i14 = Integer.MIN_VALUE;
                                            }
                                            boolean z6 = c1069p2.f13501f;
                                            boolean z7 = c1069p2.g;
                                            if (z6) {
                                                if (z7) {
                                                    f12 = f11;
                                                    i15 = i14;
                                                    i16 = 0;
                                                    i17 = 33;
                                                    spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                                } else {
                                                    f12 = f11;
                                                    i15 = i14;
                                                    i16 = 0;
                                                    i17 = 33;
                                                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                }
                                            } else {
                                                f12 = f11;
                                                i15 = i14;
                                                i16 = 0;
                                                i17 = 33;
                                                if (z7) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                            if (c1069p2.f13502h) {
                                                spannableString.setSpan(new UnderlineSpan(), i16, spannableString.length(), i17);
                                            }
                                            if (c1069p2.f13503i) {
                                                spannableString.setSpan(new StrikethroughSpan(), i16, spannableString.length(), i17);
                                            }
                                            i9 = i15;
                                            f7 = f12;
                                            i8 = -1;
                                        } else {
                                            f6 = -3.4028235E38f;
                                            i8 = -1;
                                            i9 = Integer.MIN_VALUE;
                                            f7 = -3.4028235E38f;
                                        }
                                        if (i22 == i8) {
                                            if (c1069p2 != null) {
                                                i22 = c1069p2.f13498b;
                                            } else {
                                                i22 = -1;
                                            }
                                        }
                                        switch (i22) {
                                            case 0:
                                            default:
                                                AbstractC1854a.t("Unknown alignment: ", i22);
                                            case -1:
                                                alignment = null;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        int i23 = Integer.MIN_VALUE;
                                        switch (i22) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                AbstractC1854a.t("Unknown alignment: ", i22);
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i10 = 0;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i10 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                i10 = 2;
                                                break;
                                        }
                                        i10 = Integer.MIN_VALUE;
                                        switch (i22) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                AbstractC1854a.t("Unknown alignment: ", i22);
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                pointF = pointF3;
                                                i23 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                pointF = pointF3;
                                                i23 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case 9:
                                                pointF = pointF3;
                                                i23 = 0;
                                                break;
                                        }
                                        pointF = pointF3;
                                        if (pointF != null && f14 != f6 && f13 != f6) {
                                            f9 = pointF.x / f13;
                                            i13 = i23;
                                            f10 = pointF.y / f14;
                                        } else {
                                            float f16 = 0.05f;
                                            if (i10 != 0) {
                                                i12 = 1;
                                                i11 = 2;
                                                if (i10 != 1) {
                                                    if (i10 != 2) {
                                                        f8 = -3.4028235E38f;
                                                    } else {
                                                        f8 = 0.95f;
                                                    }
                                                } else {
                                                    f8 = 0.5f;
                                                }
                                            } else {
                                                i11 = 2;
                                                i12 = 1;
                                                f8 = 0.05f;
                                            }
                                            if (i23 != 0) {
                                                if (i23 != i12) {
                                                    if (i23 != i11) {
                                                        f16 = -3.4028235E38f;
                                                    } else {
                                                        f16 = 0.95f;
                                                    }
                                                } else {
                                                    f16 = 0.5f;
                                                }
                                            }
                                            f9 = f8;
                                            f10 = f16;
                                            i13 = i23;
                                        }
                                        C0916li c0916li = new C0916li(spannableString, alignment, null, null, f10, 0, i13, f9, i10, i9, f7, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f);
                                        int a6 = a(b7, arrayList2, arrayList);
                                        for (int a7 = a(b6, arrayList2, arrayList); a7 < a6; a7++) {
                                            ((List) arrayList.get(a7)).add(c0916li);
                                        }
                                    }
                                    c0937m2 = this;
                                    b2 = charset;
                                    c0893l2 = c0893l22;
                                }
                            }
                        }
                    }
                    charset = b2;
                    c0893l22 = c0893l2;
                    c0937m2 = this;
                    b2 = charset;
                    c0893l2 = c0893l22;
                }
            } else {
                int i24 = 0;
                while (i24 < arrayList.size()) {
                    List list = (List) arrayList.get(i24);
                    if (list.isEmpty()) {
                        if (i24 == 0) {
                            i24 = 0;
                        } else {
                            i24++;
                        }
                    }
                    if (i24 != arrayList.size() - 1) {
                        c0413a2.mo1k(new T1(list, ((Long) arrayList2.get(i24)).longValue(), ((Long) arrayList2.get(i24 + 1)).longValue() - ((Long) arrayList2.get(i24)).longValue()));
                        i24++;
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c7 A[Catch: RuntimeException -> 0x021a, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x021a, blocks: (B:48:0x01ea, B:50:0x01f8, B:52:0x01fe, B:56:0x021f, B:58:0x0223, B:59:0x0232, B:61:0x0236, B:62:0x0245, B:64:0x024c, B:66:0x0252, B:68:0x026f, B:70:0x0273, B:73:0x0284, B:75:0x0288, B:78:0x0299, B:80:0x029d, B:83:0x02ae, B:85:0x02b2, B:88:0x02c3, B:90:0x02c7, B:92:0x02cd, B:97:0x02ec, B:95:0x02dd, B:108:0x025a, B:54:0x0209), top: B:47:0x01ea, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(C0660fo c0660fo, Charset charset) {
        char c6;
        char c7;
        String trim;
        int i6;
        Integer num;
        Integer num2;
        int i7;
        float f6;
        int i8;
        boolean z5;
        int i9;
        boolean z6;
        int i10;
        boolean z7;
        int i11;
        boolean z8;
        int i12;
        int i13;
        C1069p2 c1069p2;
        int parseInt;
        int i14;
        while (true) {
            String G4 = c0660fo.G(charset);
            if (G4 != null) {
                char c8 = '[';
                if ("[Script Info]".equalsIgnoreCase(G4)) {
                    while (true) {
                        String G5 = c0660fo.G(charset);
                        if (G5 == null) {
                            break;
                        }
                        if (c0660fo.n() != 0) {
                            K.S("Unsupported charset: ".concat(String.valueOf(charset)), C0660fo.f12170f.contains(charset));
                            if (((char) (c0660fo.m(charset) >> 16)) == '[') {
                                break;
                            }
                        }
                        String[] split = G5.split(":");
                        if (split.length == 2) {
                            String j6 = L.j(split[0].trim());
                            switch (j6.hashCode()) {
                                case 1879649548:
                                    if (j6.equals("playresx")) {
                                        c6 = 0;
                                        break;
                                    }
                                    break;
                                case 1879649549:
                                    if (j6.equals("playresy")) {
                                        c6 = 1;
                                        break;
                                    }
                                    break;
                            }
                            c6 = 65535;
                            if (c6 != 0) {
                                if (c6 == 1) {
                                    try {
                                        this.f13068p = Float.parseFloat(split[1].trim());
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                            } else {
                                this.f13067o = Float.parseFloat(split[1].trim());
                            }
                        }
                    }
                } else if ("[V4+ Styles]".equalsIgnoreCase(G4)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C0981n2 c0981n2 = null;
                    while (true) {
                        String G6 = c0660fo.G(charset);
                        if (G6 != null) {
                            if (c0660fo.n() != 0) {
                                K.S("Unsupported charset: ".concat(String.valueOf(charset)), C0660fo.f12170f.contains(charset));
                                if (((char) (c0660fo.m(charset) >> 16)) == c8) {
                                }
                            }
                            if (G6.startsWith("Format:")) {
                                String[] split2 = TextUtils.split(G6.substring(7), ",");
                                int i15 = 0;
                                int i16 = -1;
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                int i20 = -1;
                                int i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                int i24 = -1;
                                int i25 = -1;
                                while (true) {
                                    int length = split2.length;
                                    if (i15 < length) {
                                        String j7 = L.j(split2[i15].trim());
                                        switch (j7.hashCode()) {
                                            case -1178781136:
                                                if (j7.equals("italic")) {
                                                    c7 = 6;
                                                    break;
                                                }
                                                break;
                                            case -1026963764:
                                                if (j7.equals("underline")) {
                                                    c7 = 7;
                                                    break;
                                                }
                                                break;
                                            case -192095652:
                                                if (j7.equals("strikeout")) {
                                                    c7 = '\b';
                                                    break;
                                                }
                                                break;
                                            case -70925746:
                                                if (j7.equals("primarycolour")) {
                                                    c7 = 2;
                                                    break;
                                                }
                                                break;
                                            case 3029637:
                                                if (j7.equals("bold")) {
                                                    c7 = 5;
                                                    break;
                                                }
                                                break;
                                            case 3373707:
                                                if (j7.equals("name")) {
                                                    c7 = 0;
                                                    break;
                                                }
                                                break;
                                            case 366554320:
                                                if (j7.equals("fontsize")) {
                                                    c7 = 4;
                                                    break;
                                                }
                                                break;
                                            case 767321349:
                                                if (j7.equals("borderstyle")) {
                                                    c7 = '\t';
                                                    break;
                                                }
                                                break;
                                            case 1767875043:
                                                if (j7.equals("alignment")) {
                                                    c7 = 1;
                                                    break;
                                                }
                                                break;
                                            case 1988365454:
                                                if (j7.equals("outlinecolour")) {
                                                    c7 = 3;
                                                    break;
                                                }
                                                break;
                                        }
                                        c7 = 65535;
                                        switch (c7) {
                                            case 0:
                                                i16 = i15;
                                                break;
                                            case 1:
                                                i17 = i15;
                                                break;
                                            case 2:
                                                i18 = i15;
                                                break;
                                            case 3:
                                                i19 = i15;
                                                break;
                                            case 4:
                                                i20 = i15;
                                                break;
                                            case 5:
                                                i21 = i15;
                                                break;
                                            case 6:
                                                i22 = i15;
                                                break;
                                            case 7:
                                                i23 = i15;
                                                break;
                                            case '\b':
                                                i24 = i15;
                                                break;
                                            case '\t':
                                                i25 = i15;
                                                break;
                                        }
                                        i15++;
                                    } else if (i16 != -1) {
                                        c0981n2 = new C0981n2(i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, length);
                                    } else {
                                        c0981n2 = null;
                                    }
                                }
                            } else {
                                if (G6.startsWith("Style:")) {
                                    if (c0981n2 == null) {
                                        AbstractC0821jb.x("Skipping 'Style:' line before 'Format:' line: ".concat(G6));
                                    } else {
                                        K.M(G6.startsWith("Style:"));
                                        String[] split3 = TextUtils.split(G6.substring(6), ",");
                                        int length2 = split3.length;
                                        int i26 = c0981n2.f13223k;
                                        if (length2 != i26) {
                                            Locale locale = Locale.US;
                                            StringBuilder r5 = Up.r("Skipping malformed 'Style:' line (expected ", i26, " values, found ", length2, "): '");
                                            r5.append(G6);
                                            r5.append("'");
                                            AbstractC0821jb.x(r5.toString());
                                        } else {
                                            try {
                                                trim = split3[c0981n2.f13215a].trim();
                                                int i27 = c0981n2.f13216b;
                                                if (i27 != -1) {
                                                    String trim2 = split3[i27].trim();
                                                    try {
                                                        i14 = Integer.parseInt(trim2.trim());
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    switch (i14) {
                                                        default:
                                                            AbstractC0821jb.x("Ignoring unknown alignment: ".concat(String.valueOf(trim2)));
                                                            i14 = -1;
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                        case 5:
                                                        case 6:
                                                        case 7:
                                                        case 8:
                                                        case 9:
                                                            i6 = i14;
                                                            break;
                                                    }
                                                } else {
                                                    i6 = -1;
                                                }
                                                int i28 = c0981n2.f13217c;
                                                if (i28 != -1) {
                                                    num = C1069p2.a(split3[i28].trim());
                                                } else {
                                                    num = null;
                                                }
                                                int i29 = c0981n2.f13218d;
                                                if (i29 != -1) {
                                                    num2 = C1069p2.a(split3[i29].trim());
                                                } else {
                                                    num2 = null;
                                                }
                                                i7 = c0981n2.e;
                                            } catch (RuntimeException e) {
                                                AbstractC0821jb.A("Skipping malformed 'Style:' line: '" + G6 + "'", e);
                                            }
                                            if (i7 != -1) {
                                                String trim3 = split3[i7].trim();
                                                try {
                                                    f6 = Float.parseFloat(trim3);
                                                } catch (NumberFormatException e4) {
                                                    AbstractC0821jb.A("Failed to parse font size: '" + trim3 + "'", e4);
                                                }
                                                i8 = c0981n2.f13219f;
                                                if (i8 == -1 && C1069p2.b(split3[i8].trim())) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                i9 = c0981n2.g;
                                                if (i9 == -1 && C1069p2.b(split3[i9].trim())) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                i10 = c0981n2.f13220h;
                                                if (i10 == -1 && C1069p2.b(split3[i10].trim())) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                i11 = c0981n2.f13221i;
                                                if (i11 == -1 && C1069p2.b(split3[i11].trim())) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                i12 = c0981n2.f13222j;
                                                if (i12 != -1) {
                                                    String trim4 = split3[i12].trim();
                                                    try {
                                                        parseInt = Integer.parseInt(trim4.trim());
                                                    } catch (NumberFormatException unused3) {
                                                    }
                                                    if (parseInt == 1 || parseInt == 3) {
                                                        i13 = parseInt;
                                                        c1069p2 = new C1069p2(trim, i6, num, num2, f6, z5, z6, z7, z8, i13);
                                                        if (c1069p2 != null) {
                                                            linkedHashMap.put(c1069p2.f13497a, c1069p2);
                                                        }
                                                    }
                                                    AbstractC0821jb.x("Ignoring unknown BorderStyle: ".concat(String.valueOf(trim4)));
                                                }
                                                i13 = -1;
                                                c1069p2 = new C1069p2(trim, i6, num, num2, f6, z5, z6, z7, z8, i13);
                                                if (c1069p2 != null) {
                                                }
                                            }
                                            f6 = -3.4028235E38f;
                                            i8 = c0981n2.f13219f;
                                            if (i8 == -1) {
                                            }
                                            z5 = false;
                                            i9 = c0981n2.g;
                                            if (i9 == -1) {
                                            }
                                            z6 = false;
                                            i10 = c0981n2.f13220h;
                                            if (i10 == -1) {
                                            }
                                            z7 = false;
                                            i11 = c0981n2.f13221i;
                                            if (i11 == -1) {
                                            }
                                            z8 = false;
                                            i12 = c0981n2.f13222j;
                                            if (i12 != -1) {
                                            }
                                            i13 = -1;
                                            c1069p2 = new C1069p2(trim, i6, num, num2, f6, z5, z6, z7, z8, i13);
                                            if (c1069p2 != null) {
                                            }
                                        }
                                        c1069p2 = null;
                                        if (c1069p2 != null) {
                                        }
                                    }
                                }
                                c8 = '[';
                            }
                        }
                    }
                    this.f13066n = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(G4)) {
                    AbstractC0821jb.v("[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(G4)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public final /* synthetic */ void mo9e() {
    }
}
