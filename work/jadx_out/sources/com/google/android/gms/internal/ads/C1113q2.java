package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1113q2 implements Y1 {

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f13745n = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f13746o = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: k, reason: collision with root package name */
    public final StringBuilder f13747k = new StringBuilder();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f13748l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final C0660fo f13749m = new C0660fo();

    public static long a(Matcher matcher, int i6) {
        long j6;
        String group = matcher.group(i6 + 1);
        if (group != null) {
            j6 = Long.parseLong(group) * 3600000;
        } else {
            j6 = 0;
        }
        String group2 = matcher.group(i6 + 2);
        group2.getClass();
        long parseLong = (Long.parseLong(group2) * 60000) + j6;
        String group3 = matcher.group(i6 + 3);
        group3.getClass();
        long parseLong2 = (Long.parseLong(group3) * 1000) + parseLong;
        String group4 = matcher.group(i6 + 4);
        if (group4 != null) {
            parseLong2 += Long.parseLong(group4);
        }
        return parseLong2 * 1000;
    }

    @Override // com.google.android.gms.internal.ads.Y1
    public final void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        String str;
        char c6;
        int i8;
        char c7;
        int i9;
        float f6;
        C0916li c0916li;
        C0660fo c0660fo = this.f13749m;
        c0660fo.g(i6 + i7, bArr);
        c0660fo.i(i6);
        Charset b2 = c0660fo.b();
        if (b2 == null) {
            b2 = AbstractC1498yt.f15670c;
        }
        while (true) {
            String G4 = c0660fo.G(b2);
            if (G4 != null) {
                if (G4.length() != 0) {
                    try {
                        Integer.parseInt(G4);
                        String G5 = c0660fo.G(b2);
                        if (G5 == null) {
                            AbstractC0821jb.x("Unexpected end");
                            return;
                        }
                        Matcher matcher = f13745n.matcher(G5);
                        if (matcher.matches()) {
                            long a6 = a(matcher, 1);
                            long a7 = a(matcher, 6);
                            StringBuilder sb = this.f13747k;
                            sb.setLength(0);
                            ArrayList arrayList = this.f13748l;
                            arrayList.clear();
                            for (String G6 = c0660fo.G(b2); !TextUtils.isEmpty(G6); G6 = c0660fo.G(b2)) {
                                if (sb.length() > 0) {
                                    sb.append("<br>");
                                }
                                String trim = G6.trim();
                                StringBuilder sb2 = new StringBuilder(trim);
                                Matcher matcher2 = f13746o.matcher(trim);
                                int i10 = 0;
                                while (matcher2.find()) {
                                    String group = matcher2.group();
                                    arrayList.add(group);
                                    int start = matcher2.start() - i10;
                                    int length = group.length();
                                    sb2.replace(start, start + length, "");
                                    i10 += length;
                                }
                                sb.append(sb2.toString());
                            }
                            Spanned fromHtml = Html.fromHtml(sb.toString());
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList.size()) {
                                    str = (String) arrayList.get(i11);
                                    if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                        i11++;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                c0916li = new C0916li(fromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f);
                            } else {
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c6 = 0;
                                            break;
                                        }
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c6 = 3;
                                            break;
                                        }
                                        break;
                                    case -685620617:
                                        if (str.equals("{\\an4}")) {
                                            c6 = 1;
                                            break;
                                        }
                                        break;
                                    case -685620555:
                                        if (str.equals("{\\an6}")) {
                                            c6 = 4;
                                            break;
                                        }
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c6 = 2;
                                            break;
                                        }
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c6 = 5;
                                            break;
                                        }
                                        break;
                                }
                                c6 = 65535;
                                if (c6 != 0 && c6 != 1 && c6 != 2) {
                                    if (c6 != 3 && c6 != 4 && c6 != 5) {
                                        i8 = 1;
                                    } else {
                                        i8 = 2;
                                    }
                                } else {
                                    i8 = 0;
                                }
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c7 = 0;
                                            break;
                                        }
                                        break;
                                    case -685620679:
                                        if (str.equals("{\\an2}")) {
                                            c7 = 1;
                                            break;
                                        }
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c7 = 2;
                                            break;
                                        }
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c7 = 3;
                                            break;
                                        }
                                        break;
                                    case -685620493:
                                        if (str.equals("{\\an8}")) {
                                            c7 = 4;
                                            break;
                                        }
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c7 = 5;
                                            break;
                                        }
                                        break;
                                }
                                c7 = 65535;
                                if (c7 != 0 && c7 != 1 && c7 != 2) {
                                    if (c7 != 3 && c7 != 4 && c7 != 5) {
                                        i9 = 1;
                                    } else {
                                        i9 = 0;
                                    }
                                } else {
                                    i9 = 2;
                                }
                                float f7 = 0.08f;
                                if (i8 != 0) {
                                    if (i8 != 1) {
                                        if (i8 == 2) {
                                            f6 = 0.92f;
                                        } else {
                                            throw new IllegalArgumentException();
                                        }
                                    } else {
                                        f6 = 0.5f;
                                    }
                                } else {
                                    f6 = 0.08f;
                                }
                                if (i9 != 0) {
                                    if (i9 != 1) {
                                        if (i9 == 2) {
                                            f7 = 0.92f;
                                        } else {
                                            throw new IllegalArgumentException();
                                        }
                                    } else {
                                        f7 = 0.5f;
                                    }
                                }
                                c0916li = new C0916li(fromHtml, null, null, null, f7, 0, i9, f6, i8, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f);
                            }
                            c0413a2.mo1k(new T1(AbstractC1191ru.o(c0916li), a6, a7 - a6));
                        } else {
                            AbstractC0821jb.x("Skipping invalid timing: ".concat(G5));
                        }
                    } catch (NumberFormatException unused) {
                        AbstractC0821jb.x("Skipping invalid index: ".concat(G4));
                    }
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
