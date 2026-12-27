package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464y2 {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f15497c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f15498d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f15499a = new C0660fo();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f15500b = new StringBuilder();

    public static String a(C0660fo c0660fo, StringBuilder sb) {
        b(c0660fo);
        if (c0660fo.n() == 0) {
            return null;
        }
        String c6 = c(c0660fo, sb);
        if (!"".equals(c6)) {
            return c6;
        }
        char u4 = (char) c0660fo.u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(u4);
        return sb2.toString();
    }

    public static void b(C0660fo c0660fo) {
        while (true) {
            for (boolean z5 = true; c0660fo.n() > 0 && z5; z5 = false) {
                int i6 = c0660fo.f12172b;
                byte[] bArr = c0660fo.f12171a;
                byte b2 = bArr[i6];
                char c6 = (char) b2;
                if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                    int i7 = c0660fo.f12173c;
                    if (i6 + 2 <= i7) {
                        int i8 = i6 + 1;
                        if (b2 == 47) {
                            int i9 = i6 + 2;
                            if (bArr[i8] == 42) {
                                while (true) {
                                    int i10 = i9 + 1;
                                    if (i10 >= i7) {
                                        break;
                                    }
                                    if (((char) bArr[i9]) == '*' && ((char) bArr[i10]) == '/') {
                                        i7 = i9 + 2;
                                        i9 = i7;
                                    } else {
                                        i9 = i10;
                                    }
                                }
                                c0660fo.j(i7 - c0660fo.f12172b);
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    c0660fo.j(1);
                }
            }
            return;
        }
    }

    public static String c(C0660fo c0660fo, StringBuilder sb) {
        sb.setLength(0);
        int i6 = c0660fo.f12172b;
        int i7 = c0660fo.f12173c;
        loop0: while (true) {
            for (boolean z5 = false; i6 < i7 && !z5; z5 = true) {
                char c6 = (char) c0660fo.f12171a[i6];
                if ((c6 >= 'A' && c6 <= 'Z') || ((c6 >= 'a' && c6 <= 'z') || ((c6 >= '0' && c6 <= '9') || c6 == '#' || c6 == '-' || c6 == '.' || c6 == '_'))) {
                    sb.append(c6);
                    i6++;
                }
            }
        }
        c0660fo.j(i6 - c0660fo.f12172b);
        return sb.toString();
    }
}
