package com.google.android.gms.internal.ads;

import B1.C0031n;
import O.C0083p;
import android.text.Layout;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.google.android.gms.internal.ads.u2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1288u2 implements Y1 {

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f14401l = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f14402m = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f14403n = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f14404o = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f14405p = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f14406q = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f14407r = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: s, reason: collision with root package name */
    public static final G0.c f14408s = new G0.c(1, 30.0f, 1);

    /* renamed from: k, reason: collision with root package name */
    public final XmlPullParserFactory f14409k;

    public C1288u2() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f14409k = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ca, code lost:
    
        if (r13.equals("s") != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(String str, G0.c cVar) {
        double d6;
        double d7;
        double d8;
        double d9;
        Matcher matcher = f14401l.matcher(str);
        char c6 = 2;
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            long parseLong = Long.parseLong(group) * 3600;
            String group2 = matcher.group(2);
            group2.getClass();
            long parseLong2 = Long.parseLong(group2) * 60;
            String group3 = matcher.group(3);
            group3.getClass();
            double d10 = parseLong + parseLong2;
            double parseLong3 = Long.parseLong(group3);
            String group4 = matcher.group(4);
            double d11 = 0.0d;
            if (group4 != null) {
                d8 = Double.parseDouble(group4);
            } else {
                d8 = 0.0d;
            }
            double d12 = d10 + parseLong3;
            String group5 = matcher.group(5);
            if (group5 != null) {
                d9 = ((float) Long.parseLong(group5)) / cVar.f1254a;
            } else {
                d9 = 0.0d;
            }
            double d13 = d12 + d8;
            if (matcher.group(6) != null) {
                d11 = (Long.parseLong(r13) / cVar.f1255b) / cVar.f1254a;
            }
            return (long) ((d13 + d9 + d11) * 1000000.0d);
        }
        Matcher matcher2 = f14402m.matcher(str);
        if (matcher2.matches()) {
            String group6 = matcher2.group(1);
            group6.getClass();
            double parseDouble = Double.parseDouble(group6);
            String group7 = matcher2.group(2);
            group7.getClass();
            int hashCode = group7.hashCode();
            if (hashCode != 102) {
                if (hashCode != 104) {
                    if (hashCode != 109) {
                        if (hashCode != 3494) {
                            if (hashCode != 115) {
                                if (hashCode == 116 && group7.equals("t")) {
                                    c6 = 5;
                                }
                                c6 = 65535;
                            }
                        } else {
                            if (group7.equals("ms")) {
                                c6 = 3;
                            }
                            c6 = 65535;
                        }
                    } else {
                        if (group7.equals("m")) {
                            c6 = 1;
                        }
                        c6 = 65535;
                    }
                } else {
                    if (group7.equals("h")) {
                        c6 = 0;
                    }
                    c6 = 65535;
                }
            } else {
                if (group7.equals("f")) {
                    c6 = 4;
                }
                c6 = 65535;
            }
            if (c6 != 0) {
                if (c6 != 1) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            if (c6 == 5) {
                                d7 = cVar.f1256c;
                            }
                            return (long) (parseDouble * 1000000.0d);
                        }
                        d7 = cVar.f1254a;
                    } else {
                        d7 = 1000.0d;
                    }
                    parseDouble /= d7;
                    return (long) (parseDouble * 1000000.0d);
                }
                d6 = 60.0d;
            } else {
                d6 = 3600.0d;
            }
            parseDouble *= d6;
            return (long) (parseDouble * 1000000.0d);
        }
        throw new Exception("Malformed time expression: ".concat(String.valueOf(str)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Layout.Alignment d(String str) {
        char c6;
        String j6 = L.j(str);
        switch (j6.hashCode()) {
            case -1364013995:
                if (j6.equals("center")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 100571:
                if (j6.equals("end")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 3317767:
                if (j6.equals("left")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 108511772:
                if (j6.equals("right")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 109757538:
                if (j6.equals("start")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        if (c6 != 0 && c6 != 1) {
            if (c6 != 2 && c6 != 3) {
                if (c6 != 4) {
                    return null;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    public static C1376w2 f(C1376w2 c1376w2) {
        return c1376w2 == null ? new C1376w2() : c1376w2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x00d1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1376w2 g(XmlPullParser xmlPullParser, C1376w2 c1376w2) {
        char c6;
        Matcher matcher;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        C1200s2 c1200s2;
        AbstractC1323uu abstractC1323uu;
        char c12;
        int i6;
        Qu u4;
        int i7;
        char c13;
        int i8;
        int attributeCount = xmlPullParser.getAttributeCount();
        char c14 = 0;
        C1376w2 c1376w22 = c1376w2;
        for (int i9 = 0; i9 < attributeCount; i9++) {
            String attributeValue = xmlPullParser.getAttributeValue(i9);
            String attributeName = xmlPullParser.getAttributeName(i9);
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c6 = '\f';
                        break;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c6 = 14;
                        break;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c6 = '\r';
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c6 = '\b';
                        break;
                    }
                    break;
            }
            c6 = 65535;
            switch (c6) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        c1376w22 = f(c1376w22);
                        c1376w22.f15101l = attributeValue;
                    }
                case 1:
                    c1376w22 = f(c1376w22);
                    c14 = 0;
                    try {
                        c1376w22.f15095d = Zj.a(attributeValue, false);
                        c1376w22.e = true;
                    } catch (IllegalArgumentException unused) {
                        AbstractC1854a.u(attributeValue, "Failed parsing background value: ");
                    }
                case 2:
                    c1376w22 = f(c1376w22);
                    try {
                        c1376w22.f15093b = Zj.a(attributeValue, false);
                        c1376w22.f15094c = true;
                    } catch (IllegalArgumentException unused2) {
                        AbstractC1854a.u(attributeValue, "Failed parsing color value: ");
                    }
                    c14 = 0;
                case 3:
                    c1376w22 = f(c1376w22);
                    c1376w22.f15092a = attributeValue;
                    c14 = 0;
                case 4:
                    try {
                        c1376w22 = f(c1376w22);
                        int i10 = AbstractC1230sp.f14158a;
                        String[] split = attributeValue.split("\\s+", -1);
                        int length = split.length;
                        Pattern pattern = f14403n;
                        if (length == 1) {
                            matcher = pattern.matcher(attributeValue);
                        } else if (length == 2) {
                            matcher = pattern.matcher(split[1]);
                            AbstractC0821jb.x("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        } else {
                            throw new Exception("Invalid number of entries for fontSize: " + length + ".");
                        }
                    } catch (V1 unused3) {
                        AbstractC1854a.u(attributeValue, "Failed parsing fontSize value: ");
                    }
                    if (matcher.matches()) {
                        String group = matcher.group(3);
                        if (group != null) {
                            int hashCode = group.hashCode();
                            if (hashCode != 37) {
                                if (hashCode != 3240) {
                                    if (hashCode == 3592 && group.equals("px")) {
                                        c7 = 0;
                                    }
                                    c7 = 65535;
                                } else {
                                    if (group.equals("em")) {
                                        c7 = 1;
                                    }
                                    c7 = 65535;
                                }
                            } else {
                                if (group.equals("%")) {
                                    c7 = 2;
                                }
                                c7 = 65535;
                            }
                            if (c7 != 0) {
                                if (c7 != 1) {
                                    if (c7 == 2) {
                                        c1376w22.f15099j = 3;
                                    } else {
                                        throw new Exception("Invalid unit for fontSize: '" + group + "'.");
                                    }
                                } else {
                                    c1376w22.f15099j = 2;
                                }
                            } else {
                                c1376w22.f15099j = 1;
                            }
                            String group2 = matcher.group(1);
                            if (group2 != null) {
                                c1376w22.f15100k = Float.parseFloat(group2);
                                c14 = 0;
                            } else {
                                throw null;
                            }
                        } else {
                            throw null;
                        }
                    } else {
                        throw new Exception("Invalid expression for fontSize: '" + attributeValue + "'.");
                    }
                    break;
                case 5:
                    c1376w22 = f(c1376w22);
                    c1376w22.f15097h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    c14 = 0;
                case 6:
                    c1376w22 = f(c1376w22);
                    c1376w22.f15098i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    c14 = 0;
                case 7:
                    c1376w22 = f(c1376w22);
                    c1376w22.f15104o = d(attributeValue);
                    c14 = 0;
                case '\b':
                    c1376w22 = f(c1376w22);
                    c1376w22.f15105p = d(attributeValue);
                    c14 = 0;
                case '\t':
                    String j6 = L.j(attributeValue);
                    int hashCode2 = j6.hashCode();
                    if (hashCode2 != 96673) {
                        if (hashCode2 == 3387192 && j6.equals("none")) {
                            c8 = 0;
                        }
                        c8 = 65535;
                    } else {
                        if (j6.equals("all")) {
                            c8 = 1;
                        }
                        c8 = 65535;
                    }
                    if (c8 != 0) {
                        if (c8 == 1) {
                            c1376w22 = f(c1376w22);
                            c1376w22.f15106q = 1;
                        }
                    } else {
                        c1376w22 = f(c1376w22);
                        c1376w22.f15106q = 0;
                    }
                    c14 = 0;
                    break;
                case '\n':
                    String j7 = L.j(attributeValue);
                    switch (j7.hashCode()) {
                        case -618561360:
                            if (j7.equals("baseContainer")) {
                                c9 = 2;
                                break;
                            }
                            break;
                        case -410956671:
                            if (j7.equals("container")) {
                                c9 = 0;
                                break;
                            }
                            break;
                        case -250518009:
                            if (j7.equals("delimiter")) {
                                c9 = 5;
                                break;
                            }
                            break;
                        case -136074796:
                            if (j7.equals("textContainer")) {
                                c9 = 4;
                                break;
                            }
                            break;
                        case 3016401:
                            if (j7.equals("base")) {
                                c9 = 1;
                                break;
                            }
                            break;
                        case 3556653:
                            if (j7.equals("text")) {
                                c9 = 3;
                                break;
                            }
                            break;
                    }
                    c9 = 65535;
                    if (c9 != 0) {
                        if (c9 != 1 && c9 != 2) {
                            if (c9 != 3 && c9 != 4) {
                                if (c9 == 5) {
                                    c1376w22 = f(c1376w22);
                                    c1376w22.f15102m = 4;
                                }
                            } else {
                                c1376w22 = f(c1376w22);
                                c1376w22.f15102m = 3;
                            }
                        } else {
                            c1376w22 = f(c1376w22);
                            c1376w22.f15102m = 2;
                        }
                    } else {
                        c1376w22 = f(c1376w22);
                        c1376w22.f15102m = 1;
                    }
                    c14 = 0;
                case 11:
                    String j8 = L.j(attributeValue);
                    int hashCode3 = j8.hashCode();
                    if (hashCode3 != -1392885889) {
                        if (hashCode3 == 92734940 && j8.equals("after")) {
                            c10 = 1;
                        }
                        c10 = 65535;
                    } else {
                        if (j8.equals("before")) {
                            c10 = 0;
                        }
                        c10 = 65535;
                    }
                    if (c10 != 0) {
                        if (c10 == 1) {
                            c1376w22 = f(c1376w22);
                            c1376w22.f15103n = 2;
                        }
                    } else {
                        c1376w22 = f(c1376w22);
                        c1376w22.f15103n = 1;
                    }
                    c14 = 0;
                    break;
                case '\f':
                    String j9 = L.j(attributeValue);
                    switch (j9.hashCode()) {
                        case -1461280213:
                            if (j9.equals("nounderline")) {
                                c11 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (j9.equals("underline")) {
                                c11 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (j9.equals("nolinethrough")) {
                                c11 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (j9.equals("linethrough")) {
                                c11 = 0;
                                break;
                            }
                            break;
                    }
                    c11 = 65535;
                    if (c11 != 0) {
                        if (c11 != 1) {
                            if (c11 != 2) {
                                if (c11 == 3) {
                                    c1376w22 = f(c1376w22);
                                    c14 = 0;
                                    c1376w22.g = 0;
                                }
                            } else {
                                c14 = 0;
                                c1376w22 = f(c1376w22);
                                c1376w22.g = 1;
                            }
                        } else {
                            c1376w22 = f(c1376w22);
                            c1376w22.f15096f = 0;
                        }
                    } else {
                        c1376w22 = f(c1376w22);
                        c1376w22.f15096f = 1;
                    }
                    c14 = 0;
                case '\r':
                    c1376w22 = f(c1376w22);
                    Pattern pattern2 = C1200s2.f14062d;
                    if (attributeValue != null) {
                        String j10 = L.j(attributeValue.trim());
                        if (!j10.isEmpty()) {
                            String[] split2 = TextUtils.split(j10, C1200s2.f14062d);
                            int length2 = split2.length;
                            if (length2 != 0) {
                                if (length2 != 1) {
                                    abstractC1323uu = AbstractC1323uu.o(length2, (Object[]) split2.clone());
                                } else {
                                    abstractC1323uu = new Uu(split2[c14]);
                                }
                            } else {
                                abstractC1323uu = Ou.f9669t;
                            }
                            String str = (String) Ct.h(At.u(C1200s2.f14064h, abstractC1323uu), "outside");
                            int hashCode4 = str.hashCode();
                            if (hashCode4 != -1106037339) {
                                if (hashCode4 == 92734940 && str.equals("after")) {
                                    c12 = 0;
                                    if (c12 == 0) {
                                        if (c12 != 1) {
                                            i6 = 1;
                                        } else {
                                            i6 = -2;
                                        }
                                    } else {
                                        i6 = 2;
                                    }
                                    u4 = At.u(C1200s2.e, abstractC1323uu);
                                    if (u4.isEmpty()) {
                                        String str2 = (String) new C1367vu(u4).next();
                                        if (str2.hashCode() == 3387192 && str2.equals("none")) {
                                            i7 = 0;
                                            i8 = 0;
                                            c1200s2 = new C1200s2(i8, i7, i6);
                                            c1376w22.f15107r = c1200s2;
                                            c14 = 0;
                                        }
                                        i7 = 0;
                                        i8 = -1;
                                        c1200s2 = new C1200s2(i8, i7, i6);
                                        c1376w22.f15107r = c1200s2;
                                        c14 = 0;
                                    } else {
                                        Qu u5 = At.u(C1200s2.g, abstractC1323uu);
                                        Qu u6 = At.u(C1200s2.f14063f, abstractC1323uu);
                                        if (!u5.isEmpty() || !u6.isEmpty()) {
                                            String str3 = (String) Ct.h(u5, "filled");
                                            if (str3.hashCode() == 3417674 && str3.equals("open")) {
                                                i7 = 2;
                                            } else {
                                                i7 = 1;
                                            }
                                            String str4 = (String) Ct.h(u6, "circle");
                                            int hashCode5 = str4.hashCode();
                                            if (hashCode5 != -905816648) {
                                                if (hashCode5 == 99657 && str4.equals("dot")) {
                                                    c13 = 0;
                                                    if (c13 == 0) {
                                                        if (c13 != 1) {
                                                            i8 = 1;
                                                        } else {
                                                            i8 = 3;
                                                        }
                                                    } else {
                                                        i8 = 2;
                                                    }
                                                    c1200s2 = new C1200s2(i8, i7, i6);
                                                    c1376w22.f15107r = c1200s2;
                                                    c14 = 0;
                                                }
                                                c13 = 65535;
                                                if (c13 == 0) {
                                                }
                                                c1200s2 = new C1200s2(i8, i7, i6);
                                                c1376w22.f15107r = c1200s2;
                                                c14 = 0;
                                            } else {
                                                if (str4.equals("sesame")) {
                                                    c13 = 1;
                                                    if (c13 == 0) {
                                                    }
                                                    c1200s2 = new C1200s2(i8, i7, i6);
                                                    c1376w22.f15107r = c1200s2;
                                                    c14 = 0;
                                                }
                                                c13 = 65535;
                                                if (c13 == 0) {
                                                }
                                                c1200s2 = new C1200s2(i8, i7, i6);
                                                c1376w22.f15107r = c1200s2;
                                                c14 = 0;
                                            }
                                        }
                                        i7 = 0;
                                        i8 = -1;
                                        c1200s2 = new C1200s2(i8, i7, i6);
                                        c1376w22.f15107r = c1200s2;
                                        c14 = 0;
                                    }
                                }
                                c12 = 65535;
                                if (c12 == 0) {
                                }
                                u4 = At.u(C1200s2.e, abstractC1323uu);
                                if (u4.isEmpty()) {
                                }
                            } else {
                                if (str.equals("outside")) {
                                    c12 = 1;
                                    if (c12 == 0) {
                                    }
                                    u4 = At.u(C1200s2.e, abstractC1323uu);
                                    if (u4.isEmpty()) {
                                    }
                                }
                                c12 = 65535;
                                if (c12 == 0) {
                                }
                                u4 = At.u(C1200s2.e, abstractC1323uu);
                                if (u4.isEmpty()) {
                                }
                            }
                        }
                    }
                    c1200s2 = null;
                    c1376w22.f15107r = c1200s2;
                    c14 = 0;
                    break;
                case 14:
                    C1376w2 f6 = f(c1376w22);
                    Matcher matcher2 = f14404o.matcher(attributeValue);
                    float f7 = Float.MAX_VALUE;
                    if (!matcher2.matches()) {
                        AbstractC1854a.u(attributeValue, "Invalid value for shear: ");
                    } else {
                        try {
                            String group3 = matcher2.group(1);
                            if (group3 != null) {
                                f7 = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group3)));
                            } else {
                                throw null;
                                break;
                            }
                        } catch (NumberFormatException e) {
                            AbstractC0821jb.A("Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                        }
                    }
                    f6.f15108s = f7;
                    c1376w22 = f6;
                default:
            }
        }
        return c1376w22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0309, code lost:
    
        if (com.google.android.gms.internal.ads.L.R(r6, r11) != false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x030b, code lost:
    
        r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0312, code lost:
    
        if (com.google.android.gms.internal.ads.L.R(r6, r2) == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0314, code lost:
    
        r0 = com.google.android.gms.internal.ads.L.l(r6, "id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0318, code lost:
    
        if (r0 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x031a, code lost:
    
        r9.put(r0, r6.nextText());
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0325, code lost:
    
        if (com.google.android.gms.internal.ads.L.L(r6, r11) == false) goto L481;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:259:0x0570. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0522 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0483 A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TRY_LEAVE, TryCatch #17 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:3:0x0007, B:6:0x005c, B:8:0x0069, B:11:0x0075, B:14:0x0081, B:16:0x0089, B:18:0x0099, B:21:0x00a3, B:24:0x00b5, B:25:0x00ce, B:27:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00f4, B:37:0x0191, B:41:0x01ec, B:44:0x01fc, B:46:0x0202, B:48:0x020a, B:50:0x0212, B:52:0x021a, B:54:0x0222, B:56:0x022a, B:58:0x0230, B:60:0x0238, B:62:0x0240, B:64:0x0246, B:66:0x024c, B:68:0x0252, B:70:0x025a, B:73:0x0263, B:78:0x076f, B:79:0x028f, B:82:0x0297, B:84:0x02a0, B:86:0x02b1, B:88:0x02bb, B:89:0x02ca, B:91:0x02d0, B:93:0x02e6, B:95:0x02ec, B:97:0x051c, B:103:0x02c1, B:105:0x02f7, B:108:0x0305, B:110:0x030b, B:112:0x0314, B:114:0x031a, B:115:0x0321, B:120:0x0328, B:124:0x0517, B:125:0x0338, B:127:0x0340, B:132:0x035d, B:134:0x0363, B:136:0x0370, B:138:0x03ba, B:140:0x03c0, B:145:0x03d1, B:147:0x03d7, B:149:0x03e4, B:151:0x042c, B:153:0x0434, B:166:0x0479, B:168:0x0483, B:184:0x04c9, B:202:0x03ef, B:205:0x03f0, B:206:0x03f1, B:208:0x03f9, B:211:0x0401, B:214:0x040b, B:216:0x0411, B:218:0x041c, B:221:0x04d5, B:223:0x04d6, B:224:0x04d7, B:225:0x04e0, B:226:0x04eb, B:228:0x0379, B:230:0x037a, B:231:0x037b, B:232:0x0386, B:235:0x0390, B:238:0x0399, B:240:0x039f, B:242:0x03aa, B:245:0x04f2, B:247:0x04f3, B:248:0x04f4, B:249:0x04fd, B:250:0x0508, B:253:0x0541, B:257:0x0563, B:277:0x0660, B:284:0x05ed, B:286:0x05f5, B:288:0x060c, B:292:0x0615, B:303:0x0620, B:296:0x062e, B:295:0x0625, B:283:0x06e2, B:308:0x0645, B:309:0x064c, B:310:0x0656, B:336:0x0679, B:340:0x0685, B:343:0x068e, B:349:0x06a0, B:351:0x06a9, B:355:0x06b4, B:358:0x06c0, B:360:0x06c5, B:362:0x06c9, B:363:0x06d0, B:373:0x019a, B:375:0x01a4, B:378:0x01af, B:380:0x01b5, B:382:0x01c0, B:384:0x01cc, B:386:0x01cd, B:387:0x01ce, B:388:0x0110, B:391:0x0120, B:394:0x0129, B:396:0x012f, B:399:0x0136, B:401:0x013c, B:406:0x0152, B:409:0x0159, B:411:0x0188, B:419:0x017b, B:424:0x0187, B:435:0x0705, B:437:0x0711, B:438:0x0718, B:444:0x0725, B:447:0x0729, B:449:0x0733, B:451:0x073d, B:452:0x0749, B:455:0x0744, B:459:0x075c, B:462:0x076b, B:468:0x078a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06c5 A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, V1 -> 0x06e1, TryCatch #2 {V1 -> 0x06e1, blocks: (B:358:0x06c0, B:360:0x06c5, B:362:0x06c9, B:363:0x06d0), top: B:357:0x06c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x019a A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TryCatch #17 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:3:0x0007, B:6:0x005c, B:8:0x0069, B:11:0x0075, B:14:0x0081, B:16:0x0089, B:18:0x0099, B:21:0x00a3, B:24:0x00b5, B:25:0x00ce, B:27:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00f4, B:37:0x0191, B:41:0x01ec, B:44:0x01fc, B:46:0x0202, B:48:0x020a, B:50:0x0212, B:52:0x021a, B:54:0x0222, B:56:0x022a, B:58:0x0230, B:60:0x0238, B:62:0x0240, B:64:0x0246, B:66:0x024c, B:68:0x0252, B:70:0x025a, B:73:0x0263, B:78:0x076f, B:79:0x028f, B:82:0x0297, B:84:0x02a0, B:86:0x02b1, B:88:0x02bb, B:89:0x02ca, B:91:0x02d0, B:93:0x02e6, B:95:0x02ec, B:97:0x051c, B:103:0x02c1, B:105:0x02f7, B:108:0x0305, B:110:0x030b, B:112:0x0314, B:114:0x031a, B:115:0x0321, B:120:0x0328, B:124:0x0517, B:125:0x0338, B:127:0x0340, B:132:0x035d, B:134:0x0363, B:136:0x0370, B:138:0x03ba, B:140:0x03c0, B:145:0x03d1, B:147:0x03d7, B:149:0x03e4, B:151:0x042c, B:153:0x0434, B:166:0x0479, B:168:0x0483, B:184:0x04c9, B:202:0x03ef, B:205:0x03f0, B:206:0x03f1, B:208:0x03f9, B:211:0x0401, B:214:0x040b, B:216:0x0411, B:218:0x041c, B:221:0x04d5, B:223:0x04d6, B:224:0x04d7, B:225:0x04e0, B:226:0x04eb, B:228:0x0379, B:230:0x037a, B:231:0x037b, B:232:0x0386, B:235:0x0390, B:238:0x0399, B:240:0x039f, B:242:0x03aa, B:245:0x04f2, B:247:0x04f3, B:248:0x04f4, B:249:0x04fd, B:250:0x0508, B:253:0x0541, B:257:0x0563, B:277:0x0660, B:284:0x05ed, B:286:0x05f5, B:288:0x060c, B:292:0x0615, B:303:0x0620, B:296:0x062e, B:295:0x0625, B:283:0x06e2, B:308:0x0645, B:309:0x064c, B:310:0x0656, B:336:0x0679, B:340:0x0685, B:343:0x068e, B:349:0x06a0, B:351:0x06a9, B:355:0x06b4, B:358:0x06c0, B:360:0x06c5, B:362:0x06c9, B:363:0x06d0, B:373:0x019a, B:375:0x01a4, B:378:0x01af, B:380:0x01b5, B:382:0x01c0, B:384:0x01cc, B:386:0x01cd, B:387:0x01ce, B:388:0x0110, B:391:0x0120, B:394:0x0129, B:396:0x012f, B:399:0x0136, B:401:0x013c, B:406:0x0152, B:409:0x0159, B:411:0x0188, B:419:0x017b, B:424:0x0187, B:435:0x0705, B:437:0x0711, B:438:0x0718, B:444:0x0725, B:447:0x0729, B:449:0x0733, B:451:0x073d, B:452:0x0749, B:455:0x0744, B:459:0x075c, B:462:0x076b, B:468:0x078a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01fc A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TRY_ENTER, TryCatch #17 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:3:0x0007, B:6:0x005c, B:8:0x0069, B:11:0x0075, B:14:0x0081, B:16:0x0089, B:18:0x0099, B:21:0x00a3, B:24:0x00b5, B:25:0x00ce, B:27:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00f4, B:37:0x0191, B:41:0x01ec, B:44:0x01fc, B:46:0x0202, B:48:0x020a, B:50:0x0212, B:52:0x021a, B:54:0x0222, B:56:0x022a, B:58:0x0230, B:60:0x0238, B:62:0x0240, B:64:0x0246, B:66:0x024c, B:68:0x0252, B:70:0x025a, B:73:0x0263, B:78:0x076f, B:79:0x028f, B:82:0x0297, B:84:0x02a0, B:86:0x02b1, B:88:0x02bb, B:89:0x02ca, B:91:0x02d0, B:93:0x02e6, B:95:0x02ec, B:97:0x051c, B:103:0x02c1, B:105:0x02f7, B:108:0x0305, B:110:0x030b, B:112:0x0314, B:114:0x031a, B:115:0x0321, B:120:0x0328, B:124:0x0517, B:125:0x0338, B:127:0x0340, B:132:0x035d, B:134:0x0363, B:136:0x0370, B:138:0x03ba, B:140:0x03c0, B:145:0x03d1, B:147:0x03d7, B:149:0x03e4, B:151:0x042c, B:153:0x0434, B:166:0x0479, B:168:0x0483, B:184:0x04c9, B:202:0x03ef, B:205:0x03f0, B:206:0x03f1, B:208:0x03f9, B:211:0x0401, B:214:0x040b, B:216:0x0411, B:218:0x041c, B:221:0x04d5, B:223:0x04d6, B:224:0x04d7, B:225:0x04e0, B:226:0x04eb, B:228:0x0379, B:230:0x037a, B:231:0x037b, B:232:0x0386, B:235:0x0390, B:238:0x0399, B:240:0x039f, B:242:0x03aa, B:245:0x04f2, B:247:0x04f3, B:248:0x04f4, B:249:0x04fd, B:250:0x0508, B:253:0x0541, B:257:0x0563, B:277:0x0660, B:284:0x05ed, B:286:0x05f5, B:288:0x060c, B:292:0x0615, B:303:0x0620, B:296:0x062e, B:295:0x0625, B:283:0x06e2, B:308:0x0645, B:309:0x064c, B:310:0x0656, B:336:0x0679, B:340:0x0685, B:343:0x068e, B:349:0x06a0, B:351:0x06a9, B:355:0x06b4, B:358:0x06c0, B:360:0x06c5, B:362:0x06c9, B:363:0x06d0, B:373:0x019a, B:375:0x01a4, B:378:0x01af, B:380:0x01b5, B:382:0x01c0, B:384:0x01cc, B:386:0x01cd, B:387:0x01ce, B:388:0x0110, B:391:0x0120, B:394:0x0129, B:396:0x012f, B:399:0x0136, B:401:0x013c, B:406:0x0152, B:409:0x0159, B:411:0x0188, B:419:0x017b, B:424:0x0187, B:435:0x0705, B:437:0x0711, B:438:0x0718, B:444:0x0725, B:447:0x0729, B:449:0x0733, B:451:0x073d, B:452:0x0749, B:455:0x0744, B:459:0x075c, B:462:0x076b, B:468:0x078a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0297 A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, LOOP:1: B:82:0x0297->B:99:0x0529, LOOP_START, PHI: r2 r3 r7 r11 r12 r15
      0x0297: PHI (r2v28 java.lang.String) = (r2v7 java.lang.String), (r2v45 java.lang.String) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r3v22 G0.c) = (r3v5 G0.c), (r3v38 G0.c) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r7v10 java.util.HashMap) = (r7v1 java.util.HashMap), (r7v27 java.util.HashMap) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r11v6 java.lang.String) = (r11v5 java.lang.String), (r11v16 java.lang.String) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r12v19 java.lang.String) = (r12v4 java.lang.String), (r12v35 java.lang.String) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r15v17 java.lang.String) = (r15v11 java.lang.String), (r15v25 java.lang.String) binds: [B:81:0x0295, B:99:0x0529] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #17 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:3:0x0007, B:6:0x005c, B:8:0x0069, B:11:0x0075, B:14:0x0081, B:16:0x0089, B:18:0x0099, B:21:0x00a3, B:24:0x00b5, B:25:0x00ce, B:27:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00f4, B:37:0x0191, B:41:0x01ec, B:44:0x01fc, B:46:0x0202, B:48:0x020a, B:50:0x0212, B:52:0x021a, B:54:0x0222, B:56:0x022a, B:58:0x0230, B:60:0x0238, B:62:0x0240, B:64:0x0246, B:66:0x024c, B:68:0x0252, B:70:0x025a, B:73:0x0263, B:78:0x076f, B:79:0x028f, B:82:0x0297, B:84:0x02a0, B:86:0x02b1, B:88:0x02bb, B:89:0x02ca, B:91:0x02d0, B:93:0x02e6, B:95:0x02ec, B:97:0x051c, B:103:0x02c1, B:105:0x02f7, B:108:0x0305, B:110:0x030b, B:112:0x0314, B:114:0x031a, B:115:0x0321, B:120:0x0328, B:124:0x0517, B:125:0x0338, B:127:0x0340, B:132:0x035d, B:134:0x0363, B:136:0x0370, B:138:0x03ba, B:140:0x03c0, B:145:0x03d1, B:147:0x03d7, B:149:0x03e4, B:151:0x042c, B:153:0x0434, B:166:0x0479, B:168:0x0483, B:184:0x04c9, B:202:0x03ef, B:205:0x03f0, B:206:0x03f1, B:208:0x03f9, B:211:0x0401, B:214:0x040b, B:216:0x0411, B:218:0x041c, B:221:0x04d5, B:223:0x04d6, B:224:0x04d7, B:225:0x04e0, B:226:0x04eb, B:228:0x0379, B:230:0x037a, B:231:0x037b, B:232:0x0386, B:235:0x0390, B:238:0x0399, B:240:0x039f, B:242:0x03aa, B:245:0x04f2, B:247:0x04f3, B:248:0x04f4, B:249:0x04fd, B:250:0x0508, B:253:0x0541, B:257:0x0563, B:277:0x0660, B:284:0x05ed, B:286:0x05f5, B:288:0x060c, B:292:0x0615, B:303:0x0620, B:296:0x062e, B:295:0x0625, B:283:0x06e2, B:308:0x0645, B:309:0x064c, B:310:0x0656, B:336:0x0679, B:340:0x0685, B:343:0x068e, B:349:0x06a0, B:351:0x06a9, B:355:0x06b4, B:358:0x06c0, B:360:0x06c5, B:362:0x06c9, B:363:0x06d0, B:373:0x019a, B:375:0x01a4, B:378:0x01af, B:380:0x01b5, B:382:0x01c0, B:384:0x01cc, B:386:0x01cd, B:387:0x01ce, B:388:0x0110, B:391:0x0120, B:394:0x0129, B:396:0x012f, B:399:0x0136, B:401:0x013c, B:406:0x0152, B:409:0x0159, B:411:0x0188, B:419:0x017b, B:424:0x0187, B:435:0x0705, B:437:0x0711, B:438:0x0718, B:444:0x0725, B:447:0x0729, B:449:0x0733, B:451:0x073d, B:452:0x0749, B:455:0x0744, B:459:0x075c, B:462:0x076b, B:468:0x078a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0529 A[LOOP:1: B:82:0x0297->B:99:0x0529, LOOP_END] */
    /* JADX WARN: Type inference failed for: r46v1, types: [java.lang.Throwable, com.google.android.gms.internal.ads.w2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0031n a(byte[] bArr, int i6, int i7) {
        String str;
        String str2;
        HashMap hashMap;
        ArrayDeque arrayDeque;
        G0.c cVar;
        C0031n c0031n;
        ArrayDeque arrayDeque2;
        C1244t2 c1244t2;
        C0031n c0031n2;
        G0.c cVar2;
        C0083p c0083p;
        int i8;
        boolean equals;
        HashMap hashMap2;
        G0.c cVar3;
        C1376w2 g;
        String str3;
        long j6;
        long j7;
        long j8;
        String[] strArr;
        String str4;
        C1244t2 c1244t22;
        C1244t2 c1244t23;
        long j9;
        long j10;
        Object obj;
        char c6;
        String str5;
        String[] strArr2;
        G0.c cVar4;
        String str6;
        String str7;
        String str8;
        String str9;
        C1332v2 c1332v2;
        float f6;
        float parseInt;
        float f7;
        float parseInt2;
        float f8;
        int i9;
        String l2;
        int i10;
        char c7;
        char c8;
        String[] split;
        int i11;
        float f9;
        int i12;
        String group;
        String group2;
        int i13;
        boolean z5;
        String l5;
        boolean z6;
        int i14 = 1;
        String str10 = "";
        String str11 = "http://www.w3.org/ns/ttml#parameter";
        try {
            XmlPullParser newPullParser = this.f14409k.newPullParser();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            hashMap4.put("", new C1332v2("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            Object obj2 = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i6, i7), null);
            ArrayDeque arrayDeque3 = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            G0.c cVar5 = f14408s;
            C0031n c0031n3 = null;
            C0083p c0083p2 = null;
            G0.c cVar6 = cVar5;
            int i15 = 0;
            int i16 = 15;
            while (eventType != i14) {
                C1244t2 c1244t24 = (C1244t2) arrayDeque3.peek();
                ?? r46 = obj2;
                if (i15 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        boolean equals2 = "tt".equals(name);
                        Pattern pattern = f14406q;
                        if (equals2) {
                            String attributeValue = newPullParser.getAttributeValue(str11, "frameRate");
                            if (attributeValue != null) {
                                i11 = Integer.parseInt(attributeValue);
                            } else {
                                i11 = 30;
                            }
                            str = str10;
                            String attributeValue2 = newPullParser.getAttributeValue(str11, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                int i17 = AbstractC1230sp.f14158a;
                                c0031n2 = c0031n3;
                                if (attributeValue2.split(" ", -1).length == 2) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                K.S("frameRateMultiplier doesn't have 2 parts", z6);
                                f9 = Integer.parseInt(r3[0]) / Integer.parseInt(r3[1]);
                            } else {
                                c0031n2 = c0031n3;
                                f9 = 1.0f;
                            }
                            int i18 = cVar5.f1255b;
                            float f10 = f9;
                            String attributeValue3 = newPullParser.getAttributeValue(str11, "subFrameRate");
                            if (attributeValue3 != null) {
                                i18 = Integer.parseInt(attributeValue3);
                            }
                            int i19 = cVar5.f1256c;
                            String attributeValue4 = newPullParser.getAttributeValue(str11, "tickRate");
                            if (attributeValue4 != null) {
                                i12 = Integer.parseInt(attributeValue4);
                            } else {
                                i12 = i19;
                            }
                            cVar = cVar5;
                            G0.c cVar7 = new G0.c(i18, i11 * f10, i12);
                            String attributeValue5 = newPullParser.getAttributeValue(str11, "cellResolution");
                            if (attributeValue5 == null) {
                                str2 = str11;
                            } else {
                                Matcher matcher = f14407r.matcher(attributeValue5);
                                str2 = str11;
                                if (!matcher.matches()) {
                                    AbstractC0821jb.x("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                } else {
                                    try {
                                        group = matcher.group(1);
                                    } catch (NumberFormatException unused) {
                                        arrayDeque2 = arrayDeque3;
                                        cVar6 = cVar7;
                                    }
                                    if (group != null) {
                                        int parseInt3 = Integer.parseInt(group);
                                        cVar6 = cVar7;
                                        try {
                                            group2 = matcher.group(2);
                                        } catch (NumberFormatException unused2) {
                                            arrayDeque2 = arrayDeque3;
                                        }
                                        if (group2 != null) {
                                            int parseInt4 = Integer.parseInt(group2);
                                            if (parseInt3 != 0) {
                                                if (parseInt4 != 0) {
                                                    i13 = parseInt4;
                                                    arrayDeque2 = arrayDeque3;
                                                    z5 = true;
                                                } else {
                                                    arrayDeque2 = arrayDeque3;
                                                    z5 = false;
                                                    i13 = 0;
                                                }
                                            } else {
                                                i13 = parseInt4;
                                                arrayDeque2 = arrayDeque3;
                                                z5 = false;
                                            }
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                c1244t2 = c1244t24;
                                                try {
                                                    sb.append("Invalid cell resolution ");
                                                    sb.append(parseInt3);
                                                    sb.append(" ");
                                                    sb.append(i13);
                                                    K.S(sb.toString(), z5);
                                                    i16 = i13;
                                                } catch (NumberFormatException unused3) {
                                                    AbstractC0821jb.x("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                    i16 = 15;
                                                    l5 = L.l(newPullParser, "extent");
                                                    if (l5 != null) {
                                                    }
                                                    c0083p2 = r46;
                                                    cVar2 = cVar6;
                                                    c0083p = c0083p2;
                                                    i8 = i16;
                                                    String str12 = "image";
                                                    String str13 = "metadata";
                                                    String str14 = "style";
                                                    if (!name.equals("tt")) {
                                                        AbstractC0821jb.v("Ignoring unsupported tag: " + newPullParser.getName());
                                                        cVar6 = cVar2;
                                                        c0083p2 = c0083p;
                                                        i16 = i8;
                                                        hashMap = hashMap3;
                                                        c0031n3 = c0031n2;
                                                        arrayDeque = arrayDeque2;
                                                        i15 = 1;
                                                        newPullParser.next();
                                                        eventType = newPullParser.getEventType();
                                                        hashMap3 = hashMap;
                                                        arrayDeque3 = arrayDeque;
                                                        str10 = str;
                                                        cVar5 = cVar;
                                                        str11 = str2;
                                                        i14 = 1;
                                                        obj2 = null;
                                                    }
                                                    equals = "head".equals(name);
                                                    String str15 = "\\s+";
                                                    if (equals) {
                                                    }
                                                    cVar6 = cVar3;
                                                    c0083p2 = c0083p;
                                                    i16 = i8;
                                                    c0031n3 = c0031n2;
                                                    hashMap = hashMap2;
                                                    newPullParser.next();
                                                    eventType = newPullParser.getEventType();
                                                    hashMap3 = hashMap;
                                                    arrayDeque3 = arrayDeque;
                                                    str10 = str;
                                                    cVar5 = cVar;
                                                    str11 = str2;
                                                    i14 = 1;
                                                    obj2 = null;
                                                }
                                            } catch (NumberFormatException unused4) {
                                                c1244t2 = c1244t24;
                                                AbstractC0821jb.x("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                i16 = 15;
                                                l5 = L.l(newPullParser, "extent");
                                                if (l5 != null) {
                                                }
                                                c0083p2 = r46;
                                                cVar2 = cVar6;
                                                c0083p = c0083p2;
                                                i8 = i16;
                                                String str122 = "image";
                                                String str132 = "metadata";
                                                String str142 = "style";
                                                if (!name.equals("tt")) {
                                                }
                                                equals = "head".equals(name);
                                                String str152 = "\\s+";
                                                if (equals) {
                                                }
                                                cVar6 = cVar3;
                                                c0083p2 = c0083p;
                                                i16 = i8;
                                                c0031n3 = c0031n2;
                                                hashMap = hashMap2;
                                                newPullParser.next();
                                                eventType = newPullParser.getEventType();
                                                hashMap3 = hashMap;
                                                arrayDeque3 = arrayDeque;
                                                str10 = str;
                                                cVar5 = cVar;
                                                str11 = str2;
                                                i14 = 1;
                                                obj2 = null;
                                            }
                                            l5 = L.l(newPullParser, "extent");
                                            if (l5 != null) {
                                                Matcher matcher2 = pattern.matcher(l5);
                                                if (!matcher2.matches()) {
                                                    AbstractC0821jb.x("Ignoring non-pixel tts extent: ".concat(l5));
                                                } else {
                                                    try {
                                                        String group3 = matcher2.group(1);
                                                        if (group3 != null) {
                                                            int parseInt5 = Integer.parseInt(group3);
                                                            String group4 = matcher2.group(2);
                                                            if (group4 != null) {
                                                                c0083p2 = new C0083p(parseInt5, Integer.parseInt(group4));
                                                            } else {
                                                                throw r46;
                                                            }
                                                        } else {
                                                            throw r46;
                                                        }
                                                    } catch (NumberFormatException unused5) {
                                                        AbstractC0821jb.x("Ignoring malformed tts extent: ".concat(l5));
                                                    }
                                                }
                                            }
                                            c0083p2 = r46;
                                        } else {
                                            throw r46;
                                        }
                                    } else {
                                        throw r46;
                                    }
                                }
                            }
                            arrayDeque2 = arrayDeque3;
                            cVar6 = cVar7;
                            c1244t2 = c1244t24;
                            i16 = 15;
                            l5 = L.l(newPullParser, "extent");
                            if (l5 != null) {
                            }
                            c0083p2 = r46;
                        } else {
                            str = str10;
                            str2 = str11;
                            arrayDeque2 = arrayDeque3;
                            cVar = cVar5;
                            c1244t2 = c1244t24;
                            c0031n2 = c0031n3;
                        }
                        cVar2 = cVar6;
                        c0083p = c0083p2;
                        i8 = i16;
                        String str1222 = "image";
                        String str1322 = "metadata";
                        String str1422 = "style";
                        if (!name.equals("tt") && !name.equals("head") && !name.equals("body") && !name.equals("div") && !name.equals("p") && !name.equals("span") && !name.equals("br") && !name.equals("style") && !name.equals("styling") && !name.equals("layout") && !name.equals("region") && !name.equals("metadata") && !name.equals("image") && !name.equals("data") && !name.equals("information")) {
                            AbstractC0821jb.v("Ignoring unsupported tag: " + newPullParser.getName());
                            cVar6 = cVar2;
                            c0083p2 = c0083p;
                            i16 = i8;
                            hashMap = hashMap3;
                            c0031n3 = c0031n2;
                            arrayDeque = arrayDeque2;
                            i15 = 1;
                        }
                        equals = "head".equals(name);
                        String str1522 = "\\s+";
                        if (equals) {
                            while (true) {
                                newPullParser.next();
                                if (L.R(newPullParser, str1422)) {
                                    String l6 = L.l(newPullParser, str1422);
                                    cVar4 = cVar2;
                                    C1376w2 g5 = g(newPullParser, new C1376w2());
                                    if (l6 != null) {
                                        String trim = l6.trim();
                                        if (trim.isEmpty()) {
                                            str7 = str1422;
                                            split = new String[0];
                                        } else {
                                            str7 = str1422;
                                            int i20 = AbstractC1230sp.f14158a;
                                            split = trim.split(str1522, -1);
                                        }
                                        int length = split.length;
                                        str6 = str1522;
                                        int i21 = 0;
                                        while (i21 < length) {
                                            int i22 = i21;
                                            g5.b((C1376w2) hashMap3.get(split[i22]));
                                            i21 = i22 + 1;
                                        }
                                    } else {
                                        str6 = str1522;
                                        str7 = str1422;
                                    }
                                    String a6 = g5.a();
                                    if (a6 != null) {
                                        hashMap3.put(a6, g5);
                                    }
                                } else {
                                    cVar4 = cVar2;
                                    str6 = str1522;
                                    str7 = str1422;
                                    if (L.R(newPullParser, "region")) {
                                        String l7 = L.l(newPullParser, "id");
                                        if (l7 == null) {
                                            c1332v2 = r46;
                                            str8 = str1222;
                                            hashMap2 = hashMap3;
                                            str9 = str1322;
                                        } else {
                                            String l8 = L.l(newPullParser, "origin");
                                            if (l8 != null) {
                                                Pattern pattern2 = f14405p;
                                                Matcher matcher3 = pattern2.matcher(l8);
                                                Matcher matcher4 = pattern.matcher(l8);
                                                str8 = str1222;
                                                str9 = str1322;
                                                if (matcher3.matches()) {
                                                    hashMap2 = hashMap3;
                                                    try {
                                                        String group5 = matcher3.group(1);
                                                        if (group5 != null) {
                                                            f6 = Float.parseFloat(group5) / 100.0f;
                                                            String group6 = matcher3.group(2);
                                                            if (group6 != null) {
                                                                parseInt = Float.parseFloat(group6) / 100.0f;
                                                            } else {
                                                                throw r46;
                                                            }
                                                        } else {
                                                            throw r46;
                                                        }
                                                    } catch (NumberFormatException unused6) {
                                                        AbstractC0821jb.x("Ignoring region with malformed origin: ".concat(l8));
                                                    }
                                                } else {
                                                    hashMap2 = hashMap3;
                                                    if (matcher4.matches()) {
                                                        if (c0083p == null) {
                                                            AbstractC0821jb.x("Ignoring region with missing tts:extent: ".concat(l8));
                                                        } else {
                                                            try {
                                                                String group7 = matcher4.group(1);
                                                                if (group7 != null) {
                                                                    int parseInt6 = Integer.parseInt(group7);
                                                                    String group8 = matcher4.group(2);
                                                                    if (group8 != null) {
                                                                        f6 = parseInt6 / c0083p.f2280a;
                                                                        parseInt = Integer.parseInt(group8) / c0083p.f2281b;
                                                                    } else {
                                                                        throw r46;
                                                                    }
                                                                } else {
                                                                    throw r46;
                                                                }
                                                            } catch (NumberFormatException unused7) {
                                                                AbstractC0821jb.x("Ignoring region with malformed origin: ".concat(l8));
                                                            }
                                                        }
                                                    } else {
                                                        AbstractC0821jb.x("Ignoring region with unsupported origin: ".concat(l8));
                                                    }
                                                }
                                                float f11 = f6;
                                                String l9 = L.l(newPullParser, "extent");
                                                if (l9 != null) {
                                                    Matcher matcher5 = pattern2.matcher(l9);
                                                    Matcher matcher6 = pattern.matcher(l9);
                                                    if (matcher5.matches()) {
                                                        try {
                                                            String group9 = matcher5.group(1);
                                                            if (group9 != null) {
                                                                f7 = Float.parseFloat(group9) / 100.0f;
                                                                String group10 = matcher5.group(2);
                                                                if (group10 != null) {
                                                                    parseInt2 = Float.parseFloat(group10) / 100.0f;
                                                                } else {
                                                                    throw r46;
                                                                }
                                                            } else {
                                                                throw r46;
                                                            }
                                                        } catch (NumberFormatException unused8) {
                                                            AbstractC0821jb.x("Ignoring region with malformed extent: ".concat(l8));
                                                        }
                                                    } else if (matcher6.matches()) {
                                                        if (c0083p == null) {
                                                            AbstractC0821jb.x("Ignoring region with missing tts:extent: ".concat(l8));
                                                        } else {
                                                            try {
                                                                String group11 = matcher6.group(1);
                                                                if (group11 != null) {
                                                                    int parseInt7 = Integer.parseInt(group11);
                                                                    String group12 = matcher6.group(2);
                                                                    if (group12 != null) {
                                                                        f7 = parseInt7 / c0083p.f2280a;
                                                                        parseInt2 = Integer.parseInt(group12) / c0083p.f2281b;
                                                                    } else {
                                                                        throw r46;
                                                                    }
                                                                } else {
                                                                    throw r46;
                                                                }
                                                            } catch (NumberFormatException unused9) {
                                                                AbstractC0821jb.x("Ignoring region with malformed extent: ".concat(l8));
                                                            }
                                                        }
                                                    } else {
                                                        AbstractC0821jb.x("Ignoring region with unsupported extent: ".concat(l8));
                                                    }
                                                    float f12 = parseInt2;
                                                    float f13 = f7;
                                                    String l10 = L.l(newPullParser, "displayAlign");
                                                    if (l10 != null) {
                                                        String j11 = L.j(l10);
                                                        int hashCode = j11.hashCode();
                                                        if (hashCode != -1364013995) {
                                                            if (hashCode == 92734940 && j11.equals("after")) {
                                                                c8 = 1;
                                                                if (c8 == 0) {
                                                                    if (c8 == 1) {
                                                                        f8 = parseInt + f12;
                                                                        i9 = 2;
                                                                    }
                                                                } else {
                                                                    f8 = parseInt + (f12 / 2.0f);
                                                                    i9 = 1;
                                                                }
                                                                float f14 = 1.0f / i8;
                                                                l2 = L.l(newPullParser, "writingMode");
                                                                if (l2 != null) {
                                                                    String j12 = L.j(l2);
                                                                    int hashCode2 = j12.hashCode();
                                                                    if (hashCode2 != 3694) {
                                                                        if (hashCode2 != 3553396) {
                                                                            if (hashCode2 == 3553576 && j12.equals("tbrl")) {
                                                                                c7 = 2;
                                                                                if (c7 == 0 && c7 != 1) {
                                                                                    if (c7 == 2) {
                                                                                        i10 = 1;
                                                                                    }
                                                                                } else {
                                                                                    i10 = 2;
                                                                                }
                                                                                c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                            }
                                                                            c7 = 65535;
                                                                            if (c7 == 0) {
                                                                            }
                                                                            i10 = 2;
                                                                            c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                        } else {
                                                                            if (j12.equals("tblr")) {
                                                                                c7 = 1;
                                                                                if (c7 == 0) {
                                                                                }
                                                                                i10 = 2;
                                                                                c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                            }
                                                                            c7 = 65535;
                                                                            if (c7 == 0) {
                                                                            }
                                                                            i10 = 2;
                                                                            c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                        }
                                                                    } else {
                                                                        if (j12.equals("tb")) {
                                                                            c7 = 0;
                                                                            if (c7 == 0) {
                                                                            }
                                                                            i10 = 2;
                                                                            c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                        }
                                                                        c7 = 65535;
                                                                        if (c7 == 0) {
                                                                        }
                                                                        i10 = 2;
                                                                        c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                                    }
                                                                }
                                                                i10 = Integer.MIN_VALUE;
                                                                c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14, i10);
                                                            }
                                                            c8 = 65535;
                                                            if (c8 == 0) {
                                                            }
                                                            float f142 = 1.0f / i8;
                                                            l2 = L.l(newPullParser, "writingMode");
                                                            if (l2 != null) {
                                                            }
                                                            i10 = Integer.MIN_VALUE;
                                                            c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f142, i10);
                                                        } else {
                                                            if (j11.equals("center")) {
                                                                c8 = 0;
                                                                if (c8 == 0) {
                                                                }
                                                                float f1422 = 1.0f / i8;
                                                                l2 = L.l(newPullParser, "writingMode");
                                                                if (l2 != null) {
                                                                }
                                                                i10 = Integer.MIN_VALUE;
                                                                c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f1422, i10);
                                                            }
                                                            c8 = 65535;
                                                            if (c8 == 0) {
                                                            }
                                                            float f14222 = 1.0f / i8;
                                                            l2 = L.l(newPullParser, "writingMode");
                                                            if (l2 != null) {
                                                            }
                                                            i10 = Integer.MIN_VALUE;
                                                            c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f14222, i10);
                                                        }
                                                    }
                                                    f8 = parseInt;
                                                    i9 = 0;
                                                    float f142222 = 1.0f / i8;
                                                    l2 = L.l(newPullParser, "writingMode");
                                                    if (l2 != null) {
                                                    }
                                                    i10 = Integer.MIN_VALUE;
                                                    c1332v2 = new C1332v2(l7, f11, f8, 0, i9, f13, f12, 1, f142222, i10);
                                                } else {
                                                    AbstractC0821jb.x("Ignoring region without an extent");
                                                }
                                            } else {
                                                str8 = str1222;
                                                hashMap2 = hashMap3;
                                                str9 = str1322;
                                                AbstractC0821jb.x("Ignoring region without an origin");
                                            }
                                            c1332v2 = r46;
                                        }
                                        if (c1332v2 != null) {
                                            hashMap4.put(c1332v2.f14930a, c1332v2);
                                        }
                                        if (!L.L(newPullParser, "head")) {
                                            cVar3 = cVar4;
                                            arrayDeque = arrayDeque2;
                                        } else {
                                            cVar2 = cVar4;
                                            str1422 = str7;
                                            str1522 = str6;
                                            str1222 = str8;
                                            str1322 = str9;
                                            hashMap3 = hashMap2;
                                        }
                                    }
                                }
                                str8 = str1222;
                                hashMap2 = hashMap3;
                                str9 = str1322;
                                if (!L.L(newPullParser, "head")) {
                                }
                            }
                        } else {
                            G0.c cVar8 = cVar2;
                            hashMap2 = hashMap3;
                            String str16 = "\\s+";
                            Object obj3 = "style";
                            try {
                                int attributeCount = newPullParser.getAttributeCount();
                                g = g(newPullParser, r46);
                                str3 = str;
                                j6 = -9223372036854775807L;
                                int i23 = 0;
                                j7 = -9223372036854775807L;
                                j8 = -9223372036854775807L;
                                strArr = null;
                                str4 = null;
                                while (i23 < attributeCount) {
                                    try {
                                        String attributeName = newPullParser.getAttributeName(i23);
                                        String attributeValue6 = newPullParser.getAttributeValue(i23);
                                        switch (attributeName.hashCode()) {
                                            case -934795532:
                                                obj = obj3;
                                                if (attributeName.equals("region")) {
                                                    c6 = 4;
                                                    break;
                                                }
                                                c6 = 65535;
                                                break;
                                            case 99841:
                                                obj = obj3;
                                                if (attributeName.equals("dur")) {
                                                    c6 = 2;
                                                    break;
                                                }
                                                c6 = 65535;
                                                break;
                                            case 100571:
                                                obj = obj3;
                                                if (attributeName.equals("end")) {
                                                    c6 = 1;
                                                    break;
                                                }
                                                c6 = 65535;
                                                break;
                                            case 93616297:
                                                obj = obj3;
                                                if (attributeName.equals("begin")) {
                                                    c6 = 0;
                                                    break;
                                                }
                                                c6 = 65535;
                                                break;
                                            case 109780401:
                                                obj = obj3;
                                                if (attributeName.equals(obj)) {
                                                    c6 = 3;
                                                    break;
                                                }
                                                c6 = 65535;
                                                break;
                                            case 1292595405:
                                                if (attributeName.equals("backgroundImage")) {
                                                    obj = obj3;
                                                    c6 = 5;
                                                    break;
                                                }
                                            default:
                                                obj = obj3;
                                                c6 = 65535;
                                                break;
                                        }
                                        if (c6 != 0) {
                                            if (c6 != 1) {
                                                if (c6 != 2) {
                                                    if (c6 != 3) {
                                                        if (c6 != 4) {
                                                            if (c6 == 5 && attributeValue6.startsWith("#")) {
                                                                str4 = attributeValue6.substring(1);
                                                                cVar3 = cVar8;
                                                                str5 = str16;
                                                            }
                                                            str5 = str16;
                                                        } else {
                                                            if (hashMap4.containsKey(attributeValue6)) {
                                                                str3 = attributeValue6;
                                                                cVar3 = cVar8;
                                                                str5 = str16;
                                                            }
                                                            str5 = str16;
                                                        }
                                                    } else {
                                                        try {
                                                            String trim2 = attributeValue6.trim();
                                                            if (trim2.isEmpty()) {
                                                                try {
                                                                    strArr2 = new String[0];
                                                                    str5 = str16;
                                                                } catch (V1 e) {
                                                                    e = e;
                                                                    cVar3 = cVar8;
                                                                    arrayDeque = arrayDeque2;
                                                                    AbstractC0821jb.A("Suppressing parser error", e);
                                                                    cVar6 = cVar3;
                                                                    c0083p2 = c0083p;
                                                                    i16 = i8;
                                                                    c0031n3 = c0031n2;
                                                                    hashMap = hashMap2;
                                                                    i15 = 1;
                                                                    newPullParser.next();
                                                                    eventType = newPullParser.getEventType();
                                                                    hashMap3 = hashMap;
                                                                    arrayDeque3 = arrayDeque;
                                                                    str10 = str;
                                                                    cVar5 = cVar;
                                                                    str11 = str2;
                                                                    i14 = 1;
                                                                    obj2 = null;
                                                                }
                                                            } else {
                                                                int i24 = AbstractC1230sp.f14158a;
                                                                str5 = str16;
                                                                strArr2 = trim2.split(str5, -1);
                                                            }
                                                            if (strArr2.length > 0) {
                                                                strArr = strArr2;
                                                            }
                                                        } catch (V1 e4) {
                                                            e = e4;
                                                        }
                                                    }
                                                    cVar3 = cVar8;
                                                } else {
                                                    cVar3 = cVar8;
                                                    str5 = str16;
                                                    j8 = b(attributeValue6, cVar3);
                                                }
                                            } else {
                                                cVar3 = cVar8;
                                                str5 = str16;
                                                j6 = b(attributeValue6, cVar3);
                                            }
                                        } else {
                                            cVar3 = cVar8;
                                            str5 = str16;
                                            j7 = b(attributeValue6, cVar3);
                                        }
                                        try {
                                            i23++;
                                            cVar8 = cVar3;
                                            str16 = str5;
                                            obj3 = obj;
                                        } catch (V1 e6) {
                                            e = e6;
                                            arrayDeque = arrayDeque2;
                                            AbstractC0821jb.A("Suppressing parser error", e);
                                            cVar6 = cVar3;
                                            c0083p2 = c0083p;
                                            i16 = i8;
                                            c0031n3 = c0031n2;
                                            hashMap = hashMap2;
                                            i15 = 1;
                                            newPullParser.next();
                                            eventType = newPullParser.getEventType();
                                            hashMap3 = hashMap;
                                            arrayDeque3 = arrayDeque;
                                            str10 = str;
                                            cVar5 = cVar;
                                            str11 = str2;
                                            i14 = 1;
                                            obj2 = null;
                                        }
                                    } catch (V1 e7) {
                                        e = e7;
                                        cVar3 = cVar8;
                                    }
                                }
                                cVar3 = cVar8;
                                if (c1244t2 != null) {
                                    c1244t22 = c1244t2;
                                    long j13 = c1244t22.f14195d;
                                    if (j13 != -9223372036854775807L) {
                                        if (j7 != -9223372036854775807L) {
                                            j7 += j13;
                                        } else {
                                            j7 = -9223372036854775807L;
                                        }
                                        if (j6 != -9223372036854775807L) {
                                            j6 += j13;
                                        } else {
                                            c1244t23 = c1244t22;
                                            j6 = -9223372036854775807L;
                                        }
                                    }
                                    c1244t23 = c1244t22;
                                } else {
                                    c1244t22 = c1244t2;
                                    c1244t23 = null;
                                }
                            } catch (V1 e8) {
                                e = e8;
                                cVar3 = cVar8;
                                arrayDeque = arrayDeque2;
                            }
                            try {
                                if (j6 == -9223372036854775807L) {
                                    if (j8 != -9223372036854775807L) {
                                        j6 = j7 + j8;
                                    } else {
                                        if (c1244t23 != null) {
                                            j6 = c1244t23.e;
                                            if (j6 != -9223372036854775807L) {
                                            }
                                        }
                                        j10 = j7;
                                        j9 = -9223372036854775807L;
                                        C1244t2 b2 = C1244t2.b(newPullParser.getName(), j10, j9, g, strArr, str3, str4, c1244t23);
                                        arrayDeque = arrayDeque2;
                                        arrayDeque.push(b2);
                                        if (c1244t22 != null) {
                                            if (c1244t22.f14202m == null) {
                                                c1244t22.f14202m = new ArrayList();
                                            }
                                            c1244t22.f14202m.add(b2);
                                        }
                                    }
                                }
                                arrayDeque.push(b2);
                                if (c1244t22 != null) {
                                }
                            } catch (V1 e9) {
                                e = e9;
                                AbstractC0821jb.A("Suppressing parser error", e);
                                cVar6 = cVar3;
                                c0083p2 = c0083p;
                                i16 = i8;
                                c0031n3 = c0031n2;
                                hashMap = hashMap2;
                                i15 = 1;
                                newPullParser.next();
                                eventType = newPullParser.getEventType();
                                hashMap3 = hashMap;
                                arrayDeque3 = arrayDeque;
                                str10 = str;
                                cVar5 = cVar;
                                str11 = str2;
                                i14 = 1;
                                obj2 = null;
                            }
                            j9 = j6;
                            j10 = j7;
                            C1244t2 b22 = C1244t2.b(newPullParser.getName(), j10, j9, g, strArr, str3, str4, c1244t23);
                            arrayDeque = arrayDeque2;
                        }
                        cVar6 = cVar3;
                        c0083p2 = c0083p;
                        i16 = i8;
                        c0031n3 = c0031n2;
                        hashMap = hashMap2;
                    } else {
                        str = str10;
                        str2 = str11;
                        HashMap hashMap6 = hashMap3;
                        arrayDeque = arrayDeque3;
                        cVar = cVar5;
                        c0031n = c0031n3;
                        if (eventType == 4) {
                            if (c1244t24 != null) {
                                C1244t2 c9 = C1244t2.c(newPullParser.getText());
                                if (c1244t24.f14202m == null) {
                                    c1244t24.f14202m = new ArrayList();
                                }
                                c1244t24.f14202m.add(c9);
                            } else {
                                throw null;
                            }
                        } else if (eventType == 3) {
                            if (newPullParser.getName().equals("tt")) {
                                C1244t2 c1244t25 = (C1244t2) arrayDeque.peek();
                                if (c1244t25 != null) {
                                    hashMap = hashMap6;
                                    c0031n3 = new C0031n(c1244t25, hashMap, hashMap4, hashMap5);
                                } else {
                                    throw null;
                                }
                            } else {
                                hashMap = hashMap6;
                                c0031n3 = c0031n;
                            }
                            arrayDeque.pop();
                        }
                        hashMap = hashMap6;
                        c0031n3 = c0031n;
                    }
                } else {
                    str = str10;
                    str2 = str11;
                    hashMap = hashMap3;
                    arrayDeque = arrayDeque3;
                    cVar = cVar5;
                    c0031n = c0031n3;
                    if (eventType == 2) {
                        i15++;
                        c0031n3 = c0031n;
                    } else {
                        if (eventType == 3) {
                            i15--;
                        }
                        c0031n3 = c0031n;
                    }
                }
                newPullParser.next();
                eventType = newPullParser.getEventType();
                hashMap3 = hashMap;
                arrayDeque3 = arrayDeque;
                str10 = str;
                cVar5 = cVar;
                str11 = str2;
                i14 = 1;
                obj2 = null;
            }
            C0031n c0031n4 = c0031n3;
            if (c0031n4 != null) {
                return c0031n4;
            }
            throw null;
        } catch (IOException e10) {
            throw new IllegalStateException("Unexpected error when reading input.", e10);
        } catch (XmlPullParserException e11) {
            throw new IllegalStateException("Unable to decode source", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.Y1
    public final void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        L.r(a(bArr, i6, i7), c0413a2);
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public final /* synthetic */ void mo9e() {
    }
}
